# 🚀 B-DRL: Behavior-Driven Requirement Language Transpiler

<div align="center">

![Java](https://img.shields.io/badge/Java-JDK%2021+-red.svg)
![Maven](https://img.shields.io/badge/Maven-3.9+-blue.svg)
![ANTLR](https://img.shields.io/badge/ANTLR-4.x-green.svg)
![JUnit](https://img.shields.io/badge/JUnit-5-yellow.svg)

**Transpiler Otomatis untuk Mengubah Spesifikasi Kebutuhan Menjadi Skeleton Code Pengujian**

Sebuah *Domain-Specific Language (DSL)* yang menjembatani *Business Analyst* dan *Developer* dengan mengonversi file **.feature (mirip Gherkin)** menjadi **kode unit test Java (JUnit)** secara otomatis.

</div>

---

## 🎯 Overview

**B-DRL (Behavior-Driven Requirement Language)** adalah proyek implementasi *external DSL* yang dirancang untuk mengotomatisasi proses penerjemahan spesifikasi kebutuhan ke dalam *boilerplate testing code*.

Dalam praktik nyata, spesifikasi bisnis sering kali ditulis dalam bahasa natural yang mudah dipahami manusia, tetapi sulit langsung diterjemahkan ke kode teknis. B-DRL hadir sebagai *jembatan* — membaca file spesifikasi yang deklaratif, melakukan *lexical & syntactic parsing*, lalu menghasilkan struktur kelas dan metode pengujian Java yang siap diimplementasikan.

**Fitur Utama:**

* 🧾 **Human-Readable Input** — Sintaks deklaratif: `Feature`, `Scenario`, `Given`, `When`, `Then`
* ⚙️ **Auto-Transpilation** — Feature → `public class`, Scenario → `@Test method`
* 🧠 **Smart Naming** — Konversi string bebas ke *valid Java CamelCase*
* 🧪 **Boilerplate Injection** — Import JUnit & stub `fail()` sebagai *implementation reminder*

---

## ⚡ Demo: Input vs Output

Contoh bagaimana **B-DRL** mengubah spesifikasi bisnis menjadi kode pengujian:

<table>
<tr>
<th>📄 Input (Login.feature)</th>
<th>💻 Output (AutentikasiPenggunaTest.java)</th>
</tr>
<tr>
<td>

```gherkin
Feature: Autentikasi Pengguna

  Scenario: Login berhasil
    Given pengguna di halaman login
    When input email "admin@test.com"
    Then redirect ke dashboard
```

</td>
<td>

```java
import org.junit.Test;
import static org.junit.Assert.*;

public class AutentikasiPenggunaTest {

    @Test
    public void testLoginBerhasil() {
        // Given pengguna di halaman login
        // When input email "admin@test.com"
        // Then redirect ke dashboard

        // TODO: Implement Logic
        fail("Test belum diimplementasi.");
    }
}
```

</td>
</tr>
</table>

---

## 📋 Prerequisites

Pastikan environment Anda memenuhi kebutuhan berikut:

* **Java JDK 21+**
* **Apache Maven**
* **IDE Java** (IntelliJ IDEA direkomendasikan untuk integrasi ANTLR)

---

## 🛠️ Installation & Usage

### 1️⃣ Clone Repository

```bash
git clone https://github.com/username-anda/BDRLProject.git
cd BDRLProject
```

### 2️⃣ Compile Grammar & Source Code

Perintah ini akan memicu *ANTLR Maven Plugin* untuk menghasilkan **Lexer & Parser** dari grammar `.g4`.

```bash
mvn compile
```

### 3️⃣ Siapkan File Input

Simpan file `.feature` Anda di:

```
src/main/resources/
```

Contoh:

```
src/main/resources/Login.feature
```

### 4️⃣ Jalankan Transpiler

Jalankan class `Main`. File `.java` hasil generasi akan muncul di *root project directory*.

```bash
# Melalui IDE
Run Main.main()

# Atau via JAR (jika dikonfigurasi)
java -jar target/BDRLProject-1.0-SNAPSHOT.jar
```

---

## 📂 Project Structure

Struktur proyek mengikuti standar **Maven Project Layout**:

```text
BDRLProject/
│
├── pom.xml                        # Dependency & build configuration
├── src/
│   ├── main/
│   │   ├── antlr4/                # Grammar definitions
│   │   │   └── org/example/bdrd/
│   │   │       └── BDRL.g4         # 🔥 Core DSL grammar
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── Main.java                  # Driver program
│   │   │       └── TestGeneratorVisitor.java  # Code generation logic
│   │   └── resources/
│   │       └── Login.feature       # Sample input file
└── target/                        # Generated & compiled output
```

---

## 🧠 How It Works (Architecture)

B-DRL mengadopsi **classical compiler pipeline**:

### 🔤 Lexical Analysis (Lexer)

* Memecah *input stream* menjadi token
* Menggunakan **non-greedy text rules** untuk mencegah konflik antara *keyword* dan deskripsi bebas

### 🧩 Syntax Analysis (Parser)

* Menyusun token menjadi *Parse Tree* hierarkis:

```
Program → Feature → Scenario → Step
```

### ⚙️ Semantic Analysis & Code Generation

* Menggunakan **Visitor Pattern** (`TestGeneratorVisitor.java`)
* Visitor menelusuri parse tree dan menghasilkan kode:

| Parse Node | Output               |
| ---------- | -------------------- |
| Feature    | Java Class           |
| Scenario   | @Test Method         |
| Step       | Comment dalam method |

---

## 👥 Authors

Proyek ini dikembangkan sebagai **Tugas Besar Mata Kuliah Programming Language Pragmatics**

📍 **Politeknik Negeri Bandung — 2025**

* **241524035 — Belva Abthal Hidayat**  

* **241524037 — Dayan Restu Anasta**  

* **241524053 — Muhammad Fakhri Widodo**  

---

## 🙏 Acknowledgments

* **Terence Parr** — Creator of ANTLR
* **Gherkin & Cucumber** — BDD syntax inspiration
* **Dosen PLP Polban** — Academic guidance & review

---

<div align="center">

**Made with ☕ and ANTLR by Kelompok B-DRL**

*"Stop writing boilerplate tests. Start describing behaviors."*

</div>
