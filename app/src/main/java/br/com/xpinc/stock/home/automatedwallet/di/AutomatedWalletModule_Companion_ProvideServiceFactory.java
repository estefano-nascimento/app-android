package br.com.xpinc.stock.home.automatedwallet.di;

import br.com.xpinc.stock.home.automatedwallet.data.AutomatedWalletService;
import br.com.xpinc.stock.home.automatedwallet.di.AutomatedWalletModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class AutomatedWalletModule_Companion_ProvideServiceFactory implements Factory<AutomatedWalletService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final AutomatedWalletModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletService automatedWalletServiceFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return automatedWalletServiceFlutterError;
    }

    private AutomatedWalletService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletService automatedWalletServiceColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessage.get());
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return automatedWalletServiceColorUtils;
    }

    private static AutomatedWalletService ColorUtils(AutomatedWalletModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletService automatedWalletService = (AutomatedWalletService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return automatedWalletService;
    }
}
