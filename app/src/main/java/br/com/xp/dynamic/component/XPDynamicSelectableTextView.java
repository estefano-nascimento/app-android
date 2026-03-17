package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.SpringAnimationType;
import br.com.xp.shared.extensions.ViewExtensionsKt;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00128\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u0015"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicSelectableTextView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "value", "", "setText", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "showProgress", "()V", "dismissProgress", "", "selected", "setSelected", "(Z)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicSelectableTextViewBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicSelectableTextViewBinding;", "isLoading", "Z", "()Z", "setLoading"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicSelectableTextView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private ViewDynamicSelectableTextViewBinding binding;
    private boolean isLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicSelectableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicSelectableTextViewBinding viewDynamicSelectableTextViewBindingIsEnabledMessageCompanion = ViewDynamicSelectableTextViewBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicSelectableTextViewBindingIsEnabledMessageCompanion;
        addView(viewDynamicSelectableTextViewBindingIsEnabledMessageCompanion.ColorUtilsCompanion);
    }

    public final void setLoading(boolean z) {
        int i = 2 % 2;
        this.isLoading = z;
        if (z) {
            int i2 = FlutterError + 35;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.binding.IsEnabledMessageCompanion.setVisibility(1);
            } else {
                this.binding.IsEnabledMessageCompanion.setVisibility(0);
            }
            this.binding.IsEnabledMessage.setVisibility(4);
            return;
        }
        this.binding.IsEnabledMessageCompanion.setVisibility(4);
        this.binding.IsEnabledMessage.setVisibility(0);
        int i3 = FlutterError + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void setText(String value) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(value, "");
            this.binding.IsEnabledMessage.setText(value);
            throw null;
        }
        Intrinsics.checkNotNullParameter(value, "");
        this.binding.IsEnabledMessage.setText(value);
        int i3 = ColorUtils + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 99 / 0;
        }
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.binding.IsEnabledMessage.getText().toString();
        }
        this.binding.IsEnabledMessage.getText().toString();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void showProgress() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.binding.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            int i3 = 7 / 0;
        } else {
            this.binding.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }
        int i4 = FlutterError + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void dismissProgress() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.binding.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final void setSelected(boolean selected) {
        int i = 2 % 2;
        setLoading(false);
        if (isSelected() != selected) {
            super.setSelected(selected);
            if (!selected) {
                TextView textView = this.binding.IsEnabledMessage;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                ConstraintLayout constraintLayout = this.binding.ColorUtilsCompanion;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                constraintLayout.setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                TextView textView2 = this.binding.IsEnabledMessage;
                Intrinsics.checkNotNullExpressionValue(textView2, "");
                ViewExtensionsKt.IsEnabledMessage(textView2, 1.0f, SpringAnimationType.IsEnabledMessageCompanion);
                TextView textView3 = this.binding.IsEnabledMessage;
                Intrinsics.checkNotNullExpressionValue(textView3, "");
                ViewExtensionsKt.IsEnabledMessage(textView3, 1.0f, SpringAnimationType.ToggleMessageCompanion);
                return;
            }
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            TextView textView4 = this.binding.IsEnabledMessage;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            textView4.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context3, Integer.valueOf(R.color.WakelockPlusApiCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            ConstraintLayout constraintLayout2 = this.binding.ColorUtilsCompanion;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            constraintLayout2.setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context4, Integer.valueOf(R.color.ToggleMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            TextView textView5 = this.binding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(textView5, "");
            ViewExtensionsKt.IsEnabledMessage(textView5, 1.1f, SpringAnimationType.IsEnabledMessageCompanion);
            TextView textView6 = this.binding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(textView6, "");
            ViewExtensionsKt.IsEnabledMessage(textView6, 1.1f, SpringAnimationType.ToggleMessageCompanion);
            int i4 = FlutterError + 105;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final boolean isLoading() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            z = this.isLoading;
            int i4 = 45 / 0;
        } else {
            z = this.isLoading;
        }
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }
}
