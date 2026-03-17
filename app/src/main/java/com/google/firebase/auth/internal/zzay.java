package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p003firebaseauthapi.zzaaj;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseError;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
final class zzay extends BroadcastReceiver {
    final /* synthetic */ zzaz zza;
    private final WeakReference zzb;
    private final TaskCompletionSource zzc;

    zzay(zzaz zzazVar, Activity activity, TaskCompletionSource taskCompletionSource) {
        this.zza = zzazVar;
        this.zzb = new WeakReference(activity);
        this.zzc = taskCompletionSource;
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
        if ("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra)) {
            this.zzc.setResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
            zzaz.zze(context);
            return;
        }
        TaskCompletionSource taskCompletionSource = this.zzc;
        StringBuilder sb = new StringBuilder("WEB_CONTEXT_CANCELED:Unknown operation received (");
        sb.append(stringExtra);
        sb.append(")");
        taskCompletionSource.setException(zzaaj.zza(zzak.zza(sb.toString())));
    }
}
