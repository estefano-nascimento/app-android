package br.com.topaz.p0;

import android.content.Context;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import br.com.topaz.heartbeat.service.ClientEventWorker;
import br.com.topaz.heartbeat.service.EventWorker;
import br.com.topaz.heartbeat.service.ScanAppsWorker;
import br.com.topaz.heartbeat.service.UpdateWorker;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g;
import br.com.topaz.o.g0;
import br.com.topaz.p0.b;
import com.google.firebase.firestore.local.SQLitePersistence;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class c implements b {
    private final g0 a;
    private OFDException b;
    private Context c;
    private b.EnumC0126b d;

    private void b(b.a aVar, String str, int i) {
        try {
            Class cls = a.valueOf(aVar.name()).a;
            NetworkType networkType = NetworkType.CONNECTED;
            try {
                g gVarL = this.a.l();
                boolean z = false;
                boolean z2 = gVarL.c0() && aVar.equals(b.a.Event);
                if (gVarL.q() && aVar.equals(b.a.Update)) {
                    z = true;
                }
                if (z2 || z) {
                    networkType = NetworkType.UNMETERED;
                }
            } catch (Exception e) {
                this.b.b(e, "OFDHB:084");
            }
            if (i * 1000 < 900000) {
                i = SQLitePersistence.MAX_ARGS;
            }
            Constraints.Builder builder = new Constraints.Builder();
            builder.IsEnabledMessage = networkType;
            Constraints constraints = new Constraints(builder);
            long j = i;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            PeriodicWorkRequest.Builder builder2 = new PeriodicWorkRequest.Builder(cls, j, timeUnit);
            builder2.ColorUtilsCompanion.constraints = constraints;
            PeriodicWorkRequest.Builder builderIsEnabledMessageCompanion = builder2.IsEnabledMessageCompanion();
            BackoffPolicy backoffPolicy = BackoffPolicy.LINEAR;
            builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = true;
            builderIsEnabledMessageCompanion.ColorUtilsCompanion.backoffPolicy = backoffPolicy;
            builderIsEnabledMessageCompanion.ColorUtilsCompanion.setBackoffDelayDuration(timeUnit.toMillis(j));
            PeriodicWorkRequest.Builder builderIsEnabledMessageCompanion2 = builderIsEnabledMessageCompanion.IsEnabledMessageCompanion();
            builderIsEnabledMessageCompanion2.ColorUtilsCompanion.initialDelay = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() <= builderIsEnabledMessageCompanion2.ColorUtilsCompanion.initialDelay) {
                throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
            }
            WorkManager.IsEnabledMessage(this.c).ColorUtils(str, ExistingPeriodicWorkPolicy.REPLACE, builderIsEnabledMessageCompanion2.IsEnabledMessageCompanion().FlutterError());
        } catch (Exception e2) {
            this.b.b(e2, "OFDHB:084");
        }
    }

    @Override // br.com.topaz.p0.b
    public b.EnumC0126b b() {
        return this.d;
    }

    @Override // br.com.topaz.p0.b
    @Deprecated
    public void a(String str) {
        WorkManager.IsEnabledMessage(this.c).IsEnabledMessageCompanion(str);
    }

    enum a {
        Event(EventWorker.class),
        ClientEvent(ClientEventWorker.class),
        ScanApps(ScanAppsWorker.class),
        Update(UpdateWorker.class);

        public Class a;

        a(Class cls) {
            this.a = cls;
        }
    }

    @Override // br.com.topaz.p0.b
    public void a(b.a aVar, String str, int i) {
        if (this.d == b.EnumC0126b.WorkManager) {
            b(aVar, str, i);
        }
    }

    @Override // br.com.topaz.p0.b
    public int a() {
        int size = 0;
        if (this.d != b.EnumC0126b.WorkManager) {
            return 0;
        }
        try {
            size = WorkManager.IsEnabledMessage(this.c).FlutterError("heartbeat-event").get().size();
        } catch (Exception unused) {
        }
        try {
            size = WorkManager.IsEnabledMessage(this.c).FlutterError("protector-scan").get().size();
        } catch (Exception unused2) {
        }
        try {
            return WorkManager.IsEnabledMessage(this.c).FlutterError("ofb-hb-update-files").get().size();
        } catch (Exception unused3) {
            return size;
        }
    }

    public c(Context context, g0 g0Var) {
        this.c = context;
        this.a = g0Var;
        this.b = new OFDException(g0Var);
        this.d = b.EnumC0126b.NoScheduler;
        try {
            Class.forName("androidx.work.Worker");
            this.d = b.EnumC0126b.WorkManager;
        } catch (Exception unused) {
        }
    }
}
