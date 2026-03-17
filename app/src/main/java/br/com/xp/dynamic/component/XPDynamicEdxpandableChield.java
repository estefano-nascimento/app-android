package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.dynamic.databinding.ViewExpandableChildBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicEdxpandableChield;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)Lbr/com/xp/dynamic/component/XPDynamicEdxpandableChield;", "", "hideSeparator", "()V", "Lbr/com/xp/dynamic/databinding/ViewExpandableChildBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewExpandableChildBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewExpandableChildBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicEdxpandableChield extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ViewExpandableChildBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicEdxpandableChield(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewExpandableChildBinding viewExpandableChildBindingIsEnabledMessage = ViewExpandableChildBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        this.binding = viewExpandableChildBindingIsEnabledMessage;
        addView(viewExpandableChildBindingIsEnabledMessage.ColorUtils());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xp.dynamic.component.XPDynamicEdxpandableChield setSimpleVO(br.com.xp.dynamic.data.model.SimpleVO r14) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicEdxpandableChield.setSimpleVO(br.com.xp.dynamic.data.model.SimpleVO):br.com.xp.dynamic.component.XPDynamicEdxpandableChield");
    }

    public final void hideSeparator() {
        View view;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            view = this.binding.IsEnabledMessageCompanion;
            i = 3;
        } else {
            view = this.binding.IsEnabledMessageCompanion;
            i = 4;
        }
        view.setVisibility(i);
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final ViewExpandableChildBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewExpandableChildBinding viewExpandableChildBinding = this.binding;
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        return viewExpandableChildBinding;
    }
}
