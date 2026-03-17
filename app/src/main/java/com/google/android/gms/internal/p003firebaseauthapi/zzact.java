package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes5.dex */
public enum zzact {
    REFRESH_TOKEN("refresh_token"),
    AUTHORIZATION_CODE("authorization_code");

    private final String zzd;

    zzact(String str) {
        this.zzd = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }
}
