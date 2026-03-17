package br.com.xpinc.acquisition.components.riskgenius.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import br.com.xpinc.acquisition.components.databinding.AcquisitionPortfolioRiskBottomSheetBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskGeniusBottomSheetView;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Lorg/koin/core/KoinComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionPortfolioRiskBottomSheetBinding;", "binding", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionPortfolioRiskBottomSheetBinding;", "getBinding", "()Lbr/com/xpinc/acquisition/components/databinding/AcquisitionPortfolioRiskBottomSheetBinding;", "setBinding", "(Lbr/com/xpinc/acquisition/components/databinding/AcquisitionPortfolioRiskBottomSheetBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRiskGeniusBottomSheetView extends CoordinatorLayout implements KoinComponent {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private AcquisitionPortfolioRiskBottomSheetBinding binding;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRiskGeniusBottomSheetView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 5;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @Override // org.koin.core.KoinComponent
    public final Koin FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Koin koinIsEnabledMessageCompanion = KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
        int i3 = ColorUtils + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return koinIsEnabledMessageCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionRiskGeniusBottomSheetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionPortfolioRiskBottomSheetBinding acquisitionPortfolioRiskBottomSheetBindingIsEnabledMessageCompanion = AcquisitionPortfolioRiskBottomSheetBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionPortfolioRiskBottomSheetBindingIsEnabledMessageCompanion, "");
        this.binding = acquisitionPortfolioRiskBottomSheetBindingIsEnabledMessageCompanion;
    }

    public final void setBinding(AcquisitionPortfolioRiskBottomSheetBinding acquisitionPortfolioRiskBottomSheetBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionPortfolioRiskBottomSheetBinding, "");
        this.binding = acquisitionPortfolioRiskBottomSheetBinding;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
    }

    public final AcquisitionPortfolioRiskBottomSheetBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.binding;
        }
        throw null;
    }
}
