package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementFragment$startListeners$2 extends FunctionReferenceImpl implements Function1<ScreenState, Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void FlutterError(ScreenState screenState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(screenState, "");
        DigitalAccountAdvertisementFragment.ColorUtilsCompanion(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 167053208, new Object[]{(DigitalAccountAdvertisementFragment) this.receiver, screenState}, -167053203, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
        int i4 = ColorUtilsCompanion + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(ScreenState screenState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(screenState);
        if (i3 != 0) {
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    DigitalAccountAdvertisementFragment$startListeners$2(Object obj) {
        super(1, obj, DigitalAccountAdvertisementFragment.class, "FlutterError", "FlutterError(Lbr/com/xpinc/financecomponenents/ScreenState;)V", 0);
    }
}
