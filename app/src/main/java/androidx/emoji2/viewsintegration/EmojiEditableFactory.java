package androidx.emoji2.viewsintegration;

import android.text.Editable;
import androidx.emoji2.text.SpannableBuilder;

/* JADX INFO: loaded from: classes2.dex */
final class EmojiEditableFactory extends Editable.Factory {
    private static volatile Editable.Factory ColorUtils;
    private static Class<?> ColorUtilsCompanion;
    private static final Object FlutterError = new Object();

    private EmojiEditableFactory() {
        try {
            ColorUtilsCompanion = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, getClass().getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory ColorUtils() {
        if (ColorUtils == null) {
            synchronized (FlutterError) {
                if (ColorUtils == null) {
                    ColorUtils = new EmojiEditableFactory();
                }
            }
        }
        return ColorUtils;
    }

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class<?> cls = ColorUtilsCompanion;
        if (cls != null) {
            return SpannableBuilder.ColorUtils(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
