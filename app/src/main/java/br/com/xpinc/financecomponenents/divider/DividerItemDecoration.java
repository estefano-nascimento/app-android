package br.com.xpinc.financecomponenents.divider;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001BL\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u00121\b\u0002\u0010\n\u001a+\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\u0007\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u0007\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R=\u0010\u0018\u001a+\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\u0007\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u0007\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0012\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u001c\u0010\"\u001a\u00020!8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\"\u0010#\"\u0004\b\u001a\u0010$"}, d2 = {"Lbr/com/xpinc/financecomponenents/divider/DividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "p0", "", "p1", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "Landroid/view/View;", "", "p2", "<init>", "(Landroid/content/Context;ILkotlin/jvm/functions/Function3;)V", "Landroid/graphics/Canvas;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$State;", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "IsEnabledMessage", "()V", "ColorUtils", "I", "WakelockPlusApi", "Lkotlin/jvm/functions/Function3;", "IsEnabledMessageCompanion", "Landroid/graphics/drawable/Drawable;", "ColorUtilsCompanion", "Landroid/graphics/drawable/Drawable;", "ToggleMessageCompanion", "FlutterError", "Ljava/lang/Integer;", "ToggleMessage", "Messages_gKt", "", "WakelockPlusApiCompanion", "Z", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DividerItemDecoration extends RecyclerView.ItemDecoration {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Drawable IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public Integer ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Integer ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Drawable Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Function3<DividerItemDecoration, View, Integer, Unit> IsEnabledMessageCompanion;
    private boolean WakelockPlusApiCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DividerItemDecoration(Context context, int i, Function3 function3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = Messages_gKt + 107;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            i = R.drawable.IsEnabledMessageCompanion;
        }
        if ((i2 & 4) != 0) {
            int i5 = Messages_gKt + 21;
            int i6 = i5 % 128;
            ToggleMessage = i6;
            Object obj = null;
            if (i5 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i7 = i6 + 103;
            Messages_gKt = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 2;
            }
            function3 = null;
        }
        this(context, i, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DividerItemDecoration(Context context, int i, Function3<? super DividerItemDecoration, ? super View, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = function3;
        Drawable drawable = ContextCompat.getDrawable(context, i);
        Intrinsics.checkNotNull(drawable);
        this.IsEnabledMessage = drawable;
        this.FlutterError = context.getResources().getDimensionPixelOffset(R.dimen.FlutterError);
        this.WakelockPlusApiCompanion = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int iIntValue;
        RecyclerView recyclerView = p1;
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        Messages_gKt = i2 % 128;
        int i3 = 0;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(recyclerView, "");
            Intrinsics.checkNotNullParameter(p2, "");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(recyclerView, "");
            Intrinsics.checkNotNullParameter(p2, "");
        }
        super.onDrawOver(p0, p1, p2);
        int childCount = p1.getChildCount();
        while (i3 < childCount) {
            View childAt = recyclerView.getChildAt(i3);
            IsEnabledMessage();
            Function3<DividerItemDecoration, View, Integer, Unit> function3 = this.IsEnabledMessageCompanion;
            if (function3 != null) {
                Intrinsics.checkNotNull(childAt);
                function3.invoke(this, childAt, Integer.valueOf(i3));
            }
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            Drawable drawable = this.Messages_gKt;
            if (drawable == null) {
                drawable = this.IsEnabledMessage;
            }
            int bottom = childAt.getBottom() + layoutParams2.bottomMargin;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int paddingLeft = p1.getPaddingLeft();
            Integer num = this.ColorUtilsCompanion;
            int iIntValue2 = num != null ? num.intValue() : this.FlutterError;
            int width = p1.getWidth();
            int paddingRight = p1.getPaddingRight();
            Integer num2 = this.ToggleMessage;
            if (num2 != null) {
                int i4 = Messages_gKt + 109;
                ToggleMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    num2.intValue();
                    throw null;
                }
                iIntValue = num2.intValue();
            } else {
                iIntValue = this.FlutterError;
            }
            if (!(!this.WakelockPlusApiCompanion)) {
                drawable.setBounds(paddingLeft + iIntValue2, bottom, (width - paddingRight) - iIntValue, intrinsicHeight + bottom);
                drawable.draw(p0);
            }
            i3++;
            int i5 = Messages_gKt + 55;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            recyclerView = p1;
        }
        int i7 = ToggleMessage + 93;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCompanion = z;
        int i5 = i3 + 77;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 115;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtilsCompanion = null;
        this.ToggleMessage = null;
        this.Messages_gKt = null;
        int i5 = i2 + 33;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
