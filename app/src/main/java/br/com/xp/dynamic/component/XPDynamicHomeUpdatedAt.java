package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import br.com.xp.dynamic.data.model.HomeUpdatedAtVO;
import br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "hideLoading", "()V", "Lbr/com/xp/dynamic/data/model/HomeUpdatedAtVO;", "homeUpdatedAtVO", "setHomeUpdatedAt", "(Lbr/com/xp/dynamic/data/model/HomeUpdatedAtVO;)V", "", "getMinimumHeight", "()I", "Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;", "getListener", "()Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;", "setListener", "(Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;)V", "Lbr/com/xp/dynamic/databinding/ViewHomeUpdatedAtBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewHomeUpdatedAtBinding;", "Companion", "RefreshClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicHomeUpdatedAt extends LinearLayout {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final int MINIMUM_HEIGTH = 80;
    private ViewHomeUpdatedAtBinding binding;
    private RefreshClickListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;", "", "Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt;", Promotion.ACTION_VIEW, "", "onRefeshClicked", "(Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface RefreshClickListener {
        void onRefeshClicked(XPDynamicHomeUpdatedAt view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicHomeUpdatedAt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewHomeUpdatedAtBinding viewHomeUpdatedAtBindingIsEnabledMessage = ViewHomeUpdatedAtBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        this.binding = viewHomeUpdatedAtBindingIsEnabledMessage;
        addView(viewHomeUpdatedAtBindingIsEnabledMessage.IsEnabledMessage());
        this.binding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicHomeUpdatedAt$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    XPDynamicHomeUpdatedAt.$r8$lambda$ZQ9N8Xc12Tb_v3ANt7laNO34xOY(this.f$0, view);
                    throw null;
                }
                XPDynamicHomeUpdatedAt.$r8$lambda$ZQ9N8Xc12Tb_v3ANt7laNO34xOY(this.f$0, view);
                int i3 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }
        });
    }

    private static final void _init_$lambda$0(XPDynamicHomeUpdatedAt xPDynamicHomeUpdatedAt, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicHomeUpdatedAt, "");
        xPDynamicHomeUpdatedAt.binding.ColorUtilsCompanion.setDisplayedChild(1);
        RefreshClickListener refreshClickListener = xPDynamicHomeUpdatedAt.listener;
        if (refreshClickListener != null) {
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            refreshClickListener.onRefeshClicked(xPDynamicHomeUpdatedAt);
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void hideLoading() {
        ViewFlipper viewFlipper;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            viewFlipper = this.binding.ColorUtilsCompanion;
            i = 1;
        } else {
            viewFlipper = this.binding.ColorUtilsCompanion;
            i = 0;
        }
        viewFlipper.setDisplayedChild(i);
    }

    public final void setHomeUpdatedAt(HomeUpdatedAtVO homeUpdatedAtVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(homeUpdatedAtVO, "");
        this.binding.IsEnabledMessageCompanion.setText(homeUpdatedAtVO.getTitle());
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final int getMinimumHeight() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2 == 0 ? (int) (80.0f % getResources().getDisplayMetrics().density) : (int) (getResources().getDisplayMetrics().density * 80.0f);
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return i3;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$Companion;", "", "<init>", "()V", "", "MINIMUM_HEIGTH", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setListener(RefreshClickListener refreshClickListener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.listener = refreshClickListener;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
    }

    public final RefreshClickListener getListener() {
        RefreshClickListener refreshClickListener;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            refreshClickListener = this.listener;
            int i4 = 73 / 0;
        } else {
            refreshClickListener = this.listener;
        }
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return refreshClickListener;
    }

    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m147xc8b4abaa(XPDynamicHomeUpdatedAt xPDynamicHomeUpdatedAt, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            _init_$lambda$0(xPDynamicHomeUpdatedAt, view);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = FlutterError + 35;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$ZQ9N8Xc12Tb_v3ANt7laNO34xOY(XPDynamicHomeUpdatedAt xPDynamicHomeUpdatedAt, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m147xc8b4abaa(xPDynamicHomeUpdatedAt, view);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
