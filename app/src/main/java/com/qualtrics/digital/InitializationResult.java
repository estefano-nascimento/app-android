package com.qualtrics.digital;

/* JADX INFO: loaded from: classes5.dex */
public class InitializationResult {
    private Boolean a;
    private String b;

    InitializationResult(Boolean bool, String str) {
        this.a = bool;
        this.b = str;
    }

    public boolean passed() {
        return this.a.booleanValue();
    }

    public String getMessage() {
        return this.b;
    }
}
