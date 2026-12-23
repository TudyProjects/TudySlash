# TudySlash

Oyuncular `/` yazdığında otomatik tamamlamada sadece izin verilen komutların görünmesini sağlayan hafif komut filtreleme eklentisi.

## Öne Çıkan Özellikler

- `config.yml` üzerinden beyaz liste (`allowed-commands`) ile temiz komut önerisi
- Liste dışı komutların çalıştırılmasını engelleme seçeneği (`block-unlisted-commands`)
- Yetkililer için tam komut erişimi sağlayan bypass yetkisi (`tudyslash.bypass`)

## Komutlar

| Komut | Türkçe Alias | Açıklama |
| :--- | :--- | :--- |
| `/tudyslash reload` | `—` | İzinli komut listesini canlı olarak yeniler |

## Yetkiler (Permissions)

| Yetki | Varsayılan | Açıklama |
| :--- | :---: | :--- |
| `tudyslash.admin` | `op` | Eklenti yapılandırmasını yenileme yetkisi |
| `tudyslash.bypass` | `op` | Tüm sunucu komutlarını görme ve kullanma yetkisi |

## Kurulum

### Gereksinimler
- Paper 26.4.1+ & Java 25

### Adımlar
1. En güncel `TudySlash-1.0.jar` dosyasını [Releases](https://github.com/TudyProjects/TudySlash/releases/latest) sayfasından indirin.
2. İndirdiğiniz `.jar` dosyasını sunucunuzun `plugins/` klasörüne atın.
3. Sunucuyu başlatın; `plugins/TudySlash/` altında yapılandırma ve veri dosyaları otomatik oluşturulur.
4. `config.yml` üzerinden ayarları ve isteğe bağlı `auto-update: true` otomatik güncelleme seçeneğini düzenleyin.

---
**Geliştirici:** `tudy314` · **Seri:** [TudyProjects](https://github.com/TudyProjects)
