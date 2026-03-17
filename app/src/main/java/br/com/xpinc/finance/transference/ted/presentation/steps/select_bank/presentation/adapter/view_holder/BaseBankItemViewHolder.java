package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BaseBankItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;)V", "FlutterError", "Landroid/view/View;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseBankItemViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final View ColorUtils;

    public abstract void ColorUtils(BankListable p0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBankItemViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "");
        this.ColorUtils = view;
    }
}
