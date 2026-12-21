# Prompt Engineering Foundations – Set 1: Weak Prompts – Developer Productivity

## Task 1 – Rewrite “Write code for login”

| Part | Details |
|---|---|
| Role | Act as an experienced Java developer. |
| Context | I am building a simple Java 17 login feature for an application. The user account has a username and a stored password hash. |
| Task | Write a simple login service that checks whether the username exists and verifies the supplied password using a password-verification function. |
| Constraints | Do not store plain-text passwords. Do not print passwords. Handle missing users and incorrect passwords safely. Keep the code beginner-friendly and use clear method names. Do not connect to a real database unless I provide the schema. |
| Expected Output | Provide the Java code, a short explanation of each method, and three test cases: valid login, unknown username and wrong password. State any assumptions. |

## Task 2 – Rewrite “Fix my SQL” for duplicate report rows

### Improved prompt

**Role:** Act as a MySQL 8.4 developer who explains solutions clearly.

**Context:** My report query returns duplicate order rows. I have the following sample schema:

```sql
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE
);

CREATE TABLE order_items (
    item_id INT PRIMARY KEY,
    order_id INT,
    product_name VARCHAR(100),
    quantity INT
);
```

Sample data:

```sql
INSERT INTO orders VALUES
(1, 101, '2026-12-01'),
(2, 102, '2026-12-02');

INSERT INTO order_items VALUES
(11, 1, 'Keyboard', 1),
(12, 1, 'Mouse', 2),
(13, 2, 'Monitor', 1);
```

**Task:** Explain why joining orders to order_items returns more than one row for an order with multiple items. Give a correct query for the expected report.

**Expected result:** One row per order, with the product names combined into one field.

```text
order_id | customer_id | products
1        | 101         | Keyboard, Mouse
2        | 102         | Monitor
```

**Constraints:** Use MySQL 8.4 syntax. Do not hide the problem with DISTINCT unless it is logically correct. Explain the join and aggregation in simple words.

**Expected output:** Correct SQL query, explanation, and the expected result table.

### Example solution for checking the prompt

```sql
SELECT
    o.order_id,
    o.customer_id,
    GROUP_CONCAT(oi.product_name ORDER BY oi.product_name SEPARATOR ', ') AS products
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY o.order_id, o.customer_id;
```

The join creates one row per matching order item. `GROUP_CONCAT` combines the item names, and `GROUP BY` returns one row per order.

## Task 3 – Rewrite “Explain this error”

### Improved prompt

**Role:** Act as a patient Java mentor.

**Context:** I am a beginner Java developer. I received the following stack trace while running my project:

```text
[Paste the complete stack trace here]
```

**Task:** Explain the main error and help me identify the likely cause.

**Constraints:**
- Use simple English.
- Do not assume facts that are not shown in the stack trace.
- Separate confirmed information from possible causes.
- Do not rewrite the whole project.
- Ask for the relevant code if the stack trace is not enough.

**Expected output:**
1. Meaning of the error.
2. Most important line in the stack trace.
3. Likely cause.
4. One step to investigate.
5. A small corrected example, if enough information is available.

## Task 4 – Zero-shot and few-shot prompts

### Zero-shot prompt
Classify the following support ticket as `LOGIN`, `PAYMENT` or `NETWORK`.

Ticket: “I cannot sign in because the page says my password is incorrect.”

### Few-shot prompt
Classify each support ticket as `LOGIN`, `PAYMENT` or `NETWORK`.

Examples:
- Ticket: “The password reset link does not work.” → LOGIN
- Ticket: “My card was charged twice.” → PAYMENT
- Ticket: “The office Wi-Fi keeps disconnecting.” → NETWORK

Now classify:
- Ticket: “I cannot sign in because the page says my password is incorrect.”

### Comparison
The zero-shot prompt gives the model the task and labels but no examples. The few-shot prompt also gives examples of the expected input and output pattern. Few-shot examples can make the required format and label meanings clearer. The output still needs checking.

## Task 5 – Refine one prompt through three iterations

| Iteration | Prompt | What changed and why |
|---|---|---|
| 1 – Weak | “Write code for login.” | The request is too broad. The language, context and expected result are missing. |
| 2 – Improved | “Write a Java 17 login method that checks a username and password. Explain the code.” | Adds the programming language, a clear task and an explanation requirement. |
| 3 – Specific | “Act as a Java mentor. For a Java 17 application, write a beginner-friendly login service. Assume the user record stores a username and password hash. Do not store or print plain-text passwords. Handle valid login, unknown username and wrong password. Provide the service code, explain each method and show three test cases. State assumptions and do not invent a database schema.” | Adds role, context, security constraints, error cases and a clear output format. It also tells the model not to invent missing details. |

## Submission note
The deliverable requested in the assignment is a table of original prompt, improved prompt and explanation of each improvement. The examples above cover all five tasks and can be adapted to the exact project context used by your team.
