# EasyTV 1.0

Startovní projekt Android TV / Google TV aplikace.

## Co obsahuje
- Minimalistické rozhraní EasyTV.
- Navigaci ovladatelnou D-padem i dotykem.
- Připravené závislosti AndroidX Media3 ExoPlayer.
- GitHub Actions workflow pro sestavení APK.

## Sestavení APK pouze pomocí telefonu
1. Otevři repozitář GitHub a kartu Actions.
2. Vyber workflow Build EasyTV APK a spusť jej přes Run workflow.
3. Po úspěšném běhu otevři výsledek a v části Artifacts stáhni EasyTV-debug.
4. Rozbal stažený artefakt a nainstaluj app-debug.apk na kompatibilní Android zařízení.

## Stav
Toto je první základ UI, nikoli hotová streamovací služba. Backend, přihlášení,
správa playlistů, EPG, katalog a streamovací infrastruktura zatím nejsou připojené.
Přidávej pouze vlastní nebo jinak autorizované mediální zdroje. Nikdy nevkládej hesla,
API klíče ani streamovací přístupové údaje přímo do veřejného repozitáře.

## Požadavky
- GitHub Actions pro cloudové sestavení APK.
- JDK 17 a Gradle 8.9 v sestavovacím prostředí.
