-- ============================================
-- BÀI 3: Database J6Security2 (DaoUserDetailsManager)
-- 3 bảng: J6users, J6roles, J6userroles
-- ============================================

-- Tạo bảng J6users
CREATE TABLE J6users (
    username VARCHAR(50)  NOT NULL,
    password VARCHAR(500) NOT NULL,
    enabled  BIT NOT NULL,
    PRIMARY KEY (username)
);

-- Tạo bảng J6roles
CREATE TABLE J6roles (
    id   VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
);

-- Tạo bảng J6userroles
CREATE TABLE J6userroles (
    id       BIGINT NOT NULL IDENTITY(1,1),
    username VARCHAR(50) NOT NULL,
    roleid   VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE (username, roleid),
    FOREIGN KEY (username) REFERENCES J6users(username) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (roleid)   REFERENCES J6roles(id)       ON DELETE CASCADE ON UPDATE CASCADE
);

-- Dữ liệu mẫu - Users
INSERT INTO J6users(username, password, enabled) VALUES('user@gmail.com',  '{noop}123', 1);
INSERT INTO J6users(username, password, enabled) VALUES('admin@gmail.com', '{noop}123', 1);
INSERT INTO J6users(username, password, enabled) VALUES('both@gmail.com',  '{noop}123', 1);

-- Dữ liệu mẫu - Roles
INSERT INTO J6roles(id, name) VALUES('ROLE_USER',  N'Nhân viên');
INSERT INTO J6roles(id, name) VALUES('ROLE_ADMIN', N'Quản lý');

-- Dữ liệu mẫu - UserRoles
INSERT INTO J6userroles(username, roleid) VALUES('user@gmail.com',  'ROLE_USER');
INSERT INTO J6userroles(username, roleid) VALUES('admin@gmail.com', 'ROLE_ADMIN');
INSERT INTO J6userroles(username, roleid) VALUES('both@gmail.com',  'ROLE_USER');
INSERT INTO J6userroles(username, roleid) VALUES('both@gmail.com',  'ROLE_ADMIN');
