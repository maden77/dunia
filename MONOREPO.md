# Monorepo `maden77/dunia`

Gabungan mandiri beberapa repositori OsmAnd ke satu repo, meniru tata letak workspace resmi (folder `android`, `resources`, `core`, `core-legacy` bersaudara di root).

| Folder | Upstream | Commit snapshot |
|---|---|---|
| `android/` | https://github.com/osmandapp/OsmAnd (master) | `58d35ac51a67cb14c81616ed38229d6e296148ca` |
| `resources/` | https://github.com/osmandapp/OsmAnd-resources (master) | `cd52929ab679526bd9d5e86d5cc7e44b03c6ab51` |
| `core/` | https://github.com/osmandapp/OsmAnd-core (master) | `fc8e11fbb6ea0d8ffb20f64ef1c3297ba20ed301` |
| `core-legacy/` | https://github.com/osmandapp/OsmAnd-core-legacy (master) | `bb04009adc46fffe1544ec5d4f319cfc8a2dfac3` |

Tanggal import: 2026-12-20. Status di GitHub: **bukan fork** (`fork: false`, tidak ada parent/source repository).

## Kenapa tata letak ini

Path relatif di skrip build tetap valid tanpa pengubahan:

- `android/OsmAnd/build-common.gradle` memakai `../../resources/...`
- `android/OsmAnd/build.gradle` memakai `../../core/wrappers/android/...`
- `android/OsmAnd/jni/Android.mk` memakai `core-legacy/targets/android`

Karena `android/OsmAnd/../../resources` = `resources/`, struktur ini sama dengan manifest `repo` resmi.

## Build ringkas

```bash
export ANDROID_HOME=/path/to/Android/sdk
export ANDROID_SDK=/path/to/Android/sdk
export ANDROID_NDK=/path/to/android-ndk-23

cd android/OsmAnd
../gradlew assembleNightlyFreeLegacyFatDebug
```

APK keluaran: `android/OsmAnd/build/outputs/apk/nightlyFreeLegacyFat/debug/OsmAnd-nightlyFree-legacy-fat-debug.apk`.
Panduan lengkap: dokumentasi resmi OsmAnd (lihat `android/README.md`) dan berkas panduan build yang dibuat terpisah.

## Lisensi

Distribusi ulang mengikuti lisensi upstream. Berkas `android/LICENSE` (GPLv3) dan atribusi `android/AUTHORS.md` tidak dihapus; `resources/` juga membawa LICENSE-nya masing-masing.
