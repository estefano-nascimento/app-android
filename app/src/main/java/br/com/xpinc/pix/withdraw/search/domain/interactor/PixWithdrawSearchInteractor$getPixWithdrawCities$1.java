package br.com.xpinc.pix.withdraw.search.domain.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixWithdrawCities", ColorUtilsCompanion = "PixWithdrawSearchInteractor.kt", FlutterError = "br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {32}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class PixWithdrawSearchInteractor$getPixWithdrawCities$1 extends ContinuationImpl {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ PixWithdrawSearchInteractor FlutterError;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        PixWithdrawSearchInteractor pixWithdrawSearchInteractor = this.FlutterError;
        PixWithdrawSearchInteractor$getPixWithdrawCities$1 pixWithdrawSearchInteractor$getPixWithdrawCities$1 = this;
        if (i3 == 0) {
            return pixWithdrawSearchInteractor.ColorUtils(null, pixWithdrawSearchInteractor$getPixWithdrawCities$1);
        }
        pixWithdrawSearchInteractor.ColorUtils(null, pixWithdrawSearchInteractor$getPixWithdrawCities$1);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixWithdrawSearchInteractor$getPixWithdrawCities$1(PixWithdrawSearchInteractor pixWithdrawSearchInteractor, Continuation<? super PixWithdrawSearchInteractor$getPixWithdrawCities$1> continuation) {
        super(continuation);
        this.FlutterError = pixWithdrawSearchInteractor;
    }
}
