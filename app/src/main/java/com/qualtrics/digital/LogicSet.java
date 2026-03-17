package com.qualtrics.digital;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
class LogicSet extends y implements p {
    ArrayList<m> Expressions;
    String Type;

    LogicSet(String str, ArrayList<m> arrayList) {
        this.Type = str;
        this.Expressions = arrayList;
    }

    @Override // com.qualtrics.digital.p
    public boolean evaluate() {
        ArrayList<m> arrayList = this.Expressions;
        return arrayList != null && super.evaluateLogic(arrayList);
    }

    @Override // com.qualtrics.digital.p
    public boolean hasAndConjunction() {
        String str = this.Type;
        return str != null && str.equals("AndIf");
    }

    @Override // com.qualtrics.digital.p
    public boolean hasOrConjunction() {
        String str = this.Type;
        return str != null && str.equals("ElseIf");
    }

    @Override // com.qualtrics.digital.p
    public boolean isBaseCondition() {
        String str = this.Type;
        return str != null && str.equals("If");
    }
}
