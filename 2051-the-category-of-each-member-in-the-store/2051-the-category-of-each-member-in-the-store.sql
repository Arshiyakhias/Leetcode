# Write your MySQL query statement below
with cte_a as(
    select v.visit_id, v.member_id, v.visit_date, p.charged_amount
    from Visits as v
    left join Purchases as p
    on v.visit_id=p.visit_id
),
cte_b as(
    select a.*,m.name, case when charged_amount is not null then 1 else 0 end as cnt
    from cte_a as a
    left join Members as m
    on a.member_id=m.member_id
),
cte_c as (
    select  member_id,name, count(visit_date) over(
        partition by member_id
    ) as cnt1,
    sum(cnt) over(
        partition by member_id
    ) as cnt2
    from cte_b
),
cte_d as (
    select m.member_id, m.name, c.cnt1,c.cnt2 from Members as m 
    left join
    cte_c as c
    on m.member_id=c.member_id
),
cte_e as (
    select member_id, name, (100*cnt2)/cnt1 as calc
    from cte_d
),
cte_f as(
    select distinct member_id, name, case when calc>=80 then 'Diamond'
    when calc>=50 and calc<80 then 'Gold'
    when calc<50 and calc>=0 then 'Silver'
    else 'Bronze'
    end as Category
    from cte_e
)
select * from cte_f