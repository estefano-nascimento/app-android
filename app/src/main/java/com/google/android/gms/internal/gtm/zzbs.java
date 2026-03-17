package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzbs extends zzbr {
    private boolean zza;

    public zzbs(zzbv zzbvVar) {
        super(zzbvVar);
    }

    public final void zzW() {
        if (!zzY()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzX() {
        zzd();
        this.zza = true;
    }

    protected abstract void zzd();

    public final boolean zzY() {
        return this.zza;
    }
}
