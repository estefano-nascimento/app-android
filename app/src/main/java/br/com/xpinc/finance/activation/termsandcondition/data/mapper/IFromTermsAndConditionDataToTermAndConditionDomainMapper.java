package br.com.xpinc.finance.activation.termsandcondition.data.mapper;

import br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/IFromTermsAndConditionDataToTermAndConditionDomainMapper;", "", "", "Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermAndConditionResponse;", "p0", "", "p1", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "ColorUtilsCompanion", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IFromTermsAndConditionDataToTermAndConditionDomainMapper {
    List<TermAndCondition> ColorUtilsCompanion(List<TermAndConditionResponse> p0, String p1);
}
