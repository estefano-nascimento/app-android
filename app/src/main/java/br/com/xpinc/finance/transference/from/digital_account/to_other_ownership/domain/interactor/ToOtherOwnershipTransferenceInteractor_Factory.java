package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.data.IToThirdPartyTransferenceRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import dagger.internal.Factory;
import java.util.UUID;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToOtherOwnershipTransferenceInteractor_Factory implements Factory<ToOtherOwnershipTransferenceInteractor> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<IUsingXPAccountTransferenceBuilder> ColorUtils;
    private final Provider<IMapper<UsingAnXPAccount, TransferenceToOtherXPAccountRequest>> ColorUtilsCompanion;
    private final Provider<OtpProvider> FlutterError;
    private final Provider<IMapper<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO>> IsEnabledMessage;
    private final Provider<IToThirdPartyTransferenceRepository> IsEnabledMessageCompanion;
    private final Provider<UUID> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ToOtherOwnershipTransferenceInteractor toOtherOwnershipTransferenceInteractorColorUtils = ColorUtils();
        int i4 = ToggleMessage + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return toOtherOwnershipTransferenceInteractorColorUtils;
        }
        throw null;
    }

    private ToOtherOwnershipTransferenceInteractor_Factory(Provider<IToThirdPartyTransferenceRepository> provider, Provider<IUsingXPAccountTransferenceBuilder> provider2, Provider<OtpProvider> provider3, Provider<UUID> provider4, Provider<IMapper<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO>> provider5, Provider<IMapper<UsingAnXPAccount, TransferenceToOtherXPAccountRequest>> provider6) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.WakelockPlusApi = provider4;
        this.IsEnabledMessage = provider5;
        this.ColorUtilsCompanion = provider6;
    }

    private ToOtherOwnershipTransferenceInteractor ColorUtils() {
        int i = 2 % 2;
        ToOtherOwnershipTransferenceInteractor toOtherOwnershipTransferenceInteractor = new ToOtherOwnershipTransferenceInteractor(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toOtherOwnershipTransferenceInteractor;
    }

    public static ToOtherOwnershipTransferenceInteractor_Factory ColorUtilsCompanion(Provider<IToThirdPartyTransferenceRepository> provider, Provider<IUsingXPAccountTransferenceBuilder> provider2, Provider<OtpProvider> provider3, Provider<UUID> provider4, Provider<IMapper<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO>> provider5, Provider<IMapper<UsingAnXPAccount, TransferenceToOtherXPAccountRequest>> provider6) {
        int i = 2 % 2;
        ToOtherOwnershipTransferenceInteractor_Factory toOtherOwnershipTransferenceInteractor_Factory = new ToOtherOwnershipTransferenceInteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessageCompanion + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return toOtherOwnershipTransferenceInteractor_Factory;
    }
}
