package br.com.topaz.f1;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private final Context a;

    public boolean c() {
        return a("android.permission.READ_EXTERNAL_STORAGE");
    }

    public boolean b() {
        return a("android.permission.READ_CONTACTS");
    }

    public boolean a() {
        return a("android.permission.ACCESS_FINE_LOCATION");
    }

    private boolean a(String str) {
        return this.a.checkSelfPermission(str) == 0;
    }

    public m(Context context) {
        this.a = context;
    }
}
