package com.google.firebase.auth.internal;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes10.dex */
final class zze implements OnFailureListener {
    final /* synthetic */ TaskCompletionSource zza;

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        String unused = zzh.zza;
        exc.getMessage();
        this.zza.setResult(new zzg(null, null, null));
    }

    zze(zzh zzhVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }
}
