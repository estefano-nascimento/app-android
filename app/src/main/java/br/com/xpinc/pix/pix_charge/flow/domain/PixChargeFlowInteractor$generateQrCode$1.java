package br.com.xpinc.pix.pix_charge.flow.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "generateQrCode", ColorUtilsCompanion = "PixChargeFlowInteractor.kt", FlutterError = "br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {23}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"dataObject"})
final class PixChargeFlowInteractor$generateQrCode$1 extends ContinuationImpl {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ PixChargeFlowInteractor IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        Object obj2 = null;
        Object objColorUtils = this.IsEnabledMessageCompanion.ColorUtils(null, this);
        int i4 = WakelockPlusApi + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtils;
        }
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixChargeFlowInteractor$generateQrCode$1(PixChargeFlowInteractor pixChargeFlowInteractor, Continuation<? super PixChargeFlowInteractor$generateQrCode$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixChargeFlowInteractor;
    }
}
