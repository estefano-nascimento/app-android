package br.com.xpinc.stock.management.position.table.presentation.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import br.com.xpinc.stock.management.R;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XpRowHeaderViewHolder;", "Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "FlutterError", "Landroid/widget/TextView;", "IsEnabledMessageCompanion", "()Landroid/widget/TextView;", "Landroidx/appcompat/widget/AppCompatImageView;", "ColorUtilsCompanion", "Landroidx/appcompat/widget/AppCompatImageView;", "IsEnabledMessage", "()Landroidx/appcompat/widget/AppCompatImageView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpRowHeaderViewHolder extends AbstractViewHolder {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AppCompatImageView IsEnabledMessage;
    private final TextView FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XpRowHeaderViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "");
        View viewFindViewById = view.findViewById(R.id.ICustomTabsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        this.FlutterError = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id._CREATION);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
        this.IsEnabledMessage = (AppCompatImageView) viewFindViewById2;
    }

    public final AppCompatImageView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TextView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        TextView textView = this.FlutterError;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return textView;
    }
}
