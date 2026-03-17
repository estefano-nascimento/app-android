package br.com.xp.carteira.splash.presentation;

import br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SplashActivity$startListeningRaspCallback$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtils;
    final /* synthetic */ SplashActivity ColorUtilsCompanion;
    final /* synthetic */ RaspDetectionReport IsEnabledMessage;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
    
        if ((r1 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        r4 = null;
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if (r3.ColorUtils == 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r3.ColorUtils == 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        kotlin.ResultKt.throwOnFailure(r4);
        r4 = r3.ColorUtilsCompanion.getPresenter();
        r1 = r3.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r4.startRaspCheck(r1);
        r4 = kotlin.Unit.INSTANCE;
        r1 = br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2.IsEnabledMessageCompanion + 115;
        br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2.FlutterError = r1 % 128;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2.FlutterError
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1a
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.ColorUtils
            r2 = 47
            int r2 = r2 / 0
            if (r1 != 0) goto L45
            goto L21
        L1a:
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.ColorUtils
            if (r1 != 0) goto L45
        L21:
            kotlin.ResultKt.throwOnFailure(r4)
            br.com.xp.carteira.splash.presentation.SplashActivity r4 = r3.ColorUtilsCompanion
            br.com.xp.carteira.splash.domain.SplashContract$IPresenter r4 = r4.getPresenter()
            br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport r1 = r3.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r4.startRaspCheck(r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            int r1 = br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2.IsEnabledMessageCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L40
            return r4
        L40:
            r4 = 0
            r4.hashCode()
            throw r4
        L45:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.SplashActivity$startListeningRaspCallback$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((SplashActivity$startListeningRaspCallback$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = FlutterError + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(coroutineScope2, continuation2);
        }
        IsEnabledMessage(coroutineScope2, continuation2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        SplashActivity$startListeningRaspCallback$2 splashActivity$startListeningRaspCallback$2 = new SplashActivity$startListeningRaspCallback$2(this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return splashActivity$startListeningRaspCallback$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashActivity$startListeningRaspCallback$2(SplashActivity splashActivity, RaspDetectionReport raspDetectionReport, Continuation<? super SplashActivity$startListeningRaspCallback$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = splashActivity;
        this.IsEnabledMessage = raspDetectionReport;
    }
}
