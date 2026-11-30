# Grade-Planner
A Java CLI that tracks course grades and shows where to spend your study time.

## The Problem
Every course uses its own grading breakdown, so it is hard to know where I actually stand during the semester. I found myself guessing which assignments matter more and spending my time inefficiently. I wanted to manage my time confidently instead of with a gut feeling.

## How It Works
Add each course with its grading categories and weights, then enter your scores. The program calculates your current grade, tells you what you need on remaining work to hit a target, and ranks upcoming assignments by how much they can move your final grade. Everything saves to a local JSON file.

![System diagram](docs/system-diagram.png)

## Tech Stack
- Java 17
- Gson for JSON saving and loading
- Maven for builds and dependencies
- Local courses.json file for storage, with no database or external APIs
- Git, GitHub, and IntelliJ IDEA
- Maven for builds and dependencies through the Maven wrapper

## Setup
You only need a JDK (version 17 or newer) installed. Maven downloads itself through the included wrapper.

```
git clone https://github.com/Sujonion/Grade-Planner.git
cd Grade-Planner
./mvnw compile exec:java
```

On Windows, use `mvnw.cmd compile exec:java` instead. The first run downloads Maven and Gson, so it needs an internet connection. After that, a menu appears and you type the number of an option. Your data saves to courses.json in the folder you run from.