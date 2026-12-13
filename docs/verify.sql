-- Exécuter sur la base de démonstration uniquement.
begin;
select table_name from information_schema.tables where table_schema='public' and table_name <> 'flyway_schema_history' order by 1;
select conrelid::regclass, conname, pg_get_constraintdef(oid) from pg_constraint
where connamespace='public'::regnamespace and contype in ('f','x') order by 1;
do $$
declare
    d bigint;
    p bigint;
    u bigint;
    t timestamptz := '2099-03-02 10:00:00+00';
    n text;
begin
    select min(id) into strict d from doctors;
    select min(id) into strict p from patients;
    select min(id) into strict u from users;
    begin
        insert into users(first_name,last_name,email,password_hash,phone)
        select first_name,last_name,upper(email),password_hash,phone from users where id=u;
        raise exception 'Doublon accepté';
    exception when unique_violation then raise notice 'OK email';
    end;
    begin
        insert into patients(user_id) values(-1);
        raise exception 'Patient orphelin accepté';
    exception when foreign_key_violation then raise notice 'OK FK';
    end;
    insert into appointments(doctor_id,patient_id,start_datetime,end_datetime,status,consultation_price,created_by)
        values(d,p,t,t+interval '30 minutes','PENDING',200,u);
    begin
        insert into appointments(doctor_id,patient_id,start_datetime,end_datetime,status,consultation_price,created_by)
        values(d,(select max(id) from patients),t+interval '15 minutes',t+interval '45 minutes','CONFIRMED',200,u);
        raise exception 'Conflit médecin accepté';
    exception when exclusion_violation then
        get stacked diagnostics n = constraint_name;
        if n <> 'doctor_no_overlap' then raise; end if;
        raise notice 'OK doctor';
    end;
    begin
        insert into appointments(doctor_id,patient_id,start_datetime,end_datetime,status,consultation_price,created_by)
        values((select max(id) from doctors),p,t,t+interval '45 minutes','CONFIRMED',200,u);
        raise exception 'Conflit patient accepté';
    exception when exclusion_violation then
        get stacked diagnostics n = constraint_name;
        if n <> 'patient_no_overlap' then raise; end if;
        raise notice 'OK patient';
    end;
    insert into appointments(doctor_id,patient_id,start_datetime,end_datetime,status,consultation_price,created_by)
        values(d,p,t,t+interval '30 minutes','CANCELLED',200,u),
              (d,p,t+interval '30 minutes',t+interval '60 minutes','CONFIRMED',200,u);
    raise notice 'OK cancelled and adjacent';
end $$;
rollback;
