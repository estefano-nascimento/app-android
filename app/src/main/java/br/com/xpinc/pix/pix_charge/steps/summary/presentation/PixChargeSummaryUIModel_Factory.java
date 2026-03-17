package br.com.xpinc.pix.pix_charge.steps.summary.presentation;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeSummaryUIModel_Factory implements Factory<PixChargeSummaryUIModel> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<GenerateQrCodeRequest> ColorUtils;
    private final Provider<Resources> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeSummaryUIModel pixChargeSummaryUIModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pixChargeSummaryUIModelColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixChargeSummaryUIModel_Factory(Provider<Resources> provider, Provider<GenerateQrCodeRequest> provider2, Provider<CustomerCache> provider3) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private PixChargeSummaryUIModel ColorUtilsCompanion() {
        int i = 2 % 2;
        PixChargeSummaryUIModel pixChargeSummaryUIModel = new PixChargeSummaryUIModel(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeSummaryUIModel;
    }

    public static PixChargeSummaryUIModel_Factory ColorUtilsCompanion(Provider<Resources> provider, Provider<GenerateQrCodeRequest> provider2, Provider<CustomerCache> provider3) {
        int i = 2 % 2;
        PixChargeSummaryUIModel_Factory pixChargeSummaryUIModel_Factory = new PixChargeSummaryUIModel_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeSummaryUIModel_Factory;
    }
}
