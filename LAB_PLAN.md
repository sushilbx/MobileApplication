# Mobile App Development lab plan

Lab report submission opens 9 June 2027 and is due 16 June 2027, 12:00 AM (midnight at the start of the 16th, so treat 15 June as the last day).

Design: https://claude.ai/artifact/CAQrNTv28duUUJ8tDbKncb

## Approach

- One app: a home screen lists all 15 experiments, and each opens its own screen.
- Kotlin, XML layouts, view binding and Navigation, which this project already uses.
- One fragment and one layout per experiment, so each can be shown separately in the report.

## Shared look

| Item | Value |
|---|---|
| Header | Yellow `#FFC928` |
| Text and main buttons | Ink `#17181C` |
| Selected items and links | Blue `#2146D0` |
| Result boxes | Pale yellow `#FFF3CC` |
| Font | Figtree, bundled in `res/font` |
| Buttons and fields | 56dp high, 14dp corners |
| Screen side margin | 20dp |

## Experiments

| No. | Fragment | Main Android parts | Done when |
|---|---|---|---|
| 1 | `HelloWorldFragment` | `TextView` | "Hello World" shows |
| 2 | `ButtonMessageFragment` | `Button`, click listener | Tapping shows the message on screen |
| 3 | `AddNumbersFragment` | `EditText`, `toDoubleOrNull()` | The sum is right; empty input shows an error |
| 4 | `LoginFragment` | `TextInputLayout` | Empty fields show errors; password can be shown or hidden |
| 5 | `TextColorFragment` | `setTextColor()` | Each tap changes the colour |
| 6 | `ShowImageFragment` | `ImageView`, drawable | The image shows with a content description |
| 7 | `ToastFragment` | `Toast.makeText()` | Tapping shows a Toast |
| 8 | `StudentFormFragment` | `EditText`, `Spinner` | Submit shows name, roll number and course |
| 9 | `CalculatorFragment` | `GridLayout`, `Button` | Addition and subtraction work, including decimals |
| 10 | `ItemListFragment` | `RecyclerView`, adapter | The list scrolls; tapping an item shows its name |
| 11 | `HobbiesFragment` | `CheckBox` | All ticked hobbies are shown |
| 12 | `GenderFragment` | `RadioGroup`, `RadioButton` | Only one choice can be selected |
| 13 | `PickDateFragment` | `DatePickerDialog` | The chosen date is shown |
| 14 | `MusicPlayerFragment` | `MediaPlayer`, `res/raw` audio | Play and pause work; the player is released on exit |
| 15 | `OpenWebsiteFragment` | `WebView`, `INTERNET` permission | An https page loads inside the app |

## Build order

1. **Foundation:** colours, font, styles, home list and navigation. Remove the template's sample fragments, menu and floating button.
2. **Basics:** experiments 1, 2, 5, 6 and 7.
3. **Input:** experiments 3, 4, 8 and 9.
4. **Selection and lists:** experiments 10, 11, 12 and 13.
5. **Media and web:** experiments 14 and 15.
6. **Check:** build the app, run every "Done when" item on an emulator, and test rotation and the keyboard.
7. **Lab report:** for each experiment, add the aim, code, screenshot and result, following the university's format.

## Needed from you

- The "Student Lab Report Format" file from the LMS.
- A music file for experiment 14, or approval to use a simple generated tone.
- Confirmation that one app is acceptable, if your teacher expects 15 separate projects.
