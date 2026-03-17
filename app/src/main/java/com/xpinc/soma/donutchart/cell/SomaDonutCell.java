package com.xpinc.soma.donutchart.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.donutchart.R;
import com.xpinc.soma.donutchart.cell.model.SomaDonutCellVO;
import com.xpinc.soma.donutchart.databinding.SomaDonutCellErrorViewBinding;
import com.xpinc.soma.donutchart.databinding.SomaDonutCellSkeletonViewBinding;
import com.xpinc.soma.donutchart.databinding.SomaDonutCellViewBinding;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u00020\u00148\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020)8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0012\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010=\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0012\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R*\u0010@\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0012\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R*\u0010C\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0012\u001a\u0004\bD\u0010:\"\u0004\bE\u0010<R*\u0010F\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0012\u001a\u0004\bG\u0010:\"\u0004\bH\u0010<R*\u0010I\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0012\u001a\u0004\bJ\u0010:\"\u0004\bK\u0010<R\"\u0010L\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0012\u001a\u0004\bM\u0010:\"\u0004\bN\u0010<R\"\u0010P\u001a\u00020O8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR*\u0010W\u001a\u00020V2\u0006\u0010*\u001a\u00020V8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R*\u0010]\u001a\u00020V2\u0006\u0010*\u001a\u00020V8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010X\u001a\u0004\b^\u0010Z\"\u0004\b_\u0010\\R*\u0010`\u001a\u00020V2\u0006\u0010*\u001a\u00020V8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010X\u001a\u0004\ba\u0010Z\"\u0004\bb\u0010\\R*\u0010c\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010\u0012\u001a\u0004\bd\u0010:\"\u0004\be\u0010<R\"\u0010f\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010\u0012\u001a\u0004\bg\u0010:\"\u0004\bh\u0010<R\"\u0010i\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010\u0012\u001a\u0004\bj\u0010:\"\u0004\bk\u0010<R\"\u0010l\u001a\u00020O8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010Q\u001a\u0004\bm\u0010S\"\u0004\bn\u0010UR\"\u0010o\u001a\u00020O8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010Q\u001a\u0004\bp\u0010S\"\u0004\bq\u0010UR\"\u0010r\u001a\u00020O8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010Q\u001a\u0004\bs\u0010S\"\u0004\bt\u0010UR*\u0010v\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010u8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R*\u0010|\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010u8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010w\u001a\u0004\b}\u0010y\"\u0004\b~\u0010{R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001"}, d2 = {"Lcom/xpinc/soma/donutchart/cell/SomaDonutCell;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellVO;", "donutCell", "", "setDonutCellData", "(Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellVO;)V", "FlutterError", "I", "ColorUtils", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellViewBinding;", "regularBinding", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellViewBinding;", "getRegularBinding", "()Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellViewBinding;", "setRegularBinding", "(Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellViewBinding;)V", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellSkeletonViewBinding;", "skeletonBinding", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellSkeletonViewBinding;", "getSkeletonBinding", "()Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellSkeletonViewBinding;", "setSkeletonBinding", "(Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellSkeletonViewBinding;)V", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellErrorViewBinding;", "errorBinding", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellErrorViewBinding;", "getErrorBinding", "()Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellErrorViewBinding;", "setErrorBinding", "(Lcom/xpinc/soma/donutchart/databinding/SomaDonutCellErrorViewBinding;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "contentBackground", "getContentBackground", "()I", "setContentBackground", "(I)V", "mainTextColor", "getMainTextColor", "setMainTextColor", "secondaryTextColor", "getSecondaryTextColor", "setSecondaryTextColor", "profitabilitySeparatorColor", "getProfitabilitySeparatorColor", "setProfitabilitySeparatorColor", "riskValueBackground", "getRiskValueBackground", "setRiskValueBackground", "riskValueBackgroundTint", "getRiskValueBackgroundTint", "setRiskValueBackgroundTint", "profitabilityIconColorDefault", "getProfitabilityIconColorDefault", "setProfitabilityIconColorDefault", "", "riskLabel", "Ljava/lang/String;", "getRiskLabel", "()Ljava/lang/String;", "setRiskLabel", "(Ljava/lang/String;)V", "", "chartBaseLineWith", CoreConstants.Wrapper.Type.FLUTTER, "getChartBaseLineWith", "()F", "setChartBaseLineWith", "(F)V", "chartLineWith", "getChartLineWith", "setChartLineWith", "chartMargin", "getChartMargin", "setChartMargin", "chartBaseLineColor", "getChartBaseLineColor", "setChartBaseLineColor", "errorIconColor", "getErrorIconColor", "setErrorIconColor", "errorIcon", "getErrorIcon", "setErrorIcon", "errorMessage", "getErrorMessage", "setErrorMessage", "errorMessageAccessibility", "getErrorMessageAccessibility", "setErrorMessageAccessibility", "cellSkeletonAccessibility", "getCellSkeletonAccessibility", "setCellSkeletonAccessibility", "Lkotlin/Function0;", "onErrorClicked", "Lkotlin/jvm/functions/Function0;", "getOnErrorClicked", "()Lkotlin/jvm/functions/Function0;", "setOnErrorClicked", "(Lkotlin/jvm/functions/Function0;)V", "onCardClicked", "getOnCardClicked", "setOnCardClicked", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDonutCell extends ConstraintLayout implements StateComponent {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SomaDonutCellVO FlutterError;
    private String cellSkeletonAccessibility;
    private int chartBaseLineColor;
    private float chartBaseLineWith;
    private float chartLineWith;
    private float chartMargin;
    private int contentBackground;
    private StateComponent.State currentState;
    public View currentView;
    public SomaDonutCellErrorViewBinding errorBinding;
    private int errorIcon;
    private int errorIconColor;
    private String errorMessage;
    private String errorMessageAccessibility;
    private int mainTextColor;
    private Function0<Unit> onCardClicked;
    private Function0<Unit> onErrorClicked;
    private int profitabilityIconColorDefault;
    private int profitabilitySeparatorColor;
    public SomaDonutCellViewBinding regularBinding;
    private String riskLabel;
    private int riskValueBackground;
    private int riskValueBackgroundTint;
    private int secondaryTextColor;
    public SomaDonutCellSkeletonViewBinding skeletonBinding;

    public /* synthetic */ SomaDonutCell(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.FlutterError : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaDonutCell(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = i2;
        this.currentState = StateComponent.State.WakelockPlusApi;
        this.riskLabel = ContextExtensionKt.IsEnabledMessage(context);
        this.errorMessage = ContextExtensionKt.IsEnabledMessage(context);
        this.errorMessageAccessibility = ContextExtensionKt.IsEnabledMessage(context);
        this.cellSkeletonAccessibility = ContextExtensionKt.IsEnabledMessage(context);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatCallbackMessageHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.contentBackground = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallback, this.contentBackground);
        setMainTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, this.mainTextColor));
        setSecondaryTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, this.secondaryTextColor));
        setProfitabilitySeparatorColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImpl, this.profitabilitySeparatorColor));
        setRiskValueBackgroundTint(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatPlaybackInfo, this.riskValueBackgroundTint));
        this.profitabilityIconColorDefault = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, this.profitabilityIconColorDefault);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControls);
        this.riskLabel = string == null ? this.riskLabel : string;
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSession_Parcel);
        this.errorMessage = string2 == null ? this.errorMessage : string2;
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompat);
        this.errorMessageAccessibility = string3 == null ? this.errorMessageAccessibility : string3;
        setRiskValueBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplBase, this.riskValueBackground));
        setChartBaseLineWith(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompat, this.chartBaseLineWith));
        setChartLineWith(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi24, this.chartLineWith));
        setChartMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsBase, this.chartMargin));
        setChartBaseLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi29, this.chartBaseLineColor));
        this.errorIcon = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplApi21, this.errorIcon);
        this.errorIconColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, this.errorIconColor);
        String string4 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi29);
        this.cellSkeletonAccessibility = string4 == null ? this.cellSkeletonAccessibility : string4;
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public final SomaDonutCellViewBinding getRegularBinding() {
        SomaDonutCellViewBinding somaDonutCellViewBinding = this.regularBinding;
        if (somaDonutCellViewBinding != null) {
            return somaDonutCellViewBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final SomaDonutCellSkeletonViewBinding getSkeletonBinding() {
        SomaDonutCellSkeletonViewBinding somaDonutCellSkeletonViewBinding = this.skeletonBinding;
        if (somaDonutCellSkeletonViewBinding != null) {
            return somaDonutCellSkeletonViewBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final SomaDonutCellErrorViewBinding getErrorBinding() {
        SomaDonutCellErrorViewBinding somaDonutCellErrorViewBinding = this.errorBinding;
        if (somaDonutCellErrorViewBinding != null) {
            return somaDonutCellErrorViewBinding;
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
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.ColorUtilsCompanion(this.ColorUtils, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setSecondaryTextColor(final int i) {
        this.secondaryTextColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.IsEnabledMessage(this.IsEnabledMessageCompanion, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setProfitabilitySeparatorColor(final int i) {
        this.profitabilitySeparatorColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setRiskValueBackground(final int i) {
        this.riskValueBackground = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.FlutterError(this.IsEnabledMessageCompanion, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setRiskValueBackgroundTint(final int i) {
        this.riskValueBackgroundTint = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.ColorUtils(this.ColorUtilsCompanion, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setChartBaseLineWith(final float f) {
        this.chartBaseLineWith = f;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.ColorUtilsCompanion(this.FlutterError, f);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setChartLineWith(final float f) {
        this.chartLineWith = f;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.ColorUtils(this.IsEnabledMessage, f);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setChartMargin(final float f) {
        this.chartMargin = f;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.FlutterError(this.FlutterError, f);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setChartBaseLineColor(final int i) {
        this.chartBaseLineColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.donutchart.cell.SomaDonutCell$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDonutCell.IsEnabledMessageCompanion(this.FlutterError, i);
            }
        };
        if (this.regularBinding != null) {
            function0.invoke();
        }
    }

    public final void setDonutCellData(SomaDonutCellVO donutCell) {
        Intrinsics.checkNotNullParameter(donutCell, "");
        this.FlutterError = donutCell;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public static /* synthetic */ Unit ColorUtils(SomaDonutCell somaDonutCell, int i) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        Drawable background = somaDonutCell.getRegularBinding().WakelockPlusApi.getBackground();
        if (background != null) {
            background.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaDonutCell somaDonutCell, int i) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        SomaDonutCellViewBinding regularBinding = somaDonutCell.getRegularBinding();
        regularBinding.ToggleMessage.setTextColor(i);
        regularBinding.ToggleMessageCompanion.setTextColor(i);
        regularBinding.WakelockPlusApiCompanion.setTextColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(SomaDonutCell somaDonutCell, int i) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        somaDonutCell.getRegularBinding().WakelockPlusApi.setBackgroundResource(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaDonutCell somaDonutCell, float f) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        somaDonutCell.getRegularBinding().FlutterError.setChartBaseLineWidth(f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaDonutCell somaDonutCell, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaDonutCell, "");
            Function0<Unit> function0 = somaDonutCell.onCardClicked;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit ColorUtils(SomaDonutCell somaDonutCell, float f) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        somaDonutCell.getRegularBinding().FlutterError.setChartLineWidth(f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaDonutCell somaDonutCell, int i) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        somaDonutCell.getRegularBinding().FlutterError.setChartBaseLineColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaDonutCell somaDonutCell, int i) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        SomaDonutCellViewBinding regularBinding = somaDonutCell.getRegularBinding();
        regularBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setTextColor(i);
        regularBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setTextColor(i);
        regularBinding.WakelockPlusApi.setTextColor(i);
        regularBinding.FlutterError.setLabelTextColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(SomaDonutCell somaDonutCell, int i) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        somaDonutCell.getRegularBinding().ColorUtilsCompanion.setBackgroundColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaDonutCell somaDonutCell, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaDonutCell, "");
            Function0<Unit> function0 = somaDonutCell.onErrorClicked;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit FlutterError(SomaDonutCell somaDonutCell, float f) {
        Intrinsics.checkNotNullParameter(somaDonutCell, "");
        somaDonutCell.getRegularBinding().FlutterError.setChartMargin(f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x031c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setCurrentState(com.xpinc.soma.view.StateComponent.State r15) {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xpinc.soma.donutchart.cell.SomaDonutCell.setCurrentState(com.xpinc.soma.view.StateComponent$State):void");
    }

    public final void setSkeletonBinding(SomaDonutCellSkeletonViewBinding somaDonutCellSkeletonViewBinding) {
        Intrinsics.checkNotNullParameter(somaDonutCellSkeletonViewBinding, "");
        this.skeletonBinding = somaDonutCellSkeletonViewBinding;
    }

    public final void setRiskLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.riskLabel = str;
    }

    public final void setRegularBinding(SomaDonutCellViewBinding somaDonutCellViewBinding) {
        Intrinsics.checkNotNullParameter(somaDonutCellViewBinding, "");
        this.regularBinding = somaDonutCellViewBinding;
    }

    public final void setProfitabilityIconColorDefault(int i) {
        this.profitabilityIconColorDefault = i;
    }

    public final void setOnErrorClicked(Function0<Unit> function0) {
        this.onErrorClicked = function0;
    }

    public final void setOnCardClicked(Function0<Unit> function0) {
        this.onCardClicked = function0;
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

    public final void setErrorBinding(SomaDonutCellErrorViewBinding somaDonutCellErrorViewBinding) {
        Intrinsics.checkNotNullParameter(somaDonutCellErrorViewBinding, "");
        this.errorBinding = somaDonutCellErrorViewBinding;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final void setContentBackground(int i) {
        this.contentBackground = i;
    }

    public final void setCellSkeletonAccessibility(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.cellSkeletonAccessibility = str;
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

    public final int getProfitabilitySeparatorColor() {
        return this.profitabilitySeparatorColor;
    }

    public final int getProfitabilityIconColorDefault() {
        return this.profitabilityIconColorDefault;
    }

    public final Function0<Unit> getOnErrorClicked() {
        return this.onErrorClicked;
    }

    public final Function0<Unit> getOnCardClicked() {
        return this.onCardClicked;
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

    public final int getContentBackground() {
        return this.contentBackground;
    }

    public final float getChartMargin() {
        return this.chartMargin;
    }

    public final float getChartLineWith() {
        return this.chartLineWith;
    }

    public final float getChartBaseLineWith() {
        return this.chartBaseLineWith;
    }

    public final int getChartBaseLineColor() {
        return this.chartBaseLineColor;
    }

    public final String getCellSkeletonAccessibility() {
        return this.cellSkeletonAccessibility;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutCell(Context context, AttributeSet attributeSet, int i) {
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
    public SomaDonutCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutCell(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
