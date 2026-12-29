# PersonelNoteKotlin

An Android notes app that saves everything on the device first and syncs with a server afterwards. Built with Kotlin and Jetpack Compose; its backend is [PersonelNotes](https://github.com/UmutGuvenUslu/PersonelNotes).

<p>
  <img src="images/notes.png" width="260" alt="Note list with category filter and priorities" />
  <img src="images/new-note.png" width="260" alt="Form for adding a new note" />
</p>

<sub>Screenshots use sample data. The interface is in Turkish.</sub>

## Features

- Add, edit and delete notes with a priority and category
- Filter by category and page through the list
- Keep working offline: changes stay on the device and are sent once there is a connection
- Token-based sign-in; admins see all notes and can assign them to other users

The first sign-in needs a connection to the server.

## How syncing works

```mermaid
flowchart LR
    UI[Compose screens] --> VM[ViewModel]
    VM --> Repo[Repository]
    Repo --> Room[(Room)]
    Room -- Flow --> UI
    Repo <-- Retrofit --> API[PersonelNotes API]
    WM[WorkManager] --> Repo
```

Every change is written to Room as unsynced and the app tries to send it right away. While the app is open it syncs once a minute; in the background WorkManager does it every 15 minutes. A note that exists on the server is only marked as deleted at first, and removed from the device after the server confirms.

## Tech stack

Jetpack Compose (Material 3), ViewModel, Coroutines and Flow, Room, Retrofit with OkHttp, WorkManager, DataStore

## Getting started

You need Android Studio and JDK 17 or 21.

1. Run the [PersonelNotes](https://github.com/UmutGuvenUslu/PersonelNotes) backend.
2. Clone this repository:

   ```bash
   git clone https://github.com/UmutGuvenUslu/PersonelNoteKotlin.git
   ```

3. Open the project in Android Studio and run it on an emulator. By default the app connects to `http://10.0.2.2:1880/`, which is Node-RED running on the same computer.
4. To use a physical device or another server, add its address to `local.properties` in the project root and rebuild:

   ```properties
   api.baseUrl=https://your-server.example.com/
   ```

   This file is not committed to Git.

## Project structure

```text
app/src/main/java/com/example/personelnotekotlin/
├── MainActivity.kt   Session check and sync startup
├── data/             Room, Retrofit, repositories, session and sync
├── screen/           Screens and view models
└── ui/theme/         Theme
```

## License

The source code is available under the [MIT License](LICENSE).
