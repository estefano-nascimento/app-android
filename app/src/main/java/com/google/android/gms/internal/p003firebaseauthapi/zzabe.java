package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: classes9.dex */
final class zzabe implements zzabh {
    final /* synthetic */ Status zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabh
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onVerificationFailed(zzaaj.zza(this.zza));
    }

    zzabe(zzabg zzabgVar, Status status) {
        this.zza = status;
    }
}
