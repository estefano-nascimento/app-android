package br.com.topaz.heartbeat.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import br.com.topaz.k0.g;

/* JADX INFO: loaded from: classes6.dex */
public class PackageListener extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            g gVar = new g();
            gVar.a(context.getApplicationContext());
            String action = intent.getAction();
            String encodedSchemeSpecificPart = intent.getData().getEncodedSchemeSpecificPart();
            if (!intent.getExtras().getBoolean("android.intent.extra.REPLACING")) {
                if ("android.intent.action.PACKAGE_ADDED".equals(action)) {
                    gVar.a(encodedSchemeSpecificPart);
                } else if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                    gVar.b(encodedSchemeSpecificPart);
                }
            }
        } catch (Error | Exception unused) {
            System.err.println("OFDHB:058");
        }
    }
}
