package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferReceiptVOMapper_Factory implements Factory<TransferReceiptVOMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IUsingXPAccountTransferenceBuilder> ColorUtilsCompanion;
    private final Provider<Resources> FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferReceiptVOMapper transferReceiptVOMapperColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return transferReceiptVOMapperColorUtils;
        }
        throw null;
    }

    private TransferReceiptVOMapper_Factory(Provider<Resources> provider, Provider<IUsingXPAccountTransferenceBuilder> provider2, Provider<String> provider3) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private TransferReceiptVOMapper ColorUtils() {
        int i = 2 % 2;
        TransferReceiptVOMapper transferReceiptVOMapper = new TransferReceiptVOMapper(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return transferReceiptVOMapper;
        }
        throw null;
    }

    public static TransferReceiptVOMapper_Factory IsEnabledMessageCompanion(Provider<Resources> provider, Provider<IUsingXPAccountTransferenceBuilder> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        TransferReceiptVOMapper_Factory transferReceiptVOMapper_Factory = new TransferReceiptVOMapper_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 39 / 0;
        }
        return transferReceiptVOMapper_Factory;
    }
}
