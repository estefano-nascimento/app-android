package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AssistanceFactory_Factory implements Factory<AssistanceFactory> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<SelectedFlavor> ColorUtils;
    private final Provider<Resources> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AssistanceFactory assistanceFactoryIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return assistanceFactoryIsEnabledMessage;
    }

    private AssistanceFactory_Factory(Provider<Resources> provider, Provider<SelectedFlavor> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private AssistanceFactory IsEnabledMessage() {
        int i = 2 % 2;
        AssistanceFactory assistanceFactory = new AssistanceFactory(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return assistanceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AssistanceFactory_Factory ColorUtils(Provider<Resources> provider, Provider<SelectedFlavor> provider2) {
        int i = 2 % 2;
        AssistanceFactory_Factory assistanceFactory_Factory = new AssistanceFactory_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
        return assistanceFactory_Factory;
    }
}
