package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.dynamic.data.model.CardVO;
import br.com.xp.dynamic.databinding.ViewDynamicProductDetailOrdersBinding;
import br.com.xp.dynamic.domain.ActionCardControl;
import br.com.xp.dynamic.domain.ClickCardControl;
import br.com.xp.dynamic.presentation.adapter.DynamicAdapter;
import br.com.xp.dynamic.presentation.adapter.renderers.CardViewRenderer;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicProductDetailOrders;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductDetailOrdersBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicProductDetailOrdersBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicProductDetailOrdersBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicProductDetailOrders extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final ViewDynamicProductDetailOrdersBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicProductDetailOrders(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.IPostMessageService_Parcel, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessageCompanion, "");
        ViewDynamicProductDetailOrdersBinding viewDynamicProductDetailOrdersBinding = (ViewDynamicProductDetailOrdersBinding) viewDataBindingIsEnabledMessageCompanion;
        this.binding = viewDynamicProductDetailOrdersBinding;
        DynamicAdapter dynamicAdapter = new DynamicAdapter();
        dynamicAdapter.registerRenderer(new CardViewRenderer(new ActionCardControl() { // from class: br.com.xp.dynamic.component.XPDynamicProductDetailOrders.1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xp.dynamic.domain.ActionCardControl
            public final void onCardActionSelected(CardVO cardVO, ButtonVO action) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 19;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(cardVO, "");
                Intrinsics.checkNotNullParameter(action, "");
                int i4 = ColorUtils + 121;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }, new ClickCardControl() { // from class: br.com.xp.dynamic.component.XPDynamicProductDetailOrders.2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xp.dynamic.domain.ClickCardControl
            public final void onCardClicked(CardVO cardVO) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(cardVO, "");
                int i4 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }, false, null, 12, null));
        viewDynamicProductDetailOrdersBinding.ColorUtilsCompanion(dynamicAdapter);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicProductDetailOrders(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 43;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 89;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 4;
            } else {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final ViewDynamicProductDetailOrdersBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ViewDynamicProductDetailOrdersBinding viewDynamicProductDetailOrdersBinding = this.binding;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return viewDynamicProductDetailOrdersBinding;
    }
}
