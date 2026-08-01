![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?logo=android&logoColor=white)
![Compose](https://img.shields.io/badge/Jetpack-Compose-4285F4)
![Material3](https://img.shields.io/badge/Material-3-6750A4)
![Hilt](https://img.shields.io/badge/DI-Hilt-4285F4)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange)

# AppDangerScanner

AppDangerScanner is an Android application that analyzes installed applications and estimates their security risk based on a rule-based scoring system.
The project demonstrates a modular Android architecture and serves as a foundation for a future reusable security scanning SDK.

## Screenshots
<img width="1080" height="2257" alt="Screenshot_20260801-122615" src="https://github.com/user-attachments/assets/6589a169-3d09-49f1-996d-4f895e4aea62" />
<img width="1080" height="2264" alt="Screenshot_20260801-122724" src="https://github.com/user-attachments/assets/a239056b-016e-41a8-9a31-5dec0070ec7e" />
<img width="1080" height="2268" alt="Screenshot_20260801-122715" src="https://github.com/user-attachments/assets/be6c00cc-b670-4b1b-9a62-e2c0508d282e" />

## Features

- Scan installed applications
- Analyze application metadata
- Calculate risk score
- Display risk level for each application
- Material 3 UI
- Multi-module architecture

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Coroutines & Flow
- Hilt
- Room
- MVVM
- Clean Architecture
- Multi-module project

## Project Structure

```
app
core
data
domain
feature
ui
```

## Roadmap

- Advanced rule engine
- Security SDK extraction
- Device security analysis
- PDF reports
- Custom detection rules
- Export scan results
