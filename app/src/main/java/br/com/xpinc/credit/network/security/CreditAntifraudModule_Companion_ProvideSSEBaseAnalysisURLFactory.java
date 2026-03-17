package br.com.xpinc.credit.network.security;

import br.com.xpinc.credit.network.security.CreditAntifraudModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final CreditAntifraudModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        String strColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 73 / 0;
        }
        return strColorUtils;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private static String IsEnabledMessageCompanion(CreditAntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        String str = (String) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
