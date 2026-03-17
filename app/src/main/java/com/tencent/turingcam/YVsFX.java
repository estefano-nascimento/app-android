package com.tencent.turingcam;

import android.os.Build;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class YVsFX {
    public static final AtomicReference<String> a = new AtomicReference<>();

    public static String a() {
        AtomicReference<String> atomicReference = a;
        String str = atomicReference.get();
        if (str == null) {
            synchronized (atomicReference) {
                str = atomicReference.get();
                if (str == null) {
                    str = Build.MODEL;
                    atomicReference.set(str);
                }
            }
        }
        return str;
    }
}
