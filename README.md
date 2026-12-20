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
