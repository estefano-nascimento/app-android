package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public final class zznv {
    private HashMap zza = new HashMap();

    public final zznx zza() {
        HashMap map = this.zza;
        if (map == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        zznx zznxVar = new zznx(Collections.unmodifiableMap(map), null);
        this.zza = null;
        return zznxVar;
    }
}
