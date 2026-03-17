package com.google.firebase.auth;

import com.google.firebase.auth.FirebaseAuth;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
final class zzv implements Runnable {
    final /* synthetic */ FirebaseAuth zza;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.zza.zze.iterator();
        while (it.hasNext()) {
            ((FirebaseAuth.AuthStateListener) it.next()).onAuthStateChanged(this.zza);
        }
    }

    zzv(FirebaseAuth firebaseAuth) {
        this.zza = firebaseAuth;
    }
}
