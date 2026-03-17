package br.com.xpinc.acquisition.components.checkboxterm;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.acquisition.components.databinding.AcquisitionCheckboxTermViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionCheckboxTermViewBinding;", "binding", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionCheckboxTermViewBinding;", "getBinding", "()Lbr/com/xpinc/acquisition/components/databinding/AcquisitionCheckboxTermViewBinding;", "setBinding", "(Lbr/com/xpinc/acquisition/components/databinding/AcquisitionCheckboxTermViewBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCheckboxTermView extends ConstraintLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private AcquisitionCheckboxTermViewBinding binding;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionCheckboxTermView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 13 / 0;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionCheckboxTermView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionCheckboxTermViewBinding acquisitionCheckboxTermViewBindingIsEnabledMessageCompanion = AcquisitionCheckboxTermViewBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionCheckboxTermViewBindingIsEnabledMessageCompanion, "");
        this.binding = acquisitionCheckboxTermViewBindingIsEnabledMessageCompanion;
    }

    public final void setBinding(AcquisitionCheckboxTermViewBinding acquisitionCheckboxTermViewBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionCheckboxTermViewBinding, "");
        this.binding = acquisitionCheckboxTermViewBinding;
        if (i3 != 0) {
            throw null;
        }
    }

    public final AcquisitionCheckboxTermViewBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionCheckboxTermViewBinding acquisitionCheckboxTermViewBinding = this.binding;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 14 / 0;
        }
        return acquisitionCheckboxTermViewBinding;
    }
}
