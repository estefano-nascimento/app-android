package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzho extends zzkg {
    final /* synthetic */ zzhp zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzho(zzhp zzhpVar, Class cls) {
        super(cls);
        this.zza = zzhpVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzqa zzqaVarZzb = zzqb.zzb();
        byte[] bArrZza = zzvq.zza(((zzqe) zzahpVar).zza());
        zzqaVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        zzqaVarZzb.zzb(0);
        return (zzqb) zzqaVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzqe.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        zzqd zzqdVarZzb = zzqe.zzb();
        zzqdVarZzb.zza(64);
        map.put("AES256_SIV", new zzkf((zzqe) zzqdVarZzb.zzi(), 1));
        zzqd zzqdVarZzb2 = zzqe.zzb();
        zzqdVarZzb2.zza(64);
        map.put("AES256_SIV_RAW", new zzkf((zzqe) zzqdVarZzb2.zzi(), 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzqe zzqeVar = (zzqe) zzahpVar;
        if (zzqeVar.zza() == 64) {
            return;
        }
        throw new InvalidAlgorithmParameterException("invalid key size: " + zzqeVar.zza() + ". Valid keys must have 64 bytes.");
    }
}
