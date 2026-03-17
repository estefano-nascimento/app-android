package br.com.topaz.i;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import br.com.topaz.heartbeat.calleridwatchlist.CallActionActivity;
import br.com.topaz.heartbeat.calleridwatchlist.CallActionActivityObserver;
import br.com.topaz.heartbeat.data.PreferenceStorage;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final Context a;
    private final br.com.topaz.o.g0 b;
    private final PreferenceStorage c;
    private final a0 d;

    public void b(String str) {
        try {
            String strA = a(str);
            if (strA == null || strA.isEmpty()) {
                return;
            }
            String strEncodeToString = Base64.encodeToString(strA.getBytes(), 1);
            if (CallActionActivityObserver.a().b()) {
                return;
            }
            Intent intent = new Intent(this.a, (Class<?>) CallActionActivity.class);
            intent.putExtra("HTML_CONTENT", strEncodeToString);
            intent.addFlags(268435456);
            this.a.startActivity(intent);
            this.d.a(str);
        } catch (Exception unused) {
        }
    }

    private String a(String str) {
        return this.b.a(str, this.c.n());
    }

    public b(Context context, br.com.topaz.o.g0 g0Var, PreferenceStorage preferenceStorage, a0 a0Var) {
        this.a = context;
        this.b = g0Var;
        this.c = preferenceStorage;
        this.d = a0Var;
    }
}
