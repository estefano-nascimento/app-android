package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.dynamic.data.model.ValueAccountItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicAccountItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicValueAccountItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/ValueAccountItemVO;", "accountItemVO", "", "setAccountVO", "(Lbr/com/xp/dynamic/data/model/ValueAccountItemVO;)V", "vo", "Lbr/com/xp/dynamic/data/model/ValueAccountItemVO;", "Lbr/com/xp/dynamic/databinding/ViewDynamicAccountItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicAccountItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicValueAccountItemView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private ViewDynamicAccountItemBinding binding;
    private ValueAccountItemVO vo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicValueAccountItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicAccountItemBinding viewDynamicAccountItemBindingIsEnabledMessage = ViewDynamicAccountItemBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicAccountItemBindingIsEnabledMessage;
        addView(viewDynamicAccountItemBindingIsEnabledMessage.ColorUtils);
    }

    public final void setAccountVO(ValueAccountItemVO accountItemVO) {
        String title;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountItemVO, "");
        this.vo = accountItemVO;
        TextView textView = this.binding.ColorUtilsCompanion;
        ValueAccountItemVO valueAccountItemVO = this.vo;
        String value = null;
        if (valueAccountItemVO != null) {
            title = valueAccountItemVO.getTitle();
        } else {
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            title = null;
        }
        textView.setText(title);
        TextView textView2 = this.binding.FlutterError;
        ValueAccountItemVO valueAccountItemVO2 = this.vo;
        if (valueAccountItemVO2 != null) {
            int i4 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            value = valueAccountItemVO2.getValue();
            int i6 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        textView2.setText(value);
    }
}
