package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzs extends Exception {
    private final Throwable zza;
    private final zznb zzb;
    private final int zzc;
    private final int zzd;

    public zzs(int i, int i2, Throwable th) {
        this.zzc = i;
        this.zzd = i2;
        this.zza = th;
        zznb zznbVarZzf = zznc.zzf();
        zznbVarZzf.zze(i2);
        zznbVarZzf.zzp(i);
        this.zzb = zznbVarZzf;
    }

    public final zznb zza() {
        return this.zzb;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.zza;
    }
}
