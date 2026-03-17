package br.com.xp.push.shoppingCart.domain.mapper;

import br.com.xp.dynamic.data.model.OrderVO;
import br.com.xp.dynamic.data.model.SimpleHorizontalItemVO;
import br.com.xp.notificationcenter.domain.model.XPPushDynamicType;
import br.com.xp.push.shoppingCart.data.model.DynamicPushStep;
import br.com.xp.push.shoppingCart.data.model.DynamicPushType;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0005\u001a#\u0010\n\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r*\b\u0012\u0004\u0012\u00020\f0\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"", "Lbr/com/xp/notificationcenter/domain/model/XPPushDynamicType;", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;", "(Lbr/com/xp/notificationcenter/domain/model/XPPushDynamicType;)Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;", "", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;", "p0", "p1", "FlutterError", "(Ljava/lang/Object;Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;Lbr/com/xp/notificationcenter/domain/model/XPPushDynamicType;)Ljava/lang/Object;", "", "Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "Lbr/com/xp/dynamic/data/model/OrderVO;", "ColorUtils", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;)Lbr/com/xp/dynamic/data/model/OrderVO;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ShoppingCartMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    private static DynamicPushStep ColorUtilsCompanion(XPPushDynamicType xPPushDynamicType) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPPushDynamicType, "");
        DynamicPushType.Companion companion = DynamicPushType.INSTANCE;
        DynamicPushType dynamicPushTypeColorUtilsCompanion = DynamicPushType.Companion.ColorUtilsCompanion(xPPushDynamicType.getType());
        if (dynamicPushTypeColorUtilsCompanion == null) {
            int i4 = IsEnabledMessage + 117;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                DynamicPushType dynamicPushType = DynamicPushType.UNKNOWN;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            dynamicPushTypeColorUtilsCompanion = DynamicPushType.UNKNOWN;
        }
        return new DynamicPushStep(dynamicPushTypeColorUtilsCompanion, FlutterError(xPPushDynamicType.getValue(), dynamicPushTypeColorUtilsCompanion, xPPushDynamicType));
    }

    private static Object FlutterError(Object obj, DynamicPushType dynamicPushType, XPPushDynamicType xPPushDynamicType) {
        Object obj2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(dynamicPushType, "");
        Intrinsics.checkNotNullParameter(xPPushDynamicType, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[dynamicPushType.ordinal()];
        Object obj3 = null;
        if (i2 != 1) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 119;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0 ? i2 == 2 : i2 == 2) {
                Object objConvertValue = new ObjectMapper().convertValue(obj, (Class<Object>) XPDynamicPushOrder.class);
                Intrinsics.checkNotNull(objConvertValue, "");
                obj2 = (XPDynamicPushOrder) objConvertValue;
            } else if (i2 != 3) {
                int i5 = i3 + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    DynamicPushType dynamicPushType2 = DynamicPushType.UNKNOWN;
                    obj3.hashCode();
                    throw null;
                }
                obj2 = DynamicPushType.UNKNOWN;
            } else {
                Object objConvertValue2 = new ObjectMapper().convertValue(obj, (Class<Object>) XPDynamicPushRolloutOrder.class);
                Intrinsics.checkNotNull(objConvertValue2, "");
                obj2 = (XPDynamicPushRolloutOrder) objConvertValue2;
                int i6 = IsEnabledMessage + 17;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        } else {
            Object objConvertValue3 = new ObjectMapper().convertValue(obj, (Class<Object>) XPDynamicPushPdf.class);
            Intrinsics.checkNotNull(objConvertValue3, "");
            obj2 = (XPDynamicPushPdf) objConvertValue3;
        }
        int i8 = ColorUtils + 5;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            return obj2;
        }
        throw null;
    }

    private static SimpleHorizontalItemVO IsEnabledMessageCompanion(List<String> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        SimpleHorizontalItemVO simpleHorizontalItemVO = new SimpleHorizontalItemVO(list.get(0), list.get(1), 0);
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return simpleHorizontalItemVO;
    }

    public static final OrderVO ColorUtils(XPDynamicPushOrder xPDynamicPushOrder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicPushOrder, "");
        String summaryTitle = xPDynamicPushOrder.getSummaryTitle();
        List<List<String>> additionalData = xPDynamicPushOrder.getAdditionalData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(additionalData, 10));
        Iterator<T> it = additionalData.iterator();
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = IsEnabledMessage + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(IsEnabledMessageCompanion((List) it.next()));
        }
        return new OrderVO(summaryTitle, arrayList);
    }

    public static final List<DynamicPushStep> ColorUtilsCompanion(List<XPPushDynamicType> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<XPPushDynamicType> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                int i2 = IsEnabledMessage + 97;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return arrayList2;
                }
                obj.hashCode();
                throw null;
            }
            int i3 = ColorUtils + 53;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                arrayList.add(ColorUtilsCompanion((XPPushDynamicType) it.next()));
                throw null;
            }
            arrayList.add(ColorUtilsCompanion((XPPushDynamicType) it.next()));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[DynamicPushType.values().length];
            try {
                iArr[DynamicPushType.TERM.ordinal()] = 1;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DynamicPushType.ORDER.ordinal()] = 2;
                int i2 = IsEnabledMessage + 115;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DynamicPushType.ROLLOUT_ORDER.ordinal()] = 3;
                int i5 = ColorUtils + 115;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i7 = IsEnabledMessage + 7;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
    }
}
