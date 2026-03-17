package com.google.firebase.auth;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes10.dex */
final class zzj implements OnCompleteListener {
    final /* synthetic */ PhoneAuthOptions zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ FirebaseAuth zzc;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        String strZzc;
        String strZza;
        String str;
        if (task.isSuccessful()) {
            strZzc = ((com.google.firebase.auth.internal.zzg) task.getResult()).zzc();
            String strZzb = ((com.google.firebase.auth.internal.zzg) task.getResult()).zzb();
            strZza = ((com.google.firebase.auth.internal.zzg) task.getResult()).zza();
            str = strZzb;
        } else {
            Exception exception = task.getException();
            if (exception instanceof FirebaseAuthMissingActivityForRecaptchaException) {
                FirebaseAuth.zzT((FirebaseAuthMissingActivityForRecaptchaException) exception, this.zza, this.zzb);
                return;
            }
            if (task.getException() != null) {
                task.getException().getMessage();
            }
            str = null;
            strZzc = null;
            strZza = null;
        }
        this.zzc.zzR(this.zza, str, strZzc, strZza);
    }

    zzj(FirebaseAuth firebaseAuth, PhoneAuthOptions phoneAuthOptions, String str) {
        this.zzc = firebaseAuth;
        this.zza = phoneAuthOptions;
        this.zzb = str;
    }
}
