package com.google.firebase.auth.internal;

import com.google.firebase.auth.SignInMethodQueryResult;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class zzal implements SignInMethodQueryResult {
    private final List zza;

    @Override // com.google.firebase.auth.SignInMethodQueryResult
    public final List<String> getSignInMethods() {
        return this.zza;
    }

    public zzal(List list) {
        this.zza = list;
    }
}
