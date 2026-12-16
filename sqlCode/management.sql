drop database if exists vetclinic;

create database vetclinic;

use vetclinic;

create table owner(
                      owner_id int primary key auto_increment,
                      owner_name varchar(100) not null,
                      owner_phone varchar (13) not null

);

alter table owner modify owner_phone varchar(13) not null unique;

create table pet(
                    pet_id int primary key auto_increment,
                    pet_name varchar(100) not null,
                    species varchar(100) not null,
                    owner_id int,
                    foreign key(owner_id) references owner(owner_id)
);

create table visit(
                      visit_id int primary key auto_increment,
                      visit_date date not null,
                      diagnosis varchar(50) not null,
                      fee int,
                      owner_id int,
                      foreign key(owner_id) references owner(owner_id),
                      pet_id int,
                      foreign key(pet_id) references pet(pet_id)
);

alter table visit modify fee int check(fee >= 0);

insert into owner(owner_name, owner_phone)
values('Anna Berg', '070-111 11 11'),
      ('Erik Holm', '070-222 22 22'),
      ('Sara Lind', '070-333 33 33'),
      ('Oliver Olofsson', '070-444 44 44');

insert into pet(pet_name, species, owner_id)
values('Rex', 'Hund', 1),
      ('Misse', 'Katt', 1),
      ('Bella', 'Hund', 2),
      ('Pelle', 'Kanin', 3),
      ('Bonnie', 'Katt', 4);

insert into visit(visit_date, fee, diagnosis, owner_id, pet_id)
values('2026-01-10', 450, 'Vaccination', 1, 1),
      ('2026-03-02', 150, 'Klokklippning', 1, 1),
      ('2026-02-14', 600, 'Öroninflammation', 1, 2),
      ('2026-01-20', 800, 'Hälta', 2, 3),
      ('2026-04-05', 300, 'Kontroll', 2, 3),
      ('2026-02-28', 350, 'Tandkontroll', 3, 4);

select count(*) from owner;
-- owner count = 4
select count(*) from pet;
-- pet count = 5
select count(*) from visit;
-- visits count = 6

insert into pet(pet_name, species, owner_id)
values('Pluto', 'Hund', 10);

insert into visit(visit_date, fee, diagnosis, owner_id, pet_id)
values('2026-05-09', -250, 'Tandkontroll', 4, 5);

start transaction;

insert into owner(owner_name, owner_phone)
values('Steffan', '073-111 11 11');

update pet set owner_id = 5 where pet_name = 'Misse';

commit;