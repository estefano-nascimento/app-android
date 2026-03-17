package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicProductDownloadsBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicProductDownloadsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductDownloadsBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductDownloadsBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicProductDownloadsBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicProductDownloadsView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ViewDynamicProductDownloadsBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicProductDownloadsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.ITrustedWebActivityCallbackStub, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessageCompanion, "");
        this.binding = (ViewDynamicProductDownloadsBinding) viewDataBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicProductDownloadsView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 77;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final ViewDynamicProductDownloadsBinding getBinding() {
        ViewDynamicProductDownloadsBinding viewDynamicProductDownloadsBinding;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            viewDynamicProductDownloadsBinding = this.binding;
            int i4 = 14 / 0;
        } else {
            viewDynamicProductDownloadsBinding = this.binding;
        }
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return viewDynamicProductDownloadsBinding;
        }
        throw null;
    }
}
