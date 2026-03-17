package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ViewDynamicMultiCheckBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/MultiCheckViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ViewDynamicMultiCheckBinding;", "binding", "", "", "answers", "<init>", "(Lbr/com/xp/dynamic/databinding/ViewDynamicMultiCheckBinding;Ljava/util/List;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicMultiCheckBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicMultiCheckBinding;", "Ljava/util/List;", "getAnswers", "()Ljava/util/List;", "setAnswers", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultiCheckViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private List<String> answers;
    private final ViewDynamicMultiCheckBinding binding;

    public /* synthetic */ MultiCheckViewHolder(ViewDynamicMultiCheckBinding viewDynamicMultiCheckBinding, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            list = new ArrayList();
            int i2 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
        }
        this(viewDynamicMultiCheckBinding, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCheckViewHolder(ViewDynamicMultiCheckBinding viewDynamicMultiCheckBinding, List<String> list) {
        super(viewDynamicMultiCheckBinding.IsEnabledMessage());
        Intrinsics.checkNotNullParameter(viewDynamicMultiCheckBinding, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.binding = viewDynamicMultiCheckBinding;
        this.answers = list;
    }

    public final void setAnswers(List<String> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.answers = list;
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
    }

    public final ViewDynamicMultiCheckBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ViewDynamicMultiCheckBinding viewDynamicMultiCheckBinding = this.binding;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return viewDynamicMultiCheckBinding;
    }

    public final List<String> getAnswers() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.answers;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return list;
    }
}
