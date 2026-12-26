# Java learning exercises

13 exercises that build on each other, from variables up to records and pattern
matching. Each file has methods for you to write, and hints for the tests you'll write to check them.

## How it works

You write both the methods and the tests.

1. Open an exercise and read the comment above a method. That comment is the spec.
2. In `main`, the `// DATA` line shows normal input and output, and how many tests you owe.
3. Turn each `// TEST` hint into one or more `assert` lines under it, then delete the hint.
4. Run it with asserts turned on:

```
java -ea exercises/Ex01Basics.java
```

Without `-ea`, Java skips every `assert`, so broken code looks fine. The first lines of `main`
stop the program if you forget.

It stops at the first problem:
   - `AssertionError`: the answer wasn't what your test expected. The code or the test could be wrong!
   - `UnsupportedOperationException: TODO`: the method isn't written yet
   - `no assert failed`: it got to the end

`./check` is optional. It counts what's left: `./check`, `./check 4` or `./check all`.

Finished an exercise? Compare with the original tests, which are still on `main`:

```
git show main:exercises/Ex02Strings.java
```

## The exercises

| #  | File | Topics |
|----|------|--------|
| 01 | Ex01Basics | int vs double, integer division, `%`, `String.format` |
| 02 | Ex02Strings | `charAt`, `substring`, `indexOf`, `StringBuilder`, `equals` vs `==` |
| 03 | Ex03Conditionals | if/else, boolean logic, switch expressions, throwing exceptions |
| 04 | Ex04Loops | for, while, nested loops, `long` |
| 05 | Ex05Arrays | indexing, copying vs changing in place, 2D arrays, fixed size vs `ArrayList` |
| 06 | Ex06Recursion | base cases, recursive helpers, binary search |
| 07 | Ex07Classes | fields, constructors, encapsulation, `toString`, `equals`/`hashCode` |
| 08 | Ex08Inheritance | interfaces, default methods, `extends`, `super`, abstract classes |
| 09 | Ex09Collections | `ArrayList`, `HashSet`, `TreeSet`, `HashMap`, `Deque` as a stack |
| 10 | Ex10Exceptions | try/catch, checked vs unchecked, custom exceptions, try-with-resources |
| 11 | Ex11Generics | generic classes and methods, `T extends Comparable<T>` |
| 12 | Ex12Streams | lambdas, method references, `filter`/`map`/`collect` |
| 13 | Ex13Modern | records, enums, sealed interfaces, pattern-matching `switch` |

## Editing in Neovim

Open the project from its folder so the Java language server finds it:

```
cd ~/Documents/java-learning && nvim exercises/Ex01Basics.java
```

The first time, the language server takes about 30 seconds to start. After that:

| Key | Action |
|-----|--------|
| `F5` or `Space r` | Save and run the current exercise in a split |
| `K` | Docs for the thing under the cursor (try it on `String`) |
| `gd` | Go to definition |
| `grr` | Find references |
| `grn` | Rename |
| `gra` | Code actions (add a missing import, etc.) |
| `[d` / `]d` | Previous / next error |
| `Space d` | Show the full error message |
| `Tab` / `Shift-Tab` | Move through completions, `Enter` to accept |
| `Ctrl-w w` | Switch between the code and the output split |

Red underlines are compile errors, shown before you even run the file.

## When you're stuck

- Read the error. `AssertionError` shows the line and the message you wrote after the `:`; compile errors show the line number.
- Add `System.out.println(...)` inside your method; it prints before the assert that fails.
- Press `K` on a method name like `substring` to read its documentation.
- Commit when an exercise passes, so you can always go back:
  `git add -A && git commit -m "Finish exercise 03"`

## After exercise 13

Build something small that uses all of it, in a new file next to the exercises:

- A to-do list app that reads commands from `Scanner(System.in)` and saves to a file
- A grade book: read a CSV of students and scores, print averages and letter grades
- A text adventure using records for rooms and an enum for directions
