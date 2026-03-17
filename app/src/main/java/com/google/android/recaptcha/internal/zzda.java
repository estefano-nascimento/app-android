package com.google.android.recaptcha.internal;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;

/* JADX INFO: loaded from: classes2.dex */
public final class zzda extends WebViewClient {
    final /* synthetic */ zzdi zza;

    zzda(zzdi zzdiVar) {
        this.zza = zzdiVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
    }

    @Override // android.webkit.WebViewClient
    @Deprecated(message = "Use onReceivedError(WebView,request,error) instead")
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        zzf zzfVar = zzf.zze;
        zzd zzdVar = (zzd) this.zza.zzj.get(Integer.valueOf(i));
        if (zzdVar == null) {
            zzdVar = zzd.zzb;
        }
        zzh zzhVar = new zzh(zzfVar, zzdVar);
        this.zza.zzm().hashCode();
        zzhVar.getMessage();
        this.zza.zzm().FlutterError(zzhVar);
    }

    @Override // android.webkit.WebViewClient
    @Deprecated(message = "Use shouldInterceptRequest(WebView,WebResourceRequest) instead")
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (zzdk.zza(Uri.parse(str))) {
            return super.shouldInterceptRequest(webView, str);
        }
        Uri.parse(str);
        zzh zzhVar = new zzh(zzf.zzc, zzd.zzu);
        this.zza.zzm().hashCode();
        this.zza.zzm().FlutterError(zzhVar);
        return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        zzai.zzc(new zzaf(zzln.INIT_NETWORK, this.zza.zzg, this.zza.zzh, this.zza.zzh, null), this.zza.zze, this.zza.zzf);
        zzj.zza(zzl.zzl.zza(), this.zza.zzn.zza(TimeUnit.MICROSECONDS));
    }
}
