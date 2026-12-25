# Google Play — Store Listing & Console Answers

Prepared for **LahLah Scan**, formerly Tertiary Scanner (`sg.com.tertiarycourses.scanner`). Production track.

## Store listing

The live title, short description and full description are in `listing.json`, published by
`scripts/play_release.py`.

**App category:** Productivity
**Tags:** document scanner, PDF, OCR, scan
**Contact email:** sales@tertiarycourses.com.sg
**Website:** https://www.tertiaryinfotech.com
**Privacy Policy URL:** https://www.tertiaryinfotech.com/privacy

## Graphic assets (in this folder)
- App icon: `icon-512.png` (512×512)
- Feature graphic: `feature-1024x500.png` (1024×500)
- Phone screenshots: `screenshots/`

## Content rating questionnaire (IARC)
- Category: **Utility, Productivity, Communication, or Other**
- Violence / sexual / nudity / profanity / drugs / gambling: **No** to all
- User-generated content / sharing: the app can share user files the user creates → answer
  per actual behavior (no in-app social features, no content from other users).
- Does the app share the user's location: **No**
- Expected rating: **Everyone**

## Data safety form
- **Does your app collect or share any of the required user data types?** → **No**
- Data collected: **None**
- Data shared: **None**
- All processing on-device; the app has no network/internet permission for analytics.
- Is all user data encrypted in transit: N/A (no data leaves the device)
- Do you provide a way for users to request data deletion: N/A (no data collected)

## App content declarations
- **Ads:** No, the app does not contain ads.
- **Target audience:** 18+ (or 13+) — not designed for children; no Families program.
- **Government app:** No
- **Financial features:** No
- **Health:** No
- **App access:** All functionality available without special access / login (no credentials
  needed for review).

## Release
- Track: **Production**
- Artifact: `app/build/outputs/bundle/release/app-release.aab` (versionCode 1, versionName 1.0)
- Play App Signing: **Enroll** (recommended) — Google manages the app signing key; our
  keystore is the upload key.
- Release name: `1.0 (1)`
- Release notes (en-US): `First release of Tertiary Scanner — offline document scanning,
  enhancement, OCR, and PDF export.`

> NOTE: New personal Play developer accounts may be required to run a **closed test with 20
> testers for 14 days** before Production is unlocked. Organization accounts are exempt. If the
> Console blocks Production, we start with Closed testing and promote later.
