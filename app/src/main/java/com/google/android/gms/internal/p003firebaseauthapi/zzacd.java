package com.google.android.gms.internal.p003firebaseauthapi;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.firebase.auth.PhoneAuthCredential;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
final class zzacd {
    private static final Logger zza = new Logger("FirebaseAuth", "SmsRetrieverHelper");
    private final Context zzb;
    private final ScheduledExecutorService zzc;
    private final HashMap zzd = new HashMap();

    zzacd(Context context) {
        this.zzb = (Context) Preconditions.checkNotNull(context);
        zzf.zza();
        this.zzc = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
    }

    static /* synthetic */ void zzd(zzacd zzacdVar, String str) {
        zzacc zzaccVar = (zzacc) zzacdVar.zzd.get(str);
        if (zzaccVar == null || zzag.zzd(zzaccVar.zzd) || zzag.zzd(zzaccVar.zze) || zzaccVar.zzb.isEmpty()) {
            return;
        }
        Iterator it = zzaccVar.zzb.iterator();
        while (it.hasNext()) {
            ((zzaah) it.next()).zzq(PhoneAuthCredential.zzc(zzaccVar.zzd, zzaccVar.zze));
        }
        zzaccVar.zzh = true;
    }

    private static String zzl(String str, String str2) {
        String str3 = str + " " + str2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str3.getBytes(zzo.zzc));
            String strSubstring = Base64.encodeToString(Arrays.copyOf(messageDigest.digest(), 9), 3).substring(0, 11);
            zza.d("Package: " + str + " -- Hash: " + strSubstring, new Object[0]);
            return strSubstring;
        } catch (NoSuchAlgorithmException e) {
            zza.e("NoSuchAlgorithm: ".concat(String.valueOf(e.getMessage())), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm(String str) {
        zzacc zzaccVar = (zzacc) this.zzd.get(str);
        if (zzaccVar == null || zzaccVar.zzh || zzag.zzd(zzaccVar.zzd)) {
            return;
        }
        zza.w("Timed out waiting for SMS.", new Object[0]);
        Iterator it = zzaccVar.zzb.iterator();
        while (it.hasNext()) {
            ((zzaah) it.next()).zza(zzaccVar.zzd);
        }
        zzaccVar.zzi = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final void zzg(String str) {
        zzacc zzaccVar = (zzacc) this.zzd.get(str);
        if (zzaccVar == null) {
            return;
        }
        if (!zzaccVar.zzi) {
            zzm(str);
        }
        zzi(str);
    }

    final String zzb() {
        try {
            String packageName = this.zzb.getPackageName();
            String strZzl = zzl(packageName, (Build.VERSION.SDK_INT < 28 ? Wrappers.packageManager(this.zzb).getPackageInfo(packageName, 64).signatures : Wrappers.packageManager(this.zzb).getPackageInfo(packageName, C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo.getApkContentsSigners())[0].toCharsString());
            if (strZzl != null) {
                return strZzl;
            }
            zza.e("Hash generation failed.", new Object[0]);
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            zza.e("Unable to find package to obtain hash.", new Object[0]);
            return null;
        }
    }

    final void zzh(zzaah zzaahVar, String str) {
        zzacc zzaccVar = (zzacc) this.zzd.get(str);
        if (zzaccVar == null) {
            return;
        }
        zzaccVar.zzb.add(zzaahVar);
        if (zzaccVar.zzg) {
            zzaahVar.zzb(zzaccVar.zzd);
        }
        if (zzaccVar.zzh) {
            zzaahVar.zzq(PhoneAuthCredential.zzc(zzaccVar.zzd, zzaccVar.zze));
        }
        if (zzaccVar.zzi) {
            zzaahVar.zza(zzaccVar.zzd);
        }
    }

    final void zzi(String str) {
        zzacc zzaccVar = (zzacc) this.zzd.get(str);
        if (zzaccVar == null) {
            return;
        }
        ScheduledFuture scheduledFuture = zzaccVar.zzf;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            zzaccVar.zzf.cancel(false);
        }
        zzaccVar.zzb.clear();
        this.zzd.remove(str);
    }

    final void zzj(final String str, zzaah zzaahVar, long j, boolean z) {
        this.zzd.put(str, new zzacc(j, z));
        zzh(zzaahVar, str);
        zzacc zzaccVar = (zzacc) this.zzd.get(str);
        long j2 = zzaccVar.zza;
        if (j2 <= 0) {
            zza.w("Timeout of 0 specified; SmsRetriever will not start.", new Object[0]);
            return;
        }
        zzaccVar.zzf = this.zzc.schedule(new Runnable() { // from class: com.google.android.gms.internal.firebase-auth-api.zzaby
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzg(str);
            }
        }, j2, TimeUnit.SECONDS);
        if (!zzaccVar.zzc) {
            zza.w("SMS auto-retrieval unavailable; SmsRetriever will not start.", new Object[0]);
            return;
        }
        zzacb zzacbVar = new zzacb(this, str);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SmsRetriever.SMS_RETRIEVED_ACTION);
        zzb.zza(this.zzb.getApplicationContext(), zzacbVar, intentFilter);
        SmsRetriever.getClient(this.zzb).startSmsRetriever().addOnFailureListener(new zzabz(this));
    }

    final boolean zzk(String str) {
        return this.zzd.get(str) != null;
    }
}
