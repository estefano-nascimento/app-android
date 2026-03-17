package br.com.xpinc.finance.digitalaccount.home.data.datasource;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountShortcutDataSource_Factory implements Factory<DigitalAccountShortcutDataSource> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Resources> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountShortcutDataSource digitalAccountShortcutDataSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountShortcutDataSourceIsEnabledMessageCompanion;
    }

    private DigitalAccountShortcutDataSource_Factory(Provider<Resources> provider, Provider<String> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private DigitalAccountShortcutDataSource IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountShortcutDataSource digitalAccountShortcutDataSource = new DigitalAccountShortcutDataSource(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountShortcutDataSource;
        }
        throw null;
    }

    public static DigitalAccountShortcutDataSource_Factory ColorUtils(Provider<Resources> provider, Provider<String> provider2) {
        int i = 2 % 2;
        DigitalAccountShortcutDataSource_Factory digitalAccountShortcutDataSource_Factory = new DigitalAccountShortcutDataSource_Factory(provider, provider2);
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountShortcutDataSource_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
