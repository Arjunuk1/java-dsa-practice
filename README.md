# DSA DAILY PRACTICE
Problems solved from platforms such as LeetCode, GFG, and NeetCode.

Java files can be compiled independently. Files with a `main` method can also be run:

```bash
javac PerfectNumber.java
java PerfectNumber
```

Replace `PerfectNumber.java` with another file that has a `main` method to try it.
Solution files without a `main` method need a separate caller to run their methods.

For example:

```bash
javac Fibonacci.java
java Fibonacci
```

Generated `.class` files are ignored by Git, so they can be removed safely after practice.

Use `javac -d .` when compiling to keep generated classes organized by package.

Use `javac -Xlint:all <FileName>.java` to check a practice file for compiler warnings.

You can check the installed Java version with `java -version` and `javac -version`.

Keep generated `.class` files out of version control; Git ignores them via `.gitignore`.
