package br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.R;
import com.daimajia.swipe.SwipeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\b\u0010\rR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/adapter/OrdinationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "IsEnabledMessageCompanion", "Landroid/view/View;", "ColorUtils", "Lcom/daimajia/swipe/SwipeLayout;", "IsEnabledMessage", "()Lcom/daimajia/swipe/SwipeLayout;", "Landroid/widget/TextView;", "()Landroid/widget/TextView;", "ColorUtilsCompanion", "FlutterError", "Landroid/widget/LinearLayout;", "()Landroid/widget/LinearLayout;", "Landroid/widget/ImageButton;", "()Landroid/widget/ImageButton;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrdinationViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final View ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrdinationViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "");
        this.ColorUtils = view;
    }

    public final SwipeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View viewFindViewById = this.ColorUtils.findViewById(R.id.ITrustedWebActivityService);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        SwipeLayout swipeLayout = (SwipeLayout) viewFindViewById;
        int i4 = FlutterError + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return swipeLayout;
    }

    public final TextView ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View viewFindViewById = this.ColorUtils.findViewById(R.id.ITrustedWebActivityServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        TextView textView = (TextView) viewFindViewById;
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return textView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TextView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View viewFindViewById = this.ColorUtils.findViewById(R.id.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        TextView textView = (TextView) viewFindViewById;
        int i4 = ColorUtils + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return textView;
    }

    public final LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            View viewFindViewById = this.ColorUtils.findViewById(R.id.ITrustedWebActivityCallbackStubProxy);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
            throw null;
        }
        View viewFindViewById2 = this.ColorUtils.findViewById(R.id.ITrustedWebActivityCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
        int i3 = FlutterError + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return linearLayout;
    }

    public final ImageButton ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View viewFindViewById = this.ColorUtils.findViewById(R.id.ITrustedWebActivityCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        ImageButton imageButton = (ImageButton) viewFindViewById;
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return imageButton;
    }
}
