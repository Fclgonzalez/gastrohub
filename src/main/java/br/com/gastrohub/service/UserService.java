package br.com.gastrohub.service;

import br.com.gastrohub.dto.request.ChangePasswordRequest;
import br.com.gastrohub.dto.request.RegisterUserRequest;
import br.com.gastrohub.dto.request.RoleToUserRequest;
import br.com.gastrohub.dto.request.UpdateUserRequest;
import br.com.gastrohub.dto.response.RegisterUserResponse;
import br.com.gastrohub.dto.response.UserResponse;
import br.com.gastrohub.entity.Role;
import br.com.gastrohub.entity.RoleName;
import br.com.gastrohub.entity.User;
import br.com.gastrohub.exception.EmailAlreadyExistsException;
import br.com.gastrohub.exception.InvalidPasswordException;
import br.com.gastrohub.exception.ResourceNotFoundException;
import br.com.gastrohub.mapper.UserMapper;
import br.com.gastrohub.repository.RoleRepository;
import br.com.gastrohub.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
        this.roleRepository = roleRepository;
    }

    @Override
    public User loadUserByUsername(String username) {
        return userRepository.findUserByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com email: " + username));
    }

    @Transactional
    public RegisterUserResponse register(RegisterUserRequest request){
        Optional<User> opt = userRepository.findUserByEmail(request.email());

        if(opt.isPresent()){
            throw new EmailAlreadyExistsException("Email já cadastrado: " + request.email());
        }
        Role role = roleRepository.findByRoleName(RoleName.CLIENT)
                .orElseThrow(() -> new ResourceNotFoundException("Role CLIENT não encontrada no banco de dados"));

        String encryptedPass = passwordEncoder.encode(request.password());
        User newUser = userMapper.toEntity(request);
        newUser.setPassword(encryptedPass);
        newUser.setRoles(List.of(role));

        User savedUser = userRepository.save(newUser);
        return userMapper.toRegisterResponse(savedUser);
    }

    public List<UserResponse> getUserInfo(String name){
        List<User> users = userRepository.findUserByName(name);
        if(users.isEmpty()) {
            throw new UsernameNotFoundException("Nenhum usuário com nome: " + name);
        }
        return users.stream()
                .map(userMapper::toUserResponse)
                .toList();
    }

    public List<UserResponse> getUsersList() {
        return userRepository.findAll().stream()
                .map(userMapper::toUserResponse)
                .toList();
    }

    @Transactional
    public RegisterUserResponse updateUserInfo(UpdateUserRequest request, User loggedUser) {
        userMapper.updateUserFromRequest(request, loggedUser);
        User updatedUser = userRepository.save(loggedUser);
        return userMapper.toRegisterResponse(updatedUser);
    }

    @Transactional
    public void changePassword(ChangePasswordRequest request, User loggedUser) {
        if(!passwordEncoder.matches(request.currentPass(), loggedUser.getPassword())){
            throw new InvalidPasswordException("Senha digitada não confere com senha atual!");
        }

        if(!request.newPass().equals(request.newPassConfirm())){
            throw new InvalidPasswordException("Senha e confirmação não conferem!");
        }

        loggedUser.setPassword(passwordEncoder.encode(request.newPass()));
        loggedUser.setUpdatedAt(new Date());
        userRepository.save(loggedUser);

    }

    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + id));
        userRepository.delete(user);
    }

    @Transactional
    public UserResponse addRoleToUser(Long userId, @Valid RoleToUserRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + userId));

        Role role = roleRepository.findByRoleName(request.roleName())
                .orElseThrow(() -> new ResourceNotFoundException("Role não encontrada no banco de dados: " + request.roleName()));

        user.getRoles().add(role);
        User updatedUser = userRepository.save(user);
        return userMapper.toUserResponse(updatedUser);
    }
}
