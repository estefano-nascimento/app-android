package br.com.topaz.b;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.view.accessibility.AccessibilityManager;
import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f extends br.com.topaz.d1.a {
    private final AccessibilityManager b;
    private final OFDException c;
    private final PreferenceStorage d;
    private final e e;
    private final PackageManager f;
    private final u g;
    private a h;

    public interface a {
        void a(List<b> list);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<b> listE = this.d.E();
            ArrayList arrayList = new ArrayList();
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.b.getEnabledAccessibilityServiceList(-1);
            ArrayList<String> arrayList2 = new ArrayList();
            Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
            while (it.hasNext()) {
                String id = it.next().getId();
                int iIndexOf = id.indexOf("/");
                if (iIndexOf >= 0) {
                    id = id.substring(0, iIndexOf);
                }
                arrayList2.add(id);
            }
            arrayList2.addAll(c());
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            HashSet hashSet = new HashSet();
            for (b bVar : listE) {
                if (bVar.b() <= jCurrentTimeMillis) {
                    if (arrayList2.contains(bVar.a())) {
                        bVar.a(this.e.a() + jCurrentTimeMillis);
                        arrayList.add(bVar);
                        arrayList3.add(bVar);
                        arrayList2.remove(bVar.a());
                    } else {
                        arrayList4.add(bVar);
                    }
                }
                hashSet.add(bVar.a());
            }
            listE.removeAll(arrayList4);
            for (String str : arrayList2) {
                if (!hashSet.contains(str)) {
                    b bVar2 = new b();
                    bVar2.a(str);
                    bVar2.a(this.e.a() + jCurrentTimeMillis);
                    arrayList.add(bVar2);
                    arrayList3.add(bVar2);
                }
            }
            listE.addAll(arrayList3);
            this.d.b(listE);
            this.h.a(arrayList);
        } catch (Exception e) {
            this.c.b(e, "214");
            this.h.a(new ArrayList());
        }
    }

    public void a(a aVar) {
        this.h = aVar;
    }

    private ArrayList<String> c() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (PackageInfo packageInfo : this.f.getInstalledPackages(0)) {
            if (this.f.checkPermission(this.g.a(214), packageInfo.packageName) == 0) {
                arrayList.add(packageInfo.packageName);
            }
        }
        return arrayList;
    }

    public f(br.com.topaz.x.a aVar, AccessibilityManager accessibilityManager, OFDException oFDException, PreferenceStorage preferenceStorage, e eVar, PackageManager packageManager, u uVar) {
        super(aVar);
        this.b = accessibilityManager;
        this.c = oFDException;
        this.d = preferenceStorage;
        this.e = eVar;
        this.f = packageManager;
        this.g = uVar;
    }
}
