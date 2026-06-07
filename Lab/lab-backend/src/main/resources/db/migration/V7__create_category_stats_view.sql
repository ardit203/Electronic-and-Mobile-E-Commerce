create materialized view category_stats_view as
select b.category                              as category,
       count(*)                                as total_books,
       sum(b.available_copies)                 as total_available_copies,
       count(*) filter (where b.state = 'BAD') as bad_condition_books
from books as b
group by b.category