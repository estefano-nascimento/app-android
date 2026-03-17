package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GetWidgetAnalyticsContextUseCase_Factory implements Factory<GetWidgetAnalyticsContextUseCase> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<WidgetsCache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        GetWidgetAnalyticsContextUseCase getWidgetAnalyticsContextUseCaseColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
        return getWidgetAnalyticsContextUseCaseColorUtilsCompanion;
    }

    private GetWidgetAnalyticsContextUseCase ColorUtilsCompanion() {
        int i = 2 % 2;
        GetWidgetAnalyticsContextUseCase getWidgetAnalyticsContextUseCase = new GetWidgetAnalyticsContextUseCase(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return getWidgetAnalyticsContextUseCase;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
