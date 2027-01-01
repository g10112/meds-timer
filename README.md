# Meds Timer

**One tap starts your medication reminders whenever your day begins.**

Slept in on Saturday? If your prescribed routine allows a flexible start, there’s no need to reset three clock alarms. Set your intervals once, then tap **Start** in the app or on a home-screen widget. Start an hour later and all three reminders move an hour later.

Meds Timer keeps the daily routine simple for people with ADHD, shift workers and anyone whose mornings vary. It’s free, open source and offline. No ads, accounts, tracking or dose logging.

**[Download Meds Timer](https://github.com/g10112/meds-timer/releases/latest)** · Android 14 or newer

**Prefer automatic update checks?** Install [Obtainium](https://obtainium.imranr.dev/) and add `https://github.com/g10112/meds-timer` as a GitHub source. It tracks official signed APK releases. [Quick instructions](docs/INSTALL_AND_UPDATES.md).

**Available now:** GitHub Releases and GitHub-based updates through Obtainium. F-Droid and Google Play listings are being prepared; they are not published yet.

## How it works in the current release (v1.0.0)

1. Install the APK from the latest official GitHub release.
2. Open the app and allow **Notifications** and **Alarms & reminders**.
3. Set your reminder intervals, then press **Start Meds Timer**.
4. When an alarm rings, press **Stop Alarm**. The remaining alarms stay scheduled.

The default reminders are **3 hours 30 minutes, 7 hours and 10 hours 30 minutes after Start**. You can change them to suit your prescribed timings. There are also four home-screen widgets and an optional alarm sound picker.

For setup and common questions, see the **[user guide](docs/USER_GUIDE.md)**.

## Coming in v1.0.1

The [development build](docs/BUILD_AND_PUBLISH.md) adds the following options. The current APK still uses three reminders.

- Choose one, two or three reminders. Changes apply to the next session.
- See the next alarm count down in a quiet notification. Switch it off under **Display**.
- Snooze a ringing reminder for five minutes. The button appears only when there’s room before the next alarm, or when this is the last one.
- Turn on a pure black theme for the main and alarm screens.
- Read the privacy and safety guide offline in the app.

## What you should know

- Your reminders and settings stay on your phone. The app does not collect data or connect to a server.
- It costs nothing and contains no adverts, subscriptions or paid features.
- Rebooting a phone can interrupt alerts. The app restores future reminders and warns when it detects missed reminders.
- **This is a reminder, not medical advice or a dose tracker.** Follow your prescribed schedule. Do not double up on medicine because a reminder was missed. Use a backup alarm for critical doses.

## Help or improve the app

- [Report a problem or suggest an improvement](https://github.com/g10112/meds-timer/issues)
- [Easy guide to making changes](docs/EASY_CHANGES.md)
- [Contributing](CONTRIBUTING.md)
- [Build and publish](docs/BUILD_AND_PUBLISH.md)
- [Privacy](docs/PRIVACY.md)
- [Project principles](PROJECT_PRINCIPLES.md)

**Open source:** [GNU GPL v3 or later](LICENSE). Anyone can inspect and improve the code. Official releases will stay free, without tracking, adverts or subscriptions.

Meds Timer is an independent, community-minded project.
