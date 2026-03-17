package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes9.dex */
final class zzw extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzaa zzb;
    int zzc;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws RecaptchaException {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo926execute0E7RQCE = this.zzb.mo926execute0E7RQCE(null, 0L, this);
        return objMo926execute0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo926execute0E7RQCE : Result.m1871boximpl(objMo926execute0E7RQCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzw(zzaa zzaaVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzaaVar;
    }
}
