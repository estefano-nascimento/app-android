package br.com.xpinc.finance.activation.termsandcondition.domain;

import br.com.xpinc.finance.activation.termsandcondition.domain.model.DigitalAccountActivationAuthType;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002H&¢\u0006\u0004\b\u0010\u0010\u0006J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0005\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/IDigitalAccountTermsAndConditionsInteractor;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Z)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;", "IsEnabledMessageCompanion", "(Ljava/lang/Boolean;)Lio/reactivex/Single;", "p1", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountTermsAndConditionsInteractor {
    TermAction ColorUtils(String p0);

    Completable ColorUtilsCompanion(boolean p0);

    Completable FlutterError(String p0, String p1);

    Single<List<TermAndCondition>> IsEnabledMessage();

    Single<Boolean> IsEnabledMessage(Boolean p0);

    Single<TermAndConditionContent> IsEnabledMessage(String p0);

    Single<DigitalAccountActivationAuthType> IsEnabledMessageCompanion();
}
