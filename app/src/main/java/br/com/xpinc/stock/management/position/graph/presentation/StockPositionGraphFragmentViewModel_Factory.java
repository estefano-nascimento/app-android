package br.com.xpinc.stock.management.position.graph.presentation;

import android.content.res.Resources;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractor;
import dagger.internal.Factory;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionGraphFragmentViewModel_Factory implements Factory<StockPositionGraphFragmentViewModel> {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    private final Provider<Resources> ColorUtilsCompanion;
    private final Provider<StockPositionGraphInteractor> FlutterError;
    private final Provider<CrashReporter> IsEnabledMessage;
    private final Provider<PublishSubject<Boolean>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionGraphFragmentViewModel_Factory(Provider<StockPositionGraphInteractor> provider, Provider<PublishSubject<Boolean>> provider2, Provider<CrashReporter> provider3, Provider<Resources> provider4) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private StockPositionGraphFragmentViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = new StockPositionGraphFragmentViewModel(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionGraphFragmentViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockPositionGraphFragmentViewModel_Factory ColorUtilsCompanion(Provider<StockPositionGraphInteractor> provider, Provider<PublishSubject<Boolean>> provider2, Provider<CrashReporter> provider3, Provider<Resources> provider4) {
        int i = 2 % 2;
        StockPositionGraphFragmentViewModel_Factory stockPositionGraphFragmentViewModel_Factory = new StockPositionGraphFragmentViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = Messages_gKt + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionGraphFragmentViewModel_Factory;
    }
}
