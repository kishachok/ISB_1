# Практическая работа №3–4

Java 17. Команды для PowerShell из каталога проекта

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -D"file.encoding=UTF-8" -cp out ru.edu.pr01.Main
java -D"file.encoding=UTF-8" -cp out ru.edu.pr01.SelfCheck
```

Без аргументов Main читает data/sample.csv. Можно передать строки без заголовка как отдельные аргументы в кавычках. Пример

```powershell
java -cp out ru.edu.pr01.Main "12;2490.50;5"
```
