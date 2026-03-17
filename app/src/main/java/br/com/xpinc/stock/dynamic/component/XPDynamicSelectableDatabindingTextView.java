package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicSelectableDatabindingTextViewStockBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicSelectableDatabindingTextView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicSelectableDatabindingTextViewStockBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicSelectableDatabindingTextViewStockBinding;", "FlutterError", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicSelectableDatabindingTextViewStockBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicSelectableDatabindingTextView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewDynamicSelectableDatabindingTextViewStockBinding ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicSelectableDatabindingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessage = ContextExtensionKt.IsEnabledMessage(context, R.layout.WakelockPlusApiCompanioncodec2, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessage, "");
        this.ColorUtilsCompanion = (ViewDynamicSelectableDatabindingTextViewStockBinding) viewDataBindingIsEnabledMessage;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicSelectableDatabindingTextView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = i2 + 87;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final ViewDynamicSelectableDatabindingTextViewStockBinding FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicSelectableDatabindingTextViewStockBinding viewDynamicSelectableDatabindingTextViewStockBinding = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        return viewDynamicSelectableDatabindingTextViewStockBinding;
    }
}
