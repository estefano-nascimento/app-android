package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicUnderButtonBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicUnderButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicUnderButtonBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicUnderButtonBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicUnderButtonBinding;", "setBinding", "(Lbr/com/xp/dynamic/databinding/ViewDynamicUnderButtonBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPDynamicUnderButton extends LinearLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private ViewDynamicUnderButtonBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicUnderButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.binding = ViewDynamicUnderButtonBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
    }

    public void setSimpleVO(SimpleVO simpleVO) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(simpleVO, "");
        XPUnderButton xPUnderButton = this.binding.IsEnabledMessage;
        String title = simpleVO.getTitle();
        if (title == null) {
            int i2 = ColorUtils;
            int i3 = i2 + 21;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str = title;
        }
        xPUnderButton.setButtonText(str);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.binding.IsEnabledMessage.setOnClickListener(l);
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
    }

    public final void setBinding(ViewDynamicUnderButtonBinding viewDynamicUnderButtonBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicUnderButtonBinding, "");
        this.binding = viewDynamicUnderButtonBinding;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        int i5 = ColorUtils + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final ViewDynamicUnderButtonBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ViewDynamicUnderButtonBinding viewDynamicUnderButtonBinding = this.binding;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return viewDynamicUnderButtonBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
