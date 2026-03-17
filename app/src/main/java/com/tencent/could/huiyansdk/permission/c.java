package com.tencent.could.huiyansdk.permission;

import android.app.Activity;
import android.app.Dialog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    public Dialog a;
    public com.tencent.could.huiyansdk.permission.a b;
    public WeakReference<Activity> c;

    public static final class a {
        public static final c a = new c();
    }

    public final void a() {
        WeakReference<Activity> weakReference;
        if (this.a == null || (weakReference = this.c) == null || weakReference.get() == null || this.c.get().isFinishing()) {
            return;
        }
        this.a.cancel();
        this.a = null;
    }

    public void b() {
        if (this.b != null) {
            this.b = null;
        }
    }
}
