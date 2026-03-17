package com.tencent.turingcam;

import com.tencent.turingcam.F26wG;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class jb1kT {
    public static volatile F26wG a;

    public static F26wG a(String str) {
        try {
            return new F26wG(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static F26wG.SkEpO b(String str) {
        F26wG.SkEpO skEpOA;
        F26wG.ShGzN shGzN = new F26wG.ShGzN(str, str, 5000L);
        try {
            if (a == null) {
                synchronized (jb1kT.class) {
                    if (a == null) {
                        a = a("sh");
                    }
                }
            }
            skEpOA = a.a(shGzN);
        } catch (Exception e) {
            if (((e instanceof IOException) || (e instanceof InterruptedException)) && a != null) {
                synchronized (jb1kT.class) {
                    if (a != null) {
                        try {
                            a.a();
                        } catch (Throwable unused) {
                        }
                        a = null;
                    }
                }
            }
            skEpOA = null;
        }
        return skEpOA == null ? new F26wG.SkEpO("", "e") : skEpOA;
    }
}
