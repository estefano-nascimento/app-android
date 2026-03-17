package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzph {
    protected final zzpq zza;
    protected final zzpm zzb;
    protected final Clock zzc;
    protected final zzgs zzd;
    private final int zze;

    public zzph(int i, zzpq zzpqVar, zzpm zzpmVar, zzgs zzgsVar, Clock clock) {
        this.zza = (zzpq) Preconditions.checkNotNull(zzpqVar);
        Preconditions.checkNotNull(zzpqVar.zza());
        this.zze = i;
        this.zzb = (zzpm) Preconditions.checkNotNull(zzpmVar);
        this.zzc = (Clock) Preconditions.checkNotNull(clock);
        this.zzd = zzgsVar;
    }

    protected abstract void zza(zzps zzpsVar);

    public final void zzb(int i, int i2) {
        zzgs zzgsVar = this.zzd;
        if (zzgsVar != null && i2 == 0 && i == 3) {
            zzgsVar.zzd();
        }
        String strZzb = this.zza.zza().zzb();
        String str = i != 0 ? i != 1 ? i != 2 ? "Unknown reason" : "Server error" : "IOError" : "Resource not available";
        StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 61 + str.length());
        sb.append("Failed to fetch the container resource for the container \"");
        sb.append(strZzb);
        sb.append("\": ");
        sb.append(str);
        zzhl.zzd(sb.toString());
        zza(new zzps(Status.RESULT_INTERNAL_ERROR, i2, null, null));
    }

    public final void zzc(byte[] bArr) {
        zzps zzpsVarZza;
        zzps zzpsVar;
        try {
            zzpsVarZza = this.zzb.zza(bArr);
        } catch (zzpf unused) {
            zzhl.zzc("Resource data is corrupted");
            zzpsVarZza = null;
        }
        zzgs zzgsVar = this.zzd;
        if (zzgsVar != null && this.zze == 0) {
            zzgsVar.zze();
        }
        if (zzpsVarZza == null || zzpsVarZza.getStatus() != Status.RESULT_SUCCESS) {
            zzpsVar = new zzps(Status.RESULT_INTERNAL_ERROR, this.zze, null, null);
        } else {
            zzpsVar = new zzps(Status.RESULT_SUCCESS, this.zze, new zzpr(this.zza.zza(), bArr, zzpsVarZza.zzb().zzc(), this.zzc.currentTimeMillis()), zzpsVarZza.zzc());
        }
        zza(zzpsVar);
    }
}
