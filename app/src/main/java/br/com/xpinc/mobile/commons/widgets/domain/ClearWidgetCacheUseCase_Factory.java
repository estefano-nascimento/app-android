package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ClearWidgetCacheUseCase_Factory implements Factory<ClearWidgetCacheUseCase> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<WidgetsCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClearWidgetCacheUseCase clearWidgetCacheUseCaseFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return clearWidgetCacheUseCaseFlutterError;
    }

    private ClearWidgetCacheUseCase FlutterError() {
        int i = 2 % 2;
        ClearWidgetCacheUseCase clearWidgetCacheUseCase = new ClearWidgetCacheUseCase(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
        return clearWidgetCacheUseCase;
    }
}
