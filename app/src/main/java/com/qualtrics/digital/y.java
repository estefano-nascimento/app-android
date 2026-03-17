package com.qualtrics.digital;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
abstract class y {
    y() {
    }

    private boolean a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((p) obj).evaluate()) {
                return false;
            }
        }
        return true;
    }

    boolean evaluateLogic(ArrayList<? extends p> arrayList) {
        if (arrayList.isEmpty()) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            p pVar = arrayList.get(i);
            i++;
            p pVar2 = pVar;
            if (pVar2.isBaseCondition() || pVar2.hasAndConjunction()) {
                arrayList3.add(pVar2);
            } else {
                if (!pVar2.hasOrConjunction()) {
                    return false;
                }
                arrayList2.add(new ArrayList(arrayList3));
                arrayList3 = new ArrayList();
                arrayList3.add(pVar2);
            }
        }
        arrayList2.add(new ArrayList(arrayList3));
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (a((ArrayList) obj)) {
                return true;
            }
        }
        return false;
    }
}
