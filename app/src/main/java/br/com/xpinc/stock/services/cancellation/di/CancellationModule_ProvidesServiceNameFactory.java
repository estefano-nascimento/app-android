package br.com.xpinc.stock.services.cancellation.di;

import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationModule_ProvidesServiceNameFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<CancellationActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private CancellationModule_ProvidesServiceNameFactory(Provider<CancellationActivity> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return strIsEnabledMessage;
    }

    public static CancellationModule_ProvidesServiceNameFactory ColorUtils(Provider<CancellationActivity> provider) {
        int i = 2 % 2;
        CancellationModule_ProvidesServiceNameFactory cancellationModule_ProvidesServiceNameFactory = new CancellationModule_ProvidesServiceNameFactory(provider);
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return cancellationModule_ProvidesServiceNameFactory;
    }

    private static String IsEnabledMessage(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(CancellationModule.IsEnabledMessageCompanion(cancellationActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
