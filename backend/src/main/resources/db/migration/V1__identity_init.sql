create table if not exists users (
    id varchar(36) default uuidv7()::text,
    email varchar(255) not null,
    password_hash varchar(255) not null,
    username varchar(120) not null,
    full_name varchar(120) not null,
    phone varchar(20),
    avatar_url varchar(500),
    gender varchar(20),
    date_of_birth date,
    role varchar(20) not null default 'CUSTOMER',
    status varchar(20) not null default 'ACTIVE',
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),

    constraint pk_users primary key (id),
    constraint uq_users_email unique (email),
    constraint uq_users_username unique (username),
    constraint chk_users_gender check (gender in ('MALE', 'FEMALE', 'OTHER')),
    constraint chk_users_role check (role in ('CUSTOMER', 'STAFF', 'ADMIN')),
    constraint chk_users_status check (status in ('ACTIVE', 'LOCKED'))
);

create unique index if not exists uq_users_phone on users (phone) where phone is not null;
create index if not exists idx_users_username on users (username);
create index if not exists idx_users_role_status on users (role, status);

create table if not exists user_addresses (
    id varchar(36) default uuidv7()::text,
    user_id varchar(36) not null,
    recipient_name varchar(120) not null,
    recipient_phone varchar(20) not null,
    province varchar(100) not null,
    district varchar(100),
    ward varchar(100) not null,
    street_address varchar(255) not null,
    is_default boolean not null default false,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),

    constraint pk_user_addresses primary key (id),
    constraint fk_user_addresses_user foreign key (user_id) references users (id) on delete cascade
);

create index if not exists idx_user_addresses_user_id on user_addresses (user_id);
create unique index if not exists uq_user_addresses_default on user_addresses (user_id) where is_default = true;
