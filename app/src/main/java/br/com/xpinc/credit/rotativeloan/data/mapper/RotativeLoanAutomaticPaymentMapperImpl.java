package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanAutomaticPaymentResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0007\u0010\u0014"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanAutomaticPaymentMapperImpl implements RotativeLoanAutomaticPaymentMapper {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public RotativeLoanAutomaticPaymentMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentMapper
    public final RotativeLoanAutomaticPaymentModel ColorUtils(RotativeLoanAutomaticPaymentResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = new RotativeLoanAutomaticPaymentModel(p0.getNavigationTitle(), p0.getTitle(), p0.getSubtitle(), ColorUtilsCompanion(p0.getToggle()), FlutterError(p0.getInfo()));
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanAutomaticPaymentModel;
        }
        throw null;
    }

    private static RotativeLoanAutomaticPaymentModel.Toggle ColorUtilsCompanion(RotativeLoanAutomaticPaymentResponse.ToggleResponse p0) {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentModel.Toggle toggle = new RotativeLoanAutomaticPaymentModel.Toggle(p0.getTitle(), p0.getSubtitle(), p0.isEnabled());
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toggle;
    }

    private static RotativeLoanAutomaticPaymentModel.Info FlutterError(RotativeLoanAutomaticPaymentResponse.InfoResponse p0) {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentModel.Info info = new RotativeLoanAutomaticPaymentModel.Info(p0.getTitle(), ColorUtils(p0.getItems()));
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return info;
        }
        throw null;
    }

    private static List<RotativeLoanAutomaticPaymentModel.Item> ColorUtils(List<RotativeLoanAutomaticPaymentResponse.ItemResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanAutomaticPaymentResponse.ItemResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RotativeLoanAutomaticPaymentResponse.ItemResponse itemResponse : list) {
            arrayList.add(new RotativeLoanAutomaticPaymentModel.Item(itemResponse.getIcon(), itemResponse.getDescription()));
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        return arrayList;
    }
}
