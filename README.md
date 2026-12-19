# Stateless---Java---Algorithms-for-structured-java-portfolio
30 self - documenting, stateless, Java programs built with late 1980s/90s structured discipline - zero mutable instance variables, deterministic execution.
Structured, Stateless Java Algorithms Portfolio

A curated collection of complete, self-contained, self-documenting Java applications engineered with 1980s/90s structured programming discipline. Every program in this repository is deliberately built without mutable private instance variables—relying exclusively on explicit method parameters and temporary local variables so execution remains deterministic, transparent, and free of shared-state race conditions.

Engineering Philosophy

Modern concurrent systems frequently suffer from shared-state lock contention and race conditions when multiple threads read and mutate shared object fields simultaneously. Drawing from formal mainframe training in Pascal, COBOL, FORTRAN, and Assembly (under Dr. Gerry Cross at Mount Royal College, Calgary) and decades of enterprise systems experience across Canada, India, and Nigeria, this portfolio demonstrates how classic structured rigor translates into clean, predictable modern Java:
• Zero Mutable Instance State: All data flows explicitly through method parameters and vanishes cleanly when each method returns—eliminating hidden side effects and shared-memory collisions.
• Self-Documenting Naming Conventions: Classes, methods, and variables use clear, descriptive English identifiers so the business logic reads directly without guesswork.
• Single-Class, End-to-End Execution: Each .java file is completely self-contained, handling input validation, core algorithmic processing, and formatted output cleanly from start to finish.

Featured Programs (Growing Collection)


File Name	Domain & Problem Solved	Core Techniques & Data Structures
Ex7_22c_KnightsTour.java
	Heuristic Search & Graph Traversal: Solves the classic 8×8 Chessboard Knight's Tour using Warnsdorff's accessibility heuristic to visit all 64 squares without repetition.	2D board matrices, accessibility lookup tables, heuristic tie-breaking, deterministic move simulation
Ex7_32_DealTwoFiveCardPokerHandsSimulateTheDealer.java
	Game Simulation & Automated Dealer AI: Deals two 5-card poker hands, evaluates hand rankings (pairs through straight flushes), and simulates intelligent dealer card-replacement strategy.	Fisher-Yates style deck shuffling, combinatorial hand evaluation, frequency histograms, automated decision logic
Ex14_21x_WritingTheWordEquivalentOfTheChequeAmount.java
	Financial Formatting & String Parsing: Converts numeric cheque amounts into formal English currency text for banking and financial protection.	Exact decimal/integer decomposition, positional place-value mapping, boundary-safe string assembly
Ex14_24_SpellingCheckerUtility.java
	Text Processing & Lexicon Matching: Validates input words against a dictionary and suggests close spelling candidates using character-level transformations.	Character-by-character inspection, transposition/substitution/omission heuristics, lexicon lookup

Featured Programs (Growing Collection)Export to Sheets
(Additional programs—including Dijkstra’s Shortest-Path Network Router, a Hexadecimal Simpletron Virtual Machine, Stock Market Trader Simulation, Crossword Puzzle Generator, and Sequential Master/Transaction/Error File Matching—are being added progressively.)

How to Compile & Run Any Program

Each file is standalone and requires only a standard Java Development Kit (JDK 8 or higher):
bash
javac Ex7_22c_KnightsTour.java
java Ex7_22c_KnightsTour
Use code with caution.

About the Author

• Background: Mainframe Computer Science foundation (Mount Royal College, Calgary — Pascal, COBOL, FORTRAN, Assembly), enterprise technical leadership (Rolta India), former Technical Trainer mentoring software engineering cohorts at Tata Consultancy Services (TCS), and long-serving international operations & systems leader in Lagos, Nigeria.
• Specialties: Stateless Java Architecture, COBOL Multi-Level Control-Break Reporting & Sequential File Matching, Character-by-Character Stream Parsing, and Technical Mentorship.
