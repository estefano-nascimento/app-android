package br.com.xpinc.termspolicy.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import br.com.xpinc.termspolicy.ui.base.LoadingStateButton;
import br.com.xpinc.termspolicy.ui.databinding.TermsPolicyPrimaryButtonBinding;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/base/TermsPolicyPrimaryButton;", "Landroid/widget/FrameLayout;", "Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton$State;", "state", "", "setButtonState", "(Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton$State;)V", "", "label", "setButtonLabel", "(Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/ContextThemeWrapper;", "FlutterError", "Landroid/view/ContextThemeWrapper;", "ColorUtils", "Lbr/com/xpinc/termspolicy/ui/databinding/TermsPolicyPrimaryButtonBinding;", "IsEnabledMessage", "Lbr/com/xpinc/termspolicy/ui/databinding/TermsPolicyPrimaryButtonBinding;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyPrimaryButton extends FrameLayout implements LoadingStateButton {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ContextThemeWrapper ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private TermsPolicyPrimaryButtonBinding IsEnabledMessageCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermsPolicyPrimaryButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 63;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TermsPolicyPrimaryButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        this.ColorUtils = contextThemeWrapper;
        TermsPolicyPrimaryButtonBinding termsPolicyPrimaryButtonBindingIsEnabledMessageCompanion = TermsPolicyPrimaryButtonBinding.IsEnabledMessageCompanion(LayoutInflater.from(contextThemeWrapper));
        Intrinsics.checkNotNullExpressionValue(termsPolicyPrimaryButtonBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = termsPolicyPrimaryButtonBindingIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.termspolicy.ui.base.LoadingStateButton
    public final void setButtonState(LoadingStateButton.State state) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i2 == 1) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.animate().alpha(0.0f).start();
            this.IsEnabledMessageCompanion.FlutterError.animate().alpha(1.0f).start();
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setEnabled(false);
            int i3 = ColorUtils + 17;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 27 / 0;
                return;
            }
            return;
        }
        if (i2 == 2) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setAlpha(1.0f);
            this.IsEnabledMessageCompanion.FlutterError.setAlpha(0.0f);
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setEnabled(true);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setAlpha(1.0f);
            this.IsEnabledMessageCompanion.FlutterError.setAlpha(0.0f);
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setEnabled(false);
            int i5 = ColorUtilsCompanion + 87;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 97 / 0;
            }
        }
    }

    @Override // br.com.xpinc.termspolicy.ui.base.LoadingStateButton
    public final void setButtonLabel(String label) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(label, "");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(label);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(label, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(label);
        int i3 = ColorUtilsCompanion + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener listener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setOnClickListener(listener);
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[LoadingStateButton.State.values().length];
            try {
                iArr[LoadingStateButton.State.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadingStateButton.State.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoadingStateButton.State.ColorUtilsCompanion.ordinal()] = 3;
                int i = FlutterError + 99;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtils + 25;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TermsPolicyPrimaryButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TermsPolicyPrimaryButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
