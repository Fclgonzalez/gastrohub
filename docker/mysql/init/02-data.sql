INSERT INTO roles (role_name) VALUES ('ADMIN'), ('OWNER'), ('CLIENT');

INSERT INTO users (name, email, login, password, address, updated_at) VALUES
    ('João Silva', 'joao@email.com', 'joao','$2a$10$qGLpb/9ssGjoh4JkhqeOPu2c2hClznrMNQbn8KLqmoHchPFPMolIu','Rua A, 123', CURRENT_TIMESTAMP),
    ('Maria Santos', 'maria@email.com', 'maria', '$2a$10$qGLpb/9ssGjoh4JkhqeOPu2c2hClznrMNQbn8KLqmoHchPFPMolIu','Rua B, 456', CURRENT_TIMESTAMP),
    ('Pedro Oliveira', 'pedro@email.com', 'pedro','$2a$10$qGLpb/9ssGjoh4JkhqeOPu2c2hClznrMNQbn8KLqmoHchPFPMolIu','Rua C, 789', CURRENT_TIMESTAMP),
    ('Ana Costa', 'ana@email.com', 'ana','$2a$10$qGLpb/9ssGjoh4JkhqeOPu2c2hClznrMNQbn8KLqmoHchPFPMolIu','Rua D, 101', CURRENT_TIMESTAMP),
    ('Carlos Lima', 'carlos@email.com', 'carlos','$2a$10$qGLpb/9ssGjoh4JkhqeOPu2c2hClznrMNQbn8KLqmoHchPFPMolIu','Rua E, 202', CURRENT_TIMESTAMP);


INSERT INTO users_roles (user_id, role_id) VALUES
    (1, 1),
    (1, 2),
    (1, 3),
    (2, 2),
    (2, 3),
    (3, 3),
    (4, 3),
    (5, 2);
