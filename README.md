# Simple Calculator – Java Swing

## Student Information
- **Name:** Ravindra Chandrakant Mude
- **Roll No:** IT2354
- **Division:** C
- **Activity:** CIE-2 Activity-6 – OOP GUI Application
- **Selected Topic:** Simple Calculator

## Project features
- Addition, subtraction, multiplication and division
- Decimal number support
- Percentage and positive/negative sign
- Clear (`C`) and delete (`DEL`) buttons
- Division-by-zero error handling
- Student details displayed in the application

## Requirements
- JDK 8 or later
- Any Java IDE (IntelliJ IDEA, Eclipse, NetBeans) or terminal

## Files
```text
SimpleCalculator_IT2354/
├── src/
│   └── SimpleCalculator.java
├── README.md
└── .gitignore
```

## Run using terminal

1. Open a terminal in the project folder.
2. Compile the Java file:

   ```bash
   javac -d out src/SimpleCalculator.java
   ```

3. Run the application:

   ```bash
   java -cp out SimpleCalculator
   ```

## Run in VS Code
1. Install a JDK and the **Extension Pack for Java**.
2. Open this project folder in VS Code.
3. Open `src/SimpleCalculator.java`.
4. Click **Run** above the `main` method.

## Concepts used
- **Class and Object:** `SimpleCalculator` is a class; its instance creates the calculator window.
- **Encapsulation:** Calculator state and helper methods are kept inside the class.
- **Swing components:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, and `JButton`.
- **Event handling:** Button actions are handled using `ActionListener`.
- **Layout managers:** `BorderLayout` and `GridLayout` arrange the interface.
- **Exception handling:** Invalid division and arithmetic errors are handled.

## Testing checklist
- [ ] 25 + 15 = 40
- [ ] 50 − 20 = 30
- [ ] 8 × 5 = 40
- [ ] 20 ÷ 4 = 5
- [ ] 10 ÷ 0 shows an error
- [ ] Decimal calculation works
- [ ] `C` clears the calculator
- [ ] `DEL` removes the last digit

## Submission reminder
Run the application yourself, capture genuine screenshots of the running GUI and its calculations, and place those screenshots in a PDF for the Google Form submission. The source-code ZIP does not contain fabricated output screenshots.
