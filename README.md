<div align="center">

<img src="docs/assets/banner.svg" alt="MediTrack" width="100%"/>

<br/>

**A pocket-sized medicine reminder that works offline, nags politely, and never forgets.**

<br/>

![Android](https://img.shields.io/badge/Android-10%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Room](https://img.shields.io/badge/Room-SQLite-0B6BCB?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-26C6DA?style=for-the-badge)

[Features](#-features) ·
[How it works](#-how-it-works) ·
[Quick start](#-quick-start) ·
[Structure](#-project-structure) ·
[Roadmap](#-roadmap) ·
[Team](#-the-team)

</div>

---

## 💡 Why MediTrack?

Missing a dose is easy. Remembering five of them at five different times is harder.
MediTrack keeps your medicines in one place and taps you on the shoulder at the right moment.

> 🔒 **Private by design:** no account, no internet, no tracking. Everything lives on your phone.

<table>
<tr>
<td width="33%" align="center"><h3>⏰</h3><b>Daily reminders</b><br/>Set a time once, get notified every day.</td>
<td width="33%" align="center"><h3>📴</h3><b>Works offline</b><br/>Stored locally with Room (SQLite).</td>
<td width="33%" align="center"><h3>🌗</h3><b>Light &amp; dark</b><br/>Material 3 design that follows your phone.</td>
</tr>
</table>

## ✨ Features

| | Feature | Status |
|---|---|---|
| ➕ | Add a medicine with name, dosage, notes and time | ✅ Done |
| 📋 | List sorted by reminder time | ✅ Done |
| 🔔 | Daily notification reminder | ✅ Done |
| 🗑️ | Delete a medicine and cancel its reminder | ✅ Done |
| 🔁 | Reschedule reminders after reboot | 🛠 Planned |
| ✏️ | Edit existing medicines | 🛠 Planned |
| 🆘 | Emergency contacts | 🌟 Stretch goal |

## 🧠 How it works

```mermaid
flowchart LR
    UI["🖼 Compose UI"] --> VM["🧩 MedicineViewModel"]
    VM --> REPO["📦 Repository"]
    REPO --> DB[("💾 Room DB")]
    VM --> SCH["⏱ ReminderScheduler"]
    SCH --> AL["⏰ AlarmManager"]
    AL --> RCV["📡 ReminderReceiver"]
    RCV --> NTF["🔔 Notification"]
```

1. You save a medicine → it goes into Room.
2. A daily alarm is scheduled for that time.
3. When the alarm fires, a receiver posts a notification: *"Time to take Paracetamol"*.

## 🚀 Quick start

**You need:** Android Studio (latest stable) · **JDK 17 or 21** · Android SDK Platform 35

```bash
git clone https://github.com/LncBnvj/MediTrack.git
```

1. In Android Studio choose **File → Open**.
2. Pick the folder that **directly contains** `settings.gradle.kts`.
3. Click **Trust Project** and wait for Gradle sync.
4. Press **Run ▶** on an emulator (API 29+) or your phone.

<details>
<summary><b>📱 Run on a real phone</b></summary>

1. `Settings → About phone` → tap **Build number** 7 times.
2. Enable `Developer options → USB debugging`.
3. Plug in via USB and accept the prompt.
4. Select your phone in the device dropdown and press **Run ▶**.

On Android 13+, allow the notification permission or reminders will not show.
</details>

<details>
<summary><b>🧯 Something broke?</b></summary>

| Problem | Fix |
|---|---|
| No "Gradle JDK" option in Settings | Folder not opened as a Gradle project. Reopen the one with `settings.gradle.kts` |
| `Unsupported class file major version` | Wrong JDK. Use 17 or 21, not 24+ |
| `Unknown attribute android:...` in manifest | Gradle sync has not succeeded. Check the **Build** tab |
| `SDK location not found` | Install the Android SDK or add `sdk.dir` to `local.properties` |
| No notification | Enable notifications for MediTrack in phone settings |

More in [`docs/SETUP.md`](docs/SETUP.md).
</details>

## 🗂 Project structure

```
MediTrack/
├── app/src/main/
│   ├── java/com/meditrack/
│   │   ├── data/            💾 entity · DAO · database · repository
│   │   ├── notifications/   🔔 channel · scheduler · receiver
│   │   ├── viewmodel/       🧩 MedicineViewModel
│   │   ├── ui/              🖼 screens · theme · root
│   │   ├── MainActivity.kt
│   │   └── MeditrackApp.kt
│   ├── res/
│   └── AndroidManifest.xml
├── gradle/                  📚 version catalog + wrapper
├── docs/                    📝 setup notes · banner
├── CONTRIBUTING.md
├── LICENSE
└── README.md
```

## 🛠 Built with

| | |
|---|---|
| **Language** | Kotlin 2.0 |
| **UI** | Jetpack Compose · Material 3 |
| **Database** | Room + KSP |
| **Reminders** | AlarmManager · NotificationCompat |
| **Architecture** | MVVM |
| **Build** | Gradle 8.9 (Kotlin DSL) · AGP 8.5 |
| **SDK** | min 29 · target 35 |

## 🗺 Roadmap

- [x] Add / delete medicines
- [x] Daily reminders
- [ ] Reschedule after reboot
- [ ] Edit medicines
- [ ] "Taken" history
- [ ] Emergency contacts

## 👥 The team

**Group 12 · CS 312 Mobile Computing · CS 3104**

| | Name | Role |
|---|---|---|
| 🧭 | **Lance T. Buenviaje** | Project Lead |
| 🎨 | **Frances Iroll Fabellar** | GUI Designer |
| ⚙️ | **John Christian De Castro** | Backend Developer |

## 🤝 Contributing

Branch → commit → pull request into `main`. Details in [`CONTRIBUTING.md`](CONTRIBUTING.md).

## ⚠️ Disclaimer

MediTrack is a school project and is not a substitute for professional medical advice.

---

<div align="center">

Made with ☕ and Kotlin by **Group 12**

<sub>Licensed under the [MIT License](LICENSE)</sub>

</div>
