package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public class zzha extends zzgz implements zziq {
    protected zzha(zzhb zzhbVar) {
        super(zzhbVar);
    }

    @Override // com.google.android.recaptcha.internal.zzgz, com.google.android.recaptcha.internal.zzio
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzhb zzk() {
        if (!((zzhb) this.zza).zzF()) {
            return (zzhb) this.zza;
        }
        ((zzhb) this.zza).zzb.zzg();
        return (zzhb) super.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzgz
    protected final void zzn() {
        super.zzn();
        if (((zzhb) this.zza).zzb != zzgv.zzd()) {
            zzhb zzhbVar = (zzhb) this.zza;
            zzhbVar.zzb = zzhbVar.zzb.clone();
        }
    }
}
