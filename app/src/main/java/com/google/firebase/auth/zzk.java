package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: classes10.dex */
final class zzk implements OnCompleteListener {
    final /* synthetic */ PhoneAuthOptions zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ FirebaseAuth zzc;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        String strZzc;
        String strZzb;
        String strZza;
        if (task.isSuccessful()) {
            strZzc = ((com.google.firebase.auth.internal.zzg) task.getResult()).zzc();
            strZzb = ((com.google.firebase.auth.internal.zzg) task.getResult()).zzb();
            strZza = ((com.google.firebase.auth.internal.zzg) task.getResult()).zza();
        } else {
            Exception exception = task.getException();
            if (exception != null) {
                exception.getMessage();
            }
            if (exception instanceof FirebaseAuthMissingActivityForRecaptchaException) {
                FirebaseAuth.zzT((FirebaseAuthMissingActivityForRecaptchaException) exception, this.zza, this.zzb);
                return;
            } else {
                strZzc = null;
                strZzb = null;
                strZza = null;
            }
        }
        long jLongValue = this.zza.zzg().longValue();
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacksZzX = this.zzc.zzX(this.zza.zzh(), this.zza.zze());
        if (TextUtils.isEmpty(strZzb)) {
            onVerificationStateChangedCallbacksZzX = this.zzc.zzx(this.zza, onVerificationStateChangedCallbacksZzX);
        }
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks = onVerificationStateChangedCallbacksZzX;
        com.google.firebase.auth.internal.zzai zzaiVar = (com.google.firebase.auth.internal.zzai) Preconditions.checkNotNull(this.zza.zzc());
        if (zzaiVar.zze()) {
            this.zzc.zzf.zzG(zzaiVar, (String) Preconditions.checkNotNull(this.zza.zzh()), this.zzc.zzj, jLongValue, this.zza.zzd() != null, this.zza.zzl(), strZzc, strZzb, strZza, this.zzc.zzS(), onVerificationStateChangedCallbacks, this.zza.zzi(), this.zza.zza());
        } else {
            this.zzc.zzf.zzH(zzaiVar, (PhoneMultiFactorInfo) Preconditions.checkNotNull(this.zza.zzf()), this.zzc.zzj, jLongValue, this.zza.zzd() != null, this.zza.zzl(), strZzc, strZzb, strZza, this.zzc.zzS(), onVerificationStateChangedCallbacks, this.zza.zzi(), this.zza.zza());
        }
    }

    zzk(FirebaseAuth firebaseAuth, PhoneAuthOptions phoneAuthOptions, String str) {
        this.zzc = firebaseAuth;
        this.zza = phoneAuthOptions;
        this.zzb = str;
    }
}
