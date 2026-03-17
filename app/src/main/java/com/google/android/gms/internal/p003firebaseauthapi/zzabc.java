package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: classes9.dex */
final class zzabc implements zzabh {
    final /* synthetic */ PhoneAuthCredential zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabh
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onVerificationCompleted(this.zza);
    }

    zzabc(zzabg zzabgVar, PhoneAuthCredential phoneAuthCredential) {
        this.zza = phoneAuthCredential;
    }
}
