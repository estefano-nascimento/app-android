package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xpinc.soma.cards.services.SomaCardServiceError;
import com.xpinc.soma.cards.services.SomaCardServiceNormal;
import com.xpinc.soma.cards.services.SomaCardServiceSkeleton;
import com.xpinc.soma.cards.services.vo.SomaCardServiceVO;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0015\u0010\r\u001a\u00020\f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0015\u0010\u0011\u001a\u00020\u000f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0014\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u001d8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010$8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R0\u0010.\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-\u0018\u00010+8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00105\u001a\n\u0012\u0004\u0012\u00020-\u0018\u0001048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010A\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R*\u0010D\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardService;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/services/SomaCardServiceNormal;", "FlutterError", "Lkotlin/Lazy;", "Lcom/xpinc/soma/cards/services/SomaCardServiceSkeleton;", "IsEnabledMessageCompanion", "ColorUtils", "Lcom/xpinc/soma/cards/services/SomaCardServiceError;", "ColorUtilsCompanion", "IsEnabledMessage", "Landroid/view/View;", "value", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "content", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "getContent", "()Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "setContent", "(Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;)V", "Lkotlin/Function1;", "", "", "onCardClicked", "Lkotlin/jvm/functions/Function1;", "getOnCardClicked", "()Lkotlin/jvm/functions/Function1;", "setOnCardClicked", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onCardErrorClicked", "Lkotlin/jvm/functions/Function0;", "getOnCardErrorClicked", "()Lkotlin/jvm/functions/Function0;", "setOnCardErrorClicked", "(Lkotlin/jvm/functions/Function0;)V", "errorIcon", "Ljava/lang/Integer;", "getErrorIcon", "()Ljava/lang/Integer;", "setErrorIcon", "(Ljava/lang/Integer;)V", "maxLines", "getMaxLines", "setMaxLines", "cardBackground", "I", "getCardBackground", "()I", "setCardBackground", "(I)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardService extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;
    private int cardBackground;
    private SomaCardServiceVO content;
    private StateComponent.State currentState;
    private View currentView;
    private Integer errorIcon;
    private Integer maxLines;
    private Function1<? super String, Unit> onCardClicked;
    private Function0<Unit> onCardErrorClicked;

    public /* synthetic */ SomaCardService(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.WakelockPlusApiCompanionExternalSyntheticLambda0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardService(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cards.SomaCardService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardService.IsEnabledMessageCompanion(context, attributeSet, i, i2);
            }
        });
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cards.SomaCardService$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardService.IsEnabledMessage(context, attributeSet, i, i2);
            }
        });
        this.ColorUtils = lazy;
        this.IsEnabledMessage = LazyKt.lazy(new SomaCardService$$ExternalSyntheticLambda4(context, attributeSet, i, i2));
        this.currentView = (SomaCardServiceSkeleton) lazy.getValue();
        this.currentState = StateComponent.State.WakelockPlusApi;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.getDefaultViewModelCreationExtras, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCardBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.addOnUserLeaveHintListener, 0));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.addOnTrimMemoryListener, 0.0f);
        SomaCardService somaCardService = this;
        ViewGroup.LayoutParams layoutParams = somaCardService.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i3 = (int) dimension;
        somaCardService.setPadding(i3, i3, i3, i3);
        somaCardService.setLayoutParams(layoutParams);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        addView(view);
    }

    public final void setCardBackground(int i) {
        this.cardBackground = i;
        setBackgroundResource(i);
    }

    public static /* synthetic */ Unit ColorUtils(SomaCardService somaCardService) {
        Intrinsics.checkNotNullParameter(somaCardService, "");
        Function0<Unit> function0 = somaCardService.onCardErrorClicked;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ SomaCardServiceError FlutterError(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCardServiceError(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaCardServiceNormal IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCardServiceNormal(context, attributeSet, i, i2);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaCardService somaCardService, String str) {
        Intrinsics.checkNotNullParameter(somaCardService, "");
        Intrinsics.checkNotNullParameter(str, "");
        Function1<? super String, Unit> function1 = somaCardService.onCardClicked;
        if (function1 != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ SomaCardServiceSkeleton IsEnabledMessage(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCardServiceSkeleton(context, attributeSet, i, i2);
    }

    public final void setCurrentState(StateComponent.State state) {
        final String str;
        String str2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                SomaCardServiceNormal somaCardServiceNormal = (SomaCardServiceNormal) this.FlutterError.getValue();
                SomaCardServiceVO somaCardServiceVO = this.content;
                if (somaCardServiceVO != null) {
                    somaCardServiceNormal.setContent$cards_release(somaCardServiceVO);
                }
                SomaCardServiceVO somaCardServiceVO2 = this.content;
                if (somaCardServiceVO2 != null && (str = somaCardServiceVO2.ColorUtils) != null) {
                    somaCardServiceNormal.setClickListener$cards_release(new Function0() { // from class: com.xpinc.soma.cards.SomaCardService$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SomaCardService.ColorUtilsCompanion(this.FlutterError, str);
                        }
                    });
                }
                Integer numValueOf = this.maxLines;
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(somaCardServiceNormal.getContext().getResources().getInteger(R.integer.IsEnabledMessageCompanion));
                }
                somaCardServiceNormal.setDescriptionMaxLines$cards_release(numValueOf);
                setCurrentView(somaCardServiceNormal);
                ViewExtentionKt.FlutterError(this);
                return;
            case 2:
                setCurrentView((SomaCardServiceSkeleton) this.ColorUtils.getValue());
                ViewExtentionKt.FlutterError(this);
                return;
            case 3:
                SomaCardServiceError somaCardServiceError = (SomaCardServiceError) this.IsEnabledMessage.getValue();
                somaCardServiceError.setOnRetryClickListener$cards_release(new Function0() { // from class: com.xpinc.soma.cards.SomaCardService$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SomaCardService.ColorUtils(this.IsEnabledMessageCompanion);
                    }
                });
                SomaCardServiceVO somaCardServiceVO3 = this.content;
                if (somaCardServiceVO3 != null && (str2 = somaCardServiceVO3.WakelockPlusApi) != null) {
                    somaCardServiceError.setErrorDescription$cards_release(str2);
                }
                Integer num = this.errorIcon;
                if (num != null) {
                    somaCardServiceError.setErrorIcon$cards_release(Integer.valueOf(num.intValue()));
                }
                setCurrentView(somaCardServiceError);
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

    public final void setOnCardErrorClicked(Function0<Unit> function0) {
        this.onCardErrorClicked = function0;
    }

    public final void setOnCardClicked(Function1<? super String, Unit> function1) {
        this.onCardClicked = function1;
    }

    public final void setMaxLines(Integer num) {
        this.maxLines = num;
    }

    public final void setErrorIcon(Integer num) {
        this.errorIcon = num;
    }

    public final void setContent(SomaCardServiceVO somaCardServiceVO) {
        this.content = somaCardServiceVO;
    }

    public final Function0<Unit> getOnCardErrorClicked() {
        return this.onCardErrorClicked;
    }

    public final Function1<String, Unit> getOnCardClicked() {
        return this.onCardClicked;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final Integer getErrorIcon() {
        return this.errorIcon;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final SomaCardServiceVO getContent() {
        return this.content;
    }

    public final int getCardBackground() {
        return this.cardBackground;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardService(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardService(Context context, AttributeSet attributeSet) {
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
    public SomaCardService(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
