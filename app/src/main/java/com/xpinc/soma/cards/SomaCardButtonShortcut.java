package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.databinding.SomaCardButtonShorcutSkeletonBinding;
import com.xpinc.soma.cards.databinding.SomaCardButtonShortcutBinding;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0012\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ#\u0010\u0019\u001a\u00020\u000b2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0018\u0010\u000f\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u0018\u0010\u0011\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R.\u0010'\u001a\u0004\u0018\u00010\u00132\b\u0010&\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0014R.\u0010-\u001a\u0004\u0018\u00010,2\b\u0010&\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u00103\u001a\u0004\u0018\u00010\u00132\b\u0010&\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*\"\u0004\b5\u0010\u0014R$\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u00106R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u00107R$\u00109\u001a\u0002082\u0006\u0010\u0003\u001a\u0002088\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b9\u0010:\"\u0004\b\u0011\u0010;R(\u0010$\u001a\u0004\u0018\u00010<2\b\u0010\u0003\u001a\u0004\u0018\u00010<8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010=\"\u0004\b\u000f\u0010>R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010A\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bA\u0010@\"\u0004\b\u000f\u0010BR$\u0010D\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bC\u0010@\"\u0004\b\u000e\u0010BR$\u0010?\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u000e\u0010@\"\u0004\b\u0012\u0010BR\u0016\u0010E\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\bD\u0010@"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardButtonShortcut;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "IsEnabledMessage", "FlutterError", "(Landroid/util/AttributeSet;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "(Ljava/lang/String;)V", "WakelockPlusApi", "Lkotlin/Function1;", "Landroid/view/View;", "clickListener", "setButtonClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/ContextThemeWrapper;", "Landroid/view/ContextThemeWrapper;", "Lcom/xpinc/soma/cards/databinding/SomaCardButtonShortcutBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardButtonShortcutBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardButtonShorcutSkeletonBinding;", "ToggleMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardButtonShorcutSkeletonBinding;", "value", "rightSubtitle", "Ljava/lang/String;", "getRightSubtitle", "()Ljava/lang/String;", "setRightSubtitle", "", "rightValue", "Ljava/lang/CharSequence;", "getRightValue", "()Ljava/lang/CharSequence;", "setRightValue", "(Ljava/lang/CharSequence;)V", "buttonText", "getButtonText", "setButtonText", "Lkotlin/jvm/functions/Function1;", "Landroid/view/View$OnClickListener;", "", "WakelockPlusApiCompanion", "Z", "(Z)V", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;)V", "ArtificialStackFrames", "I", "Messages_gKt", "(I)V", "WakelockPlusApiCodec", "ToggleMessage", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardButtonShortcut extends SomaCard {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int WakelockPlusApi;
    private Function1<? super View, Unit> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Drawable ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ContextThemeWrapper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private View.OnClickListener IsEnabledMessage;
    private int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private SomaCardButtonShorcutSkeletonBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SomaCardButtonShortcutBinding FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int ToggleMessage;
    private boolean WakelockPlusApiCompanion;
    private String buttonText;
    private String rightSubtitle;
    private CharSequence rightValue;

    public /* synthetic */ SomaCardButtonShortcut(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardButtonShortcut(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.Messages_gKt, R.layout.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.IsEnabledMessageCompanion);
        this.IsEnabledMessageCompanion = contextThemeWrapper;
        this.FlutterError = SomaCardButtonShortcutBinding.IsEnabledMessage(LayoutInflater.from(contextThemeWrapper));
        this.WakelockPlusApiCompanion = true;
        FlutterError(attributeSet);
    }

    public final void setRightSubtitle(String str) {
        this.rightSubtitle = str;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        ColorUtils(somaCardButtonShortcutBinding != null ? somaCardButtonShortcutBinding.Messages_gKt : null, str);
        WakelockPlusApi();
    }

    public final void setRightValue(CharSequence charSequence) {
        this.rightValue = charSequence;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        ColorUtils(somaCardButtonShortcutBinding != null ? somaCardButtonShortcutBinding.WakelockPlusApiCompanion : null, charSequence);
        WakelockPlusApi();
        if (getCurrentState() == StateComponent.State.IsEnabledMessageCompanion) {
            ColorUtilsCompanion();
        }
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
        IsEnabledMessageCompanion(str);
    }

    private final void ColorUtilsCompanion(boolean z) {
        View view;
        this.WakelockPlusApiCompanion = z;
        SomaCardButtonShorcutSkeletonBinding somaCardButtonShorcutSkeletonBinding = this.ColorUtilsCompanion;
        if (somaCardButtonShorcutSkeletonBinding == null || (view = somaCardButtonShorcutSkeletonBinding.ColorUtilsCompanion) == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    private final void FlutterError(Drawable drawable) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ShimmerFrameLayout shimmerFrameLayout;
        this.ToggleMessageCompanion = drawable;
        SomaCardButtonShorcutSkeletonBinding somaCardButtonShorcutSkeletonBinding = this.ColorUtilsCompanion;
        if (somaCardButtonShorcutSkeletonBinding != null && (shimmerFrameLayout = somaCardButtonShorcutSkeletonBinding.IsEnabledMessage) != null) {
            shimmerFrameLayout.setBackground(drawable);
        }
        SomaCardButtonShorcutSkeletonBinding somaCardButtonShorcutSkeletonBinding2 = this.ColorUtilsCompanion;
        if (somaCardButtonShorcutSkeletonBinding2 != null && (constraintLayout2 = somaCardButtonShorcutSkeletonBinding2.FlutterError) != null) {
            constraintLayout2.setBackground(drawable);
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding == null || (constraintLayout = somaCardButtonShortcutBinding.IsEnabledMessage) == null) {
            return;
        }
        constraintLayout.setBackground(drawable);
    }

    private final void FlutterError(int i) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        this.Messages_gKt = i;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding != null && (somaTextView2 = somaCardButtonShortcutBinding.ToggleMessage) != null) {
            somaTextView2.setTextColor(i);
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2 = this.FlutterError;
        if (somaCardButtonShortcutBinding2 == null || (somaTextView = somaCardButtonShortcutBinding2.Messages_gKt) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    private final void IsEnabledMessage(int i) {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        this.ToggleMessage = i;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding != null && (somaHideableTextView2 = somaCardButtonShortcutBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
            somaHideableTextView2.setTextColor(i);
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2 = this.FlutterError;
        if (somaCardButtonShortcutBinding2 == null || (somaHideableTextView = somaCardButtonShortcutBinding2.WakelockPlusApiCompanion) == null) {
            return;
        }
        somaHideableTextView.setTextColor(i);
    }

    private final void IsEnabledMessageCompanion(int i) {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        this.ArtificialStackFrames = i;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding != null && (somaHideableTextView2 = somaCardButtonShortcutBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
            somaHideableTextView2.setHideableTextViewHiddenTextColor(i);
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2 = this.FlutterError;
        if (somaCardButtonShortcutBinding2 == null || (somaHideableTextView = somaCardButtonShortcutBinding2.WakelockPlusApiCompanion) == null) {
            return;
        }
        somaHideableTextView.setHideableTextViewHiddenTextColor(i);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding;
        SomaHideableTextView somaHideableTextView;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2;
        SomaTextView somaTextView;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding3;
        SomaButton somaButton;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding4;
        SomaTextView somaTextView2;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding5;
        SomaHideableTextView somaHideableTextView2;
        SomaTextView somaTextView3;
        SomaButton somaButton2;
        SomaHideableTextView somaHideableTextView3;
        SomaTextView somaTextView4;
        SomaTextView somaTextView5;
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                return;
            }
            SomaCardButtonShortcutBinding somaCardButtonShortcutBinding6 = this.FlutterError;
            if (somaCardButtonShortcutBinding6 != null && (somaTextView5 = somaCardButtonShortcutBinding6.ToggleMessageCompanion) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView5);
            }
            SomaCardButtonShortcutBinding somaCardButtonShortcutBinding7 = this.FlutterError;
            if (somaCardButtonShortcutBinding7 != null && (somaTextView4 = somaCardButtonShortcutBinding7.Messages_gKt) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView4);
            }
            SomaCardButtonShortcutBinding somaCardButtonShortcutBinding8 = this.FlutterError;
            if (somaCardButtonShortcutBinding8 != null && (somaHideableTextView3 = somaCardButtonShortcutBinding8.WakelockPlusApiCompanion) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaHideableTextView3);
            }
            SomaCardButtonShortcutBinding somaCardButtonShortcutBinding9 = this.FlutterError;
            if (somaCardButtonShortcutBinding9 != null && (somaButton2 = somaCardButtonShortcutBinding9.ColorUtilsCompanion) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaButton2);
            }
            SomaCardButtonShortcutBinding somaCardButtonShortcutBinding10 = this.FlutterError;
            if (somaCardButtonShortcutBinding10 != null) {
                setCurrentView(somaCardButtonShortcutBinding10.ColorUtils);
                return;
            }
            return;
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding11 = this.FlutterError;
        if (somaCardButtonShortcutBinding11 != null) {
            setCurrentView(somaCardButtonShortcutBinding11.ColorUtils);
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding12 = this.FlutterError;
        if (somaCardButtonShortcutBinding12 != null && (somaTextView3 = somaCardButtonShortcutBinding12.ToggleMessageCompanion) != null) {
            ViewExtentionKt.FlutterError(somaTextView3);
        }
        if (this.rightValue != null && (somaCardButtonShortcutBinding5 = this.FlutterError) != null && (somaHideableTextView2 = somaCardButtonShortcutBinding5.WakelockPlusApiCompanion) != null) {
            ViewExtentionKt.FlutterError(somaHideableTextView2);
        }
        if (this.rightSubtitle != null && (somaCardButtonShortcutBinding4 = this.FlutterError) != null && (somaTextView2 = somaCardButtonShortcutBinding4.Messages_gKt) != null) {
            ViewExtentionKt.FlutterError(somaTextView2);
        }
        if (this.buttonText != null && (somaCardButtonShortcutBinding3 = this.FlutterError) != null && (somaButton = somaCardButtonShortcutBinding3.ColorUtilsCompanion) != null) {
            ViewExtentionKt.FlutterError(somaButton);
        }
        if (getSubtitle() != null && (somaCardButtonShortcutBinding2 = this.FlutterError) != null && (somaTextView = somaCardButtonShortcutBinding2.ToggleMessage) != null) {
            ViewExtentionKt.FlutterError(somaTextView);
        }
        if (getValue() == null || (somaCardButtonShortcutBinding = this.FlutterError) == null || (somaHideableTextView = somaCardButtonShortcutBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) == null) {
            return;
        }
        ViewExtentionKt.FlutterError(somaHideableTextView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        FlutterError(this.ToggleMessageCompanion);
        ColorUtilsCompanion(this.WakelockPlusApiCompanion);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        SomaTextView somaTextView;
        ImageView imageView;
        FlutterError(this.ToggleMessageCompanion);
        int i = this.WakelockPlusApiCompanioncodec2;
        this.WakelockPlusApiCompanioncodec2 = i;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding != null && (imageView = somaCardButtonShortcutBinding.WakelockPlusApi) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
        }
        IsEnabledMessageCompanion(this.ArtificialStackFrames);
        IsEnabledMessage(this.ToggleMessage);
        FlutterError(this.Messages_gKt);
        int i2 = this.WakelockPlusApi;
        this.WakelockPlusApi = i2;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2 = this.FlutterError;
        if (somaCardButtonShortcutBinding2 == null || (somaTextView = somaCardButtonShortcutBinding2.ToggleMessageCompanion) == null) {
            return;
        }
        somaTextView.setTextColor(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        SomaTextView somaTextView;
        ImageView imageView;
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaSessionCompatMediaSessionImplApi28, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setRightSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplBase1));
        setRightValue(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatOnActiveChangeListener));
        setButtonText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi29));
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        ColorUtils(somaCardButtonShortcutBinding != null ? somaCardButtonShortcutBinding.ToggleMessage : null, getSubtitle());
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2 = this.FlutterError;
        ColorUtils(somaCardButtonShortcutBinding2 != null ? somaCardButtonShortcutBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0 : null, getValue());
        FlutterError(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, 0);
        this.WakelockPlusApiCompanioncodec2 = color;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding3 = this.FlutterError;
        if (somaCardButtonShortcutBinding3 != null && (imageView = somaCardButtonShortcutBinding3.WakelockPlusApi) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(imageView, color);
        }
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler, 0));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItem1, 0));
        FlutterError(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatRegistrationCallbackHandler, 0));
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItemApi21Impl, 0);
        this.WakelockPlusApi = color2;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding4 = this.FlutterError;
        if (somaCardButtonShortcutBinding4 != null && (somaTextView = somaCardButtonShortcutBinding4.ToggleMessageCompanion) != null) {
            somaTextView.setTextColor(color2);
        }
        ColorUtilsCompanion(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatRegistrationCallback, true));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtilsCompanion() {
        SomaHideableTextView somaHideableTextView;
        super.ColorUtilsCompanion();
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding == null || (somaHideableTextView = somaCardButtonShortcutBinding.WakelockPlusApiCompanion) == null) {
            return;
        }
        somaHideableTextView.setHide(true);
        String prefix = somaHideableTextView.getPrefix();
        if (prefix == null) {
            prefix = somaHideableTextView.getResources().getString(R.string.WakelockPlusApiCompanion);
            Intrinsics.checkNotNullExpressionValue(prefix, "");
        }
        somaHideableTextView.setPrefix(prefix);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        super.IsEnabledMessageCompanion();
        String str = this.rightSubtitle;
        if (str != null) {
            setRightSubtitle(str);
        }
        CharSequence charSequence = this.rightValue;
        if (charSequence != null) {
            setRightValue(charSequence);
        }
        IsEnabledMessageCompanion(this.buttonText);
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        ColorUtils(somaCardButtonShortcutBinding != null ? somaCardButtonShortcutBinding.ToggleMessage : null, getSubtitle());
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2 = this.FlutterError;
        ColorUtils(somaCardButtonShortcutBinding2 != null ? somaCardButtonShortcutBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0 : null, getValue());
        setButtonClickListener(this.ColorUtils);
        setOnClickListener(this.IsEnabledMessage);
    }

    private final void IsEnabledMessageCompanion(String p0) {
        SomaButton somaButton;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding == null || (somaButton = somaCardButtonShortcutBinding.ColorUtilsCompanion) == null) {
            return;
        }
        String str = p0;
        if (str == null || str.length() == 0) {
            ViewExtentionKt.IsEnabledMessageCompanion(somaButton);
        } else {
            somaButton.setText(str);
            ViewExtentionKt.FlutterError(somaButton);
        }
    }

    private final void WakelockPlusApi() {
        SomaTextView somaTextView;
        SomaHideableTextView somaHideableTextView;
        SomaTextView somaTextView2;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding;
        SomaHideableTextView somaHideableTextView2;
        SomaTextView somaTextView3;
        SomaHideableTextView somaHideableTextView3;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding2 = this.FlutterError;
        if (somaCardButtonShortcutBinding2 != null && (somaTextView2 = somaCardButtonShortcutBinding2.ToggleMessage) != null && somaTextView2.getVisibility() == 8 && (somaCardButtonShortcutBinding = this.FlutterError) != null && (somaHideableTextView2 = somaCardButtonShortcutBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) != null && somaHideableTextView2.getVisibility() == 8) {
            SomaCardButtonShortcutBinding somaCardButtonShortcutBinding3 = this.FlutterError;
            if (somaCardButtonShortcutBinding3 != null && (somaHideableTextView3 = somaCardButtonShortcutBinding3.WakelockPlusApiCompanion) != null) {
                SomaHideableTextView somaHideableTextView4 = somaHideableTextView3;
                somaHideableTextView4.setTextAlignment(2);
                somaHideableTextView4.setGravity(8388611);
            }
            SomaCardButtonShortcutBinding somaCardButtonShortcutBinding4 = this.FlutterError;
            if (somaCardButtonShortcutBinding4 == null || (somaTextView3 = somaCardButtonShortcutBinding4.Messages_gKt) == null) {
                return;
            }
            somaTextView3.setTextAlignment(2);
            somaTextView3.setGravity(8388611);
            return;
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding5 = this.FlutterError;
        if (somaCardButtonShortcutBinding5 != null && (somaHideableTextView = somaCardButtonShortcutBinding5.WakelockPlusApiCompanion) != null) {
            SomaHideableTextView somaHideableTextView5 = somaHideableTextView;
            somaHideableTextView5.setTextAlignment(3);
            somaHideableTextView5.setGravity(8388613);
        }
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding6 = this.FlutterError;
        if (somaCardButtonShortcutBinding6 == null || (somaTextView = somaCardButtonShortcutBinding6.Messages_gKt) == null) {
            return;
        }
        somaTextView.setTextAlignment(3);
        somaTextView.setGravity(8388613);
    }

    public final void setButtonClickListener(final Function1<? super View, Unit> clickListener) {
        SomaButton somaButton;
        this.ColorUtils = clickListener;
        SomaCardButtonShortcutBinding somaCardButtonShortcutBinding = this.FlutterError;
        if (somaCardButtonShortcutBinding == null || (somaButton = somaCardButtonShortcutBinding.ColorUtilsCompanion) == null) {
            return;
        }
        somaButton.setOnClickListener(clickListener != null ? new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardButtonShortcut$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardButtonShortcut.IsEnabledMessageCompanion(clickListener, view);
            }
        } : null);
    }

    @Override // com.xpinc.soma.cards.SomaCard, android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.IsEnabledMessage = onClickListener;
        setClickable(onClickListener != null);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, View view) {
        Callback.onClick_enter(view);
        try {
            function1.invoke(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public final CharSequence getRightValue() {
        return this.rightValue;
    }

    public final String getRightSubtitle() {
        return this.rightSubtitle;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardButtonShortcut(Context context, AttributeSet attributeSet, int i) {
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
    public SomaCardButtonShortcut(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardButtonShortcut(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
