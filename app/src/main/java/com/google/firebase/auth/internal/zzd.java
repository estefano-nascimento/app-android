package com.google.firebase.auth.internal;

import android.util.Base64;
import com.google.android.gms.internal.p003firebaseauthapi.zzadc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes10.dex */
final class zzd implements Continuation {
    final /* synthetic */ String zza;
    final /* synthetic */ IntegrityManager zzb;
    final /* synthetic */ zzh zzc;

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) throws Exception {
        if (!task.isSuccessful()) {
            String unused = zzh.zza;
            task.getException().getMessage();
            return Tasks.forException(task.getException());
        }
        this.zzc.zzc = ((zzadc) task.getResult()).zzb();
        return this.zzb.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(Long.parseLong(((zzadc) task.getResult()).zzb())).setNonce(new String(Base64.encode(MessageDigest.getInstance("SHA-256").digest(this.zza.getBytes("UTF-8")), 11))).build());
    }

    zzd(zzh zzhVar, String str, IntegrityManager integrityManager) {
        this.zzc = zzhVar;
        this.zza = str;
        this.zzb = integrityManager;
    }
}
