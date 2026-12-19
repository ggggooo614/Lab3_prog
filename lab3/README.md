# Лабораторная №3-4 — Малыш и Карлсон

## Сборка и запуск (локально и на helios)

    javac -encoding UTF-8 -d out $(find src -name "*.java")
    java -Dstdout.encoding=UTF-8 -cp out Main        # случайный прогон
    java -Dstdout.encoding=UTF-8 -cp out Main 3      # повторяемый прогон с seed = 3

Нужна Java 16+ (record и pattern matching в instanceof).
Если на helios русский текст выводится вопросами, ключ -Dstdout.encoding=UTF-8 это лечит.

## Пакеты

- interfaces — SpaceElement, IPut, Flyable, Wearable
- enums — Size, FaceColor, Mood, View, BodyPart, Pattern, Color, RoomType
- records — Disguise, Evening
- exceptions — CannotPlaceException, CharacterNotFoundException, TakeOffException (проверяемые), BroomNotMountedException (непроверяемое)
- space — Space (abstract) и House, Room, Window, Sky
- entities — Entity (abstract), Person (abstract), Malysh, Karlsson, Mom
- items — Item (abstract), Phone, Broom, Apron, Headscarf
- корень — Scenario, Main

## Интересные seed'ы

- 3 — классика: Карлсон взлетает, Малыш бежит смотреть в другую комнату
- 1 — окно закрыто, взлёт не удался (TakeOffException)
- 2 — идёт дождь, нелётная погода (TakeOffException)
- 7 — Карлсон улетел раньше, Малыш его не нашёл (CharacterNotFoundException)
- 9 — Карлсон забыл сесть на метлу (BroomNotMountedException)
