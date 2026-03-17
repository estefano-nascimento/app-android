package com.google.firebase.auth.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes10.dex */
final class zzan implements Runnable {
    final /* synthetic */ zzao zza;
    private final String zzb;

    zzan(zzao zzaoVar, String str) {
        this.zza = zzaoVar;
        this.zzb = Preconditions.checkNotEmpty(str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(this.zzb));
        if (firebaseAuth.getCurrentUser() != null) {
            Task accessToken = firebaseAuth.getAccessToken(true);
            zzao.zzg.v("Token refreshing started", new Object[0]);
            accessToken.addOnFailureListener(new zzam(this));
        }
    }
}
