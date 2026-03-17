package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ToOtherOwnershipTransferenceViewModel$sendThirdPartyTransferRequest$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        ToOtherOwnershipTransferenceViewModel.FlutterError((ToOtherOwnershipTransferenceViewModel) this.receiver, th);
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(th);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    ToOtherOwnershipTransferenceViewModel$sendThirdPartyTransferRequest$2(Object obj) {
        super(1, obj, ToOtherOwnershipTransferenceViewModel.class, "onTransferRequestError", "onTransferRequestError(Ljava/lang/Throwable;)V", 0);
    }
}
