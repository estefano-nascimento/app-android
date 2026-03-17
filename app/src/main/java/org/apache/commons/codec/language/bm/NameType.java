package org.apache.commons.codec.language.bm;

/* JADX INFO: loaded from: classes11.dex */
public enum NameType {
    ASHKENAZI("ash"),
    GENERIC("gen"),
    SEPHARDIC("sep");

    final String IsEnabledMessage;

    NameType(String str) {
        this.IsEnabledMessage = str;
    }
}
