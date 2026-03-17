package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes9.dex */
final class zzav extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbh zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzay zzd;
    private /* synthetic */ Object zze;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzav) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            CoroutineScope coroutineScope = (CoroutineScope) this.zze;
            zzdt zzdtVarZzb = zzdt.zzb();
            while (true) {
                zzbh zzbhVar = this.zzb;
                if (zzbhVar.zzb() < 0 || zzbhVar.zzb() >= this.zzc.size() || !CoroutineScopeKt.FlutterError(coroutineScope)) {
                    break;
                }
                try {
                    this.zzd.zzj((zznm) this.zzc.get(this.zzb.zzb()), this.zzb);
                } catch (Exception e) {
                    zzay zzayVar = this.zzd;
                    zzbh zzbhVar2 = this.zzb;
                    this.zza = 1;
                    if (zzayVar.zzi(e, zzbhVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            zzdtVarZzb.zzf();
            Boxing.boxLong(zzdtVarZzb.zza(TimeUnit.MICROSECONDS));
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzav zzavVar = new zzav(this.zzb, this.zzc, this.zzd, continuation);
        zzavVar.zze = obj;
        return zzavVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzav(zzbh zzbhVar, List list, zzay zzayVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbhVar;
        this.zzc = list;
        this.zzd = zzayVar;
    }
}
