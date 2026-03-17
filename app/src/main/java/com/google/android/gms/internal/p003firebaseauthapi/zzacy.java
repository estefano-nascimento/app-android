package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzacy {
    private final List zza;

    public zzacy() {
        this.zza = new ArrayList();
    }

    public zzacy(List list) {
        this.zza = Collections.unmodifiableList(list);
    }

    public final List zza() {
        return this.zza;
    }
}
