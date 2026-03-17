package br.com.xpinc.widgets.core.di;

import br.com.xpinc.widgets.core.data.WidgetService;
import br.com.xpinc.widgets.core.di.WidgetModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WidgetModule_Companion_ProvideServiceFactory implements Factory<WidgetService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final WidgetModule.Companion ColorUtils;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        WidgetService widgetServiceFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 77 / 0;
        }
        return widgetServiceFlutterError;
    }

    private WidgetService FlutterError() {
        WidgetService widgetServiceColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            widgetServiceColorUtils = ColorUtils(this.ColorUtils, this.FlutterError.get());
            int i3 = 11 / 0;
        } else {
            widgetServiceColorUtils = ColorUtils(this.ColorUtils, this.FlutterError.get());
        }
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return widgetServiceColorUtils;
    }

    private static WidgetService ColorUtils(WidgetModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        WidgetService widgetService = (WidgetService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return widgetService;
        }
        throw null;
    }
}
