# GlassPaint

The Glass demo opens a 4 × 4 drawing grid. Start it with “OK Glass, show me a demo”.
Swipe forward or backward to move the white cursor one square at a time, in reading order.
The cursor wraps at either end. Tap to paint a cyan square or erase it.
Swipe down to exit. Android can restore the drawing when recreating the activity.
Closing the demo ends the drawing session.

The app targets Glass Development Kit Preview 19 with Android build tools 20.0.0.
See the [Glass gesture guide](https://developers.google.com/glass/develop/gdk/touch)
for the touchpad API. The separate `helloworld` sample retains its custom
[development voice trigger](https://developers.google.com/glass/develop/gdk/voice#using_unlisted_voice_commands_for_development).

## Offline grid tests

From `HelloGlass`, run these commands with a JDK. No GDK or Gradle installation is needed.

```sh
out=$(mktemp -d)
javac -d "$out" app/src/main/java/com/example/jason/helloglass/PixelGrid.java tests/PixelGridTest.java &&
  java -cp "$out" com.example.jason.helloglass.PixelGridTest
rm -r "$out"
```
