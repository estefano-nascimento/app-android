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
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$10 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ClipboardBanner, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(DigitalAccountHomeState.ClipboardBanner clipboardBanner) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(clipboardBanner, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, clipboardBanner}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1629510926, 1629510935);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(clipboardBanner, "");
        DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, clipboardBanner}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1629510926, 1629510935);
        int i3 = FlutterError + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ClipboardBanner clipboardBanner) {
        Unit unit;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(clipboardBanner);
        if (i3 != 0) {
            unit = Unit.INSTANCE;
            int i4 = 81 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = IsEnabledMessageCompanion + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    DigitalAccountHomeFragment$initStateListener$1$10(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;)V", 0);
    }
}
