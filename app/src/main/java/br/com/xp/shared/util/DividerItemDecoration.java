package br.com.xp.shared.util;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J/\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001e"}, d2 = {"Lbr/com/xp/shared/util/DividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "p0", "", "p1", "Landroid/graphics/drawable/Drawable;", "p2", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "", "IsEnabledMessage", "(I)V", "Landroid/graphics/Canvas;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$State;", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "IsEnabledMessageCompanion", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "FlutterError", "Landroid/graphics/Rect;", "Landroid/view/View;", "p3", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "ColorUtilsCompanion", "Landroid/content/Context;", "ColorUtils", "Ljava/lang/Integer;", "Landroid/graphics/drawable/Drawable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DividerItemDecoration extends RecyclerView.ItemDecoration {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Integer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Drawable ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int[] IsEnabledMessage = {R.attr.listDivider};

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DividerItemDecoration(Context context, Integer num, Drawable drawable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = Messages_gKt + 5;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            drawable = null;
        }
        this(context, num, drawable);
    }

    public DividerItemDecoration(Context context, Integer num, Drawable drawable) {
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = num;
        this.ColorUtils = drawable;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        if (this.ColorUtils != null) {
            typedArrayObtainStyledAttributes.recycle();
            Integer num2 = this.IsEnabledMessageCompanion;
            if (num2 != null) {
                IsEnabledMessage(num2.intValue());
                int i = WakelockPlusApi + 31;
                Messages_gKt = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            }
        }
        int i4 = WakelockPlusApi + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
    }

    private void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != 0 && p0 != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL".toString());
        }
        this.IsEnabledMessageCompanion = Integer.valueOf(p0);
        int i4 = Messages_gKt + 125;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1.getLayoutManager() != null) {
            int i2 = WakelockPlusApi;
            int i3 = i2 + 45;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            if (this.ColorUtils != null) {
                Integer num = this.IsEnabledMessageCompanion;
                if (num != null) {
                    int i5 = i2 + 59;
                    Messages_gKt = i5 % 128;
                    int i6 = i5 % 2;
                    if (num.intValue() == 1) {
                        int i7 = Messages_gKt + 11;
                        WakelockPlusApi = i7 % 128;
                        if (i7 % 2 == 0) {
                            IsEnabledMessageCompanion(p0, p1);
                            return;
                        }
                        IsEnabledMessageCompanion(p0, p1);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                }
                FlutterError(p0, p1);
            }
        }
    }

    private final void IsEnabledMessageCompanion(Canvas p0, RecyclerView p1) {
        int width;
        int paddingLeft;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        p0.save();
        if (p1.getClipToPadding()) {
            paddingLeft = p1.getPaddingLeft();
            width = p1.getWidth() - p1.getPaddingRight();
            p0.clipRect(paddingLeft, p1.getPaddingTop(), width, p1.getHeight() - p1.getPaddingBottom());
        } else {
            width = p1.getWidth();
            paddingLeft = 0;
        }
        int childCount = p1.getChildCount();
        for (int i4 = 0; i4 < childCount - 1; i4++) {
            int i5 = WakelockPlusApi + 95;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            View childAt = p1.getChildAt(i4);
            RecyclerView.LayoutManager layoutManager = p1.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager);
            int decoratedBottom = layoutManager.getDecoratedBottom(childAt) + MathKt.roundToInt(childAt.getTranslationY());
            Drawable drawable = this.ColorUtils;
            Intrinsics.checkNotNull(drawable);
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Drawable drawable2 = this.ColorUtils;
            Intrinsics.checkNotNull(drawable2);
            drawable2.setBounds(paddingLeft, decoratedBottom - intrinsicHeight, width, decoratedBottom);
            Drawable drawable3 = this.ColorUtils;
            Intrinsics.checkNotNull(drawable3);
            drawable3.draw(p0);
        }
        p0.restore();
    }

    private final void FlutterError(Canvas p0, RecyclerView p1) {
        int i;
        int height;
        int paddingTop;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 89;
        Messages_gKt = i3 % 128;
        int i4 = 0;
        if (i3 % 2 == 0) {
            p0.save();
            if (p1.getClipToPadding()) {
                i4 = 1;
                paddingTop = p1.getPaddingTop();
                height = p1.getHeight() - p1.getPaddingBottom();
                p0.clipRect(p1.getPaddingLeft(), paddingTop, p1.getWidth() - p1.getPaddingRight(), height);
                int i5 = WakelockPlusApi + 125;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
            } else {
                i = 1;
                height = p1.getHeight();
                i4 = i;
                paddingTop = 0;
            }
        } else {
            p0.save();
            if (!p1.getClipToPadding()) {
                i = 0;
                height = p1.getHeight();
                i4 = i;
                paddingTop = 0;
            }
            paddingTop = p1.getPaddingTop();
            height = p1.getHeight() - p1.getPaddingBottom();
            p0.clipRect(p1.getPaddingLeft(), paddingTop, p1.getWidth() - p1.getPaddingRight(), height);
            int i52 = WakelockPlusApi + 125;
            Messages_gKt = i52 % 128;
            int i62 = i52 % 2;
        }
        int childCount = p1.getChildCount();
        while (i4 < childCount - 1) {
            int i7 = WakelockPlusApi + 59;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            View childAt = p1.getChildAt(i4);
            RecyclerView.LayoutManager layoutManager = p1.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager);
            int decoratedRight = layoutManager.getDecoratedRight(childAt) + Math.round(childAt.getTranslationX());
            Drawable drawable = this.ColorUtils;
            Intrinsics.checkNotNull(drawable);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            Drawable drawable2 = this.ColorUtils;
            Intrinsics.checkNotNull(drawable2);
            drawable2.setBounds(decoratedRight - intrinsicWidth, paddingTop, decoratedRight, height);
            Drawable drawable3 = this.ColorUtils;
            Intrinsics.checkNotNull(drawable3);
            drawable3.draw(p0);
            i4++;
        }
        p0.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0037  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getItemOffsets(android.graphics.Rect r5, android.view.View r6, androidx.recyclerview.widget.RecyclerView r7, androidx.recyclerview.widget.RecyclerView.State r8) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            super.getItemOffsets(r5, r6, r7, r8)
            int r8 = r7.getChildAdapterPosition(r6)
            java.lang.Integer r1 = r4.IsEnabledMessageCompanion
            r2 = 0
            r3 = 50
            if (r1 == 0) goto L45
            int r1 = r1.intValue()
            if (r1 != 0) goto L45
            int r6 = br.com.xp.shared.util.DividerItemDecoration.WakelockPlusApi
            int r6 = r6 + 85
            int r7 = r6 % 128
            br.com.xp.shared.util.DividerItemDecoration.Messages_gKt = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L35
            r6 = 6
            int r6 = r6 / r2
            if (r8 == 0) goto L39
            goto L37
        L35:
            if (r8 == 0) goto L39
        L37:
            r5.left = r3
        L39:
            r5.right = r3
            int r5 = br.com.xp.shared.util.DividerItemDecoration.Messages_gKt
            int r5 = r5 + 79
            int r6 = r5 % 128
            br.com.xp.shared.util.DividerItemDecoration.WakelockPlusApi = r6
            int r5 = r5 % r0
            return
        L45:
            r5.bottom = r3
            int r6 = r7.getChildAdapterPosition(r6)
            if (r6 != 0) goto L59
            int r6 = br.com.xp.shared.util.DividerItemDecoration.WakelockPlusApi
            int r6 = r6 + 67
            int r7 = r6 % 128
            br.com.xp.shared.util.DividerItemDecoration.Messages_gKt = r7
            int r6 = r6 % r0
            r5.top = r3
            return
        L59:
            r5.top = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.util.DividerItemDecoration.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/shared/util/DividerItemDecoration$Companion;", "", "<init>", "()V", "", "IsEnabledMessage", "[I", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 117;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
