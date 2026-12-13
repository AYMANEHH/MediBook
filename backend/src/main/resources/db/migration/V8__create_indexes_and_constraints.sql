create extension if not exists btree_gist;
create unique index users_email_ci on users(lower(email));
create index idx_doctors_specialty_id on doctors(specialty_id);
create index idx_doctors_city on doctors(city);
create index idx_doctors_id on doctors(id) where active;
create index idx_availabilities_doctor_id on availabilities(doctor_id,day_of_week);
create index idx_appointments_doctor_id on appointments(doctor_id,start_datetime);
create index idx_appointments_patient_id on appointments(patient_id,start_datetime);
create index idx_appointments_status on appointments(status);
create index idx_blocked_periods_doctor_id on blocked_periods(doctor_id,start_datetime);
create index idx_notifications_user_id on notifications(user_id,is_read);
create index idx_appointment_history_appointment_id on appointment_history(appointment_id,created_at);
create index idx_doctor_secretaries_secretary_id on doctor_secretaries(secretary_id);
alter table appointments add constraint doctor_no_overlap
    exclude using gist (doctor_id with =, tstzrange(start_datetime,end_datetime,'[)') with &&)
    where (status in ('PENDING','CONFIRMED'));
alter table appointments add constraint patient_no_overlap
    exclude using gist (patient_id with =, tstzrange(start_datetime,end_datetime,'[)') with &&)
    where (status in ('PENDING','CONFIRMED'));
