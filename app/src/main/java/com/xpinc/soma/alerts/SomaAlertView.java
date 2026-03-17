package com.xpinc.soma.alerts;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.xpinc.soma.alerts.databinding.SomaAlertBinding;
import com.xpinc.soma.analytics.SomaAnalyticsAction;
import com.xpinc.soma.analytics.SomaAnalyticsManager;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R*\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010 \u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%"}, d2 = {"Lcom/xpinc/soma/alerts/SomaAlertView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnCloseClickListener", "(Landroid/view/View$OnClickListener;)V", "Lcom/xpinc/soma/alerts/databinding/SomaAlertBinding;", "Lcom/xpinc/soma/alerts/databinding/SomaAlertBinding;", "", "value", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "", "analyticsEnabled", "Z", "getAnalyticsEnabled", "()Z", "setAnalyticsEnabled", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAlertView extends LinearLayout {
    private final SomaAlertBinding ColorUtilsCompanion;
    private boolean analyticsEnabled;
    private String message;
    private String type;

    public /* synthetic */ SomaAlertView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.FlutterError : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAlertView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAlertBinding somaAlertBindingIsEnabledMessageCompanion = SomaAlertBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAlertBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = somaAlertBindingIsEnabledMessageCompanion;
        this.type = "";
        this.message = "";
        this.analyticsEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.RatingCompatStarStyle, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaAlertBindingIsEnabledMessageCompanion.ColorUtils.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback, 0));
        somaAlertBindingIsEnabledMessageCompanion.IsEnabledMessage.setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.RatingCompat1, 0));
        somaAlertBindingIsEnabledMessageCompanion.FlutterError.setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaControllerCallbackStub, 0));
        AppCompatImageView appCompatImageView = somaAlertBindingIsEnabledMessageCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackDefault, 0));
        somaAlertBindingIsEnabledMessageCompanion.ColorUtilsCompanion.setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.RatingCompat, 0));
        AppCompatImageView appCompatImageView2 = somaAlertBindingIsEnabledMessageCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, typedArrayObtainStyledAttributes.getColor(R.styleable.RatingCompatStyle, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        SomaTextView somaTextView = somaAlertBindingIsEnabledMessageCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        AccessibilityExtensionsKt.ColorUtils(somaTextView);
        SomaTextView somaTextView2 = somaAlertBindingIsEnabledMessageCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView2, true, false, null, 6);
        AppCompatImageView appCompatImageView3 = somaAlertBindingIsEnabledMessageCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(appCompatImageView3, false, true, getResources().getString(R.string.ColorUtils), 1);
        ColorUtilsCompanion();
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.type = str;
        ColorUtilsCompanion();
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
        this.ColorUtilsCompanion.ColorUtils.setText(str);
        ColorUtilsCompanion();
    }

    public final void setAnalyticsEnabled(boolean z) {
        this.analyticsEnabled = z;
        ColorUtilsCompanion();
    }

    private final void ColorUtilsCompanion() {
        if (this.analyticsEnabled) {
            SomaAnalyticsManager.Companion companion = SomaAnalyticsManager.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaAnalyticsManager.Companion.FlutterError(context, "alerts", this.type, SomaAnalyticsAction.FlutterError, this.message);
        }
    }

    public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "");
        ViewParent parent = this.ColorUtilsCompanion.ColorUtilsCompanion.getParent();
        Intrinsics.checkNotNull(parent, "");
        ((ViewGroup) parent).setOnClickListener(onClickListener);
    }

    public final String getType() {
        return this.type;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getAnalyticsEnabled() {
        return this.analyticsEnabled;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAlertView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAlertView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAlertView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
