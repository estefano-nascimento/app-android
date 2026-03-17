package br.com.xpinc.commons.xpuzzle.dynamic.adapter;

import androidx.recyclerview.widget.DiffUtil;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/XPuzzleVOItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "<init>", "()V", "p0", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;)Z", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPuzzleVOItemCallback extends DiffUtil.ItemCallback<XPuzzleVO> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final XPuzzleVOItemCallback INSTANCE = new XPuzzleVOItemCallback();
    private static int IsEnabledMessage;

    private XPuzzleVOItemCallback() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areContentsTheSame(XPuzzleVO xPuzzleVO, XPuzzleVO xPuzzleVO2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(xPuzzleVO, xPuzzleVO2);
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areItemsTheSame(XPuzzleVO xPuzzleVO, XPuzzleVO xPuzzleVO2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPuzzleVO, xPuzzleVO2);
        int i4 = ColorUtilsCompanion + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return zIsEnabledMessageCompanion;
    }

    private static boolean IsEnabledMessageCompanion(XPuzzleVO p0, XPuzzleVO p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            if (!Intrinsics.areEqual(p0.getId(), p1.getId())) {
                return false;
            }
            int i2 = ColorUtils + 31;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (Intrinsics.areEqual(p0.getData(), p1.getData()) && !(!Intrinsics.areEqual(p0.getPath(), p1.getPath()))) {
                if (!Intrinsics.areEqual(p0.getState(), p1.getState())) {
                    return false;
                }
                int i4 = ColorUtils + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtilsCompanion(br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r5, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r6) {
        /*
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.getData()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L35
            int r0 = br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtilsCompanion
            int r0 = r0 + 27
            int r4 = r0 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtils = r4
            int r0 = r0 % r1
            java.lang.Object r0 = r5.getData()
            java.lang.String r0 = r0.toString()
            java.lang.Object r4 = r6.getData()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            boolean r0 = kotlin.text.StringsKt.equals(r0, r4, r3)
            r0 = r0 ^ r3
            if (r0 == r3) goto L34
            goto L35
        L34:
            return r2
        L35:
            java.lang.String r0 = r5.getPath()
            if (r0 == 0) goto L4a
            java.lang.String r0 = r5.getPath()
            java.lang.String r4 = r6.getPath()
            boolean r0 = kotlin.text.StringsKt.equals(r0, r4, r3)
            if (r0 != 0) goto L4a
            return r2
        L4a:
            java.lang.String r0 = r5.getState()
            if (r0 == 0) goto L68
            int r0 = br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtilsCompanion
            int r0 = r0 + 19
            int r3 = r0 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtils = r3
            int r0 = r0 % r1
            java.lang.String r0 = r5.getState()
            java.lang.String r3 = r6.getState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L68
            return r2
        L68:
            java.lang.Object r5 = r5.getData()
            java.lang.Object r6 = r6.getData()
            boolean r0 = r5 instanceof kotlin.collections.AbstractMap
            if (r0 == 0) goto L8b
            int r0 = br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtilsCompanion
            int r0 = r0 + 101
            int r3 = r0 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtils = r3
            int r0 = r0 % r1
            if (r0 == 0) goto L84
            boolean r0 = r6 instanceof kotlin.collections.AbstractMap
            if (r0 != 0) goto L96
            goto L8b
        L84:
            boolean r5 = r6 instanceof kotlin.collections.AbstractMap
            r5 = 0
            r5.hashCode()
            throw r5
        L8b:
            boolean r0 = r5 instanceof br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable
            if (r0 == 0) goto L96
            br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable r5 = (br.com.xpinc.mobile.commons.dynamic.domain.DynamicComparable) r5
            boolean r5 = r5.ColorUtils()
            goto L9a
        L96:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
        L9a:
            int r6 = br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtilsCompanion
            int r6 = r6 + 115
            int r0 = r6 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtils = r0
            int r6 = r6 % r1
            if (r6 != 0) goto La8
            r6 = 22
            int r6 = r6 / r2
        La8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.dynamic.adapter.XPuzzleVOItemCallback.ColorUtilsCompanion(br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):boolean");
    }

    static {
        int i = IsEnabledMessage + 101;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
