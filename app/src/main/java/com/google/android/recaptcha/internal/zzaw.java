package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes9.dex */
final class zzaw extends SuspendLambda implements Function2 {
    final /* synthetic */ Exception zza;
    final /* synthetic */ zzbh zzb;
    final /* synthetic */ zzay zzc;
    private /* synthetic */ Object zzd;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zznb zznbVarZzf;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.zzd;
        Exception exc = this.zza;
        if (exc instanceof zzs) {
            zznbVarZzf = ((zzs) exc).zza();
            zznbVarZzf.zzd(this.zzb.zzb());
        } else {
            zznbVarZzf = zznc.zzf();
            zznbVarZzf.zzd(this.zzb.zzb());
            zznbVarZzf.zzp(2);
            zznbVarZzf.zze(2);
        }
        zznc zzncVar = (zznc) zznbVarZzf.zzj();
        zzncVar.zzk();
        zzncVar.zzj();
        Reflection.getOrCreateKotlinClass(this.zza.getClass()).getSimpleName();
        this.zza.getMessage();
        zzbh zzbhVar = this.zzb;
        zzm zzmVarZzc = zzbhVar.zzc();
        zzm zzmVar = zzbhVar.zza;
        if (zzmVar == null) {
            zzmVar = null;
        }
        zzlx zzlxVarZza = zzar.zza(zzmVarZzc, zzmVar);
        String strZzf = this.zzb.zzf();
        if (strZzf.length() == 0) {
            strZzf = "recaptcha.m.Main.rge";
        }
        if (CoroutineScopeKt.FlutterError(coroutineScope)) {
            zzay zzayVar = this.zzc;
            zzek zzekVarZzh = zzek.zzh();
            byte[] bArrZzd = zzncVar.zzd();
            String strZzi = zzekVarZzh.zzi(bArrZzd, 0, bArrZzd.length);
            zzek zzekVarZzh2 = zzek.zzh();
            byte[] bArrZzd2 = zzlxVarZza.zzd();
            zzayVar.zzb.zzb(strZzf, (String[]) Arrays.copyOf(new String[]{strZzi, zzekVarZzh2.zzi(bArrZzd2, 0, bArrZzd2.length)}, 2));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzaw zzawVar = new zzaw(this.zza, this.zzb, this.zzc, continuation);
        zzawVar.zzd = obj;
        return zzawVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaw(Exception exc, zzbh zzbhVar, zzay zzayVar, Continuation continuation) {
        super(2, continuation);
        this.zza = exc;
        this.zzb = zzbhVar;
        this.zzc = zzayVar;
    }
}
