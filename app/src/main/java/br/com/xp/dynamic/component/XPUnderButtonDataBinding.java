package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicUnderButtonDataBindingBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/component/XPUnderButtonDataBinding;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicUnderButtonDataBindingBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicUnderButtonDataBindingBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicUnderButtonDataBindingBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPUnderButtonDataBinding extends LinearLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ViewDynamicUnderButtonDataBindingBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPUnderButtonDataBinding(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessageCompanion, "");
        this.binding = (ViewDynamicUnderButtonDataBindingBinding) viewDataBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPUnderButtonDataBinding(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 109;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final ViewDynamicUnderButtonDataBindingBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ViewDynamicUnderButtonDataBindingBinding viewDynamicUnderButtonDataBindingBinding = this.binding;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return viewDynamicUnderButtonDataBindingBinding;
    }
}
