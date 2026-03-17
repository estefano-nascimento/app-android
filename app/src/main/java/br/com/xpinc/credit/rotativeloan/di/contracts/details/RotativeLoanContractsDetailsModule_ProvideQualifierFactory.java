package br.com.xpinc.credit.rotativeloan.di.contracts.details;

import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsDetailsModule_ProvideQualifierFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<RotativeLoanContractsDetailsActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 81;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 32 / 0;
        }
        return strColorUtilsCompanion;
    }

    private RotativeLoanContractsDetailsModule_ProvideQualifierFactory(Provider<RotativeLoanContractsDetailsActivity> provider) {
        this.ColorUtils = provider;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtils.get());
            throw null;
        }
        String strColorUtils = ColorUtils(this.ColorUtils.get());
        int i3 = FlutterError + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 88 / 0;
        }
        return strColorUtils;
    }

    public static RotativeLoanContractsDetailsModule_ProvideQualifierFactory ColorUtilsCompanion(Provider<RotativeLoanContractsDetailsActivity> provider) {
        int i = 2 % 2;
        RotativeLoanContractsDetailsModule_ProvideQualifierFactory rotativeLoanContractsDetailsModule_ProvideQualifierFactory = new RotativeLoanContractsDetailsModule_ProvideQualifierFactory(provider);
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsModule_ProvideQualifierFactory;
    }

    private static String ColorUtils(RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(RotativeLoanContractsDetailsModule.FlutterError(rotativeLoanContractsDetailsActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
