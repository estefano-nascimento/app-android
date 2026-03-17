package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import com.google.android.recaptcha.RecaptchaAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
final class zzde extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ RecaptchaAction zze;
    final /* synthetic */ zzdi zzf;
    final /* synthetic */ String zzg;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzde) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdi zzdiVar = this.zzf;
            String str = this.zzg;
            RecaptchaAction recaptchaAction = this.zze;
            this.zza = zzdiVar;
            this.zzb = str;
            this.zzc = recaptchaAction;
            this.zzd = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.WakelockPlusApi();
            zzdiVar.zzk.put(str, cancellableContinuationImpl);
            zzmr zzmrVarZzf = zzms.zzf();
            zzmrVarZzf.zze(str);
            zzmrVarZzf.zzd(recaptchaAction.getAction());
            byte[] bArrZzd = ((zzms) zzmrVarZzf.zzj()).zzd();
            String strZzi = zzek.zzh().zzi(bArrZzd, 0, bArrZzd.length);
            zzai.zzc(new zzaf(zzln.EXECUTE_NATIVE, zzdiVar.zzg, zzdiVar.zzh, str, null), zzdiVar.zze, zzdiVar.zzf);
            WebView webViewZzb = zzdiVar.zzb();
            StringBuilder sb = new StringBuilder("recaptcha.m.Main.execute(\"");
            sb.append(strZzi);
            sb.append("\")");
            webViewZzb.evaluateJavascript(sb.toString(), null);
            obj = cancellableContinuationImpl.ToggleMessageCompanion();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzde(this.zze, this.zzf, this.zzg, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzde(RecaptchaAction recaptchaAction, zzdi zzdiVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zze = recaptchaAction;
        this.zzf = zzdiVar;
        this.zzg = str;
    }
}
