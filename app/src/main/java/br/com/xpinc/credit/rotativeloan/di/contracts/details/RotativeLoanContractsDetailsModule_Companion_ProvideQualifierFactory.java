package br.com.xpinc.credit.rotativeloan.di.contracts.details;

import br.com.xpinc.credit.rotativeloan.di.contracts.details.RotativeLoanContractsDetailsModule;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class RotativeLoanContractsDetailsModule_Companion_ProvideQualifierFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final RotativeLoanContractsDetailsModule.Companion ColorUtils;
    private final Provider<RotativeLoanContractsDetailsActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtilsCompanion;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtils, this.IsEnabledMessage.get());
            throw null;
        }
        String strColorUtils = ColorUtils(this.ColorUtils, this.IsEnabledMessage.get());
        int i3 = FlutterError + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    private static String ColorUtils(RotativeLoanContractsDetailsModule.Companion companion, RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(rotativeLoanContractsDetailsActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        int i5 = FlutterError + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
