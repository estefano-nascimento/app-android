package br.com.topaz.i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class z {
    private final Context a;
    private final br.com.topaz.f1.k b;
    private final String c;
    private final br.com.topaz.o.g0 d;

    public void a(String str, String str2) {
        try {
            if (this.d.l().h().C()) {
                b(str, str2);
            }
        } catch (Exception unused) {
        }
    }

    private void b(String str, String str2) {
        if (str.equals(this.c)) {
            a(this.b.a("br.com.topaz.heartbeat.CallBlocker").a("PHONE_NUMBER", str2).a());
        }
        a(this.b.a("br.com.topaz.heartbeat.HeartbeatCallReceiver").a("PHONE_NUMBER", str2).a("REASON", str).a());
    }

    private void a(Intent intent) {
        List<ResolveInfo> listQueryBroadcastReceivers = this.a.getPackageManager().queryBroadcastReceivers(intent, 0);
        String packageName = this.a.getPackageName();
        Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            String str = activityInfo.applicationInfo.packageName;
            String str2 = activityInfo.name;
            if (str.equals(packageName)) {
                intent.setComponent(new ComponentName(str, str2));
                this.a.sendBroadcast(intent);
                return;
            }
        }
    }

    public z(Context context, br.com.topaz.f1.k kVar, br.com.topaz.f1.u uVar, br.com.topaz.o.g0 g0Var) {
        this.a = context;
        this.b = kVar;
        this.d = g0Var;
        this.c = uVar.a(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER);
    }
}
