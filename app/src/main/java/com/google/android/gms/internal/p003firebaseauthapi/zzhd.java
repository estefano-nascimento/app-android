package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhd extends zzhb {
    public zzhd(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzhb
    final zzgz zza(byte[] bArr, int i) throws InvalidKeyException {
        return new zzhc(bArr, i);
    }
}
