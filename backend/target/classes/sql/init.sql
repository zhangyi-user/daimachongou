CREATE DATABASE IF NOT EXISTS personnel_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE personnel_db;

CREATE TABLE IF NOT EXISTS persons (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender VARCHAR(10) COMMENT '性别',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '电话',
    department VARCHAR(100) COMMENT '部门',
    position VARCHAR(50) COMMENT '职位',
    address VARCHAR(200) COMMENT '地址',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除标记 0:未删除 1:已删除',
    version INT DEFAULT 1 COMMENT '乐观锁版本号',
    
    INDEX idx_name (name),
    INDEX idx_department (department),
    INDEX idx_position (position),
    INDEX idx_created_at (created_at),
    INDEX idx_dept_pos (department, position),
    FULLTEXT INDEX ft_name_dept (name, department)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='人员信息表';

INSERT INTO persons (name, gender, email, phone, department, position, address) VALUES
('张三', '男', 'zhangsan@example.com', '13800138001', '技术部', '高级工程师', '北京市朝阳区'),
('李四', '女', 'lisi@example.com', '13800138002', '市场部', '部门经理', '上海市浦东新区'),
('王五', '男', 'wangwu@example.com', '13800138003', '人事部', '人事专员', '广州市天河区'),
('赵六', '男', 'zhaoliu@example.com', '13800138004', '技术部', '架构师', '深圳市南山区'),
('钱七', '女', 'qianqi@example.com', '13800138005', '财务部', '财务主管', '杭州市西湖区');
