package br.com.topaz.f1;

import android.content.Context;
import android.os.Build;
import android.telecom.TelecomManager;

/* JADX INFO: loaded from: classes2.dex */
public class w {
    private Context a;

    public TelecomManager b() {
        return (TelecomManager) this.a.getSystemService("telecom");
    }

    public void a() {
        TelecomManager telecomManagerB = b();
        if (telecomManagerB == null || Build.VERSION.SDK_INT < 28) {
            return;
        }
        telecomManagerB.endCall();
    }

    public w(Context context) {
        this.a = context;
    }
}
