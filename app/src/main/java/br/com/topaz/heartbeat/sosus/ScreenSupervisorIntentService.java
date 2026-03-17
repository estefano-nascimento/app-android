package br.com.topaz.heartbeat.sosus;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import br.com.topaz.u0.b;
import br.com.topaz.y0.g;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class ScreenSupervisorIntentService extends IntentService {
    private br.com.topaz.u0.a a;
    private a b;

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (this.a == null) {
                this.a = b.a(this);
                this.b = new a(this, this.a);
            }
            Serializable serializable = intent.getExtras().getSerializable("hb_sosus_config");
            if (serializable instanceof g) {
                a((g) serializable);
            }
        } catch (Exception unused) {
            System.out.println("OFDHB:098");
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        try {
            this.b.a();
        } catch (Exception unused) {
            System.out.println("OFDHB:191");
        }
        super.onDestroy();
    }

    private void b(g gVar) throws InterruptedException {
        int iA = 0;
        int i = 1;
        int i2 = 1;
        while (iA != 4) {
            iA = this.b.a(gVar);
            if (iA == -1) {
                i++;
                if (i > gVar.g()) {
                    return;
                }
            } else {
                i = 1;
            }
            if (iA == 4 || (i2 = i2 + 1) > gVar.f()) {
                return;
            } else {
                Thread.sleep(gVar.b());
            }
        }
    }

    private void a(g gVar) throws InterruptedException {
        if (gVar.h()) {
            b(gVar);
        }
    }

    public ScreenSupervisorIntentService() {
        super("hb_sosus");
        setIntentRedelivery(true);
    }
}
