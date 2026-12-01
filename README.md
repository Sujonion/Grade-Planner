# Grade-Planner
A Java CLI that tracks course grades and shows where to spend your study time.

## The Problem
Every college course uses its own grading breakdown, with different weights for exams, homework, projects, and participation. I found it hard to know how I actually stand during the semester, and I found myself guessing which assignments matter more and spending my time inefficiently. I wanted to manage my time more confidently with actual math.

## How It Works
You add each course with its grading categories and weights, then enter your scores for graded work and add the assignments that are still upcoming. From a numbered menu the program can do four things.

- Show your current grade in every course, using only the work that has been graded
- Calculate the average you need on the remaining work to reach a target grade
- Rank upcoming assignments by how many points of your final grade each one can change
- Run a what-if, which shows how your grade would change with a hypothetical score and never changes your saved data

Everything saves to a local JSON file after every change, so your courses are saved for the next time you run the program.

![System diagram](docs/system-diagram.png)

## Tech Stack
- Java 17 or newer
- Gson for saving and loading JSON
- Maven for builds and dependencies, through the included Maven Wrapper
- Local courses.json file for storage, with no database or external APIs
- Git, GitHub, and IntelliJ IDEA

## Setup
You only need a JDK (version 17 or newer) installed. Maven downloads itself through the included wrapper.

```
git clone https://github.com/Sujonion/Grade-Planner.git
cd Grade-Planner
./mvnw compile exec:java
```

On Windows, use `.\mvnw.cmd compile exec:java` instead. The first run downloads Maven and Gson, so it needs an internet connection. After that, a menu appears and you type the number of an option. Your data saves to courses.json in the folder you run from, and that file is left out of the repo on purpose so your grades stay private.

## Example Run
This session creates a course called Test with Exams worth 60 percent and Homework worth 40 percent. It then adds one graded exam, one upcoming exam, and two graded homeworks.

```
1. Add a course
2. Add an assignment
3. View current grades
4. Target grade calculator
5. Rank upcoming assignments
6. What-if mode
7. Exit
Choose an option > 1
Course name > Test
Weight left to assign is 100.00 percent
Category name > Exams
Weight in percent > 60
Weight left to assign is 40.00 percent
Category name > Homework
Weight in percent > 40
Added Test.
```

After adding the four assignments with option 2 (Exam 1 graded at 80, Exam 2 upcoming, Homework 1 at 100, Homework 2 at 90), the other features look like this.

```
Choose an option > 3
Test - 86.00%

Choose an option > 4
1. Test
Pick a course > 1
Target grade as a percent > 90
You need an average of 93.33% on the remaining work.
Most important upcoming work
1. Exam 2 (Exams) can move your final grade by up to 30.00 points

Choose an option > 6
1. Test
Pick a course > 1
1. Exam 2
Pick an assignment > 1
Hypothetical score as a percent from 0 to 100 > 100
Your grade would go from 86.00% to 92.00%
```

## Roadmap
- [x] Project structure, Eisenhower matrix, and system diagram
- [x] Data classes for courses, categories, and assignments
- [x] Menu and course entry with weight validation
- [x] Assignment entry for graded and upcoming work
- [x] Current grade calculation
- [x] Save and load with Gson
- [x] Target grade calculator
- [x] Upcoming assignment ranking
- [x] Maven Wrapper and setup instructions
- [x] What-if mode
- [ ] Due dates, with ranking that combines impact and how soon work is due
- [ ] Syllabus rules such as dropping the lowest quiz and extra credit
- [ ] Custom letter grade scales and a semester GPA estimate

## Demo
[YouTube Video Link](https://youtu.be/xsivFdoiuMg)
