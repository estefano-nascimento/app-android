package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: classes4.dex */
public class DelimiterPair {
    private final String endTag;
    private final String startTag;

    public DelimiterPair(String str, String str2) {
        this.startTag = str;
        this.endTag = str2;
    }

    int getStartLength() {
        return this.startTag.length();
    }

    String getStartTag() {
        return this.startTag;
    }

    String getEndTag() {
        return this.endTag;
    }
}
