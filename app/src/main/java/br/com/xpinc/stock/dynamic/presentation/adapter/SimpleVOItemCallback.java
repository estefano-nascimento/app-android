package br.com.xpinc.stock.dynamic.presentation.adapter;

import androidx.recyclerview.widget.DiffUtil;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/SimpleVOItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "<init>", "()V", "p0", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;)Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleVOItemCallback extends DiffUtil.ItemCallback<SimpleVO> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    public static final SimpleVOItemCallback INSTANCE = new SimpleVOItemCallback();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private SimpleVOItemCallback() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areContentsTheSame(SimpleVO simpleVO, SimpleVO simpleVO2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        Object obj = null;
        SimpleVO simpleVO3 = simpleVO;
        SimpleVO simpleVO4 = simpleVO2;
        if (i2 % 2 != 0) {
            ColorUtils(simpleVO3, simpleVO4);
            obj.hashCode();
            throw null;
        }
        boolean zColorUtils = ColorUtils(simpleVO3, simpleVO4);
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return zColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areItemsTheSame(SimpleVO simpleVO, SimpleVO simpleVO2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(simpleVO, simpleVO2);
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }

    private static boolean ColorUtilsCompanion(SimpleVO p0, SimpleVO p1) {
        boolean zAreEqual;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0.getKey(), p1.getKey());
                int i3 = 95 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0.getKey(), p1.getKey());
            }
            return zAreEqual;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0024, code lost:
    
        if (kotlin.text.StringsKt.equals(r5.getTitle(), r6.getTitle(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0039, code lost:
    
        if (kotlin.text.StringsKt.equals(r5.getTitle(), r6.getTitle(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x003c, code lost:
    
        r5 = r5.getValue();
        r6 = r6.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0046, code lost:
    
        if ((r5 instanceof java.util.AbstractMap) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004a, code lost:
    
        if ((r6 instanceof java.util.AbstractMap) == true) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x004e, code lost:
    
        if ((r5 instanceof br.com.xpinc.stock.dynamic.domain.DynamicComparable) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0050, code lost:
    
        r1 = br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessageCompanion + 117;
        br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0059, code lost:
    
        if ((r1 % 2) == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x005b, code lost:
    
        r5 = ((br.com.xpinc.stock.dynamic.domain.DynamicComparable) r5).contentEquals(r6);
        r6 = 35 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006c, code lost:
    
        r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6);
        r6 = br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessageCompanion + 85;
        br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0079, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return ((br.com.xpinc.stock.dynamic.domain.DynamicComparable) r5).contentEquals(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtils(br.com.xpinc.stock.dynamic.data.model.SimpleVO r5, br.com.xpinc.stock.dynamic.data.model.SimpleVO r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessageCompanion
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r1 == 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            java.lang.String r1 = r5.getTitle()
            java.lang.String r4 = r6.getTitle()
            boolean r1 = kotlin.text.StringsKt.equals(r1, r4, r3)
            if (r1 != 0) goto L3c
            goto L3b
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            java.lang.String r1 = r5.getTitle()
            java.lang.String r4 = r6.getTitle()
            boolean r1 = kotlin.text.StringsKt.equals(r1, r4, r3)
            if (r1 != 0) goto L3c
        L3b:
            return r2
        L3c:
            java.lang.Object r5 = r5.getValue()
            java.lang.Object r6 = r6.getValue()
            boolean r1 = r5 instanceof java.util.AbstractMap
            if (r1 == 0) goto L4c
            boolean r1 = r6 instanceof java.util.AbstractMap
            if (r1 == r3) goto L6c
        L4c:
            boolean r1 = r5 instanceof br.com.xpinc.stock.dynamic.domain.DynamicComparable
            if (r1 == 0) goto L6c
            int r1 = br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessageCompanion
            int r1 = r1 + 117
            int r3 = r1 % 128
            br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L65
            br.com.xpinc.stock.dynamic.domain.DynamicComparable r5 = (br.com.xpinc.stock.dynamic.domain.DynamicComparable) r5
            boolean r5 = r5.contentEquals(r6)
            r6 = 35
            int r6 = r6 / r2
            goto L79
        L65:
            br.com.xpinc.stock.dynamic.domain.DynamicComparable r5 = (br.com.xpinc.stock.dynamic.domain.DynamicComparable) r5
            boolean r5 = r5.contentEquals(r6)
            goto L79
        L6c:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            int r6 = br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessageCompanion
            int r6 = r6 + 85
            int r1 = r6 % 128
            br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r1
            int r6 = r6 % r0
        L79:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils(br.com.xpinc.stock.dynamic.data.model.SimpleVO, br.com.xpinc.stock.dynamic.data.model.SimpleVO):boolean");
    }

    static {
        int i = ColorUtilsCompanion + 75;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
