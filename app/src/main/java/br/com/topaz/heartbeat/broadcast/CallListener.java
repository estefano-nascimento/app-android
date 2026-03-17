package br.com.topaz.heartbeat.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import br.com.topaz.i.h;

/* JADX INFO: loaded from: classes6.dex */
public class CallListener extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        new h().a(context, intent);
    }
}
