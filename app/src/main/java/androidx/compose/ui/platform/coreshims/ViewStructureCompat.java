package androidx.compose.ui.platform.coreshims;

import android.view.ViewStructure;

/* JADX INFO: loaded from: classes2.dex */
public class ViewStructureCompat {
    private final Object IsEnabledMessage;

    public static ViewStructureCompat IsEnabledMessageCompanion(ViewStructure viewStructure) {
        return new ViewStructureCompat(viewStructure);
    }

    public ViewStructure FlutterError() {
        return (ViewStructure) this.IsEnabledMessage;
    }

    private ViewStructureCompat(ViewStructure viewStructure) {
        this.IsEnabledMessage = viewStructure;
    }

    public void ColorUtilsCompanion(CharSequence charSequence) {
        Api23Impl.ColorUtils((ViewStructure) this.IsEnabledMessage, charSequence);
    }

    public void ColorUtils(String str) {
        Api23Impl.ColorUtilsCompanion((ViewStructure) this.IsEnabledMessage, str);
    }

    public void ColorUtils(float f, int i, int i2, int i3) {
        Api23Impl.IsEnabledMessageCompanion((ViewStructure) this.IsEnabledMessage, f, i, i2, i3);
    }

    public void ColorUtils(CharSequence charSequence) {
        Api23Impl.FlutterError((ViewStructure) this.IsEnabledMessage, charSequence);
    }

    public void ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6) {
        Api23Impl.ColorUtils((ViewStructure) this.IsEnabledMessage, i, i2, i3, i4, i5, i6);
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static void ColorUtils(ViewStructure viewStructure, int i, int i2, int i3, int i4, int i5, int i6) {
            viewStructure.setDimens(i, i2, i3, i4, i5, i6);
        }

        static void ColorUtils(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        static void ColorUtilsCompanion(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        static void FlutterError(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        static void IsEnabledMessageCompanion(ViewStructure viewStructure, float f, int i, int i2, int i3) {
            viewStructure.setTextStyle(f, i, i2, i3);
        }
    }
}
