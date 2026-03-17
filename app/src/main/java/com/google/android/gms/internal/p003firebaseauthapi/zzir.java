package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zzir implements zzum {
    private final String zza;
    private final int zzb;
    private zzpp zzc;
    private zzor zzd;
    private int zze;
    private zzqb zzf;

    zzir(zzss zzssVar) throws GeneralSecurityException {
        String strZzf = zzssVar.zzf();
        this.zza = strZzf;
        if (strZzf.equals(zzcr.zzb)) {
            try {
                zzps zzpsVarZzd = zzps.zzd(zzssVar.zze(), zzafx.zza());
                this.zzc = (zzpp) zzco.zzc(zzssVar);
                this.zzb = zzpsVarZzd.zza();
                return;
            } catch (zzags e) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e);
            }
        }
        if (strZzf.equals(zzcr.zza)) {
            try {
                zzou zzouVarZzc = zzou.zzc(zzssVar.zze(), zzafx.zza());
                this.zzd = (zzor) zzco.zzc(zzssVar);
                this.zze = zzouVarZzc.zzd().zza();
                this.zzb = this.zze + zzouVarZzc.zze().zza();
                return;
            } catch (zzags e2) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e2);
            }
        }
        if (!strZzf.equals(zzia.zza)) {
            throw new GeneralSecurityException("unsupported AEAD DEM key type: ".concat(String.valueOf(strZzf)));
        }
        try {
            zzqe zzqeVarZzd = zzqe.zzd(zzssVar.zze(), zzafx.zza());
            this.zzf = (zzqb) zzco.zzc(zzssVar);
            this.zzb = zzqeVarZzd.zza();
        } catch (zzags e3) {
            throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e3);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzum
    public final zzjm zzb(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length != this.zzb) {
            throw new GeneralSecurityException("Symmetric key has incorrect length");
        }
        if (this.zza.equals(zzcr.zzb)) {
            zzpo zzpoVarZzb = zzpp.zzb();
            zzpoVarZzb.zzh(this.zzc);
            zzpoVarZzb.zza(zzaff.zzn(bArr, 0, this.zzb));
            return new zzjm((zzbb) zzco.zzf(this.zza, (zzpp) zzpoVarZzb.zzi(), zzbb.class));
        }
        if (!this.zza.equals(zzcr.zza)) {
            if (!this.zza.equals(zzia.zza)) {
                throw new GeneralSecurityException("unknown DEM key type");
            }
            zzqa zzqaVarZzb = zzqb.zzb();
            zzqaVarZzb.zzh(this.zzf);
            zzqaVarZzb.zza(zzaff.zzn(bArr, 0, this.zzb));
            return new zzjm((zzbg) zzco.zzf(this.zza, (zzqb) zzqaVarZzb.zzi(), zzbg.class));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, this.zze);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, this.zze, this.zzb);
        zzow zzowVarZzb = zzox.zzb();
        zzowVarZzb.zzh(this.zzd.zze());
        zzaff zzaffVar = zzaff.zzb;
        zzowVarZzb.zza(zzaff.zzn(bArrCopyOfRange, 0, bArrCopyOfRange.length));
        zzox zzoxVar = (zzox) zzowVarZzb.zzi();
        zzrn zzrnVarZzb = zzro.zzb();
        zzrnVarZzb.zzh(this.zzd.zzf());
        zzrnVarZzb.zza(zzaff.zzn(bArrCopyOfRange2, 0, bArrCopyOfRange2.length));
        zzro zzroVar = (zzro) zzrnVarZzb.zzi();
        zzoq zzoqVarZzb = zzor.zzb();
        zzoqVarZzb.zzc(this.zzd.zza());
        zzoqVarZzb.zza(zzoxVar);
        zzoqVarZzb.zzb(zzroVar);
        return new zzjm((zzbb) zzco.zzf(this.zza, (zzor) zzoqVarZzb.zzi(), zzbb.class));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzum
    public final int zza() {
        return this.zzb;
    }
}
