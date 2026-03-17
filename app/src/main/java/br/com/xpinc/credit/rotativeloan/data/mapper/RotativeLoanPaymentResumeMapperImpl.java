package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002¢\u0006\u0004\b\u0007\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DetailResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$Detail;", "ColorUtils", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DataListResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentResumeMapperImpl implements RotativeLoanPaymentResumeMapper {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public RotativeLoanPaymentResumeMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentResumeMapper
    public final RotativeLoanPaymentResumeModel ColorUtilsCompanion(RotativeLoanPaymentResumeResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel = new RotativeLoanPaymentResumeModel(p0.getNavigationTitle(), p0.getTitle(), ColorUtils(p0.getDetails()), p0.getButtonTitle());
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanPaymentResumeModel;
        }
        throw null;
    }

    private static List<RotativeLoanPaymentResumeModel.Detail> ColorUtils(List<RotativeLoanPaymentResumeResponse.DetailResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanPaymentResumeResponse.DetailResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            RotativeLoanPaymentResumeResponse.DetailResponse detailResponse = (RotativeLoanPaymentResumeResponse.DetailResponse) it.next();
            arrayList.add(new RotativeLoanPaymentResumeModel.Detail(detailResponse.getTitle(), ColorUtilsCompanion(detailResponse.getDataList())));
            i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
        }
    }

    private static List<RotativeLoanPaymentResumeModel.DataList> ColorUtilsCompanion(List<RotativeLoanPaymentResumeResponse.DataListResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanPaymentResumeResponse.DataListResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                return arrayList;
            }
            Object next = it.next();
            if (i2 < 0) {
                int i3 = IsEnabledMessageCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CollectionsKt.throwIndexOverflow();
                int i5 = FlutterError + 99;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 2 / 5;
                }
            }
            RotativeLoanPaymentResumeResponse.DataListResponse dataListResponse = (RotativeLoanPaymentResumeResponse.DataListResponse) next;
            String label = dataListResponse.getLabel();
            String value = dataListResponse.getValue();
            String explain = dataListResponse.getExplain();
            if (i2 == CollectionsKt.getLastIndex(p0)) {
                z = false;
            }
            arrayList.add(new RotativeLoanPaymentResumeModel.DataList(label, value, explain, z));
            i2++;
            int i7 = IsEnabledMessageCompanion + 97;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
    }
}
