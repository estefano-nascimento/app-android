package com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes9.dex */
class AndroidUtil {
    AndroidUtil() {
    }

    static void runOnUIThread(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }
}
