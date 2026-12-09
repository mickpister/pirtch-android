<p align="center">
  <img src="fastlane/metadata/android/en-US/images/icon.png" alt="Pirtch logo: a blue bird perched on a black branch, holding an olive branch" width="160">
</p>

<h1 align="center">Pirtch for Android</h1>

<p align="center">
  A decentralized social network client for Android.
</p>

## About

Pirtch for Android is a client for decentralized social networks built on open, federated protocols. With one account you can follow people across the fediverse, read your home timeline in chronological order, and post text, images, video, audio and polls to your followers or to the public.

This project is a fork of [Mastodon for Android](https://github.com/mastodon/mastodon-android), rebranded as Pirtch.

## Features

- **Chronological home feed** with no algorithms, ads or clickbait
- **Explore** trending posts, hashtags, links and people
- **Post** with threads, polls, content warnings, and high-quality images, video and audio
- **Follow hashtags** to keep up with topics in real time
- **Lists and filters** to organize who you follow and hide words or phrases you don't want to see
- **Notifications**, including an optional bell to be notified whenever a specific person posts
- **Multiple accounts** with quick switching between them
- **QR codes** to share and scan profiles
- **Themes** that follow your device's color scheme, in light or dark mode
- **Translations** into dozens of languages (see [Translations](#translations))

## Building

### Requirements

- JDK 21 (CI uses Temurin 21; the app's Java source level is 17)
- Android SDK with platform `android-37.0` (compile SDK 37, target SDK 37, minimum SDK 23)
- Gradle 8.13 via the included wrapper, with Android Gradle Plugin 8.13.2

### Build from the command line

Clone the repository and point Gradle at your Android SDK:

```shell
git clone https://github.com/mickpister/pirtch-android.git
cd pirtch-android
echo "sdk.dir=$ANDROID_SDK_ROOT" > local.properties
```

Then run the same checks CI runs (build the debug APK, run unit tests and lint):

```shell
./gradlew --no-daemon assembleDebug testDebugUnitTest lintDebug
```

The debug APK is written to `pirtch/build/outputs/apk/debug/`.

To build a release APK instead:

```shell
./gradlew assembleRelease
```

You can also open the project in Android Studio and build the `pirtch` app module from there.

## Contributing

Contributions are welcome through [pull requests](https://github.com/mickpister/pirtch-android/pulls) against the `master` branch. To report a bug or suggest an improvement, open a pull request describing it (GitHub Issues are currently disabled for this repository). Please keep each pull request focused on a single change and make sure the build, unit tests and lint pass locally before submitting:

```shell
./gradlew --no-daemon assembleDebug testDebugUnitTest lintDebug
```

## Translations

The app's strings live in `pirtch/src/main/res/values/strings.xml` (English). Existing translations are in the `pirtch/src/main/res/values-<locale>/` folders, and translated store descriptions are in `fastlane/metadata/android/`. To improve or add a translation, open a pull request that updates the relevant files.

## Distribution

Pirtch for Android is intended for distribution as a free APK through [F-Droid](https://f-droid.org/) and other free APK stores. It is not published on Google Play.

## License and attribution

Pirtch for Android is free software released under the [GNU General Public License v3.0](./LICENSE), the same license as the upstream project.

It is a fork of [Mastodon for Android](https://github.com/mastodon/mastodon-android). Copyright for the original work belongs to Mastodon gGmbH and the upstream contributors.

The Mastodon name and logo are trademarks. If you intend to redistribute a modified version of this app, use a unique name and icon for your app that does not mistakenly imply any official connection with or endorsement by the Mastodon non-profit organisation.
