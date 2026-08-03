# Katalon API & Kafka Testing

## 📌 Deskripsi
Project ini dibuat untuk latihan pengujian:
- RESTful API (Producer = POST, Consumer = GET)
- Kafka (Consumer)

## 📂 Struktur Project
- **Test Cases/**
  - API_Test/
    - Producer_API_TestCase
    - Consumer_API_TestCase
  - Kafka_Test/
    - Kafka_Consumer_TestCase
- **Object Repository/**
  - API_Endpoints/
    - POST_CreateData
    - GET_FetchData
  - Kafka_Topics/
- **Test Suites/**
  - API_TestSuite
  - Kafka_TestSuite
- **Data Files/**
  - sample_dataset.json

## ▶️ Cara Menjalankan
1. Import project ke Katalon Studio.
2. Jalankan Test Suite `API_TestSuite` untuk API:
   - Producer (POST) → membuat data.
   - Consumer (GET) → membaca data.
3. Jalankan Test Suite `Kafka_TestSuite` untuk Kafka:
   - Consumer → membaca pesan dari topic.

## 🛠️ Tools
- Katalon Studio
- JSONPlaceholder API (dummy API untuk latihan)
- Apache Kafka (localhost:9092)

## 📌 Catatan
- Dataset dan database bebas digunakan.
- Pastikan Kafka sudah jalan sebelum menjalankan Kafka Consumer TestCase.
