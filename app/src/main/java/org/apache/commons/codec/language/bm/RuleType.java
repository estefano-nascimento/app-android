package org.apache.commons.codec.language.bm;

/* JADX INFO: loaded from: classes11.dex */
public enum RuleType {
    APPROX("approx"),
    EXACT("exact"),
    RULES("rules");

    final String IsEnabledMessageCompanion;

    RuleType(String str) {
        this.IsEnabledMessageCompanion = str;
    }
}
