package br.com.xpinc.finance.activation.termsandcondition.data.repository;

import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.model.TermsAndConditionsResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0002H&¢\u0006\u0004\b\u0012\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountTermsAndConditionsRepository;", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermsAndConditionsResponse;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "p0", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountTermsAndConditionsRepository {
    Single<XPDigitalAccountBody<BankActivationTermResponse>> ColorUtils();

    Single<Pair<TermsAndConditionsResponse, Boolean>> ColorUtilsCompanion();

    Single<TermAndConditionContentResponse> FlutterError(String p0);

    Completable IsEnabledMessageCompanion(String p0);
}
