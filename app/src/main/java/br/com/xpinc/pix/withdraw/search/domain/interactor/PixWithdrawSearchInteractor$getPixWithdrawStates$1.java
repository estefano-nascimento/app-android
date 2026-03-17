package br.com.xpinc.pix.withdraw.search.domain.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixWithdrawStates", ColorUtilsCompanion = "PixWithdrawSearchInteractor.kt", FlutterError = "br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {28}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class PixWithdrawSearchInteractor$getPixWithdrawStates$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    /* synthetic */ Object ColorUtils;
    int FlutterError;
    final /* synthetic */ PixWithdrawSearchInteractor IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        Object objIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(this);
        int i4 = ToggleMessageCompanion + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return objIsEnabledMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixWithdrawSearchInteractor$getPixWithdrawStates$1(PixWithdrawSearchInteractor pixWithdrawSearchInteractor, Continuation<? super PixWithdrawSearchInteractor$getPixWithdrawStates$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixWithdrawSearchInteractor;
    }
}
