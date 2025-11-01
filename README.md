# HashirMart - Java Shopping Mart Demo

Simple Java demo showing OOP features (encapsulation, inheritance, polymorphism) organized into packages.

Project layout (important files):

- src/com/hashirmart/models - Product, FoodProduct, ElectronicProduct
- src/com/hashirmart/discount - Discount strategy interfaces and implementations
- src/com/hashirmart/payment - Payment method interfaces and implementations
- src/com/hashirmart - ShoppingCart and Main demo

Compile and run (Windows PowerShell):

```powershell
# from project root (where README.md is)
javac -d bin -sourcepath src (Get-ChildItem -Recurse -Filter "*.java" | ForEach-Object FullName)
java -cp bin com.hashirmart.Main
```

Or simpler (single javac invocation):

```powershell
javac -d bin -sourcepath src (Get-ChildItem -Path src -Recurse -Filter "*.java" | ForEach-Object FullName)
java -cp bin com.hashirmart.Main
```

Notes:
- This is a minimal example intended for learning OOP concepts and packaging.
- Feel free to extend models, add persistence, or a UI.
## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
