package br.com.topaz.heartbeat.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import br.com.topaz.h.a;

/* JADX INFO: loaded from: classes6.dex */
public class OnBootScheduler extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            a(context.getApplicationContext());
        } catch (Error | Exception unused) {
        }
    }

    private void a(Context context) {
        new a(new br.com.topaz.p0.a(context, null)).a();
    }
}
