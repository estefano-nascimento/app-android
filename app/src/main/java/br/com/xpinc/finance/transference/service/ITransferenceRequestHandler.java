package br.com.xpinc.finance.transference.service;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse;
import br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.finance.transference.service.model.From;
import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ1\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00062\u0006\u0010\u0003\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\fH&¢\u0006\u0004\b\t\u0010\u000fJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\u0006H&¢\u0006\u0004\b\u0014\u0010\u0012J#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r0\u00062\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0016J#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\r0\u00062\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\u0016J)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\u0006\u0010\u0003\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u001fJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010!J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020#0\u00062\u0006\u0010\u0003\u001a\u00020\"H&¢\u0006\u0004\b\t\u0010$J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020#0\u00062\u0006\u0010\u0003\u001a\u00020\"H&¢\u0006\u0004\b\u0014\u0010$J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\t\u0010\u0012J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020%0\u0006H&¢\u0006\u0004\b\u001c\u0010\u0012J#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\r0\u00062\u0006\u0010\u0003\u001a\u00020&H&¢\u0006\u0004\b\u001c\u0010("}, d2 = {"Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "", "", "p0", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "ColorUtilsCompanion", "(ILjava/lang/String;)Lio/reactivex/Single;", "", "", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/CancelWithdrawalResponse;", "(JLjava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalContextResponse;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/BusinessDayValidationResponse;", "", "Lbr/com/xpinc/finance/transference/service/model/From;", "p2", "Lio/reactivex/Completable;", "FlutterError", "(DLjava/lang/String;Lbr/com/xpinc/finance/transference/service/model/From;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "(DLjava/lang/String;I)Lio/reactivex/Single;", "IsEnabledMessage", "(DI)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceRequestHandler {
    Single<XPDigitalAccountBody<WithdrawalContextResponse>> ColorUtils();

    Single<DigitalAccountLimitResponse> ColorUtils(double p0, String p1, int p2);

    Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> ColorUtils(String p0);

    Single<AccountDetailsResponse> ColorUtilsCompanion();

    Single<XPDigitalAccountResponse<AccountDetailsResponse>> ColorUtilsCompanion(int p0, String p1);

    Single<XPDigitalAccountBody<CancelWithdrawalResponse>> ColorUtilsCompanion(long p0, List<String> p1);

    Single<TransferenceUsingAgencyAndAccountV2Response> ColorUtilsCompanion(TransferenceUsingAgencyAndAccountV2Request p0);

    Single<XPDigitalAccountBody<BusinessDayValidationResponse>> ColorUtilsCompanion(String p0);

    Completable FlutterError(double p0, String p1, From p2);

    Single<TEDBanksResponse> FlutterError();

    Single<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>> FlutterError(TransferenceToOtherXPAccountRequest p0);

    Single<DigitalAccountLimitResponse> IsEnabledMessage(double p0, int p1);

    Single<XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>> IsEnabledMessageCompanion();

    Single<TransferenceUsingAgencyAndAccountV2Response> IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountV2Request p0);
}
