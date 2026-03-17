package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.dynamic.data.model.LineChartErrorVO;
import br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartError;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "hideLoading", "()V", "Lbr/com/xp/dynamic/data/model/LineChartErrorVO;", "errorVO", "setLineChartErrorVO", "(Lbr/com/xp/dynamic/data/model/LineChartErrorVO;)V", "", "getMinimumHeight", "()I", "Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;", "getListener", "()Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;", "setListener", "(Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicLineChartErrorBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicLineChartErrorBinding;", "Companion", "RefreshClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicLineChartError extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final int MINIMUM_HEIGTH = 95;
    private ViewDynamicLineChartErrorBinding binding;
    private RefreshClickListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;", "", "Lbr/com/xp/dynamic/component/XPDynamicLineChartError;", Promotion.ACTION_VIEW, "", "onRefeshClicked", "(Lbr/com/xp/dynamic/component/XPDynamicLineChartError;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface RefreshClickListener {
        void onRefeshClicked(XPDynamicLineChartError view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicLineChartError(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicLineChartErrorBinding viewDynamicLineChartErrorBindingIsEnabledMessageCompanion = ViewDynamicLineChartErrorBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicLineChartErrorBindingIsEnabledMessageCompanion;
        addView(viewDynamicLineChartErrorBindingIsEnabledMessageCompanion.ColorUtilsCompanion());
        this.binding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicLineChartError$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = ColorUtils + 63;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicLineChartError.m152$r8$lambda$FENziUx1LjTPViovfdXUt3Wgpg(this.f$0, view);
                int i4 = IsEnabledMessageCompanion + 25;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
    }

    private static final void _init_$lambda$0(XPDynamicLineChartError xPDynamicLineChartError, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicLineChartError, "");
        xPDynamicLineChartError.binding.FlutterError.setDisplayedChild(1);
        RefreshClickListener refreshClickListener = xPDynamicLineChartError.listener;
        if (refreshClickListener != null) {
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            refreshClickListener.onRefeshClicked(xPDynamicLineChartError);
            int i4 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void hideLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.binding.FlutterError.setDisplayedChild(0);
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLineChartErrorVO(LineChartErrorVO errorVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(errorVO, "");
        this.binding.IsEnabledMessage.setText(errorVO.getTitle());
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final int getMinimumHeight() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = (int) (getResources().getDisplayMetrics().density * 95.0f);
        int i5 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartError$Companion;", "", "<init>", "()V", "", "MINIMUM_HEIGTH", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setListener(RefreshClickListener refreshClickListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.listener = refreshClickListener;
        if (i3 == 0) {
            throw null;
        }
    }

    public final RefreshClickListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        RefreshClickListener refreshClickListener = this.listener;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return refreshClickListener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m153xc8b4abaa(XPDynamicLineChartError xPDynamicLineChartError, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            _init_$lambda$0(xPDynamicLineChartError, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$FENziUx-1LjTPViovfdXUt3Wgpg, reason: not valid java name */
    public static /* synthetic */ void m152$r8$lambda$FENziUx1LjTPViovfdXUt3Wgpg(XPDynamicLineChartError xPDynamicLineChartError, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        m153xc8b4abaa(xPDynamicLineChartError, view);
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
