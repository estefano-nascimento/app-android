package com.tencent.turingcam;

import android.content.Context;
import android.content.pm.Signature;

/* JADX INFO: loaded from: classes10.dex */
public class vneRm {
    public static Signature[] a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Throwable unused) {
            return null;
        }
    }
}
