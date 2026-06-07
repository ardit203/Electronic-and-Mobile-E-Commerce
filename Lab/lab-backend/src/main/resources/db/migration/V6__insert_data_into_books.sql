insert into books (created_at, updated_at, name, category, author_id, state, available_copies)
values
    (now(), now(), '1984', 'NOVEL',
     (select id from authors where name = 'George' and surname = 'Orwell'),
     'GOOD', 5),

    (now(), now(), 'Animal Farm', 'NOVEL',
     (select id from authors where name = 'George' and surname = 'Orwell'),
     'BAD', 2),

    (now(), now(), 'Homage to Catalonia', 'HISTORY',
     (select id from authors where name = 'George' and surname = 'Orwell'),
     'GOOD', 3),

    (now(), now(), 'The Old Man and the Sea', 'CLASSICS',
     (select id from authors where name = 'Ernest' and surname = 'Hemingway'),
     'GOOD', 3),

    (now(), now(), 'A Farewell to Arms', 'NOVEL',
     (select id from authors where name = 'Ernest' and surname = 'Hemingway'),
     'BAD', 1),

    (now(), now(), 'For Whom the Bell Tolls', 'HISTORY',
     (select id from authors where name = 'Ernest' and surname = 'Hemingway'),
     'GOOD', 4),

    (now(), now(), 'Faust', 'DRAMA',
     (select id from authors where name = 'Johann' and surname = 'Goethe'),
     'BAD', 1),

    (now(), now(), 'The Sorrows of Young Werther', 'CLASSICS',
     (select id from authors where name = 'Johann' and surname = 'Goethe'),
     'GOOD', 2),

    (now(), now(), 'Wilhelm Meisters Apprenticeship', 'NOVEL',
     (select id from authors where name = 'Johann' and surname = 'Goethe'),
     'GOOD', 3),

    (now(), now(), 'Les Misérables', 'HISTORY',
     (select id from authors where name = 'Victor' and surname = 'Hugo'),
     'GOOD', 4),

    (now(), now(), 'The Hunchback of Notre-Dame', 'DRAMA',
     (select id from authors where name = 'Victor' and surname = 'Hugo'),
     'BAD', 2),

    (now(), now(), 'Ninety-Three', 'HISTORY',
     (select id from authors where name = 'Victor' and surname = 'Hugo'),
     'GOOD', 5),

    (now(), now(), 'Kafka on the Shore', 'FANTASY',
     (select id from authors where name = 'Haruki' and surname = 'Murakami'),
     'GOOD', 6),

    (now(), now(), 'Norwegian Wood', 'NOVEL',
     (select id from authors where name = 'Haruki' and surname = 'Murakami'),
     'GOOD', 4),

--     (now(), now(), 'Hard-Boiled Wonderland and the End of the World', 'FANTASY',
--      (select id from authors where name = 'Haruki' and surname = 'Murakami'),
--      'BAD', 2),

    (now(), now(), '1Q84', 'FANTASY',
     (select id from authors where name = 'Haruki' and surname = 'Murakami'),
     'GOOD', 7);