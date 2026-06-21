package ru.kkuzmichev.simpleappforespresso;

import androidx.test.espresso.IdlingResource;

import java.util.concurrent.atomic.AtomicInteger;

public class SimpleIdlingResource implements IdlingResource {
    private volatile AtomicInteger counter = new AtomicInteger(0);
    private ResourceCallback callback;

    public void increment() {
        counter.getAndIncrement();
    }

    public void decrement() {
        counter.getAndDecrement();
        if (counter.get() == 0 && callback != null) {
            callback.onTransitionToIdle();
        }
    }

    @Override
    public String getName() {
        return "SimpleIdlingResource";
    }

    @Override
    public boolean isIdleNow() {
        return counter.get() == 0;
    }

    @Override
    public void registerIdleTransitionCallback(ResourceCallback callback) {
        this.callback = callback;
    }
}