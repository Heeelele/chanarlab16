# Лаб 16 · Кино театрын тасалбарын үнэ

**С.Төгөлдөр · B232270801**  
F.CSA313 · Ганцаарчилсан хувилбар

## Орчин

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8)
Maven home: C:\Users\Dell\Tools\apache-maven-3.10.2
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot
Default locale: en_US, platform encoding: Cp1252, time zone: Asia/Ulaanbaatar
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Тестийн дизайн ба гүйцэтгэл

[Тестийн дизайн](test-design.md) нь насны зургаан анги, өдрийн хоёр төлөв, бүлгийн гурван ангийг хамарна. [Дизайны commit](https://github.com/Heeelele/chanarlab16/commit/10736e4) нь [JUnit тестийн commit](https://github.com/Heeelele/chanarlab16/commit/f725af7)-оос өмнө хийгдсэн. Төлөвлөгөөний T1–T32 дугаар нь параметрт тестийн алдааны мессежид гарна.

| Үе | Үр дүн | Нотолгоо |
|---|---|---|
| Starter | 8 тест тэнцсэн, 18/18 мөр, 15/16 салаа | [Maven](results/mvn-verify-start.txt), [JaCoCo](results/jacoco-start.csv) |
| PR #1, засварын өмнө | 40 тестээс 6 унасан | [Тестийн лог](results/mvn-test-red.txt), [улаан build](https://github.com/Heeelele/chanarlab16/actions/runs/50622645223/job/156203528997) |
| PR #1, засварын дараа | 40 тест тэнцсэн | [Maven](results/mvn-verify-fixed.txt), [ногоон build](https://github.com/Heeelele/chanarlab16/actions/runs/50623371751/job/156205799306) |

## Илэрсэн гурван алдаа

Мөрийн дугаарууд [анхны TicketPricing.java](https://github.com/Heeelele/chanarlab16/blob/4bcc536/src/main/java/mn/edu/must/sqat/TicketPricing.java)-тай таарна. Бүх засварт JUnit-ийн хүлээлт хэвээр үлдсэн.

№ | Мөр ба анхны код | Спецификаци | Илрүүлсэн тест ба бодит гаралт | Төрөл
---|---|---|---|---
1 | 36 · `age <= 6` | 5 хүртэл үнэгүй, 6 наснаас 5000₮ | basePriceAtBoundaries · T7 · `expected: <5000> but was: <0>` | Дээд зааг
2 | 42 · `age > 65` | 65 наснаас 4000₮ | basePriceAtBoundaries · T15 · `expected: <4000> but was: <10000>` | Доод зааг
3 | 55 · `price + price / 20` | Амралтаар 20% нэмээд шаардлагатай бол 15% хөнгөлнө | finalPriceAtBoundaries · T29, T30 · `expected: <12000> but was: <10500>` · T31, T32 · `expected: <10200> but was: <8925>` | Хувийн тооцоо

Гурав дахь алдаа дөрвөн кейст нөлөөлсөн. 10000₮ дээр 500₮ нэмсэн тул хөнгөлөлттэй дүн ч 10500 × 85 / 100 = 8925₮ болж зөрсөн.

## GitHub ба review

[Main хамгаалалт](https://github.com/Heeelele/chanarlab16/rules/30044543) нь шинэчлэгдсэн салбар, PR, амжилттай `build` шаардана. Ганцаарчилсан review тул шаардах approval 0. Хамгаалалтыг алгасах эрхгүй, force push хориглосон. [Шууд push хийх туршилт](results/direct-push-rejected.txt) дээр `GH013: Repository rule violations found for refs/heads/main.` гарсан.

[PR #1](https://github.com/Heeelele/chanarlab16/pull/1) дээрх өөрийн review-ийн хоёр санал нь [5 ба 6 насны зааг](https://github.com/Heeelele/chanarlab16/pull/1#discussion_r4992882980) болон [амралтын өдрийн яг үнэ](https://github.com/Heeelele/chanarlab16/pull/1#discussion_r4992882985)-д хамаарна.

Засвар бүр зөвхөн TicketPricing.java файлыг өөрчилсөн. [6c1451e](https://github.com/Heeelele/chanarlab16/commit/6c1451e) дээр үнэгүй насыг 5 хүртэл, [64ad8c2](https://github.com/Heeelele/chanarlab16/commit/64ad8c2) дээр ахмадын насыг 65-аас тооцов. [aea5ad3](https://github.com/Heeelele/chanarlab16/commit/aea5ad3) дээр үнийн тавны нэгийг нэмэв. Суурь үнэ бүр 5-д хуваагддаг тул бүхэл хуваалтаар үлдэгдэл гарахгүй. [Засварын дараах JaCoCo](results/jacoco-fixed.csv) тайланд 18/18 мөр, 16/16 салаа хамрагдав.

## PIT ба нэмэлт тестүүд

[PR #2](https://github.com/Heeelele/chanarlab16/pull/2) дээр `mvn -B test-compile org.pitest:pitest-maven:mutationCoverage` командаар PIT ажиллуулав.

Үе | Үүсгэсэн | Илрүүлсэн | Амьд үлдсэн | Оноо
---|---:|---:|---:|---:
[Starter](results/pit-start.txt) | 31 | 23 | 8 | 74%
[PR #1-ийг нэгтгэсний дараа](results/pit-before.txt) | 31 | 31 | 0 | 100%
[Нэмэлт тестийн дараа](results/pit-after.txt) | 31 | 31 | 0 | 100%

Оноо PR #1-ийн үеэр 26 нэгж хувиар өссөн. Энэ хугацаанд тест болон үйлдвэрлэлийн код хоёулаа өөрчлөгдсөн. PR #2 эхлэхэд амьд мутант үлдээгүй тул нэмэлт тестээр оноо өсөх боломжгүй байв.

- Насны зөвшөөрөгдөх 0, 120 болон хүчингүй 121 утгууд дээд хязгаарыг арилгах, харьцуулалт өөрчлөх зэрэг алдааг илрүүлнэ.
- 5/6, 17/18, 64/65 насны хослолууд зааг нэгээр шилжихэд аль нэг талын үнийг зөрүүлнэ.
- Амралтын өдрийн үнийг яг дүнгээр шалгахад хуваах үйлдлийг үржихээр сольсон өөрчлөлт илэрнэ.
- 9 хүний үнийг 10000₮ гэж шалгаснаар бүлгийн хөнгөлөлтийг үргэлж тооцдог өөрчлөлтийг илрүүлнэ.

### Нэмэлт туршилт

[TicketPricingPropertyTest](src/test/java/mn/edu/must/sqat/TicketPricingPropertyTest.java) дотор 0–120 нас, өдрийн хоёр төлөв тус бүрд 10–10000 хүний бүлгээс 20 удаа сонгосон. Давтан ажиллуулахад ижил утга гарахаар Random-д 20261220 өгсөн. Нийт 121 × 2 × 20 = 4840 тохиолдолд үнэ сөрөг болохгүй, нэг хүний үнээс хэтрэхгүй, 100 × хөнгөлсөн үнэ = 85 × анхны үнэ байхыг шалгав. Үнэгүй тасалбар болон хүчингүй насны шалгалтыг тусад нь нэмсэн. [JUnit-ийн 43 тест тэнцсэн](results/mvn-verify-properties.txt).

## Дүгнэлт

Эхний найман тест бүх мөрийг ажиллуулсан ч насны ангилал солигдох хоёр заагийн алдааг илрүүлээгүй.
EP аргаар ижил үнэтэй наснуудыг бүлэглэж, BVA аргаар 5 ба 6, 64 ба 65 насыг хослуулж шалгахад аль утга буруу ангилагдсан нь тодорхой болсон.
Үнэ өссөн эсэхийг л шалгахад 5 хувийн нэмэгдэл ч тэнцэж байв.
Хамгийн үр өгөөжтэй нь хүлээгдэх үнийг урьдчилан тооцож яг дүнгээр нь шалгасан явдал байлаа.
Ингэснээр 12000₮ болон 10200₮ байх ёстой дөрвөн тохиолдлын зөрүүг нэг томьёонд хамааруулж чадсан.
Мөрийн хамралт 100% байхад PIT-ийн 31 өөрчлөлтөөс 8 нь амьд үлдсэн нь код ажилласан ч буруу үр дүнг тест анзаарахгүй өнгөрч болдгийг харуулсан.
Дараагийн төсөлд хэрэгжүүлэлтээс өмнө шаардлагаас EP, BVA хүснэгт гаргаж, зааг бүрд тодорхой хүлээлт бичнэ.
Хамралтын босгыг доод шалгуур болгон ашиглаж, чухал модулийн CI-д PIT ажиллуулна.
PR review хийхдээ амьд үлдсэн мутант бүрийг шалгаж, тестийн хүлээлт ямар алдааг илрүүлж чадахыг хамтран хэлэлцэнэ.

## Оролцоо

Оюутан заагийн аргыг сонгож, насны хязгаар болон хувийн тооцоог тайлбарлан, review-ийн санал, дүгнэлтийн үндэслэлийг өгсөн. Codex хүснэгт, Java код, тест, тайланг боловсруулж, локал шалгалт болон GitHub үйлдлүүдийг гүйцэтгэсэн.
