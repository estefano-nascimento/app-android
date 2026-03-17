package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import br.com.xp.dynamic.data.model.ExpandableVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicExpandableItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "", "vos", "addItens", "(Ljava/util/List;)V", "expand", "()V", "collapse", "Lbr/com/xp/dynamic/databinding/ViewDynamicExpandableItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicExpandableItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicExpandableItemView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private ViewDynamicExpandableItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicExpandableItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicExpandableItemBinding viewDynamicExpandableItemBindingFlutterError = ViewDynamicExpandableItemBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicExpandableItemBindingFlutterError;
        addView(viewDynamicExpandableItemBindingFlutterError.ColorUtilsCompanion());
    }

    private final void addItens(List<? extends SimpleVO> vos) {
        Object obj;
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = vos.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleVO simpleVO = (SimpleVO) it.next();
            LinearLayout linearLayout = this.binding.ColorUtilsCompanion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            linearLayout.addView(new XPDynamicEdxpandableChield(context, null).setSimpleVO(simpleVO));
        }
        View childAt = this.binding.ColorUtilsCompanion.getChildAt(this.binding.ColorUtilsCompanion.getChildCount() - 1);
        Intrinsics.checkNotNull(childAt, "");
        ((XPDynamicEdxpandableChield) childAt).hideSeparator();
        int i4 = ColorUtils + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void expand() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.binding.ColorUtilsCompanion.setVisibility(1);
            viewPropertyAnimatorAnimate = this.binding.IsEnabledMessage.animate();
        } else {
            this.binding.ColorUtilsCompanion.setVisibility(0);
            viewPropertyAnimatorAnimate = this.binding.IsEnabledMessage.animate();
        }
        viewPropertyAnimatorAnimate.rotation(180.0f).start();
        int i3 = ColorUtils + 39;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void collapse() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        float f;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.binding.ColorUtilsCompanion.setVisibility(78);
            viewPropertyAnimatorAnimate = this.binding.IsEnabledMessage.animate();
            f = 2.0f;
        } else {
            this.binding.ColorUtilsCompanion.setVisibility(8);
            viewPropertyAnimatorAnimate = this.binding.IsEnabledMessage.animate();
            f = 0.0f;
        }
        viewPropertyAnimatorAnimate.rotation(f).start();
    }

    public final void setSimpleVO(SimpleVO simpleVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        this.binding.IsEnabledMessageCompanion.setText(simpleVO.getTitle());
        Object objConvertValue = new ObjectMapper().convertValue(simpleVO.getValue(), (Class<Object>) ExpandableVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ExpandableVO");
        }
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ExpandableVO expandableVO = (ExpandableVO) objConvertValue;
        this.binding.FlutterError.setText(expandableVO.getValue());
        addItens(expandableVO.getFuture());
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
