-- 部门表
CREATE TABLE tbl_dept (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          dept_name VARCHAR(255) NOT NULL
);

-- 员工表
CREATE TABLE tbl_employee (
                              id INT PRIMARY KEY AUTO_INCREMENT,
                              last_name VARCHAR(255) NOT NULL,
                              email VARCHAR(255),
                              gender INT,
                              d_id INT
);

INSERT INTO `demo`.`tbl_department` (`id`, `dept_name`) VALUES (1, '事业部');

-- 用户表
CREATE TABLE tbl_user (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          username VARCHAR(255) NOT NULL,
                          password VARCHAR(255) NOT NULL
);