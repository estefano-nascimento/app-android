package com.xpinc.soma.cards.account.sm;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.account.sm.SomaCardAccountSMNormal;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001f\u0018\u0000 d2\u00020\u00012\u00020\u0002:\u0001dB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0015\u0010\u000f\u001a\u00020\f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0015\u0010\u0011\u001a\u00020\u00108CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0013\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\"\u0010\u0015\u001a\u00020\u00148\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R:\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R:\u0010+\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R.\u0010.\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u00105\u001a\u0004\u0018\u0001042\b\u0010\u001c\u001a\u0004\u0018\u0001048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R.\u0010;\u001a\u0004\u0018\u0001042\b\u0010\u001c\u001a\u0004\u0018\u0001048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R.\u0010?\u001a\u0004\u0018\u00010>2\b\u0010\u001c\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010F\u001a\u0004\u0018\u00010E2\b\u0010\u001c\u001a\u0004\u0018\u00010E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR.\u0010L\u001a\u0004\u0018\u00010E2\b\u0010\u001c\u001a\u0004\u0018\u00010E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR.\u0010O\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010/\u001a\u0004\bP\u00101\"\u0004\bQ\u00103R.\u0010R\u001a\u0004\u0018\u00010E2\b\u0010\u001c\u001a\u0004\u0018\u00010E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010G\u001a\u0004\bS\u0010I\"\u0004\bT\u0010KR.\u0010U\u001a\u0004\u0018\u00010E2\b\u0010\u001c\u001a\u0004\u0018\u00010E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010G\u001a\u0004\bV\u0010I\"\u0004\bW\u0010KR.\u0010X\u001a\u0004\u0018\u00010E2\b\u0010\u001c\u001a\u0004\u0018\u00010E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010G\u001a\u0004\bY\u0010I\"\u0004\bZ\u0010KR*\u0010[\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010\\\u001a\u0004\bb\u0010^\"\u0004\bc\u0010`"}, d2 = {"Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSM;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSMNormal;", "IsEnabledMessage", "Lkotlin/Lazy;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSMSkeleton;", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSMError;", "FlutterError", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lkotlin/Function0;", "", "actionCallback", "Lkotlin/jvm/functions/Function0;", "getActionCallback", "()Lkotlin/jvm/functions/Function0;", "setActionCallback", "(Lkotlin/jvm/functions/Function0;)V", "retryCallback", "getRetryCallback", "setRetryCallback", "cardBackground", "Ljava/lang/Integer;", "getCardBackground", "()Ljava/lang/Integer;", "setCardBackground", "(Ljava/lang/Integer;)V", "Landroid/graphics/drawable/Drawable;", "cardBackgroundDrawable", "Landroid/graphics/drawable/Drawable;", "getCardBackgroundDrawable", "()Landroid/graphics/drawable/Drawable;", "setCardBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "iconDrawable", "getIconDrawable", "setIconDrawable", "Landroid/graphics/Bitmap;", "iconBitmap", "Landroid/graphics/Bitmap;", "getIconBitmap", "()Landroid/graphics/Bitmap;", "setIconBitmap", "(Landroid/graphics/Bitmap;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "errorText", "getErrorText", "setErrorText", "errorIcon", "getErrorIcon", "setErrorIcon", "hideableTextPrefix", "getHideableTextPrefix", "setHideableTextPrefix", "hideableText", "getHideableText", "setHideableText", "somaTextViewLabel", "getSomaTextViewLabel", "setSomaTextViewLabel", "iconChevronColor", "I", "getIconChevronColor", "()I", "setIconChevronColor", "(I)V", "normalType", "getNormalType", "setNormalType", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardAccountSM extends LinearLayout implements StateComponent {
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private Function0<Unit> actionCallback;
    private Integer cardBackground;
    private Drawable cardBackgroundDrawable;
    private StateComponent.State currentState;
    private View currentView;
    private Integer errorIcon;
    private String errorText;
    private String hideableText;
    private String hideableTextPrefix;
    private Bitmap iconBitmap;
    private int iconChevronColor;
    private Drawable iconDrawable;
    private int normalType;
    private Function0<Unit> retryCallback;
    private String somaTextViewLabel;
    private String title;
    private static final int ColorUtilsCompanion = SomaCardAccountSMNormal.NormalType.FlutterError.ordinal();

    public /* synthetic */ SomaCardAccountSM(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardAccountSM(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cards.account.sm.SomaCardAccountSM$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardAccountSM.FlutterError(context, attributeSet, i, i2);
            }
        });
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cards.account.sm.SomaCardAccountSM$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardAccountSM.IsEnabledMessage(context, attributeSet, i, i2);
            }
        });
        this.ColorUtilsCompanion = lazy;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cards.account.sm.SomaCardAccountSM$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardAccountSM.ColorUtils(context, attributeSet, i, i2);
            }
        });
        this.currentView = (SomaCardAccountSMSkeleton) lazy.getValue();
        this.currentState = StateComponent.State.WakelockPlusApi;
        this.iconChevronColor = R.attr.ToggleMessageCompanion;
        this.normalType = SomaCardAccountSMNormal.NormalType.FlutterError.ordinal();
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setIconChevronColor(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatTransportControlsApi21, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessageCompanion)));
        setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatPlaybackInfo));
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsBase));
        setSomaTextViewLabel(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplBase));
        setHideableText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi29));
        setHideableTextPrefix(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControls));
        setErrorText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatCallbackStubCompat));
        setErrorIcon(Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0)));
        setNormalType(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatTransportControlsApi23, ColorUtilsCompanion));
        setCardBackgroundDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatTransportControlsApi29));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setActionCallback(Function0<Unit> function0) {
        this.actionCallback = function0;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setActionCallback(function0);
    }

    public final void setRetryCallback(Function0<Unit> function0) {
        this.retryCallback = function0;
        ((SomaCardAccountSMError) this.FlutterError.getValue()).setRetryCallback(function0);
    }

    public final void setCardBackground(Integer num) {
        int iIntValue;
        this.cardBackground = num;
        if (num == null || (iIntValue = num.intValue()) == 0) {
            return;
        }
        Drawable drawable = getContext().getDrawable(iIntValue);
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setBackground(drawable);
        ((SomaCardAccountSMError) this.FlutterError.getValue()).setBackground(drawable);
        ((SomaCardAccountSMSkeleton) this.ColorUtilsCompanion.getValue()).setBackground(drawable);
    }

    public final void setCardBackgroundDrawable(Drawable drawable) {
        this.cardBackgroundDrawable = drawable;
        if (drawable != null) {
            setBackground(drawable);
        }
    }

    public final void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setIconDrawable(drawable);
    }

    public final void setIconBitmap(Bitmap bitmap) {
        this.iconBitmap = bitmap;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setIconBitmap(bitmap);
    }

    public final void setTitle(String str) {
        this.title = str;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setTitle(str);
    }

    public final void setErrorText(String str) {
        this.errorText = str;
        ((SomaCardAccountSMError) this.FlutterError.getValue()).setErrorText(str);
    }

    public final void setErrorIcon(Integer num) {
        this.errorIcon = num;
        ((SomaCardAccountSMError) this.FlutterError.getValue()).setErrorIcon(num);
    }

    public final void setHideableTextPrefix(String str) {
        this.hideableTextPrefix = str;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setHideableTextPrefix(str);
    }

    public final void setHideableText(String str) {
        this.hideableText = str;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setHideableText(str);
    }

    public final void setSomaTextViewLabel(String str) {
        this.somaTextViewLabel = str;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setSomaTextViewLabel(str);
    }

    public final void setIconChevronColor(int i) {
        this.iconChevronColor = i;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setIconChevronColor(i);
    }

    public final void setNormalType(int i) {
        this.normalType = i;
        ((SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue()).setNormalType(i);
    }

    public static /* synthetic */ SomaCardAccountSMError ColorUtils(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCardAccountSMError(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaCardAccountSMNormal FlutterError(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCardAccountSMNormal(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaCardAccountSMSkeleton IsEnabledMessage(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCardAccountSMSkeleton(context, attributeSet, i, i2);
    }

    public final void setCurrentState(StateComponent.State state) {
        SomaCardAccountSMNormal somaCardAccountSMNormal;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            SomaCardAccountSMNormal somaCardAccountSMNormal2 = (SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue();
            if (somaCardAccountSMNormal2.getNormalType() == SomaCardAccountSMNormal.NormalType.FlutterError.ordinal()) {
                somaCardAccountSMNormal2.setHide(false);
            }
            somaCardAccountSMNormal = somaCardAccountSMNormal2;
        } else if (i == 2) {
            SomaCardAccountSMNormal somaCardAccountSMNormal3 = (SomaCardAccountSMNormal) this.IsEnabledMessageCompanion.getValue();
            if (somaCardAccountSMNormal3.getNormalType() == SomaCardAccountSMNormal.NormalType.FlutterError.ordinal()) {
                somaCardAccountSMNormal3.setHide(true);
            }
            somaCardAccountSMNormal = somaCardAccountSMNormal3;
        } else if (i != 3) {
            somaCardAccountSMNormal = (SomaCardAccountSMSkeleton) this.ColorUtilsCompanion.getValue();
        } else {
            somaCardAccountSMNormal = (SomaCardAccountSMError) this.FlutterError.getValue();
        }
        setCurrentView(somaCardAccountSMNormal);
        removeAllViews();
        addView(getCurrentView());
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSomaTextViewLabel() {
        return this.somaTextViewLabel;
    }

    public final Function0<Unit> getRetryCallback() {
        return this.retryCallback;
    }

    public final int getNormalType() {
        return this.normalType;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final int getIconChevronColor() {
        return this.iconChevronColor;
    }

    public final Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public final String getHideableTextPrefix() {
        return this.hideableTextPrefix;
    }

    public final String getHideableText() {
        return this.hideableText;
    }

    public final String getErrorText() {
        return this.errorText;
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

    public final Drawable getCardBackgroundDrawable() {
        return this.cardBackgroundDrawable;
    }

    public final Integer getCardBackground() {
        return this.cardBackground;
    }

    public final Function0<Unit> getActionCallback() {
        return this.actionCallback;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSM(Context context, AttributeSet attributeSet, int i) {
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
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSM(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
