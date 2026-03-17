package br.com.topaz.i;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class s extends HashMap<String, List<v>> {
    public List<v> a() {
        List<v> list = get("cil");
        List<v> list2 = get("vcil");
        if (list != null && list2 != null) {
            list.addAll(list2);
        }
        return list;
    }
}
