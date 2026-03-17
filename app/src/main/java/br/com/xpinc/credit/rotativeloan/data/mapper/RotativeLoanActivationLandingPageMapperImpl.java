package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationLandingPageResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00190\rH\u0002¢\u0006\u0004\b\u0007\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0010\u0010\u001d"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ItemResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;", "FlutterError", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$MenuResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationLandingPageMapperImpl implements RotativeLoanActivationLandingPageMapper {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Inject
    public RotativeLoanActivationLandingPageMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationLandingPageMapper
    public final RotativeLoanActivationLandingPageModel ColorUtils(RotativeLoanActivationLandingPageResponse p0) {
        List<RotativeLoanActivationLandingPageModel.Menu> list;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String title = p0.getTitle();
        String helpCenter = p0.getHelpCenter();
        String subtitle = p0.getSubtitle();
        String description = p0.getDescription();
        RotativeLoanActivationLandingPageModel.Benefits benefitsColorUtilsCompanion = ColorUtilsCompanion(p0.getBenefits());
        RotativeLoanActivationLandingPageModel.FeeSaving feeSavingColorUtilsCompanion = ColorUtilsCompanion(p0.getFeeSaving());
        List<RotativeLoanActivationLandingPageResponse.MenuResponse> menu = p0.getMenu();
        if (menu != null) {
            List<RotativeLoanActivationLandingPageModel.Menu> listColorUtils = ColorUtils(menu);
            int i4 = FlutterError + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            list = listColorUtils;
        } else {
            list = null;
        }
        return new RotativeLoanActivationLandingPageModel(title, helpCenter, subtitle, description, benefitsColorUtilsCompanion, feeSavingColorUtilsCompanion, list, p0.getButtonTitle());
    }

    private static RotativeLoanActivationLandingPageModel.Benefits ColorUtilsCompanion(RotativeLoanActivationLandingPageResponse.BenefitsResponse p0) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageModel.Benefits benefits = new RotativeLoanActivationLandingPageModel.Benefits(p0.getTitle(), FlutterError(p0.getItems()));
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return benefits;
        }
        throw null;
    }

    private static RotativeLoanActivationLandingPageModel.FeeSaving ColorUtilsCompanion(RotativeLoanActivationLandingPageResponse.FeeSavingResponse p0) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageModel.FeeSaving feeSaving = new RotativeLoanActivationLandingPageModel.FeeSaving(p0.getTitle(), p0.getSubtitle(), IsEnabledMessage(p0.getWithProduct()), IsEnabledMessage(p0.getWithoutProduct()));
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return feeSaving;
    }

    private static RotativeLoanActivationLandingPageModel.Product IsEnabledMessage(RotativeLoanActivationLandingPageResponse.ProductResponse p0) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageModel.Product product = new RotativeLoanActivationLandingPageModel.Product(p0.getTitle(), p0.getSubtitle());
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return product;
    }

    private static RotativeLoanActivationLandingPageModel.Action FlutterError(RotativeLoanActivationLandingPageResponse.ActionResponse p0) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageModel.Action action = new RotativeLoanActivationLandingPageModel.Action(p0.getType(), p0.getValue());
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static List<RotativeLoanActivationLandingPageModel.Item> FlutterError(List<RotativeLoanActivationLandingPageResponse.ItemResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanActivationLandingPageResponse.ItemResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RotativeLoanActivationLandingPageResponse.ItemResponse itemResponse : list) {
            arrayList.add(new RotativeLoanActivationLandingPageModel.Item(itemResponse.getIcon(), itemResponse.getTitle(), itemResponse.getDescription()));
            int i2 = FlutterError + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        ArrayList arrayList2 = arrayList;
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return arrayList2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static List<RotativeLoanActivationLandingPageModel.Menu> ColorUtils(List<RotativeLoanActivationLandingPageResponse.MenuResponse> p0) {
        int i = 2 % 2;
        List<RotativeLoanActivationLandingPageResponse.MenuResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RotativeLoanActivationLandingPageResponse.MenuResponse menuResponse : list) {
            arrayList.add(new RotativeLoanActivationLandingPageModel.Menu(FlutterError(menuResponse.getAction()), menuResponse.getIcon(), menuResponse.getDescription(), menuResponse.getAnalyticsItemId()));
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        return arrayList;
    }
}
