package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00110\tH\u0002¢\u0006\u0004\b\u0013\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ContractResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Item;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomeMapperImpl implements RotativeLoanContractsHomeMapper {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public RotativeLoanContractsHomeMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsHomeMapper
    public final RotativeLoanContractsHomeModel FlutterError(RotativeLoanContractsHomeResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanContractsHomeModel rotativeLoanContractsHomeModel = new RotativeLoanContractsHomeModel(FlutterError(p0.getOpenContracts()), FlutterError(p0.getClosedContracts()));
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanContractsHomeModel;
        }
        throw null;
    }

    private static RotativeLoanContractsHomeModel.Button IsEnabledMessage(RotativeLoanContractsHomeResponse.ButtonResponse p0) {
        int i = 2 % 2;
        RotativeLoanContractsHomeModel.Button button = new RotativeLoanContractsHomeModel.Button(p0.getTitle(), p0.getAction(), p0.getAnalyticsItemId());
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return button;
    }

    private static List<RotativeLoanContractsHomeModel.Contract> FlutterError(List<RotativeLoanContractsHomeResponse.ContractResponse> p0) {
        RotativeLoanContractsHomeModel.Button buttonIsEnabledMessage;
        int i = 2 % 2;
        List<RotativeLoanContractsHomeResponse.ContractResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (!(!it.hasNext())) {
            int i2 = ColorUtils + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            RotativeLoanContractsHomeResponse.ContractResponse contractResponse = (RotativeLoanContractsHomeResponse.ContractResponse) it.next();
            String title = contractResponse.getTitle();
            String subtitle = contractResponse.getSubtitle();
            RotativeLoanContractsHomeModel.Button buttonIsEnabledMessage2 = IsEnabledMessage(contractResponse.getPrimaryButton());
            RotativeLoanContractsHomeResponse.ButtonResponse secondaryButton = contractResponse.getSecondaryButton();
            if (secondaryButton != null) {
                int i4 = IsEnabledMessage + 103;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                buttonIsEnabledMessage = IsEnabledMessage(secondaryButton);
            } else {
                buttonIsEnabledMessage = null;
            }
            arrayList.add(new RotativeLoanContractsHomeModel.Contract(title, subtitle, buttonIsEnabledMessage2, buttonIsEnabledMessage, ColorUtils(contractResponse.getItems())));
        }
        return arrayList;
    }

    private static List<RotativeLoanContractsHomeModel.Item> ColorUtils(List<RotativeLoanContractsHomeResponse.ItemResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanContractsHomeResponse.ItemResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = ColorUtils + 37;
        while (true) {
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            RotativeLoanContractsHomeResponse.ItemResponse itemResponse = (RotativeLoanContractsHomeResponse.ItemResponse) it.next();
            arrayList.add(new RotativeLoanContractsHomeModel.Item(itemResponse.getLabel(), itemResponse.getValue()));
            i2 = ColorUtils + 75;
        }
    }
}
