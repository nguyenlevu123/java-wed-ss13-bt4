# Bai tap 4 - Truy van HQL tim thuoc het han

## Phan 1 - Phan tich HQL va Native Query

Native Query viet truc tiep SQL theo bang va cot trong database, vi du:

```sql
SELECT * FROM medicines WHERE expiry_date < CURRENT_DATE
```

Khi ten bang, ten cot hoac cach mapping thay doi, cac cau SQL thuan trong code Java de bi loi vi chung phu thuoc truc tiep vao cau truc database.

HQL truy van theo entity va property Java, vi du:

```java
"FROM Medicine m WHERE m.expiryDate < :currentDate"
```

Trong cau HQL nay, `Medicine` la entity va `expiryDate` la thuoc tinh cua object. Neu database doi ten cot nhung entity van mapping dung bang `@Column`, repository khong can sua cau truy van. Hibernate se dich HQL thanh SQL phu hop voi database hien tai. Vi vay HQL giup ma nguon an toan hon khi cau hinh database thay doi, giam phu thuoc vao ten cot vat ly va giu logic truy van gan voi mo hinh object cua ung dung.

HQL cung co loi the khi doi loai database, vi Hibernate sinh SQL theo dialect tuong ung. Native Query van can thiet cho cac cau SQL dac thu hoac toi uu hieu nang rieng, nhung doi voi truy van theo entity thong thuong, HQL de bao tri hon.

## Phan 2 - Thuc thi Repository

Repository dung `Session.createQuery(...)` va truyen tham so bang named parameter `:currentDate`:

```java
return session.createQuery(
                "FROM Medicine m WHERE m.expiryDate < :currentDate",
                Medicine.class
        )
        .setParameter("currentDate", currentDate)
        .getResultList();
```

Viec truyen tham so qua `setParameter` giup Hibernate bind gia tri an toan, khong noi chuoi ngay thang truc tiep vao query, tu do tranh SQL Injection.

Ma nguon chinh:

- `src/main/java/com/example/bai4/entity/Medicine.java`
- `src/main/java/com/example/bai4/repository/MedicineRepository.java`
