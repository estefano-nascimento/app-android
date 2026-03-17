package com.google.android.recaptcha.internal;

import android.content.ContentValues;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
final class zzan extends SuspendLambda implements Function2 {
    final /* synthetic */ zzmy zza;
    final /* synthetic */ zzao zzb;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzan) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzmy zzmyVar = this.zza;
        zzao zzaoVar = this.zzb;
        synchronized (zzaj.class) {
            byte[] bArrZzd = zzmyVar.zzd();
            zzae zzaeVar = new zzae(zzek.zzg().zzi(bArrZzd, 0, bArrZzd.length), System.currentTimeMillis(), 0);
            zzad zzadVar = zzaoVar.zze;
            ContentValues contentValues = new ContentValues();
            contentValues.put("ss", zzaeVar.zzc());
            contentValues.put("ts", Long.valueOf(zzaeVar.zzb()));
            zzadVar.getWritableDatabase().insert("ce", null, contentValues);
            int iZzb = zzaoVar.zze.zzb() + AppToAppConstants.ERROR_CARD_ALREADY_REGISTERED;
            if (iZzb > 0) {
                zzaoVar.zze.zza(CollectionsKt.take(zzaoVar.zze.zzd(), iZzb));
            }
            if (zzaoVar.zze.zzb() >= 20) {
                zzaoVar.zzg();
            }
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzan(this.zza, this.zzb, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzan(zzmy zzmyVar, zzao zzaoVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzmyVar;
        this.zzb = zzaoVar;
    }
}
