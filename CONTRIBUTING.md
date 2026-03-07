# Contributing Guidelines

Before you open a pull request, you should first
[open an issue](https://github.com/Strokkur424/paper-cookbook/issues/new)
and gather feedback. This helps avoid extra work for you, in case the change or addition
ends up not accepted as-is or dismissed entirely.

Furthermore, ensure that no [open pull requests](https://github.com/Strokkur424/paper-cookbook/pulls)
are currently present, which handle the issue you want to handle yourself. This also avoids duplicate work.

## Adding an example

### Creating the example

All example subprojects are located under `/examples`. In order to create a new one, simply add a new folder.
Make the folder name descriptive. The naming convention is `kebab-case`.

Inside that folder, create a new `build.gradle.kts` file. You may fill the file with the following contents.
Remove the comments, these are just for explaining the individual parts.

```kts
plugins {
  // Common build logic shared across all examples
  id("common-java")
}

// Block containing data for the example
example {
  // The name of the example. It is also what denotes the path
  // to the example's main plugin file, which will always point towards
  // `net.strokkur.paper.cookbook.<lowercasedid>.<NormalId>Example`.
  id = "ExampleId"
  // A description for this example
  description = "This is an example description."
  // If you want to, you can add yourself as the author of this example.
  author = "Strokkur24"
}
```

Next, you should add a `README.md` file into the new example folder. This file
has the purpose of being a general overview of what the example does and any additional notes.
It should also link to any official documentations or Javadocs.

Finally, create a new folder `src/main/java` and put the plugin main file as
`net.strokkur.paper.cookbook.<lowercasedid>.<NormalId>Example.java`. This is the
class which should extend `JavaPlugin`.

## Editing an example

If you have found an issue with an existing example, or wish to extend it, after having
gathered the appropriate feedback from an issue, you may open a pull request. You may
additionally add yourself to the list of contributors for the edited example(s), which is
contained inside the example's `build.gradle.kts` file

```kts
example {
  //                                                              add yourself at the end
  contributors = listOf("other_contributor", "other_contributor", "your_name")
}
```

## Code style guidelines

1. All packages should contain a `package-info.java` file, which is annotated with JSpecify's `@NullMarked`.
   This helps avoid any nullability warnings or issues, without being in the way of the examples.

2. All Javadoc comments should be written in **markdown format**, introduced with Java 25. Therefore, the
   Javadoc comments start with `///`.

3. All changes should be compatible with the latest Paper API version and should not contain any deprecated methods.
   Excluded from this rule is API marked as "unstable" and API for converting between Material dn Item/BlockType.

4. Warnings should never be suppressed. If possible, the code should be properly edited in order to avoid the warning.
   The goal of this repository is to teach good practises. Exempt from this rule are unstable API warnings, which
   may be suppressed with a class-level `@SuppressWarnings("UnstableApiUsage")` annotation.

5. All fields and local variables should be declared final, if possible. Method parameters should be kept non-final
   in order to reduce the length of method declaration.

6. Please use comments for code specific to your example. Boilerplate code better explained in a separate example
   does not need to be commented. You can include a Javadoc comment on methods to explain what they do on a high
   level. Use inline comments for logic inside methods. Ensure that code flow is easy to understand. Avoid
   early returns for single condition checks.

7. Event handler methods should not have any visibility modifier in order for the method declaration to be as short
   as possible. Method names should follow this convention: `on<Effect>`.

8. The plugin main class should always be declared `public final`. Any other classes should have the lowest possible
   visibility applied to them. Therefore, a class inside the same package, not used anywhere else, should not have
   any visibility modifiers (`package-private`). The same counts for methods.

9. Utility classes/methods are allowed, however these should always be placed inside a `util` package. Util
   classes must have all of their methods be static and have their method name follow `<Type>Util`. Avoid
   using explicit (private) constructor definitions, as they add additional lines of code with no benefit for
   the average reader.

10. Prefer to use the SLF4J logger (`JavaPlugin#getSLF4JLogger`), whenever you need logging to the console. If
    colors are supposed to be printed, use the component logger (`JavaPlugin#getComponentLogger`). Make use of
    SLF4J's string templating feature (do not concatenate strings, instead add `{}` to the template string and
    add the content as a parameter).

11. Whenever applicable, prefer to use MiniMessage to create components over the standard component builder
    methods. Static imports for Adventure's classes is allowed, but discouraged for simple examples.

12. Avoid using static state. Following good coding practices, prefer to create an instance of a class
    and pass that around anywhere needed using constructor DI. This also holds true for obtaining
    a `JavaPlugin` instance, unless direct constructor DI is not possible (for example inside command
    handlers registered in the bootstrap phase).

13. When adding a dependency (for example a database driver, like H2), prefer **shading** the dependency
    over runtime downloading. Always make sure to relocate it too. The only exception for that are examples
    specifically tailored to showcasing the runtime dependency download feature.

14. Avoid using internal code to accomplish a task. Exceptions for that are examples which are specifically meant to
    showcase internal code usage. If your example cannot be accomplished without internal code, it is probably not
    a good fit for this repository in the first place.

## Additional questions

For any additional questions regarding specific implementation of an example, comment your question under the issue
you want to contribute to.
