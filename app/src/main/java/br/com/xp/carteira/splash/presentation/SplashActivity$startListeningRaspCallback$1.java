package br.com.xp.carteira.splash.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "startListeningRaspCallback", ColorUtilsCompanion = "SplashActivity.kt", FlutterError = "br.com.xp.carteira.splash.presentation.SplashActivity", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {175, 178}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"this", "this"})
final class SplashActivity$startListeningRaspCallback$1 extends ContinuationImpl {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ SplashActivity FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        Object objAccess$startListeningRaspCallback = SplashActivity.access$startListeningRaspCallback(this.FlutterError, this);
        int i4 = IsEnabledMessageCompanion + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return objAccess$startListeningRaspCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashActivity$startListeningRaspCallback$1(SplashActivity splashActivity, Continuation<? super SplashActivity$startListeningRaspCallback$1> continuation) {
        super(continuation);
        this.FlutterError = splashActivity;
    }
}
