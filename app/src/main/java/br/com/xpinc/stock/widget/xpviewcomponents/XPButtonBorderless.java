package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001DB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0014J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0014J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\fJ\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u001e¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u0014J\u0019\u0010)\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\u0014J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\fJ\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u0014R\"\u00102\u001a\u0002018\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010?\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonBorderless;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBaseButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "buttonTextColor", "", "setButtonTextColor", "(I)V", "", "buttonTextSpacing", "setButtonTextSpacing", "(F)V", "buttonIcon", "setButtonIcon", "setButtonIconVisible", "()V", "setButtonIconGone", "buttonTextSize", "setButtonTextSize", "setButtonTitleGone", "setButtonTitleVisible", "", "string", "setButtonText", "(Ljava/lang/String;)V", "", "bool", "setButtonTextAllCaps", "(Z)V", "buttonState", "setButtonState", "boolean", "setButtonEnabled", "ColorUtilsCompanion", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "setDisabled", TtmlNode.ATTR_TTS_COLOR, "setButtonLoadingColor", "buttonTextStyle", "setButtonTextStyle", "setEnabled", "Landroid/widget/TextView;", "textViewButtonTitle", "Landroid/widget/TextView;", "getTextViewButtonTitle", "()Landroid/widget/TextView;", "setTextViewButtonTitle", "(Landroid/widget/TextView;)V", "Landroid/widget/ImageView;", "imageViewButtonIcon", "Landroid/widget/ImageView;", "getImageViewButtonIcon", "()Landroid/widget/ImageView;", "setImageViewButtonIcon", "(Landroid/widget/ImageView;)V", "textColorButton", "I", "getTextColorButton", "()I", "setTextColorButton", "XPButtonState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPButtonBorderless extends XPBaseButton {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private ImageView imageViewButtonIcon;
    private int textColorButton;
    private TextView textViewButtonTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPButtonBorderless(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultCallerLauncherresultContract21, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultLauncherKt);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultKt, true);
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResultRegistryCallbackAndContract, 0.0f);
        float f2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResultCallerLauncherresultContract2, 14.0f);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.ActivityResultRegistry, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultLauncher, ContextExtensionKt.ColorUtils(context, R.color.ColorUtilsCompanion));
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ColorUtils, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        this.textViewButtonTitle = (TextView) getChildAt(0).findViewById(R.id.MediaBrowserCompatServiceBinderWrapper);
        this.imageViewButtonIcon = (ImageView) getChildAt(0).findViewById(R.id.IPostMessageServiceStubProxy);
        this.textColorButton = color;
        if (string == null) {
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        } else {
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f2);
        setButtonTextColor(color);
        setButtonTextStyle(i);
        setButtonTextSpacing(f);
        setButtonEnabled(z);
        int i5 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setButtonTextColor(int buttonTextColor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.textColorButton = buttonTextColor;
            this.textViewButtonTitle.setTextColor(buttonTextColor);
            throw null;
        }
        this.textColorButton = buttonTextColor;
        this.textViewButtonTitle.setTextColor(buttonTextColor);
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonTextSpacing(float buttonTextSpacing) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.textViewButtonTitle.setLetterSpacing(buttonTextSpacing);
            obj.hashCode();
            throw null;
        }
        this.textViewButtonTitle.setLetterSpacing(buttonTextSpacing);
        int i3 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonIcon(int buttonIcon) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        setButtonIconVisible();
        this.imageViewButtonIcon.setImageResource(buttonIcon);
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonIconVisible() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.ColorUtilsCompanion(this.imageViewButtonIcon);
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    public final void setButtonIconGone() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) this.imageViewButtonIcon);
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.textViewButtonTitle.setTextSize(buttonTextSize);
            int i3 = 33 / 0;
        } else {
            this.textViewButtonTitle.setTextSize(buttonTextSize);
        }
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setButtonTitleGone() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) this.textViewButtonTitle);
        } else {
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) this.textViewButtonTitle);
            throw null;
        }
    }

    public final void setButtonTitleVisible() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.ColorUtilsCompanion(this.textViewButtonTitle);
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.textViewButtonTitle.setText(string);
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonTextAllCaps(boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.textViewButtonTitle.setAllCaps(bool);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.textViewButtonTitle.setAllCaps(bool);
        int i3 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonState(int buttonState) {
        int i = 2 % 2;
        if (buttonState == 0) {
            setDisabled();
            int i2 = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = IsEnabledMessageCompanion + 97;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        if (i4 % 2 != 0 ? buttonState == 1 : buttonState == 0) {
            setEnabled();
            return;
        }
        if (buttonState == 2) {
            int i6 = i5 + 117;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                ColorUtilsCompanion();
            } else {
                ColorUtilsCompanion();
                int i7 = 43 / 0;
            }
        }
    }

    public final void setButtonEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!z) {
            setDisabled();
            return;
        }
        setEnabled();
        int i3 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 9 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        setDisabled();
        findViewById(R.id.MediaBrowserCompatCustomActionCallback).setVisibility(0);
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        getChildAt(0).setOnClickListener(l);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDisabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        getChildAt(0).setEnabled(false);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setBackgroundColor(ContextExtensionKt.ColorUtils(context, R.color.IsEnabledMessageCompanion));
        TextView textView = this.textViewButtonTitle;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        textView.setTextColor(ContextExtensionKt.ColorUtils(context2, R.color.IsEnabledMessage));
        getChildAt(0).setClickable(false);
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonLoadingColor(int color) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewFindViewById = findViewById(R.id.MediaBrowserCompatCustomActionCallback);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        viewFindViewById.setBackgroundColor(ContextExtensionKt.ColorUtils(context, color));
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonTextStyle(int buttonTextStyle) {
        int i = 2 % 2;
        if (buttonTextStyle != 0) {
            this.textViewButtonTitle.setTypeface(null, 0);
            int i2 = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            this.textViewButtonTitle.setTypeface(null, 0);
        } else {
            this.textViewButtonTitle.setTypeface(null, 1);
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        getChildAt(0).setEnabled(true);
        setBackgroundResource(R.drawable.FlutterError);
        this.textViewButtonTitle.setTextColor(this.textColorButton);
        getChildAt(0).setClickable(true);
        findViewById(R.id.MediaBrowserCompatCustomActionCallback).setVisibility(8);
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonBorderless$XPButtonState;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class XPButtonState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonBorderless$XPButtonState$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = FlutterError + 81;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 79 / 0;
            }
        }
    }

    public final void setTextViewButtonTitle(TextView textView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(textView, "");
        this.textViewButtonTitle = textView;
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTextColorButton(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 79;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        this.textColorButton = i;
        int i6 = i4 + 9;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void setImageViewButtonIcon(ImageView imageView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageView, "");
        this.imageViewButtonIcon = imageView;
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TextView getTextViewButtonTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        TextView textView = this.textViewButtonTitle;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 65 / 0;
        }
        return textView;
    }

    public final int getTextColorButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.textColorButton;
        int i6 = i3 + 125;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final ImageView getImageViewButtonIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imageViewButtonIcon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
