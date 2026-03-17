package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.mobile.commons.mvp.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$14 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, str}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1700285005, 1700285016);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, str}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1700285005, 1700285016);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(str);
        if (i3 == 0) {
            unit = Unit.INSTANCE;
            int i4 = 74 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = ColorUtils + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    DigitalAccountHomeFragment$initStateListener$1$14(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/String;)V", 0);
    }
}
