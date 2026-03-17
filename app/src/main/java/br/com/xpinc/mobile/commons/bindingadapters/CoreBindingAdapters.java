package br.com.xpinc.mobile.commons.bindingadapters;

import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.BindingAdapter;
import com.xpinc.soma.buttons.SomaLoadingButton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/bindingadapters/CoreBindingAdapters;", "", "<init>", "()V", "Landroid/view/View;", "p0", "", "p1", "", "ColorUtils", "(Landroid/view/View;Z)V", "Landroid/widget/ViewFlipper;", "", "ColorUtilsCompanion", "(Landroid/widget/ViewFlipper;Ljava/lang/Integer;)V", "Lcom/xpinc/soma/buttons/SomaLoadingButton;", "FlutterError", "(Lcom/xpinc/soma/buttons/SomaLoadingButton;Ljava/lang/Boolean;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoreBindingAdapters {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final CoreBindingAdapters INSTANCE = new CoreBindingAdapters();
    private static int IsEnabledMessage;

    private CoreBindingAdapters() {
    }

    @BindingAdapter({"visible"})
    @JvmStatic
    public static final void ColorUtils(View p0, boolean p1) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!p1)) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 51;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 % 4;
            }
            i = 0;
        } else {
            i = 8;
        }
        p0.setVisibility(i);
        int i8 = ColorUtilsCompanion + 95;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 99 / 0;
        }
    }

    @BindingAdapter({"viewFlipperPosition"})
    @JvmStatic
    public static final void ColorUtilsCompanion(ViewFlipper p0, Integer p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            int i2 = ColorUtilsCompanion + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            p0.setDisplayedChild(p1.intValue());
        }
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"isLoading"})
    @JvmStatic
    public static final void FlutterError(SomaLoadingButton p0, Boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            p0.setLoading(p1.booleanValue());
            int i3 = ColorUtilsCompanion + 87;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    static {
        int i = ColorUtils + 87;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
