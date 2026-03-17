package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: classes9.dex */
final class zzabf implements Runnable {
    final /* synthetic */ zzabh zza;
    final /* synthetic */ zzabg zzb;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzb.zza.zzl) {
            if (!this.zzb.zza.zzl.isEmpty()) {
                this.zza.zza((PhoneAuthProvider.OnVerificationStateChangedCallbacks) this.zzb.zza.zzl.get(0), new Object[0]);
            }
        }
    }

    zzabf(zzabg zzabgVar, zzabh zzabhVar) {
        this.zzb = zzabgVar;
        this.zza = zzabhVar;
    }
}
