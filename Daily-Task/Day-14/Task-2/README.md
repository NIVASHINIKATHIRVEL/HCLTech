
# Day-14: Shape & Invoice Lab

## Objective
Demonstrate modern Java features using records,
sealed interfaces, switch expressions, text blocks,
and String methods.

## Concepts implemented

1. **Sealed Interface**
   - Shape permits only Circle, Rectangle, and Triangle.
   - Restricts the types that can implement Shape.

2. **Records**
   - Circle, Rectangle, and Triangle are records.
   - Store shape data with less boilerplate code.

3. **Pattern Matching Switch**
   - Calculates area based on the actual shape type.
   - Uses an exhaustive switch expression.
   - Uses yield to return the Triangle area.

4. **Text Blocks**
   - Creates a formatted invoice email using triple quotes.
   - Uses formatted() to insert customer and invoice details.

5. **Immutable Lists**
   - List.of() creates an immutable list.
   - Attempting to add an element throws
     UnsupportedOperationException.

6. **String Methods**
   - strip() removes leading and trailing whitespace.
   - isBlank() checks whether input is empty or whitespace-only.

## Compile and Run

```bash
javac --release 21 ShapeInvoiceLab.java
java ShapeInvoiceLab
```

## Expected Result

- Displays areas of Circle, Rectangle, and Triangle.
- Cleans customer name input.
- Generates an invoice email.
- Demonstrates UnsupportedOperationException.
