package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ou extends IOException {
    public static int a;
    public static int d;
    public final og b;

    public ou(og ogVar) {
        super("stream was reset: ".concat(String.valueOf(ogVar)));
        this.b = ogVar;
    }

    public static int d() {
        int i = a;
        a = i + 1;
        if (i % 5299407 != 0) {
            return d;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        d = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
