package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ToOtherOwnershipTransferenceActivity$setupObservers$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((ToOtherOwnershipTransferenceViewModel) this.receiver).WakelockPlusApi();
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    ToOtherOwnershipTransferenceActivity$setupObservers$2$1(Object obj) {
        super(0, obj, ToOtherOwnershipTransferenceViewModel.class, "WakelockPlusApi", "WakelockPlusApi()V", 0);
    }
}
