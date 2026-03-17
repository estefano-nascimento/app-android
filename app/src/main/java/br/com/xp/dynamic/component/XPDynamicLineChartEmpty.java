package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.dynamic.data.model.LineChartEmptyVO;
import br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001cB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\fR\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/LineChartEmptyVO;", "lineChartVo", "", "setLineChartEmptyVO", "(Lbr/com/xp/dynamic/data/model/LineChartEmptyVO;)V", "Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;", "getListener", "()Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;", "setListener", "(Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;)V", "vo", "Lbr/com/xp/dynamic/data/model/LineChartEmptyVO;", "getVo", "()Lbr/com/xp/dynamic/data/model/LineChartEmptyVO;", "setVo", "Lbr/com/xp/dynamic/databinding/ViewDynamicLineChartEmptyBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicLineChartEmptyBinding;", "InvestClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicLineChartEmpty extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private ViewDynamicLineChartEmptyBinding binding;
    private InvestClickListener listener;
    private LineChartEmptyVO vo;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;", "", "", "action", "", "onInvestClickListener", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface InvestClickListener {
        void onInvestClickListener(String action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicLineChartEmpty(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicLineChartEmptyBinding viewDynamicLineChartEmptyBindingFlutterError = ViewDynamicLineChartEmptyBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicLineChartEmptyBindingFlutterError;
        addView(viewDynamicLineChartEmptyBindingFlutterError.FlutterError());
        this.binding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicLineChartEmpty$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = FlutterError + 117;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicLineChartEmpty.$r8$lambda$r8aMMJfpAM_mHR0eVVRc2Ymj_Pk(this.f$0, view);
                int i4 = ColorUtilsCompanion + 83;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 47 / 0;
                }
            }
        });
    }

    private static final void _init_$lambda$1(XPDynamicLineChartEmpty xPDynamicLineChartEmpty, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicLineChartEmpty, "");
        LineChartEmptyVO lineChartEmptyVO = xPDynamicLineChartEmpty.vo;
        if (lineChartEmptyVO != null) {
            int i2 = ColorUtilsCompanion + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String action = lineChartEmptyVO.getAction();
            if (action != null) {
                int i4 = ColorUtilsCompanion + 105;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                InvestClickListener investClickListener = xPDynamicLineChartEmpty.listener;
                if (investClickListener != null) {
                    investClickListener.onInvestClickListener(action);
                }
            }
        }
    }

    public final void setLineChartEmptyVO(LineChartEmptyVO lineChartVo) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(lineChartVo, "");
            this.vo = lineChartVo;
            this.binding.ColorUtils.setText(lineChartVo.getTitle());
            this.binding.IsEnabledMessage.setButtonText(lineChartVo.getValue());
            return;
        }
        Intrinsics.checkNotNullParameter(lineChartVo, "");
        this.vo = lineChartVo;
        this.binding.ColorUtils.setText(lineChartVo.getTitle());
        this.binding.IsEnabledMessage.setButtonText(lineChartVo.getValue());
        int i3 = 37 / 0;
    }

    public final void setVo(LineChartEmptyVO lineChartEmptyVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.vo = lineChartEmptyVO;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
    }

    public final void setListener(InvestClickListener investClickListener) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.listener = investClickListener;
        if (i4 == 0) {
            int i5 = 69 / 0;
        }
        int i6 = i2 + 119;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LineChartEmptyVO getVo() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        LineChartEmptyVO lineChartEmptyVO = this.vo;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return lineChartEmptyVO;
    }

    public final InvestClickListener getListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.listener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m151xc8b4abaa(XPDynamicLineChartEmpty xPDynamicLineChartEmpty, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            _init_$lambda$1(xPDynamicLineChartEmpty, view);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 117;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$r8aMMJfpAM_mHR0eVVRc2Ymj_Pk(XPDynamicLineChartEmpty xPDynamicLineChartEmpty, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        m151xc8b4abaa(xPDynamicLineChartEmpty, view);
        int i4 = FlutterError + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
