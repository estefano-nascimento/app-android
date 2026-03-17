package br.com.xpinc.global.quickaccess.presentation;

import br.com.xpinc.global.quickaccess.data.QuickAccessAnalytics;
import br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase;
import br.com.xpinc.mobile.commons.widgets.domain.ClearWidgetCacheUseCase;
import br.com.xpinc.mobile.commons.widgets.domain.GetWidgetBoundsUseCase;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class QuickAccessViewModel_Factory implements Factory<QuickAccessViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<QuickAccessAnalytics> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<GetQuickAccessUseCase> FlutterError;
    private final Provider<ClearWidgetCacheUseCase> IsEnabledMessage;
    private final Provider<GetWidgetBoundsUseCase> IsEnabledMessageCompanion;
    private final Provider<Scheduler> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessViewModel quickAccessViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessViewModelIsEnabledMessageCompanion;
    }

    private QuickAccessViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        QuickAccessViewModel quickAccessViewModel = new QuickAccessViewModel(this.ColorUtilsCompanion.get(), this.ToggleMessage.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 24 / 0;
        }
        return quickAccessViewModel;
    }
}
