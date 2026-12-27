# Fast Track

A small Android app that opens the Fast-Track Plan Tracker (a Claude artifact) in a Chrome Custom Tab.
It uses Chrome's sign-in, so workout and weigh-in logs stay synced with Claude, and every change to the
tracker shows up the next time the app opens. Nothing in this repo holds personal data.

Each push to `main` builds a signed APK with GitHub Actions and publishes it as the latest release:
`releases/latest/download/FastTrack.apk`.
