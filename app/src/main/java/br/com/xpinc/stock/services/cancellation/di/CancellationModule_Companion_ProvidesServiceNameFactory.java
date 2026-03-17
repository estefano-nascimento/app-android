package br.com.xpinc.stock.services.cancellation.di;

import br.com.xpinc.stock.services.cancellation.di.CancellationModule;
import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CancellationModule_Companion_ProvidesServiceNameFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final CancellationModule.Companion ColorUtils;
    private final Provider<CancellationActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        String strFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return strFlutterError;
        }
        throw null;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static String IsEnabledMessageCompanion(CancellationModule.Companion companion, CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(cancellationActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return str;
    }
}
