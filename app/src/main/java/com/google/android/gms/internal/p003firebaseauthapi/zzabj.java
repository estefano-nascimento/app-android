package com.google.android.gms.internal.p003firebaseauthapi;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.internal.zzaq;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzabj implements zzabl {
    Status zzA;
    private boolean zza;
    protected final int zze;
    protected FirebaseApp zzg;
    protected FirebaseUser zzh;
    protected Object zzi;
    protected zzaq zzj;
    protected zzaaz zzk;
    protected Executor zzm;
    protected zzadg zzn;
    protected zzacx zzo;
    protected zzacl zzp;
    protected zzado zzq;
    protected String zzr;
    protected String zzs;
    protected AuthCredential zzt;
    protected String zzu;
    protected String zzv;
    protected zzwq zzw;
    protected zzadf zzx;
    protected zzadc zzy;
    Object zzz;
    final zzabg zzf = new zzabg(this);
    protected final List zzl = new ArrayList();

    public zzabj(int i) {
        this.zze = i;
    }

    static /* synthetic */ void zzj(zzabj zzabjVar) {
        zzabjVar.zzb();
        Preconditions.checkState(zzabjVar.zza, "no success or failure set on method implementation");
    }

    static /* synthetic */ void zzk(zzabj zzabjVar, Status status) {
        zzaq zzaqVar = zzabjVar.zzj;
        if (zzaqVar != null) {
            zzaqVar.zzb(status);
        }
    }

    public abstract void zzb();

    public final zzabj zzd(Object obj) {
        this.zzi = Preconditions.checkNotNull(obj, "external callback cannot be null");
        return this;
    }

    public final zzabj zze(zzaq zzaqVar) {
        this.zzj = (zzaq) Preconditions.checkNotNull(zzaqVar, "external failure callback cannot be null");
        return this;
    }

    public final zzabj zzf(FirebaseApp firebaseApp) {
        this.zzg = (FirebaseApp) Preconditions.checkNotNull(firebaseApp, "firebaseApp cannot be null");
        return this;
    }

    public final zzabj zzg(FirebaseUser firebaseUser) {
        this.zzh = (FirebaseUser) Preconditions.checkNotNull(firebaseUser, "firebaseUser cannot be null");
        return this;
    }

    public final zzabj zzh(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Activity activity, Executor executor, String str) {
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacksZza = zzabx.zza(str, onVerificationStateChangedCallbacks, this);
        synchronized (this.zzl) {
            this.zzl.add((PhoneAuthProvider.OnVerificationStateChangedCallbacks) Preconditions.checkNotNull(onVerificationStateChangedCallbacksZza));
        }
        if (activity != null) {
            zzaba.zza(activity, this.zzl);
        }
        this.zzm = (Executor) Preconditions.checkNotNull(executor);
        return this;
    }

    public final void zzl(Status status) {
        this.zza = true;
        this.zzA = status;
        this.zzk.zza(null, status);
    }

    public final void zzm(Object obj) {
        this.zza = true;
        this.zzz = obj;
        this.zzk.zza(obj, null);
    }
}
