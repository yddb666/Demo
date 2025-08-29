-- 领用表
create table t_apply (
    a_no int primary key auto_increment comment '领用编号',
    g_no int not null comment '耗材序号',
    w_no int not null comment '员工序号',
    m_no int not null comment '管理人序号',
    a_number int not null comment '领用数',
    a_a varchar(255) comment '领用申请'
);

-- 耗材表
create table t_good (
    g_no int primary key auto_increment comment '耗材序号',
    g_name varchar(100) not null comment '耗材名称',
    g_stock int not null comment '库存',
    g_id int not null comment '耗材编号'
);

-- 管理人表
create table t_manage (
    m_no int primary key auto_increment comment '管理人序号',
    m_name varchar(50) not null comment '姓名',
    m_sexy varchar(10) comment '性别',
    m_tele varchar(20) comment '电话',
    m_s int comment '密码',
    m_id int not null comment '管理人编号'
);

-- 员工表
create table t_worker (
    w_no int primary key auto_increment comment '员工序号',
    w_id varchar(50) not null comment '员工编号',
    w_name varchar(50) not null comment '员工姓名',
    w_sexy int comment '性别',
    w_s int comment '密码',
    w_tele varchar(20) comment '电话',
    w_department varchar(100) comment '部门'
);