package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.xpinc.soma.cards.databinding.SomaCardShortcutBinding;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R.\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR.\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardShortcut;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "FlutterError", "(Landroid/util/AttributeSet;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroid/view/ContextThemeWrapper;", "Landroid/view/ContextThemeWrapper;", "Lcom/xpinc/soma/cards/databinding/SomaCardShortcutBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardShortcutBinding;", "IsEnabledMessage", "", "value", "rightSubtitle", "Ljava/lang/String;", "getRightSubtitle", "()Ljava/lang/String;", "setRightSubtitle", "(Ljava/lang/String;)V", "rightValue", "getRightValue", "setRightValue", "rightValueColor", "Ljava/lang/Integer;", "getRightValueColor", "()Ljava/lang/Integer;", "setRightValueColor", "(Ljava/lang/Integer;)V", "rightValueColorRes", "getRightValueColorRes", "setRightValueColorRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardShortcut extends SomaCard {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaCardShortcutBinding IsEnabledMessage;
    private final ContextThemeWrapper IsEnabledMessageCompanion;
    private String rightSubtitle;
    private String rightValue;
    private Integer rightValueColor;
    private Integer rightValueColorRes;

    public /* synthetic */ SomaCardShortcut(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardShortcut(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.ITrustedWebActivityCallbackStubProxy, R.layout.IPostMessageServiceStubProxy);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        this.IsEnabledMessageCompanion = contextThemeWrapper;
        this.IsEnabledMessage = SomaCardShortcutBinding.ColorUtilsCompanion(LayoutInflater.from(contextThemeWrapper));
        FlutterError(attributeSet);
    }

    public final void setRightSubtitle(String str) {
        this.rightSubtitle = str;
        SomaCardShortcutBinding somaCardShortcutBinding = this.IsEnabledMessage;
        ColorUtils(somaCardShortcutBinding != null ? somaCardShortcutBinding.FlutterError : null, str);
    }

    public final void setRightValue(String str) {
        this.rightValue = str;
        SomaCardShortcutBinding somaCardShortcutBinding = this.IsEnabledMessage;
        ColorUtils(somaCardShortcutBinding != null ? somaCardShortcutBinding.Messages_gKt : null, str);
    }

    public final void setRightValueColor(Integer num) {
        SomaCardShortcutBinding somaCardShortcutBinding;
        SomaHideableTextView somaHideableTextView;
        this.rightValueColor = num;
        if (num == null || (somaCardShortcutBinding = this.IsEnabledMessage) == null || (somaHideableTextView = somaCardShortcutBinding.Messages_gKt) == null) {
            return;
        }
        somaHideableTextView.setTextColor(num.intValue());
    }

    public final void setRightValueColorRes(Integer num) {
        this.rightValueColorRes = num;
        if (num != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            setRightValueColor(Integer.valueOf(ContextExtensionKt.ColorUtilsCompanion(context, num.intValue())));
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        SomaCardShortcutBinding somaCardShortcutBinding;
        SomaTextView somaTextView;
        SomaCardShortcutBinding somaCardShortcutBinding2;
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaTextView somaTextView2;
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1 || i == 2) {
            if (this.rightValue != null && (somaCardShortcutBinding2 = this.IsEnabledMessage) != null && (somaHideableTextView = somaCardShortcutBinding2.Messages_gKt) != null) {
                somaHideableTextView.setVisibility(0);
            }
            if (this.rightSubtitle == null || (somaCardShortcutBinding = this.IsEnabledMessage) == null || (somaTextView = somaCardShortcutBinding.FlutterError) == null) {
                return;
            }
            somaTextView.setVisibility(0);
            return;
        }
        if (i != 3) {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            return;
        }
        SomaCardShortcutBinding somaCardShortcutBinding3 = this.IsEnabledMessage;
        if (somaCardShortcutBinding3 != null && (somaTextView2 = somaCardShortcutBinding3.FlutterError) != null) {
            somaTextView2.setVisibility(4);
        }
        SomaCardShortcutBinding somaCardShortcutBinding4 = this.IsEnabledMessage;
        if (somaCardShortcutBinding4 == null || (somaHideableTextView2 = somaCardShortcutBinding4.Messages_gKt) == null) {
            return;
        }
        somaHideableTextView2.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setRightSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcherApi34Impl));
        setRightValue(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcherApi33ImplExternalSyntheticLambda0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtilsCompanion() {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        super.ColorUtilsCompanion();
        SomaCardShortcutBinding somaCardShortcutBinding = this.IsEnabledMessage;
        if (somaCardShortcutBinding != null && (somaHideableTextView2 = somaCardShortcutBinding.Messages_gKt) != null) {
            somaHideableTextView2.setHide(true);
        }
        SomaCardShortcutBinding somaCardShortcutBinding2 = this.IsEnabledMessage;
        if (somaCardShortcutBinding2 != null && (somaHideableTextView = somaCardShortcutBinding2.Messages_gKt) != null) {
            String prefix = getPrefix();
            if (prefix == null) {
                prefix = getResources().getString(R.string.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(prefix, "");
            }
            somaHideableTextView.setPrefix(prefix);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setRightValueColor(Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessage)));
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        super.IsEnabledMessageCompanion();
        SomaCardShortcutBinding somaCardShortcutBinding = this.IsEnabledMessage;
        ColorUtils(somaCardShortcutBinding != null ? somaCardShortcutBinding.FlutterError : null, this.rightSubtitle);
        SomaCardShortcutBinding somaCardShortcutBinding2 = this.IsEnabledMessage;
        ColorUtils(somaCardShortcutBinding2 != null ? somaCardShortcutBinding2.Messages_gKt : null, this.rightValue);
        setRightValueColorRes(this.rightValueColorRes);
        setRightValueColor(this.rightValueColor);
    }

    public final Integer getRightValueColorRes() {
        return this.rightValueColorRes;
    }

    public final Integer getRightValueColor() {
        return this.rightValueColor;
    }

    public final String getRightValue() {
        return this.rightValue;
    }

    public final String getRightSubtitle() {
        return this.rightSubtitle;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardShortcut(Context context, AttributeSet attributeSet, int i) {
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
    public SomaCardShortcut(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardShortcut(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
