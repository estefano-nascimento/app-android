package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GetWidgetBoundsUseCase_Factory implements Factory<GetWidgetBoundsUseCase> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<WidgetsCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        GetWidgetBoundsUseCase getWidgetBoundsUseCaseColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return getWidgetBoundsUseCaseColorUtilsCompanion;
    }

    private GetWidgetBoundsUseCase ColorUtilsCompanion() {
        int i = 2 % 2;
        GetWidgetBoundsUseCase getWidgetBoundsUseCase = new GetWidgetBoundsUseCase(this.FlutterError.get());
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return getWidgetBoundsUseCase;
        }
        throw null;
    }
}
