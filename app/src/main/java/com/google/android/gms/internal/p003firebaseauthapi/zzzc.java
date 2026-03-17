package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.internal.zzi;
import com.google.firebase.auth.internal.zzj;
import com.google.firebase.auth.internal.zzt;
import com.google.firebase.auth.internal.zzz;

/* JADX INFO: loaded from: classes9.dex */
final class zzzc extends zzabj {
    private final zzaec zza;

    public zzzc(AuthCredential authCredential, String str) {
        super(2);
        Preconditions.checkNotNull(authCredential, "credential cannot be null");
        zzaec zzaecVarZza = zzj.zza(authCredential, str);
        zzaecVarZza.zzb(false);
        this.zza = zzaecVarZza;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabj
    public final void zzb() {
        zzz zzzVarZzQ = zzaaf.zzQ(this.zzg, this.zzo);
        if (!this.zzh.getUid().equalsIgnoreCase(zzzVarZzQ.getUid())) {
            zzl(new Status(FirebaseError.ERROR_USER_MISMATCH));
        } else {
            ((zzi) this.zzi).zza(this.zzn, zzzVarZzQ);
            zzm(new zzt(zzzVarZzQ));
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabl
    public final void zzc(TaskCompletionSource taskCompletionSource, zzaai zzaaiVar) {
        this.zzk = new zzabi(this, taskCompletionSource);
        zzaaiVar.zzw(this.zza, this.zzf);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabl
    public final String zza() {
        return "reauthenticateWithCredentialWithData";
    }
}
