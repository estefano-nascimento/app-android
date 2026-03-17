package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.widget.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0016\u0010\u001c\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTwoTextButtonView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "top", "", "setButtonTextTop", "(Ljava/lang/String;)V", "bottom", "setButtonTextBottom", "", TtmlNode.ATTR_TTS_COLOR, "setButtonTextColor", "(I)V", "setButtonBackgroundColor", "", "enabled", "setButtonEnabled", "(Z)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "IsEnabledMessage", "I", "FlutterError", "IsEnabledMessageCompanion", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "ColorUtilsCompanion", "Landroid/view/View;", "ColorUtils", "Landroid/view/View;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPTwoTextButtonView extends FrameLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private View ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private TextView IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private TextView ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int FlutterError;
    private int IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPTwoTextButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContractsPickVisualMedia, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsPickVisualMediaSingleMimeType);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsPickVisualMediaCompanion);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultContractsPickVisualMediaImageOnly, true);
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContractsPickVisualMediaImageAndVideo, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanion));
        this.FlutterError = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessage);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.IEngagementSignalsCallbackStub, (ViewGroup) this, true);
        this.ColorUtilsCompanion = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl);
        this.IsEnabledMessage = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase6);
        this.ColorUtils = viewInflate.findViewById(R.id.MediaControllerCompatCallbackMediaControllerCallbackApi21);
        setButtonTextTop(string);
        setButtonTextBottom(string2);
        setButtonEnabled(z);
        setBackground(ContextCompat.getDrawable(context, R.drawable.WakelockPlusApiCompanioncodec2));
        getBackground().setTint(this.IsEnabledMessageCompanion);
        setButtonTextColor(this.FlutterError);
    }

    public final void setButtonTextTop(String top) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.setText(top);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.setText(top);
        int i3 = ToggleMessageCompanion + 35;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 94 / 0;
        }
    }

    public final void setButtonTextBottom(String bottom) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.setText(bottom);
            throw null;
        }
        this.IsEnabledMessage.setText(bottom);
        int i3 = ToggleMessage + 53;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setButtonTextColor(int color) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = color;
        this.ColorUtilsCompanion.setTextColor(color);
        this.IsEnabledMessage.setTextColor(color);
        int i4 = ToggleMessageCompanion + 27;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonBackgroundColor(int color) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion = color;
            this.ColorUtilsCompanion.setTextColor(color);
            this.IsEnabledMessage.setTextColor(color);
        } else {
            this.IsEnabledMessageCompanion = color;
            this.ColorUtilsCompanion.setTextColor(color);
            this.IsEnabledMessage.setTextColor(color);
            throw null;
        }
    }

    public final void setButtonEnabled(boolean enabled) {
        float f;
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        getChildAt(0).setEnabled(enabled);
        getChildAt(0).setClickable(enabled);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        if (!enabled) {
            f = 0.4f;
        } else {
            int i4 = ToggleMessage + 121;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            f = 1.0f;
        }
        viewPropertyAnimatorAnimate.alpha(f).start();
        int i6 = ToggleMessage + 123;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        int i = 2 % 2;
        View childAt = getChildAt(0);
        if (childAt != null) {
            int i2 = ToggleMessage + 9;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            childAt.setOnClickListener(l);
            if (i3 != 0) {
                int i4 = 27 / 0;
            }
        }
        int i5 = ToggleMessageCompanion + 115;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTwoTextButtonView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTwoTextButtonView;", "p0", "", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTwoTextButtonView;Ljava/lang/String;)V", "FlutterError", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTwoTextButtonView;I)V", "ColorUtils", "", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTwoTextButtonView;Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @BindingAdapter({"buttonTextTop"})
        @JvmStatic
        public static void ColorUtilsCompanion(XPTwoTextButtonView p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setButtonTextTop(p1);
                int i2 = ColorUtils + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = ColorUtils + 83;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"buttonTextBottom"})
        @JvmStatic
        public static void FlutterError(XPTwoTextButtonView p0, String p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                int i3 = 79 / 0;
                if (p1 == null) {
                    return;
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                if (p1 == null) {
                    return;
                }
            }
            int i4 = ColorUtilsCompanion + 107;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            p0.setButtonTextBottom(p1);
            if (i5 == 0) {
                int i6 = 80 / 0;
            }
        }

        @BindingAdapter({"buttonTextColor"})
        @JvmStatic
        public static void IsEnabledMessage(XPTwoTextButtonView p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setButtonTextColor(p1);
            int i4 = ColorUtils + 31;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @BindingAdapter({"buttonBackgroundColor"})
        @JvmStatic
        public static void ColorUtils(XPTwoTextButtonView p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.setButtonBackgroundColor(p1);
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.setButtonBackgroundColor(p1);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @BindingAdapter({"disabled"})
        @JvmStatic
        public static void IsEnabledMessage(XPTwoTextButtonView p0, boolean p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                p1 = !p1;
            }
            p0.setButtonEnabled(p1);
            int i3 = ColorUtils + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"buttonTextTop"})
    @JvmStatic
    public static final void setButtonTextTop(XPTwoTextButtonView xPTwoTextButtonView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(xPTwoTextButtonView, str);
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
    }

    @BindingAdapter({"buttonTextColor"})
    @JvmStatic
    public static final void setButtonTextColor(XPTwoTextButtonView xPTwoTextButtonView, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 55;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Companion.IsEnabledMessage(xPTwoTextButtonView, i);
        int i5 = ToggleMessageCompanion + 95;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"buttonTextBottom"})
    @JvmStatic
    public static final void setButtonTextBottom(XPTwoTextButtonView xPTwoTextButtonView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPTwoTextButtonView, str);
        int i4 = ToggleMessage + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
    }

    @BindingAdapter({"disabled"})
    @JvmStatic
    public static final void setButtonEnabled(XPTwoTextButtonView xPTwoTextButtonView, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(xPTwoTextButtonView, z);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"buttonBackgroundColor"})
    @JvmStatic
    public static final void setButtonBackgroundColor(XPTwoTextButtonView xPTwoTextButtonView, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 7;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Companion.ColorUtils(xPTwoTextButtonView, i);
        int i5 = ToggleMessageCompanion + 109;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    static {
        int i = Messages_gKt + 85;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }
}
