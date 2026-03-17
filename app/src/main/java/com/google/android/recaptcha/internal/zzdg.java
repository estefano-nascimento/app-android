package com.google.android.recaptcha.internal;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes9.dex */
final class zzdg extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ zzdi zze;
    final /* synthetic */ String zzf;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        ?? r4;
        ?? r0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzdi zzdiVar = this.zze;
                Mutex mutex = zzdiVar.zzo;
                obj2 = this.zzf;
                this.zza = mutex;
                this.zzb = zzdiVar;
                this.zzc = obj2;
                this.zzd = 1;
                if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj3 = zzdiVar;
                r4 = mutex;
            } else {
                if (i != 1) {
                    r0 = this.zza;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r0 = r0;
                        Unit unit = Unit.INSTANCE;
                        r0.ColorUtils(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        r4 = r0;
                        r4.ColorUtils(null);
                        throw th;
                    }
                }
                obj2 = this.zzc;
                obj3 = this.zzb;
                Object obj4 = this.zza;
                ResultKt.throwOnFailure(obj);
                r4 = obj4;
            }
            String str = ((zzdi) obj3).zzd;
            String str2 = ((zzdi) obj3).zzh;
            String str3 = ((zzdi) obj3).zzg;
            Context context = ((zzdi) obj3).zze;
            zzq zzqVar = ((zzdi) obj3).zzf;
            this.zza = r4;
            this.zzb = null;
            this.zzc = null;
            this.zzd = 2;
            if (zzaz.zzb(str, (String) obj2, str2, str3, context, zzqVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            r0 = r4;
            Unit unit2 = Unit.INSTANCE;
            r0.ColorUtils(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            r4.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdg(this.zze, this.zzf, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdg(zzdi zzdiVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zze = zzdiVar;
        this.zzf = str;
    }
}
