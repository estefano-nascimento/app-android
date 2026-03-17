package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzjd extends zzkg {
    final /* synthetic */ zzje zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzjd(zzje zzjeVar, Class cls) {
        super(cls);
        this.zza = zzjeVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        byte[] bArrZza;
        byte[] bArrZzb;
        zzrz zzrzVar = (zzrz) zzahpVar;
        int iZzf = zzrzVar.zzd().zzf() - 2;
        if (iZzf == 1) {
            bArrZza = zzvq.zza(32);
            bArrZza[0] = (byte) (bArrZza[0] | 7);
            int i = bArrZza[31] & 63;
            bArrZza[31] = (byte) i;
            bArrZza[31] = (byte) (i | 128);
            bArrZzb = zzvt.zzb(bArrZza);
        } else {
            if (iZzf != 2 && iZzf != 3 && iZzf != 4) {
                throw new GeneralSecurityException("Invalid KEM");
            }
            int iZzg = zzjh.zzg(zzrzVar.zzd().zzf());
            KeyPair keyPairZzc = zzur.zzc(zzur.zzi(iZzg));
            ECPoint w = ((ECPublicKey) keyPairZzc.getPublic()).getW();
            EllipticCurve curve = zzur.zzi(iZzg).getCurve();
            zzjv.zzb(w, curve);
            int iZza = zzur.zza(curve);
            int i2 = iZza + iZza + 1;
            bArrZzb = new byte[i2];
            byte[] bArrZza2 = zzjt.zza(w.getAffineX());
            byte[] bArrZza3 = zzjt.zza(w.getAffineY());
            int length = bArrZza3.length;
            System.arraycopy(bArrZza3, 0, bArrZzb, i2 - length, length);
            int length2 = bArrZza2.length;
            System.arraycopy(bArrZza2, 0, bArrZzb, (iZza + 1) - length2, length2);
            bArrZzb[0] = 4;
            bArrZza = ((ECPrivateKey) keyPairZzc.getPrivate()).getS().toByteArray();
        }
        zzsh zzshVarZzc = zzsi.zzc();
        zzshVarZzc.zzc(0);
        zzshVarZzc.zza(zzrzVar.zzd());
        zzshVarZzc.zzb(zzaff.zzn(bArrZzb, 0, bArrZzb.length));
        zzsi zzsiVar = (zzsi) zzshVarZzc.zzi();
        zzse zzseVarZzb = zzsf.zzb();
        zzseVarZzb.zzc(0);
        zzseVarZzb.zzb(zzsiVar);
        zzseVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        return (zzsf) zzseVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzrz.zzc(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final Map zzc() {
        HashMap map = new HashMap();
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", zzje.zzh(3, 3, 3, 1));
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", zzje.zzh(3, 3, 3, 3));
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", zzje.zzh(3, 3, 4, 1));
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", zzje.zzh(3, 3, 4, 3));
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305", zzje.zzh(3, 3, 5, 1));
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305_RAW", zzje.zzh(3, 3, 5, 3));
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", zzje.zzh(4, 3, 3, 1));
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", zzje.zzh(4, 3, 3, 3));
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", zzje.zzh(4, 3, 4, 1));
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", zzje.zzh(4, 3, 4, 3));
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM", zzje.zzh(5, 4, 3, 1));
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM_RAW", zzje.zzh(5, 4, 3, 3));
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM", zzje.zzh(5, 4, 4, 1));
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM_RAW", zzje.zzh(5, 4, 4, 3));
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM", zzje.zzh(6, 5, 3, 1));
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM_RAW", zzje.zzh(6, 5, 3, 3));
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM", zzje.zzh(6, 5, 4, 1));
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM_RAW", zzje.zzh(6, 5, 4, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ void zzd(zzahp zzahpVar) throws GeneralSecurityException {
        zzjh.zza(((zzrz) zzahpVar).zzd());
    }
}
