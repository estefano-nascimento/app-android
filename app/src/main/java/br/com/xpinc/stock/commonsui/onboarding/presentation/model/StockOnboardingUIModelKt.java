package br.com.xpinc.stock.commonsui.onboarding.presentation.model;

import br.com.xpinc.mobile.soma.sliders.PresentationVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingUIModel;", "Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingUIModel;)Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "", "FlutterError", "(Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockOnboardingUIModelKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    private static PresentationVO IsEnabledMessage(StockOnboardingUIModel stockOnboardingUIModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockOnboardingUIModel, "");
        PresentationVO presentationVO = new PresentationVO("", stockOnboardingUIModel.getTitle(), stockOnboardingUIModel.getDescription(), 0, stockOnboardingUIModel.getBackground(), null, stockOnboardingUIModel.getButtonText(), false, null, null, null, null, 0, 8096, null);
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return presentationVO;
    }

    public static final List<PresentationVO> FlutterError(StockOnboardingItems stockOnboardingItems) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockOnboardingItems, "");
        List<StockOnboardingUIModel> onboardingItems = stockOnboardingItems.getOnboardingItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(onboardingItems, 10));
        Iterator<T> it = onboardingItems.iterator();
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = IsEnabledMessage + 107;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                arrayList.add(IsEnabledMessage((StockOnboardingUIModel) it.next()));
                int i5 = 68 / 0;
            } else {
                arrayList.add(IsEnabledMessage((StockOnboardingUIModel) it.next()));
            }
        }
        return arrayList;
    }
}
