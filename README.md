# Quiz Grader

![CI](https://github.com/Ceritanya-Setim/finalProject_Quiz-Grader/actions/workflows/ci.yml/badge.svg?branch=refactor)

Penilai kuis: pilihan ganda, benar/salah, isian singkat, multi-select, dan angka (dengan toleransi).

## Build dan test
Butuh JDK 21 dan Maven (atau buka di IntelliJ).

    mvn test

## Menjalankan
    mvn compile
    java -cp target/classes Grader

## Desain
`Grader` menghitung skor dan grade. Tiap tipe soal adalah subclass `Question` yang menilai dirinya sendiri lewat `isCorrect`.
Tipe baru: buat satu subclass, satu nilai `QuestionType`, dan satu baris di `Question.of`.
