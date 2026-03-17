package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicDownloadUnderButtonBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicDownloadUnderButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicDownloadUnderButtonBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicDownloadUnderButtonBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicDownloadUnderButton extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private ViewDynamicDownloadUnderButtonBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicDownloadUnderButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicDownloadUnderButtonBinding viewDynamicDownloadUnderButtonBindingColorUtils = ViewDynamicDownloadUnderButtonBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicDownloadUnderButtonBindingColorUtils;
        addView(viewDynamicDownloadUnderButtonBindingColorUtils.ColorUtilsCompanion());
    }

    public final void setSimpleVO(SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        String str = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(simpleVO, "");
            XPUnderButton xPUnderButton = this.binding.IsEnabledMessageCompanion;
            simpleVO.getTitle();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(simpleVO, "");
        XPUnderButton xPUnderButton2 = this.binding.IsEnabledMessageCompanion;
        String title = simpleVO.getTitle();
        if (title == null) {
            int i3 = ColorUtilsCompanion + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str = title;
        }
        xPUnderButton2.setButtonText(str);
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.binding.IsEnabledMessageCompanion.setOnClickListener(l);
            return;
        }
        this.binding.IsEnabledMessageCompanion.setOnClickListener(l);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
