package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementViewModel$getDigitalAccountOfferBannerType$2 extends FunctionReferenceImpl implements Function1<DigitalAccountBanner, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(DigitalAccountBanner digitalAccountBanner) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountBanner, "");
        DigitalAccountAdvertisementViewModel.ColorUtilsCompanion((DigitalAccountAdvertisementViewModel) this.receiver, digitalAccountBanner);
        int i4 = FlutterError + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountBanner digitalAccountBanner) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(digitalAccountBanner);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountAdvertisementViewModel$getDigitalAccountOfferBannerType$2(Object obj) {
        super(1, obj, DigitalAccountAdvertisementViewModel.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;)V", 0);
    }
}
