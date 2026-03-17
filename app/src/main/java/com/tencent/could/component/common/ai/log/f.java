package com.tencent.could.component.common.ai.log;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    public File a;
    public volatile BufferedWriter b;
    public WeakReference<Context> c;

    public f(Context context) {
        this.c = new WeakReference<>(context);
    }

    public void a() {
        try {
            if (this.b != null) {
                this.b.close();
            }
        } catch (Exception e) {
            e.getMessage();
        } finally {
            this.b = null;
            this.a = null;
        }
    }
}
