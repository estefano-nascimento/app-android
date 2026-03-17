package com.xpinc.soma.cards.account.sm;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardAccountSmErrorBinding;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR:\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&"}, d2 = {"Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSMError;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "FlutterError", "I", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountSmErrorBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountSmErrorBinding;", "", "value", "errorText", "Ljava/lang/String;", "getErrorText", "()Ljava/lang/String;", "setErrorText", "(Ljava/lang/String;)V", "errorIcon", "Ljava/lang/Integer;", "getErrorIcon", "()Ljava/lang/Integer;", "setErrorIcon", "(Ljava/lang/Integer;)V", "Lkotlin/Function0;", "", "retryCallback", "Lkotlin/jvm/functions/Function0;", "getRetryCallback", "()Lkotlin/jvm/functions/Function0;", "setRetryCallback", "(Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardAccountSMError extends ConstraintLayout {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaCardAccountSmErrorBinding FlutterError;
    private Integer errorIcon;
    private String errorText;
    private Function0<Unit> retryCallback;

    public /* synthetic */ SomaCardAccountSMError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        int dimension = (int) getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.ColorUtilsCompanion = dimension;
        SomaCardAccountSmErrorBinding somaCardAccountSmErrorBindingFlutterError = SomaCardAccountSmErrorBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCardAccountSmErrorBindingFlutterError, "");
        this.FlutterError = somaCardAccountSmErrorBindingFlutterError;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        setPadding(dimension, dimension, dimension, dimension);
    }

    public final void setErrorText(String str) {
        this.errorText = str;
        SomaTextView somaTextView = this.FlutterError.ColorUtils;
        String str2 = str;
        somaTextView.setText(str2);
        somaTextView.setContentDescription(str2);
    }

    public final void setErrorIcon(Integer num) {
        int iIntValue;
        this.errorIcon = num;
        if (num == null || (iIntValue = num.intValue()) == 0) {
            return;
        }
        this.FlutterError.FlutterError.setImageDrawable(ContextCompat.getDrawable(getContext(), iIntValue));
    }

    public final void setRetryCallback(final Function0<Unit> function0) {
        this.retryCallback = function0;
        if (function0 != null) {
            AppCompatImageView appCompatImageView = this.FlutterError.FlutterError;
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.account.sm.SomaCardAccountSMError$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaCardAccountSMError.ColorUtilsCompanion(function0, view);
                }
            });
            appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0));
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final Function0<Unit> getRetryCallback() {
        return this.retryCallback;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public final Integer getErrorIcon() {
        return this.errorIcon;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
