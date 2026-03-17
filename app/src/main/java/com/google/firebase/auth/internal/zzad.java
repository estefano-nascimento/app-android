package com.google.firebase.auth.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.GetTokenResult;

/* JADX INFO: loaded from: classes10.dex */
final class zzad implements Continuation {
    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) throws Exception {
        return !task.isSuccessful() ? Tasks.forException(task.getException()) : Tasks.forResult(zzai.zza(((GetTokenResult) task.getResult()).getToken()));
    }

    zzad(zzae zzaeVar) {
    }
}
