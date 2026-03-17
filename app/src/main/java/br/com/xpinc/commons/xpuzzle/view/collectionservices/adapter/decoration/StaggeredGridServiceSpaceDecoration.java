package br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/decoration/StaggeredGridServiceSpaceDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "p0", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "Landroid/content/Context;", "ColorUtils", "Landroid/content/Context;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StaggeredGridServiceSpaceDecoration extends RecyclerView.ItemDecoration {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context IsEnabledMessage;

    /* JADX WARN: Removed duplicated region for block: B:10:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getItemOffsets(android.graphics.Rect r9, android.view.View r10, androidx.recyclerview.widget.RecyclerView r11, androidx.recyclerview.widget.RecyclerView.State r12) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.StaggeredGridServiceSpaceDecoration.IsEnabledMessageCompanion
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.StaggeredGridServiceSpaceDecoration.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            int r10 = r11.getChildAdapterPosition(r10)
            android.content.Context r11 = r8.IsEnabledMessage
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.attr.WakelockPlusApiCompanion
            float r1 = com.xpinc.soma.utils.ContextExtensionKt.ColorUtils(r11, r1)
            float r1 = br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r1)
            int r1 = (int) r1
            int r2 = br.com.xpinc.commons.xpuzzle.view.R.attr.FlutterError
            float r11 = com.xpinc.soma.utils.ContextExtensionKt.ColorUtils(r11, r2)
            float r11 = br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r11)
            int r11 = (int) r11
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            kotlin.Pair r11 = kotlin.TuplesKt.to(r1, r11)
            java.lang.Object r1 = r11.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r11 = r11.component2()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r2 = 0
            r3 = 1
            if (r10 == 0) goto L6c
            int r4 = br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.StaggeredGridServiceSpaceDecoration.IsEnabledMessageCompanion
            int r4 = r4 + 101
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.StaggeredGridServiceSpaceDecoration.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L68
            if (r10 == r3) goto L6c
            goto L6a
        L68:
            if (r10 == r3) goto L6c
        L6a:
            r4 = r2
            goto L6d
        L6c:
            r4 = r3
        L6d:
            boolean r5 = r12.ColorUtils
            if (r5 == 0) goto L77
            int r5 = r12.ToggleMessageCompanion
            int r6 = r12.ColorUtilsCompanion
            int r5 = r5 - r6
            goto L79
        L77:
            int r5 = r12.WakelockPlusApiCompanion
        L79:
            int r5 = r5 - r3
            if (r10 != r5) goto L7e
            r5 = r3
            goto L7f
        L7e:
            r5 = r2
        L7f:
            boolean r6 = r12.ColorUtils
            r6 = r6 ^ r3
            if (r6 == 0) goto L87
            int r6 = r12.WakelockPlusApiCompanion
            goto L8c
        L87:
            int r6 = r12.ToggleMessageCompanion
            int r7 = r12.ColorUtilsCompanion
            int r6 = r6 - r7
        L8c:
            int r6 = r6 % r0
            if (r6 != 0) goto Lb3
            boolean r6 = r12.ColorUtils
            if (r6 == 0) goto Lac
            int r6 = br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.StaggeredGridServiceSpaceDecoration.IsEnabledMessage
            int r6 = r6 + 73
            int r7 = r6 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.StaggeredGridServiceSpaceDecoration.IsEnabledMessageCompanion = r7
            int r6 = r6 % r0
            if (r6 == 0) goto La5
            int r6 = r12.ToggleMessageCompanion
            int r12 = r12.ColorUtilsCompanion
            int r12 = r6 >> r12
            goto Lae
        La5:
            int r6 = r12.ToggleMessageCompanion
            int r12 = r12.ColorUtilsCompanion
            int r12 = r6 - r12
            goto Lae
        Lac:
            int r12 = r12.WakelockPlusApiCompanion
        Lae:
            int r12 = r12 - r0
            if (r10 != r12) goto Lb3
            r10 = r3
            goto Lb4
        Lb3:
            r10 = r2
        Lb4:
            if (r5 != 0) goto Lb8
            if (r10 == 0) goto Lb9
        Lb8:
            r2 = r3
        Lb9:
            if (r4 == 0) goto Lbd
            r10 = r11
            goto Lbe
        Lbd:
            r10 = r1
        Lbe:
            r9.top = r10
            r10 = r2 ^ 1
            if (r10 == r3) goto Lc5
            r1 = r11
        Lc5:
            r9.bottom = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.StaggeredGridServiceSpaceDecoration.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
