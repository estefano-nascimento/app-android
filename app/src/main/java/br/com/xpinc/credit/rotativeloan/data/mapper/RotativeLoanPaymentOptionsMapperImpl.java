package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentOptionsResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0013J#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00160\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u000f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentOptionsMapperImpl implements RotativeLoanPaymentOptionsMapper {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Inject
    public RotativeLoanPaymentOptionsMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentOptionsMapper
    public final RotativeLoanPaymentOptionsModel ColorUtilsCompanion(RotativeLoanPaymentOptionsResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel = new RotativeLoanPaymentOptionsModel(p0.getNavigationTitle(), IsEnabledMessage(p0.getResume()), FlutterError(p0.getPaymentOption()));
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentOptionsModel;
    }

    private static RotativeLoanPaymentOptionsModel.Resume IsEnabledMessage(RotativeLoanPaymentOptionsResponse.ResumeResponse p0) {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsModel.Resume resume = new RotativeLoanPaymentOptionsModel.Resume(p0.getTitle(), p0.getValue(), FlutterError(p0.getDetail()));
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return resume;
        }
        throw null;
    }

    private static RotativeLoanPaymentOptionsModel.Detail FlutterError(RotativeLoanPaymentOptionsResponse.DetailResponse p0) {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsModel.Detail detail = new RotativeLoanPaymentOptionsModel.Detail(p0.getLabel(), p0.getValue());
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return detail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanPaymentOptionsModel.PaymentOption FlutterError(RotativeLoanPaymentOptionsResponse.PaymentOptionResponse p0) {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsModel.PaymentOption paymentOption = new RotativeLoanPaymentOptionsModel.PaymentOption(p0.getTitle(), FlutterError(p0.getItems()));
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 50 / 0;
        }
        return paymentOption;
    }

    private static List<RotativeLoanPaymentOptionsModel.PaymentOptionItem> FlutterError(List<RotativeLoanPaymentOptionsResponse.PaymentOptionItemResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanPaymentOptionsResponse.PaymentOptionItemResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RotativeLoanPaymentOptionsResponse.PaymentOptionItemResponse paymentOptionItemResponse : list) {
            arrayList.add(new RotativeLoanPaymentOptionsModel.PaymentOptionItem(paymentOptionItemResponse.getTitle(), paymentOptionItemResponse.getDescription(), paymentOptionItemResponse.getAction(), paymentOptionItemResponse.getIcon(), paymentOptionItemResponse.getAnalyticsItemId()));
        }
        ArrayList arrayList2 = arrayList;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList2;
    }
}
