package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcy {
    public static final zzcx zza = new zzcx(null);
    private int zzb;

    public zzcy(short s, short s2) {
        this.zzb = Math.abs((int) s);
    }

    public final short zza() {
        int i = ((this.zzb * 4391) + 277) % 32779;
        this.zzb = i;
        return (short) (i % 255);
    }
}
