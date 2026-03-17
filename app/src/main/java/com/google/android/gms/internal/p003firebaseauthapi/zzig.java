package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzig extends zzkg {
    final /* synthetic */ zzih zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzig(zzih zzihVar, Class cls) {
        super(cls);
        this.zza = zzihVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzqs zzqsVar = (zzqs) zzahpVar;
        KeyPair keyPairZzc = zzur.zzc(zzur.zzi(zziq.zzc(zzqsVar.zzd().zze().zzf())));
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairZzc.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairZzc.getPrivate();
        ECPoint w = eCPublicKey.getW();
        zzra zzraVarZzc = zzrb.zzc();
        zzraVarZzc.zzb(0);
        zzraVarZzc.zza(zzqsVar.zzd());
        byte[] byteArray = w.getAffineX().toByteArray();
        zzaff zzaffVar = zzaff.zzb;
        zzraVarZzc.zzc(zzaff.zzn(byteArray, 0, byteArray.length));
        byte[] byteArray2 = w.getAffineY().toByteArray();
        zzraVarZzc.zzd(zzaff.zzn(byteArray2, 0, byteArray2.length));
        zzrb zzrbVar = (zzrb) zzraVarZzc.zzi();
        zzqx zzqxVarZzb = zzqy.zzb();
        zzqxVarZzb.zzc(0);
        zzqxVarZzb.zzb(zzrbVar);
        byte[] byteArray3 = eCPrivateKey.getS().toByteArray();
        zzqxVarZzb.zza(zzaff.zzn(byteArray3, 0, byteArray3.length));
        return (zzqy) zzqxVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzqs.zzc(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", zzih.zzi(4, 5, 3, zzbt.zza("AES128_GCM"), zzih.zza, 1));
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", zzih.zzi(4, 5, 3, zzbt.zza("AES128_GCM"), zzih.zza, 3));
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", zzih.zzi(4, 5, 4, zzbt.zza("AES128_GCM"), zzih.zza, 1));
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", zzih.zzi(4, 5, 4, zzbt.zza("AES128_GCM"), zzih.zza, 3));
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", zzih.zzi(4, 5, 4, zzbt.zza("AES128_GCM"), zzih.zza, 3));
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", zzih.zzi(4, 5, 3, zzbt.zza("AES128_CTR_HMAC_SHA256"), zzih.zza, 1));
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzih.zzi(4, 5, 3, zzbt.zza("AES128_CTR_HMAC_SHA256"), zzih.zza, 3));
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", zzih.zzi(4, 5, 4, zzbt.zza("AES128_CTR_HMAC_SHA256"), zzih.zza, 1));
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzih.zzi(4, 5, 4, zzbt.zza("AES128_CTR_HMAC_SHA256"), zzih.zza, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zziq.zza(((zzqs) zzahpVar).zzd());
    }
}
