package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzmd extends zzkg {
    zzmd(zzme zzmeVar, Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzol zzolVar = (zzol) zzahpVar;
        zzoh zzohVarZzb = zzoi.zzb();
        zzohVarZzb.zzc(0);
        byte[] bArrZza = zzvq.zza(zzolVar.zza());
        zzohVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        zzohVarZzb.zzb(zzolVar.zze());
        return (zzoi) zzohVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzol.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        zzok zzokVarZzb = zzol.zzb();
        zzokVarZzb.zza(32);
        zzon zzonVarZzb = zzoo.zzb();
        zzonVarZzb.zza(16);
        zzokVarZzb.zzb((zzoo) zzonVarZzb.zzi());
        map.put("AES_CMAC", new zzkf((zzol) zzokVarZzb.zzi(), 1));
        zzok zzokVarZzb2 = zzol.zzb();
        zzokVarZzb2.zza(32);
        zzon zzonVarZzb2 = zzoo.zzb();
        zzonVarZzb2.zza(16);
        zzokVarZzb2.zzb((zzoo) zzonVarZzb2.zzi());
        map.put("AES256_CMAC", new zzkf((zzol) zzokVarZzb2.zzi(), 1));
        zzok zzokVarZzb3 = zzol.zzb();
        zzokVarZzb3.zza(32);
        zzon zzonVarZzb3 = zzoo.zzb();
        zzonVarZzb3.zza(16);
        zzokVarZzb3.zzb((zzoo) zzonVarZzb3.zzi());
        map.put("AES256_CMAC_RAW", new zzkf((zzol) zzokVarZzb3.zzi(), 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzol zzolVar = (zzol) zzahpVar;
        zzme.zzn(zzolVar.zze());
        zzme.zzo(zzolVar.zza());
    }
}
