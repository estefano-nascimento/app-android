package br.com.xpinc.stock.services.cancellation.di;

import br.com.xpinc.stock.services.cancellation.di.CancellationModule;
import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CancellationModule_Companion_ProvidesServiceIdFactory implements Factory<Integer> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<CancellationActivity> ColorUtils;
    private final CancellationModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private Integer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(ColorUtilsCompanion(this.ColorUtilsCompanion, this.ColorUtils.get()));
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    private static int ColorUtilsCompanion(CancellationModule.Companion companion, CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = companion.FlutterError(cancellationActivity);
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return iFlutterError;
    }
}
