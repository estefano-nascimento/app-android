package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 '2\u00020\u0001:\u0001'B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 J\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010 R\u0011\u0010$\u001a\u00020!8\u0006¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010\"\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b%\u0010&"}, d2 = {"Lbr/com/xp/components/XPUnderButton;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "p0", "", "FlutterError", "(Landroid/view/View;)V", "", "underColor", "setUnderbarColor", "(I)V", TtmlNode.ATTR_TTS_COLOR, "setButtonTextColor", "", "buttonTextSize", "setButtonTextSize", "(F)V", "", "string", "setButtonText", "(Ljava/lang/String;)V", "", "boolean", "setEnabled", "(Z)V", "setDisabled", "()V", "Landroid/widget/TextView;", "IsEnabledMessage", "Landroid/widget/TextView;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroid/view/View;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPUnderButton extends RelativeLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TextView ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final View IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPUnderButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultRegistryCallbackAndContract, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultRegistryLifecycleContainer);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.IntentSenderRequest, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ICustomTabsCallbackDefault)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultRegistryregister3, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResultRegistrygenerateRandomNumber1, 16.0f);
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, (ViewGroup) this, true);
        setGravity(17);
        this.ColorUtilsCompanion = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatCallbackHandler);
        this.IsEnabledMessage = viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi213);
        if (string == null) {
            int i = ColorUtilsCompanion + 55;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
        } else {
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f);
        setButtonTextColor(color);
        setUnderbarColor(color2);
        FlutterError(this);
        int i3 = ColorUtils + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 64 / 0;
        }
    }

    private final void FlutterError(View p0) {
        int i = 2 % 2;
        p0.setOnTouchListener(new View.OnTouchListener() { // from class: br.com.xp.components.XPUnderButton$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    XPUnderButton.$r8$lambda$_LcWKO8dDjbO1fgm2OYUO_KOA04(this.FlutterError, view, motionEvent);
                    throw null;
                }
                boolean z$r8$lambda$_LcWKO8dDjbO1fgm2OYUO_KOA04 = XPUnderButton.$r8$lambda$_LcWKO8dDjbO1fgm2OYUO_KOA04(this.FlutterError, view, motionEvent);
                int i4 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return z$r8$lambda$_LcWKO8dDjbO1fgm2OYUO_KOA04;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final boolean IsEnabledMessageCompanion(XPUnderButton xPUnderButton, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPUnderButton, "");
        int action = motionEvent.getAction();
        if (action == 0) {
            xPUnderButton.IsEnabledMessage.getBackground().setColorFilter(Color.argb(50, 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
            xPUnderButton.ColorUtilsCompanion.setAlpha(0.7f);
            xPUnderButton.ColorUtilsCompanion.invalidate();
            xPUnderButton.IsEnabledMessage.invalidate();
            return true;
        }
        if (action == 1) {
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            xPUnderButton.ColorUtilsCompanion.setAlpha(1.0f);
            xPUnderButton.IsEnabledMessage.getBackground().clearColorFilter();
            xPUnderButton.IsEnabledMessage.invalidate();
            view.performClick();
            int i4 = ColorUtils + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return false;
    }

    public final void setUnderbarColor(int underColor) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setBackgroundColor(underColor);
        int i4 = ColorUtilsCompanion + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextColor(int color) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.setTextColor(color);
        } else {
            this.ColorUtilsCompanion.setTextColor(color);
            throw null;
        }
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.setTextSize(buttonTextSize);
        } else {
            this.ColorUtilsCompanion.setTextSize(buttonTextSize);
            int i3 = 94 / 0;
        }
    }

    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(string, "");
        this.ColorUtilsCompanion.setText(string);
        int i4 = ColorUtilsCompanion + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (!(!z)) {
            int i4 = i2 + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            setEnabled();
            return;
        }
        setDisabled();
    }

    public final void setDisabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ToggleMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        TextView textView = this.ColorUtilsCompanion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        setClickable(false);
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        TextView textView = this.ColorUtilsCompanion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ICustomTabsCallbackDefault)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        setClickable(true);
        int i4 = ColorUtils + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/components/XPUnderButton$Companion;", "", "<init>", "()V", "Lbr/com/xp/components/XPUnderButton;", "p0", "", "p1", "", "FlutterError", "(Lbr/com/xp/components/XPUnderButton;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @BindingAdapter({"underButtonText"})
        @JvmStatic
        public static void FlutterError(XPUnderButton p0, String p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i3 = IsEnabledMessage + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                p0.setButtonText(p1);
                if (i4 == 0) {
                    int i5 = 95 / 0;
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"underButtonText"})
    @JvmStatic
    public static final void setUnderButtonText(XPUnderButton xPUnderButton, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPUnderButton, str);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = WakelockPlusApiCompanion + 83;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$_LcWKO8dDjbO1fgm2OYUO_KOA04(XPUnderButton xPUnderButton, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPUnderButton, view, motionEvent);
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return zIsEnabledMessageCompanion;
    }
}
