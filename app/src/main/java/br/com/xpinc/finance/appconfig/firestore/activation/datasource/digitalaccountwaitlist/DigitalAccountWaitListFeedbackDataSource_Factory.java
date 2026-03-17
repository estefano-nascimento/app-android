package br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountWaitListFeedbackDataSource_Factory implements Factory<DigitalAccountWaitListFeedbackDataSource> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<IFirestore> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        DigitalAccountWaitListFeedbackDataSource digitalAccountWaitListFeedbackDataSourceColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return digitalAccountWaitListFeedbackDataSourceColorUtils;
        }
        throw null;
    }

    private DigitalAccountWaitListFeedbackDataSource_Factory(Provider<IFirestore> provider, Provider<Resources> provider2) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
    }

    private DigitalAccountWaitListFeedbackDataSource ColorUtils() {
        int i = 2 % 2;
        DigitalAccountWaitListFeedbackDataSource digitalAccountWaitListFeedbackDataSource = new DigitalAccountWaitListFeedbackDataSource(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountWaitListFeedbackDataSource;
    }

    public static DigitalAccountWaitListFeedbackDataSource_Factory ColorUtilsCompanion(Provider<IFirestore> provider, Provider<Resources> provider2) {
        int i = 2 % 2;
        DigitalAccountWaitListFeedbackDataSource_Factory digitalAccountWaitListFeedbackDataSource_Factory = new DigitalAccountWaitListFeedbackDataSource_Factory(provider, provider2);
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return digitalAccountWaitListFeedbackDataSource_Factory;
    }
}
