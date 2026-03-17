package br.com.xpinc.preferencecenter.channels.presentation.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/decoration/PreferenceCenterChannelsDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/drawable/Drawable;", "p0", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "Landroidx/recyclerview/widget/RecyclerView;", "p1", "Landroidx/recyclerview/widget/RecyclerView$State;", "p2", "", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "FlutterError", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter;", "ColorUtils", "(ILbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter;)Landroid/graphics/drawable/Drawable;", "", "IsEnabledMessageCompanion", "(ILbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter;)Z", "Landroid/graphics/Rect;", "Landroid/view/View;", "p3", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "IsEnabledMessage", "Landroid/graphics/drawable/Drawable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterChannelsDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Drawable IsEnabledMessageCompanion;

    public PreferenceCenterChannelsDecoration(Drawable drawable) {
        this.IsEnabledMessageCompanion = drawable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            p1.getLayoutManager();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1.getLayoutManager() != null) {
            FlutterError(p0, p1);
            return;
        }
        int i3 = FlutterError + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(Canvas p0, RecyclerView p1) {
        PreferenceCenterChannelsAdapter preferenceCenterChannelsAdapter;
        RecyclerView.LayoutManager layoutManager;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        p0.save();
        RecyclerView.Adapter adapter = p1.getAdapter();
        if (!(adapter instanceof PreferenceCenterChannelsAdapter)) {
            preferenceCenterChannelsAdapter = null;
        } else {
            preferenceCenterChannelsAdapter = (PreferenceCenterChannelsAdapter) adapter;
            int i4 = FlutterError + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if (preferenceCenterChannelsAdapter != null && (layoutManager = p1.getLayoutManager()) != null) {
            Context context = p1.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            int iColorUtilsCompanion = (int) ExtentionsKt.ColorUtilsCompanion(context, R.dimen.FlutterError);
            int width = p1.getWidth();
            Context context2 = p1.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            int iColorUtilsCompanion2 = (int) ExtentionsKt.ColorUtilsCompanion(context2, R.dimen.FlutterError);
            int childCount = p1.getChildCount();
            for (int i6 = 0; i6 < childCount - 1; i6++) {
                View childAt = p1.getChildAt(i6);
                Drawable drawableColorUtils = ColorUtils(p1.getChildAdapterPosition(childAt), preferenceCenterChannelsAdapter);
                if (drawableColorUtils != null) {
                    int decoratedBottom = layoutManager.getDecoratedBottom(childAt) + MathKt.roundToInt(childAt.getTranslationY());
                    drawableColorUtils.setBounds(iColorUtilsCompanion, decoratedBottom - drawableColorUtils.getIntrinsicHeight(), width - iColorUtilsCompanion2, decoratedBottom);
                    drawableColorUtils.draw(p0);
                    int i7 = ColorUtilsCompanion + 119;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                }
            }
        }
        p0.restore();
        int i9 = ColorUtilsCompanion + 39;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
    }

    private final Drawable ColorUtils(int p0, PreferenceCenterChannelsAdapter p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        Drawable drawable = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(p0, p1);
            drawable.hashCode();
            throw null;
        }
        if (!(!IsEnabledMessageCompanion(p0, p1))) {
            drawable = this.IsEnabledMessageCompanion;
            int i3 = ColorUtilsCompanion + 27;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = ColorUtilsCompanion + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 55 / 0;
        }
        return drawable;
    }

    private static boolean IsEnabledMessageCompanion(int p0, PreferenceCenterChannelsAdapter p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            p1.IsEnabledMessageCompanion(p0);
            throw null;
        }
        boolean zIsEnabledMessageCompanion = p1.IsEnabledMessageCompanion(p0);
        int i3 = ColorUtilsCompanion + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 79 / 0;
        }
        return zIsEnabledMessageCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0044 A[PHI: r9
      0x0044: PHI (r9v2 androidx.recyclerview.widget.RecyclerView$Adapter) = (r9v1 androidx.recyclerview.widget.RecyclerView$Adapter), (r9v6 androidx.recyclerview.widget.RecyclerView$Adapter) binds: [B:8:0x0042, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getItemOffsets(android.graphics.Rect r6, android.view.View r7, androidx.recyclerview.widget.RecyclerView r8, androidx.recyclerview.widget.RecyclerView.State r9) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.presentation.decoration.PreferenceCenterChannelsDecoration.FlutterError
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.presentation.decoration.PreferenceCenterChannelsDecoration.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            java.lang.String r4 = ""
            if (r1 == 0) goto L2d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            super.getItemOffsets(r6, r7, r8, r9)
            androidx.recyclerview.widget.RecyclerView$Adapter r9 = r8.getAdapter()
            boolean r1 = r9 instanceof br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter
            r4 = 11
            int r4 = r4 / r3
            if (r1 == 0) goto L47
            goto L44
        L2d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            super.getItemOffsets(r6, r7, r8, r9)
            androidx.recyclerview.widget.RecyclerView$Adapter r9 = r8.getAdapter()
            boolean r1 = r9 instanceof br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter
            if (r1 == 0) goto L47
        L44:
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter r9 = (br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter) r9
            goto L48
        L47:
            r9 = r2
        L48:
            if (r9 == 0) goto L5b
            int r7 = r8.getChildAdapterPosition(r7)
            android.graphics.drawable.Drawable r7 = r5.ColorUtils(r7, r9)
            if (r7 == 0) goto L5b
            int r7 = r7.getIntrinsicHeight()
            r6.set(r3, r3, r3, r7)
        L5b:
            int r6 = br.com.xpinc.preferencecenter.channels.presentation.decoration.PreferenceCenterChannelsDecoration.FlutterError
            int r6 = r6 + 115
            int r7 = r6 % 128
            br.com.xpinc.preferencecenter.channels.presentation.decoration.PreferenceCenterChannelsDecoration.ColorUtilsCompanion = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L67
            return
        L67:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.decoration.PreferenceCenterChannelsDecoration.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
