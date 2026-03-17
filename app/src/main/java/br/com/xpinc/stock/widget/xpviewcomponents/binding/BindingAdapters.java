package br.com.xpinc.stock.widget.xpviewcomponents.binding;

import android.graphics.Color;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/binding/BindingAdapters;", "", "<init>", "()V", "Landroid/widget/TextView;", "p0", "", "p1", "", "p2", "p3", "", "FlutterError", "(Landroid/widget/TextView;ZII)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonStock;", "", "ColorUtils", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPButtonStock;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final BindingAdapters INSTANCE = new BindingAdapters();
    private static int IsEnabledMessage = 1;

    private BindingAdapters() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004b, code lost:
    
        r4 = r3.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        r3.setTextColor(com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, android.R.attr.textColorPrimary));
        r4 = r3.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        r3.setBackgroundColor(com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, br.com.xpinc.stock.widget.R.attr.ToggleMessage));
        r3 = r3;
        br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, 1.0f, br.com.xpinc.stock.commons.extensions.SpringAnimationType.IsEnabledMessage);
        br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, 1.0f, br.com.xpinc.stock.commons.extensions.SpringAnimationType.WakelockPlusApi);
        r3 = br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.ColorUtilsCompanion + 89;
        br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.ColorUtils = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0083, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if (r4 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r4 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r4 = r3.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        r3.setTextColor(com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, r5));
        r4 = r3.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        r3.setBackgroundColor(com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, r6));
        r3 = r3;
        br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, 1.1f, br.com.xpinc.stock.commons.extensions.SpringAnimationType.IsEnabledMessage);
        br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, 1.1f, br.com.xpinc.stock.commons.extensions.SpringAnimationType.WakelockPlusApi);
     */
    @androidx.databinding.BindingAdapter(requireAll = true, value = {"isSelected", "colorTextSelected", "colorBackgroundSelected"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(android.widget.TextView r3, boolean r4, int r5, int r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.ColorUtilsCompanion
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 69
            int r1 = r1 / 0
            if (r4 == 0) goto L4b
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            if (r4 == 0) goto L4b
        L1f:
            android.content.Context r4 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            int r4 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, r5)
            r3.setTextColor(r4)
            android.content.Context r4 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            int r4 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, r6)
            r3.setBackgroundColor(r4)
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.stock.commons.extensions.SpringAnimationType r4 = br.com.xpinc.stock.commons.extensions.SpringAnimationType.IsEnabledMessage
            r5 = 1066192077(0x3f8ccccd, float:1.1)
            br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, r5, r4)
            br.com.xpinc.stock.commons.extensions.SpringAnimationType r4 = br.com.xpinc.stock.commons.extensions.SpringAnimationType.WakelockPlusApi
            br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, r5, r4)
            return
        L4b:
            android.content.Context r4 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            r5 = 16842806(0x1010036, float:2.369371E-38)
            int r4 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, r5)
            r3.setTextColor(r4)
            android.content.Context r4 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            int r5 = br.com.xpinc.stock.widget.R.attr.ToggleMessage
            int r4 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r4, r5)
            r3.setBackgroundColor(r4)
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.stock.commons.extensions.SpringAnimationType r4 = br.com.xpinc.stock.commons.extensions.SpringAnimationType.IsEnabledMessage
            r5 = 1065353216(0x3f800000, float:1.0)
            br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, r5, r4)
            br.com.xpinc.stock.commons.extensions.SpringAnimationType r4 = br.com.xpinc.stock.commons.extensions.SpringAnimationType.WakelockPlusApi
            br.com.xpinc.stock.commons.extensions.ViewExtensionsKt.ColorUtilsCompanion(r3, r5, r4)
            int r3 = br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.ColorUtilsCompanion
            int r3 = r3 + 89
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.ColorUtils = r4
            int r3 = r3 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.FlutterError(android.widget.TextView, boolean, int, int):void");
    }

    @BindingAdapter({"buttonTextColor"})
    @JvmStatic
    public static final void ColorUtils(XPButtonStock p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            int i4 = ColorUtilsCompanion + 65;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            p0.setButtonTextColor(Color.parseColor(p1));
            if (i5 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i6 = ColorUtilsCompanion + 123;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 93 / 0;
        }
    }

    static {
        int i = IsEnabledMessage + 17;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
