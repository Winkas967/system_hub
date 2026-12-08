create table sector(
    id int generated always as identity not null primary key,
    name varchar(50) not null,
    is_active boolean default true not null
);

create table system (
    id int generated always as identity primary key,
    name varchar(100) not null,
    description varchar(255),
    link varchar(255) not null,
    is_active boolean default true not null
);

create table priority(
id int generated always as identity not null primary key,
prioriry varchar(30) not null,
end_date int not null
);

create table status(
id int generated always as identity not null primary key,
name varchar(100) not null,
is_active boolean default true not null,
created_at timestamptz not null default current_timestamp
);

create table users (
    id int generated always as identity not null primary key,

    id_sector int not null,
    name varchar(50) not null,
    email varchar(100),
    password_hash varchar(255) not null,
    is_active boolean default true not null,

    constraint fk_sector foreign key (id_sector) references sector(id)
);


create table demands(
id int generated always as identity not null primary key,
id_users int not null,
id_system int not null,
id_priority int not null,
id_status int not null,
created_at timestamptz not null default current_timestamp,
deadline timestamptz not null,
completed_at timestamptz,
title varchar(100) not null,
description varchar(255) not null,

constraint fk_status foreign key (id_status) references status(id),

constraint fk_users foreign key (id_users) references users(id),

constraint fk_system foreign key (id_system) references system(id),

constraint fk_priority foreign key (id_priority) references priority(id)
);

create table feedback(
    id int generated always as identity not null primary key,
    id_system int not null,
    name varchar(100),
    email varchar(100),
    descripion varchar(255),
    score int not null,
    created_at timestamptz not null default current_timestamp,

    constraint fk_system foreign key (id_system) references system(id)
);

create table system_users(
    id int generated always as identity not null primary key,
    id_users int not null,
    id_system int not null,

    constraint fk_users foreign key (id_users) references users(id),
    constraint fk_system foreign key (id_system) references system(id)
);