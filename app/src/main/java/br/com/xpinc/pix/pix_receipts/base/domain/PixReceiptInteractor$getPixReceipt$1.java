package br.com.xpinc.pix.pix_receipts.base.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixReceipt", ColorUtilsCompanion = "IPixReceiptInteractor.kt", FlutterError = "br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor", IsEnabledMessage = {}, IsEnabledMessageCompanion = {30}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixReceiptInteractor$getPixReceipt$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ PixReceiptInteractor IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(null, this);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixReceiptInteractor$getPixReceipt$1(PixReceiptInteractor pixReceiptInteractor, Continuation<? super PixReceiptInteractor$getPixReceipt$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixReceiptInteractor;
    }
}
