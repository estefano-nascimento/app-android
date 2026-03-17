package br.com.xp.dynamic.component;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.PositionVO;
import br.com.xp.dynamic.databinding.ViewDynamicPositionItemBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.robinhood.ticker.TickerUtils;
import com.robinhood.ticker.TickerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0002\"!B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicItemPositionView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/PositionVO;", "positionVO", "", "setPositionVO", "(Lbr/com/xp/dynamic/data/model/PositionVO;)V", "prepareToAnimate", "()V", "animateText", "hide", "show", "", "getMinimumHeight", "()I", "Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;", "hideListener", "Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;", "getHideListener", "()Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;", "setHideListener", "(Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;)V", "data", "Lbr/com/xp/dynamic/data/model/PositionVO;", "Lbr/com/xp/dynamic/databinding/ViewDynamicPositionItemBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicPositionItemBinding;", "Companion", "HideListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicItemPositionView extends LinearLayout {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    public static final int MINIMUM_HEIGTH = 111;
    private ViewDynamicPositionItemBinding binding;
    private PositionVO data;
    private HideListener hideListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;", "", "", "show", "()V", "hide"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface HideListener {
        void hide();

        void show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicItemPositionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicPositionItemBinding viewDynamicPositionItemBindingFlutterError = ViewDynamicPositionItemBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicPositionItemBindingFlutterError;
        addView(viewDynamicPositionItemBindingFlutterError.ColorUtilsCompanion());
        this.binding.WakelockPlusApi.setOutAnimation(context, R.anim.ColorUtils);
        this.binding.WakelockPlusApi.setInAnimation(context, R.anim.FlutterError);
        this.binding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicItemPositionView$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 107;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicItemPositionView.m148$r8$lambda$yH19GwXVjDqMCTC3T1nyCGxHyk(this.f$0, view);
                int i4 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        this.binding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicItemPositionView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    XPDynamicItemPositionView.$r8$lambda$VTYDyLRmHLM6aHUr0vHhCBStfMw(this.f$0, view);
                    throw null;
                }
                XPDynamicItemPositionView.$r8$lambda$VTYDyLRmHLM6aHUr0vHhCBStfMw(this.f$0, view);
                int i3 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        this.binding.IsEnabledMessage.setTypeface(Typeface.create("sans-serif-light", 0));
        this.binding.IsEnabledMessage.setCharacterLists(TickerUtils.IsEnabledMessage());
    }

    private static final void _init_$lambda$0(XPDynamicItemPositionView xPDynamicItemPositionView, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicItemPositionView, "");
        xPDynamicItemPositionView.binding.Messages_gKt.setDisplayedChild(1);
        HideListener hideListener = xPDynamicItemPositionView.hideListener;
        if (hideListener != null) {
            int i2 = ColorUtils + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            hideListener.hide();
        }
        int i4 = ColorUtils + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void _init_$lambda$1(XPDynamicItemPositionView xPDynamicItemPositionView, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicItemPositionView, "");
        xPDynamicItemPositionView.binding.Messages_gKt.setDisplayedChild(0);
        HideListener hideListener = xPDynamicItemPositionView.hideListener;
        if (hideListener != null) {
            int i2 = ColorUtils + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            hideListener.show();
            if (i3 != 0) {
                throw null;
            }
            int i4 = IsEnabledMessageCompanion + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setPositionVO(PositionVO positionVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(positionVO, "");
            this.data = positionVO;
            this.binding.ColorUtils.setText(positionVO.getTitle());
            this.binding.IsEnabledMessage.setText(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(positionVO.getValue())));
            return;
        }
        Intrinsics.checkNotNullParameter(positionVO, "");
        this.data = positionVO;
        this.binding.ColorUtils.setText(positionVO.getTitle());
        this.binding.IsEnabledMessage.setText(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(positionVO.getValue())));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void prepareToAnimate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PositionVO positionVO = this.data;
        if (positionVO != null) {
            int i5 = i3 + 121;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            this.binding.IsEnabledMessage.setText(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(positionVO.getValue() * 0.8d)), false);
            int i7 = ColorUtils + 11;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    public final void animateText() {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TickerView tickerView = this.binding.IsEnabledMessage;
        PositionVO positionVO = this.data;
        if (positionVO != null) {
            int i4 = ColorUtils + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            strColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(positionVO.getValue()));
        } else {
            int i6 = IsEnabledMessageCompanion + 5;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            strColorUtilsCompanion = null;
        }
        tickerView.setText(strColorUtilsCompanion);
    }

    public final void hide() {
        ViewDynamicPositionItemBinding viewDynamicPositionItemBinding;
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.binding.Messages_gKt.setDisplayedChild(1);
            viewDynamicPositionItemBinding = this.binding;
        } else {
            this.binding.Messages_gKt.setDisplayedChild(1);
            viewDynamicPositionItemBinding = this.binding;
        }
        viewDynamicPositionItemBinding.WakelockPlusApi.setDisplayedChild(1);
    }

    public final void show() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.binding.Messages_gKt.setDisplayedChild(0);
            this.binding.WakelockPlusApi.setDisplayedChild(1);
        } else {
            this.binding.Messages_gKt.setDisplayedChild(0);
            this.binding.WakelockPlusApi.setDisplayedChild(0);
        }
    }

    @Override // android.view.View
    public final int getMinimumHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? (int) (111.0f % getResources().getDisplayMetrics().density) : (int) (getResources().getDisplayMetrics().density * 111.0f);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$Companion;", "", "<init>", "()V", "", "MINIMUM_HEIGTH", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setHideListener(HideListener hideListener) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.hideListener = hideListener;
        if (i3 != 0) {
            throw null;
        }
    }

    public final HideListener getHideListener() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        HideListener hideListener = this.hideListener;
        int i4 = i3 + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return hideListener;
    }

    /* JADX INFO: renamed from: instrumented$1$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m150x832a4c2b(XPDynamicItemPositionView xPDynamicItemPositionView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                _init_$lambda$1(xPDynamicItemPositionView, view);
                Callback.onClick_exit();
                int i4 = 80 / 0;
            } else {
                _init_$lambda$1(xPDynamicItemPositionView, view);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Landroid-util-AttributeSet--V, reason: not valid java name */
    private static /* synthetic */ void m149xc8b4abaa(XPDynamicItemPositionView xPDynamicItemPositionView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                _init_$lambda$0(xPDynamicItemPositionView, view);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            _init_$lambda$0(xPDynamicItemPositionView, view);
            Callback.onClick_exit();
            int i4 = ColorUtils + 19;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = FlutterError + 15;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$yH19GwX-VjDqMCTC3T1nyCGxHyk, reason: not valid java name */
    public static /* synthetic */ void m148$r8$lambda$yH19GwXVjDqMCTC3T1nyCGxHyk(XPDynamicItemPositionView xPDynamicItemPositionView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m149xc8b4abaa(xPDynamicItemPositionView, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$VTYDyLRmHLM6aHUr0vHhCBStfMw(XPDynamicItemPositionView xPDynamicItemPositionView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m150x832a4c2b(xPDynamicItemPositionView, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
