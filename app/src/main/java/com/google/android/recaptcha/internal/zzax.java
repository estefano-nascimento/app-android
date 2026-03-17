package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
final class zzax extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbh zzb;
    final /* synthetic */ zzay zzc;
    final /* synthetic */ String zzd;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
        } catch (Exception e) {
            zzay zzayVar = this.zzc;
            zzbh zzbhVar = this.zzb;
            this.zza = 2;
            if (zzayVar.zzi(e, zzbhVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.zzb.zza = new zzm();
            zzni zzniVarZzg = zzni.zzg(zzek.zzh().zzj(this.zzd));
            zzdt zzdtVarZzb = zzdt.zzb();
            zzna zznaVarZzg = this.zzc.zzg(zzniVarZzg.zzi(), zzniVarZzg.zzj());
            zzdtVarZzb.zzf();
            zzj.zza(zzl.zzm.zza(), zzdtVarZzb.zza(TimeUnit.MICROSECONDS));
            zzay zzayVar2 = this.zzc;
            List listZzi = zznaVarZzg.zzi();
            zzbh zzbhVar2 = this.zzb;
            this.zza = 1;
            if (zzayVar2.zzh(listZzi, zzbhVar2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzax(this.zzb, this.zzc, this.zzd, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzax(zzbh zzbhVar, zzay zzayVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbhVar;
        this.zzc = zzayVar;
        this.zzd = str;
    }
}
