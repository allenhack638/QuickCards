# How to test QuickCards

Thanks for testing. This takes about 15 minutes. Use test cards only; never put a real card
into a test build.

## Join

1. [Join the testers group](https://groups.google.com/g/quickcards-testers) with your Google account.
2. [Become a tester](https://play.google.com/apps/testing/com.quickcards.app), then install
   QuickCards from Google Play.
3. **Stay opted in and keep the app installed for 14 days.** Google counts testers who stay in
   the test for 14 days in a row.

## Test card

Use `4111 1111 1111 1111` (a public Visa test number), any future expiry such as `12/30`, any
3-digit CVV and a made-up holder and bank. It cannot pay for anything.

## Checklist

Tick each one and note the date. If something looks wrong, use **Settings › About › Send
feedback**. It opens a short form with the app version, phone and Android version already filled in; you write the rest.

| # | Try this | Expect | Date |
|---|---|---|---|
| 1 | Add the test card (holder, number, expiry, CVV, bank, card type Credit) | It shows on Home, number masked to the last 4 | |
| 2 | Tap **Copy** on the card tile | Unlock prompt once, then "copied"; paste it somewhere to check | |
| 3 | Copy again within a minute | No second prompt (instant-copy window) | |
| 4 | Look at the notification shade after copying | A silent notification with expiry and CVV for a short time, never on the lock screen | |
| 5 | Open the card and reveal the CVV | It shows, then hides again after about 5 seconds | |
| 6 | Settings › Copying › Autofill, then a card-number field in any app's checkout | QuickCards offers your cards; tapping one fills the fields | |
| 7 | Settings › Backup › Export backup with a password, then Erase all data (test cards only), then Import cards › QuickCards backup | The card comes back | |
| 8 | Edit the card: set a payment due day 1-2 days from today | A "Due in N days" strip on the card, and a reminder notification at about 09:00 | |
| 9 | Set a statement day too, add a second credit card | One card shows a "Best today" chip; tap it for the reason | |
| 10 | Leave the app for a while and come back | It asks to unlock (if App lock is on) | |

## Why screenshots come out black

QuickCards blocks screenshots and screen recording (Android `FLAG_SECURE`) so card numbers
never end up in your gallery or the recent-apps preview. A black screenshot is expected, not a
bug. Describe what you saw in words instead.

## What QuickCards never does

It has no internet permission, no account and no analytics. Your test cards stay on your phone.
Uninstalling removes them.
