package com.facetec.sdk;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
final class ad {
    ad() {
    }

    static q d(List<q> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.addAll(list.get(i).e);
            arrayList2.addAll(list.get(i).b);
        }
        q qVar = new q();
        qVar.e = arrayList;
        qVar.b = arrayList2;
        return qVar;
    }

    static List<List<Integer>> a(List<q> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.addAll(list.get(i).e);
        }
        return arrayList;
    }

    static JSONArray b(List<List<aa>> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < list.get(i).size(); i2++) {
                jSONArray2.put(list.get(i).get(i2).d());
            }
            jSONArray.put(jSONArray2);
        }
        return jSONArray;
    }

    static JSONArray e(List<List<List<aa>>> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < list.get(i).size(); i2++) {
                JSONArray jSONArray3 = new JSONArray();
                for (int i3 = 0; i3 < list.get(i).size(); i3++) {
                    jSONArray3.put(list.get(i).get(i2).get(i3).d());
                }
                jSONArray2.put(jSONArray3);
            }
            jSONArray.put(jSONArray2);
        }
        return jSONArray;
    }

    static Integer[] c(List<Integer> list) {
        return (Integer[]) new HashSet(list).toArray(new Integer[0]);
    }

    static boolean h(List<Integer> list) {
        return c(list).length >= 3;
    }

    static List i(List list) {
        List list2 = list;
        int i = 0;
        while (i <= 0) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    if (list2.get(i2) instanceof List) {
                        arrayList.addAll((Collection) list2.get(i2));
                    } else {
                        arrayList.add(list2.get(i2));
                    }
                }
                i++;
                list2 = arrayList;
            } catch (Exception unused) {
                return list;
            }
        }
        return list2;
    }

    static int d(String str) {
        return Math.round(str.getBytes(StandardCharsets.UTF_8).length / 1000.0f);
    }
}
