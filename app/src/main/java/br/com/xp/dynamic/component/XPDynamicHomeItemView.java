package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.HomeItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicTitleItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\fR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/HomeItemVO;", "homeItemVO", "", "setHomeItemVO", "(Lbr/com/xp/dynamic/data/model/HomeItemVO;)V", "hide", "()V", "show", "", "getMinimumHeight", "()I", "Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;", "getListener", "()Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;", "setListener", "(Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;)V", "vo", "Lbr/com/xp/dynamic/data/model/HomeItemVO;", "getVo", "()Lbr/com/xp/dynamic/data/model/HomeItemVO;", "setVo", "Lbr/com/xp/dynamic/databinding/ViewDynamicTitleItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicTitleItemBinding;", "Companion", "HomeItemClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicHomeItemView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final int MINIMUM_HEIGTH = 55;
    private ViewDynamicTitleItemBinding binding;
    private HomeItemClickListener listener;
    private HomeItemVO vo;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;", "", "", "action", "", "onHomeActionClicked", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface HomeItemClickListener {
        void onHomeActionClicked(String action);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicHomeItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 19;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicHomeItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicTitleItemBinding viewDynamicTitleItemBindingColorUtils = ViewDynamicTitleItemBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicTitleItemBindingColorUtils;
        addView(viewDynamicTitleItemBindingColorUtils.ColorUtils);
        this.binding.WakelockPlusApiCompanion.setOutAnimation(context, R.anim.ColorUtils);
        this.binding.WakelockPlusApiCompanion.setInAnimation(context, R.anim.FlutterError);
        this.binding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicHomeItemView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 71;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicHomeItemView.m145$r8$lambda$AKLUlvntLgBtuZlyuIxZpt9VcQ(this.f$0, view);
                int i4 = FlutterError + 87;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void _init_$lambda$1(XPDynamicHomeItemView xPDynamicHomeItemView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicHomeItemView, "");
        HomeItemVO homeItemVO = xPDynamicHomeItemView.vo;
        if (homeItemVO != null) {
            int i4 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            HomeItemClickListener homeItemClickListener = xPDynamicHomeItemView.listener;
            if (homeItemClickListener != null) {
                homeItemClickListener.onHomeActionClicked(homeItemVO.getAction());
            }
        }
    }

    public final void setHomeItemVO(HomeItemVO homeItemVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(homeItemVO, "");
        this.vo = homeItemVO;
        this.binding.FlutterError.setText(homeItemVO.getTitle());
        this.binding.WakelockPlusApi.setText(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(homeItemVO.getValue())));
        int i4 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void hide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.binding.WakelockPlusApiCompanion.setDisplayedChild(1);
        int i4 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void show() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.binding.WakelockPlusApiCompanion.setDisplayedChild(0);
        int i4 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final int getMinimumHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? (int) (55.0f % getResources().getDisplayMetrics().density) : (int) (getResources().getDisplayMetrics().density * 55.0f);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$Companion;", "", "<init>", "()V", "", "MINIMUM_HEIGTH", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setVo(HomeItemVO homeItemVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.vo = homeItemVO;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
    }

    public final void setListener(HomeItemClickListener homeItemClickListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.listener = homeItemClickListener;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final HomeItemVO getVo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        HomeItemVO homeItemVO = this.vo;
        int i4 = i2 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return homeItemVO;
        }
        obj.hashCode();
        throw null;
    }

    public final HomeItemClickListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        HomeItemClickListener homeItemClickListener = this.listener;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return homeItemClickListener;
    }

    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m146xc8b4abaa(XPDynamicHomeItemView xPDynamicHomeItemView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            _init_$lambda$1(xPDynamicHomeItemView, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtilsCompanion + 67;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$AKLUlvntLgBtuZlyuIxZpt-9VcQ, reason: not valid java name */
    public static /* synthetic */ void m145$r8$lambda$AKLUlvntLgBtuZlyuIxZpt9VcQ(XPDynamicHomeItemView xPDynamicHomeItemView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        m146xc8b4abaa(xPDynamicHomeItemView, view);
        int i4 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
