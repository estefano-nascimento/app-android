package br.com.topaz.b0;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;

/* JADX INFO: loaded from: classes6.dex */
public enum e {
    TIMEOUT(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT),
    DATA_OPTION("dataOption");

    private final String a;

    public final String a() {
        return this.a;
    }

    e(String str) {
        this.a = str;
    }
}
