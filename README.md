# 💊 MediTrack

> A simple Android medicine reminder app that helps you take the right dose at the right time.

![Platform](https://img.shields.io/badge/platform-Android%2010%2B-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)
![Room](https://img.shields.io/badge/Database-Room-blue)
![License](https://img.shields.io/badge/license-MIT-green)

Final project for **CS 312 – Mobile Computing**, Computer Science Department (1st Semester, AY 2026–2027).

---

## 📖 Table of Contents
- [About](#-about)
- [Features](#-features)
- [Screenshots](#-screenshots)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Running the App](#-running-the-app)
- [Troubleshooting](#-troubleshooting)
- [Roadmap](#-roadmap)
- [Team](#-team)
- [Contributing](#-contributing)
- [License](#-license)

---

## 📌 About
Many people forget to take their medicine on time. **MediTrack** lets users save their
medicines, set a daily reminder time, and receive a notification when it is time to
take a dose. All data is stored locally on the device, so no account or internet
connection is needed.

## ✨ Features
- ➕ Add a medicine with name, dosage, notes and reminder time
- ⏰ Daily notification reminders
- 📋 View all medicines sorted by time
- 🗑️ Delete medicines (and cancel their reminders)
- 💾 Offline local storage using Room (SQLite)
- 🌗 Light and dark theme (Material 3)

## 📱 Screenshots
| Medicine List | Add Medicine | Notification |
|---|---|---|
| _coming soon_ | _coming soon_ | _coming soon_ |

> Put your images in `docs/screenshots/` and link them here, e.g.
> `![List](docs/screenshots/list.png)`

## 🛠 Tech Stack
| Area | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Local database | Room (SQLite) with KSP |
| Reminders | AlarmManager + Android Notification Manager |
| Architecture | MVVM (data / viewmodel / ui layers) |
| Min SDK / Target SDK | 29 (Android 10) / 35 |
| Build tool | Gradle (Kotlin DSL) with version catalog |

## 🗂 Project Structure
```
MediTrack/
├── app/
│   └── src/main/
│       ├── java/com/meditrack/
│       │   ├── data/             # Room entity, DAO, database, repository
│       │   ├── notifications/    # Notification channel, scheduler, receiver
│       │   ├── viewmodel/        # MedicineViewModel
│       │   ├── ui/
│       │   │   ├── screens/      # MedicineListScreen, AddMedicineScreen
│       │   │   ├── theme/        # Material 3 theme
│       │   │   └── MediTrackRoot.kt
│       │   ├── MainActivity.kt
│       │   └── MeditrackApp.kt
│       ├── res/                  # strings, colors, themes, launcher icon
│       └── AndroidManifest.xml
├── gradle/
│   ├── libs.versions.toml        # dependency versions
│   └── wrapper/
├── docs/                         # setup notes, screenshots
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── CONTRIBUTING.md
├── LICENSE
└── README.md
```

## 🚀 Getting Started

### Requirements
- [Android Studio](https://developer.android.com/studio) (latest stable)
- **JDK 17 or 21** (Android Studio's bundled JBR works)
- Android SDK Platform **35**
- An emulator (API 29+) or an Android phone with USB debugging

### Installation
```bash
git clone https://github.com/LncBnvj/MediTrack.git
cd MediTrack
```
1. Open Android Studio → **File → Open**.
2. Select the folder that **directly contains** `settings.gradle.kts`.
3. Click **Trust Project** and wait for Gradle sync to finish.
4. Set **Settings → Build Tools → Gradle → Gradle JDK** to JDK 17 or 21 if asked.

## ▶️ Running the App

**Emulator**
1. `Tools → Device Manager → Create Device` (any phone, API 29+).
2. Select it in the device dropdown and press **Run ▶**.

**Physical phone**
1. On the phone: `Settings → About phone`, tap **Build number** 7 times.
2. Turn on `Developer options → USB debugging`.
3. Connect by USB and accept the debugging prompt.
4. Select your phone in the device dropdown and press **Run ▶**.

> On Android 13+, allow the **notification permission** when the app asks, or
> reminders will not appear.

## 🧯 Troubleshooting
| Problem | Fix |
|---|---|
| Gradle JDK option is missing | The folder was not opened as a Gradle project. Reopen the folder containing `settings.gradle.kts` |
| `Unsupported class file major version` | Wrong JDK. Use JDK 17 or 21, not 24+ |
| `SDK location not found` | Install the Android SDK, or create `local.properties` with `sdk.dir=...` |
| `Unknown attribute android:...` in the manifest | Gradle sync has not succeeded yet. Check the **Build** tab for the first red error |
| No reminder notification | Enable notifications for MediTrack in phone settings |

More details in [`docs/SETUP.md`](docs/SETUP.md).

## 🗺 Roadmap
- [x] Add and delete medicines
- [x] Daily reminder notifications
- [ ] Re-schedule reminders after device reboot
- [ ] Edit existing medicines
- [ ] Mark a dose as taken / history
- [ ] Emergency contacts _(stretch goal)_

## 👥 Team
**Group 12 – CS 312 / CS 3104**

| Name | Role |
|---|---|
| Lance T. Buenviaje | Project Lead |
| Frances Iroll Fabellar | GUI Designer |
| John Christian De Castro | Backend Developer |

## 🤝 Contributing
1. Create a branch: `git checkout -b feature/your-feature`
2. Commit your changes: `git commit -m "Add your feature"`
3. Push the branch: `git push origin feature/your-feature`
4. Open a Pull Request into `main`

See [`CONTRIBUTING.md`](CONTRIBUTING.md) for the full guidelines.

## 📄 License
Distributed under the MIT License. See [`LICENSE`](LICENSE) for details.
