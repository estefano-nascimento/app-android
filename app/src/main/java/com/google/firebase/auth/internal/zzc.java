package com.google.firebase.auth.internal;

import android.app.Activity;
import com.google.android.gms.safetynet.SafetyNetApi;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes10.dex */
final class zzc implements OnSuccessListener {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ FirebaseAuth zzb;
    final /* synthetic */ zzcd zzc;
    final /* synthetic */ Activity zzd;
    final /* synthetic */ zzh zze;

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        SafetyNetApi.AttestationResponse attestationResponse = (SafetyNetApi.AttestationResponse) obj;
        if (zzbw.zza(attestationResponse)) {
            this.zza.setResult(new zzg(attestationResponse.getJwsResult(), null, null));
        } else {
            String unused = zzh.zza;
            this.zze.zzg(this.zzb, this.zzc, this.zzd, this.zza);
        }
    }

    zzc(zzh zzhVar, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, zzcd zzcdVar, Activity activity) {
        this.zze = zzhVar;
        this.zza = taskCompletionSource;
        this.zzb = firebaseAuth;
        this.zzc = zzcdVar;
        this.zzd = activity;
    }
}
