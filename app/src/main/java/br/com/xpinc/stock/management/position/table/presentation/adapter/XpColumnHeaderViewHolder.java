package br.com.xpinc.stock.management.position.table.presentation.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import br.com.xpinc.stock.management.R;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XpColumnHeaderViewHolder;", "Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "ColorUtils", "Landroid/view/ViewGroup;", "IsEnabledMessage", "Landroid/widget/TextView;", "ColorUtilsCompanion", "Landroid/widget/TextView;", "()Landroid/widget/TextView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpColumnHeaderViewHolder extends AbstractViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewGroup IsEnabledMessage;
    private final TextView ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XpColumnHeaderViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "");
        View viewFindViewById = view.findViewById(R.id.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        this.IsEnabledMessage = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
        this.ColorUtilsCompanion = (TextView) viewFindViewById2;
    }

    public final TextView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TextView textView = this.ColorUtilsCompanion;
        int i4 = i3 + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return textView;
    }
}
