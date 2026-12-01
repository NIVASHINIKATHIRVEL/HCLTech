# AI Usage Log – Day 11

## Entry 1: Student POJO using a vague prompt

**Prompt used:**

"Create a Student class in Java."

**AI output:**

Generated a basic Student class with public fields such as id, name, and age.

**My review:**

- Fields were public.
- No constructors were provided.
- No input validation was included.

**Action taken:** Compared this output with the class generated using a detailed prompt.

## Entry 2: Student POJO using a specific prompt

**Prompt used:**

"Create a Java 8 Student POJO with private fields, constructors, getters, setters, and validation for ID, name, age, and email. Use meaningful names and no external libraries."

**AI output:**

Generated a more structured Student POJO.

**My review:**

- Checked encapsulation.
- Checked constructor implementation.
- Checked validation conditions.
- Checked getter and setter methods.

**Action taken:** Used the specific version as the basis for the implementation.

## Entry 3: StudentService code review

**Prompt used:**

"Create a Java StudentService using HashMap. Implement add, search, update, delete, and list operations. Review the code for null handling, duplicate IDs, invalid input, and proper exception handling."

**AI output:**

Generated StudentService methods for managing student records.

**My review:**

Identified issues involving null objects, duplicate IDs, missing records, invalid student data, and collection protection.

**Action taken:**

Fixed the issues and documented them in ReviewTable.md.

## Final learning

I learned that specific prompts produce more useful code than vague prompts. AI-generated code should always be reviewed, tested, and corrected before using it in a project.