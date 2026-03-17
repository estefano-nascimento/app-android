package com.xpinc.soma.shortcuts.sm;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R*\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020%8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u0018\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001a\u00020\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001a\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001d"}, d2 = {"Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSM;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onCreateDrawableState", "(I)[I", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMSkeleton;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMSkeleton;", "ColorUtilsCompanion", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMNormal;", "IsEnabledMessage", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMNormal;", "ColorUtils", "", "value", "isChecked", "Z", "()Z", "setChecked", "(Z)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "shortcutSMVO", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "getShortcutSMVO", "()Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "setShortcutSMVO", "(Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;)V", "analyticsEnabled", "getAnalyticsEnabled", "setAnalyticsEnabled", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaShortcutSM extends ConstraintLayout implements StateComponent {
    private static final int[] FlutterError = {R.attr.state_checked};

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaShortcutSMNormal ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaShortcutSMSkeleton ColorUtilsCompanion;
    private boolean analyticsEnabled;
    private StateComponent.State currentState;
    private View currentView;
    private boolean isChecked;
    private SomaShortcutSMVO shortcutSMVO;

    public /* synthetic */ SomaShortcutSM(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? com.xpinc.soma.shortcuts.R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? com.xpinc.soma.shortcuts.R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaShortcutSM(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = new SomaShortcutSMSkeleton(context, attributeSet, i, i2);
        SomaShortcutSMNormal somaShortcutSMNormal = new SomaShortcutSMNormal(context, attributeSet, i, i2);
        this.ColorUtils = somaShortcutSMNormal;
        this.currentView = somaShortcutSMNormal;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.analyticsEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.analyticsEnabled = typedArrayObtainStyledAttributes.getBoolean(com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatQueueItem1, true);
        float fIsEnabledMessageCompanion = AttrExtensionKt.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatQueueItem);
        int iIsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatRegistrationCallbackHandler);
        int iIsEnabledMessage2 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatQueueItemApi21Impl);
        int iColorUtilsCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatResultReceiverWrapper);
        int iIsEnabledMessage3 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatRegistrationCallback);
        float fIsEnabledMessageCompanion2 = AttrExtensionKt.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatToken1);
        float fIsEnabledMessageCompanion3 = AttrExtensionKt.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.ParcelableVolumeInfo);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(iColorUtilsCompanion, ColorStateList.valueOf(iIsEnabledMessage3), fIsEnabledMessageCompanion2, fIsEnabledMessageCompanion3);
        gradientDrawable.setColor(iIsEnabledMessage);
        gradientDrawable.setCornerRadius(fIsEnabledMessageCompanion);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setStroke(iColorUtilsCompanion, ColorStateList.valueOf(iIsEnabledMessage3), fIsEnabledMessageCompanion2, fIsEnabledMessageCompanion3);
        gradientDrawable2.setColor(iIsEnabledMessage2);
        gradientDrawable2.setCornerRadius(fIsEnabledMessageCompanion);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(FlutterError, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        setBackground(stateListDrawable);
        int iColorUtilsCompanion2 = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, com.xpinc.soma.shortcuts.R.styleable.MediaSessionCompatResultReceiverWrapper1);
        setPadding(iColorUtilsCompanion2, iColorUtilsCompanion2, iColorUtilsCompanion2, iColorUtilsCompanion2);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public final void setChecked(boolean z) {
        if (z != this.isChecked) {
            this.isChecked = z;
            this.ColorUtils.setChecked(z);
            refreshDrawableState();
        }
    }

    public final void setShortcutSMVO(SomaShortcutSMVO somaShortcutSMVO) {
        this.shortcutSMVO = somaShortcutSMVO;
        this.ColorUtils.setShortcutSMVO(somaShortcutSMVO);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final int[] onCreateDrawableState(int p0) {
        if (this.isChecked) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(p0 + 1);
            ConstraintLayout.mergeDrawableStates(iArrOnCreateDrawableState, FlutterError);
            Intrinsics.checkNotNull(iArrOnCreateDrawableState);
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(p0);
        Intrinsics.checkNotNullExpressionValue(iArrOnCreateDrawableState2, "");
        return iArrOnCreateDrawableState2;
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        if (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()] == 1) {
            setCurrentView(this.ColorUtils);
        } else {
            setCurrentView(this.ColorUtilsCompanion);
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

    public final SomaShortcutSMVO getShortcutSMVO() {
        return this.shortcutSMVO;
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
    public SomaShortcutSM(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutSM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutSM(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
