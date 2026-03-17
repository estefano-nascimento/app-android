package androidx.core.widget;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public interface AutoSizeableTextView {

    @Deprecated
    public static final boolean FlutterError;

    void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException;

    void setAutoSizeTextTypeWithDefaults(int i);

    static {
        FlutterError = Build.VERSION.SDK_INT >= 27;
    }
}
