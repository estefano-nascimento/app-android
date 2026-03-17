package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideIsBetaUserFlagFactory implements Factory<Boolean> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CustomerCache> ColorUtils;
    private final AcquisitionFlowModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return boolFlutterError;
    }

    private Boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(FlutterError(this.IsEnabledMessageCompanion, this.ColorUtils.get()));
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return boolValueOf;
    }

    private static boolean FlutterError(AcquisitionFlowModule.Companion companion, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = BinarySearchSeeker.ColorUtils();
        boolean zBooleanValue = ((Boolean) AcquisitionFlowModule.Companion.ColorUtils(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -465848780, new Object[]{companion, customerCache}, iColorUtils, 465848780, BinarySearchSeeker.ColorUtils())).booleanValue();
        int i4 = IsEnabledMessage + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }
}
