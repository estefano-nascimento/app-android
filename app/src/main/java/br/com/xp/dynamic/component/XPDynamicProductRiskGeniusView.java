package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicProductRiskGeniusView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductRiskGeniusBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductRiskGeniusBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicProductRiskGeniusBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicProductRiskGeniusView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final ViewDynamicProductRiskGeniusBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicProductRiskGeniusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.ITrustedWebActivityServiceStub, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessageCompanion, "");
        this.binding = (ViewDynamicProductRiskGeniusBinding) viewDataBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicProductRiskGeniusView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 95;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 63;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final ViewDynamicProductRiskGeniusBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ViewDynamicProductRiskGeniusBinding viewDynamicProductRiskGeniusBinding = this.binding;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return viewDynamicProductRiskGeniusBinding;
        }
        throw null;
    }
}
