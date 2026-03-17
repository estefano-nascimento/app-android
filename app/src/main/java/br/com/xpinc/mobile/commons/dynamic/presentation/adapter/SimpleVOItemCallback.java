package br.com.xpinc.mobile.commons.dynamic.presentation.adapter;

import androidx.recyclerview.widget.DiffUtil;
import br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamic/presentation/adapter/SimpleVOItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/SimpleVO;", "<init>", "()V", "p0", "p1", "", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/SimpleVO;Lbr/com/xpinc/mobile/commons/dynamic/data/model/SimpleVO;)Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleVOItemCallback extends DiffUtil.ItemCallback<SimpleVO> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final SimpleVOItemCallback INSTANCE = new SimpleVOItemCallback();
    private static int IsEnabledMessageCompanion = 1;

    private SimpleVOItemCallback() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areContentsTheSame(SimpleVO simpleVO, SimpleVO simpleVO2) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(simpleVO, simpleVO2);
        int i4 = FlutterError + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zFlutterError;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areItemsTheSame(SimpleVO simpleVO, SimpleVO simpleVO2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(simpleVO, simpleVO2);
        int i4 = FlutterError + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    private static boolean ColorUtils(SimpleVO p0, SimpleVO p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            boolean zAreEqual = Intrinsics.areEqual(p0.getKey(), p1.getKey());
            int i4 = ColorUtils + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0023, code lost:
    
        if (kotlin.text.StringsKt.equals(r5.getTitle(), r6.getTitle(), false) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x003a, code lost:
    
        if ((!kotlin.text.StringsKt.equals(r5.getTitle(), r6.getTitle(), true)) != true) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x003c, code lost:
    
        r5 = r5.getValue();
        r6 = r6.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0046, code lost:
    
        if ((r5 instanceof kotlin.collections.AbstractMap) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0048, code lost:
    
        r1 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError + 97;
        br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0051, code lost:
    
        if ((r1 % 2) != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0055, code lost:
    
        if ((r6 instanceof kotlin.collections.AbstractMap) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0058, code lost:
    
        r5 = r6 instanceof kotlin.collections.AbstractMap;
        r5 = null;
        r5.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x005e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0061, code lost:
    
        if ((r5 instanceof br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0063, code lost:
    
        r5 = ((br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable) r5).ColorUtils();
        r6 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError + 111;
        br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0077, code lost:
    
        return kotlin.jvm.internal.Intrinsics.areEqual(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0078, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean FlutterError(br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO r5, br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            java.lang.String r1 = r5.getTitle()
            java.lang.String r3 = r6.getTitle()
            boolean r1 = kotlin.text.StringsKt.equals(r1, r3, r2)
            if (r1 != 0) goto L3c
            goto L78
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            java.lang.String r1 = r5.getTitle()
            java.lang.String r3 = r6.getTitle()
            r4 = 1
            boolean r1 = kotlin.text.StringsKt.equals(r1, r3, r4)
            r1 = r1 ^ r4
            if (r1 == r4) goto L78
        L3c:
            java.lang.Object r5 = r5.getValue()
            java.lang.Object r6 = r6.getValue()
            boolean r1 = r5 instanceof kotlin.collections.AbstractMap
            if (r1 == 0) goto L5f
            int r1 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L58
            boolean r1 = r6 instanceof kotlin.collections.AbstractMap
            if (r1 != 0) goto L73
            goto L5f
        L58:
            boolean r5 = r6 instanceof kotlin.collections.AbstractMap
            r5 = 0
            r5.hashCode()
            throw r5
        L5f:
            boolean r1 = r5 instanceof br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable
            if (r1 == 0) goto L73
            br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable r5 = (br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable) r5
            boolean r5 = r5.ColorUtils()
            int r6 = br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError
            int r6 = r6 + 111
            int r1 = r6 % 128
            br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.ColorUtils = r1
            int r6 = r6 % r0
            goto L77
        L73:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
        L77:
            return r5
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError(br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO, br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO):boolean");
    }

    static {
        int i = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
