# JavaFX Scientific Calculator

A small JavaFX + Maven example project. It is intended as a learning reference, not as a production-grade calculator.

## Requirements

- JDK 21
- IntelliJ IDEA
- Maven (IntelliJ can use the bundled Maven)
- Internet access on the first build to download dependencies

## Run

Open the folder containing `pom.xml` in IntelliJ IDEA, wait for Maven import, then run:

```bash
mvn javafx:run
```

You can also use the Maven tool window and run `Plugins > javafx > javafx:run`.

## Project structure

```text
src/main/java/
├── module-info.java
└── com/tsuneyo/calculator/
    ├── Main.java
    ├── controller/
    │   └── MainController.java
    └── service/
        └── CalculationService.java

src/main/resources/
├── fxml/
│   └── main-view.fxml
└── css/
    └── style.css
```

## Features

- Basic arithmetic: `+ - * /`
- Parentheses and powers
- `sin`, `cos`, `tan` (radians)
- `sqrt`, `ln`, `log`
- Constants `pi` and `e`
- `Ans`, clear and delete

Examples to type using the buttons:

- `2 + 3 * 4`
- `sin(pi / 2)`
- `(2 + 3)^2`
- `sqrt(81)`

## Architecture

- `Main`: JavaFX application entry point; loads FXML and CSS.
- `MainController`: receives UI events and updates the display.
- `CalculationService`: evaluates the expression. The parser is intentionally kept here for this small demo.
- `main-view.fxml`: describes the component hierarchy and connects button events to the controller.
- `style.css`: styles the JavaFX controls.

## Suggested reading order

1. `Main.java`: `Application`, `Stage`, `Scene`, `FXMLLoader`.
2. `main-view.fxml`: `BorderPane`, `VBox`, `GridPane`, `Button`, `Label`, `fx:id`, `onAction`.
3. `MainController.java`: `@FXML`, `initialize()`, event handling, UI state.
4. `CalculationService.java`: recursive-descent parsing and operator precedence.
5. `style.css`: JavaFX CSS selectors and properties.

## Deliberate limitations

- Trigonometric functions use radians.
- No implicit multiplication: enter `2*pi`, not `2pi`.
- No factorial, memory history, degree/radian switch or advanced error recovery.
- This demo uses `double`; it is not a symbolic algebra system.
- The parser is educational and should be extended with tests before being reused elsewhere.
