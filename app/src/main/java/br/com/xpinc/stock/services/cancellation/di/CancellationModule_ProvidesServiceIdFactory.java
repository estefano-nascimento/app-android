package br.com.xpinc.stock.services.cancellation.di;

import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationModule_ProvidesServiceIdFactory implements Factory<Integer> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<CancellationActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private CancellationModule_ProvidesServiceIdFactory(Provider<CancellationActivity> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private Integer FlutterError() {
        Integer numValueOf;
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            numValueOf = Integer.valueOf(ColorUtilsCompanion(this.ColorUtilsCompanion.get()));
            int i3 = 57 / 0;
        } else {
            numValueOf = Integer.valueOf(ColorUtilsCompanion(this.ColorUtilsCompanion.get()));
        }
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    public static CancellationModule_ProvidesServiceIdFactory IsEnabledMessageCompanion(Provider<CancellationActivity> provider) {
        int i = 2 % 2;
        CancellationModule_ProvidesServiceIdFactory cancellationModule_ProvidesServiceIdFactory = new CancellationModule_ProvidesServiceIdFactory(provider);
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return cancellationModule_ProvidesServiceIdFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int ColorUtilsCompanion(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = CancellationModule.FlutterError(cancellationActivity);
        int i4 = ColorUtils + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iFlutterError;
    }
}
