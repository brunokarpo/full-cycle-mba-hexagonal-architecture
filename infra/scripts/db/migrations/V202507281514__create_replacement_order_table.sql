create table if not exists replacement_order (
    id uuid primary key,
    medicament_id uuid references medicament(id) not null,
    drugstore_id uuid references drugstore(id) not null,
    quantity int not null,
    status text not null,
    created_at timestamp not null
)