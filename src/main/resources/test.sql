create database if not exists dam2 default character set utf8mb4 collate utf8mb4_unicode_ci;
use dam2;

drop table if exists dam;
drop table if exists users;

create table users (
    id int primary key auto_increment,
    username varchar(50) not null unique,
    password varchar(100) not null,
    name varchar(50) not null
);

create table dam (
    id int primary key auto_increment,
    name varchar(100) not null,
    river varchar(100) not null,
    capacity decimal(10, 2) not null,
    complete_date date not null
);

insert into users(username, password, name) values
('admin', '123456', '管理员'),
('test', '123456', '测试用户');

insert into dam(name, river, capacity, complete_date) values
('三峡水库', '长江', 393.00, '2006-05-20'),
('丹江口水库', '汉江', 290.50, '1973-12-31'),
('小浪底水库', '黄河', 126.50, '2001-12-31'),
('新安江水库', '新安江', 216.26, '1960-04-22');
