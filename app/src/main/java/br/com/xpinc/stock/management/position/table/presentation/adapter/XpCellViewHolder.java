package br.com.xpinc.stock.management.position.table.presentation.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import br.com.xpinc.stock.management.R;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XpCellViewHolder;", "Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "FlutterError", "Landroid/view/ViewGroup;", "Landroid/widget/TextView;", "ColorUtils", "Landroid/widget/TextView;", "IsEnabledMessage", "()Landroid/widget/TextView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpCellViewHolder extends AbstractViewHolder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TextView IsEnabledMessageCompanion;
    private final ViewGroup FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XpCellViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "");
        View viewFindViewById = view.findViewById(R.id.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        this.FlutterError = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.FlutterError);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
        this.IsEnabledMessageCompanion = (TextView) viewFindViewById2;
    }

    public final TextView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return textView;
    }
}
