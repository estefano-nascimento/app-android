package com.xpinc.soma.cards.services;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardServiceErrorBinding;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR:\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0001@AX\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00188\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$"}, d2 = {"Lcom/xpinc/soma/cards/services/SomaCardServiceError;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/databinding/SomaCardServiceErrorBinding;", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardServiceErrorBinding;", "ColorUtils", "Lkotlin/Function0;", "", "value", "onRetryClickListener", "Lkotlin/jvm/functions/Function0;", "getOnRetryClickListener$cards_release", "()Lkotlin/jvm/functions/Function0;", "setOnRetryClickListener$cards_release", "(Lkotlin/jvm/functions/Function0;)V", "", "errorDescription", "Ljava/lang/String;", "getErrorDescription$cards_release", "()Ljava/lang/String;", "setErrorDescription$cards_release", "(Ljava/lang/String;)V", "errorIcon", "Ljava/lang/Integer;", "getErrorIcon$cards_release", "()Ljava/lang/Integer;", "setErrorIcon$cards_release", "(Ljava/lang/Integer;)V", "iconColor", "getIconColor$cards_release", "setIconColor$cards_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardServiceError extends LinearLayout {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaCardServiceErrorBinding ColorUtils;
    private String errorDescription;
    private Integer errorIcon;
    private Integer iconColor;
    private Function0<Unit> onRetryClickListener;

    public /* synthetic */ SomaCardServiceError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.WakelockPlusApiCompanionExternalSyntheticLambda0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, null, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaCardServiceErrorBinding somaCardServiceErrorBindingIsEnabledMessage = SomaCardServiceErrorBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(context, R.style.WakelockPlusApiCompanionExternalSyntheticLambda0)), this);
        Intrinsics.checkNotNullExpressionValue(somaCardServiceErrorBindingIsEnabledMessage, "");
        this.ColorUtils = somaCardServiceErrorBindingIsEnabledMessage;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.getDefaultViewModelCreationExtras, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setErrorDescription$cards_release(typedArrayObtainStyledAttributes.getString(R.styleable.getLastCustomNonConfigurationInstance));
        setErrorIcon$cards_release(Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.getLifecycle, 0)));
        setIconColor$cards_release(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.getFullyDrawnReporter, 0)));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setOnRetryClickListener$cards_release(final Function0<Unit> function0) {
        this.onRetryClickListener = function0;
        if (function0 != null) {
            setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.services.SomaCardServiceError$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaCardServiceError.IsEnabledMessageCompanion(function0, view);
                }
            });
        }
    }

    public final void setErrorIcon$cards_release(Integer num) {
        this.errorIcon = num;
        if (num != null) {
            this.ColorUtils.ColorUtils.setImageResource(num.intValue());
        }
    }

    public final void setIconColor$cards_release(Integer num) {
        this.iconColor = num;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatImageView appCompatImageView = this.ColorUtils.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, iIntValue);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setErrorDescription$cards_release(String str) {
        this.errorDescription = str;
        if (str == null) {
            str = getContext().getString(R.string.WakelockPlusApi);
            Intrinsics.checkNotNullExpressionValue(str, "");
        }
        this.ColorUtils.FlutterError.setText(str);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(this, false, true, str, 1);
    }

    public final Function0<Unit> getOnRetryClickListener$cards_release() {
        return this.onRetryClickListener;
    }

    /* JADX INFO: renamed from: getIconColor$cards_release, reason: from getter */
    public final Integer getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: getErrorIcon$cards_release, reason: from getter */
    public final Integer getErrorIcon() {
        return this.errorIcon;
    }

    /* JADX INFO: renamed from: getErrorDescription$cards_release, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
