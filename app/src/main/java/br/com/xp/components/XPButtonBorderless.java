package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001KB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0014J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0014J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\fJ\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u001e¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u0014J\u0019\u0010)\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\u0014J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\fJ\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u0014R\"\u00102\u001a\u0002018\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010F\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\f"}, d2 = {"Lbr/com/xp/components/XPButtonBorderless;", "Lbr/com/xp/components/XPBaseButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "buttonTextColor", "", "setButtonTextColor", "(I)V", "", "buttonTextSpacing", "setButtonTextSpacing", "(F)V", "buttonIcon", "setButtonIcon", "setButtonIconVisible", "()V", "setButtonIconGone", "buttonTextSize", "setButtonTextSize", "setButtonTitleGone", "setButtonTitleVisible", "", "string", "setButtonText", "(Ljava/lang/String;)V", "", "bool", "setButtonTextAllCaps", "(Z)V", "buttonState", "setButtonState", "boolean", "setButtonEnabled", "ColorUtils", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "setDisabled", TtmlNode.ATTR_TTS_COLOR, "setButtonLoadingColor", "buttonTextStyle", "setButtonTextStyle", "setEnabled", "Landroid/widget/TextView;", "textViewButtonTitle", "Landroid/widget/TextView;", "getTextViewButtonTitle", "()Landroid/widget/TextView;", "setTextViewButtonTitle", "(Landroid/widget/TextView;)V", "Landroid/widget/ImageView;", "imageViewButtonIcon", "Landroid/widget/ImageView;", "getImageViewButtonIcon", "()Landroid/widget/ImageView;", "setImageViewButtonIcon", "(Landroid/widget/ImageView;)V", "Lbr/com/xp/components/XPProgressView;", "lottiAnimationProgress", "Lbr/com/xp/components/XPProgressView;", "getLottiAnimationProgress", "()Lbr/com/xp/components/XPProgressView;", "setLottiAnimationProgress", "(Lbr/com/xp/components/XPProgressView;)V", "textColorButton", "I", "getTextColorButton", "()I", "setTextColorButton", "XPButtonState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPButtonBorderless extends XPBaseButton {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private ImageView imageViewButtonIcon;
    private XPProgressView lottiAnimationProgress;
    private int textColorButton;
    private TextView textViewButtonTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPButtonBorderless(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SystemBarStyleCompanionauto1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.R);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.Rid, true);
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.SystemBarStyleCompaniondark1, 0.0f);
        float f2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.SystemBarStyle, 14.0f);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.ViewTreeFullyDrawnReporterOwnerfindViewTreeFullyDrawnReporterOwner2, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.SystemBarStyleCompanion, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ICustomTabsCallbackDefault)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ColorUtilsCompanion, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        this.textViewButtonTitle = (TextView) getChildAt(0).findViewById(R.id.MediaBrowserCompatItemCallback);
        this.imageViewButtonIcon = (ImageView) getChildAt(0).findViewById(R.id.ICustomTabsCallbackStubProxy);
        this.lottiAnimationProgress = (XPProgressView) getChildAt(0).findViewById(R.id.IEngagementSignalsCallback_Parcel);
        this.textColorButton = color;
        if (string == null) {
            int i2 = ColorUtilsCompanion + 111;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        } else {
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f2);
        setButtonTextColor(color);
        setButtonTextStyle(i);
        setButtonTextSpacing(f);
        setButtonEnabled(z);
        int i4 = ColorUtilsCompanion + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextColor(int buttonTextColor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.textColorButton = buttonTextColor;
            this.textViewButtonTitle.setTextColor(buttonTextColor);
        } else {
            this.textColorButton = buttonTextColor;
            this.textViewButtonTitle.setTextColor(buttonTextColor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonTextSpacing(float buttonTextSpacing) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.textViewButtonTitle.setLetterSpacing(buttonTextSpacing);
        int i4 = ColorUtilsCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonIcon(int buttonIcon) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        setButtonIconVisible();
        this.imageViewButtonIcon.setImageResource(buttonIcon);
        int i4 = ColorUtilsCompanion + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonIconVisible() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            KotlinExtensionsKt.ToggleMessageCompanion(this.imageViewButtonIcon);
        } else {
            KotlinExtensionsKt.ToggleMessageCompanion(this.imageViewButtonIcon);
            throw null;
        }
    }

    public final void setButtonIconGone() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            KotlinExtensionsKt.ColorUtils(this.imageViewButtonIcon);
            int i3 = 54 / 0;
        } else {
            KotlinExtensionsKt.ColorUtils(this.imageViewButtonIcon);
        }
        int i4 = ColorUtilsCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.textViewButtonTitle.setTextSize(buttonTextSize);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.textViewButtonTitle.setTextSize(buttonTextSize);
        int i3 = ColorUtilsCompanion + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
    }

    public final void setButtonTitleGone() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.ColorUtils(this.textViewButtonTitle);
        int i4 = FlutterError + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setButtonTitleVisible() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            KotlinExtensionsKt.ToggleMessageCompanion(this.textViewButtonTitle);
            throw null;
        }
        KotlinExtensionsKt.ToggleMessageCompanion(this.textViewButtonTitle);
        int i3 = FlutterError + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.textViewButtonTitle.setText(string);
            throw null;
        }
        this.textViewButtonTitle.setText(string);
        int i3 = FlutterError + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonTextAllCaps(boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.textViewButtonTitle.setAllCaps(bool);
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonState(int buttonState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (buttonState == 0) {
            setDisabled();
            return;
        }
        if (buttonState == 1) {
            setEnabled();
            return;
        }
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        if (buttonState == 2) {
            ColorUtils();
            int i7 = ColorUtilsCompanion + 23;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setButtonEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!z) {
            setDisabled();
            return;
        }
        setEnabled();
        int i3 = FlutterError + 111;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 18 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        setDisabled();
        this.lottiAnimationProgress.setVisibility(0);
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        getChildAt(0).setOnClickListener(l);
    }

    public final void setDisabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        getChildAt(0).setEnabled(false);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ToggleMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        TextView textView = this.textViewButtonTitle;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        getChildAt(0).setClickable(false);
        int i4 = ColorUtilsCompanion + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonLoadingColor(int color) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPProgressView xPProgressView = this.lottiAnimationProgress;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        xPProgressView.setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(color)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int i4 = ColorUtilsCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setButtonTextStyle(int buttonTextStyle) {
        int i = 2 % 2;
        if (buttonTextStyle != 0) {
            this.textViewButtonTitle.setTypeface(null, 0);
            int i2 = FlutterError + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            this.textViewButtonTitle.setTypeface(null, 0);
        } else {
            this.textViewButtonTitle.setTypeface(null, 1);
        }
    }

    @Override // br.com.xp.components.XPBaseButton
    public final void setEnabled() {
        XPProgressView xPProgressView;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            getChildAt(1).setEnabled(true);
            setBackgroundResource(R.drawable.IsEnabledMessageCompanion);
            this.textViewButtonTitle.setTextColor(this.textColorButton);
            getChildAt(1).setClickable(false);
            xPProgressView = this.lottiAnimationProgress;
            i = 88;
        } else {
            getChildAt(0).setEnabled(true);
            setBackgroundResource(R.drawable.IsEnabledMessageCompanion);
            this.textViewButtonTitle.setTextColor(this.textColorButton);
            getChildAt(0).setClickable(true);
            xPProgressView = this.lottiAnimationProgress;
            i = 8;
        }
        xPProgressView.setVisibility(i);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPButtonBorderless$XPButtonState;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class XPButtonState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPButtonBorderless$XPButtonState$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 11 / 0;
            }
        }
    }

    public final void setTextViewButtonTitle(TextView textView) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(textView, "");
        this.textViewButtonTitle = textView;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setTextColorButton(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        this.textColorButton = i;
        if (i5 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i4 + 111;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setLottiAnimationProgress(XPProgressView xPProgressView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressView, "");
        this.lottiAnimationProgress = xPProgressView;
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        int i5 = FlutterError + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 39 / 0;
        }
    }

    public final void setImageViewButtonIcon(ImageView imageView) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageView, "");
        this.imageViewButtonIcon = imageView;
        int i4 = FlutterError + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final TextView getTextViewButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.textViewButtonTitle;
        }
        throw null;
    }

    public final int getTextColorButton() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.textColorButton;
        if (i3 != 0) {
            int i5 = 95 / 0;
        }
        return i4;
    }

    public final XPProgressView getLottiAnimationProgress() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lottiAnimationProgress;
        }
        throw null;
    }

    public final ImageView getImageViewButtonIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ImageView imageView = this.imageViewButtonIcon;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return imageView;
    }
}
