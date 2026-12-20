# Лаборатори 16 · Кино театрын тасалбарын үнэ

**Э. Мөнх-Очир · B232270022**

F.CSA313 · Программ хангамжийн чанарын баталгаа ба тест

Тестийн төлөвлөгөө, кодын засвар, тайланг бэлтгэхэд AI туслах ашигласан.

## Туршилтын орчин

[Java болон Maven-ийн хувилбар](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.12 (848fbb4bf2d427b72bdb2471c22fced7ebd9a7a1)
Maven home: /opt/homebrew/Cellar/maven/3.9.12/libexec
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
Default locale: en_US, platform encoding: UTF-8
OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
```

## Эхний шалгалт

`TicketPricing` нь наснаас хамаарч нэг тасалбарын суурь үнийг сонгоно. Амралтын өдрийн нэмэгдлийг түрүүлж бодоод, дараа нь бүлгийн хөнгөлөлтийг тооцно.

| Шалгалт | Эхний үр дүн | Нотолгоо |
|---|---|---|
| Checkstyle, JUnit | Загварын зөрчил 0, тэнцсэн тест 8/8 | [Maven](results/mvn-verify-start.txt) |
| JaCoCo | Мөр 18/18, салаа 15/16 | [Хамралт](results/jacoco-start.csv) |
| PIT | 31 өөрчлөлтөөс 23-ыг илрүүлсэн буюу 74% | [Эхний хэмжилт](results/pit-start.txt) |

## Тестийн төлөвлөгөө

[Тестийн загвар](test-design.md)-т насны 6 ангилал, өдөр болон бүлгийн 5 нөхцөлийг ялгаж, 23 тохиолдол төлөвлөсөн. Эхний 8 тестийг хэвээр хадгалсан. [Шинэ тестүүдэд](src/test/java/mn/edu/must/sqat/TicketPricingBoundaryTest.java) хүснэгтийн дугаарыг ашигласан тул алдаа гарсан тохиолдлыг гаралтаас шууд олж болно.

## Илэрсэн гурван алдаа

[Засварын өмнөх шалгалтаар](results/mvn-test-red.txt) 31 тестээс 6 нь унасан. T15–T18 нь нэг тооцооллын алдааг өөр өөр үнээр илрүүлсэн тул тэдгээрийг нэг алдаанд тооцов.

| № | Эх код | Дүрэм ба засвар | Илрүүлсэн тест | Төрөл |
|---|---|---|---|---|
| B1 | [36-р мөр](https://github.com/Hirito572/lab16-sqat/blob/aafe02e3f6de140bad717f23182fc3e3d1f148ed/src/main/java/mn/edu/must/sqat/TicketPricing.java#L36) · `age <= 6` | 5 хүртэлх нас үнэгүй. Нөхцөлийг `age <= 5` болгосноор 6 настай хүүхэд 5 000 ₮ төлнө. | [T04](results/mvn-test-red.txt#L290) · `basePriceAtAgeBoundaries` · `expected: <5000> but was: <0>` | Зааг |
| B2 | [42-р мөр](https://github.com/Hirito572/lab16-sqat/blob/aafe02e3f6de140bad717f23182fc3e3d1f148ed/src/main/java/mn/edu/must/sqat/TicketPricing.java#L42) · `age > 65` | Ахмадын тариф 65 наснаас эхлэх тул `age >= 65` болгосон. | [T08](results/mvn-test-red.txt#L291) · `basePriceAtAgeBoundaries` · `expected: <4000> but was: <10000>` | Зааг |
| B3 | [55-р мөр](https://github.com/Hirito572/lab16-sqat/blob/aafe02e3f6de140bad717f23182fc3e3d1f148ed/src/main/java/mn/edu/must/sqat/TicketPricing.java#L55) · `price / 20` | 20-д хуваахад 5 хувь гарч байсан. Үнэ дээр `price / 5` буюу 20 хувийг нэмнэ. | [T15](results/mvn-test-red.txt#L292) · `pricePerTicketByDayAndGroup` · `expected: <12000> but was: <10500>` | Хувийн тооцоо |

| Нэмэгдлийн алдаа давтагдсан нөхцөл | Тестийн гаралт |
|---|---|
| 30 нас, 10 хүн | [T16](results/mvn-test-red.txt#L293) · `pricePerTicketByDayAndGroup` · `expected: <10200> but was: <8925>` |
| 12 нас, 11 хүн | [T17](results/mvn-test-red.txt#L294) · `pricePerTicketByDayAndGroup` · `expected: <5100> but was: <4462>` |
| 70 нас, 1 хүн | [T18](results/mvn-test-red.txt#L295) · `pricePerTicketByDayAndGroup` · `expected: <4800> but was: <4200>` |

T16-д 10 000 ₮ дээр 500 ₮ нэмээд хөнгөлөхөд 8 925 ₮ гарч байв. Зөв нэмэгдэл 2 000 ₮ тул 12 000 × 0.85 = 10 200 ₮ болно. Хөнгөлөлтийн томьёог өөрчлөх шаардлага гараагүй.

[Эхний CI шалгалт](https://github.com/Hirito572/lab16-sqat/actions/runs/50618926444) унасан. [Засварын дараа](results/mvn-verify-fixed.txt) 31 тест бүгд тэнцсэн. [JaCoCo](results/jacoco-fixed.csv) 18 мөр, 16 салааг бүгдийг нь хамарсан.

## Үндсэн салбарын хамгаалалт

`main` салбарт шууд өөрчлөлт оруулахад GitHub `GH013` алдаагаар татгалзсан. Өөрчлөлтийг pull request-ээр оруулж, GitHub Actions-ийн `build` шалгалтыг давсны дараа нэгтгэнэ.

[Хамгаалалтын дүрэм](https://github.com/Hirito572/lab16-sqat/rules?ref=refs%2Fheads%2Fmain) · [Татгалзсан хариу](results/direct-push-rejected.txt)

## Шалгалтыг давтах

JDK 17 болон Maven суусан орчинд төслийн үндсэн хавтсаас дараах командуудыг ажиллуулна.

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

Эхний команд кодын хэв маяг, нэгжийн тест болон мөрийн хамралтыг шалгана. Бүх тест тэнцсэний дараа хоёр дахь командыг ажиллуулж, PIT-ийн тайланг `target/pit-reports/index.html` файлаас үзнэ.
