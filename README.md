# 🎬 Kinoteatr: yakuniy mini loyiha (Spring MVC)

**Vazifa:** kinoteatr sayti. Tomoshabin filmni tanlaydi, seansni ochadi va chipta sotib oladi.
Admin film va seans qo'shadi.

- Har bir o'quvchi loyihani **o'zi, to'liq** yozadi. Muddat: **1 hafta**.
- Tayyor holda qanday ishlashini ko'rish uchun 👉 [docs/preview.html](docs/preview.html) faylini brauzerda oching.
- Spring Boot ishlatilmaydi. Ma'lumotlar PostgreSQL'da saqlanadi va `JdbcTemplate` bilan ishlanadi.
  Paket strukturasini o'zingiz tuzasiz.

---

## 1. Jadvallar va ular orasidagi bog'liqlik

```
movies (film)          seances (seans)             tickets (chipta)
─────────────          ───────────────             ────────────────
id  ◄──────────────┐   id  ◄────────────────────┐  id
title              └── movie_id                 └─ seance_id
genre                  start_time                  customer_name
duration_minutes       hall                        phone
age_limit              price                       quantity
poster                 total_seats
```

| Bog'liqlik | Ma'nosi |
|------------|---------|
| `seances.movie_id` → `movies.id` | Bitta filmning **ko'p seansi** bo'ladi |
| `tickets.seance_id` → `seances.id` | Bitta seansga **ko'p chipta** sotiladi |

Ustunlar haqida:
- `genre` quyidagilardan biri bo'ladi: `ACTION`, `COMEDY`, `DRAMA`, `CARTOON`, `HORROR`;
- `hall` quyidagilardan biri bo'ladi: `1-zal`, `2-zal`, `VIP`;
- `quantity`: nechta chipta olingani;
- `poster`: rasm fayli nomi.

Jadvallarni `schema.sql`da yarating, boshlang'ich ma'lumotni esa `data.sql`ga yozing.
Kamida 4 ta film, 5 ta seans (bittasi o'tib ketgan bo'lsin) va 3–4 ta chipta bo'lsin.

---

## 2. API'lar

| # | So'rov | Nima qiladi |
|---|--------|-------------|
| 1 | `GET /movies?genre=COMEDY` | Filmlar ro'yxati, janr bo'yicha filter bilan |
| 2 | `GET /movies/{id}` | Film ma'lumoti va uning seanslari (bo'sh joylar soni bilan) |
| 3 | `GET /movies/poster/{name}` | Poster rasmini qaytaradi |
| 4 | `GET /seances/{id}` | Seans ma'lumoti va chipta sotib olish formasi |
| 5 | `POST /seances/{id}/buy` | Chiptani saqlaydi va seans sahifasiga "Chipta sotildi" xabari bilan qaytadi |
| 6 | `GET /login` | Admin kirish formasi |
| 7 | `POST /login` | Login va parolni tekshiradi |
| 8 | `GET /admin/movies/add` | Yangi film formasi (poster bilan) |
| 9 | `POST /admin/movies/add` | Filmni saqlaydi |
| 10 | `GET /admin/seances/add` | Yangi seans formasi (film tanlanadi) |
| 11 | `POST /admin/seances/add` | Seansni saqlaydi |

**Qoidalar:**
- bo'sh joylar = `total_seats − sotilgan chiptalar soni`;
- joy yetmasa chipta sotilmaydi va **409** sahifa chiqadi;
- o'tib ketgan seansga chipta sotilmaydi va **400** sahifa chiqadi.

---

## 3. Har bir mavzudan nima qilinadi

| Mavzu | Nima qilasiz |
|-------|--------------|
| Java config | XML ishlatilmaydi, `@Configuration` va constructor injection ishlatiladi |
| @Value / SpEL | Kinoteatr nomi, admin login/paroli va baza sozlamalari `application.properties`dan olinadi. Poster papkasi `#{systemProperties['user.home'] + '/cinema-uploads'}` bilan olinadi |
| Bean scope | `@SessionScope` bean oxirgi ko'rilgan 3 ta filmni eslab qoladi va ular `/movies` sahifasida chiqadi |
| Spring JDBC | `JdbcTemplate` va `RowMapper` ishlatiladi. Bo'sh joylar SQL'da `SUM(quantity)` bilan hisoblanadi |
| Thymeleaf | Header fragment ichida yoziladi. Janr `th:switch` bilan, vaqt esa `#temporals.format` bilan chiqadi |
| Validation | Film, seans va chipta formalari `@Valid` bilan tekshiriladi. Xatolar maydon ostida chiqadi |
| File upload | Poster faqat jpg yoki png bo'ladi, hajmi 2 MB gacha. Fayl nomi `UUID` bilan saqlanadi |
| Error handling | `@ControllerAdvice` yoziladi: topilmadi → 404, joy yetmasa → 409, o'tgan seans yoki noto'g'ri fayl → 400 |
| i18n | `uz` va `en` tillari bor, `?lang=en` bilan almashadi |
| Filter | `/admin/**`ga faqat login qilgan admin kiradi |
| Interceptor | Har bir so'rov konsolga `GET /movies — 200 — 12 ms` ko'rinishida loglanadi |
| AOP | Service metodlarining ishlash vaqti loglanadi, chipta sotilganda esa `[AUDIT]` qatori chiqadi |

**Validatsiya:**
- film: nomi bo'sh emas, davomiyligi 30–300;
- seans: vaqti kelajakda, narxi ≥ 10 000, joylar soni 10–100;
- chipta: ism 3–50 harf, telefon `+998XXXXXXXXX`, soni 1–10.

---

## 4. Baholash (100 ball)

| Nima | Ball |
|------|------|
| JDBC va SQL fayllar | 20 |
| Sahifalar va controller'lar | 20 |
| Validation va Error handling | 15 |
| Thymeleaf va i18n | 15 |
| Filter, Interceptor, AOP | 15 |
| File upload, @Value, Bean scope | 10 |
| Kod tozaligi va git | 5 |

**BONUS:** logout, admin uchun sotilgan chiptalar ro'yxati va jami tushum (`SUM`).

**Topshirish:** o'zingizning public GitHub repongizga yuklaysiz, kamida 10 ta commit bilan.
