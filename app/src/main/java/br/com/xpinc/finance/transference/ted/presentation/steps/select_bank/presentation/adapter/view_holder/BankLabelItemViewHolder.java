package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankLabel;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BankLabelItemViewHolder;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BaseBankItemViewHolder;", "Lcom/xpinc/soma/typography/SomaTextView;", "p0", "<init>", "(Lcom/xpinc/soma/typography/SomaTextView;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;)V", "FlutterError", "Lcom/xpinc/soma/typography/SomaTextView;", "ColorUtilsCompanion", "()Lcom/xpinc/soma/typography/SomaTextView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankLabelItemViewHolder extends BaseBankItemViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaTextView IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankLabelItemViewHolder(SomaTextView somaTextView) {
        super(somaTextView);
        Intrinsics.checkNotNullParameter(somaTextView, "");
        this.IsEnabledMessageCompanion = somaTextView;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder.BaseBankItemViewHolder
    public final void ColorUtils(BankListable p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        BankLabel bankLabel = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof BankLabel;
            bankLabel.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof BankLabel) {
            bankLabel = (BankLabel) p0;
            int i3 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if (bankLabel != null) {
            ColorUtilsCompanion().setText(bankLabel.getName());
            ColorUtilsCompanion().setTextColor(ContextCompat.getColor(ColorUtilsCompanion().getContext(), R.color.ColorUtils));
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
            layoutParams.setMargins(ColorUtilsCompanion().getResources().getDimensionPixelOffset(R.dimen.ColorUtilsCompanion), ColorUtilsCompanion().getResources().getDimensionPixelOffset(R.dimen.IsEnabledMessage), ColorUtilsCompanion().getResources().getDimensionPixelOffset(R.dimen.ColorUtilsCompanion), ColorUtilsCompanion().getResources().getDimensionPixelOffset(R.dimen.FlutterError));
            ColorUtilsCompanion().setLayoutParams(layoutParams);
        }
    }

    private SomaTextView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaTextView somaTextView = this.IsEnabledMessageCompanion;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaTextView;
    }
}
