# Тасалбарын үнэ · тестийн дизайн

Хүлээлтийг [TicketPricing-ийн Javadoc](src/main/java/mn/edu/must/sqat/TicketPricing.java)-аас тооцов. Нас болон хүний тоо бүхэл тул ирмэгийн хөрш утгуудыг нэгээр өөрчилнө. Үнэ нь нэг хүнийх, нэгж нь төгрөг.

## 1. Эквивалент ангиуд (EP)

ID | Анги | Утга | Хүлээлт
---|---|---|---
E1 | Доод хязгаараас бага | нас < 0 | IllegalArgumentException
E2 | Багачууд | 0–5 | 0
E3 | Хүүхэд | 6–17 | 5000
E4 | Том хүн | 18–64 | 10000
E5 | Ахмад | 65–120 | 4000
E6 | Дээд хязгаараас их | нас > 120 | IllegalArgumentException
F1 | Энгийн өдөр | weekend = false | Суурь үнэ хэвээр
F2 | Амралтын өдөр | weekend = true | Суурь үнийн 120%
F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException
F4 | Жижиг бүлэг | 1–9 | Хөнгөлөлтгүй
F5 | Том бүлэг | 10 ба түүнээс олон | Өдрийн нэмэгдэл тооцсон үнийн 85%

## 2. Заагийн шинжилгээ (BVA)

Зааг | Утгууд | Шалгах шилжилт
---|---|---
E1 / E2 | −2, −1, 0, 1 | Алдаанаас үнэгүй тасалбар руу
E2 / E3 | 4, 5, 6, 7 | Анхны төлбөртэй нас
E3 / E4 | 16, 17, 18, 19 | Хүүхдийн үнээс том хүний үнэд
E4 / E5 | 63, 64, 65, 66 | Ахмадын үнэ эхлэх нас
E5 / E6 | 119, 120, 121, 122 | Хүчинтэй хамгийн их нас
F3 / F4 | −1, 0, 1, 2 | Нэг хүнтэй бүлгийг зөвшөөрөх
F4 / F5 | 8, 9, 10, 11 | Яг арван хүнээс хөнгөлөх
F1 / F2 | false, true | Boolean хоёр төлөвт ижил нас, бүлгийн үнийг харьцуулах

## 3. JUnit төлөвлөгөө

Мөр бүр нэг тестийн дуудлага. Насны заагийг тусад нь, бүлэг ба өдрийн нөлөөг 30 настай хүний үнээр шалгана. T31-ийн тооцоо нь 10000 + 2000 = 12000, дараа нь 12000 × 85 / 100 = 10200.

ID | Дуудлага | Хүлээлт | Анги
---|---|---|---
T1 | `basePrice(-2)` | IllegalArgumentException | E1
T2 | `basePrice(-1)` | IllegalArgumentException | E1
T3 | `basePrice(0)` | 0 | E2
T4 | `basePrice(1)` | 0 | E2
T5 | `basePrice(4)` | 0 | E2
T6 | `basePrice(5)` | 0 | E2
T7 | `basePrice(6)` | 5000 | E3
T8 | `basePrice(7)` | 5000 | E3
T9 | `basePrice(16)` | 5000 | E3
T10 | `basePrice(17)` | 5000 | E3
T11 | `basePrice(18)` | 10000 | E4
T12 | `basePrice(19)` | 10000 | E4
T13 | `basePrice(63)` | 10000 | E4
T14 | `basePrice(64)` | 10000 | E4
T15 | `basePrice(65)` | 4000 | E5
T16 | `basePrice(66)` | 4000 | E5
T17 | `basePrice(119)` | 4000 | E5
T18 | `basePrice(120)` | 4000 | E5
T19 | `basePrice(121)` | IllegalArgumentException | E6
T20 | `basePrice(122)` | IllegalArgumentException | E6
T21 | `finalPrice(30, false, -1)` | IllegalArgumentException | E4 F1 F3
T22 | `finalPrice(30, false, 0)` | IllegalArgumentException | E4 F1 F3
T23 | `finalPrice(30, false, 1)` | 10000 | E4 F1 F4
T24 | `finalPrice(30, false, 2)` | 10000 | E4 F1 F4
T25 | `finalPrice(30, false, 8)` | 10000 | E4 F1 F4
T26 | `finalPrice(30, false, 9)` | 10000 | E4 F1 F4
T27 | `finalPrice(30, false, 10)` | 8500 | E4 F1 F5
T28 | `finalPrice(30, false, 11)` | 8500 | E4 F1 F5
T29 | `finalPrice(30, true, 1)` | 12000 | E4 F2 F4
T30 | `finalPrice(30, true, 9)` | 12000 | E4 F2 F4
T31 | `finalPrice(30, true, 10)` | 10200 | E4 F2 F5
T32 | `finalPrice(30, true, 11)` | 10200 | E4 F2 F5
