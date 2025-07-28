create table if not exists medicament (
    id uuid primary key,
    name text not null,
    status text not null
);