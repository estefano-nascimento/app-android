package br.com.xpinc.stock.analysis.watchlist.list.presentation.customview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/WatchListItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "p0", "", "p1", "p2", "p3", "p4", "<init>", "(Landroid/content/Context;IIII)V", "Landroid/graphics/Canvas;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$State;", "", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "FlutterError", "Landroid/content/Context;", "ColorUtilsCompanion", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "Messages_gKt", "ColorUtils", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchListItemDecoration extends RecyclerView.ItemDecoration {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Drawable ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchListItemDecoration(Context context, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        int i6;
        int i7;
        int i8;
        if ((i5 & 2) != 0) {
            int i9 = WakelockPlusApi + 85;
            ToggleMessage = i9 % 128;
            if (i9 % 2 != 0) {
                i = 1;
                i6 = i;
            } else {
                i6 = 0;
            }
        } else {
            i6 = i;
        }
        if ((i5 & 4) != 0) {
            int i10 = ToggleMessage + 55;
            WakelockPlusApi = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            i7 = 0;
        } else {
            i7 = i2;
        }
        if ((i5 & 8) != 0) {
            int i13 = ToggleMessage + 45;
            WakelockPlusApi = i13 % 128;
            int i14 = i13 % 2;
            int i15 = 2 % 2;
            i8 = 0;
        } else {
            i8 = i3;
        }
        this(context, i6, i7, i8, (i5 & 16) != 0 ? 0 : i4);
    }

    private WatchListItemDecoration(Context context, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = i2;
        this.IsEnabledMessage = i3;
        this.ColorUtils = i4;
        Drawable drawableFlutterError = ContextExtensionKt.FlutterError(context, R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1);
        Intrinsics.checkNotNull(drawableFlutterError);
        this.ToggleMessageCompanion = drawableFlutterError;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        super.onDraw(p0, p1, p2);
        this.ToggleMessageCompanion.setTint(ContextExtensionKt.ColorUtils(this.ColorUtilsCompanion, R.color.FlutterError));
        int paddingLeft = p1.getPaddingLeft();
        int width = p1.getWidth() - p1.getPaddingRight();
        int i4 = this.IsEnabledMessageCompanion;
        if (i4 > 0) {
            width -= i4;
        }
        if (this.FlutterError > 0) {
            int i5 = ToggleMessage + 87;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                p1.getWidth();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (p1.getWidth() > 0) {
                paddingLeft += this.FlutterError;
            }
        }
        int childCount = p1.getChildCount();
        int i6 = 0;
        while (i6 < childCount - 1) {
            int i7 = ToggleMessage + 55;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            View childAt = p1.getChildAt(i6);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            int bottom = childAt.getBottom() + ((RecyclerView.LayoutParams) layoutParams).bottomMargin + this.IsEnabledMessage;
            this.ToggleMessageCompanion.setBounds(paddingLeft, bottom, width, this.ToggleMessageCompanion.getIntrinsicHeight() + bottom + this.ColorUtils);
            this.ToggleMessageCompanion.draw(p0);
            i6++;
            int i9 = ToggleMessage + 97;
            WakelockPlusApi = i9 % 128;
            int i10 = i9 % 2;
        }
        int i11 = ToggleMessage + 115;
        WakelockPlusApi = i11 % 128;
        int i12 = i11 % 2;
    }
}
