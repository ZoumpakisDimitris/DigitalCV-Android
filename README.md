# DigitalCV

My CV as an Android app, written in Java. I also built the same idea in Microsoft Power Apps, so this repo compares the two.

| Home | Experience | Contact | Skills (dark) | Quiz (dark) |
|---|---|---|---|---|
| ![Home screen](docs/android/home-light.png) | ![Experience screen](docs/android/experience-light.png) | ![Contact form](docs/android/contact-light.png) | ![Skills screen in dark mode](docs/android/skills-dark.png) | ![Quiz in dark mode](docs/android/quiz-dark.png) |

## What it does

- **CV screens** for experience, education and skills
- **Dark mode** that follows the phone until you choose, then remembers your choice
- **Contact form** that checks your input and opens your own email app with the message filled in
- **Quiz** on how well you read the CV
- **No internet permission.** Links open in your browser, and nothing is collected

## Run it

Open the folder in Android Studio and press Run. It needs Android 7.0 (API 24) or later. From a terminal:

```bash
./gradlew assembleDebug        # build the app
./gradlew testDebugUnitTest    # run the tests, no phone or emulator needed
```

The tests cover navigation, dark mode, the contact form, the quiz and the missing internet permission. They also draw every screen in light and dark mode to `app/build/screenshots`, which is where the pictures above come from.

## The Power Apps version

Same CV, built as a low-code tablet app with its data in a SharePoint list.

| Work experience | Interests |
|---|---|
| ![Work screen with a form for adding experience](docs/power-apps/work_screen.png) | ![Interests gallery](docs/power-apps/interests_screen.png) |

| | Android | Power Apps |
|---|---|---|
| Built with | Java and XML layouts | Visual designer and formulas |
| CV content lives in | The app itself | A SharePoint list |
| Changing the CV | Needs a new build | Add an entry from the app |
| Works offline | Yes, apart from links and sending email | Not built for it |
| Automated tests | Yes | None |
| Source in this repo | Yes | Screenshots only |

## Background

Both started as coursework for CSE335 Smartphone Programming at European University Cyprus. I later reworked the Android app: new layouts, working dark mode, form checks and tests, and no embedded map or web page.
