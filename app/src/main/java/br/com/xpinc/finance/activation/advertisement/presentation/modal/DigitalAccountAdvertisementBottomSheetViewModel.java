package br.com.xpinc.finance.activation.advertisement.presentation.modal;

import br.com.xpinc.mobile.commons.base.BaseViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/IDigitalAccountAdvertisementBottomSheetAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/IDigitalAccountAdvertisementBottomSheetAnalytics;)V", "", "onCreate", "()V", "ColorUtils", "Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/IDigitalAccountAdvertisementBottomSheetAnalytics;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementBottomSheetViewModel extends BaseViewModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDigitalAccountAdvertisementBottomSheetAnalytics IsEnabledMessage;

    @Inject
    public DigitalAccountAdvertisementBottomSheetViewModel(IDigitalAccountAdvertisementBottomSheetAnalytics iDigitalAccountAdvertisementBottomSheetAnalytics) {
        Intrinsics.checkNotNullParameter(iDigitalAccountAdvertisementBottomSheetAnalytics, "");
        this.IsEnabledMessage = iDigitalAccountAdvertisementBottomSheetAnalytics;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.IsEnabledMessage.ColorUtils();
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
