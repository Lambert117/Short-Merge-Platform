create table drama_projects (
    id bigint primary key auto_increment,
    user_id bigint not null,
    title varchar(255) not null,
    prompt varchar(2000) not null,
    genre varchar(100) not null,
    style varchar(100) not null,
    episode_count int not null,
    episode_duration_seconds int not null,
    aspect_ratio varchar(50) not null,
    status varchar(50) not null,
    created_at timestamp not null,
    updated_at timestamp not null
);

create table pipeline_tasks (
    id bigint primary key auto_increment,
    project_id bigint not null,
    status varchar(50) not null,
    current_step varchar(100) not null,
    progress int not null,
    error_message varchar(1000),
    retry_count int,
    started_at timestamp,
    finished_at timestamp
);

create index idx_drama_projects_user_status on drama_projects (user_id, status);
create index idx_pipeline_tasks_project on pipeline_tasks (project_id, id);
