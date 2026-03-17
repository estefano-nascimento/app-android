package com.xpinc.soma.donutchart;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.donutchart.databinding.ViewSomaWalletDonutChartBinding;
import com.xpinc.soma.donutchart.databinding.ViewSomaWalletDonutChartErrorBinding;
import com.xpinc.soma.donutchart.databinding.ViewSomaWalletDonutChartSkeletonBinding;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u00020\u00148\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00102\u001a\u0002002\u0006\u00101\u001a\u0002008\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010?\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0012\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010D\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0012\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR*\u0010G\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0012\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR*\u0010J\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0012\u001a\u0004\bK\u0010A\"\u0004\bL\u0010CR\"\u0010M\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u0012\u001a\u0004\bN\u0010A\"\u0004\bO\u0010CR*\u0010P\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0012\u001a\u0004\bQ\u0010A\"\u0004\bR\u0010CR*\u0010S\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010\u0012\u001a\u0004\bT\u0010A\"\u0004\bU\u0010CR*\u0010V\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010\u0012\u001a\u0004\bW\u0010A\"\u0004\bX\u0010CR*\u0010Y\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010\u0012\u001a\u0004\bZ\u0010A\"\u0004\b[\u0010CR\"\u0010]\u001a\u00020\\8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010c\u001a\u00020\\8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010^\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR\"\u0010f\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010\u0012\u001a\u0004\bg\u0010A\"\u0004\bh\u0010CR\"\u0010i\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010\u0012\u001a\u0004\bj\u0010A\"\u0004\bk\u0010CR\"\u0010l\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0012\u001a\u0004\bm\u0010A\"\u0004\bn\u0010CR\"\u0010o\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010:\u001a\u0004\bp\u0010<\"\u0004\bq\u0010>R\"\u0010r\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010:\u001a\u0004\bs\u0010<\"\u0004\bt\u0010>R*\u0010v\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010u8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R*\u0010|\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010u8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010w\u001a\u0004\b}\u0010y\"\u0004\b~\u0010{R$\u0010\u007f\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010:\u001a\u0005\b\u0080\u0001\u0010<\"\u0005\b\u0081\u0001\u0010>R0\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0082\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u0089\u0001\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010:\u001a\u0005\b\u008a\u0001\u0010<\"\u0005\b\u008b\u0001\u0010>R\u0018\u0010\u0011\u001a\u00030\u008c\u00018\u0002@CX\u0083\f¢\u0006\u0007\n\u0005\b\u0013\u0010\u008d\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001"}, d2 = {"Lcom/xpinc/soma/donutchart/SomaWalletDonutChart;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/donutchart/SomaWalletDonutChartVO;", "chartData", "", "setWalletChartData", "(Lcom/xpinc/soma/donutchart/SomaWalletDonutChartVO;)V", "IsEnabledMessage", "I", "ColorUtilsCompanion", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartBinding;", "regularBinding", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartBinding;", "getRegularBinding", "()Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartBinding;", "setRegularBinding", "(Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartBinding;)V", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartSkeletonBinding;", "skeletonBinding", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartSkeletonBinding;", "getSkeletonBinding", "()Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartSkeletonBinding;", "setSkeletonBinding", "(Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartSkeletonBinding;)V", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartErrorBinding;", "errorBinding", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartErrorBinding;", "getErrorBinding", "()Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartErrorBinding;", "setErrorBinding", "(Lcom/xpinc/soma/donutchart/databinding/ViewSomaWalletDonutChartErrorBinding;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "riskLabel", "Ljava/lang/String;", "getRiskLabel", "()Ljava/lang/String;", "setRiskLabel", "(Ljava/lang/String;)V", "mainTextColor", "getMainTextColor", "()I", "setMainTextColor", "(I)V", "secondaryTextColor", "getSecondaryTextColor", "setSecondaryTextColor", "riskValueBackground", "getRiskValueBackground", "setRiskValueBackground", "riskValueBackgroundTint", "getRiskValueBackgroundTint", "setRiskValueBackgroundTint", "profitabilityIconColorDefault", "getProfitabilityIconColorDefault", "setProfitabilityIconColorDefault", "buttonTextColor", "getButtonTextColor", "setButtonTextColor", "buttonIconColor", "getButtonIconColor", "setButtonIconColor", "profitabilityDividerColor", "getProfitabilityDividerColor", "setProfitabilityDividerColor", "buttonIcon", "getButtonIcon", "setButtonIcon", "", "valueTextLargeSize", CoreConstants.Wrapper.Type.FLUTTER, "getValueTextLargeSize", "()F", "setValueTextLargeSize", "(F)V", "valueTextSmallSize", "getValueTextSmallSize", "setValueTextSmallSize", "startLargeTextAfter", "getStartLargeTextAfter", "setStartLargeTextAfter", "errorIconColor", "getErrorIconColor", "setErrorIconColor", "errorIcon", "getErrorIcon", "setErrorIcon", "errorMessage", "getErrorMessage", "setErrorMessage", "errorMessageAccessibility", "getErrorMessageAccessibility", "setErrorMessageAccessibility", "Lkotlin/Function0;", "onErrorClicked", "Lkotlin/jvm/functions/Function0;", "getOnErrorClicked", "()Lkotlin/jvm/functions/Function0;", "setOnErrorClicked", "(Lkotlin/jvm/functions/Function0;)V", "onButtonClicked", "getOnButtonClicked", "setOnButtonClicked", "walletLoadingContentDescription", "getWalletLoadingContentDescription", "setWalletLoadingContentDescription", "", "colorSequence", "Ljava/util/List;", "getColorSequence", "()Ljava/util/List;", "setColorSequence", "(Ljava/util/List;)V", "amountHidePrefix", "getAmountHidePrefix", "setAmountHidePrefix", "", "Z", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/donutchart/SomaWalletDonutChartVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaWalletDonutChart extends ConstraintLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    private SomaWalletDonutChartVO IsEnabledMessageCompanion;
    private String amountHidePrefix;
    private int buttonIcon;
    private int buttonIconColor;
    private int buttonTextColor;
    private List<Integer> colorSequence;
    private StateComponent.State currentState;
    public View currentView;
    public ViewSomaWalletDonutChartErrorBinding errorBinding;
    private int errorIcon;
    private int errorIconColor;
    private String errorMessage;
    private String errorMessageAccessibility;
    private int mainTextColor;
    private Function0<Unit> onButtonClicked;
    private Function0<Unit> onErrorClicked;
    private int profitabilityDividerColor;
    private int profitabilityIconColorDefault;
    public ViewSomaWalletDonutChartBinding regularBinding;
    private String riskLabel;
    private int riskValueBackground;
    private int riskValueBackgroundTint;
    private int secondaryTextColor;
    public ViewSomaWalletDonutChartSkeletonBinding skeletonBinding;
    private int startLargeTextAfter;
    private float valueTextLargeSize;
    private float valueTextSmallSize;
    private String walletLoadingContentDescription;

    public /* synthetic */ SomaWalletDonutChart(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaWalletDonutChart(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = i2;
        this.currentState = StateComponent.State.WakelockPlusApi;
        this.riskLabel = ContextExtensionKt.IsEnabledMessage(context);
        this.errorMessage = ContextExtensionKt.IsEnabledMessage(context);
        this.errorMessageAccessibility = ContextExtensionKt.IsEnabledMessage(context);
        this.walletLoadingContentDescription = ContextExtensionKt.IsEnabledMessage(context);
        this.colorSequence = CollectionsKt.emptyList();
        this.amountHidePrefix = ContextExtensionKt.IsEnabledMessage(context);
        this.IsEnabledMessage = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatActions, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setMainTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatMediaKeyAction, this.mainTextColor));
        setSecondaryTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2, this.secondaryTextColor));
        setButtonTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomActionBuilder, this.buttonTextColor));
        setButtonIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompat, this.buttonIconColor));
        setButtonIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ParcelableVolumeInfo1, this.buttonIcon));
        setRiskValueBackgroundTint(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver_Parcel, this.riskValueBackgroundTint));
        setRiskValueBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IResultReceiver, this.riskValueBackground));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiverStubProxy);
        this.riskLabel = string == null ? this.riskLabel : string;
        this.valueTextLargeSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IResultReceiverStub, (int) this.valueTextLargeSize);
        this.valueTextSmallSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IResultReceiver2StubProxy, (int) this.valueTextSmallSize);
        this.startLargeTextAfter = typedArrayObtainStyledAttributes.getInt(R.styleable.IResultReceiverDefault, this.startLargeTextAfter);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatShuffleMode);
        this.walletLoadingContentDescription = string2 == null ? this.walletLoadingContentDescription : string2;
        setProfitabilityDividerColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatRepeatMode, this.profitabilityDividerColor));
        this.errorIcon = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatApi22Impl, this.errorIcon);
        this.errorIconColor = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction, this.errorIconColor);
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatCustomAction1);
        this.errorMessage = string3 == null ? this.errorMessage : string3;
        String string4 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatBuilder);
        this.errorMessageAccessibility = string4 == null ? this.errorMessageAccessibility : string4;
        String string5 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatState);
        this.amountHidePrefix = string5 == null ? this.amountHidePrefix : string5;
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public final ViewSomaWalletDonutChartBinding getRegularBinding() {
        ViewSomaWalletDonutChartBinding viewSomaWalletDonutChartBinding = this.regularBinding;
        if (viewSomaWalletDonutChartBinding != null) {
            return viewSomaWalletDonutChartBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final ViewSomaWalletDonutChartSkeletonBinding getSkeletonBinding() {
        ViewSomaWalletDonutChartSkeletonBinding viewSomaWalletDonutChartSkeletonBinding = this.skeletonBinding;
        if (viewSomaWalletDonutChartSkeletonBinding != null) {
            return viewSomaWalletDonutChartSkeletonBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final ViewSomaWalletDonutChartErrorBinding getErrorBinding() {
        ViewSomaWalletDonutChartErrorBinding viewSomaWalletDonutChartErrorBinding = this.errorBinding;
        if (viewSomaWalletDonutChartErrorBinding != null) {
            return viewSomaWalletDonutChartErrorBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final View getCurrentView() {
        View view = this.currentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void setMainTextColor(final int i) {
        this.mainTextColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.IsEnabledMessageCompanion(this.ColorUtils, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setSecondaryTextColor(final int i) {
        this.secondaryTextColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setRiskValueBackground(final int i) {
        this.riskValueBackground = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.FlutterError(this.FlutterError, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setRiskValueBackgroundTint(final int i) {
        this.riskValueBackgroundTint = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.WakelockPlusApi(this.IsEnabledMessageCompanion, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setButtonTextColor(final int i) {
        this.buttonTextColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.ColorUtilsCompanion(this.IsEnabledMessageCompanion, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setButtonIconColor(final int i) {
        this.buttonIconColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.IsEnabledMessage(this.ColorUtils, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setProfitabilityDividerColor(final int i) {
        this.profitabilityDividerColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.ColorUtils(this.ColorUtils, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setButtonIcon(final int i) {
        this.buttonIcon = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaWalletDonutChart.Messages_gKt(this.FlutterError, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setWalletChartData(SomaWalletDonutChartVO chartData) {
        Intrinsics.checkNotNullParameter(chartData, "");
        this.IsEnabledMessageCompanion = chartData;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        somaWalletDonutChart.getRegularBinding().ColorUtilsCompanion.setIconColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(SomaWalletDonutChart somaWalletDonutChart) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        if (somaWalletDonutChart.IsEnabledMessage) {
            SomaHideableTextView somaHideableTextView = somaWalletDonutChart.getRegularBinding().WakelockPlusApiCompanioncodec2;
            Intrinsics.checkNotNullExpressionValue(somaHideableTextView, "");
            somaHideableTextView.setPrefix(null);
            somaHideableTextView.setHide(false);
            somaHideableTextView.setTextColor(somaWalletDonutChart.mainTextColor);
            somaHideableTextView.setText(somaHideableTextView.getCurrentText());
            SomaHideableTextView somaHideableTextView2 = somaWalletDonutChart.getRegularBinding().ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaHideableTextView2, "");
            somaHideableTextView2.setPrefix(null);
            somaHideableTextView2.setHide(false);
            somaHideableTextView2.setTextColor(somaWalletDonutChart.mainTextColor);
            somaHideableTextView2.setText(somaHideableTextView2.getCurrentText());
        } else {
            SomaHideableTextView somaHideableTextView3 = somaWalletDonutChart.getRegularBinding().WakelockPlusApiCompanioncodec2;
            Intrinsics.checkNotNullExpressionValue(somaHideableTextView3, "");
            somaHideableTextView3.setPrefix(somaWalletDonutChart.amountHidePrefix);
            somaHideableTextView3.setHide(true);
            SomaHideableTextView somaHideableTextView4 = somaWalletDonutChart.getRegularBinding().ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaHideableTextView4, "");
            somaHideableTextView4.setPrefix(somaWalletDonutChart.amountHidePrefix);
            somaHideableTextView4.setHide(true);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtils(SomaWalletDonutChart somaWalletDonutChart, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
            Function0<Unit> function0 = somaWalletDonutChart.onErrorClicked;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaWalletDonutChart somaWalletDonutChart, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
            Function0<Unit> function0 = somaWalletDonutChart.onButtonClicked;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit FlutterError(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        somaWalletDonutChart.getRegularBinding().WakelockPlusApiCodec.setBackgroundResource(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        ViewSomaWalletDonutChartBinding regularBinding = somaWalletDonutChart.getRegularBinding();
        regularBinding.WakelockPlusApiCompanioncodec2.setHideableTextViewHiddenTextColor(i);
        regularBinding.WakelockPlusApiCompanioncodec2.setTextColor(i);
        regularBinding.WakelockPlusApiCodec.setTextColor(i);
        regularBinding.ToggleMessageCompanion.setHideableTextViewHiddenTextColor(i);
        regularBinding.ToggleMessageCompanion.setTextColor(i);
        regularBinding.WakelockPlusApiCompanion.setTextColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        somaWalletDonutChart.getRegularBinding().ColorUtilsCompanion.setTextColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        somaWalletDonutChart.getRegularBinding().Messages_gKt.setBackgroundColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApi(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        Drawable background = somaWalletDonutChart.getRegularBinding().WakelockPlusApiCodec.getBackground();
        if (background != null) {
            background.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit Messages_gKt(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        somaWalletDonutChart.getRegularBinding().ColorUtilsCompanion.setIconResource(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(SomaWalletDonutChart somaWalletDonutChart, int i) {
        Intrinsics.checkNotNullParameter(somaWalletDonutChart, "");
        ViewSomaWalletDonutChartBinding regularBinding = somaWalletDonutChart.getRegularBinding();
        regularBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setTextColor(i);
        regularBinding.ToggleMessage.setTextColor(i);
        regularBinding.ColorUtils.setTextColor(i);
        regularBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setTextColor(i);
        return Unit.INSTANCE;
    }

    public final void setCurrentState(StateComponent.State state) {
        int color;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                setRegularBinding(ViewSomaWalletDonutChartBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.ColorUtilsCompanion)), this));
                SomaWalletDonutChartVO somaWalletDonutChartVO = this.IsEnabledMessageCompanion;
                if (somaWalletDonutChartVO == null) {
                    ViewExtentionKt.IsEnabledMessageCompanion(this);
                    return;
                }
                this.IsEnabledMessage = this.IsEnabledMessage;
                Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SomaWalletDonutChart.FlutterError(this.ColorUtils);
                    }
                };
                if (this.regularBinding != null) {
                    function0.invoke();
                }
                setMainTextColor(this.mainTextColor);
                setSecondaryTextColor(this.secondaryTextColor);
                setRiskValueBackground(this.riskValueBackground);
                setRiskValueBackgroundTint(this.riskValueBackgroundTint);
                setButtonTextColor(this.buttonTextColor);
                setButtonIconColor(this.buttonIconColor);
                setButtonIcon(this.buttonIcon);
                setProfitabilityDividerColor(this.profitabilityDividerColor);
                getRegularBinding().IsEnabledMessage.setSegments(somaWalletDonutChartVO.FlutterError);
                this.colorSequence = getRegularBinding().IsEnabledMessage.getColorSequence();
                SomaWalletTitleVO somaWalletTitleVO = somaWalletDonutChartVO.IsEnabledMessage;
                ViewSomaWalletDonutChartBinding regularBinding = getRegularBinding();
                regularBinding.ColorUtils.setText(somaWalletTitleVO.ColorUtilsCompanion);
                regularBinding.WakelockPlusApiCompanioncodec2.setCurrentText(somaWalletTitleVO.IsEnabledMessageCompanion);
                regularBinding.WakelockPlusApiCompanioncodec2.setText(somaWalletTitleVO.IsEnabledMessageCompanion);
                regularBinding.WakelockPlusApiCompanioncodec2.setTextSize(0, somaWalletTitleVO.IsEnabledMessageCompanion.length() <= this.startLargeTextAfter ? this.valueTextLargeSize : this.valueTextSmallSize);
                SomaHideableTextView somaHideableTextView = regularBinding.WakelockPlusApiCompanioncodec2;
                Intrinsics.checkNotNullExpressionValue(somaHideableTextView, "");
                Intrinsics.checkNotNullParameter(somaWalletTitleVO, "");
                String string = getContext().getString(R.string.WakelockPlusApi);
                Intrinsics.checkNotNullExpressionValue(string, "");
                String str = String.format(string, Arrays.copyOf(new Object[]{somaWalletTitleVO.ColorUtilsCompanion, somaWalletTitleVO.IsEnabledMessageCompanion}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "");
                AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaHideableTextView, false, false, str, 3);
                SomaWalletProfitabilityVO somaWalletProfitabilityVO = somaWalletDonutChartVO.ColorUtilsCompanion;
                ViewSomaWalletDonutChartBinding regularBinding2 = getRegularBinding();
                if (somaWalletProfitabilityVO != null) {
                    regularBinding2.ToggleMessage.setText(somaWalletProfitabilityVO.ColorUtils);
                    regularBinding2.ToggleMessageCompanion.setCurrentText(somaWalletProfitabilityVO.FlutterError);
                    regularBinding2.ToggleMessageCompanion.setText(somaWalletProfitabilityVO.FlutterError);
                    regularBinding2.WakelockPlusApiCompanion.setText(somaWalletProfitabilityVO.IsEnabledMessage);
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, somaWalletProfitabilityVO.ColorUtilsCompanion.ColorUtilsCompanion);
                    if (iIsEnabledMessageCompanion != 0) {
                        regularBinding2.WakelockPlusApi.setImageResource(iIsEnabledMessageCompanion);
                        SomaWalletProfitabilityIconVO somaWalletProfitabilityIconVO = somaWalletProfitabilityVO.ColorUtilsCompanion;
                        Intrinsics.checkNotNullParameter(somaWalletProfitabilityIconVO, "");
                        String str2 = somaWalletProfitabilityIconVO.ColorUtils;
                        if (str2 != null) {
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "");
                            Context context3 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "");
                            color = ContextExtensionKt.ColorUtilsCompanion(context2, ContextExtensionKt.ColorUtilsCompanion(context3, str2));
                        } else {
                            String str3 = somaWalletProfitabilityIconVO.FlutterError;
                            color = str3 != null ? Color.parseColor(str3) : this.profitabilityIconColorDefault;
                        }
                        ImageView imageView = regularBinding2.WakelockPlusApi;
                        Intrinsics.checkNotNullExpressionValue(imageView, "");
                        ImageViewExtensionsKt.IsEnabledMessage(imageView, color);
                    }
                    SomaTextView somaTextView = regularBinding2.ToggleMessage;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    Intrinsics.checkNotNullParameter(somaWalletProfitabilityVO, "");
                    String string2 = getContext().getString(R.string.ColorUtils);
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    String str4 = String.format(string2, Arrays.copyOf(new Object[]{somaWalletProfitabilityVO.ColorUtils, somaWalletProfitabilityVO.FlutterError, somaWalletProfitabilityVO.IsEnabledMessage}, 3));
                    Intrinsics.checkNotNullExpressionValue(str4, "");
                    AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, false, false, str4, 3);
                    SomaTextView somaTextView2 = regularBinding2.ToggleMessage;
                    Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                    ViewExtentionKt.FlutterError(somaTextView2);
                    LinearLayout linearLayout = regularBinding2.FlutterError;
                    Intrinsics.checkNotNullExpressionValue(linearLayout, "");
                    ViewExtentionKt.FlutterError(linearLayout);
                } else {
                    SomaTextView somaTextView3 = regularBinding2.ToggleMessage;
                    Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
                    ViewExtentionKt.IsEnabledMessageCompanion(somaTextView3);
                    LinearLayout linearLayout2 = regularBinding2.FlutterError;
                    Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
                    ViewExtentionKt.IsEnabledMessageCompanion(linearLayout2);
                }
                String str5 = somaWalletDonutChartVO.IsEnabledMessageCompanion;
                LinkText linkText = getRegularBinding().ColorUtilsCompanion;
                linkText.setText(str5);
                linkText.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SomaWalletDonutChart.IsEnabledMessage(this.FlutterError, view);
                    }
                });
                String str6 = str5;
                if (str6 == null || StringsKt.isBlank(str6)) {
                    Intrinsics.checkNotNull(linkText);
                    ViewExtentionKt.IsEnabledMessageCompanion(linkText);
                } else {
                    Intrinsics.checkNotNull(linkText);
                    ViewExtentionKt.FlutterError(linkText);
                }
                String str7 = somaWalletDonutChartVO.ColorUtils;
                ViewSomaWalletDonutChartBinding regularBinding3 = getRegularBinding();
                String str8 = str7;
                regularBinding3.WakelockPlusApiCompanionExternalSyntheticLambda1.setText(str8);
                if (str8 != null && !StringsKt.isBlank(str8)) {
                    SomaTextView somaTextView4 = regularBinding3.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
                    ViewExtentionKt.FlutterError(somaTextView4);
                } else {
                    SomaTextView somaTextView5 = regularBinding3.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    Intrinsics.checkNotNullExpressionValue(somaTextView5, "");
                    ViewExtentionKt.IsEnabledMessageCompanion(somaTextView5);
                }
                SomaWalletRiskVO somaWalletRiskVO = somaWalletDonutChartVO.WakelockPlusApi;
                if (somaWalletRiskVO != null) {
                    String str9 = somaWalletRiskVO.ColorUtilsCompanion;
                    if (str9 == null) {
                        str9 = this.riskLabel;
                    }
                    getRegularBinding().WakelockPlusApiCompanionExternalSyntheticLambda0.setText(str9);
                    getRegularBinding().WakelockPlusApiCodec.setText(somaWalletRiskVO.IsEnabledMessage);
                    LinearLayout linearLayout3 = getRegularBinding().ArtificialStackFrames;
                    Intrinsics.checkNotNullExpressionValue(linearLayout3, "");
                    String str10 = somaWalletRiskVO.IsEnabledMessage;
                    Intrinsics.checkNotNullParameter(str9, "");
                    Intrinsics.checkNotNullParameter(str10, "");
                    String string3 = getContext().getString(R.string.IsEnabledMessage);
                    Intrinsics.checkNotNullExpressionValue(string3, "");
                    String str11 = String.format(string3, Arrays.copyOf(new Object[]{str9, str10}, 2));
                    Intrinsics.checkNotNullExpressionValue(str11, "");
                    AccessibilityExtensionsKt.IsEnabledMessageCompanion(linearLayout3, false, false, str11, 3);
                    LinearLayout linearLayout4 = getRegularBinding().ArtificialStackFrames;
                    Intrinsics.checkNotNullExpressionValue(linearLayout4, "");
                    ViewExtentionKt.FlutterError(linearLayout4);
                } else {
                    LinearLayout linearLayout5 = getRegularBinding().ArtificialStackFrames;
                    Intrinsics.checkNotNullExpressionValue(linearLayout5, "");
                    ViewExtentionKt.IsEnabledMessageCompanion(linearLayout5);
                }
                ViewExtentionKt.FlutterError(this);
                return;
            case 2:
                setSkeletonBinding(ViewSomaWalletDonutChartSkeletonBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.ColorUtilsCompanion)), this));
                ConstraintLayout constraintLayout = getSkeletonBinding().ColorUtils;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
                AccessibilityExtensionsKt.IsEnabledMessageCompanion(constraintLayout, false, false, this.walletLoadingContentDescription, 3);
                ViewExtentionKt.FlutterError(this);
                return;
            case 3:
                setErrorBinding(ViewSomaWalletDonutChartErrorBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.ColorUtilsCompanion)), this));
                ViewSomaWalletDonutChartErrorBinding errorBinding = getErrorBinding();
                errorBinding.IsEnabledMessage.setText(this.errorMessage);
                errorBinding.IsEnabledMessage.setTextColor(this.secondaryTextColor);
                errorBinding.IsEnabledMessageCompanion.setImageResource(this.errorIcon);
                ImageView imageView2 = errorBinding.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(imageView2, "");
                ImageViewExtensionsKt.IsEnabledMessage(imageView2, this.errorIconColor);
                LinearLayout linearLayout6 = errorBinding.FlutterError;
                Intrinsics.checkNotNullExpressionValue(linearLayout6, "");
                AccessibilityExtensionsKt.IsEnabledMessageCompanion(linearLayout6, false, true, this.errorMessageAccessibility, 1);
                errorBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.donutchart.SomaWalletDonutChart$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SomaWalletDonutChart.ColorUtils(this.IsEnabledMessage, view);
                    }
                });
                ViewExtentionKt.FlutterError(this);
                return;
            case 4:
            case 5:
            case 6:
                ViewExtentionKt.IsEnabledMessageCompanion(this);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setWalletLoadingContentDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.walletLoadingContentDescription = str;
    }

    public final void setValueTextSmallSize(float f) {
        this.valueTextSmallSize = f;
    }

    public final void setValueTextLargeSize(float f) {
        this.valueTextLargeSize = f;
    }

    public final void setStartLargeTextAfter(int i) {
        this.startLargeTextAfter = i;
    }

    public final void setSkeletonBinding(ViewSomaWalletDonutChartSkeletonBinding viewSomaWalletDonutChartSkeletonBinding) {
        Intrinsics.checkNotNullParameter(viewSomaWalletDonutChartSkeletonBinding, "");
        this.skeletonBinding = viewSomaWalletDonutChartSkeletonBinding;
    }

    public final void setRiskLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.riskLabel = str;
    }

    public final void setRegularBinding(ViewSomaWalletDonutChartBinding viewSomaWalletDonutChartBinding) {
        Intrinsics.checkNotNullParameter(viewSomaWalletDonutChartBinding, "");
        this.regularBinding = viewSomaWalletDonutChartBinding;
    }

    public final void setProfitabilityIconColorDefault(int i) {
        this.profitabilityIconColorDefault = i;
    }

    public final void setOnErrorClicked(Function0<Unit> function0) {
        this.onErrorClicked = function0;
    }

    public final void setOnButtonClicked(Function0<Unit> function0) {
        this.onButtonClicked = function0;
    }

    public final void setErrorMessageAccessibility(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.errorMessageAccessibility = str;
    }

    public final void setErrorMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.errorMessage = str;
    }

    public final void setErrorIconColor(int i) {
        this.errorIconColor = i;
    }

    public final void setErrorIcon(int i) {
        this.errorIcon = i;
    }

    public final void setErrorBinding(ViewSomaWalletDonutChartErrorBinding viewSomaWalletDonutChartErrorBinding) {
        Intrinsics.checkNotNullParameter(viewSomaWalletDonutChartErrorBinding, "");
        this.errorBinding = viewSomaWalletDonutChartErrorBinding;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final void setColorSequence(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.colorSequence = list;
    }

    public final void setAmountHidePrefix(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.amountHidePrefix = str;
    }

    public final String getWalletLoadingContentDescription() {
        return this.walletLoadingContentDescription;
    }

    public final float getValueTextSmallSize() {
        return this.valueTextSmallSize;
    }

    public final float getValueTextLargeSize() {
        return this.valueTextLargeSize;
    }

    public final int getStartLargeTextAfter() {
        return this.startLargeTextAfter;
    }

    public final int getSecondaryTextColor() {
        return this.secondaryTextColor;
    }

    public final int getRiskValueBackgroundTint() {
        return this.riskValueBackgroundTint;
    }

    public final int getRiskValueBackground() {
        return this.riskValueBackground;
    }

    public final String getRiskLabel() {
        return this.riskLabel;
    }

    public final int getProfitabilityIconColorDefault() {
        return this.profitabilityIconColorDefault;
    }

    public final int getProfitabilityDividerColor() {
        return this.profitabilityDividerColor;
    }

    public final Function0<Unit> getOnErrorClicked() {
        return this.onErrorClicked;
    }

    public final Function0<Unit> getOnButtonClicked() {
        return this.onButtonClicked;
    }

    public final int getMainTextColor() {
        return this.mainTextColor;
    }

    public final String getErrorMessageAccessibility() {
        return this.errorMessageAccessibility;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getErrorIconColor() {
        return this.errorIconColor;
    }

    public final int getErrorIcon() {
        return this.errorIcon;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final List<Integer> getColorSequence() {
        return this.colorSequence;
    }

    public final int getButtonTextColor() {
        return this.buttonTextColor;
    }

    public final int getButtonIconColor() {
        return this.buttonIconColor;
    }

    public final int getButtonIcon() {
        return this.buttonIcon;
    }

    public final String getAmountHidePrefix() {
        return this.amountHidePrefix;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaWalletDonutChart(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaWalletDonutChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaWalletDonutChart(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
