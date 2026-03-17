package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes10.dex */
final class zzah implements Continuation {
    final /* synthetic */ FirebaseUser zza;

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) throws Exception {
        return FirebaseAuth.getInstance(this.zza.zza()).zzk(null, (String) Preconditions.checkNotNull(((GetTokenResult) task.getResult()).getToken()));
    }

    zzah(FirebaseUser firebaseUser) {
        this.zza = firebaseUser;
    }
}
