package com.google.firebase.auth.internal;

import com.google.android.gms.internal.p003firebaseauthapi.zzadf;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbt {
    final Map zza;
    final FirebaseApp zzb;
    final FirebaseAuth zzc;
    final zzbo zzd;
    private zzadf zze;

    public zzbt(FirebaseApp firebaseApp, FirebaseAuth firebaseAuth) {
        zzbp zzbpVar = new zzbp();
        this.zza = new HashMap();
        this.zzb = firebaseApp;
        this.zzc = firebaseAuth;
        this.zzd = zzbpVar;
    }

    public static void zzd() throws zzbu {
    }

    private final Task zzf(String str) {
        return (Task) this.zza.get(str);
    }

    private static String zzg(String str) {
        return com.google.android.gms.internal.p003firebaseauthapi.zzag.zzd(str) ? "*" : str;
    }

    public final Task zza(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        try {
            zzd();
            String strZzg = zzg(str);
            Task taskZzf = zzf(strZzg);
            if (bool.booleanValue() || taskZzf == null) {
                taskZzf = zzb(strZzg, bool);
            }
            return taskZzf.continueWithTask(new zzbs(this, recaptchaAction));
        } catch (zzbu e) {
            return Tasks.forException(e);
        }
    }

    public final Task zzb(String str, Boolean bool) {
        Task taskZzf;
        try {
            zzd();
            String strZzg = zzg(str);
            return (bool.booleanValue() || (taskZzf = zzf(strZzg)) == null) ? this.zzc.zze("RECAPTCHA_ENTERPRISE").continueWithTask(new zzbr(this, strZzg)) : taskZzf;
        } catch (zzbu e) {
            return Tasks.forException(e);
        }
    }

    public final boolean zze() {
        return this.zze != null;
    }
}
