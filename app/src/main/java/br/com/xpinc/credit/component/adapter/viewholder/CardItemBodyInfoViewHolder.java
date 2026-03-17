package br.com.xpinc.credit.component.adapter.viewholder;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.data.model.CardInfo;
import br.com.xpinc.credit.component.databinding.ViewContractItemBodyInfoBinding;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/component/databinding/ViewContractItemBodyInfoBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/component/databinding/ViewContractItemBodyInfoBinding;)V", "Lbr/com/xpinc/credit/component/data/model/CardInfo;", "", "FlutterError", "(Lbr/com/xpinc/credit/component/data/model/CardInfo;)V", "ColorUtils", "Lbr/com/xpinc/credit/component/databinding/ViewContractItemBodyInfoBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardItemBodyInfoViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewContractItemBodyInfoBinding FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardItemBodyInfoViewHolder(ViewContractItemBodyInfoBinding viewContractItemBodyInfoBinding) {
        super(viewContractItemBodyInfoBinding.getRoot());
        Intrinsics.checkNotNullParameter(viewContractItemBodyInfoBinding, "");
        this.FlutterError = viewContractItemBodyInfoBinding;
    }

    public final void FlutterError(CardInfo p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.ColorUtilsCompanion.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getTitle(), new Style[0]));
        this.FlutterError.FlutterError.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getValue(), new Style[0]));
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
