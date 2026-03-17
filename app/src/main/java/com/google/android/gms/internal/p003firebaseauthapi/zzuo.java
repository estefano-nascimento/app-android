package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes9.dex */
public final class zzuo implements zzbi {
    private final zzuq zza;
    private final String zzb;
    private final byte[] zzc;
    private final zzum zzd;

    public zzuo(ECPublicKey eCPublicKey, byte[] bArr, String str, int i, zzum zzumVar) throws GeneralSecurityException {
        zzjv.zzb(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        this.zza = new zzuq(eCPublicKey);
        this.zzc = bArr;
        this.zzb = str;
        this.zzd = zzumVar;
    }
}
