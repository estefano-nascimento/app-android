package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import br.com.xpinc.financecomponenents.otp.OtpState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ToOtherOwnershipTransferenceViewModel$resolveOtpFlow$1 extends FunctionReferenceImpl implements Function1<OtpState, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void IsEnabledMessageCompanion(OtpState otpState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(otpState, "");
        ToOtherOwnershipTransferenceViewModel.FlutterError(1723735906, new Object[]{(ToOtherOwnershipTransferenceViewModel) this.receiver, otpState}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1723735906, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(OtpState otpState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(otpState);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    ToOtherOwnershipTransferenceViewModel$resolveOtpFlow$1(Object obj) {
        super(1, obj, ToOtherOwnershipTransferenceViewModel.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/financecomponenents/otp/OtpState;)V", 0);
    }
}
