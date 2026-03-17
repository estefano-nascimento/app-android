package com.facetec.sdk;

import android.os.SystemClock;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ly implements Closeable, Flushable {
    public static int a;
    public static int e;
    private np b;
    final no d;

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        this.b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    public static int d() {
        int i = e;
        e = i + 1;
        if (i % 9617497 != 0) {
            return a;
        }
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        a = iUptimeMillis;
        return iUptimeMillis;
    }
}
