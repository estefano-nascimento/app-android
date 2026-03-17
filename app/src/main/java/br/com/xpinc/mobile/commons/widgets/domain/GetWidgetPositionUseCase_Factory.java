package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GetWidgetPositionUseCase_Factory implements Factory<GetWidgetPositionUseCase> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<WidgetsCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        GetWidgetPositionUseCase getWidgetPositionUseCaseIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return getWidgetPositionUseCaseIsEnabledMessage;
    }

    private GetWidgetPositionUseCase IsEnabledMessage() {
        int i = 2 % 2;
        GetWidgetPositionUseCase getWidgetPositionUseCase = new GetWidgetPositionUseCase(this.FlutterError.get());
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return getWidgetPositionUseCase;
    }
}
