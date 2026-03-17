package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: classes9.dex */
final class zzabb implements zzabh {
    final /* synthetic */ String zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabh
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onCodeSent(this.zza, PhoneAuthProvider.ForceResendingToken.zza());
    }

    zzabb(zzabg zzabgVar, String str) {
        this.zza = str;
    }
}
