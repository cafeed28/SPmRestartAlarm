package com.cafeed28.spmrestartalarm;

import java.util.function.Function;

// todo rename
public class Thingamabob {
    private final int mTicksCount; // todo rename to fires or smth
    private final long mDelayBetweenTicks;
    private final Function<Integer, Void> mCallback;
    private final CountdownTimer mTimer = new CountdownTimer();
    private int mRemainingTicks;

    public Thingamabob(int ticksCount, long delayBetweenTicks, Function<Integer, Void> callback) {
        mTicksCount = ticksCount;
        mDelayBetweenTicks = delayBetweenTicks;
        mCallback = callback;
    }

    public void start() {
        assert !isRunning();
        mRemainingTicks = mTicksCount;
    }

    public void stop() {
        mRemainingTicks = 0;
    }

    public boolean isRunning() {
        return mRemainingTicks > 0;
    }

    public void tick() {
        if (mRemainingTicks <= 0) return;
        if (!mTimer.isPassed()) return;

        mCallback.apply(mRemainingTicks);

        mTimer.schedule(mDelayBetweenTicks);
        mRemainingTicks--;
    }
}
