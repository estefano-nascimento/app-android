package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzdy extends zzkg {
    final /* synthetic */ zzdz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdy(zzdz zzdzVar, Class cls) {
        super(cls);
        this.zza = zzdzVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzpj zzpjVar = (zzpj) zzahpVar;
        zzpf zzpfVarZzb = zzpg.zzb();
        byte[] bArrZza = zzvq.zza(zzpjVar.zza());
        zzpfVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        zzpfVarZzb.zzb(zzpjVar.zze());
        zzpfVarZzb.zzc(0);
        return (zzpg) zzpfVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzpj.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_EAX", zzdz.zzg(16, 16, 1));
        map.put("AES128_EAX_RAW", zzdz.zzg(16, 16, 3));
        map.put("AES256_EAX", zzdz.zzg(32, 16, 1));
        map.put("AES256_EAX_RAW", zzdz.zzg(32, 16, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzpj zzpjVar = (zzpj) zzahpVar;
        zzvs.zzb(zzpjVar.zza());
        if (zzpjVar.zze().zza() != 12 && zzpjVar.zze().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
