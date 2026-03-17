package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementFragment$startListeners$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        DigitalAccountAdvertisementFragment.FlutterError((DigitalAccountAdvertisementFragment) this.receiver, str);
        int i4 = ColorUtils + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(str);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountAdvertisementFragment$startListeners$4(Object obj) {
        super(1, obj, DigitalAccountAdvertisementFragment.class, "onNavigateByDeeplink", "onNavigateByDeeplink(Ljava/lang/String;)V", 0);
    }
}
