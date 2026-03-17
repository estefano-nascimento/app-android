package com.google.firebase.auth.internal;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes10.dex */
final class zzf implements OnSuccessListener {
    final /* synthetic */ TaskCompletionSource zza;

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.zza.setResult(new zzg(null, (String) obj, null));
    }

    zzf(zzh zzhVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }
}
