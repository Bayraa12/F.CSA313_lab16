# Лаб 16 — Тест дизайн

TicketPricing.java-ийн Javadoc дээрх спецификацийг ашиглан оролтын утгуудыг ангилж, зааг дээр нь шалгах тестүүдийг төлөвлөв. Үнэ бүрийг шаардлагад өгсөн хувь, нөхцөлөөр тооцсон.

## 1. Equivalence partitioning (EP) — ангиуд

`basePrice(age)`-ийн хүчинтэй болон хүчингүй оролтууд:

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод нас | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 ₮ |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 ₮ |
| E4 | Том хүн | 18 <= age <= 64 | 10000 ₮ |
| E5 | Ахмад | 65 <= age <= 120 | 4000 ₮ |
| E6 | Хүчингүй дээд нас | age > 120 | IllegalArgumentException |

`finalPrice(age, weekend, groupSize)` нь дээрх насны ангиуд болон дараах нэмэлт нөхцөлүүдтэй.

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | Ажлын өдөр | weekend = false | Нэмэгдэлгүй |
| F2 | Амралтын өдөр | weekend = true | Суурь үнэ 20% нэмэгдэнэ |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Энгийн бүлэг | 1 <= groupSize <= 9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | Нэмэгдлийн дараах үнээс 15% хасна |

## 2. Boundary value analysis (BVA) — зааг утгууд

Хоёр ангийн зааг бүрийн яг өмнөх, зааг дээрх болон дараах утгыг сонгов.

| Зааг | Тестлэх утгууд | Яагаад |
|---|---|---|
| E1 / E2: -1 / 0 | -2, -1, 0, 1 | Хүчингүй наснаас хүчинтэй нас руу шилжинэ |
| E2 / E3: 5 / 6 | 4, 5, 6, 7 | Үнэгүй тасалбараас 5000 ₮ болж өөрчлөгдөнө |
| E3 / E4: 17 / 18 | 16, 17, 18, 19 | Хүүхдийн болон том хүний үнэ солигдоно |
| E4 / E5: 64 / 65 | 63, 64, 65, 66 | Ахмадын хөнгөлөлт 65 наснаас эхэлнэ |
| E5 / E6: 120 / 121 | 119, 120, 121, 122 | Хамгийн их зөвшөөрсөн нас болон хүчингүй нас |
| F3 / F4: 0 / 1 | -1, 0, 1, 2 | Бүлгийн хэмжээ хүчинтэй болох зааг |
| F4 / F5: 9 / 10 | 8, 9, 10, 11 | Бүлгийн 15%-ийн хөнгөлөлт эхлэх зааг |
| F1 / F2 | false, true | Амралтын өдрийн 20%-ийн нэмэгдлийг шалгана |

## 3. Тестийн төлөвлөгөө

Эхлэлийн 8 тестийг регрессийн тест болгон хадгална. Доорх мөр бүр шинээр нэмэх нэг тестийн тохиолдол болно. Нас болон бүлгийн хэмжээний олон утгыг параметртэй тестээр шалгана.

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|---|---|---|---|
| T01 | basePrice(-2) | IllegalArgumentException | E1, BVA |
| T02 | basePrice(-1) | IllegalArgumentException | E1, BVA |
| T03 | basePrice(0) | 0 | E2, BVA |
| T04 | basePrice(1) | 0 | E2, BVA |
| T05 | basePrice(4) | 0 | E2, BVA |
| T06 | basePrice(5) | 0 | E2, BVA |
| T07 | basePrice(6) | 5000 | E3, BVA |
| T08 | basePrice(7) | 5000 | E3, BVA |
| T09 | basePrice(16) | 5000 | E3, BVA |
| T10 | basePrice(17) | 5000 | E3, BVA |
| T11 | basePrice(18) | 10000 | E4, BVA |
| T12 | basePrice(19) | 10000 | E4, BVA |
| T13 | basePrice(63) | 10000 | E4, BVA |
| T14 | basePrice(64) | 10000 | E4, BVA |
| T15 | basePrice(65) | 4000 | E5, BVA |
| T16 | basePrice(66) | 4000 | E5, BVA |
| T17 | basePrice(119) | 4000 | E5, BVA |
| T18 | basePrice(120) | 4000 | E5, BVA |
| T19 | basePrice(121) | IllegalArgumentException | E6, BVA |
| T20 | basePrice(122) | IllegalArgumentException | E6, BVA |
| T21 | finalPrice(30, false, -1) | IllegalArgumentException | F3, BVA |
| T22 | finalPrice(30, false, 0) | IllegalArgumentException | F3, BVA |
| T23 | finalPrice(30, false, 1) | 10000 | F1, F4, BVA |
| T24 | finalPrice(30, false, 2) | 10000 | F1, F4, BVA |
| T25 | finalPrice(30, false, 8) | 10000 | F1, F4, BVA |
| T26 | finalPrice(30, false, 9) | 10000 | F1, F4, BVA |
| T27 | finalPrice(30, false, 10) | 8500 | F1, F5, BVA |
| T28 | finalPrice(30, false, 11) | 8500 | F1, F5, BVA |
| T29 | finalPrice(30, true, 1) | 12000 | F2, F4 |
| T30 | finalPrice(30, true, 9) | 12000 | F2, F4, BVA |
| T31 | finalPrice(30, true, 10) | 10200 | F2, F5, BVA |
| T32 | finalPrice(30, true, 11) | 10200 | F2, F5, BVA |
| T33 | finalPrice(12, true, 10) | 5100 | E3, F2, F5 |
| T34 | finalPrice(70, true, 10) | 4080 | E5, F2, F5 |
| T35 | finalPrice(3, true, 10) | 0 | E2, F2, F5 |
| T36 | finalPrice(-1, false, 1) | IllegalArgumentException | E1, F4 |
| T37 | finalPrice(121, false, 1) | IllegalArgumentException | E6, F4 |

T31-ийн хүлээгдэх үр дүнг 10000 × 1.20 × 0.85 = 10200 ₮ гэж тооцсон. Бүлгийн хөнгөлөлтийг амралтын өдрийн нэмэгдлийн дараах үнээс бодно. Насны үнэ өөрчлөгддөг заагууд, бүлгийн хөнгөлөлт эхлэх хэмжээ, 20%-ийн нэмэгдлийн яг дүнг шалгах нь энэ тест дизайны гол зорилго юм.
