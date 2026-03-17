package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Task;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbh {
    private static final com.google.android.gms.internal.p003firebaseauthapi.zzan zza = com.google.android.gms.internal.p003firebaseauthapi.zzan.zzi("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", Constants.TIMESTAMP);
    private static final zzbh zzb = new zzbh();
    private Task zzc;
    private Task zzd;
    private long zze = 0;

    private static final void zzf(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        com.google.android.gms.internal.p003firebaseauthapi.zzan zzanVar = zza;
        int size = zzanVar.size();
        for (int i = 0; i < size; i++) {
            editorEdit.remove((String) zzanVar.get(i));
        }
        editorEdit.commit();
    }

    public final Task zza() {
        if (DefaultClock.getInstance().currentTimeMillis() - this.zze < 3600000) {
            return this.zzc;
        }
        return null;
    }

    public final Task zzb() {
        if (DefaultClock.getInstance().currentTimeMillis() - this.zze < 3600000) {
            return this.zzd;
        }
        return null;
    }

    public final void zzd(Context context) {
        Preconditions.checkNotNull(context);
        zzf(context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        this.zzc = null;
        this.zze = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zze(com.google.firebase.auth.FirebaseAuth r12) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.auth.internal.zzbh.zze(com.google.firebase.auth.FirebaseAuth):void");
    }

    public static zzbh zzc() {
        return zzb;
    }

    private zzbh() {
    }
}
