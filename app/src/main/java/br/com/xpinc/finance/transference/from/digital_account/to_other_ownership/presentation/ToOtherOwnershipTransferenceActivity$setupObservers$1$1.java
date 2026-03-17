package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ToOtherOwnershipTransferenceActivity$setupObservers$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ((ToOtherOwnershipTransferenceViewModel) this.receiver).WakelockPlusApi();
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtils();
        if (i3 != 0) {
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtils + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    ToOtherOwnershipTransferenceActivity$setupObservers$1$1(Object obj) {
        super(0, obj, ToOtherOwnershipTransferenceViewModel.class, "WakelockPlusApi", "WakelockPlusApi()V", 0);
    }
}
