package br.com.xpinc.finance.activation.termsandcondition.data.mapper;

import br.com.xpinc.finance.activation.termsandcondition.data.model.TermAndConditionResponse;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/FromTermsAndConditionDataToTermAndConditionDomainMapper;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/mapper/IFromTermsAndConditionDataToTermAndConditionDomainMapper;", "<init>", "()V", "", "Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermAndConditionResponse;", "p0", "", "p1", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "ColorUtilsCompanion", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FromTermsAndConditionDataToTermAndConditionDomainMapper implements IFromTermsAndConditionDataToTermAndConditionDomainMapper {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public FromTermsAndConditionDataToTermAndConditionDomainMapper() {
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.mapper.IFromTermsAndConditionDataToTermAndConditionDomainMapper
    public final List<TermAndCondition> ColorUtilsCompanion(List<TermAndConditionResponse> p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        List<TermAndConditionResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (TermAndConditionResponse termAndConditionResponse : list) {
            arrayList.add(new TermAndCondition(termAndConditionResponse.id, termAndConditionResponse.title, termAndConditionResponse.subtitle, false, Intrinsics.areEqual(termAndConditionResponse.id, p1), 8, null));
        }
        ArrayList arrayList2 = arrayList;
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return arrayList2;
    }
}
