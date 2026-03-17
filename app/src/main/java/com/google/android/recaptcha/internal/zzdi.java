package com.google.android.recaptcha.internal;

import android.content.Context;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdi {
    public static final zzdb zza = new zzdb(null);
    public CompletableDeferred zzb;
    private final WebView zzc;
    private final String zzd;
    private final Context zze;
    private final zzq zzf;
    private final String zzg;
    private final String zzh;
    private final zzaj zzi;
    private final Map zzj = zzdj.zza();
    private final Map zzk;
    private final Map zzl;
    private final zzas zzm;
    private final zzdt zzn;
    private final Mutex zzo;
    private final zzdc zzp;

    public zzdi(WebView webView, String str, Context context, zzq zzqVar, String str2, String str3, zzaj zzajVar, CoroutineScope coroutineScope) {
        this.zzc = webView;
        this.zzd = str;
        this.zze = context;
        this.zzf = zzqVar;
        this.zzg = str2;
        this.zzh = str3;
        this.zzi = zzajVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzk = linkedHashMap;
        this.zzl = linkedHashMap;
        this.zzm = new zzay(new zzbb(webView, coroutineScope), zzp.zzc(), context, new zzn());
        this.zzn = zzdt.zzc();
        this.zzo = MutexKt.IsEnabledMessageCompanion();
        zzdc zzdcVar = new zzdc(this);
        this.zzp = zzdcVar;
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(zzdcVar, "RN");
        webView.setWebViewClient(new zzda(this));
    }

    private final zzh zzp(Exception exc) {
        return exc instanceof TimeoutCancellationException ? new zzh(zzf.zzc, zzd.zzj) : exc instanceof zzh ? (zzh) exc : new zzh(zzf.zzc, zzd.zzu);
    }

    private final void zzq(List list, zzh zzhVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzln zzlnVar = (zzln) it.next();
            String str = this.zzg;
            String str2 = this.zzh;
            zzaf zzafVar = new zzaf(zzlnVar, str, str2, str2, null);
            int iZza = zzhVar.zzb().zza();
            zzai.zzd(zzafVar, String.valueOf(iZza), zzhVar.zza().zza(), this.zze, this.zzf, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzf(com.google.android.recaptcha.RecaptchaAction r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzdi.zzf(com.google.android.recaptcha.RecaptchaAction, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzg(long r11, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzdi.zzg(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void zzo() {
        zzln zzlnVar = zzln.EXECUTE_TOTAL;
        String str = this.zzg;
        String str2 = this.zzh;
        zzaf zzafVar = new zzaf(zzlnVar, str, str2, str2, null);
        zzh zzhVar = new zzh(zzf.zzc, zzd.zzU);
        zzai.zzb(zzafVar, this.zzd, new zzr());
        int iZza = zzhVar.zzb().zza();
        zzai.zzd(zzafVar, String.valueOf(iZza), zzhVar.zza().zza(), this.zze, this.zzf, null);
    }

    public final CompletableDeferred zzm() {
        CompletableDeferred completableDeferred = this.zzb;
        if (completableDeferred != null) {
            return completableDeferred;
        }
        return null;
    }

    public final zzas zzd() {
        return this.zzm;
    }

    public final WebView zzb() {
        return this.zzc;
    }
}
