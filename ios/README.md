# Mausam on iPhone / iPad

## Easiest (free, works today): Add to Home Screen
1. Open https://aviraj25-mausam.github.io/ in **Safari** on the iPhone.
2. Tap Share -> **Add to Home Screen**. It opens full screen like an app.
Note: on iPhone, notifications/morning alert only work for apps added to the Home Screen (iOS 16.4+).

## Real App Store app (needs Apple Developer account, 99 USD/year)
The "Build iOS app" workflow wraps the site with Capacitor and builds an unsigned Simulator app.
To get an installable/App Store build you must sign it with your Apple certificate and
provisioning profile (add them as repo secrets and an archive step). Apple also needs real
app features beyond a plain website wrapper, so keep the widgets/notifications in mind.
