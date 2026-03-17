package com.google.android.recaptcha.internal;

import android.os.Build;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
final class zzdh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdi zzb;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String strZza = zzt.zza(this.zzb.zze);
            String str = this.zzb.zzd;
            String packageName = this.zzb.zze.getPackageName();
            String str2 = this.zzb.zzh;
            int i2 = Build.VERSION.SDK_INT;
            String strEncode = URLEncoder.encode(str, "UTF-8");
            String strEncode2 = URLEncoder.encode(packageName, "UTF-8");
            String strEncode3 = URLEncoder.encode(strZza, "UTF-8");
            String strEncode4 = URLEncoder.encode("18.2.1", "UTF-8");
            String strEncode5 = URLEncoder.encode(str2, "UTF-8");
            StringBuilder sb = new StringBuilder("k=");
            sb.append(strEncode);
            sb.append("&pk=");
            sb.append(strEncode2);
            sb.append("&mst=");
            sb.append(strEncode3);
            sb.append("&msv=");
            sb.append(strEncode4);
            sb.append("&msi=");
            sb.append(strEncode5);
            sb.append("&mov=");
            sb.append(i2);
            byte[] bytes = sb.toString().getBytes(Charset.forName("UTF-8"));
            zzai.zzc(new zzaf(zzln.INIT_NATIVE, this.zzb.zzg, this.zzb.zzh, this.zzb.zzh, null), this.zzb.zze, this.zzb.zzf);
            zzai.zzb(new zzaf(zzln.INIT_NETWORK, this.zzb.zzg, this.zzb.zzh, this.zzb.zzh, null), this.zzb.zzd, new zzr());
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(zzp.zza(), null, null, new zzdg(this.zzb, strZza, null), 3, null);
            this.zzb.zzn.zzd();
            this.zzb.zzn.zze();
            zzdi zzdiVar = this.zzb;
            zzdiVar.zzb().postUrl(zzdiVar.zzf.zza(), bytes);
            Boxing.boxInt(this.zzb.zzm().hashCode());
            CompletableDeferred completableDeferredZzm = this.zzb.zzm();
            this.zza = 1;
            if (completableDeferredZzm.IsEnabledMessageCompanion(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1871boximpl(Result.m1872constructorimpl(Unit.INSTANCE));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdh(this.zzb, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdh(zzdi zzdiVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdiVar;
    }
}
