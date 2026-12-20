Оюутан : С. Энхбаяр /b232270153/

# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

## Ажилласан орчин

Windows дээр WSL2 Ubuntu ашиглаж, Java 17 болон Maven дээр ажиллуулсан.

```text
openjdk version "17.0.20.1" 2026-08-18
OpenJDK Runtime Environment (build 17.0.20.1+1-1-24.04-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.20.1+1-1-24.04-Ubuntu, mixed mode, sharing)
Apache Maven 3.8.7
Maven home: /usr/share/maven
Java version: 17.0.20.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.6.87.2-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

[Хувилбарын бүрэн гаралт](results/versions.txt)

## Ажлын зорилго

Кино театрын тасалбарын үнийг тооцдог TicketPricing классыг спецификацитай тулгаж шалгасан. EP, BVA аргаар тест дизайн гаргаж, нуугдсан алдаануудыг илрүүлэн засаж, тестийн хамралт болон mutation score-г хэмжсэн. Өөрчлөлтүүдийг GitHub-ийн хамгаалагдсан main branch болон Pull Request урсгалаар нэгтгэсэн.

## 1. Эхний үр дүн

| Үзүүлэлт | Starter |
|---|---:|
| JUnit тест | 8/8 тэнцсэн |
| Checkstyle зөрчил | 0 |
| JaCoCo шугамын хамралт | 18/18 (100%) |
| JaCoCo салаалалтын хамралт | 15/16 (93.75%) |
| PIT mutation score | 23/31 (74%) |

Эхлэлийн тестүүд бүгд тэнцсэн боловч PIT-ийн үүсгэсэн 31 mutant-аас 8 нь амьд үлдсэн.

- [Maven verify](results/mvn-verify-start.txt)
- [JaCoCo CSV](results/jacoco-start.csv)
- [PIT starter](results/pit-start.txt)

## 2. Тест дизайн

`basePrice`-ийн насны хүчинтэй болон хүчингүй утгуудыг 6 анги, `finalPrice`-ийн амралтын өдөр болон бүлгийн хэмжээг 5 нэмэлт ангид хуваасан. Насны 0, 5/6, 17/18, 64/65, 120/121 зааг, бүлгийн 0/1 болон 9/10 зааг дээрх хоёр талын утгуудыг сонгосон. Ингээд 37 шинэ тестийн тохиолдлыг төлөвлөсөн.

- [EP, BVA болон тестийн төлөвлөгөө](test-design.md)
- [Тест дизайн хийсэн commit](https://github.com/Bayraa12/F.CSA313_lab16/commit/acfd0faf407f6c569687d6fca7729a00f4645c4e)

## 3. GitHub репо болон main branch хамгаалалт

Main branch-д өөрчлөлт оруулахын тулд PR нээж, `build` шалгалтад заавал тэнцэх шаардлагатай. Force push хийхийг хориглосон, bypass жагсаалт хоосон. Туршилтаар main руу шууд push хийхэд GitHub GH013 алдаагаар татгалзсан.

CI нь Java 17 дээр `mvn -B verify` ажиллуулж Checkstyle, JUnit, JaCoCo-ийн 80%-ийн босго гэсэн гурван шалгалтыг хийдэг.

- [Main ruleset](https://github.com/Bayraa12/F.CSA313_lab16/rules/30047964)
- [Шууд push татгалзсан үр дүн](results/direct-push-rejected.txt)

## 4. PR #1 — Тестээр илрүүлсэн алдаа, засвар

Эхний 8 тестийг хадгалаад 37 шинэ тохиолдлыг параметртэй JUnit тестээр нэмсэн. Ингэснээр нийт 45 тестээс 8 нь унаж, кодын гурван өөр алдааг илрүүлсэн.

| № | Мөр/код (starter) | Спецификаци | Тестийн үр дүн | Төрөл |
|---|---|---|---|---|
| 1 | 36: `age <= 6` | 6 настай хүүхэд 5000 ₮ төлнө | `basePriceAtBoundaries`, age=6: `expected: <5000> but was: <0>` | Заагийн алдаа |
| 2 | 42: `age > 65` | Ахмадын үнэ 65 наснаас эхэлж 4000 ₮ байна | `basePriceAtBoundaries`, age=65: `expected: <4000> but was: <10000>` | Заагийн алдаа |
| 3 | 55: `price + price / 20` | Амралтын өдрийн нэмэгдэл суурь үнийн 20% | `finalPriceMatchesSpecification`, age=30, weekend=true, groupSize=1: `expected: <12000> but was: <10500>` | Тооцооллын алдаа |

Алдаа бүрийг тусдаа commit-оор зассан.

| № | Зассан код | Commit |
|---|---|---|
| 1 | `age <= 5` | `cb070b4` |
| 2 | `age >= 65` | `5c4fcb2` |
| 3 | `price + price * 20 / 100` | `0295567` |

Засварын дараа 45/45 тест тэнцэж, Checkstyle зөрчил 0 болсон. JaCoCo шугамын хамралт 18/18 (100%), салаалалтын хамралт 16/16 (100%) гарсан.

- [Улаан тестийн үр дүн](results/mvn-test-red.txt)
- [Засварын дараах ногоон тестийн үр дүн](results/mvn-verify-fixed.txt)
- [Улаан CI](https://github.com/Bayraa12/F.CSA313_lab16/actions/runs/50634806529) → [Ногоон CI](https://github.com/Bayraa12/F.CSA313_lab16/actions/runs/50634966406)
- [PR #1](https://github.com/Bayraa12/F.CSA313_lab16/pull/1)

### Code review

`review-checklist.md`-ийн зургаан чиглэлээр PR #1-ийг шалгасан. Насны зааг, үнийн нэмэгдлийн томьёо болон яг утга шалгасан assertion дээр гурван inline review сэтгэгдэл бичсэн.

- [Review checklist](review-checklist.md)
- [PR #1 review](https://github.com/Bayraa12/F.CSA313_lab16/pull/1#pullrequestreview-6430580307)

## 5. PR #2 — Mutation testing

PIT 1.16.1-ийн STRONGER mutator тохиргоогоор эхний болон засварын дараах тестүүдийн чанарыг хэмжсэн.

| Хэмжилт | Generated | Killed | Survived | Mutation score |
|---|---:|---:|---:|---:|
| [Starter](results/pit-start.txt) | 31 | 23 | 8 | 74% |
| [PR #2 өмнөх](results/pit-before.txt) | 32 | 32 | 0 | 100% |
| [PR #2 дараах](results/pit-after.txt) | 32 | 32 | 0 | 100% |

Starter-ийн 8 амьд mutant-аас 5 нь заагийн нөхцөл өөрчлөх төрлийнх байсан. Насны болон бүлгийн хэмжээний заагийг хоёр талаас нь шалгаснаар энэ төрлийн өөрчлөлтүүдийг илрүүлсэн. Амралтын өдөр, бүлгийн хөнгөлөлтийн яг дүнг шалгасан тестүүд арифметик өөрчлөлтийг мөн барьсан.

Засварын дараах эхний PIT ажиллуулалтаар бүх 32 mutant устсан. Амралтын өдрийн нэмэгдлийн шинэ томьёонд үржүүлэх үйлдэл орсон тул MathMutator 4-өөс 5 болж, нийт mutant-ийн тоо нэгээр нэмэгдсэн. Амьд үлдсэн mutant байхгүй учир нэмэлт тест оруулах шаардлага гараагүй. Цэвэр build хийж 45 тестээ дахин ажиллуулаад PIT хэмжилтийг давтахад мөн 32/32 буюу 100% гарсан.

- [PR #2](https://github.com/Bayraa12/F.CSA313_lab16/pull/2)
- [PR #2 ногоон CI](https://github.com/Bayraa12/F.CSA313_lab16/actions/runs/50637083485)

## Ажиллуулах команд

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

JaCoCo-ийн HTML тайлан `target/site/jacoco/index.html`, PIT-ийн тайлан `target/pit-reports/index.html` дээр үүснэ.

## Дүгнэлт

Энэ лабораторид тест бичихээсээ өмнө тасалбарын үнийн спецификацийг уншиж, оролтуудыг EP болон BVA аргаар ангилсан. EP аргаар ямар ямар нас, бүлгийн хэмжээ хүчинтэй болохыг тодорхойлсон. BVA аргаар 6 настай хүүхэд болон 65 настай ахмадын үнийн нөхцөл буруу байсныг илрүүлсэн. Амралтын өдрийн үнийг яг дүнгээр нь шалгах тестээр 20%-ийн оронд 5% нэмэгдэл тооцож байсныг олсон. Starter-ийн 8 тест ихэвчлэн насны ангиудын дундаас утга авсан, мөн нэмэгдлийн яг дүнг шалгаагүй учир алдаануудыг барьж чадаагүй. Хамралт 100% байсан ч эхний mutation score 74% гарсан нь тест кодын алдааг илрүүлж байгаа эсэхийг давхар хэмжих хэрэгтэйг харуулсан. Заагийн болон яг үр дүнг шалгадаг тестүүдээ нэмсний дараа mutation score 100% болсон. Pull Request-ээр эхлээд тестээ улаан болгож, дараа нь алдаа бүрийг тусдаа commit-оор засахад аль өөрчлөлт ямар асуудлыг шийдсэнийг харахад ойлгомжтой байлаа. Цаашид бодит төсөл дээр тестийн дизайнаа эрт гаргаж, CI шалгалт болон code review-д оруулсны дараа үндсэн branch-даа нэгтгэх энэ аргыг хэрэглэж болно.
