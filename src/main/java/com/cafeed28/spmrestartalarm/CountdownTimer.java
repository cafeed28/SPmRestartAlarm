package com.cafeed28.spmrestartalarm;

public class CountdownTimer {
    private long mEndTime;

    public void schedule(long milliseconds) {
        this.mEndTime = System.currentTimeMillis() + milliseconds;
    }

    public boolean isPassed() {
        return System.currentTimeMillis() >= mEndTime;
    }
}
