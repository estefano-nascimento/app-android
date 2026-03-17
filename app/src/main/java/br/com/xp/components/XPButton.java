package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import br.com.xp.shared.extensions.AnimationExtensionsKt;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001VB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u0014J\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u0018J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u001cJ\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u001cJ\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u0010J\u0015\u0010*\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b*\u0010\u0014J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\f¢\u0006\u0004\b,\u0010\u0010J\u000f\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u001cJ\u000f\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b.\u0010\u001cJ\u0015\u0010\n\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0011¢\u0006\u0004\b\n\u0010\u0014J\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u001cJ=\u00103\u001a\u00020\u000e2\u0014\u0010\r\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030/\u0018\u00010/2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u0015H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u000e¢\u0006\u0004\b9\u0010\u001cJ\u0017\u0010:\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b:\u0010\u0014J\u0015\u0010;\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b;\u0010\u0014J\u0017\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010\u0014J\u000f\u0010>\u001a\u00020\u000eH\u0016¢\u0006\u0004\b>\u0010\u001cJ\u001f\u0010?\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0014¢\u0006\u0004\b?\u0010@R\u0016\u0010.\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010AR\u0011\u0010-\u001a\u00020B8\u0006¢\u0006\u0006\n\u0004\b\n\u0010CR\"\u0010E\u001a\u00020D8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010K\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u0010R\"\u0010P\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010L\u001a\u0004\bP\u0010N\"\u0004\bQ\u0010\u0010R\u0014\u0010T\u001a\u00020R8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010SR\u0014\u0010\u000f\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010UR\u0014\u0010\n\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bT\u0010U"}, d2 = {"Lbr/com/xp/components/XPButton;", "Lbr/com/xp/components/XPBaseButton;", "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyButtonXpBinding;", "FlutterError", "()Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyButtonXpBinding;", "", "p0", "", "IsEnabledMessageCompanion", "(Z)V", "", "buttonState", "setButtonState", "(I)V", "", "buttonTextSpacing", "setButtonTextSpacing", "(F)V", "buttonIcon", "setButtonIcon", "setButtonIconVisible", "()V", "setButtonIconGone", TtmlNode.ATTR_TTS_COLOR, "setIconColor", "buttonTextSize", "setButtonTextSize", "setButtonTitleGone", "setButtonTitleVisible", "", "string", "setButtonText", "(Ljava/lang/String;)V", "bool", "setButtonTextAllCaps", "setButtonTextColor", "boolean", "setButtonEnabled", "IsEnabledMessage", "ColorUtils", "Landroidx/dynamicanimation/animation/DynamicAnimation;", "p1", "p2", "p3", "onAnimationEnd", "(Landroidx/dynamicanimation/animation/DynamicAnimation;ZFF)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "setDisabled", "setButtonLoadingColor", "setButtonLoadingColorWithoutGetColor", "buttonTextStyle", "setButtonTextStyle", "setEnabled", "onMeasure", "(II)V", "Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyButtonXpBinding;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "imageViewButtonIcon", "Landroid/widget/ImageView;", "getImageViewButtonIcon", "()Landroid/widget/ImageView;", "setImageViewButtonIcon", "(Landroid/widget/ImageView;)V", "blocked", "Z", "getBlocked", "()Z", "setBlocked", "isLoading", "setLoading", "Landroidx/dynamicanimation/animation/SpringAnimation;", "Landroidx/dynamicanimation/animation/SpringAnimation;", "ColorUtilsCompanion", "I", "XPButtonState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPButton extends XPBaseButton implements DynamicAnimation.OnAnimationEndListener {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SpringAnimation ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextView IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private LoginLegacyButtonXpBinding ColorUtils;
    private final int IsEnabledMessageCompanion;
    private boolean blocked;
    public ImageView imageViewButtonIcon;
    private boolean isLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ViewTreeOnBackPressedDispatcherOwner);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ViewTreeFullyDrawnReporterOwner, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SystemBarStyleCompanionlight1, true);
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.ViewTreeOnBackPressedDispatcherOwnerfindViewTreeOnBackPressedDispatcherOwner1, 0.14f);
        float f2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResultLauncherHolder, 14.0f);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ViewTreeOnBackPressedDispatcherOwnerfindViewTreeOnBackPressedDispatcherOwner2, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResult11, 0);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResultkey1, false);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewTreeFullyDrawnReporterOwnerfindViewTreeFullyDrawnReporterOwner1, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        this.FlutterError = color;
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityComposeUtilsKt, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ICustomTabsCallbackDefault)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        this.IsEnabledMessageCompanion = color2;
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.ColorUtils = LoginLegacyButtonXpBinding.ColorUtils((LayoutInflater) systemService, this);
        setOrientation(0);
        setGravity(17);
        View viewFindViewById = this.ColorUtils.ColorUtils().getChildAt(0).findViewById(R.id.MediaBrowserCompatItemCallback);
        Intrinsics.checkNotNull(viewFindViewById, "");
        this.IsEnabledMessage = (TextView) viewFindViewById;
        View viewFindViewById2 = this.ColorUtils.ColorUtils().getChildAt(0).findViewById(R.id.ICustomTabsCallbackStubProxy);
        Intrinsics.checkNotNull(viewFindViewById2, "");
        setImageViewButtonIcon((ImageView) viewFindViewById2);
        View view = this.ColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view, "");
        this.ColorUtilsCompanion = AnimationExtensionsKt.FlutterError$default(view, 0.0f, null, 3, null);
        if (string == null) {
            int i = 2 % 2;
        } else {
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f2);
        if (resourceId != -1) {
            int i2 = ToggleMessageCompanion + 115;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            setButtonIcon(resourceId);
        }
        setButtonTextSpacing(f);
        setButtonEnabled(z);
        IsEnabledMessageCompanion(z3);
        setButtonTextStyle(resourceId2);
        setButtonTextAllCaps(z2);
        setBackgroundColor(color);
        setButtonTextColor(color2);
        int i4 = ToggleMessage + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
    }

    public final ImageView getImageViewButtonIcon() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ImageView imageView = this.imageViewButtonIcon;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ToggleMessage + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return null;
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0) {
            IsEnabledMessage();
        }
        int i3 = ToggleMessage + 39;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonState(int buttonState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 93;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (buttonState == 0) {
            setDisabled();
            int i5 = ToggleMessageCompanion + 61;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        if (buttonState == 1) {
            setEnabled();
            return;
        }
        if (buttonState == 2) {
            ColorUtils();
        } else if (buttonState == 3) {
            int i7 = i2 + 27;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            IsEnabledMessage();
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonTextSpacing(float buttonTextSpacing) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.setLetterSpacing(buttonTextSpacing);
            throw null;
        }
        this.IsEnabledMessage.setLetterSpacing(buttonTextSpacing);
        int i3 = ToggleMessage + 39;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonIcon(int buttonIcon) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            setButtonIconVisible();
            getImageViewButtonIcon().setImageResource(buttonIcon);
            int i3 = 8 / 0;
        } else {
            setButtonIconVisible();
            getImageViewButtonIcon().setImageResource(buttonIcon);
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonIconVisible() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ImageView imageViewButtonIcon = getImageViewButtonIcon();
        if (i3 != 0) {
            KotlinExtensionsKt.ToggleMessageCompanion(imageViewButtonIcon);
        } else {
            KotlinExtensionsKt.ToggleMessageCompanion(imageViewButtonIcon);
            throw null;
        }
    }

    public final void setButtonIconGone() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.ColorUtils(getImageViewButtonIcon());
        int i4 = ToggleMessage + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }

    public final void setIconColor(int color) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ExtentionsKt.ColorUtils(getImageViewButtonIcon(), color);
        int i4 = ToggleMessageCompanion + 53;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.setTextSize(buttonTextSize);
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.setTextSize(buttonTextSize);
        int i3 = ToggleMessage + 11;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void setButtonTitleGone() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            KotlinExtensionsKt.ColorUtils(this.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        KotlinExtensionsKt.ColorUtils(this.IsEnabledMessage);
        int i3 = ToggleMessage + 51;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setButtonTitleVisible() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            KotlinExtensionsKt.ToggleMessageCompanion(this.IsEnabledMessage);
            throw null;
        }
        KotlinExtensionsKt.ToggleMessageCompanion(this.IsEnabledMessage);
        int i3 = ToggleMessage + 31;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.setText(string);
        } else {
            this.IsEnabledMessage.setText(string);
            int i3 = 20 / 0;
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonTextAllCaps(boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setAllCaps(bool);
        int i4 = ToggleMessageCompanion + 13;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }

    public final void setButtonTextColor(int color) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.setTextColor(color);
            throw null;
        }
        this.IsEnabledMessage.setTextColor(color);
        int i3 = ToggleMessageCompanion + 7;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        setDisabled();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if ((!r4) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r4 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r4 = br.com.xp.components.XPButton.ToggleMessageCompanion + 53;
        br.com.xp.components.XPButton.ToggleMessage = r4 % 128;
        r4 = r4 % 2;
        setEnabled();
        r4 = br.com.xp.components.XPButton.ToggleMessageCompanion + 83;
        br.com.xp.components.XPButton.ToggleMessage = r4 % 128;
        r4 = r4 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setButtonEnabled(boolean r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPButton.ToggleMessageCompanion
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xp.components.XPButton.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1a
            r3.setEnabled(r4)
            r1 = 59
            int r1 = r1 / 0
            r1 = 1
            r4 = r4 ^ r1
            if (r4 == r1) goto L35
            goto L1f
        L1a:
            r3.setEnabled(r4)
            if (r4 == 0) goto L35
        L1f:
            int r4 = br.com.xp.components.XPButton.ToggleMessageCompanion
            int r4 = r4 + 53
            int r1 = r4 % 128
            br.com.xp.components.XPButton.ToggleMessage = r1
            int r4 = r4 % r0
            r3.setEnabled()
            int r4 = br.com.xp.components.XPButton.ToggleMessageCompanion
            int r4 = r4 + 83
            int r1 = r4 % 128
            br.com.xp.components.XPButton.ToggleMessage = r1
            int r4 = r4 % r0
            return
        L35:
            r3.setDisabled()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPButton.setButtonEnabled(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a A[PHI: r1 r4
      0x003a: PHI (r1v7 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>) = 
      (r1v6 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>)
      (r1v11 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>)
     binds: [B:8:0x0038, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r4v3 int) = (r4v2 int), (r4v6 int) binds: [B:8:0x0038, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPButton.ToggleMessageCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.components.XPButton.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L26
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.ColorUtilsCompanion
            r1.ColorUtils()
            r1 = 1
            r7.isLoading = r1
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.ColorUtilsCompanion
            r4 = r7
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r4 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r4
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r4 = r1.indexOf(r4)
            if (r4 < 0) goto L4f
            goto L3a
        L26:
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.ColorUtilsCompanion
            r1.ColorUtils()
            r7.isLoading = r2
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.ColorUtilsCompanion
            r4 = r7
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r4 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r4
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r4 = r1.indexOf(r4)
            if (r4 < 0) goto L4f
        L3a:
            int r5 = br.com.xp.components.XPButton.ToggleMessage
            int r5 = r5 + 55
            int r6 = r5 % 128
            br.com.xp.components.XPButton.ToggleMessageCompanion = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L4c
            r1.set(r4, r3)
            r0 = 58
            int r0 = r0 / r2
            goto L4f
        L4c:
            r1.set(r4, r3)
        L4f:
            r7.setButtonTitleGone()
            r7.setDisabled()
            int r0 = br.com.xp.xpviewcomponents.R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1
            r7.setButtonIcon(r0)
            r7.setOnClickListener(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPButton.IsEnabledMessage():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPButton.ToggleMessage
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xp.components.XPButton.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L35
            android.view.View r1 = r5.getChildAt(r3)
            r1.setEnabled(r2)
            android.view.View r1 = r5.getChildAt(r3)
            r1.setClickable(r2)
            r5.setButtonTitleGone()
            int r1 = r5.getMeasuredWidth()
            r5.setMinimumWidth(r1)
            br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding r1 = r5.ColorUtils
            android.view.View r1 = r1.ColorUtilsCompanion
            r1.setVisibility(r2)
            boolean r1 = r5.isLoading
            r1 = r1 ^ r2
            if (r1 == 0) goto L7c
            goto L58
        L35:
            android.view.View r1 = r5.getChildAt(r3)
            r1.setEnabled(r3)
            android.view.View r1 = r5.getChildAt(r3)
            r1.setClickable(r3)
            r5.setButtonTitleGone()
            int r1 = r5.getMeasuredWidth()
            r5.setMinimumWidth(r1)
            br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding r1 = r5.ColorUtils
            android.view.View r1 = r1.ColorUtilsCompanion
            r1.setVisibility(r3)
            boolean r1 = r5.isLoading
            if (r1 != 0) goto L7c
        L58:
            androidx.dynamicanimation.animation.SpringAnimation r1 = r5.ColorUtilsCompanion
            r1.FlutterError()
            androidx.dynamicanimation.animation.SpringAnimation r1 = r5.ColorUtilsCompanion
            r3 = r5
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r3 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r3
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r4 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            boolean r4 = r4.contains(r3)
            if (r4 != 0) goto L7c
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            r1.add(r3)
            int r1 = br.com.xp.components.XPButton.ToggleMessageCompanion
            int r1 = r1 + 67
            int r3 = r1 % 128
            br.com.xp.components.XPButton.ToggleMessage = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L7c
            r0 = 4
            int r0 = r0 % r0
        L7c:
            r5.isLoading = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPButton.ColorUtils():void");
    }

    public final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        setButtonLoadingColorWithoutGetColor(p0);
        setButtonState(2);
        int i4 = ToggleMessage + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        setButtonState(i2 % 2 != 0 ? 0 : 1);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation<? extends DynamicAnimation<?>> p0, boolean p1, float p2, float p3) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        SpringAnimation springAnimation = i2 % 2 == 0 ? this.ColorUtilsCompanion : this.ColorUtilsCompanion;
        springAnimation.ICustomTabsCallbackStubProxy = 0.0f;
        springAnimation.ICustomTabsCallback = true;
        this.ColorUtilsCompanion.FlutterError();
        int i3 = ToggleMessage + 69;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        int i = 2 % 2;
        if (this.blocked) {
            return;
        }
        int i2 = ToggleMessage + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        if (childAt != null) {
            int i4 = ToggleMessageCompanion + 73;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            childAt.setOnClickListener(l);
        }
    }

    public final void setDisabled() {
        int i = 2 % 2;
        this.isLoading = false;
        this.ColorUtilsCompanion.ColorUtils();
        ArrayList<DynamicAnimation.OnAnimationEndListener> arrayList = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            int i2 = ToggleMessage + 107;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.set(iIndexOf, null);
        }
        getChildAt(0).setEnabled(false);
        getChildAt(0).setClickable(false);
        this.ColorUtils.ColorUtilsCompanion.setVisibility(8);
        this.IsEnabledMessage.setVisibility(0);
        int i4 = ToggleMessage + 41;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonLoadingColor(int color) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View view = this.ColorUtils.ColorUtilsCompanion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        view.setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(color)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int i4 = ToggleMessageCompanion + 43;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setButtonLoadingColorWithoutGetColor(int color) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.ColorUtilsCompanion.setBackgroundColor(color);
        } else {
            this.ColorUtils.ColorUtilsCompanion.setBackgroundColor(color);
            throw null;
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonTextStyle(int buttonTextStyle) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (buttonTextStyle == 0) {
            this.IsEnabledMessage.setTypeface(null, 1);
            return;
        }
        this.IsEnabledMessage.setTypeface(null, 0);
        int i4 = ToggleMessage + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setEnabled() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isLoading = false;
        getChildAt(0).setEnabled(true);
        getChildAt(0).setClickable(true);
        this.ColorUtils.ColorUtilsCompanion.setVisibility(8);
        this.ColorUtilsCompanion.ColorUtils();
        ArrayList<DynamicAnimation.OnAnimationEndListener> arrayList = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
            int i4 = ToggleMessage + 25;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 4;
            }
        }
        setBackgroundColor(this.FlutterError);
        setButtonTextColor(this.IsEnabledMessageCompanion);
        setButtonIconGone();
        setButtonTitleVisible();
        this.IsEnabledMessage.animate().alpha(1.0f).start();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected final void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onMeasure(p0, p1);
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtilsCompanion.getLayoutParams();
        layoutParams.width = getMeasuredHeight() / 2;
        this.ColorUtils.ColorUtilsCompanion.setLayoutParams(layoutParams);
        int i4 = ToggleMessageCompanion + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPButton$XPButtonState;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class XPButtonState {
        private static int ColorUtils = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static int FlutterError = 1;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPButton$XPButtonState$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = FlutterError + 93;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    public final void setLoading(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 103;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.isLoading = z;
        if (i4 != 0) {
            int i5 = 98 / 0;
        }
        int i6 = i2 + 81;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 87 / 0;
        }
    }

    public final void setImageViewButtonIcon(ImageView imageView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageView, "");
        this.imageViewButtonIcon = imageView;
        int i4 = ToggleMessage + 103;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBlocked(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.blocked = z;
        int i5 = i3 + 93;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean isLoading() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 107;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isLoading;
        int i5 = i2 + 113;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return z;
    }

    public final boolean getBlocked() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 77;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.blocked;
        int i5 = i2 + 93;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final LoginLegacyButtonXpBinding FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LoginLegacyButtonXpBinding loginLegacyButtonXpBinding = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return loginLegacyButtonXpBinding;
    }
}
