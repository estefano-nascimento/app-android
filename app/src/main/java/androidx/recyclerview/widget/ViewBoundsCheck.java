package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
class ViewBoundsCheck {
    final Callback ColorUtilsCompanion;
    BoundFlags IsEnabledMessage = new BoundFlags();

    interface Callback {
        int ColorUtils();

        int ColorUtils(View view);

        View FlutterError(int i);

        int IsEnabledMessageCompanion();

        int IsEnabledMessageCompanion(View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    ViewBoundsCheck(Callback callback) {
        this.ColorUtilsCompanion = callback;
    }

    static class BoundFlags {
        int ColorUtils = 0;
        int ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;

        BoundFlags() {
        }

        final boolean FlutterError() {
            int i = this.ColorUtils;
            int i2 = 2;
            if ((i & 7) != 0) {
                int i3 = this.FlutterError;
                int i4 = this.ColorUtilsCompanion;
                if (((i3 > i4 ? 1 : i3 == i4 ? 2 : 4) & i) == 0) {
                    return false;
                }
            }
            if ((i & 112) != 0) {
                int i5 = this.FlutterError;
                int i6 = this.IsEnabledMessageCompanion;
                if ((((i5 > i6 ? 1 : i5 == i6 ? 2 : 4) << 4) & i) == 0) {
                    return false;
                }
            }
            if ((i & 1792) != 0) {
                int i7 = this.IsEnabledMessage;
                int i8 = this.ColorUtilsCompanion;
                if ((((i7 > i8 ? 1 : i7 == i8 ? 2 : 4) << 8) & i) == 0) {
                    return false;
                }
            }
            if ((i & 28672) != 0) {
                int i9 = this.IsEnabledMessage;
                int i10 = this.IsEnabledMessageCompanion;
                if (i9 > i10) {
                    i2 = 1;
                } else if (i9 != i10) {
                    i2 = 4;
                }
                if ((i & (i2 << 12)) == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    final View ColorUtils(int i, int i2, int i3, int i4) {
        int iColorUtils = this.ColorUtilsCompanion.ColorUtils();
        int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewFlutterError = this.ColorUtilsCompanion.FlutterError(i);
            int iColorUtils2 = this.ColorUtilsCompanion.ColorUtils(viewFlutterError);
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion(viewFlutterError);
            BoundFlags boundFlags = this.IsEnabledMessage;
            boundFlags.ColorUtilsCompanion = iColorUtils;
            boundFlags.IsEnabledMessageCompanion = iIsEnabledMessageCompanion;
            boundFlags.FlutterError = iColorUtils2;
            boundFlags.IsEnabledMessage = iIsEnabledMessageCompanion2;
            if (i3 != 0) {
                this.IsEnabledMessage.ColorUtils = 0;
                this.IsEnabledMessage.ColorUtils |= i3;
                if (this.IsEnabledMessage.FlutterError()) {
                    return viewFlutterError;
                }
            }
            if (i4 != 0) {
                this.IsEnabledMessage.ColorUtils = 0;
                this.IsEnabledMessage.ColorUtils |= i4;
                if (this.IsEnabledMessage.FlutterError()) {
                    view = viewFlutterError;
                }
            }
            i += i5;
        }
        return view;
    }

    final boolean IsEnabledMessage(View view) {
        BoundFlags boundFlags = this.IsEnabledMessage;
        int iColorUtils = this.ColorUtilsCompanion.ColorUtils();
        int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int iColorUtils2 = this.ColorUtilsCompanion.ColorUtils(view);
        int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion(view);
        boundFlags.ColorUtilsCompanion = iColorUtils;
        boundFlags.IsEnabledMessageCompanion = iIsEnabledMessageCompanion;
        boundFlags.FlutterError = iColorUtils2;
        boundFlags.IsEnabledMessage = iIsEnabledMessageCompanion2;
        this.IsEnabledMessage.ColorUtils = 0;
        this.IsEnabledMessage.ColorUtils |= 24579;
        return this.IsEnabledMessage.FlutterError();
    }
}
