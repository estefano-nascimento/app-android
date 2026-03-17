package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.data.repository;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transfer.service.commons.strategy.IAvailableBalanceToTransferRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import io.reactivex.Completable;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0012\u0004\u0012\u00020\u00060\u00052\u00020\u0007B5\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00120\u000eH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0011J\"\u0010\u0010\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0017J$\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00120\u000e2\u0006\u0010\b\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/InputTransferenceValueStepRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/IInputTransferenceValueStepRepository;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IAvailableBalanceToTransferRequestStrategy;", "p0", "p1", "p2", "p3", "<init>", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;Lbr/com/xpinc/finance/transfer/service/commons/strategy/IAvailableBalanceToTransferRequestStrategy;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "IsEnabledMessageCompanion", "", "", "Lio/reactivex/Completable;", "(DLjava/lang/String;)Lio/reactivex/Completable;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceValueStepRepository implements IInputTransferenceValueStepRepository, IHasDuplicityRequestStrategy, IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>, IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>, IAvailableBalanceToTransferRequestStrategy {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final /* synthetic */ IValidateDateRequestStrategy<DigitalAccountValidationDateResponse> ColorUtils;
    private final /* synthetic */ IHasDuplicityRequestStrategy ColorUtilsCompanion;
    private final /* synthetic */ IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse> FlutterError;
    private final /* synthetic */ IAvailableBalanceToTransferRequestStrategy IsEnabledMessage;

    @Inject
    public InputTransferenceValueStepRepository(IHasDuplicityRequestStrategy iHasDuplicityRequestStrategy, IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse> iWithdrawalContextRequestStrategy, IValidateDateRequestStrategy<DigitalAccountValidationDateResponse> iValidateDateRequestStrategy, IAvailableBalanceToTransferRequestStrategy iAvailableBalanceToTransferRequestStrategy) {
        Intrinsics.checkNotNullParameter(iHasDuplicityRequestStrategy, "");
        Intrinsics.checkNotNullParameter(iWithdrawalContextRequestStrategy, "");
        Intrinsics.checkNotNullParameter(iValidateDateRequestStrategy, "");
        Intrinsics.checkNotNullParameter(iAvailableBalanceToTransferRequestStrategy, "");
        this.ColorUtilsCompanion = iHasDuplicityRequestStrategy;
        this.FlutterError = iWithdrawalContextRequestStrategy;
        this.ColorUtils = iValidateDateRequestStrategy;
        this.IsEnabledMessage = iAvailableBalanceToTransferRequestStrategy;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy
    public final Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> singleColorUtils = this.ColorUtils.ColorUtils(p0);
        int i4 = Messages_gKt + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy
    public final Completable FlutterError(double p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Completable completableFlutterError = this.ColorUtilsCompanion.FlutterError(p0, p1);
        int i4 = IsEnabledMessageCompanion + 19;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return completableFlutterError;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy
    public final Single<XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IAvailableBalanceToTransferRequestStrategy
    public final Single<AccountBalance> FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IAvailableBalanceToTransferRequestStrategy iAvailableBalanceToTransferRequestStrategy = this.IsEnabledMessage;
        if (i3 == 0) {
            return iAvailableBalanceToTransferRequestStrategy.FlutterError();
        }
        iAvailableBalanceToTransferRequestStrategy.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
