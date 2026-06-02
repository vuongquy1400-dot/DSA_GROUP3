DSA Assignment - Task 2: Student Management System



1\. General Information

\- Course: Data Structures \& Algorithms (FU\_02)

\- Task: Task 2 – ArrayList \& Custom Sorting

\- Language: Java 17+ (Console Application)

\- Group: Group G3

\- Team Members:

&#x20; 1. Vuong Thi Qui (Leader)

&#x20; 2. Hoang Ngoc Anh

&#x20; 3. Dao Thi Phuong Thao

&#x20; 4. Ngo Thi Bao Ngoc

&#x20; 5. Luong Thien Ngan

&#x20; 6. Nguyen Huu Binh

&#x20; 7. Nguyen Van Thai

\---



&#x20;2. Design Assumptions

\- ID Format: Student IDs are expected to have a standard format (e.g., `ST001`, `ST002`).

\- Score Range: Scores are floating-point numbers strictly between `0.0` and `10.0`. Any input outside this range will be explicitly rejected.

\- Algorithms Used: The team implemented \*\*Insertion Sort\*\* for data sorting (optimal among the allowed $O(n^2)$ algorithms for nearly sorted arrays) and \*\*Binary Search\*\* to find students by ID in $O(\\log n)$ time complexity.

\- Demo Data: Upon initialization, the system automatically loads \*\*8 sample students\*\* into the `ArrayList` to facilitate immediate testing and grading without requiring manual data entry.



\---



&#x20;3. How to Run

&#x20;Prerequisites

\- JDK 17 or higher must be installed.

\- `JAVA\\\\\\\_HOME` environment variable configured.



&#x20;Execution Steps

1\. Open Terminal/Command Prompt in the directory containing the `.java` files.

2\. Compile the source code:

bash

&#x20;  javac Student.java Task2\_StudentManager.java

