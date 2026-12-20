# Лаборатори 15 · Git workflow, PR review ба CI

**Д. Дэлгэрмаа · B232270035**

## Ажлын орчин

```text
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-deb13u1-Debian, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 21.0.13.1, vendor: Debian, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.12.118+deb13-amd64", arch: "amd64", family: "unix"
```

[Хувилбарын эх лог](results/versions.txt) · Локал JDK 21 дээр Maven Java 17 хувилбарт зориулж хөрвүүлсэн. GitHub Actions-ийн тохиргоонд Temurin 17 заасан.

## 1. GitHub репо ба main салбар

[Репо](https://github.com/b232270035-oss/lab15) · [GitHub Actions](https://github.com/b232270035-oss/lab15/actions) · [Pull requests](https://github.com/b232270035-oss/lab15/pulls)

Дөрвөн салбарыг GitHub руу push хийсэн. 2026-12-20-ны 19:46-д `main` дээрх starter коммитын шалгалт ногоон харагдсан.

| Салбар | Агуулга |
|---|---|
| [main](https://github.com/b232270035-oss/lab15/tree/main) | Starter төсөл ба CI тохиргоо |
| [feature/multiply-divide](https://github.com/b232270035-oss/lab15/tree/feature/multiply-divide) | Үржүүлэх, хуваах үйлдэл ба 10 тест |
| [feature/percent](https://github.com/b232270035-oss/lab15/tree/feature/percent) | Хувь тооцох үйлдэл, гурван шатны лог ба 13 тест |
| [review/local-report](https://github.com/b232270035-oss/lab15/tree/review/local-report) | AI шалгалтын дараах 14 тест ба тайлан |

GitHub дээр шаардагдах дүрмүүд нь main руу PR-аар өөрчлөлт оруулах, build шалгалтыг заавал тэнцүүлэх, салбарыг main-тай шинэчилсэн байх, force push хориглох, bypass жагсаалтыг хоосон байлгах юм. Хосоор ажиллавал нэг зөвшөөрөл, ганцаарчилсан хувилбарт тэг зөвшөөрөл шаардана. Тайланд хамгаалалтын тохиргоо, шууд push татгалзсан лог, PR бүрийн Checks, хүний review болон merge-ийн нотолгоо хараахан ороогүй.

[Starter шалгалтаар](results/mvn-verify-start.txt) дөрвөн тест тэнцэж, Checkstyle зөрчил илрээгүй.

## 2. Үржүүлэх ба хуваах · 416bba9

**Юу өөрчилсөн бэ?** Calculator-д multiply болон divide нэмсэн. divide нь бүхэл хуваалтын бутархай хэсгийг тэг рүү тасална.

**Яагаад?** Үндсэн дөрвөн үйлдлийг нэг ангид ашиглах боломжтой болгов. Хуваарь тэг байвал IllegalArgumentException шидэж, шалтгааныг монголоор мэдээлнэ.

**Хэрхэн шалгасан бэ?** Үржүүлэхэд эерэг, тэг, сөрөг утга ашигласан. Хуваахад 10 / 2 = 5, −7 / 2 = −3 болохыг шалгаж, тэгээр хуваахад assertThrows хэрэглэв. [Нийт 10 тест тэнцсэн](results/mvn-verify-pr1.txt).

## 3. AI шалгалт ба засвар

[Зургаан чиглэлийн үнэлгээ](review-ai.md) · Доорх хүснэгтэд локал засварыг бүртгэв. Хүний үнэлгээ болон авторын GitHub хариулт хийгдээгүй.

| Олдвор | Checklist-ийн чиглэл | Локал засвар ба үндэслэл |
|---|---|---|
| CalculatorTest.java:59 — хуваарийн тэгтэй залгаа утгууд дутуу | Зөв байдал | divideByNeighborsOfZero тестээр 8 / −1 = −8, 8 / 1 = 8 гэж шалгав. Тэмдгийн алдааг илрүүлнэ. |
| CalculatorTest.java:64 — алдааны мессежийг шалгаагүй | Тест | assertThrows-оос буцсан алдааны мессежийг starter-д заасан “0-д хуваах боломжгүй” утгатай харьцуулав. |

## 4. percentOf ба Maven шалгалтын дараалал

| Коммит | Өөрчлөлт | Локал үр дүн |
|---|---|---|
| 3c46cad | Percent_Of, хаалтгүй if, зайгүй операторууд | [Checkstyle 6 зөрчил](results/pr2-1-checkstyle.txt) |
| 2a4af04 | Нэр, хаалт, зайг зассан | [10 тест тэнцсэн, хамралт 70%](results/pr2-2-coverage.txt) |
| 0757ea3 | 1/8, тэг хуваарь, хоёр ижил том утгыг шалгасан | [13 тест тэнцсэн, BUILD SUCCESS](results/pr2-3-green.txt) |

```text
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[32,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[33,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

Checkstyle нь Maven-ийн validate шатанд ажилладаг. Эхний хувилбар энэ шатанд зогссон учраас JaCoCo-ийн prepare-agent, report, check зорилтууд ажиллаагүй. Хоёр дахь хувилбарт тестүүд хуучин долоон мөрийг хамарсан ч percentOf-ийн гурван мөр ажиллаагүй. Иймээс verify шатанд 7/10 = 70% гарч, 80%-ийн босго хангагдаагүй.

AI шалгалтын дараах [цэвэр угсралтаар](results/mvn-verify-review.txt) 14 тест тэнцэж, Checkstyle 0 зөрчил мэдээлсэн. [JaCoCo-ийн эцсийн хэмжилтээр](results/coverage-final.csv) 10/10 мөр, 4/4 салаа хамрагдсан. Дахин шалгах команд нь `mvn -B clean verify`.

## Дүгнэлт

Анхны арван тест тэнцсэн ч тэгээр хуваахад гарах мессежийг өөрчилбөл тестүүд илрүүлэхгүй байв. AI шалгалтаар энэ дутагдал болон хуваарийн −1, 1 утгын дутуу шалгалтыг олсон. Checkstyle нэг илэрхийлэл дэх хоёр операторын дөрвөн талд зай дутсаныг тус бүрээр нь заасан. JaCoCo тестүүд тэнцсэн үед ч шинэ гурван мөр огт ажиллаагүйг 70%-ийн хэмжилтээр харуулсан. Хэв маяг болон тестийн өөрчлөлтийг тусад нь коммитлоход аль засвар ямар шалгалтад нөлөөлснийг ялгахад хялбар байлаа. Энэ туршилт жижиг өөрчлөлтийн давуу талыг харуулсан ч GitHub дээр хүний review хэр хурдан явагдахыг хэмжээгүй. Курсын төсөлд ийм шалгалтыг ашиглавал автомат хэмжилтээр илрээгүй шаардлагыг review үеэр тусад нь нягтлах боломжтой.
