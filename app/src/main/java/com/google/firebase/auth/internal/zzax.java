package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p003firebaseauthapi.zzaaj;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
final class zzax extends BroadcastReceiver {
    final /* synthetic */ zzaz zza;
    private final WeakReference zzb;
    private final TaskCompletionSource zzc;
    private final FirebaseAuth zzd;
    private final FirebaseUser zze;

    zzax(zzaz zzazVar, Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        this.zza = zzazVar;
        this.zzb = new WeakReference(activity);
        this.zzc = taskCompletionSource;
        this.zzd = firebaseAuth;
        this.zze = firebaseUser;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (((Activity) this.zzb.get()) == null) {
            this.zzc.setException(zzaaj.zza(new Status(FirebaseError.ERROR_INTERNAL_ERROR, "Activity that started the web operation is no longer alive; see logcat for details")));
            zzaz.zze(context);
            return;
        }
        if (!intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            if (zzcc.zzc(intent)) {
                this.zzc.setException(zzaaj.zza(zzcc.zza(intent)));
                zzaz.zze(context);
                return;
            } else {
                if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                    this.zzc.setException(zzaaj.zza(zzak.zza("WEB_CONTEXT_CANCELED")));
                    zzaz.zze(context);
                    return;
                }
                return;
            }
        }
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
        if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(stringExtra)) {
            zzaz zzazVar = this.zza;
            TaskCompletionSource taskCompletionSource = this.zzc;
            this.zzd.signInWithCredential(zzaz.zzi(intent)).addOnSuccessListener(new zzas(zzazVar, taskCompletionSource, context)).addOnFailureListener(new zzar(zzazVar, taskCompletionSource, context));
            return;
        }
        if ("com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(stringExtra)) {
            zzaz zzazVar2 = this.zza;
            TaskCompletionSource taskCompletionSource2 = this.zzc;
            this.zze.linkWithCredential(zzaz.zzi(intent)).addOnSuccessListener(new zzau(zzazVar2, taskCompletionSource2, context)).addOnFailureListener(new zzat(zzazVar2, taskCompletionSource2, context));
        } else if ("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(stringExtra)) {
            zzaz zzazVar3 = this.zza;
            TaskCompletionSource taskCompletionSource3 = this.zzc;
            this.zze.reauthenticateAndRetrieveData(zzaz.zzi(intent)).addOnSuccessListener(new zzaw(zzazVar3, taskCompletionSource3, context)).addOnFailureListener(new zzav(zzazVar3, taskCompletionSource3, context));
        } else {
            TaskCompletionSource taskCompletionSource4 = this.zzc;
            StringBuilder sb = new StringBuilder("WEB_CONTEXT_CANCELED:Unknown operation received (");
            sb.append(stringExtra);
            sb.append(")");
            taskCompletionSource4.setException(zzaaj.zza(zzak.zza(sb.toString())));
        }
    }
}
