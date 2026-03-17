package com.google.android.recaptcha.internal;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes9.dex */
final class zzdd extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdi zzb;
    int zzc;
    zzdi zzd;
    String zze;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzf = this.zzb.zzf(null, 0L, this);
        return objZzf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzf : Result.m1871boximpl(objZzf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdd(zzdi zzdiVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzdiVar;
    }
}
