package br.com.xpinc.widgets.shared.edit.adapter;

import androidx.core.widget.TextViewCompat;
import br.com.xpinc.widgets.shared.R;
import br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/adapter/EditLabelViewHolder;", "Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemViewHolder;", "Lcom/xpinc/soma/typography/SomaTextView;", "p0", "<init>", "(Lcom/xpinc/soma/typography/SomaTextView;)V", "Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;)V", "Lcom/xpinc/soma/typography/SomaTextView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditLabelViewHolder extends EditItemViewHolder {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaTextView IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditLabelViewHolder(SomaTextView somaTextView) {
        super(somaTextView);
        Intrinsics.checkNotNullParameter(somaTextView, "");
        this.IsEnabledMessageCompanion = somaTextView;
    }

    @Override // br.com.xpinc.widgets.shared.edit.adapter.EditItemViewHolder
    public final void ColorUtilsCompanion(EditItemVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaTextView somaTextView = this.IsEnabledMessageCompanion;
        somaTextView.setText(p0.getTitle());
        TextViewCompat.FlutterError(somaTextView, R.style.IsEnabledMessage);
        int i4 = ColorUtils + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
