insert into authors (created_at, updated_at, name, surname, country_id)
values (now(), now(), 'George', 'Orwell', (select id from countries where name = 'United Kingdom')),
       (now(), now(), 'Ernest', 'Hemingway', (select id from countries where name = 'United States')),
       (now(), now(), 'Johann', 'Goethe', (select id from countries where name = 'Germany')),
       (now(), now(), 'Victor', 'Hugo', (select id from countries where name = 'France')),
       (now(), now(), 'Haruki', 'Murakami', (select id from countries where name = 'Japan'));