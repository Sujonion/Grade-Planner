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