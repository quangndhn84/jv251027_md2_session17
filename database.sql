Create table employee
(
    emp_id     serial primary key,
    emp_name   varchar(100) not null,
    emp_age    int,
    emp_salary numeric,
    emp_status boolean default (true)
);
/*
    CRUD
    C-Create: Tạo mới 1 nguồn tài nguyên
    R-Read: Đọc dữ liệu (lấy tài nguyên từ db)
    U-Update: cập nhật tài nguyên
    D-Delete: Xóa tài nguyên
    findById: lấy tài nguyên theo Id
*/
create function find_all_employee()
    returns table
            (
                emp_id     int,
                emp_name   varchar(100),
                emp_age    int,
                emp_salary numeric,
                emp_status boolean
            )
as
$$
begin
    return query
        select * from employee;
end;
$$ language plpgsql;
create procedure create_employee(
    name_in varchar(100),
    age_in int,
    salary_in numeric
)
    language plpgsql
as
$$
begin
    insert into employee(emp_name, emp_age, emp_salary)
    values (name_in, age_in, salary_in);
end;
$$;
create or replace function find_employee_by_id(id_in int)
    returns table
            (
                emp_id     int,
                emp_name   varchar(100),
                emp_age    int,
                emp_salary numeric,
                emp_status boolean
            )
as
$$
begin
    return query
        select *
        from employee e
        where e.emp_id = id_in;
end;
$$ language plpgsql;
select find_employee_by_id(2);
create procedure update_employee(
    id_in int,
    name_in varchar(100),
    age_in int,
    salary_in numeric,
    status_in boolean
)
    language plpgsql
as
$$
begin
    update employee
    set emp_name   = name_in,
        emp_age    = age_in,
        emp_salary = salary_in,
        emp_status = status_in
    where emp_id = id_in;
end;
$$;
create procedure delete_employee(id_in int)
    language plpgsql
as
$$
begin
    delete from employee where emp_id = id_in;
end;
$$;
create function get_salary_by_id(id_in int)
    returns numeric
as
$$
declare
    salary_out numeric;
begin
    select emp_salary
    into salary_out
    from employee
    where emp_id = id_in;
    return salary_out;
end;
$$ language plpgsql;
create function find_emp_by_name(name_in varchar(100))
    returns table
            (
                emp_id     int,
                emp_name   varchar(100),
                emp_age    int,
                emp_salary numeric,
                emp_status boolean
            )
as
$$
    declare name_search varchar(100);
begin
    name_search := CONCAT('%',name_in,'%');
    return query
        select *
        from employee
        where emp_name like name_search;
end;
$$ language plpgsql;
