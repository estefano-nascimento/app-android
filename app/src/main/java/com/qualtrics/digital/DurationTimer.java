package com.qualtrics.digital;

import java.util.Calendar;

/* JADX INFO: loaded from: classes10.dex */
public class DurationTimer {
    private static DurationTimer b;
    private long a;

    private DurationTimer() {
    }

    private long a() {
        return Calendar.getInstance().getTimeInMillis() / 1000;
    }

    double b() {
        return c() / 60.0d;
    }

    double c() {
        return getElapsedSeconds() / 60.0d;
    }

    public long getElapsedSeconds() {
        return a() - this.a;
    }

    public void start() {
        this.a = a();
    }

    public static DurationTimer instance() {
        if (b == null) {
            b = new DurationTimer();
        }
        return b;
    }
}
