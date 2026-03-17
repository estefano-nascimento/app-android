package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class zzabm {
    zzaai zza;
    ExecutorService zzb;

    public final Task zzS(final zzabl zzablVar) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.firebase-auth-api.zzabk
            @Override // java.lang.Runnable
            public final void run() {
                zzablVar.zzc(taskCompletionSource, this.zza.zza);
            }
        });
        return taskCompletionSource.getTask();
    }
}
