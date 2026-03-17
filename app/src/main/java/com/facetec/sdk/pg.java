package com.facetec.sdk;

import android.os.Process;
import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class pg {
    public static int a;
    public static int b;

    public abstract List<Certificate> e(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    public static int c() {
        int i = b;
        b = i + 1;
        if (i % 9270474 != 0) {
            return a;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        a = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
