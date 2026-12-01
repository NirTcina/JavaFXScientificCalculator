# JavaFX Scientific Calculator / JavaFX 科学计算器

A small JavaFX + Maven example project. It is intended as a learning reference, not as a production-grade calculator.

一个简易的 JavaFX + Maven 构建的示例项目，仅用于学习参考，不作为产品级别的计算器。

## Requirements / 环境要求

- JDK 21
- IntelliJ IDEA
- Maven (IntelliJ can use the bundled Maven) / (IntelliJ 可用 bundled Maven)
- Internet access on the first build to download dependencies / (首次构建需要联网下载依赖项)

## Run / 运行

Open the folder containing `pom.xml` in IntelliJ IDEA, wait for Maven import, then run:

```bash
mvn javafx:run
```

You can also use the Maven tool window and run `Plugins > javafx > javafx:run`.

在 IntelliJ IDEA 中打开包含 `pom.xml` 的目录，等待 Maven Import 完成，然后运行：

```bash
mvn javafx:run
```

也可以通过使用 Maven 工具窗口运行 `Plugins > javafx > javafx:run` 。

## Project structure / 项目结构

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

## Features / 功能

- Basic arithmetic: `+ - * /`
- Parentheses and powers
- `sin`, `cos`, `tan` (radians)
- `sqrt`, `ln`, `log`
- Constants `pi` and `e`
- `Ans`, `clear` and `delete`

Examples to type using the buttons:

- `2 + 3 * 4`
- `sin(pi / 2)`
- `(2 + 3)^2`
- `sqrt(81)`

- 四则运算：`+ - * /`
- 括号和幂运算
- `sin`，`cos`，`tan` (弧度制)
- `sqrt`，`ln`，`log`
- 常量 `pi` 和 `e`
- `Ans`，`clear` 和 `delete`

通过按钮输入的示例表达式：

- `2 + 3 * 4`
- `sin(pi / 2)`
- `(2 + 3)^2`
- `sqrt(81)`

## Architecture / 架构

- `Main`: JavaFX application entry point; loads FXML and CSS.
- `MainController`: receives UI events and updates the display.
- `CalculationService`: evaluates the expression. The parser is intentionally kept here for this small demo.
- `main-view.fxml`: describes the component hierarchy and connects button events to the controller.
- `style.css`: styles the JavaFX controls.

- `Main`：JavaFX 应用程序入口：负责加载 FXML 和 CSS。
- `MainController`：接受 UI 事件并更新 display。
- `CalculationService`：计算表达式，为保持 demo 简单所以把解析器放在此处。
- `main-view.fxml`：描述组件的层级，并把按钮事件绑定到 Controller。
- `style.css`：定义 JavaFX 控件样式。

## Deliberate limitations / 已知限制

- Trigonometric functions use radians.
- No implicit multiplication: enter `2*pi`, not `2pi`.
- No factorial, memory history, degree/radian switch or advanced error recovery.
- This demo uses `double`; it is not a symbolic algebra system.

- 三角函数用的弧度制。
- 不支持隐式乘法：支持 `2*pi` 而不支持 `2pi`。
- 没阶乘、历史记录、角度弧度转换或者进阶的错误恢复。
- 用的 double 型，没有代数。
