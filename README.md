# Workout Logs Tracker

A Java console application for tracking workouts, built for CMPT 213 Assignment 1.
Add, list, and remove workouts, view workouts by calories burned, and see calorie
summaries. Entries are saved to `list.json` between sessions. Local workout data
is excluded from Git.

## Run

Install a Java Development Kit (JDK). The Gson dependency is included in `lib/`.
From the project directory on macOS or Linux:

```sh
mkdir -p bin
javac -cp "lib/*" -d bin src/cmpt213/assignment/workoutlogstracker/*.java
java -cp "bin:lib/*" cmpt213.assignment.workoutlogstracker.WorkoutLogsTracker
```

On Windows, use `bin;lib/*` as the runtime classpath instead of `bin:lib/*`.

Follow the console menu to manage workout entries. Quit through the menu to save
your changes.

## Project structure

- `src/`: Java source code
- `lib/`: Gson dependency
- `docs/`: generated Javadoc documentation; open `docs/index.html`
- `.vscode/`: Java project settings for Visual Studio Code
- `bin/`: compiled classes (generated locally and excluded from Git)
