drop database if exists user_credentail;

CREATE DATABASE user_credentail CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

use user_credentail;

CREATE TABLE users(
                      id	int auto_increment primary key,
                      email varchar(100) not null,
                      pwd varchar(500) not null
);

CREATE TABLE roles(
                      id int auto_increment primary key,
                      user_id int not null,
                      role_name varchar(50) not null,
                      constraint fk_user_id foreign key (user_id) references users(id) on delete cascade
);

CREATE TABLE messages(
                         id int auto_increment primary key,
                         user_id int not null,
                         message text,
                         constraint fk_me_user_id foreign key (user_id) references users(id) on delete cascade
);

select * from users;
select * from roles