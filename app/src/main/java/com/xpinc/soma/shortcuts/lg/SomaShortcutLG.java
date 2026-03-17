package com.xpinc.soma.shortcuts.lg;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0015\u0010\u0012\u001a\u00020\u000f8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0010\u001a\u00020\u00138CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010$\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020#8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0016\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u00158\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0018\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001b"}, d2 = {"Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLG;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onCreateDrawableState", "(I)[I", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGSkeleton;", "IsEnabledMessage", "Lkotlin/Lazy;", "ColorUtilsCompanion", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGNormal;", "ColorUtils", "", "value", "isChecked", "Z", "()Z", "setChecked", "(Z)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;", "shortcutLGVO", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;", "getShortcutLGVO", "()Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;", "setShortcutLGVO", "(Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;)V", "analyticsEnabled", "getAnalyticsEnabled", "setAnalyticsEnabled", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaShortcutLG extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private boolean analyticsEnabled;
    private StateComponent.State currentState;
    private View currentView;
    private boolean isChecked;
    private SomaShortcutLGVO shortcutLGVO;
    private static final int[] ColorUtilsCompanion = {R.attr.state_checked};

    public /* synthetic */ SomaShortcutLG(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? com.xpinc.soma.shortcuts.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? com.xpinc.soma.shortcuts.R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaShortcutLG(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.shortcuts.lg.SomaShortcutLG$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaShortcutLG.IsEnabledMessageCompanion(context, attributeSet, i, i2);
            }
        });
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.shortcuts.lg.SomaShortcutLG$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaShortcutLG.ColorUtilsCompanion(context, attributeSet, i, i2);
            }
        });
        this.IsEnabledMessage = lazy;
        this.currentView = (SomaShortcutLGNormal) lazy.getValue();
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.analyticsEnabled = true;
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.xpinc.soma.shortcuts.R.styleable.RatingCompatStyle, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.analyticsEnabled = typedArrayObtainStyledAttributes.getBoolean(com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatMediaControllerImplBase, true);
        SomaShortcutLG somaShortcutLG = this;
        ViewGroup.LayoutParams layoutParams = somaShortcutLG.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatCallback);
            layoutParams.height = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatTransportControlsBase);
            somaShortcutLG.setLayoutParams(layoutParams);
            float dimension = typedArrayObtainStyledAttributes.getDimension(com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatPlaybackInfo, 0.0f);
            int iIsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatMediaControllerImplApi29);
            int iIsEnabledMessage2 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatTransportControlsApi21);
            int iColorUtilsCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompat);
            int iIsEnabledMessage3 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatTransportControlsApi29);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatTransportControlsApi23, 0.0f);
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(com.xpinc.soma.shortcuts.R.styleable.MediaControllerCompatTransportControlsApi24, 0.0f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setStroke(iColorUtilsCompanion, ColorStateList.valueOf(iIsEnabledMessage3), dimension2, dimension3);
            gradientDrawable.setColor(iIsEnabledMessage);
            gradientDrawable.setCornerRadius(dimension);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setStroke(iColorUtilsCompanion, ColorStateList.valueOf(iIsEnabledMessage3), dimension2, dimension3);
            gradientDrawable2.setColor(iIsEnabledMessage2);
            gradientDrawable2.setCornerRadius(dimension);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(ColorUtilsCompanion, gradientDrawable2);
            stateListDrawable.addState(new int[0], gradientDrawable);
            setBackground(stateListDrawable);
            int iColorUtilsCompanion2 = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatMediaSessionImpl);
            setPadding(iColorUtilsCompanion2, iColorUtilsCompanion2, iColorUtilsCompanion2, iColorUtilsCompanion2);
            Unit unit = Unit.INSTANCE;
            typedArrayObtainStyledAttributes.recycle();
            setCurrentState(StateComponent.State.ColorUtilsCompanion);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void setChecked(boolean z) {
        if (z != this.isChecked) {
            this.isChecked = z;
            ((SomaShortcutLGNormal) this.IsEnabledMessage.getValue()).setChecked(z);
            refreshDrawableState();
        }
    }

    public final void setShortcutLGVO(SomaShortcutLGVO somaShortcutLGVO) {
        this.shortcutLGVO = somaShortcutLGVO;
        ((SomaShortcutLGNormal) this.IsEnabledMessage.getValue()).setShortcutLGVO(somaShortcutLGVO);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final int[] onCreateDrawableState(int p0) {
        if (this.isChecked) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(p0 + 1);
            LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, ColorUtilsCompanion);
            Intrinsics.checkNotNull(iArrOnCreateDrawableState);
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(p0);
        Intrinsics.checkNotNullExpressionValue(iArrOnCreateDrawableState2, "");
        return iArrOnCreateDrawableState2;
    }

    public static /* synthetic */ SomaShortcutLGSkeleton IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaShortcutLGSkeleton(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaShortcutLGNormal ColorUtilsCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaShortcutLGNormal(context, attributeSet, i, i2);
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        if (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()] == 1) {
            setCurrentView((SomaShortcutLGNormal) this.IsEnabledMessage.getValue());
        } else {
            setCurrentView((SomaShortcutLGSkeleton) this.ColorUtilsCompanion.getValue());
        }
        addView(getCurrentView());
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final void setAnalyticsEnabled(boolean z) {
        this.analyticsEnabled = z;
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final SomaShortcutLGVO getShortcutLGVO() {
        return this.shortcutLGVO;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final boolean getAnalyticsEnabled() {
        return this.analyticsEnabled;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLG(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLG(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLG(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
