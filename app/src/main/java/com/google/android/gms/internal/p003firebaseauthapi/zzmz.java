package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzmz extends zzkg {
    final /* synthetic */ zzna zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzmz(zzna zznaVar, Class cls) {
        super(cls);
        this.zza = zznaVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzrr zzrrVar = (zzrr) zzahpVar;
        zzrn zzrnVarZzb = zzro.zzb();
        zzrnVarZzb.zzc(0);
        zzrnVarZzb.zzb(zzrrVar.zzf());
        byte[] bArrZza = zzvq.zza(zzrrVar.zza());
        zzrnVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        return (zzro) zzrnVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzrr.zze(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", zzna.zzn(32, 16, 5, 1));
        map.put("HMAC_SHA256_128BITTAG_RAW", zzna.zzn(32, 16, 5, 3));
        map.put("HMAC_SHA256_256BITTAG", zzna.zzn(32, 32, 5, 1));
        map.put("HMAC_SHA256_256BITTAG_RAW", zzna.zzn(32, 32, 5, 3));
        map.put("HMAC_SHA512_128BITTAG", zzna.zzn(64, 16, 6, 1));
        map.put("HMAC_SHA512_128BITTAG_RAW", zzna.zzn(64, 16, 6, 3));
        map.put("HMAC_SHA512_256BITTAG", zzna.zzn(64, 32, 6, 1));
        map.put("HMAC_SHA512_256BITTAG_RAW", zzna.zzn(64, 32, 6, 3));
        map.put("HMAC_SHA512_512BITTAG", zzna.zzn(64, 64, 6, 1));
        map.put("HMAC_SHA512_512BITTAG_RAW", zzna.zzn(64, 64, 6, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzrr zzrrVar = (zzrr) zzahpVar;
        if (zzrrVar.zza() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        zzna.zzo(zzrrVar.zzf());
    }
}
