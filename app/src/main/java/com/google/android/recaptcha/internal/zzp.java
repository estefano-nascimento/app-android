package com.google.android.recaptcha.internal;

import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ThreadPoolDispatcherKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzp {
    public static final zzp zza = new zzp();
    private static final CoroutineScope zzb = CoroutineScopeKt.ColorUtils();
    private static final CoroutineScope zzc;
    private static final CoroutineScope zzd;

    static {
        CoroutineScope coroutineScopeIsEnabledMessage = CoroutineScopeKt.IsEnabledMessage(ThreadPoolDispatcherKt.IsEnabledMessageCompanion("reCaptcha"));
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScopeIsEnabledMessage, null, null, new zzo(null), 3, null);
        zzc = coroutineScopeIsEnabledMessage;
        zzd = CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion());
    }

    public static final CoroutineScope zzc() {
        return zzc;
    }

    public static final CoroutineScope zzb() {
        return zzb;
    }

    public static final CoroutineScope zza() {
        return zzd;
    }

    private zzp() {
    }
}
