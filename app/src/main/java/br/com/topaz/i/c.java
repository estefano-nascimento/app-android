package br.com.topaz.i;

import android.content.Context;
import androidx.core.content.PermissionChecker;
import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private final Context a;
    private final OFDException b;
    private final br.com.topaz.f1.w c;

    public void a() {
        try {
            if (PermissionChecker.IsEnabledMessage(this.a, "android.permission.ANSWER_PHONE_CALLS") == 0) {
                this.c.a();
            }
        } catch (Exception e) {
            this.b.b(e, "256");
        }
    }

    public c(Context context, OFDException oFDException, br.com.topaz.f1.w wVar) {
        this.a = context;
        this.b = oFDException;
        this.c = wVar;
    }
}
