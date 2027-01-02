# EVENTRA — Campus Event Risk & Readiness System

A Java Swing desktop application for organizing campus-event preparation across committee divisions.

## Run in Apache NetBeans
1. Open Apache NetBeans.
2. Choose **File → Open Project**.
3. Select this `PROJECTEVENTRA` folder (the folder containing `pom.xml`).
4. Wait for Maven dependencies to finish loading.
5. Right-click the project and choose **Run**.

Main class: `eventra.views.EventraApp`

## Demo login
- Username: `admin`
- Password: `eventra123`

## Features
- Login screen and dashboard.
- Task checklist: add, filter, change completion status, and delete tasks.
- Division readiness overview for Acara, Publikasi, Logistik, Keuangan, and Dokumentasi.
- Automatic completion percentages and task summaries.
- Task data is saved locally in `eventra-tasks.csv` in the current user's home folder.

## Technology
- Java 17+
- Java Swing / AWT
- Maven
- No third-party runtime dependencies

This is a desktop prototype. The demo login is local and is not intended for production security.
