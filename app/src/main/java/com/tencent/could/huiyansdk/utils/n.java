package com.tencent.could.huiyansdk.utils;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes10.dex */
public class n {
    public HandlerThread a;
    public volatile Handler b;

    public static final class a {
        public static final n a = new n();
    }

    public static n a() {
        return a.a;
    }
}
