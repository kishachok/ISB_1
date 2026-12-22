# Практическая работа №6

Java 17. Команды для PowerShell из каталога проекта

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -D"file.encoding=UTF-8" -cp out ru.edu.pr03.Main
java -D"file.encoding=UTF-8" -cp out ru.edu.pr03.SelfCheck
```

Без аргументов Main читает data/sample.csv. Можно передать строки без заголовка как отдельные аргументы в кавычках. Пример

```powershell
java -cp out ru.edu.pr03.Main "120000;true;LOW;false"
```
