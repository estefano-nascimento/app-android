package com.google.android.recaptcha.internal;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes9.dex */
final class zzdf extends ContinuationImpl {
    long zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzdi zzc;
    int zzd;
    zzdi zze;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        Object objZzg = this.zzc.zzg(0L, this);
        return objZzg == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzg : Result.m1871boximpl(objZzg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdf(zzdi zzdiVar, Continuation continuation) {
        super(continuation);
        this.zzc = zzdiVar;
    }
}
