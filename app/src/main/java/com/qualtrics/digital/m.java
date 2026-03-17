package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
abstract class m implements p {
    private String a;
    private String b;
    private String c;

    m(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // com.qualtrics.digital.p
    public boolean hasAndConjunction() {
        return this.c.equalsIgnoreCase("and");
    }

    @Override // com.qualtrics.digital.p
    public boolean hasOrConjunction() {
        return this.c.equalsIgnoreCase("or");
    }

    @Override // com.qualtrics.digital.p
    public boolean isBaseCondition() {
        return this.c == null;
    }

    String a() {
        return this.a;
    }
}
