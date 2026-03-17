package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionsFilterStockBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001&B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\rR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView;", "Landroid/widget/LinearLayout;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "vo", "", "setOptionFilterVO", "(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;)V", "", "isChecked", "setSelcted", "(Z)V", "Landroid/widget/CompoundButton;", "p0", "p1", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "optionSelectedListener", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "getOptionSelectedListener", "()Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "setOptionSelectedListener", "(Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;)V", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "getVo", "()Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "setVo", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionsFilterStockBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionsFilterStockBinding;", "ColorUtilsCompanion", "OptionSelectedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicOptionsFilterView extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewDynamicOptionsFilterStockBinding ColorUtilsCompanion;
    private OptionSelectedListener optionSelectedListener;
    private OptionFilterVO vo;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "", "", "ColorUtils", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OptionSelectedListener {
        void ColorUtils();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicOptionsFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ViewDynamicOptionsFilterStockBinding viewDynamicOptionsFilterStockBindingFlutterError = ViewDynamicOptionsFilterStockBinding.FlutterError((LayoutInflater) systemService, this);
        this.ColorUtilsCompanion = viewDynamicOptionsFilterStockBindingFlutterError;
        viewDynamicOptionsFilterStockBindingFlutterError.IsEnabledMessageCompanion.setOnCheckedChangeListener(this);
        this.ColorUtilsCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicOptionsFilterView.IsEnabledMessage(this.ColorUtils, view);
                if (i3 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void IsEnabledMessage(XPDynamicOptionsFilterView xPDynamicOptionsFilterView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicOptionsFilterView, "");
        xPDynamicOptionsFilterView.ColorUtilsCompanion.IsEnabledMessageCompanion.setButtonChecked(!xPDynamicOptionsFilterView.ColorUtilsCompanion.IsEnabledMessageCompanion.ColorUtils());
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOptionFilterVO(OptionFilterVO vo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vo, "");
        this.vo = vo;
        this.ColorUtilsCompanion.ColorUtils.setText(vo.getTitle());
        Object value = vo.getValue();
        String str = value instanceof String ? (String) value : null;
        if (str != null) {
            int i2 = ColorUtils + 93;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                str.length();
                throw null;
            }
            String str2 = str.length() > 0 ? str : null;
            if (str2 != null) {
                int i3 = ColorUtilsCompanion + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                this.ColorUtilsCompanion.IsEnabledMessage.setText(str2);
                this.ColorUtilsCompanion.IsEnabledMessage.setVisibility(0);
            }
        }
    }

    public final void setSelcted(boolean isChecked) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setOnCheckedChangeListener(null);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setButtonChecked(isChecked);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setOnCheckedChangeListener(this);
        int i4 = ColorUtils + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton p0, boolean p1) {
        int i = 2 % 2;
        if (p1) {
            OptionSelectedListener optionSelectedListener = this.optionSelectedListener;
            if (optionSelectedListener != null) {
                int i2 = ColorUtils + 115;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    optionSelectedListener.ColorUtils();
                    return;
                } else {
                    optionSelectedListener.ColorUtils();
                    int i3 = 56 / 0;
                    return;
                }
            }
        } else {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setButtonChecked(true);
        }
        int i4 = ColorUtils + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setVo(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.vo = optionFilterVO;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
    }

    public final void setOptionSelectedListener(OptionSelectedListener optionSelectedListener) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.optionSelectedListener = optionSelectedListener;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final OptionFilterVO getVo() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        OptionFilterVO optionFilterVO = this.vo;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return optionFilterVO;
        }
        throw null;
    }

    public final OptionSelectedListener getOptionSelectedListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OptionSelectedListener optionSelectedListener = this.optionSelectedListener;
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return optionSelectedListener;
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPDynamicOptionsFilterView xPDynamicOptionsFilterView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(xPDynamicOptionsFilterView);
                return;
            }
            IsEnabledMessage(xPDynamicOptionsFilterView);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(XPDynamicOptionsFilterView xPDynamicOptionsFilterView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPDynamicOptionsFilterView, view);
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
