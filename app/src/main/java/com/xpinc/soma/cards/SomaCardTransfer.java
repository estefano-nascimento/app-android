package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.xpinc.soma.cards.transfer.SomaCardTransferError;
import com.xpinc.soma.cards.transfer.SomaCardTransferNormal;
import com.xpinc.soma.cards.transfer.SomaCardTransferSkeleton;
import com.xpinc.soma.cards.transfer.SomaCardTransferVO;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\r\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R*\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u0018\u001a\u0004\u0018\u00010&8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,RF\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104RF\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardTransfer;", "Lcom/google/android/material/card/MaterialCardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferSkeleton;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferSkeleton;", "FlutterError", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferError;", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferError;", "ColorUtils", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferNormal;", "IsEnabledMessage", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferNormal;", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferVO;", "somaCardTransferVO", "Lcom/xpinc/soma/cards/transfer/SomaCardTransferVO;", "getSomaCardTransferVO", "()Lcom/xpinc/soma/cards/transfer/SomaCardTransferVO;", "setSomaCardTransferVO", "(Lcom/xpinc/soma/cards/transfer/SomaCardTransferVO;)V", "Lkotlin/Function1;", "", "onErrorRefresh", "Lkotlin/jvm/functions/Function1;", "getOnErrorRefresh", "()Lkotlin/jvm/functions/Function1;", "setOnErrorRefresh", "(Lkotlin/jvm/functions/Function1;)V", "onChooseAnotherClick", "getOnChooseAnotherClick", "setOnChooseAnotherClick"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardTransfer extends MaterialCardView implements StateComponent {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaCardTransferError ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaCardTransferNormal IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaCardTransferSkeleton FlutterError;
    private StateComponent.State currentState;
    private View currentView;
    private Function1<? super Integer, Unit> onChooseAnotherClick;
    private Function1<? super Integer, Unit> onErrorRefresh;
    private SomaCardTransferVO somaCardTransferVO;

    public /* synthetic */ SomaCardTransfer(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.Messages_gKt : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardTransfer(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = new SomaCardTransferSkeleton(context, attributeSet, i, 0, 8, null);
        this.ColorUtils = new SomaCardTransferError(context, attributeSet, i, 0, 8, null);
        SomaCardTransferNormal somaCardTransferNormal = new SomaCardTransferNormal(context, attributeSet, i, 0, 8, null);
        this.IsEnabledMessageCompanion = somaCardTransferNormal;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.currentView = somaCardTransferNormal;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.EdgeToEdgeApi21, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setSomaCardTransferVO(new SomaCardTransferVO(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcher1), typedArrayObtainStyledAttributes.getBoolean(R.styleable.handleOnBackStarted, false), typedArrayObtainStyledAttributes.getString(R.styleable.handleOnBackPressed), typedArrayObtainStyledAttributes.getBoolean(R.styleable.getEnabledChangedCallbackactivity_release, false), typedArrayObtainStyledAttributes.getResourceId(R.styleable.remove, R.drawable.IsEnabledMessageCompanion), typedArrayObtainStyledAttributes.getString(R.styleable.handleOnBackCancelled), typedArrayObtainStyledAttributes.getString(R.styleable.addCancellable), typedArrayObtainStyledAttributes.getString(R.styleable.handleOnBackProgressed), typedArrayObtainStyledAttributes.getString(R.styleable.isEnabled), typedArrayObtainStyledAttributes.getBoolean(R.styleable.removeCancellable, false), typedArrayObtainStyledAttributes.getString(R.styleable.setEnabled)));
        typedArrayObtainStyledAttributes.recycle();
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public final void setSomaCardTransferVO(SomaCardTransferVO somaCardTransferVO) {
        this.somaCardTransferVO = somaCardTransferVO;
        if (somaCardTransferVO != null) {
            this.IsEnabledMessageCompanion.setBadgeText(somaCardTransferVO.ColorUtils);
            this.IsEnabledMessageCompanion.setTitle(somaCardTransferVO.ColorUtilsCompanion);
            this.IsEnabledMessageCompanion.setCollapsed(somaCardTransferVO.FlutterError);
            this.FlutterError.setCollapsed(somaCardTransferVO.FlutterError);
            this.ColorUtils.setCollapsed(somaCardTransferVO.FlutterError);
            this.IsEnabledMessageCompanion.setBadgeHighlighted(somaCardTransferVO.IsEnabledMessage);
            this.IsEnabledMessageCompanion.setCardIcon(somaCardTransferVO.IsEnabledMessageCompanion);
            this.IsEnabledMessageCompanion.setAccountName(somaCardTransferVO.ToggleMessage);
            this.IsEnabledMessageCompanion.setBalanceTitle(somaCardTransferVO.Messages_gKt);
            this.IsEnabledMessageCompanion.setBalanceValue(somaCardTransferVO.WakelockPlusApi);
            this.IsEnabledMessageCompanion.setButtonText(somaCardTransferVO.WakelockPlusApiCompanion);
            this.IsEnabledMessageCompanion.setValueHidden(somaCardTransferVO.ToggleMessageCompanion);
            this.ColorUtils.setErrorMessage(somaCardTransferVO.WakelockPlusApiCompanioncodec2);
        }
    }

    public final void setOnErrorRefresh(Function1<? super Integer, Unit> function1) {
        this.onErrorRefresh = function1;
        this.ColorUtils.setOnErrorRefresh(function1);
    }

    public final void setOnChooseAnotherClick(Function1<? super Integer, Unit> function1) {
        this.onChooseAnotherClick = function1;
        this.IsEnabledMessageCompanion.setOnChooseAnotherClick(function1);
    }

    public final void setCurrentState(StateComponent.State state) {
        SomaCardTransferNormal somaCardTransferNormal;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            this.IsEnabledMessageCompanion.setValueHidden(false);
            somaCardTransferNormal = this.IsEnabledMessageCompanion;
        } else if (i == 2) {
            somaCardTransferNormal = this.FlutterError;
        } else if (i == 3 || i == 4) {
            somaCardTransferNormal = this.ColorUtils;
        } else {
            this.IsEnabledMessageCompanion.setValueHidden(true);
            somaCardTransferNormal = this.IsEnabledMessageCompanion;
        }
        setCurrentView(somaCardTransferNormal);
        addView(getCurrentView());
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final SomaCardTransferVO getSomaCardTransferVO() {
        return this.somaCardTransferVO;
    }

    public final Function1<Integer, Unit> getOnErrorRefresh() {
        return this.onErrorRefresh;
    }

    public final Function1<Integer, Unit> getOnChooseAnotherClick() {
        return this.onChooseAnotherClick;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransfer(Context context, AttributeSet attributeSet, int i) {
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransfer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransfer(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
