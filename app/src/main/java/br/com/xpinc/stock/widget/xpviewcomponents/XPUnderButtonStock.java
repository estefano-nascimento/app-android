package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.ButtonUnderXpStockBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 )2\u00020\u0001:\u0001)B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 J\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010\"\u001a\u00020%8\u0006¢\u0006\u0006\n\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010("}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnderButtonStock;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "p0", "", "ColorUtils", "(Landroid/view/View;)V", "", "underColor", "setUnderbarColor", "(I)V", TtmlNode.ATTR_TTS_COLOR, "setButtonTextColor", "", "buttonTextSize", "setButtonTextSize", "(F)V", "", "string", "setButtonText", "(Ljava/lang/String;)V", "", "boolean", "setEnabled", "(Z)V", "setDisabled", "()V", "Lbr/com/xpinc/stock/widget/databinding/ButtonUnderXpStockBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/databinding/ButtonUnderXpStockBinding;", "ColorUtilsCompanion", "Landroid/widget/TextView;", "FlutterError", "Landroid/widget/TextView;", "Landroid/view/View;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPUnderButtonStock extends RelativeLayout {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final View ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextView IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ButtonUnderXpStockBinding ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPUnderButtonStock(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContractsRequestMultiplePermissions, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsPickVisualMediaVisualMediaType);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContractsRequestMultiplePermissionsCompanion, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1));
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContractsPickVisualMediaVideoOnly, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanion));
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResultContractsRequestPermission, 16.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtilsCompanion = ButtonUnderXpStockBinding.IsEnabledMessage(ExtentionsKt.ColorUtils(context), this);
        setGravity(17);
        this.IsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage;
        this.ColorUtils = this.ColorUtilsCompanion.FlutterError;
        if (string == null) {
            int i = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 2 % 2;
            }
        } else {
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f);
        setButtonTextColor(color);
        setUnderbarColor(color2);
        ColorUtils(this);
        int i3 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtils(View p0) {
        int i = 2 % 2;
        p0.setOnTouchListener(new View.OnTouchListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    XPUnderButtonStock.FlutterError(this.IsEnabledMessageCompanion, view, motionEvent);
                    throw null;
                }
                boolean zFlutterError = XPUnderButtonStock.FlutterError(this.IsEnabledMessageCompanion, view, motionEvent);
                int i4 = ColorUtils + 65;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return zFlutterError;
            }
        });
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean IsEnabledMessage(XPUnderButtonStock xPUnderButtonStock, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPUnderButtonStock, "");
        int action = motionEvent.getAction();
        if (action == 0) {
            xPUnderButtonStock.ColorUtils.getBackground().setColorFilter(Color.argb(50, 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
            xPUnderButtonStock.IsEnabledMessage.setAlpha(0.7f);
            xPUnderButtonStock.IsEnabledMessage.invalidate();
            xPUnderButtonStock.ColorUtils.invalidate();
            return true;
        }
        if (action == 1) {
            int i4 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            xPUnderButtonStock.IsEnabledMessage.setAlpha(1.0f);
            xPUnderButtonStock.ColorUtils.getBackground().clearColorFilter();
            xPUnderButtonStock.ColorUtils.invalidate();
            view.performClick();
        }
        return false;
    }

    public final void setUnderbarColor(int underColor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.setBackgroundColor(underColor);
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setButtonTextColor(int color) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setTextColor(color);
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.setTextSize(buttonTextSize);
            int i3 = 15 / 0;
        } else {
            this.IsEnabledMessage.setTextSize(buttonTextSize);
        }
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(string, "");
        this.IsEnabledMessage.setText(string);
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        setDisabled();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        setEnabled();
        r4 = br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock.ColorUtilsCompanion + 53;
        br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock.IsEnabledMessageCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        return;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setEnabled(boolean r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock.IsEnabledMessageCompanion
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L14
            r1 = 7
            int r1 = r1 / 0
            if (r4 == 0) goto L23
            goto L16
        L14:
            if (r4 == 0) goto L23
        L16:
            r3.setEnabled()
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock.ColorUtilsCompanion
            int r4 = r4 + 53
            int r1 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
            return
        L23:
            r3.setDisabled()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock.setEnabled(boolean):void");
    }

    public final void setDisabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setBackgroundColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context, R.color.IsEnabledMessageCompanion));
        TextView textView = this.IsEnabledMessage;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        textView.setTextColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context2, R.color.IsEnabledMessage));
        setClickable(false);
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setBackgroundColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context, R.color.ArtificialStackFrames));
        TextView textView = this.IsEnabledMessage;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        textView.setTextColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context2, R.color.ColorUtilsCompanion));
        setClickable(true);
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnderButtonStock$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnderButtonStock;", "p0", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnderButtonStock;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @BindingAdapter({"underButtonText"})
        @JvmStatic
        public static void FlutterError(XPUnderButtonStock p0, String p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i3 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                p0.setButtonText(p1);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"underButtonText"})
    @JvmStatic
    public static final void setUnderButtonText(XPUnderButtonStock xPUnderButtonStock, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPUnderButtonStock, str);
        if (i3 != 0) {
            throw null;
        }
    }

    static {
        int i = ToggleMessage + 103;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ boolean FlutterError(XPUnderButtonStock xPUnderButtonStock, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(xPUnderButtonStock, view, motionEvent);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return zIsEnabledMessage;
    }
}
