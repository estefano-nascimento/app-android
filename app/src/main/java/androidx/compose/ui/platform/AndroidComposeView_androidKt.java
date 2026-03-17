package androidx.compose.ui.platform;

import android.content.res.Configuration;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\"(\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f8\u0001@\u0000X\u0080\f¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\n\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0012*\u00020\u00118AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Matrix;", "p0", "", "p1", "p2", "p3", "", "FlutterError", "([FI[FI)F", "", "ColorUtilsCompanion", "([F[F)V", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "Landroid/content/res/Configuration;", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroid/content/res/Configuration;)Landroidx/compose/ui/unit/LayoutDirection;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidComposeView_androidKt {
    private static Function1<? super PlatformTextInputService, ? extends PlatformTextInputService> FlutterError = new Function1<PlatformTextInputService, PlatformTextInputService>() { // from class: androidx.compose.ui.platform.AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final PlatformTextInputService invoke(PlatformTextInputService platformTextInputService) {
            return platformTextInputService;
        }
    };

    public static final LayoutDirection ColorUtilsCompanion(Configuration configuration) {
        int layoutDirection = configuration.getLayoutDirection();
        if (layoutDirection == 0 || layoutDirection != 1) {
            return LayoutDirection.Ltr;
        }
        return LayoutDirection.Rtl;
    }

    public static final void ColorUtilsCompanion(float[] fArr, float[] fArr2) {
        float fFlutterError = FlutterError(fArr2, 0, fArr, 0);
        float fFlutterError2 = FlutterError(fArr2, 0, fArr, 1);
        float fFlutterError3 = FlutterError(fArr2, 0, fArr, 2);
        float fFlutterError4 = FlutterError(fArr2, 0, fArr, 3);
        float fFlutterError5 = FlutterError(fArr2, 1, fArr, 0);
        float fFlutterError6 = FlutterError(fArr2, 1, fArr, 1);
        float fFlutterError7 = FlutterError(fArr2, 1, fArr, 2);
        float fFlutterError8 = FlutterError(fArr2, 1, fArr, 3);
        float fFlutterError9 = FlutterError(fArr2, 2, fArr, 0);
        float fFlutterError10 = FlutterError(fArr2, 2, fArr, 1);
        float fFlutterError11 = FlutterError(fArr2, 2, fArr, 2);
        float fFlutterError12 = FlutterError(fArr2, 2, fArr, 3);
        float fFlutterError13 = FlutterError(fArr2, 3, fArr, 0);
        float fFlutterError14 = FlutterError(fArr2, 3, fArr, 1);
        float fFlutterError15 = FlutterError(fArr2, 3, fArr, 2);
        float fFlutterError16 = FlutterError(fArr2, 3, fArr, 3);
        fArr[0] = fFlutterError;
        fArr[1] = fFlutterError2;
        fArr[2] = fFlutterError3;
        fArr[3] = fFlutterError4;
        fArr[4] = fFlutterError5;
        fArr[5] = fFlutterError6;
        fArr[6] = fFlutterError7;
        fArr[7] = fFlutterError8;
        fArr[8] = fFlutterError9;
        fArr[9] = fFlutterError10;
        fArr[10] = fFlutterError11;
        fArr[11] = fFlutterError12;
        fArr[12] = fFlutterError13;
        fArr[13] = fFlutterError14;
        fArr[14] = fFlutterError15;
        fArr[15] = fFlutterError16;
    }

    private static final float FlutterError(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3] * fArr2[i2]) + (fArr[i3 + 1] * fArr2[i2 + 4]) + (fArr[i3 + 2] * fArr2[i2 + 8]) + (fArr[i3 + 3] * fArr2[i2 + 12]);
    }

    public static final /* synthetic */ LayoutDirection IsEnabledMessage(int i) {
        if (i == 0 || i != 1) {
            return LayoutDirection.Ltr;
        }
        return LayoutDirection.Rtl;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(float[] fArr, float f, float f2, float[] fArr2) {
        Matrix.FlutterError(fArr2);
        Matrix.IsEnabledMessageCompanion(fArr2, f, f2);
        ColorUtilsCompanion(fArr, fArr2);
    }

    public static final Function1<PlatformTextInputService, PlatformTextInputService> ColorUtilsCompanion() {
        return FlutterError;
    }
}
