package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\u0005\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IDigitalActivationTermsAndConditionsUseCase;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "p0", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Z)Lio/reactivex/Completable;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "(Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalActivationTermsAndConditionsUseCase {
    Single<TermAndConditionContent> ColorUtils(String p0);

    Completable ColorUtilsCompanion();

    Completable ColorUtilsCompanion(boolean p0);

    TermAction IsEnabledMessageCompanion(String p0);

    Single<List<TermAndCondition>> IsEnabledMessageCompanion();
}
