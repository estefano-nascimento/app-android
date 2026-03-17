package br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.viewholder;

import android.view.ViewGroup;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.activation.R;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionSectionTitleVO;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/recycler/viewholder/DigitalAccountTermAndConditionSectionTitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/typography/SomaTextView;", "p0", "<init>", "(Lcom/xpinc/soma/typography/SomaTextView;)V", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionSectionTitleVO;", "", "IsEnabledMessage", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionSectionTitleVO;)V", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/typography/SomaTextView;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermAndConditionSectionTitleViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaTextView ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalAccountTermAndConditionSectionTitleViewHolder(SomaTextView somaTextView) {
        super(somaTextView);
        Intrinsics.checkNotNullParameter(somaTextView, "");
        this.ColorUtilsCompanion = somaTextView;
    }

    public final void IsEnabledMessage(TermAndConditionSectionTitleVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaTextView somaTextView = this.ColorUtilsCompanion;
        somaTextView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        TextViewCompat.FlutterError(somaTextView, R.style.FlutterError);
        somaTextView.setText(somaTextView.getContext().getResources().getString(p0.getTitleRes()));
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }
}
