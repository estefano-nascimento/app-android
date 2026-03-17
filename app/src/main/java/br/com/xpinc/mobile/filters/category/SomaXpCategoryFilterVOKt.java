package br.com.xpinc.mobile.filters.category;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCategoryFilterVOKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final List<SomaXpCategoryFilterVO> ColorUtilsCompanion(List<SomaXpCategoryFilterVO> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SomaXpCategoryFilterVO) obj).isQuickFilter()) {
                int i2 = IsEnabledMessage + 37;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(obj);
                int i4 = IsEnabledMessage + 93;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        return arrayList;
    }
}
