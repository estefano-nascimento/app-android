package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: classes9.dex */
final class zzabd implements zzabh {
    final /* synthetic */ String zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabh
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onCodeAutoRetrievalTimeOut(this.zza);
    }

    zzabd(zzabg zzabgVar, String str) {
        this.zza = str;
    }
}
