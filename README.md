Emergency Hospital & OPD Queue Manager

A Java console-based backend application designed to manage hospital OPD registrations and prioritize emergency patients using Data Structures (PriorityQueue & HashMap) and MySQL (JDBC).

Key Features

• Automated Triage Priority Queue: Uses a Java PriorityQueue (Comparable) to automatically place Level 1 (Critical) patients ahead of Urgent and Normal OPD cases, breaking ties by arrival order.
• O(1) Patient Ticket Lookup: Uses a HashMap indexed by phone number for instant queue ticket retrieval.
• Normalized Relational Database: 3-table MySQL schema (doctors, patients, appointments) with FOREIGN KEY constraints and UNIQUE phone validation.
• DAO Design Pattern: Separates SQL persistence (HospitalDAO) from business/triage logic using PreparedStatement to prevent SQL injection.

Tech Stack

• Language: Java
• Database: MySQL (XAMPP / phpMyAdmin)
• Connectivity: JDBC (MySQL Connector/J)
• Data Structures: PriorityQueue (Min-Heap), HashMap
