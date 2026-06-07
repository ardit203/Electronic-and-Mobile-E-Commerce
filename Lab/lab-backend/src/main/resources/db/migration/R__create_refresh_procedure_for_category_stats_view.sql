create or replace procedure refresh_category_stats_view()
    language sql
AS $$
refresh materialized view concurrently category_stats_view;
$$