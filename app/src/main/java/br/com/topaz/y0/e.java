package br.com.topaz.y0;

import android.content.Context;
import android.content.Intent;
import br.com.topaz.heartbeat.sosus.ScreenSupervisorIntentService;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final Context a;

    public void a(br.com.topaz.o.g gVar) {
        a(this.a);
        Intent intent = new Intent(this.a, (Class<?>) ScreenSupervisorIntentService.class);
        intent.putExtra("hb_sosus_config", gVar.X());
        this.a.startService(intent);
    }

    public static void a(Context context) {
        try {
            context.stopService(new Intent(context, (Class<?>) ScreenSupervisorIntentService.class));
        } catch (Exception unused) {
        }
    }

    public e(Context context) {
        this.a = context;
    }
}
