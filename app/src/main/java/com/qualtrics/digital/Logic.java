package com.qualtrics.digital;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
class Logic extends y {
    ArrayList<LogicSet> LogicSets;
    String Type;

    Logic(String str, ArrayList<LogicSet> arrayList) {
        this.Type = str;
        this.LogicSets = arrayList;
    }

    boolean evaluate() {
        ArrayList<LogicSet> arrayList = this.LogicSets;
        return arrayList == null || arrayList.isEmpty() || evaluateLogic(this.LogicSets);
    }
}
