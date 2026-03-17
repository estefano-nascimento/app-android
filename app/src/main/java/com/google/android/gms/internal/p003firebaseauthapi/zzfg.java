package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzfg extends zzkg {
    final /* synthetic */ zzfh zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfg(zzfh zzfhVar, Class cls) {
        super(cls);
        this.zza = zzfhVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzpu zzpuVarZzb = zzpv.zzb();
        byte[] bArrZza = zzvq.zza(((zzpy) zzahpVar).zza());
        zzpuVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        zzpuVarZzb.zzb(0);
        return (zzpv) zzpuVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzpy.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM_SIV", zzfh.zzh(16, 1));
        map.put("AES128_GCM_SIV_RAW", zzfh.zzh(16, 3));
        map.put("AES256_GCM_SIV", zzfh.zzh(32, 1));
        map.put("AES256_GCM_SIV_RAW", zzfh.zzh(32, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzvs.zzb(((zzpy) zzahpVar).zza());
    }
}
