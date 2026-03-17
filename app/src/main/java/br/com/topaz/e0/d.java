package br.com.topaz.e0;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.o.g0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d extends br.com.topaz.d1.a {
    private final Context b;
    private final PreferenceStorage c;
    private final g0 d;
    private final br.com.topaz.l0.a e;
    private final br.com.topaz.k0.a f;
    private final c g;

    @Override // br.com.topaz.d1.b
    public void run() {
        DevicePolicyManager devicePolicyManager;
        List<ComponentName> activeAdmins;
        try {
            if (this.g.c()) {
                a aVarL = this.c.l();
                if (System.currentTimeMillis() - aVarL.b() < this.g.b() || (activeAdmins = (devicePolicyManager = (DevicePolicyManager) this.b.getSystemService("device_policy")).getActiveAdmins()) == null || activeAdmins.isEmpty()) {
                    return;
                }
                aVarL.a(System.currentTimeMillis());
                aVarL.a().clear();
                Map<String, String> map = new HashMap<>();
                if (this.g.d() && this.d.p()) {
                    map = this.d.d();
                }
                Map<String, String> map2 = map;
                Iterator<ComponentName> it = activeAdmins.iterator();
                while (it.hasNext()) {
                    String packageName = it.next().getPackageName();
                    String strB = this.f.b(this.e.d(packageName).i());
                    String str = map2.get(packageName);
                    if (str == null || (!str.equals(strB) && !str.equals("*"))) {
                        a(aVarL, packageName, devicePolicyManager.isProfileOwnerApp(packageName), devicePolicyManager.isDeviceOwnerApp(packageName), strB);
                    }
                }
                if (aVarL.a().isEmpty()) {
                    return;
                }
                aVarL.a(System.currentTimeMillis());
                this.c.a(aVarL);
            }
        } catch (Exception unused) {
        }
    }

    private void a(a aVar, String str, boolean z, boolean z2, String str2) {
        if (z || z2) {
            HashMap map = new HashMap();
            map.put("1", str);
            map.put("2", Boolean.valueOf(z));
            map.put("3", Boolean.valueOf(z2));
            map.put("4", Long.valueOf(System.currentTimeMillis()));
            map.put("5", str2);
            aVar.a().add(map);
        }
    }

    public d(br.com.topaz.x.a aVar, Context context, c cVar, g0 g0Var, br.com.topaz.l0.a aVar2, br.com.topaz.k0.a aVar3, PreferenceStorage preferenceStorage) {
        super(aVar);
        this.b = context;
        this.g = cVar;
        this.c = preferenceStorage;
        this.d = g0Var;
        this.e = aVar2;
        this.f = aVar3;
    }
}
