package com.facetec.sdk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class cu extends BroadcastReceiver {
    private final WeakReference<bf> c;

    cu(Activity activity) {
        this.c = new WeakReference<>((bf) activity);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (bj.c()) {
            t.c(this.c.get(), c.POWER_BUTTON_PRESSED, (String) null, (Throwable) null);
        }
    }
}
