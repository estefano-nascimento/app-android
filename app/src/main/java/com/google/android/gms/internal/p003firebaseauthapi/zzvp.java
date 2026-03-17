package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes9.dex */
final class zzvp extends ThreadLocal {
    zzvp() {
    }

    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }
}
