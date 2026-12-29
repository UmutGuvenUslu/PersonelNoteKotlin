# 📱 PersonelNoteKotlin

Notları önce cihazda saklayan, ardından sunucuyla eşitleyen Android not uygulaması. Kotlin ve Jetpack Compose ile yazılmıştır; backend'i [PersonelNotes](https://github.com/UmutGuvenUslu/PersonelNotes) projesidir.

![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white)

## Özellikler

- Not ekleme, düzenleme, silme; öncelik ve kategori atama
- Kategoriye göre filtreleme ve sayfalama
- İnternet yokken çalışma: değişiklikler yerelde tutulur, bağlantı gelince gönderilir
- Token ile oturum; yönetici tüm notları görür ve başka kullanıcılara not atayabilir

İlk giriş için sunucu bağlantısı gerekir.

## Eşitleme nasıl çalışır?

```mermaid
flowchart LR
    UI[Compose ekranları] --> VM[ViewModel]
    VM --> Repo[Repository]
    Repo --> Room[(Room)]
    Room -- Flow --> UI
    Repo <-- Retrofit --> API[PersonelNotes API]
    WM[WorkManager] --> Repo
```

Her değişiklik Room'a `senkronMu = false` olarak yazılır ve hemen gönderilmeye çalışılır. Uygulama açıkken dakikada bir, arka planda WorkManager ile 15 dakikada bir eşitleme yapılır. Sunucuda bulunan bir not silinirken önce işaretlenir, sunucu onayladıktan sonra cihazdan kaldırılır.

## Kullanılan teknolojiler

Jetpack Compose (Material 3), ViewModel, Coroutines/Flow, Room, Retrofit + OkHttp, WorkManager, DataStore

## Kurulum

Android Studio ve JDK 17 gerekir.

1. [PersonelNotes](https://github.com/UmutGuvenUslu/PersonelNotes) backend'ini çalıştırın.
2. Bu repoyu klonlayın:

   ```bash
   git clone https://github.com/UmutGuvenUslu/PersonelNoteKotlin.git
   ```

3. `app/src/main/java/com/example/personelnotekotlin/data/RetrofitClient.kt` içindeki `baseUrl` değerini kendi sunucu adresinizle değiştirin. Repodaki adres geçici bir ngrok adresidir.
4. Projeyi Android Studio'da açıp çalıştırın.

## Proje yapısı

```text
app/src/main/java/com/example/personelnotekotlin/
├── MainActivity.kt   Oturum kontrolü ve eşitlemenin başlatılması
├── data/             Room, Retrofit, repository, oturum ve eşitleme
├── screen/           Ekranlar ve ViewModel'lar
└── ui/theme/         Tema
```
