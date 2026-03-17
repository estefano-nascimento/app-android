package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbb {
    private final WebView zza;
    private final CoroutineScope zzb;

    public final void zzb(String str, String... strArr) {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.zzb, null, null, new zzba(strArr, this, str, null), 3, null);
    }

    public zzbb(WebView webView, CoroutineScope coroutineScope) {
        this.zza = webView;
        this.zzb = coroutineScope;
    }
}
