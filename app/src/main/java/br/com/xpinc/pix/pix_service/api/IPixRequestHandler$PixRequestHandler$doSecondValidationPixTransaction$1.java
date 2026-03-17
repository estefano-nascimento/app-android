package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "doSecondValidationPixTransaction", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {206}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    int ColorUtils;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objWakelockPlusApiCompanionExternalSyntheticLambda0 = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0(this);
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return objWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pixRequestHandler;
    }
}
