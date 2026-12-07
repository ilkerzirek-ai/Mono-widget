# Mono Widget
Android ana ekranı için şeffaf monokrom kısayol listesi.

## v0.1.0
- Uygulama, telefon kişisi ve HTTP(S) web bağlantısı ekleme
- İç içe klasörler, yeniden adlandırma, sıralama, taşıma ve silme
- Kaydırılabilir, şeffaf ve yeniden boyutlandırılabilir ana ekran widget'ı
- Beyaz/siyah simge ve metin; her widget için bağımsız klasör gezinmesi
- Ayar ekranında arama ve uygulama seçicisinde arama
- Veriler yalnız cihazda tutulur; kişi seçimi sistem seçicisiyle yapılır. Arama doğrudan başlatılmaz, telefon numarası çeviriciye açılır.

## Derleme
JDK 17, Gradle 8.9, Android SDK 35 ile `gradle :app:assembleDebug`.
GitHub Actions başarılı olduğunda APK, Actions çalışmasının Artifacts bölümünde bulunur.
Debug APK test içindir; cihaz testleri yapılmadan üretim sürümü sayılmaz.

## Kurulum
APK'yı Android cihazda açın; ana ekrana uzun basın > Widget'lar > Mono Widget.
Widget ayar simgesiyle kısayol ekleyin. Ana ekran üzerinde widget'ı boyutlandırın.

## v0.1.1
15sp liste yazıları, 16sp başlık, çizgisel mono ikonlar, klasör okları, kompakt satırlar ve yeniden boyutlandırmada güncellenen tam yükseklikte liste alanı. Şeffaf arka plan korunur. Test APK imzası farklıysa Android eski sürümü kaldırmayı isteyebilir; kaldırma yerel kısayolları siler. Kalıcı imzalama anahtarı sonraki dağıtımlar için ayrıca kurulmalıdır.
