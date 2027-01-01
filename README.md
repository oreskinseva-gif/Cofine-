# Cofine

**Cofine** — Minecraft **1.8.9 Forge** client, построенный на базе
[NightX-Client](https://github.com/Aspw-w/NightX-Client) (GPL-3.0).
Меню, модульная система, рендер и остальные возможности взяты из NightX
без переписывания; изменены брендинг, состав модулей и добавлен BedESP из
CrossSine.

## Меню

- Открытие: **Right Shift** (`Keyboard.KEY_RSHIFT`).
- Стиль по умолчанию: **Smooth** — тот же `SmoothClickGui`, что и в NightX.
- В настройках модуля `Gui` также доступны оригинальные стили NightX:
  `Smooth`, `DropDown`, `Tab`.

## Модули из задания

| Модуль | Откуда взят | Файл |
|---|---|---|
| **Sprint** («Spint») | NightX-Client (штатный модуль) | `features/module/impl/movement/Sprint.kt` |
| **ESP** | NightX-Client (штатный модуль) | `features/module/impl/visual/ESP.java` |
| **BedESP** | CrossSine (`visual/BedESP.kt`) + перегрузка `drawBlockBox` из его `RenderUtils` | `features/module/impl/visual/BedESP.kt` |

BedESP ищет ножки кроватей среди загруженных tile-entities, объединяет
ножку и изголовье в один бокс и рисует его цветом темы клиента (альфа 80).
Поиск обновляется раз в секунду.

## Прочее

- От NightX оставлены ядро клиента, модульная система, ClickGUI, рендер,
  шрифты, конфиги и команды. Остальные модули NightX удалены.
- В списке модулей только **Sprint**, **ESP**, **BedESP** и служебный
  модуль **Gui**, который открывает меню на Right Shift.
- Пакет Java/Kotlin оставлен `net.aspw.client`, чтобы не ломать миксины,
  трансформеры и `client_at.cfg`.
- Конфиги и остальные данные клиента хранятся в папке `Cofine-Client`.

## Сборка

Нужны JDK 8 (или совместимый JDK для ForgeGradle 2.1) и Gradle wrapper:

```bash
./gradlew build
```

Готовый jar появится в `build/libs/cofine-1.0.0.jar` (shadowJar).
На телефоне Java/Gradle не установлены, поэтому здесь сборка не запускалась.

## Лицензия и кредиты

Cofine распространяется под **GNU GPL v3.0** (см. `LICENSE`), как и
использованные проекты. Подробности — в `THIRD_PARTY_NOTICES.md`.
