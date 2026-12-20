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

## 1. Main салбарын хамгаалалт

[Репо](https://github.com/b232270035-oss/lab15) · [Main салбарын дүрэм](https://github.com/b232270035-oss/lab15/rules?ref=refs%2Fheads%2Fmain) · [Эхний CI](https://github.com/b232270035-oss/lab15/actions/runs/50620333237)

- Зөвхөн Pull Request-аар өөрчлөлт оруулна. Ганцаарчилсан хувилбарт шаардлагатай зөвшөөрлийн тоо 0.
- Merge хийхийн өмнө салбар main-тай шинэчлэгдсэн, GitHub Actions-ийн `build` шалгалт амжилттай байх ёстой.
- Main-ийг устгах болон force push хийхийг хориглосон.

[Эхний дөрвөн тест](results/mvn-verify-start.txt) тэнцсэн. Репоны эзэмшигчийн эрхээр main руу шууд push хийхэд GitHub үйлдлийг [татгалзсан](results/direct-push-rejected.txt). Туршилтын коммитыг локал main-аас буцааж, логийг PR #1-ээр оруулсан.

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2. Үржүүлэх ба хуваах

[PR #1](https://github.com/b232270035-oss/lab15/pull/1) · [CI тэнцсэн](https://github.com/b232270035-oss/lab15/actions/runs/50623759576) · [Merge коммит](https://github.com/b232270035-oss/lab15/commit/8655c3e)

**Юу өөрчилсөн бэ?** Calculator-д multiply болон divide нэмсэн. divide нь бүхэл хуваалтын бутархай хэсгийг тэг рүү тасална.

**Яагаад?** Үндсэн дөрвөн үйлдлийг нэг ангид ашиглах боломжтой болгов. Хуваарь тэг байвал IllegalArgumentException шидэж, шалтгааныг монголоор мэдээлнэ.

**Хэрхэн шалгасан бэ?** Үржүүлэхэд эерэг, тэг, сөрөг утга ашигласан. Хуваахад 10 / 2 = 5, −7 / 2 = −3 болохыг шалгаж, тэгээр хуваахад assertThrows хэрэглэв. [Нийт 10 тест тэнцсэн](results/mvn-verify-pr1.txt).

## 3. Кодын шалгалт ба засвар

PR #1-ийг мөрийн сэтгэгдэл оруулахаас өмнө merge хийсэн. [AI-ийн зургаан чиглэлийн шалгалт](review-ai.md)-ын хоёр саналыг тайлангийн салбарт хэрэгжүүлэв. [PR #2-ын шалгалтаар](https://github.com/b232270035-oss/lab15/pull/2#pullrequestreview-6430597901) AI-ийн санал болгосон хоёр асуултыг кодын мөрөнд оруулж, хоёуланг нь 64247ab коммитод зассан.

| Олдвор | Checklist-ийн чиглэл | Шийдвэр ба үндэслэл |
|---|---|---|
| PR #1 · CalculatorTest.java:59 — тэгтэй залгаа хуваариуд дутуу | Зөв байдал | Зассан. 8-ыг −1 ба 1-д хуваахад −8 ба 8 гарахыг шалгаж, тэмдгийн алдааг илрүүлэх боломжтой болгосон. |
| PR #1 · CalculatorTest.java:64 — зөвхөн алдааны төрлийг шалгасан | Тест | Зассан. Алдааны төрлөөс гадна “0-д хуваах боломжгүй” мессежийг шалгав. |
| [PR #2 · Calculator.java:34](https://github.com/b232270035-oss/lab15/pull/2#discussion_r4993328894) — тэг хуваарьтай үед хоёр арга өөр үр дүнтэй | Уншигдах байдал | Зассан. Суурь тэг үед percentOf нь даалгаврын дагуу 0 буцаадаг, divide нь алдаа шиддэгийг Javadoc-д тайлбарласан. |
| [PR #2 · CalculatorTest.java:69](https://github.com/b232270035-oss/lab15/pull/2#discussion_r4993342901) — сөрөг утгын тест дутуу | Тест | Зассан. percentOf(−1, 8) = −12.5 гэж шалгаснаар сөрөг тэмдэг алдагдвал тест унана. |

## 4. Хувь бодох үйлдэл ба CI

[PR #2](https://github.com/b232270035-oss/lab15/pull/2) · [Main-д нэгтгэсний дараах шалгалт](https://github.com/b232270035-oss/lab15/actions/runs/50636947388)

| Коммит | Өөрчлөлт | GitHub Actions | Локал лог |
|---|---|---|---|
| 6c104f2 | Percent_Of, хаалтгүй if, зайгүй операторууд | [Унасан](https://github.com/b232270035-oss/lab15/actions/runs/50625357147) | [Checkstyle 6 зөрчил](results/pr2-1-checkstyle.txt) |
| 424e182 | Нэр, хаалт, зайг зассан | [Унасан](https://github.com/b232270035-oss/lab15/actions/runs/50634138801) | [10 тест тэнцсэн, хамралт 70%](results/pr2-2-coverage.txt) |
| c51200e | Бутархай хувь, тэг суурь, том утгын тест нэмсэн | [Тэнцсэн](https://github.com/b232270035-oss/lab15/actions/runs/50634756264) | [13 тест](results/pr2-3-green.txt) |
| 64247ab | Javadoc ба сөрөг утгын тест нэмсэн | [Тэнцсэн](https://github.com/b232270035-oss/lab15/actions/runs/50636508604) | [14 тест](results/pr2-review.txt) |

### Maven логийн гол мөрүүд

Салбар солиход өмнөх JaCoCo хэмжилт үлдсэн тул 4а алхамд эхний ажиллуулалт 100% гэж гарсан. `mvn -B clean verify` командаар хуучин үр дүнг цэвэрлээд 70%-ийн хэмжилтийг баталгаажуулсан.

Тайлангийн салбарт хуваалтын тестүүдийг өргөтгөсний дараа [15 тест тэнцэж](results/mvn-verify-review.txt), Checkstyle зөрчил илрээгүй. [JaCoCo хэмжилтээр](results/coverage-final.csv) 10 мөр, 4 салаа бүгд хамрагдсан.

## Дүгнэлт

Хуваалтын тестүүд тэнцсэн ч алдааны мессеж өөрчлөгдөхийг илрүүлэхгүй байсныг кодын шалгалтаар олсон. Мөн тэг хуваарьтай үед хоёр арга яагаад өөр үйлдэл хийдгийг тестийн ногоон төлөвөөс ойлгох боломжгүй байв. Энэ ялгааг Javadoc-д тайлбарласнаар код дуудах хүн үр дүнг урьдчилан мэдэх боломжтой болсон. Checkstyle хоёр операторын дөрвөн талд орхисон зайг тус бүрээр нь заасан. JaCoCo арван тест тэнцсэн ч шинэ гурван мөр огт ажиллаагүйг хэмжиж харуулсан. Хэв маяг болон тестийг тусдаа жижиг өөрчлөлтөөр оруулахад шалгалт бүр яагаад унасныг ялгахад хялбар байлаа. Курсын төсөлд ийм дарааллыг хэрэглэж, PR-ыг нэгтгэхээс өмнө хязгаарын утга болон алдааны нөхцөлийг кодын шалгалтаар нягтална.
