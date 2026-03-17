package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicStackHeaderDatabindingItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicWealthHeaderStackDatabindingItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicWealthHeaderStackDatabindingItemBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicWealthHeaderStackDatabindingItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicStackHeaderDatabindingItemView extends LinearLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ViewDynamicWealthHeaderStackDatabindingItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicStackHeaderDatabindingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(ContextExtensionKt.ColorUtils(context), R.layout.MediaBrowserCompatCustomActionCallback, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "");
        this.binding = (ViewDynamicWealthHeaderStackDatabindingItemBinding) viewDataBindingInflate;
    }

    public final ViewDynamicWealthHeaderStackDatabindingItemBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.binding;
        }
        throw null;
    }
}
