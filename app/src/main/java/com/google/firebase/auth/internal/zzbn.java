package com.google.firebase.auth.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p003firebaseauthapi.zzaaj;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzbn {
    static /* synthetic */ Task zzc(RecaptchaAction recaptchaAction, FirebaseAuth firebaseAuth, String str, Continuation continuation, Task task) throws Exception {
        if (task.isSuccessful()) {
            return Tasks.forResult(task.getResult());
        }
        Exception exc = (Exception) Preconditions.checkNotNull(task.getException());
        int i = zzaaj.zzb;
        if (!(exc instanceof FirebaseAuthException) || !((FirebaseAuthException) exc).getErrorCode().endsWith("MISSING_RECAPTCHA_TOKEN")) {
            exc.getMessage();
            return Tasks.forException(exc);
        }
        if (firebaseAuth.zzA() == null) {
            firebaseAuth.zzL(new zzbt(firebaseAuth.getApp(), firebaseAuth));
        }
        return zzd(firebaseAuth.zzA(), recaptchaAction, str, continuation);
    }

    private static Task zzd(zzbt zzbtVar, RecaptchaAction recaptchaAction, String str, Continuation continuation) {
        Task taskZza = zzbtVar.zza(str, Boolean.FALSE, recaptchaAction);
        return taskZza.continueWithTask(continuation).continueWithTask(new zzbm(str, zzbtVar, recaptchaAction, continuation));
    }

    public abstract Task zza(String str);

    public final Task zzb(final FirebaseAuth firebaseAuth, final String str, final RecaptchaAction recaptchaAction) {
        final Continuation continuation = new Continuation() { // from class: com.google.firebase.auth.internal.zzbk
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                zzbn zzbnVar = this.zza;
                if (task.isSuccessful()) {
                    return zzbnVar.zza((String) task.getResult());
                }
                Exception exc = (Exception) Preconditions.checkNotNull(task.getException());
                exc.getMessage();
                return Tasks.forException(exc);
            }
        };
        zzbt zzbtVarZzA = firebaseAuth.zzA();
        return (zzbtVarZzA == null || !zzbtVarZzA.zze()) ? zza(null).continueWithTask(new Continuation() { // from class: com.google.firebase.auth.internal.zzbl
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return zzbn.zzc(recaptchaAction, firebaseAuth, str, continuation, task);
            }
        }) : zzd(zzbtVarZzA, recaptchaAction, str, continuation);
    }
}
