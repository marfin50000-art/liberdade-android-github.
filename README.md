# Liberdade Android - GitHub Actions APK Builder

Project Android minimal untuk menghasilkan APK debug secara otomatis melalui GitHub Actions.

## Cara build di GitHub
1. Buat repository baru di GitHub.
2. Upload seluruh isi folder project ini ke repository (termasuk folder `.github`).
3. Buka tab **Actions**.
4. Pilih workflow **Build Android APK**, lalu tekan **Run workflow**. Workflow juga berjalan otomatis setiap push ke branch `main`.
5. Setelah selesai, buka hasil workflow dan unduh artifact **liberdade-apk**. Ekstrak ZIP artifact untuk mendapatkan `app-debug.apk`.

## Catatan keamanan
File shell yang diberikan terdeteksi meminta root (`su`) dan mengekstrak lalu menjalankan binary ELF ARM64 di background, kemudian membuka paket Free Fire. Project ini sengaja tidak mengemas atau menjalankan binary tersebut. APK yang dihasilkan adalah kerangka aplikasi Android aman, bukan konversi fungsional dari script root. Jangan menjalankan binary yang belum diaudit pada perangkat utama.
