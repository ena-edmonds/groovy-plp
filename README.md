# groovy-plp
Repository for the CS 330 PLP - Groovy

# history
Apache Groovy (or more colloquially, Groovy) was created by James Strachan in the early 2000s, with him first posting about it online in 2003, and submitting it to the Java Community Process for officially extending Java in 2004. Strachan's original blog post about Groovy stated he started work on the language as a direct reaction to the growing popularity of dynamically-typed languages like Python, which do not require a variable's type to be consistently defined.

Being capable of functioning as both a scripting language and a compiled language which is fully interoperable with regular Java, Groovy has several major use cases. Because of its dynamic typing, Groovy has become popular for writing unit tests for Java, since they can be much simpler without having to specify tests for all variable types. Groovy is also popular for use in automation and scripting within the Java world, where its interoperability with Java allows for compatible scripts and quick automations.

Groovy is well-documented on its website https://groovy-lang.org/

# getting started
Groovy is generally recommended to be used in the [IntelliJ IDE](https://www.jetbrains.com/idea/) by JetBrains, since it carries out of the box support for Java and Groovy and can compile and run both languages. Installation using this method is simple and no extra steps are required to get Groovy working once IntelliJ is installed.

Since I prefer light-weight IDEs, I chose to instead use Groovy in VS Code, which required installation of Groovy language support (found by typing "Groovy" into the extension search) to have syntax highlighting for the language. To run Groovy files in VS Code, I installed the "Code Runner" plugin, which supports many popular coding languages and allows for scripts to be run like normal.

Comments in Groovy are written the same way that they are in Java, with `//` for single line and `/* */` for multiline.

```groovy
println "Hello, world!" // a simple hello world command, all in 1 line!
```

Writing a Groovy hello world is much closer to Python than it is Java, since there is a more simplified "println" method. No class definitions or Public Static Void Main are required because of Groovy's scripting-oriented nature, so you just need a single line, and don't forget the semi-colon!!

# naming conventions
As Groovy maintains interoperability with Java, it takes on Java's naming conventions for variables as well. In Java and Groovy, local variables should be named in camel case, with the first letter being lower case. Constants (global variables) should be named in all caps with underscores separating words.

The first character of a variable name must be a letter, a $ dollar sign, or an underscore, and spaces are not allowed anywhere inside of variable names. Variables are also case-sensitive, so a variable named `"hiThere"` is distinct from a variable named `"Hithere"`

# common data types
Groovy contains all data types included in Java, with some notable changes. In base Java, almost all data types are objects excluding a few commonly used types which are given primitive versions not derived from the Object class, as well as uppercased Object counterparts, called Wrappers. This means a type like `int` is also available as its Wrapper, `Integer`, and the two can be used interchangeably in many contexts with Java automatically accepting both and making conversions based on context. This process is known as "boxing" when moving from primitive to Wrapper, and "unboxing" when moving from Wrapper to primitive.

In an attempt to be even closer to a 100% object-oriented language, Groovy almost entirely abandons primitives and will automatically convert *any* declarations of primitives to their Wrapper equivalent behind the scenes.
```groovy
int x = 1
Integer y = 1
def z = 1

double a = 2.0
def b = a + 1.0
def c = 2.0
```
In the above code snippet, variables `x`, `y` and `z` are *all* of the type Integer, and `a`, `b` and `c` are all of type Double.

This change also affects another Java primitive type conversion quirk known as widening. Widening is a process by which Java can automatically convert primitive types to other primitive types with larger memory capacity to make a line of code work. For example, addition of an `int` and a `double` will automatically widen the `int` to a `double` to match types.
```Java
// example of Java widening
int x = 1
double y = 2.0
System.out.println(x + y) // will output a double of value 3.0
```
Java prioritizes widening over boxing, but since all variables are automatically boxed, this hierarchy does not exist in Groovy code. In Groovy, the type for a primitive when multiple options exist is chosen based off of what fits, if you declare something too big for a given type, Groovy will automatically scale up, eventually landing at BigInteger or BigDecimal which both have more complex and accurate precision than `double` or `int`.

The included script `data_types.groovy` demonstrates definitions some commonly data types with comments on their nuances.

# logical operators and booleans in Java
Booleans in Groovy are the exact same as in Java. `true` is True, and `false` is False, and these values are not inter-operable with 0s and 1s like in some other languages. Like base Java, Groovy uses typical short circuit logic, where if the first term of an AND statement is `false` or if the first term of an OR statement is `true`, the second term is skipped entirely.

Groovy also uses the same logical operators as Java with identical functionality. `!` equals "NOT", `||` equals "OR", and `&&` equals "AND". Groovy also supports the ternary operator present in Java for writing more compact defitions. However, Groovy also supports an even further condensed form of the ternary operator called the "Elvis" operator.
```groovy
petLastName = ownerLastName ? ownerLastName : "Unknown" // a typical Java ternary argument, if the owner's name name is known, make the pet's last name that, otherwise choose "Unknown".

petLastName = ownerLastName ?: "Unkown" // a groovy Elvis operator, which removes duplication in the conditional and the "true" assignment option, allows for slightly cleaner coding.
```

# control structures
Control structures, conditionals and loops, are mostly identical to Java. All control structures' code space are defined using opening and closing curly brackets `{}`.

Conditionals, "if" and "else" statments are identical to Java. Examples of these statements can be viewed in the included `control_structures.groovy` demo script. Typical Java switch cases also work in Groovy, where you must use `break` in a case to exit the switch or else it will `continue` to the below cases. However switch cases have also been expanded to support any variable type instead of just `byte`, `short`, `char`, and `int` like in vanilla Java.

Like base Java, Groovy solves the "dangling else" problem by attaching an unclear `else` statement to the nearest unmatched `if` statement above it.

In regards to loops, "while" and "do-while" loops are identical to Java and do not have any changes. "For" loops also maintain their default Java implementation but have also been expanded to support comma-separated expressions, allowing for multi-assignment within loops which was not previously possible.
```groovy
def facts = []
def count = 5
for (int fact = 1, i = 1; i <= count; i++, fact *= i) {
    facts << fact
}
assert facts == [1, 2, 6, 24, 120]
```
Example enhanced loop taken from [Groovy docs](https://docs.groovy-lang.org/docs/latest/html/documentation/#_enhanced_classic_java_style_for_loop).

Groovy also supports simplified Python-like "for in" loops:
```groovy
def x = 0
for ( i in 0..9 ) {
    x += i
}
```
Example for in loop taken from [Groovy docs](https://docs.groovy-lang.org/docs/latest/html/documentation/#_for_in_loop).

# functions
Funtions, or methods as they are known in Groovy, can be written identically to those in Java, or take advantage of the expanded features that emerge from Groovy's dynamic typing. Methods can be declared with a given return type, or with the Groovy `def` keyword to make their return type ambigous.
```groovy
double multiply(double a, double b) // a valid method header
def mult(a, b) // also a valid method header
```
Groovy also makes changes to how returning works in method. In a method whose return type is not defined in the header does not neccessarily need to contain a `return` line, but Groovy methods will *always* return a value. If no return type is specified and no `return` lines exist in the method, the last evaluated line's output will be returned when the subprogram exits.
```groovy
def ambiguous(x, y) {
    x + y // the last (and only) evaluated line in this method
}
```
Even though no return is specified in the above method, running this method will return the addition of the two input variables, and this output can be caught with a variable.

Since Groovy compiles to JVM binaries when run, it doesn't matter where methods are placed in relation to when they are called as everything is put together before any lines are run, your program cannot end up in a situation where it is calling a method that doesn't exist unless that method actually doesn't exist, or is private to the location where you are calling it from. Also like Java, methods can take in any number of inputs with varying types, and using mixed-type arrays, Groovy also extends this to outputs.
```groovy
def multiReturn(i, j) {
    return [j, i]
}
def a = 1
def b = 2
(a, b) = multiReturn(a, b) // python-esque catching multiple variables from a returned array
// after this function, a = 2, and b = 1
```

In terms of scope, memory figurations, and pass-by rules, Groovy is identical to Java. Variables declared within or passed to a subprogram exist only within that subprogram, including loop control variables in loops. 

All subprograms are pass-by-value except for when complex Objects like ArrayLists are passed, in which case a reference to their location on the heap is passed. Smaller variables stored on the stack are pass-by-value and cannot edit the original variable. This allows for the same side-effects as Java where the original of a complex object can have its attributes edited in a method without explicitly returning those changes. An example of this behavior, along with several other demo functions, can be viewed in the accompanying `functions.groovy` file.

# classes and inheritance
As an explicitly object-oriented language like Java, Groovy is designed with the intention of writing programs using OOP design principles. This means Groovy inherits much of the same conventions as Java. Classes should be named using capitalized camel case, and instance variables with regular camel case. One major difference from Java is that Groovy's implicit typing attributes and methods are assumed `public` unless specified otherwise, unlike Java where they are assumed package-private. This means things you want to kepe private must always have `private` in their definitions, and all other methods and variables can be created using the `def` keyword knowing they are automatically public.

Groovy also inherits Java's typical convention for default methods, primary being `toString()` which is implicitly called when trying to print an object, and `equals()`, which is used for object comparison. These functions should be written the same way as they are in Java classes, and an explicit String return type must be specified for the `toString()` function as it is built into JVM that the expected output of that method must be a String. Groovy expands this list with a new, optional standard method called `asBoolean()`, which takes advantage of the "Groovy Truth", which refers to Groovy's ability to find a way to evaluate any variable or object to a boolean value. This process is typically automatic, where anything empty, null, void, or zero will become `false`, and anything else `true`, but `asBoolean()` provides a way to override this behavior with your own custom implementation for your classes.

Inheritance rules work the same as they do in Java, a given class can extend one parent class, and can implement one interface class. Implementing an interface or abstract class means the implementing class must provide all abstract methods from the interface. Extending a class means a class becomes a child class of the parent, and can access methods and constructors for its parent via the `super` keyword.

One major difference in Groovy's inheritance rules compared to Java is that overloaded methods (meaning multiple methods exist with the same name and/or inputs) is resolved at runtime instead of compile time. Being implicitly typed, Groovy doesn't know a variable's true type until the code is actually running, and so will dynamically choose the most appropriate option from the overloaded methods once it reaches a function call. This behavior can be overridden by adding `@CompileStatic` above a method, which will force Groovy to choose which overloaded method to use at compile time in typical Java style.

Another fun OOP Groovy feature is that standard attribute getters and setters can be made implicit as desired! If the Groovy compiler detects a properly formatted class attribute it will automatically create accurately named getters and setters. This can be overridden by defining your own getters and setters, but is a handy feature when you want it.

The below code snippets function identically when compiled.

```Java
class Circle {
    private int radius;
    public Circle() {}
    public int getRadius() { return radius; }
    public void setRadius(int r) { this.radius = r; }
}

Circle c = new Circle()
c.setRadius(12)
int rad = c.getRadius()
```

```groovy
class Circle {
    int radius
    Circle() {}
}

def c = new Circle(radius: 12) // setRadius is implicitly created and then called after the constructor by the Groovy compiler!
def rad = c.getRadius() // getRadius is also implicitly created by the Groovy compiler!
```



Examples of Object-based programming in Groovy can be viewed in the accompanying `objects.groovy` file. Happy coding!