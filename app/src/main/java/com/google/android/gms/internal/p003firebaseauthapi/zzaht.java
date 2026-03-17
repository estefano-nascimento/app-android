package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzaht implements zzaib {
    private final zzahp zza;
    private final zzais zzb;
    private final boolean zzc;
    private final zzafy zzd;

    private zzaht(zzais zzaisVar, zzafy zzafyVar, zzahp zzahpVar) {
        this.zzb = zzaisVar;
        this.zzc = zzafyVar.zzh(zzahpVar);
        this.zzd = zzafyVar;
        this.zza = zzahpVar;
    }

    static zzaht zzc(zzais zzaisVar, zzafy zzafyVar, zzahp zzahpVar) {
        return new zzaht(zzaisVar, zzafyVar, zzahpVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final int zza(Object obj) {
        zzais zzaisVar = this.zzb;
        int iZzb = zzaisVar.zzb(zzaisVar.zzd(obj));
        if (!this.zzc) {
            return iZzb;
        }
        this.zzd.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final int zzb(Object obj) {
        int iHashCode = this.zzb.zzd(obj).hashCode();
        if (!this.zzc) {
            return iHashCode;
        }
        this.zzd.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final Object zze() {
        zzahp zzahpVar = this.zza;
        return zzahpVar instanceof zzagk ? ((zzagk) zzahpVar).zzw() : zzahpVar.zzC().zzk();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final void zzf(Object obj) {
        this.zzb.zzm(obj);
        this.zzd.zze(obj);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final void zzg(Object obj, Object obj2) {
        zzaid.zzD(this.zzb, obj, obj2);
        if (this.zzc) {
            this.zzd.zza(obj2);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final void zzh(Object obj, zzaia zzaiaVar, zzafx zzafxVar) throws IOException {
        boolean zZzO;
        zzais zzaisVar = this.zzb;
        zzafy zzafyVar = this.zzd;
        Object objZzc = zzaisVar.zzc(obj);
        zzagc zzagcVarZzb = zzafyVar.zzb(obj);
        while (zzaiaVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzaiaVar.zzd();
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZzc2 = zzafyVar.zzc(zzafxVar, this.zza, iZzd >>> 3);
                        if (objZzc2 != null) {
                            zzafyVar.zzf(zzaiaVar, objZzc2, zzafxVar, zzagcVarZzb);
                        } else {
                            zZzO = zzaisVar.zzp(objZzc, zzaiaVar);
                        }
                    } else {
                        zZzO = zzaiaVar.zzO();
                    }
                    if (!zZzO) {
                        return;
                    }
                } else {
                    Object objZzc3 = null;
                    int iZzj = 0;
                    zzaff zzaffVarZzp = null;
                    while (zzaiaVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzaiaVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzaiaVar.zzj();
                            objZzc3 = zzafyVar.zzc(zzafxVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZzc3 != null) {
                                zzafyVar.zzf(zzaiaVar, objZzc3, zzafxVar, zzagcVarZzb);
                            } else {
                                zzaffVarZzp = zzaiaVar.zzp();
                            }
                        } else if (!zzaiaVar.zzO()) {
                            break;
                        }
                    }
                    if (zzaiaVar.zzd() != 12) {
                        throw zzags.zzb();
                    }
                    if (zzaffVarZzp != null) {
                        if (objZzc3 != null) {
                            zzafyVar.zzg(zzaffVarZzp, objZzc3, zzafxVar, zzagcVarZzb);
                        } else {
                            zzaisVar.zzk(objZzc, iZzj, zzaffVarZzp);
                        }
                    }
                }
            } finally {
                zzaisVar.zzn(obj, objZzc);
            }
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzaes zzaesVar) throws IOException {
        zzagk zzagkVar = (zzagk) obj;
        if (zzagkVar.zzc == zzait.zzc()) {
            zzagkVar.zzc = zzait.zzf();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final boolean zzj(Object obj, Object obj2) {
        if (!this.zzb.zzd(obj).equals(this.zzb.zzd(obj2))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zza(obj);
        this.zzd.zza(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final boolean zzk(Object obj) {
        this.zzd.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaib
    public final void zzm(Object obj, zzaft zzaftVar) throws IOException {
        this.zzd.zza(obj);
        throw null;
    }
}
