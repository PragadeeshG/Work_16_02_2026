create table if not exists electronics_garbage_collection(
gc_id bigint not null,
os_id bigint null,
heap_size_mb bigint null,
used_heap_mb bigint null,
free_heap_mb bigint null,
young_gen_size_mb bigint null,
old_gen_size_mb bigint null,
gc_algorithm bigint null,
total_gc_runs bigint null,
last_gc_duration_ms bigint null,
avg_gc_duration_ms bigint null,
gc_trigger_reason varchar(255) null,
constraint electronics_garbage_collection_pk primary key(gc_id));