package com.google.firebase.auth.internal;

import android.app.Activity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes10.dex */
final class zzb implements OnFailureListener {
    final /* synthetic */ FirebaseAuth zza;
    final /* synthetic */ zzcd zzb;
    final /* synthetic */ Activity zzc;
    final /* synthetic */ TaskCompletionSource zzd;
    final /* synthetic */ zzh zze;

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        String unused = zzh.zza;
        exc.getMessage();
        this.zze.zzg(this.zza, this.zzb, this.zzc, this.zzd);
    }

    zzb(zzh zzhVar, FirebaseAuth firebaseAuth, zzcd zzcdVar, Activity activity, TaskCompletionSource taskCompletionSource) {
        this.zze = zzhVar;
        this.zza = firebaseAuth;
        this.zzb = zzcdVar;
        this.zzc = activity;
        this.zzd = taskCompletionSource;
    }
}
