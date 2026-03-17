package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicSimpleItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicSimpleItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimpleItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimpleItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicSimpleItemView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private ViewDynamicSimpleItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicSimpleItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicSimpleItemBinding viewDynamicSimpleItemBindingFlutterError = ViewDynamicSimpleItemBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicSimpleItemBindingFlutterError;
        addView(viewDynamicSimpleItemBindingFlutterError.IsEnabledMessage());
    }

    public final void setSimpleVO(SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        this.binding.ColorUtilsCompanion.setText(simpleVO.getTitle());
        TextView textView = this.binding.ColorUtils;
        Object value = simpleVO.getValue();
        Intrinsics.checkNotNull(value, "");
        textView.setText((String) value);
        int i4 = ColorUtils + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
