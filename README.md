# Вариант 4

## Пример запуска
```sh
echo 'lololol kek 67. kek траляля trollface!!! '  | java Main.java
```
Результат:
```
Количество слов: 5
Количество предложений: 2
Количество символов: 42
Количество латинских букв:
A:1  B:0  C:1  D:0  E:3  F:1  G:0  H:0  I:0  J:0  K:4  L:6  M:0  N:0  O:4  P:0  Q:0  R:1  S:0  T:1  U:0  V:0  W:0  X:0  Y:0  Z:0
Количество русских букв:
А:1  Б:0  В:0  Г:0  Д:0  Е:0  Ж:0  З:0  И:0  Й:0  К:0  Л:2  М:0  Н:0  О:0  П:0  Р:1  С:0  Т:1  У:0  Ф:0  Х:0  Ц:0  Ч:0  Ш:0  Щ:0  Ъ:0  Ы:0  Ь:0  Э:0  Ю:0  Я:2
Топ популярных слов:
kek: 2
lololol: 1
trollface: 1
траляля: 1
Самое короткое слово: kek
Самое длинное слово: trollface
Палиндромы:
lololol
kek
kek
```

## Блок-схемы

### Main.java
![1779192328029](image/README/1779192328029.png)


### CountStatsCollector.java

#### countWords
![1779192564372](image/README/1779192564372.png)

#### countSentences
![1779192675362](image/README/1779192675362.png)

#### printStats
![1779192734252](image/README/1779192734252.png)


### LetterStatsCollector.java

![1779193003666](image/README/1779193003666.png)

### WordStatsCollector.java

#### isPalindrome
![1779192881855](image/README/1779192881855.png)

#### printStats
![1779193247663](image/README/1779193247663.png)
