package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzep extends zzkg {
    final /* synthetic */ zzeq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzep(zzeq zzeqVar, Class cls) {
        super(cls);
        this.zza = zzeqVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzpo zzpoVarZzb = zzpp.zzb();
        byte[] bArrZza = zzvq.zza(((zzps) zzahpVar).zza());
        zzpoVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        zzpoVarZzb.zzb(0);
        return (zzpp) zzpoVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzps.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM", zzeq.zzg(16, 1));
        map.put("AES128_GCM_RAW", zzeq.zzg(16, 3));
        map.put("AES256_GCM", zzeq.zzg(32, 1));
        map.put("AES256_GCM_RAW", zzeq.zzg(32, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzvs.zzb(((zzps) zzahpVar).zza());
    }
}
