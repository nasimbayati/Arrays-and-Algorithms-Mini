# arrays-and-algorithms-mini

Beginner Java CLI with basic array algorithms (Java I level).

## Commands
- `min <nums...>`   → smallest number
- `max <nums...>`   → largest number
- `sum <nums...>`   → sum of numbers
- `sort <nums...>`  → bubble sort (ascending)
- `search <t> <nums...>` → linear search index (or -1)

## Build
```bat
build.bat
```

## Run (examples)
```bat
java -cp bin src.App min 5 2 9 2 4
java -cp bin src.App max 5 2 9 2 4
java -cp bin src.App sum 5 2 9 2 4
java -cp bin src.App sort 5 2 9 2 4
java -cp bin src.App search 9 5 2 9 2 4
```

## Jar (optional)
```bat
jar cfe arrays-mini.jar src.App -C bin .
java -jar arrays-mini.jar sort 3 1 2
```

## Academic Honesty
Sanitized, original portfolio sample inspired by coursework.
Do not submit it as a class assignment.

## LICENSE
MIT