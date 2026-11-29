<div align="center">

# 𝓜𝓮𝓭𝓲𝓣𝓻𝓪𝓬𝓴

<sub>──────────&nbsp;&nbsp;M E D I C I N E &nbsp; R E M I N D E R&nbsp;&nbsp;──────────</sub>

*Never miss a dose. The right medicine, at the right time.*

<br/>

![Android](https://img.shields.io/badge/Android-10%2B-3DDC84?style=flat-square&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)
![Room](https://img.shields.io/badge/Room-SQLite-0B6BCB?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-26C6DA?style=flat-square)

[Overview](#overview) |
[Features](#features) |
[Architecture](#architecture) |
[Getting Started](#getting-started) |
[Project Structure](#project-structure) |
[Roadmap](#roadmap) |
[Team](#team)

</div>

---

## Overview

MediTrack helps users stay consistent with their medication. Users save their medicines,
set a daily reminder time, and receive a notification when a dose is due.

All data is stored locally on the device. The app requires no account and no internet
connection.

Developed as the final project for **CS 312 - Mobile Computing** (Group 12, Section CS 3104).

## Features

| Feature | Status |
|---|---|
| Add a medicine with name, dosage, notes and reminder time | Complete |
| View medicines sorted by reminder time | Complete |
| Daily notification reminders | Complete |
| Delete a medicine and cancel its reminder | Complete |
| Light and dark theme (Material 3) | Complete |
| Reschedule reminders after device reboot | Planned |
| Edit existing medicines | Planned |
| Emergency contacts | Stretch goal |

## Architecture

The app follows an MVVM structure with a clear separation between data, presentation
and notification logic.

```mermaid
flowchart LR
    UI["Compose UI"] --> VM["MedicineViewModel"]
    VM --> REPO["MedicineRepository"]
    REPO --> DB[("Room Database")]
    VM --> SCH["ReminderScheduler"]
    SCH --> AL["AlarmManager"]
    AL --> RCV["ReminderReceiver"]
    RCV --> NTF["Notification"]
```

1. The user saves a medicine, which is stored in Room.
2. `ReminderScheduler` registers a repeating daily alarm for the chosen time.
3. When the alarm fires, `ReminderReceiver` posts a notification with the medicine name and dosage.

## Tech Stack

| Area | Technology |
|---|---|
| Language | Kotlin 2.0 |
| UI | Jetpack Compose, Material 3 |
| Database | Room with KSP |
| Reminders | AlarmManager, NotificationCompat |
| Architecture | MVVM |
| Build | Gradle 8.9 (Kotlin DSL), Android Gradle Plugin 8.5, version catalog |
| SDK | Minimum 29 (Android 10), target 35 |

## Getting Started

### Requirements

- Android Studio (latest stable release)
- JDK 17 or 21
- Android SDK Platform 35
- An emulator running API 29 or higher, or a physical Android device

### Installation

```bash
git clone https://github.com/LncBnvj/MediTrack.git
```

1. In Android Studio, choose **File > Open**.
2. Select the folder that directly contains `settings.gradle.kts`.
3. Select **Trust Project** and wait for the Gradle sync to finish.
4. If prompted, set **Settings > Build Tools > Gradle > Gradle JDK** to JDK 17 or 21.
5. Select a device and press **Run**.

### Running on a physical device

1. Open **Settings > About phone** and tap **Build number** seven times.
2. Enable **Developer options > USB debugging**.
3. Connect the device by USB and accept the debugging prompt.
4. Select the device in Android Studio and press **Run**.

On Android 13 and later, grant the notification permission when prompted. Reminders
will not appear without it.

### Troubleshooting

| Problem | Solution |
|---|---|
| "Gradle JDK" option is missing in Settings | The folder was not opened as a Gradle project. Reopen the folder that contains `settings.gradle.kts`. |
| `Unsupported class file major version` | Incompatible JDK. Use JDK 17 or 21. |
| `Unknown attribute android:...` in the manifest | Gradle sync has not succeeded. Check the **Build** tab for the first error. |
| `SDK location not found` | Install the Android SDK or add `sdk.dir` to `local.properties`. |
| No reminder notification | Enable notifications for MediTrack in the device settings. |

Additional notes are available in [`docs/SETUP.md`](docs/SETUP.md).

## Project Structure

```
MediTrack/
├── app/src/main/
│   ├── java/com/meditrack/
│   │   ├── data/            Room entity, DAO, database, repository
│   │   ├── notifications/   Channel, scheduler, receiver
│   │   ├── viewmodel/       MedicineViewModel
│   │   ├── ui/              Screens, theme, root composable
│   │   ├── MainActivity.kt
│   │   └── MeditrackApp.kt
│   ├── res/
│   └── AndroidManifest.xml
├── gradle/                  Version catalog and wrapper configuration
├── docs/                    Setup notes
├── CONTRIBUTING.md
├── LICENSE
└── README.md
```

## Roadmap

- [x] Add and delete medicines
- [x] Daily reminders
- [ ] Reschedule reminders after reboot
- [ ] Edit medicines
- [ ] Dose history
- [ ] Emergency contacts

## Team

**Group 12 - CS 312 Mobile Computing**

| Name | Role |
|---|---|
| Lance T. Buenviaje | Project Lead |
| Frances Iroll Fabellar | GUI Designer |
| John Christian De Castro | Backend Developer |

## Contributing

Create a feature branch, commit your changes, and open a pull request into `main`.
See [`CONTRIBUTING.md`](CONTRIBUTING.md) for details.

## Disclaimer

MediTrack is an academic project and is not a substitute for professional medical advice.

## License

Released under the [MIT License](LICENSE).
