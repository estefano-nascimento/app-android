package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountActivationResultVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVO;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u000e\u001a\u00020\u0010H&¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/IDigitalAccountTermsAndConditionsUIModel;", "", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVO;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "", "p1", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "p2", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;Ljava/lang/String;Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "()Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;", "FlutterError", "(Z)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountTermsAndConditionsUIModel {
    TermActionVO ColorUtils(TermAndConditionContent p0, String p1, TermAction p2);

    SomaAlertVO.SomaAlertResVO ColorUtils();

    List<TermAndConditionListElementVO> ColorUtilsCompanion(List<TermAndCondition> p0);

    DigitalAccountActivationResultVO FlutterError(boolean p0);
}
