package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.databinding.ViewDynamicOptionsFilterBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\rR\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView;", "Landroid/widget/LinearLayout;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "vo", "", "setOptionFilterVO", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;)V", "getOptionFilterVO", "()Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "", "isChecked", "setSelcted", "(Z)V", "Landroid/widget/CompoundButton;", "buttonView", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "optionSelectedListener", "Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "getOptionSelectedListener", "()Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "setOptionSelectedListener", "(Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;)V", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "getVo", "setVo", "Lbr/com/xp/dynamic/databinding/ViewDynamicOptionsFilterBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicOptionsFilterBinding;", "OptionSelectedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicOptionsFilterView extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private ViewDynamicOptionsFilterBinding binding;
    private OptionSelectedListener optionSelectedListener;
    private OptionFilterVO vo;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView$OptionSelectedListener;", "", "", "onOptionSelected", "()V", "onItemChosen"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OptionSelectedListener {
        void onItemChosen();

        void onOptionSelected();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicOptionsFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicOptionsFilterBinding viewDynamicOptionsFilterBindingIsEnabledMessageCompanion = ViewDynamicOptionsFilterBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicOptionsFilterBindingIsEnabledMessageCompanion;
        addView(viewDynamicOptionsFilterBindingIsEnabledMessageCompanion.IsEnabledMessage);
        this.binding.ColorUtils.setOnCheckedChangeListener(this);
        this.binding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicOptionsFilterView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicOptionsFilterView.$r8$lambda$qx9mPMES0VxcCUqx0LuZQOTcMeM(this.f$0, view);
                if (i3 != 0) {
                    throw null;
                }
            }
        });
    }

    private static final void _init_$lambda$0(XPDynamicOptionsFilterView xPDynamicOptionsFilterView, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicOptionsFilterView, "");
        xPDynamicOptionsFilterView.binding.ColorUtils.setButtonChecked(!xPDynamicOptionsFilterView.binding.ColorUtils.ColorUtilsCompanion());
        OptionSelectedListener optionSelectedListener = xPDynamicOptionsFilterView.optionSelectedListener;
        if (optionSelectedListener != null) {
            int i2 = IsEnabledMessageCompanion + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            optionSelectedListener.onItemChosen();
            int i4 = IsEnabledMessageCompanion + 1;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 5;
            }
        }
    }

    public final void setOptionFilterVO(OptionFilterVO vo) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vo, "");
        this.vo = vo;
        this.binding.IsEnabledMessageCompanion.setText(vo.getTitle());
        Object value = vo.getValue();
        String str2 = null;
        if (!(value instanceof String)) {
            int i2 = IsEnabledMessageCompanion + 17;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str = null;
        } else {
            str = (String) value;
        }
        if (str != null) {
            if (str.length() > 0) {
                int i4 = IsEnabledMessageCompanion + 47;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                str2 = str;
            }
            if (str2 != null) {
                this.binding.FlutterError.setText(str2);
                this.binding.FlutterError.setVisibility(0);
            }
        }
    }

    public final void setSelcted(boolean isChecked) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.binding.ColorUtils.setOnCheckedChangeListener(null);
            this.binding.ColorUtils.setButtonChecked(isChecked);
            this.binding.ColorUtils.setOnCheckedChangeListener(this);
        } else {
            this.binding.ColorUtils.setOnCheckedChangeListener(null);
            this.binding.ColorUtils.setButtonChecked(isChecked);
            this.binding.ColorUtils.setOnCheckedChangeListener(this);
            int i3 = 51 / 0;
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        int i = 2 % 2;
        if (!isChecked) {
            this.binding.ColorUtils.setButtonChecked(true);
            return;
        }
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        OptionSelectedListener optionSelectedListener = this.optionSelectedListener;
        if (optionSelectedListener != null) {
            int i4 = i2 + 45;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            optionSelectedListener.onOptionSelected();
            int i6 = IsEnabledMessageCompanion + 103;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 54 / 0;
            }
        }
    }

    public final void setVo(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.vo = optionFilterVO;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOptionSelectedListener(OptionSelectedListener optionSelectedListener) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.optionSelectedListener = optionSelectedListener;
        if (i3 != 0) {
            throw null;
        }
    }

    public final OptionFilterVO getVo() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.vo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OptionSelectedListener getOptionSelectedListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.optionSelectedListener;
        }
        throw null;
    }

    public final OptionFilterVO getOptionFilterVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        OptionFilterVO optionFilterVO = this.vo;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return optionFilterVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m156xc8b4abaa(XPDynamicOptionsFilterView xPDynamicOptionsFilterView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                _init_$lambda$0(xPDynamicOptionsFilterView, view);
            } else {
                _init_$lambda$0(xPDynamicOptionsFilterView, view);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void $r8$lambda$qx9mPMES0VxcCUqx0LuZQOTcMeM(XPDynamicOptionsFilterView xPDynamicOptionsFilterView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        m156xc8b4abaa(xPDynamicOptionsFilterView, view);
        int i4 = IsEnabledMessageCompanion + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
