package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountSettingsDataSource_Factory implements Factory<DigitalAccountSettingsDataSource> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<IFirestore> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private DigitalAccountSettingsDataSource IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountSettingsDataSource digitalAccountSettingsDataSource = new DigitalAccountSettingsDataSource(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountSettingsDataSource;
        }
        throw null;
    }
}
