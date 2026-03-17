package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzdd extends zzkg {
    final /* synthetic */ zzde zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdd(zzde zzdeVar, Class cls) {
        super(cls);
        this.zza = zzdeVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzou zzouVar = (zzou) zzahpVar;
        new zzds();
        zzox zzoxVarZzf = zzdr.zzf(zzouVar.zzd());
        zzahp zzahpVarZza = new zzna().zza().zza(zzouVar.zze());
        zzoq zzoqVarZzb = zzor.zzb();
        zzoqVarZzb.zza(zzoxVarZzf);
        zzoqVarZzb.zzb((zzro) zzahpVarZza);
        zzoqVarZzb.zzc(0);
        return (zzor) zzoqVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzou.zzc(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", zzde.zzg(16, 16, 32, 16, 5, 1));
        map.put("AES128_CTR_HMAC_SHA256_RAW", zzde.zzg(16, 16, 32, 16, 5, 3));
        map.put("AES256_CTR_HMAC_SHA256", zzde.zzg(32, 16, 32, 32, 5, 1));
        map.put("AES256_CTR_HMAC_SHA256_RAW", zzde.zzg(32, 16, 32, 32, 5, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzou zzouVar = (zzou) zzahpVar;
        ((zzdr) new zzds().zza()).zzd(zzouVar.zzd());
        new zzna().zza().zzd(zzouVar.zze());
        zzvs.zzb(zzouVar.zzd().zza());
    }
}
