package br.com.topaz.w0;

import android.content.Context;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class a extends br.com.topaz.d1.a {
    private final Context b;
    private final g0 c;
    private final PreferenceStorage d;
    private final OFDException e;

    /* JADX INFO: renamed from: br.com.topaz.w0.a$a, reason: collision with other inner class name */
    class C0134a extends TelephonyManager$CellInfoCallback {
        public void onCellInfo(List<CellInfo> list) {
        }

        C0134a() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                br.com.topaz.o.d dVarI = this.c.l().i();
                if (dVarI.e() && dVarI.f() && dVarI.d() > 0 && this.b.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                    long jD = dVarI.d() * 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.d.c0() + jD > jCurrentTimeMillis) {
                        return;
                    }
                    this.d.y(jCurrentTimeMillis);
                    ((TelephonyManager) this.b.getSystemService("phone")).requestCellInfoUpdate(Executors.newSingleThreadExecutor(), new C0134a());
                }
            }
        } catch (Exception e) {
            this.e.b(e, "096");
        }
    }

    public a(Context context, br.com.topaz.x.a aVar, g0 g0Var, PreferenceStorage preferenceStorage, OFDException oFDException) {
        super(aVar);
        this.b = context;
        this.c = g0Var;
        this.d = preferenceStorage;
        this.e = oFDException;
    }
}
