package br.com.topaz.w;

import br.com.topaz.f1.u;
import com.dynatrace.android.agent.AdkSettings;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    final HashMap<String, String> a;

    public String a(String str) {
        if (str.isEmpty()) {
            return this.a.get("UND");
        }
        String str2 = this.a.get(str);
        return str2 == null ? str : str2;
    }

    public k(u uVar) {
        HashMap<String, String> map = new HashMap<>();
        this.a = map;
        map.put(uVar.a(155), AdkSettings.PLATFORM_TYPE_MOBILE);
        map.put(uVar.a(156), "1");
        map.put(uVar.a(157), "2");
        map.put(uVar.a(158), "3");
        map.put(uVar.a(159), "4");
        map.put(uVar.a(160), "5");
        map.put(uVar.a(161), "6");
        map.put(uVar.a(162), "7");
        map.put(uVar.a(163), "8");
        map.put(uVar.a(164), "9");
        map.put(uVar.a(165), "10");
        map.put(uVar.a(166), "11");
        map.put(uVar.a(167), "12");
        map.put(uVar.a(168), "13");
        map.put(uVar.a(122), "14");
        map.put(uVar.a(169), "15");
        map.put(uVar.a(170), "16");
        map.put(uVar.a(171), "17");
        map.put(uVar.a(177), "18");
        map.put(uVar.a(185), "19");
        map.put(uVar.a(190), "20");
        map.put(uVar.a(195), "21");
        map.put(uVar.a(196), "22");
        map.put(uVar.a(204), "24");
        map.put(uVar.a(199), "25");
        map.put(uVar.a(ModuleDescriptor.MODULE_VERSION), "26");
        map.put(uVar.a(216), "27");
    }
}
