package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: classes4.dex */
class Parser {
    int index;
    State state;

    Parser(int i, State state) {
        this.index = i;
        this.state = state;
    }

    public void setState(int i, State state) {
        this.state = state;
        this.index = i;
    }
}
