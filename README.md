# PamakBook

A simple desktop social network application built for a university course project, simulating a small social platform for students at the University of Macedonia (UoM). Written in **Java** with a **Swing** GUI and graph visualization powered by **JUNG**.

## Features

- **User accounts** — users are created with a name and a university email; email format is validated against the university's address pattern (e.g. `iis2598@uom.edu.gr`) before an account is created.
- **Friendships** — add friends, view friend lists, and see mutual ("common") friends between two users.
- **Groups** — create open `Group`s or `ClosedGroup`s and add members to them; view group memberships per user.
- **Posts / feed** — users can create timestamped posts, and each user's feed aggregates their own posts together with their friends' posts, sorted by date.
- **Friend suggestions** — suggests new friends based on friends-of-friends who aren't already connected.
- **"Infection" / reach simulation** — models how something (e.g. information, or a running joke about contact tracing) could spread through a user's network up to two degrees of separation.
- **Graph visualization** — renders the friendship network as an interactive graph (via [JUNG](http://jung.sourceforge.net/)) and computes the graph's diameter.
- **Swing UI** — a small set of windows/dialogs (`Login`, `Userpage`, `InfectionPage`, and various error dialogs like `alreadytaken`, `notfound`, `fmailformat`) tie the features together into a simple app.

## Tech stack

- Java (project targets Java 21, but the code itself doesn't use anything version-specific)
- Java Swing (GUI)
- [JUNG 2.0.1](http://jung.sourceforge.net/) (graph modeling & visualization) — jars included under `lib/`
- Originally an Eclipse project (`.project` / `.classpath` included)

## Project structure

```
PamakBook/
├── src/                 # All Java source files
│   ├── Main.java        # Entry point — seeds sample users/groups/posts, launches the app
│   ├── User.java        # Core user model: friends, groups, posts, suggestions, "infection"
│   ├── Group.java / ClosedGroup.java
│   ├── Post.java
│   ├── Login.java       # Swing login/entry screen
│   ├── Userpage.java     # Main user dashboard
│   ├── InfectionPage.java
│   ├── Graphinter.java   # JUNG-based friend graph visualization
│   └── ...              # Assorted dialogs (alreadytaken, notfound, fmailformat, etc.)
├── lib/jung2-2_0_1/      # JUNG library jars
├── .classpath / .project # Eclipse project files
└── .gitignore
```

## Running it

**Option 1 — Eclipse**
1. Import as an existing project (`File > Import > Existing Projects into Workspace`).
2. The `lib/jung2-2_0_1` jars are already referenced in `.classpath`.
3. Run `Main.java`.

**Option 2 — Command line**
```bash
# from the project root
mkdir -p bin
javac -cp "lib/jung2-2_0_1/*" -d bin src/*.java
java -cp "bin:lib/jung2-2_0_1/*" Main   # use ; instead of : on Windows
```

Running `Main` seeds a handful of sample users, friendships, groups, and posts, then opens the login window — enter one of the seeded names (e.g. `Makis`, `Maria`, `Nikos`) to explore their user page.

## Notes

This was a course project for Applied Informatics / Information Systems, so some parts (naming, sample data, a couple of Greek strings in the UI) reflect that context rather than a production app. Contributions/forks welcome if you want to build on it.
