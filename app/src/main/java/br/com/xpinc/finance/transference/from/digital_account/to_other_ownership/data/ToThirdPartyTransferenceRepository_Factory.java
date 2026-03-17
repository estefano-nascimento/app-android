package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.data;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToThirdPartyTransferenceRepository_Factory implements Factory<ToThirdPartyTransferenceRepository> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ITransferenceRequestHandler> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ToThirdPartyTransferenceRepository toThirdPartyTransferenceRepositoryFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 49 / 0;
        }
        return toThirdPartyTransferenceRepositoryFlutterError;
    }

    private ToThirdPartyTransferenceRepository_Factory(Provider<ITransferenceRequestHandler> provider) {
        this.FlutterError = provider;
    }

    private ToThirdPartyTransferenceRepository FlutterError() {
        int i = 2 % 2;
        ToThirdPartyTransferenceRepository toThirdPartyTransferenceRepository = new ToThirdPartyTransferenceRepository(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return toThirdPartyTransferenceRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ToThirdPartyTransferenceRepository_Factory ColorUtilsCompanion(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        ToThirdPartyTransferenceRepository_Factory toThirdPartyTransferenceRepository_Factory = new ToThirdPartyTransferenceRepository_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return toThirdPartyTransferenceRepository_Factory;
    }
}
