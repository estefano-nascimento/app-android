package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p003firebaseauthapi.zzaaj;
import com.google.android.gms.internal.p003firebaseauthapi.zzaav;
import com.google.android.gms.internal.p003firebaseauthapi.zzach;
import com.google.android.gms.internal.p003firebaseauthapi.zzadc;
import com.google.android.gms.safetynet.SafetyNet;
import com.google.android.gms.safetynet.SafetyNetClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthMissingActivityForRecaptchaException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzh {
    private static final String zza = "zzh";
    private static final zzh zzb = new zzh();
    private String zzc;

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(FirebaseAuth firebaseAuth, zzcd zzcdVar, Activity activity, TaskCompletionSource taskCompletionSource) {
        Task task;
        if (activity == null) {
            taskCompletionSource.setException(new FirebaseAuthMissingActivityForRecaptchaException());
            return;
        }
        zzcdVar.zzg(firebaseAuth.getApp().getApplicationContext(), firebaseAuth);
        Preconditions.checkNotNull(activity);
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (zzaz.zza().zzg(activity, taskCompletionSource2)) {
            Intent intent = new Intent("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            intent.setClass(activity, RecaptchaActivity.class);
            intent.setPackage(activity.getPackageName());
            intent.putExtra("com.google.firebase.auth.KEY_API_KEY", firebaseAuth.getApp().getOptions().getApiKey());
            if (!TextUtils.isEmpty(firebaseAuth.getTenantId())) {
                intent.putExtra("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.getTenantId());
            }
            intent.putExtra("com.google.firebase.auth.internal.CLIENT_VERSION", zzaav.zza().zzb());
            intent.putExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME", firebaseAuth.getApp().getName());
            activity.startActivity(intent);
            task = taskCompletionSource2.getTask();
        } else {
            task = Tasks.forException(zzaaj.zza(new Status(17057, "reCAPTCHA flow already in progress")));
        }
        task.addOnSuccessListener(new zzf(this, taskCompletionSource)).addOnFailureListener(new zze(this, taskCompletionSource));
    }

    public final Task zza(final FirebaseAuth firebaseAuth, final String str, final Activity activity, boolean z, boolean z2) {
        zzy zzyVar = (zzy) firebaseAuth.getFirebaseAuthSettings();
        final zzcd zzcdVarZzc = zzcd.zzc();
        if (zzach.zzg(firebaseAuth.getApp()) || zzyVar.zze()) {
            return Tasks.forResult(new zzg(null, null, null));
        }
        zzyVar.zzc();
        boolean zZzc = zzyVar.zzc();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task taskZzb = zzcdVarZzc.zzb();
        if (taskZzb != null) {
            if (taskZzb.isSuccessful()) {
                return Tasks.forResult(new zzg(null, (String) taskZzb.getResult(), null));
            }
            taskZzb.getException().getMessage();
        }
        if (!z || (z2 || zZzc)) {
            zzg(firebaseAuth, zzcdVarZzc, activity, taskCompletionSource);
        } else {
            (!TextUtils.isEmpty(this.zzc) ? Tasks.forResult(new zzadc(this.zzc)) : firebaseAuth.zzd()).continueWithTask(new zzd(this, str, IntegrityManagerFactory.create(firebaseAuth.getApp().getApplicationContext()))).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.firebase.auth.internal.zza
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.zza.zzf(taskCompletionSource, firebaseAuth, str, zzcdVarZzc, activity, task);
                }
            });
        }
        return taskCompletionSource.getTask();
    }

    final /* synthetic */ void zzf(TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, String str, zzcd zzcdVar, Activity activity, Task task) {
        if (task.isSuccessful() && task.getResult() != null && !TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
            taskCompletionSource.setResult(new zzg(null, null, ((IntegrityTokenResponse) task.getResult()).token()));
            return;
        }
        if (task.getException() != null) {
            task.getException().getMessage();
        }
        FirebaseApp app = firebaseAuth.getApp();
        SafetyNetClient client = SafetyNet.getClient(firebaseAuth.getApp().getApplicationContext());
        byte[] bytes = new byte[0];
        if (str != null) {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.getMessage();
            }
        }
        client.attest(bytes, app.getOptions().getApiKey()).addOnSuccessListener(new zzc(this, taskCompletionSource, firebaseAuth, zzcdVar, activity)).addOnFailureListener(new zzb(this, firebaseAuth, zzcdVar, activity, taskCompletionSource));
    }

    public static zzh zzb() {
        return zzb;
    }

    private zzh() {
    }
}
