package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.security.ProviderInstaller;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
final class zzuu implements zzuz {
    private final zzvi zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzuz
    public final Object zza(String str) throws GeneralSecurityException {
        Iterator it = zzva.zzb(ProviderInstaller.PROVIDER_NAME, "AndroidOpenSSL").iterator();
        while (it.hasNext()) {
            try {
                return this.zza.zza(str, (Provider) it.next());
            } catch (Exception unused) {
            }
        }
        return this.zza.zza(str, null);
    }
}
