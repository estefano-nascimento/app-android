package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationTermsResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationTermsModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$TermResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsMapperImpl implements RotativeLoanActivationTermsMapper {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public RotativeLoanActivationTermsMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationTermsMapper
    public final RotativeLoanActivationTermsModel IsEnabledMessage(RotativeLoanActivationTermsResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel = new RotativeLoanActivationTermsModel(p0.getTitle(), p0.getSubtitle(), p0.getDescription(), p0.getBenefits(), IsEnabledMessageCompanion(p0.getTerms()), ColorUtils(p0.getInfo()), p0.getButtonTitle());
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 24 / 0;
        }
        return rotativeLoanActivationTermsModel;
    }

    private static RotativeLoanActivationTermsModel.Info ColorUtils(RotativeLoanActivationTermsResponse.InfoResponse p0) {
        int i = 2 % 2;
        RotativeLoanActivationTermsModel.Info info = new RotativeLoanActivationTermsModel.Info(p0.getIcon(), p0.getTitle(), p0.getDescription());
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return info;
        }
        throw null;
    }

    private static List<RotativeLoanActivationTermsModel.Term> IsEnabledMessageCompanion(List<RotativeLoanActivationTermsResponse.TermResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanActivationTermsResponse.TermResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RotativeLoanActivationTermsResponse.TermResponse termResponse : list) {
            arrayList.add(new RotativeLoanActivationTermsModel.Term(termResponse.getLabel(), termResponse.getHtml()));
            int i2 = IsEnabledMessageCompanion + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        return arrayList;
    }
}
