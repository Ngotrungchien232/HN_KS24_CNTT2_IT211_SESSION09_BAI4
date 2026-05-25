# Phan tich cau hinh Log theo moi truong Dev va Prod

## Moi truong Dev

Muc tieu: Giup developer doc log nhanh, debug de dang

Dac diem:
- In ra Console vi developer dang nhin man hinh lien tuc
- Muc DEBUG de thay toan bo luong chay cua ung dung
- Mau sac, format de doc tren terminal
- Khong can luu file vi developer chay va tat app lien tuc
- Toc do quan trong hon, khong can nen hay cat file

## Moi truong Prod

Muc tieu: Luu vet de debug khi co su co, khong lam day o cung

Dac diem:
- Luu ra file vi server chay 24/7, khong co man hinh de xem
- Muc INFO vi DEBUG qua nhieu, lam cham server va day o cung nhanh
- Can cat file (Rolling) khi vuot 10MB tranh 1 file qua lon
- Giu toi da 30 ngay, cu hon tu dong xoa de tiet kiem o cung
- Can nen file cu (.gz) de tiet kiem them dung luong

## So sanh

| Tieu chi        | Dev          | Prod              |
|-----------------|--------------|-------------------|
| Dau ra          | Console      | File              |
| Muc do          | DEBUG        | INFO              |
| Cat file        | Khong can    | 10MB / ngay       |
| Giu log         | Khong gioi han| 30 ngay          |
| Nen file cu     | Khong        | Co (.gz)          |
| Muc tieu        | Doc nhanh    | Luu vet su co     |