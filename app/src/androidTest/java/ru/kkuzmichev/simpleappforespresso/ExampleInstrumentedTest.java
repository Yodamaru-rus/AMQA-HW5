package ru.kkuzmichev.simpleappforespresso;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasAction;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasData;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;

import android.content.Intent;
import android.net.Uri;

import androidx.test.espresso.ViewInteraction;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.rule.ActivityTestRule;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


import static org.hamcrest.Matchers.allOf;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    @Rule
    public ActivityTestRule<MainActivity> activityTestRule =
            new ActivityTestRule<>(MainActivity.class);

    @Test
    public void testName() {
        ViewInteraction mainText = onView(
                withId(R.id.text_home)
        );
        mainText.check(
                matches(
                        withText("This is home fragment")
                )
        );
    }
    @Rule
    public IntentsTestRule intentsTestRule =
            new IntentsTestRule(MainActivity.class);
    @Test
    public void espressoV1() {
        onView(withId(R.id.toolbar)).perform(click());
        ViewInteraction element = onView(
                allOf(withId(R.id.action_settings),withText("Settings"))
        );
        element.check(
                matches(isDisplayed()));
        element.perform(click());
        intended(allOf(
                hasAction(Intent.ACTION_VIEW),
                hasData("https://google.com/")
        ));
    }

    @Test
    public void espressoV2() {
        onView(withId(R.id.toolbar)).perform(click());
        ViewInteraction element = onView(
                allOf(withId(R.id.action_settings),withText("Settings"))
        );
        element.check(
                matches(isDisplayed()));
        Intents.init();
        element.perform(click());
        intended(allOf(hasAction(Intent.ACTION_VIEW), hasData("https://google.com/")));
        Intents.release();
    }
}