# Advent of Code solutions

My Java solutions to [Advent of Code](https://adventofcode.com/), organized by year and day.

## 2026

| Day | Solution |
| --- | --- |
| Day 1 | [Java](2026/day1/day1.java) |
| Day 2 | [Java](2026/day2/day2.java) |

## Repository structure

```text
.
├── 2026/
│   ├── day1/
│   │   └── day1.java
│   └── day2/
│       └── day2.java
├── .gitignore
└── README.md
```

Each day's personal `input.txt` belongs beside its Java source file. Input files
are ignored by Git and must be supplied locally.

## Running a solution

Requires JDK 11 or later. From the repository root:

```sh
cd 2026/day1
# Save your Day 1 puzzle input as input.txt in this directory.
java day1.java
```

For Day 2, use `2026/day2` and run `java day2.java` with that day's `input.txt`.
Day 1 currently prints part one's result; Day 2 prints part two's result.
Both source files also contain methods for the other part.

Add future solutions under `<year>/day<number>/` and link them in the table above.
