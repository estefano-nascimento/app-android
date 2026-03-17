package com.google.firebase.auth.internal;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p003firebaseauthapi.zzadf;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class zzbr implements Continuation {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbt zzb;

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) throws Exception {
        if (!task.isSuccessful()) {
            return Tasks.forException(new zzbq((String) Preconditions.checkNotNull(((Exception) Preconditions.checkNotNull(task.getException())).getMessage())));
        }
        zzadf zzadfVar = (zzadf) task.getResult();
        String strZzb = zzadfVar.zzb();
        if (com.google.android.gms.internal.p003firebaseauthapi.zzag.zzd(strZzb)) {
            return Tasks.forException(new zzbq("No Recaptcha Enterprise siteKey configured for tenant/project ".concat(String.valueOf(this.zza))));
        }
        List listZzd = com.google.android.gms.internal.p003firebaseauthapi.zzaf.zzb(com.google.android.gms.internal.p003firebaseauthapi.zzn.zzb(JsonPointer.SEPARATOR)).zzd(strZzb);
        String str = listZzd.size() != 4 ? null : (String) listZzd.get(3);
        if (TextUtils.isEmpty(str)) {
            return Tasks.forException(new Exception("Invalid siteKey format ".concat(String.valueOf(strZzb))));
        }
        Log.isLoggable("RecaptchaHandler", 4);
        this.zzb.zze = zzadfVar;
        Task<RecaptchaTasksClient> tasksClient = Recaptcha.getTasksClient((Application) this.zzb.zzb.getApplicationContext(), str);
        this.zzb.zza.put(this.zza, tasksClient);
        return tasksClient;
    }

    zzbr(zzbt zzbtVar, String str) {
        this.zzb = zzbtVar;
        this.zza = str;
    }
}
