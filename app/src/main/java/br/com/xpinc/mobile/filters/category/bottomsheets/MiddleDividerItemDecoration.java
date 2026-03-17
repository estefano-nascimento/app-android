package br.com.xpinc.mobile.filters.category.bottomsheets;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/bottomsheets/MiddleDividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/drawable/Drawable;", "p0", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "Landroidx/recyclerview/widget/RecyclerView;", "p1", "Landroidx/recyclerview/widget/RecyclerView$State;", "p2", "", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "ColorUtilsCompanion", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p3", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "ColorUtils", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Rect;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MiddleDividerItemDecoration extends RecyclerView.ItemDecoration {
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    public Drawable ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Rect IsEnabledMessageCompanion;

    public MiddleDividerItemDecoration(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "");
        this.ColorUtils = drawable;
        this.IsEnabledMessageCompanion = new Rect();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ColorUtilsCompanion(p0, p1);
        int i4 = IsEnabledMessage + 3;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066 A[PHI: r6
      0x0066: PHI (r6v5 android.view.View) = (r6v4 android.view.View), (r6v17 android.view.View) binds: [B:15:0x0064, B:12:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(android.graphics.Canvas r10, androidx.recyclerview.widget.RecyclerView r11) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            r10.save()
            boolean r1 = r11.getClipToPadding()
            r2 = 0
            if (r1 == 0) goto L2b
            int r1 = r11.getPaddingLeft()
            int r3 = r11.getWidth()
            int r4 = r11.getPaddingRight()
            int r3 = r3 - r4
            int r4 = r11.getPaddingTop()
            int r5 = r11.getHeight()
            int r6 = r11.getPaddingBottom()
            int r5 = r5 - r6
            r10.clipRect(r1, r4, r3, r5)
            goto L39
        L2b:
            int r3 = r11.getWidth()
            int r1 = br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.IsEnabledMessage
            int r1 = r1 + 121
            int r4 = r1 % 128
            br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.WakelockPlusApi = r4
            int r1 = r1 % r0
            r1 = r2
        L39:
            r4 = r11
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            kotlin.sequences.Sequence r4 = androidx.core.view.ViewGroupKt.IsEnabledMessageCompanion(r4)
            java.util.Iterator r4 = r4.iterator()
            r5 = r2
        L45:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Lb4
            int r6 = br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.IsEnabledMessage
            int r6 = r6 + 59
            int r7 = r6 % 128
            br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.WakelockPlusApi = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L60
            java.lang.Object r6 = r4.next()
            r7 = 73
            int r7 = r7 / r2
            if (r5 >= 0) goto L7a
            goto L66
        L60:
            java.lang.Object r6 = r4.next()
            if (r5 >= 0) goto L7a
        L66:
            int r7 = br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.IsEnabledMessage
            int r7 = r7 + 81
            int r8 = r7 % 128
            br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.WakelockPlusApi = r8
            int r7 = r7 % r0
            if (r7 != 0) goto L77
            kotlin.collections.CollectionsKt.throwIndexOverflow()
            r7 = 1
            int r7 = r7 / r2
            goto L7a
        L77:
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L7a:
            android.view.View r6 = (android.view.View) r6
            int r7 = r11.getChildCount()
            int r7 = r7 + (-1)
            if (r5 >= r7) goto Lb1
            android.graphics.Rect r7 = r9.IsEnabledMessageCompanion
            r11.getDecoratedBoundsWithMargins(r6, r7)
            android.graphics.Rect r7 = r9.IsEnabledMessageCompanion
            int r7 = r7.bottom
            float r6 = r6.getTranslationY()
            int r6 = kotlin.math.MathKt.roundToInt(r6)
            int r7 = r7 + r6
            android.graphics.drawable.Drawable r6 = r9.ColorUtils
            int r6 = r6.getIntrinsicHeight()
            android.graphics.drawable.Drawable r8 = r9.ColorUtils
            int r6 = r7 - r6
            r8.setBounds(r1, r6, r3, r7)
            android.graphics.drawable.Drawable r6 = r9.ColorUtils
            r6.draw(r10)
            int r6 = br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.IsEnabledMessage
            int r6 = r6 + 103
            int r7 = r6 % 128
            br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.WakelockPlusApi = r7
            int r6 = r6 % r0
        Lb1:
            int r5 = r5 + 1
            goto L45
        Lb4:
            r10.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.bottomsheets.MiddleDividerItemDecoration.ColorUtilsCompanion(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        p0.set(0, 0, 0, this.ColorUtils.getIntrinsicHeight());
        int i4 = WakelockPlusApi + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/bottomsheets/MiddleDividerItemDecoration$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 75;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
