package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.data;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transfer.service.commons.strategy.ICheckLimitStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import io.reactivex.Completable;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0012\u0004\u0012\u00020\u00060\u00052\u00020\u0007B5\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\b\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00170\u0010H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0018J\"\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u0014H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u00102\u0006\u0010\b\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/InputTransferenceValueRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/IInputTransferenceValueRepository;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/ICheckLimitStrategy;", "p0", "p1", "p2", "p3", "<init>", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;Lbr/com/xpinc/finance/transfer/service/commons/strategy/ICheckLimitStrategy;)V", "", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "IsEnabledMessageCompanion", "(DI)Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(DLjava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "FlutterError", "(DLjava/lang/String;)Lio/reactivex/Completable;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceValueRepository implements IInputTransferenceValueRepository, IHasDuplicityRequestStrategy, IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>, IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>, ICheckLimitStrategy {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private final /* synthetic */ IHasDuplicityRequestStrategy ColorUtils;
    private final /* synthetic */ IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse> ColorUtilsCompanion;
    private final /* synthetic */ ICheckLimitStrategy FlutterError;
    private final /* synthetic */ IValidateDateRequestStrategy<DigitalAccountValidationDateResponse> IsEnabledMessageCompanion;

    @Inject
    public InputTransferenceValueRepository(IHasDuplicityRequestStrategy iHasDuplicityRequestStrategy, IValidateDateRequestStrategy<DigitalAccountValidationDateResponse> iValidateDateRequestStrategy, IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse> iWithdrawalContextRequestStrategy, ICheckLimitStrategy iCheckLimitStrategy) {
        Intrinsics.checkNotNullParameter(iHasDuplicityRequestStrategy, "");
        Intrinsics.checkNotNullParameter(iValidateDateRequestStrategy, "");
        Intrinsics.checkNotNullParameter(iWithdrawalContextRequestStrategy, "");
        Intrinsics.checkNotNullParameter(iCheckLimitStrategy, "");
        this.ColorUtils = iHasDuplicityRequestStrategy;
        this.IsEnabledMessageCompanion = iValidateDateRequestStrategy;
        this.ColorUtilsCompanion = iWithdrawalContextRequestStrategy;
        this.FlutterError = iCheckLimitStrategy;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy
    public final Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> ColorUtils(String p0) {
        Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> singleColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0);
            int i4 = 73 / 0;
        } else {
            singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0);
        }
        int i5 = ToggleMessage + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return singleColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy
    public final Completable FlutterError(double p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Completable completableFlutterError = this.ColorUtils.FlutterError(p0, p1);
        int i4 = ToggleMessage + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return completableFlutterError;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy
    public final Single<XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.ICheckLimitStrategy
    public final Single<DigitalAccountLimitResponse> ColorUtilsCompanion(double p0, String p1, int p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<DigitalAccountLimitResponse> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1, p2);
        int i4 = IsEnabledMessage + 101;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.ICheckLimitStrategy
    public final Single<DigitalAccountLimitResponse> IsEnabledMessageCompanion(double p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.FlutterError.IsEnabledMessageCompanion(p0, p1);
            obj.hashCode();
            throw null;
        }
        Single<DigitalAccountLimitResponse> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0, p1);
        int i3 = ToggleMessage + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }
}
