package br.com.xpinc.pix.withdraw.places.domain.interactor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPlaces", ColorUtilsCompanion = "PixWithdrawPlacesInteractor.kt", FlutterError = "br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {36}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class PixWithdrawPlacesInteractor$getPlaces$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    /* synthetic */ Object ColorUtils;
    int FlutterError;
    final /* synthetic */ PixWithdrawPlacesInteractor IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        Object objColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(null, false, false, null, null, this);
        int i4 = WakelockPlusApi + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixWithdrawPlacesInteractor$getPlaces$1(PixWithdrawPlacesInteractor pixWithdrawPlacesInteractor, Continuation<? super PixWithdrawPlacesInteractor$getPlaces$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixWithdrawPlacesInteractor;
    }
}
