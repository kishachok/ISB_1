# Практическая работа №8

Java 17. Команды для PowerShell из каталога проекта

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -D"file.encoding=UTF-8" -cp out ru.edu.pr05.Main
java -D"file.encoding=UTF-8" -cp out ru.edu.pr05.SelfCheck
```

Без аргументов Main читает data/sample.csv. Можно передать строки без заголовка как отдельные аргументы в кавычках. Пример

```powershell
java -cp out ru.edu.pr05.Main "T-01;2026-10-10;2026-10-12;SUBMIT"
```
