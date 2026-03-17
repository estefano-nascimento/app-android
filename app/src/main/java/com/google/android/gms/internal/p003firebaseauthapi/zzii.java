package com.google.android.gms.internal.p003firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;

/* JADX INFO: loaded from: classes9.dex */
final class zzii extends zzle {
    zzii(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzle
    public final /* synthetic */ Object zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzrb zzrbVar = (zzrb) zzahpVar;
        zzqv zzqvVarZzb = zzrbVar.zzb();
        zzre zzreVarZze = zzqvVarZzb.zze();
        int iZzc = zziq.zzc(zzreVarZze.zzf());
        byte[] bArrZzq = zzrbVar.zzg().zzq();
        byte[] bArrZzq2 = zzrbVar.zzh().zzq();
        ECParameterSpec eCParameterSpecZzi = zzur.zzi(iZzc);
        ECPoint eCPoint = new ECPoint(new BigInteger(1, bArrZzq), new BigInteger(1, bArrZzq2));
        zzjv.zzb(eCPoint, eCParameterSpecZzi.getCurve());
        return new zzuo((ECPublicKey) ((KeyFactory) zzva.zzg.zza("EC")).generatePublic(new ECPublicKeySpec(eCPoint, eCParameterSpecZzi)), zzreVarZze.zzd().zzq(), zziq.zzb(zzreVarZze.zzg()), zziq.zzd(zzqvVarZzb.zzh()), new zzir(zzqvVarZzb.zza().zzd()));
    }
}
