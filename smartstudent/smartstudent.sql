create database smartstudent_db;
use smartstudent_db;

create table if not exists admin(
admin_id int not null primary key auto_increment,
username varchar(50) unique,
password varchar(50));

create table if not exists student(
id int not null primary key auto_increment,
name varchar(100) not null,
roll_no int not null unique,
department varchar(50),
email varchar(100) unique,
phone varchar(15),
marks decimal(5,2)
);


select * from smartstudent_db.student;
select * from smartstudent_db.admin;