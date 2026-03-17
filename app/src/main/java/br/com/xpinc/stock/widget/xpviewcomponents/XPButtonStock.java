package br.com.xpinc.stock.widget.xpviewcomponents;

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
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.AnimationExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001SB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u0011J\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u0015J\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u0019J\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010\u0019J\u0019\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\rJ\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b'\u0010\u0011J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010\rJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0019J\u000f\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010\u0019J\u0015\u0010+\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000e¢\u0006\u0004\b+\u0010\u0011J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0019J=\u00101\u001a\u00020\u000b2\u0014\u0010\n\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030-\u0018\u00010-2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000b¢\u0006\u0004\b7\u0010\u0019J\u0017\u00108\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u0010\u0011J\u0015\u00109\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b9\u0010\u0011J\u0017\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b;\u0010\u0011J\u000f\u0010<\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010\u0019J\u001f\u0010=\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eH\u0014¢\u0006\u0004\b=\u0010>R\u0011\u0010*\u001a\u00020?8\u0006¢\u0006\u0006\n\u0004\b,\u0010@R\"\u0010B\u001a\u00020A8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010H\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\rR\"\u0010M\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010I\u001a\u0004\bM\u0010K\"\u0004\bN\u0010\rR\u0014\u0010\f\u001a\u00020O8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010+\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010RR\u0014\u0010P\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010R"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonStock;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBaseButton;", "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "p0", "", "IsEnabledMessage", "(Z)V", "", "buttonState", "setButtonState", "(I)V", "", "buttonTextSpacing", "setButtonTextSpacing", "(F)V", "buttonIcon", "setButtonIcon", "setButtonIconVisible", "()V", "setButtonIconGone", TtmlNode.ATTR_TTS_COLOR, "setIconColor", "buttonTextSize", "setButtonTextSize", "setButtonTitleGone", "setButtonTitleVisible", "", "string", "setButtonText", "(Ljava/lang/String;)V", "bool", "setButtonTextAllCaps", "setButtonTextColor", "boolean", "setButtonEnabled", "FlutterError", "ColorUtilsCompanion", "ColorUtils", "Landroidx/dynamicanimation/animation/DynamicAnimation;", "p1", "p2", "p3", "onAnimationEnd", "(Landroidx/dynamicanimation/animation/DynamicAnimation;ZFF)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "setDisabled", "setButtonLoadingColor", "setButtonLoadingColorWithoutGetColor", "buttonTextStyle", "setButtonTextStyle", "setEnabled", "onMeasure", "(II)V", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "imageViewButtonIcon", "Landroid/widget/ImageView;", "getImageViewButtonIcon", "()Landroid/widget/ImageView;", "setImageViewButtonIcon", "(Landroid/widget/ImageView;)V", "blocked", "Z", "getBlocked", "()Z", "setBlocked", "isLoading", "setLoading", "Landroidx/dynamicanimation/animation/SpringAnimation;", "IsEnabledMessageCompanion", "Landroidx/dynamicanimation/animation/SpringAnimation;", "I", "XPButtonState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPButtonStock extends XPBaseButton implements DynamicAnimation.OnAnimationEndListener {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TextView FlutterError;
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SpringAnimation IsEnabledMessage;
    private boolean blocked;
    private ImageView imageViewButtonIcon;
    private boolean isLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPButtonStock(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultRegistryExternalSyntheticLambda0, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultRegistryregister3);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultRegistryregister2, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultRegistryCompanion, true);
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.IntentSenderRequestBuilder, 0.14f);
        float f2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResultRegistryOwner, 14.0f);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IntentSenderRequest, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.getFillInIntent, 0);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.getIntentSender, false);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultRegistryLifecycleContainer, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanion));
        this.IsEnabledMessageCompanion = color;
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultRegistrygenerateRandomNumber1, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1));
        this.ColorUtilsCompanion = color2;
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.WakelockPlusApiCompanion, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        this.FlutterError = (TextView) getChildAt(0).findViewById(R.id.MediaBrowserCompatServiceBinderWrapper);
        this.imageViewButtonIcon = (ImageView) getChildAt(0).findViewById(R.id.IPostMessageServiceStubProxy);
        View viewFindViewById = findViewById(R.id.MediaBrowserCompatCustomActionCallback);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        this.IsEnabledMessage = AnimationExtensionsKt.ColorUtils(viewFindViewById);
        if (string == null) {
            int i = 2 % 2;
        } else {
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f2);
        Object obj = null;
        if (resourceId != -1) {
            int i2 = WakelockPlusApi + 35;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                setButtonIcon(resourceId);
            } else {
                setButtonIcon(resourceId);
                obj.hashCode();
                throw null;
            }
        }
        setButtonTextSpacing(f);
        setButtonEnabled(z);
        IsEnabledMessage(z3);
        setButtonTextStyle(resourceId2);
        setButtonTextAllCaps(z2);
        setBackgroundColor(color);
        setButtonTextColor(color2);
        int i3 = WakelockPlusApi + 69;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(!p0)) {
            int i4 = i3 + 31;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessage();
        }
        int i6 = WakelockPlusApi + 41;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 80 / 0;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonState(int buttonState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (buttonState == 0) {
            setDisabled();
            return;
        }
        if (buttonState == 1) {
            setEnabled();
            return;
        }
        int i4 = i2 + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if (buttonState == 2) {
            FlutterError();
            return;
        }
        int i6 = i2 + 51;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        if (buttonState == 3) {
            IsEnabledMessage();
            int i8 = FlutterError + 101;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonTextSpacing(float buttonTextSpacing) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setLetterSpacing(buttonTextSpacing);
        int i4 = WakelockPlusApi + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonIcon(int buttonIcon) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            setButtonIconVisible();
            this.imageViewButtonIcon.setImageResource(buttonIcon);
        } else {
            setButtonIconVisible();
            this.imageViewButtonIcon.setImageResource(buttonIcon);
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonIconVisible() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.ColorUtilsCompanion(this.imageViewButtonIcon);
        int i4 = WakelockPlusApi + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonIconGone() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) this.imageViewButtonIcon);
        int i4 = FlutterError + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIconColor(int color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ExtentionsKt.ColorUtils(this.imageViewButtonIcon, color);
        int i4 = FlutterError + 47;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setTextSize(buttonTextSize);
        int i4 = FlutterError + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTitleGone() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) this.FlutterError);
            obj.hashCode();
            throw null;
        }
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) this.FlutterError);
        int i3 = WakelockPlusApi + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setButtonTitleVisible() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            KotlinExtensionsKt.ColorUtilsCompanion(this.FlutterError);
            return;
        }
        KotlinExtensionsKt.ColorUtilsCompanion(this.FlutterError);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.setText(string);
        } else {
            this.FlutterError.setText(string);
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonTextAllCaps(boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setAllCaps(bool);
        int i4 = FlutterError + 73;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextColor(int color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setTextColor(color);
        int i4 = WakelockPlusApi + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setButtonEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setEnabled(z);
        if (!(!z)) {
            int i4 = WakelockPlusApi + 125;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            setEnabled();
            return;
        }
        setDisabled();
        int i6 = WakelockPlusApi + 45;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a A[PHI: r1 r3
      0x003a: PHI (r1v8 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>) = 
      (r1v7 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>)
      (r1v16 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>)
     binds: [B:8:0x0038, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r3v3 int) = (r3v2 int), (r3v7 int) binds: [B:8:0x0038, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.WakelockPlusApi
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L25
            androidx.dynamicanimation.animation.SpringAnimation r1 = r4.IsEnabledMessage
            r1.ColorUtils()
            r1 = 1
            r4.isLoading = r1
            androidx.dynamicanimation.animation.SpringAnimation r1 = r4.IsEnabledMessage
            r3 = r4
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r3 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r3
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r3 = r1.indexOf(r3)
            if (r3 < 0) goto L3d
            goto L3a
        L25:
            androidx.dynamicanimation.animation.SpringAnimation r1 = r4.IsEnabledMessage
            r1.ColorUtils()
            r1 = 0
            r4.isLoading = r1
            androidx.dynamicanimation.animation.SpringAnimation r1 = r4.IsEnabledMessage
            r3 = r4
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r3 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r3
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r3 = r1.indexOf(r3)
            if (r3 < 0) goto L3d
        L3a:
            r1.set(r3, r2)
        L3d:
            r4.setButtonTitleGone()
            r4.setDisabled()
            int r1 = br.com.xpinc.stock.widget.R.drawable.ColorUtilsCompanion
            r4.setButtonIcon(r1)
            r4.setOnClickListener(r2)
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.WakelockPlusApi
            int r1 = r1 + 7
            int r3 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L57
            return
        L57:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.IsEnabledMessage():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L36
            android.view.View r1 = r7.getChildAt(r2)
            r1.setEnabled(r2)
            android.view.View r1 = r7.getChildAt(r3)
            r1.setClickable(r2)
            r7.setButtonTitleGone()
            int r1 = r7.getMeasuredWidth()
            r7.setMinimumWidth(r1)
            int r1 = br.com.xpinc.stock.widget.R.id.MediaBrowserCompatCustomActionCallback
            android.view.View r1 = r7.findViewById(r1)
            r1.setVisibility(r3)
            boolean r1 = r7.isLoading
            if (r1 != 0) goto L89
            goto L5d
        L36:
            android.view.View r1 = r7.getChildAt(r3)
            r1.setEnabled(r3)
            android.view.View r1 = r7.getChildAt(r3)
            r1.setClickable(r3)
            r7.setButtonTitleGone()
            int r1 = r7.getMeasuredWidth()
            r7.setMinimumWidth(r1)
            int r1 = br.com.xpinc.stock.widget.R.id.MediaBrowserCompatCustomActionCallback
            android.view.View r1 = r7.findViewById(r1)
            r1.setVisibility(r3)
            boolean r1 = r7.isLoading
            r1 = r1 ^ r2
            if (r1 == r2) goto L5d
            goto L89
        L5d:
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.IsEnabledMessage
            r1.FlutterError()
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.IsEnabledMessage
            r4 = r7
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r4 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r4
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r5 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            boolean r5 = r5.contains(r4)
            r5 = r5 ^ r2
            if (r5 == 0) goto L89
            int r5 = br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.WakelockPlusApi
            int r5 = r5 + 105
            int r6 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L84
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r0 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            r0.add(r4)
            r0 = 31
            int r0 = r0 / r3
            goto L89
        L84:
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r0 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            r0.add(r4)
        L89:
            r7.isLoading = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError():void");
    }

    public final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setButtonLoadingColorWithoutGetColor(p0);
        setButtonState(2);
        int i4 = FlutterError + 47;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        WakelockPlusApi = i2 % 128;
        setButtonState(i2 % 2 == 0 ? 0 : 1);
        int i3 = FlutterError + 11;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation<? extends DynamicAnimation<?>> p0, boolean p1, float p2, float p3) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SpringAnimation springAnimation = this.IsEnabledMessage;
        springAnimation.ICustomTabsCallbackStubProxy = 0.0f;
        springAnimation.ICustomTabsCallback = true;
        this.IsEnabledMessage.FlutterError();
        int i4 = WakelockPlusApi + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        View childAt;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if ((!this.blocked) && (childAt = getChildAt(0)) != null) {
            childAt.setOnClickListener(l);
        }
        int i3 = WakelockPlusApi + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 53 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039 A[PHI: r1 r4
      0x0039: PHI (r1v7 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>) = 
      (r1v6 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>)
      (r1v18 java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener>)
     binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r4v3 int) = (r4v2 int), (r4v7 int) binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setDisabled() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.WakelockPlusApi
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L25
            r7.isLoading = r3
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.IsEnabledMessage
            r1.ColorUtils()
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.IsEnabledMessage
            r4 = r7
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r4 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r4
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r4 = r1.indexOf(r4)
            if (r4 < 0) goto L4c
            goto L39
        L25:
            r7.isLoading = r3
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.IsEnabledMessage
            r1.ColorUtils()
            androidx.dynamicanimation.animation.SpringAnimation r1 = r7.IsEnabledMessage
            r4 = r7
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener r4 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener) r4
            java.util.ArrayList<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener> r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r4 = r1.indexOf(r4)
            if (r4 < 0) goto L4c
        L39:
            int r5 = br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError
            int r5 = r5 + 33
            int r6 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.WakelockPlusApi = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L48
            r1.set(r4, r2)
            goto L4c
        L48:
            r1.set(r4, r2)
            throw r2
        L4c:
            android.view.View r1 = r7.getChildAt(r3)
            r1.setEnabled(r3)
            android.view.View r1 = r7.getChildAt(r3)
            r1.setClickable(r3)
            int r1 = br.com.xpinc.stock.widget.R.id.MediaBrowserCompatCustomActionCallback
            android.view.View r1 = r7.findViewById(r1)
            r4 = 8
            r1.setVisibility(r4)
            android.widget.TextView r1 = r7.FlutterError
            r1.setVisibility(r3)
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.WakelockPlusApi
            int r1 = r1 + 49
            int r3 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.FlutterError = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L76
            return
        L76:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock.setDisabled():void");
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonLoadingColor(int color) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        View viewFindViewById = findViewById(R.id.MediaBrowserCompatCustomActionCallback);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        viewFindViewById.setBackgroundColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context, color));
        int i4 = FlutterError + 33;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
    }

    public final void setButtonLoadingColorWithoutGetColor(int color) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            findViewById(R.id.MediaBrowserCompatCustomActionCallback).setBackgroundColor(color);
            int i3 = 72 / 0;
        } else {
            findViewById(R.id.MediaBrowserCompatCustomActionCallback).setBackgroundColor(color);
        }
        int i4 = FlutterError + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setButtonTextStyle(int buttonTextStyle) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (buttonTextStyle != 0) {
            this.FlutterError.setTypeface(null, 0);
            return;
        }
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            this.FlutterError.setTypeface(null, 0);
        } else {
            this.FlutterError.setTypeface(null, 1);
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBaseButton
    public final void setEnabled() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.isLoading = false;
        getChildAt(0).setEnabled(true);
        getChildAt(0).setClickable(true);
        findViewById(R.id.MediaBrowserCompatCustomActionCallback).setVisibility(8);
        this.IsEnabledMessage.ColorUtils();
        ArrayList<DynamicAnimation.OnAnimationEndListener> arrayList = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
            int i4 = WakelockPlusApi + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        setBackgroundColor(this.IsEnabledMessageCompanion);
        setButtonTextColor(this.ColorUtilsCompanion);
        setButtonIconGone();
        setButtonTitleVisible();
        this.FlutterError.animate().alpha(1.0f).start();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected final void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onMeasure(p0, p1);
        View viewFindViewById = findViewById(R.id.MediaBrowserCompatCustomActionCallback);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        layoutParams.width = getMeasuredHeight() / 2;
        viewFindViewById.setLayoutParams(layoutParams);
        int i4 = WakelockPlusApi + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonStock$XPButtonState;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class XPButtonState {
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static int IsEnabledMessage;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonStock$XPButtonState$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = IsEnabledMessage + 65;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public final void setLoading(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.isLoading = z;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setImageViewButtonIcon(ImageView imageView) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageView, "");
        this.imageViewButtonIcon = imageView;
        int i4 = FlutterError + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBlocked(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.blocked = z;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isLoading() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        boolean z = this.isLoading;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ImageView getImageViewButtonIcon() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ImageView imageView = this.imageViewButtonIcon;
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return imageView;
    }

    public final boolean getBlocked() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.blocked;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return z;
    }
}
