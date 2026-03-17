package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/CurrencyTextInputViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicCurrencyFormattedInputView;", "item", "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicCurrencyFormattedInputView;)V", "Lbr/com/xp/dynamic/component/XPDynamicCurrencyFormattedInputView;", "getItem", "()Lbr/com/xp/dynamic/component/XPDynamicCurrencyFormattedInputView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CurrencyTextInputViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final XPDynamicCurrencyFormattedInputView item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrencyTextInputViewHolder(XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView) {
        super(xPDynamicCurrencyFormattedInputView);
        Intrinsics.checkNotNullParameter(xPDynamicCurrencyFormattedInputView, "");
        this.item = xPDynamicCurrencyFormattedInputView;
    }

    public final XPDynamicCurrencyFormattedInputView getItem() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView = this.item;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return xPDynamicCurrencyFormattedInputView;
        }
        throw null;
    }
}
