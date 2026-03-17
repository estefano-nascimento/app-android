package br.com.xpinc.finance.transference.scheduled_list.presentation.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/adapter/TransferItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "Landroidx/recyclerview/widget/RecyclerView;", "p1", "Landroidx/recyclerview/widget/RecyclerView$State;", "p2", "", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "Landroid/view/View;", "", "ColorUtils", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)Z", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "", "FlutterError", "I", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferItemDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Drawable ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    public TransferItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNull(drawable);
        this.ColorUtils = drawable;
        this.ColorUtilsCompanion = context.getResources().getDimensionPixelOffset(R.dimen.FlutterError);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int paddingLeft = p1.getPaddingLeft();
        int width = p1.getWidth();
        int paddingRight = p1.getPaddingRight();
        int childCount = p1.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int i3 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            View childAt = p1.getChildAt(i2);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            int bottom = childAt.getBottom() + ((RecyclerView.LayoutParams) layoutParams).bottomMargin;
            int intrinsicHeight = this.ColorUtils.getIntrinsicHeight();
            Intrinsics.checkNotNull(childAt);
            if (ColorUtils(childAt, p1)) {
                int i5 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Drawable drawable = this.ColorUtils;
                int i7 = this.ColorUtilsCompanion;
                drawable.setBounds(paddingLeft + i7, bottom, (width - paddingRight) - i7, intrinsicHeight + bottom);
                this.ColorUtils.draw(p0);
            }
        }
        int i8 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 44 / 0;
        }
    }

    private static boolean ColorUtils(View p0, RecyclerView p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RecyclerView.Adapter adapter = p1.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        TransferSchedulesItemAdapter transferSchedulesItemAdapter = (TransferSchedulesItemAdapter) adapter;
        ViewGroup.LayoutParams layoutParams = p0.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        int viewAdapterPosition = ((RecyclerView.LayoutParams) layoutParams).getViewAdapterPosition();
        boolean z = false;
        if (viewAdapterPosition > 0) {
            int i4 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int itemViewType = transferSchedulesItemAdapter.getItemViewType(viewAdapterPosition);
            if (itemViewType != 0) {
                int i6 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                z = true;
                if (itemViewType != 1) {
                    throw new RuntimeException();
                }
            }
        }
        return z;
    }
}
