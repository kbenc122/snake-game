# Thesiswork Snake

JavaFX alapú Snake játék Maven projekttel.

## Követelmények

- Java 17 vagy újabb
- Windows esetén a projektben lévő Maven wrapper használható: `mvnw.cmd`

## Futtatás

Windows PowerShellben a projekt mappájából:

```powershell
.\mvnw.cmd javafx:run
```

Linux/macOS alatt:

```bash
./mvnw javafx:run
```

## GitHubra feltöltés

1. Hozz létre egy új GitHub repositoryt, például `thesiswork` néven.
2. A projekt mappájából futtasd:

```powershell
git init
git add .
git commit -m "Initial thesiswork project"
git branch -M main
git remote add origin https://github.com/FELHASZNALONEVED/thesiswork.git
git push -u origin main
```

Ha a `git` parancs nem működik, telepítsd a Git for Windowst, vagy használd a GitHub Desktop alkalmazást.

## GitHub Pages

Ez a projekt JavaFX desktop alkalmazás, ezért a játék nem futtatható közvetlenül GitHub Pages weboldalként. A `docs/index.html` egy bemutatóoldal, amit GitHub Pages-en publikálhatsz.

GitHubon:

1. Nyisd meg a repositoryt.
2. Menj a `Settings` > `Pages` menübe.
3. Source: `Deploy from a branch`.
4. Branch: `main`.
5. Folder: `/docs`.
6. Kattints a `Save` gombra.

Az oldal par percen belül itt lesz elérhető:

```text
https://FELHASZNALONEVED.github.io/thesiswork/
```
