package br.com.xpinc.commons.di;

import android.app.Application;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class MonitorModule_ProvidesKeyFactory implements Factory<Boolean> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final MonitorModule IsEnabledMessage;
    private final Provider<Application> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }

    private MonitorModule_ProvidesKeyFactory(MonitorModule monitorModule, Provider<Application> provider) {
        this.IsEnabledMessage = monitorModule;
        this.IsEnabledMessageCompanion = provider;
    }

    private Boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Boolean.valueOf(FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get()));
            obj.hashCode();
            throw null;
        }
        Boolean boolValueOf = Boolean.valueOf(FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get()));
        int i3 = ColorUtilsCompanion + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return boolValueOf;
        }
        obj.hashCode();
        throw null;
    }

    public static MonitorModule_ProvidesKeyFactory ColorUtilsCompanion(MonitorModule monitorModule, Provider<Application> provider) {
        int i = 2 % 2;
        MonitorModule_ProvidesKeyFactory monitorModule_ProvidesKeyFactory = new MonitorModule_ProvidesKeyFactory(monitorModule, provider);
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return monitorModule_ProvidesKeyFactory;
    }

    private static boolean FlutterError(MonitorModule monitorModule, Application application) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = monitorModule.ColorUtils(application);
        int i4 = ColorUtils + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return zColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
