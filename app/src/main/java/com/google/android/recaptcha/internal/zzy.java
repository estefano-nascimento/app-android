package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes9.dex */
final class zzy extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzaa zzb;
    int zzc;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws RecaptchaException {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo927executegIAlus = this.zzb.mo927executegIAlus(null, this);
        return objMo927executegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo927executegIAlus : Result.m1871boximpl(objMo927executegIAlus);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzy(zzaa zzaaVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzaaVar;
    }
}
