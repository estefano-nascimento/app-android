package br.com.xpinc.mobile.commons.network.wrapper;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.network.data.NetworkRemoteConfig;
import br.com.xpinc.mobile.commons.network.ssl.CommonsSslPinning;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import java.util.Set;
import javax.inject.Provider;
import okhttp3.Interceptor;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkWrapperImpl_Factory implements Factory<CommonsNetworkWrapperImpl> {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final Provider<Set<Interceptor>> ColorUtilsCompanion;
    private final Provider<CommonsSslPinning> FlutterError;
    private final Provider<NetworkRemoteConfig> IsEnabledMessage;
    private final Provider<Moshi> IsEnabledMessageCompanion;
    private final Provider<Converter.Factory> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CommonsNetworkWrapperImpl commonsNetworkWrapperImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessage + 79;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return commonsNetworkWrapperImplIsEnabledMessage;
        }
        throw null;
    }

    private CommonsNetworkWrapperImpl_Factory(Provider<NetworkRemoteConfig> provider, Provider<Set<Interceptor>> provider2, Provider<SelectedEnvironment> provider3, Provider<Moshi> provider4, Provider<Converter.Factory> provider5, Provider<CommonsSslPinning> provider6) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.WakelockPlusApiCompanion = provider5;
        this.FlutterError = provider6;
    }

    private CommonsNetworkWrapperImpl IsEnabledMessage() {
        int i = 2 % 2;
        CommonsNetworkWrapperImpl commonsNetworkWrapperImpl = new CommonsNetworkWrapperImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 33 / 0;
        }
        return commonsNetworkWrapperImpl;
    }

    public static CommonsNetworkWrapperImpl_Factory IsEnabledMessageCompanion(Provider<NetworkRemoteConfig> provider, Provider<Set<Interceptor>> provider2, Provider<SelectedEnvironment> provider3, Provider<Moshi> provider4, Provider<Converter.Factory> provider5, Provider<CommonsSslPinning> provider6) {
        int i = 2 % 2;
        CommonsNetworkWrapperImpl_Factory commonsNetworkWrapperImpl_Factory = new CommonsNetworkWrapperImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = Messages_gKt + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return commonsNetworkWrapperImpl_Factory;
    }
}
