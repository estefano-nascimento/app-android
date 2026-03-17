package br.com.xp.dynamic.component;

import android.content.Context;
import android.widget.LinearLayout;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicCheckItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicCheckItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicCheckItemBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicCheckItemBinding;", "setBinding", "(Lbr/com/xp/dynamic/databinding/ViewDynamicCheckItemBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicCheckItemView extends LinearLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private ViewDynamicCheckItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicCheckItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicCheckItemBinding viewDynamicCheckItemBindingColorUtils = ViewDynamicCheckItemBinding.ColorUtils(ExtentionsKt.ColorUtils(context));
        this.binding = viewDynamicCheckItemBindingColorUtils;
        addView(viewDynamicCheckItemBindingColorUtils.ColorUtilsCompanion());
    }

    public final void setSimpleVO(SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        this.binding.ColorUtilsCompanion.setText(simpleVO.getTitle());
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setBinding(ViewDynamicCheckItemBinding viewDynamicCheckItemBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicCheckItemBinding, "");
        this.binding = viewDynamicCheckItemBinding;
        if (i3 != 0) {
            throw null;
        }
    }

    public final ViewDynamicCheckItemBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.binding;
        }
        throw null;
    }
}
