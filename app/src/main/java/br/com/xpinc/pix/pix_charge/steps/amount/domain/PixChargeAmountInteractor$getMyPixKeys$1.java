package br.com.xpinc.pix.pix_charge.steps.amount.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getMyPixKeys", ColorUtilsCompanion = "PixChargeAmountInteractor.kt", FlutterError = "br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor", IsEnabledMessage = {}, IsEnabledMessageCompanion = {28}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixChargeAmountInteractor$getMyPixKeys$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ PixChargeAmountInteractor FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        Object objIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(this);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixChargeAmountInteractor$getMyPixKeys$1(PixChargeAmountInteractor pixChargeAmountInteractor, Continuation<? super PixChargeAmountInteractor$getMyPixKeys$1> continuation) {
        super(continuation);
        this.FlutterError = pixChargeAmountInteractor;
    }
}
