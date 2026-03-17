package br.com.xpinc.finance.activation.termsandcondition.data.repository;

import br.com.xpinc.finance.activation.service.model.ActivationResponse;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ3\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u0006H&¢\u0006\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "", "", "p0", "", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/activation/service/model/ActivationResponse;", "IsEnabledMessage", "(Ljava/lang/String;Z)Lio/reactivex/Single;", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "p2", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Z)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/BankAccountStatusResponse;", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountActivationRepository {
    Single<XPDigitalAccountBody<ActivationResponse>> ColorUtils(String p0, String p1, boolean p2);

    Completable ColorUtilsCompanion(String p0, String p1);

    Single<XPDigitalAccountBody<BankAccountStatusResponse>> ColorUtilsCompanion();

    Single<XPDigitalAccountBody<ActivationResponse>> IsEnabledMessage(String p0, boolean p1);
}
