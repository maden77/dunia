# Dunia — salinan mandiri (standalone mirror) OsmAnd

Repo ini adalah salinan mandiri dari proyek upstream **OsmAnd**.
Status di GitHub: **bukan fork** (`fork: false`); tidak ada parent/source repository.

- Upstream: https://github.com/osmandapp/OsmAnd
- Commit snapshot: `58d35ac51a67cb14c81616ed38229d6e296148ca` (2026-12-19)
- Tanggal mirror: 2026-12-20

## Catatan distribusi

- Berkas `LICENSE` (GPLv3) dan `AUTHORS.md` dari upstream dipertahankan. Distribusi ulang kode ini tetap mengikuti ketentuan lisensi tersebut.
- Referensi Pull Request upstream (`refs/pull/*`) tidak disertakan karena namespace tersebut dikelola otomatis oleh GitHub.
- Build Android penuh tidak hanya bergantung pada repo ini: dibutuhkan repositori pendamping (mis. `OsmAnd-core`, `OsmAnd-resources`, `OsmAnd-core-legacy`) sesuai manifest resmi. Langkah build ada di dokumentasi resmi OsmAnd:
  - Setup environment: https://www.osmand.net/docs/technical/build-osmand/setup-the-dev-environment
  - Compile Android: https://www.osmand.net/docs/technical/build-osmand/how-to-compile-the-android-version
