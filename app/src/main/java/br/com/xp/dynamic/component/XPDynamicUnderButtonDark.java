package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicUnderButtonDark;", "Lbr/com/xp/dynamic/component/XPDynamicUnderButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicUnderButtonDark extends XPDynamicUnderButton {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicUnderButtonDark(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Override // br.com.xp.dynamic.component.XPDynamicUnderButton
    public final void setSimpleVO(SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        super.setSimpleVO(simpleVO);
        XPUnderButton xPUnderButton = getBinding().IsEnabledMessage;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        xPUnderButton.setButtonTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.WakelockPlusApiCodec)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
