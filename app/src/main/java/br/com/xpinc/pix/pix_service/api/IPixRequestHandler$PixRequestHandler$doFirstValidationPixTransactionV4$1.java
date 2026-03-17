package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "doFirstValidationPixTransactionV4", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {169}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1 extends ContinuationImpl {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    int ColorUtilsCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objWakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.FlutterError;
        if (i3 != 0) {
            objWakelockPlusApiCompanionExternalSyntheticLambda1 = pixRequestHandler.WakelockPlusApiCompanionExternalSyntheticLambda1(this);
            int i4 = 9 / 0;
        } else {
            objWakelockPlusApiCompanionExternalSyntheticLambda1 = pixRequestHandler.WakelockPlusApiCompanionExternalSyntheticLambda1(this);
        }
        int i5 = ColorUtils + 31;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return objWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1> continuation) {
        super(continuation);
        this.FlutterError = pixRequestHandler;
    }
}
