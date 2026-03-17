package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzgp implements Runnable {
    final /* synthetic */ zzgq zza;
    private final zzps zzb;

    @Override // java.lang.Runnable
    public final void run() {
        zzqg zzqgVarZzc = this.zzb.zzb().zzc();
        zzqp zzqpVarZzc = this.zzb.zzc();
        zzhz zzhzVar = this.zza.zzl;
        zzgq zzgqVar = this.zza;
        zzgqVar.zzl = zzgqVar.zze.zza(zzqgVarZzc, zzqpVarZzc);
        this.zza.zzm = 2;
        String str = this.zza.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48);
        sb.append("Container ");
        sb.append(str);
        sb.append(" loaded during runtime initialization.");
        zzhl.zzd(sb.toString());
        if (this.zza.zzn != null) {
            for (zzgx zzgxVar : this.zza.zzn) {
                String strValueOf = String.valueOf(zzgxVar.zzb());
                zzhl.zzd(strValueOf.length() != 0 ? "Evaluating tags for pending event ".concat(strValueOf) : new String("Evaluating tags for pending event "));
                this.zza.zzl.zzf(zzgxVar);
            }
            this.zza.zzn = null;
        }
        this.zza.zzl.zze();
        String strValueOf2 = String.valueOf(this.zza.zzb);
        zzhl.zzd(strValueOf2.length() != 0 ? "Runtime initialized successfully for container ".concat(strValueOf2) : new String("Runtime initialized successfully for container "));
        long jZza = this.zzb.zzb().zza() + this.zza.zzk.zzb();
        if (zzhzVar == null && this.zza.zzp && this.zzb.zza() == 1 && jZza < this.zza.zzj.currentTimeMillis()) {
            zzgq zzgqVar2 = this.zza;
            zzgq.zzr(zzgqVar2, zzgqVar2.zzk.zza());
        } else {
            zzgq zzgqVar3 = this.zza;
            zzgq.zzr(zzgqVar3, Math.max(900000L, jZza - zzgqVar3.zzj.currentTimeMillis()));
        }
    }

    zzgp(zzgq zzgqVar, zzps zzpsVar) {
        this.zza = zzgqVar;
        this.zzb = zzpsVar;
    }
}
