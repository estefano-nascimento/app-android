package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzhn implements zzim {
    final /* synthetic */ zzhp zza;

    @Override // com.google.android.gms.internal.gtm.zzim
    public final void zza(zzgz zzgzVar) {
        this.zza.zzo(zzgzVar.zzb());
        long jZzb = zzgzVar.zzb();
        StringBuilder sb = new StringBuilder(57);
        sb.append("Permanent failure dispatching hitId: ");
        sb.append(jZzb);
        zzhl.zzd(sb.toString());
    }

    @Override // com.google.android.gms.internal.gtm.zzim
    public final void zzb(zzgz zzgzVar) {
        long jZza = zzgzVar.zza();
        if (jZza == 0) {
            zzhp.zzl(this.zza, zzgzVar.zzb(), this.zza.zzj.currentTimeMillis());
            return;
        }
        if (jZza + 14400000 < this.zza.zzj.currentTimeMillis()) {
            this.zza.zzo(zzgzVar.zzb());
            long jZzb = zzgzVar.zzb();
            StringBuilder sb = new StringBuilder(47);
            sb.append("Giving up on failed hitId: ");
            sb.append(jZzb);
            zzhl.zzd(sb.toString());
        }
    }

    zzhn(zzhp zzhpVar) {
        this.zza = zzhpVar;
    }
}
