package br.com.xpinc.widgets.core.di;

import br.com.xpinc.widgets.core.data.WidgetService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WidgetModule_ProvideServiceFactory implements Factory<WidgetService> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private WidgetService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.ColorUtilsCompanion.get());
            throw null;
        }
        WidgetService widgetServiceColorUtils = ColorUtils(this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return widgetServiceColorUtils;
    }

    private static WidgetService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WidgetService widgetService = (WidgetService) Preconditions.IsEnabledMessage(WidgetModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
        return widgetService;
    }
}
