package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import br.com.xp.dynamic.data.model.StackItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicStackItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/StackItemVO;", "stackItemVO", "", "bind", "(Lbr/com/xp/dynamic/data/model/StackItemVO;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicStackItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicStackItemBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicStackItemBinding;", "setBinding", "(Lbr/com/xp/dynamic/databinding/ViewDynamicStackItemBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicStackItemView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private ViewDynamicStackItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicStackItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicStackItemBinding viewDynamicStackItemBindingFlutterError = ViewDynamicStackItemBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicStackItemBindingFlutterError;
        addView(viewDynamicStackItemBindingFlutterError.IsEnabledMessageCompanion());
    }

    public final void bind(StackItemVO stackItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stackItemVO, "");
        this.binding.ColorUtils.setText(stackItemVO.getTitle());
        this.binding.IsEnabledMessage.setText(stackItemVO.getValue());
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBinding(ViewDynamicStackItemBinding viewDynamicStackItemBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicStackItemBinding, "");
        this.binding = viewDynamicStackItemBinding;
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final ViewDynamicStackItemBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ViewDynamicStackItemBinding viewDynamicStackItemBinding = this.binding;
        int i4 = i3 + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return viewDynamicStackItemBinding;
    }
}
