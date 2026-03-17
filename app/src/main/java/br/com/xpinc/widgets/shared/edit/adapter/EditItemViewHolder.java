package br.com.xpinc.widgets.shared.edit.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class EditItemViewHolder extends RecyclerView.ViewHolder {
    public abstract void ColorUtilsCompanion(EditItemVO p0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditItemViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "");
    }
}
