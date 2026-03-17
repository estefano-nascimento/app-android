package com.google.android.gms.internal.p003firebaseauthapi;

import android.app.Activity;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class zzabx {
    private static final Map zza = new ArrayMap();

    public static PhoneAuthProvider.OnVerificationStateChangedCallbacks zza(String str, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, zzabj zzabjVar) {
        zze(str, zzabjVar);
        return new zzabv(onVerificationStateChangedCallbacks, str);
    }

    public static void zzc() {
        zza.clear();
    }

    public static boolean zzd(String str, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Activity activity, Executor executor) {
        Map map = zza;
        if (!map.containsKey(str)) {
            zze(str, null);
            return false;
        }
        zzabw zzabwVar = (zzabw) map.get(str);
        if (DefaultClock.getInstance().currentTimeMillis() - zzabwVar.zzb >= 120000) {
            zze(str, null);
            return false;
        }
        zzabj zzabjVar = zzabwVar.zza;
        if (zzabjVar == null) {
            return true;
        }
        zzabjVar.zzh(onVerificationStateChangedCallbacks, activity, executor, str);
        return true;
    }

    private static void zze(String str, zzabj zzabjVar) {
        zza.put(str, new zzabw(zzabjVar, DefaultClock.getInstance().currentTimeMillis()));
    }
}
