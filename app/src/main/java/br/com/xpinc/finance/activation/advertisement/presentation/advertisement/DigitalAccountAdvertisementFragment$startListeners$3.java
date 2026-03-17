package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementFragment$startListeners$3 extends FunctionReferenceImpl implements Function1<NavDirection, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void ColorUtilsCompanion(NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(navDirection, "");
            DigitalAccountAdvertisementFragment.ColorUtils((DigitalAccountAdvertisementFragment) this.receiver, navDirection);
            int i3 = 88 / 0;
        } else {
            Intrinsics.checkNotNullParameter(navDirection, "");
            DigitalAccountAdvertisementFragment.ColorUtils((DigitalAccountAdvertisementFragment) this.receiver, navDirection);
        }
        int i4 = FlutterError + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(navDirection);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    DigitalAccountAdvertisementFragment$startListeners$3(Object obj) {
        super(1, obj, DigitalAccountAdvertisementFragment.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", 0);
    }
}
