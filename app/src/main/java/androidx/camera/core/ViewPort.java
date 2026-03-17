package androidx.camera.core;

import android.util.Rational;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewPort {
    public Rational ColorUtils;
    public int ColorUtilsCompanion;
    public int FlutterError;
    public int IsEnabledMessage;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LayoutDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScaleType {
    }

    public ViewPort(int i, Rational rational, int i2, int i3) {
        this.FlutterError = i;
        this.ColorUtils = rational;
        this.IsEnabledMessage = i2;
        this.ColorUtilsCompanion = i3;
    }

    public static final class Builder {
        public final int ColorUtilsCompanion;
        public final Rational FlutterError;
        public int IsEnabledMessage = 1;
        public int ColorUtils = 0;

        public Builder(Rational rational, int i) {
            this.FlutterError = rational;
            this.ColorUtilsCompanion = i;
        }
    }
}
