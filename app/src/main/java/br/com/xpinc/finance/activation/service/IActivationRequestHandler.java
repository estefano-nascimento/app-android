package br.com.xpinc.finance.activation.service;

import br.com.xpinc.finance.activation.service.model.ActivationRequestWithAntiFraud;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithBiometry;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithOtp;
import br.com.xpinc.finance.activation.service.model.ActivationResponse;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponse;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\t\u0010\u0005J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0007\u0010\u000eJ#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00022\u0006\u0010\u000b\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\t\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0012H&¢\u0006\u0004\b\t\u0010\u0014J\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\f0\u0002H&¢\u0006\u0004\b\u0010\u0010\u0005J\u001b\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\f0\u0002H&¢\u0006\u0004\b\u0017\u0010\u0005J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\u0006\u0010\u000b\u001a\u00020\u0018H&¢\u0006\u0004\b\u0017\u0010\u001aJ\u0017\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0018H&¢\u0006\u0004\b\u0004\u0010\u001b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/DigitalAccountWaitListResponse;", "ColorUtilsCompanion", "", "IsEnabledMessage", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;", "p0", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/activation/service/model/ActivationResponse;", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;", "FlutterError", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/service/model/BankAccountStatusResponse;", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "ColorUtils", "", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "(Ljava/lang/String;)Lio/reactivex/Single;", "(Ljava/lang/String;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IActivationRequestHandler {
    Single<XPDigitalAccountBody<BankActivationTermResponse>> ColorUtils();

    Single<TermAndConditionContentResponse> ColorUtils(String p0);

    Single<DigitalAccountWaitListResponse> ColorUtilsCompanion();

    Single<XPDigitalAccountBody<ActivationResponse>> ColorUtilsCompanion(ActivationRequestWithBiometry p0);

    Single<XPDigitalAccountBody<BankAccountStatusResponse>> FlutterError();

    Single<XPDigitalAccountBody<ActivationResponse>> FlutterError(ActivationRequestWithOtp p0);

    Completable IsEnabledMessage(ActivationRequestWithAntiFraud p0);

    Single<Boolean> IsEnabledMessage();

    Completable IsEnabledMessageCompanion(String p0);

    Single<BannerResponse> IsEnabledMessageCompanion();
}
