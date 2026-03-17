package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import br.com.xpinc.mobile.commons.mvp.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$8 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ShowSections, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(DigitalAccountHomeState.ShowSections showSections) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(showSections, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, showSections}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -707435588, 707435592);
        } else {
            Intrinsics.checkNotNullParameter(showSections, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, showSections}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -707435588, 707435592);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ShowSections showSections) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(showSections);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountHomeFragment$initStateListener$1$8(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "onSectionsState", "onSectionsState(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowSections;)V", 0);
    }
}
