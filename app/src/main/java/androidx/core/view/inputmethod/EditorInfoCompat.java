package androidx.core.view.inputmethod;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class EditorInfoCompat {
    private static final String[] ColorUtils = new String[0];

    private static boolean ColorUtils(int i) {
        int i2 = i & 4095;
        return i2 == 129 || i2 == 225 || i2 == 18;
    }

    public static void FlutterError(EditorInfo editorInfo, String[] strArr) {
        if (Build.VERSION.SDK_INT < 25) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
            editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
            return;
        }
        editorInfo.contentMimeTypes = strArr;
    }

    public static String[] IsEnabledMessageCompanion(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT < 25) {
            if (editorInfo.extras == null) {
                return ColorUtils;
            }
            String[] stringArray = editorInfo.extras.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
            if (stringArray == null) {
                stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
            }
            return stringArray == null ? ColorUtils : stringArray;
        }
        String[] strArr = editorInfo.contentMimeTypes;
        return strArr == null ? ColorUtils : strArr;
    }

    public static void ColorUtils(EditorInfo editorInfo, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.ColorUtilsCompanion(editorInfo, charSequence, 0);
        } else {
            ColorUtils(editorInfo, charSequence, 0);
        }
    }

    public static void ColorUtils(EditorInfo editorInfo, CharSequence charSequence, int i) {
        int i2;
        int i3;
        Preconditions.IsEnabledMessage(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.ColorUtilsCompanion(editorInfo, charSequence, i);
            return;
        }
        if (editorInfo.initialSelStart > editorInfo.initialSelEnd) {
            i2 = editorInfo.initialSelEnd;
        } else {
            i2 = editorInfo.initialSelStart;
        }
        int i4 = i2 - i;
        if (editorInfo.initialSelStart > editorInfo.initialSelEnd) {
            i3 = editorInfo.initialSelStart;
        } else {
            i3 = editorInfo.initialSelEnd;
        }
        int i5 = i3 - i;
        int length = charSequence.length();
        if (i < 0 || i4 < 0 || i5 > length) {
            ColorUtils(editorInfo, null, 0, 0);
            return;
        }
        if (ColorUtils(editorInfo.inputType)) {
            ColorUtils(editorInfo, null, 0, 0);
        } else if (length <= 2048) {
            ColorUtils(editorInfo, charSequence, i4, i5);
        } else {
            FlutterError(editorInfo, charSequence, i4, i5);
        }
    }

    private static void FlutterError(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        CharSequence charSequenceSubSequence;
        int i3 = i2 - i;
        int i4 = i3 > 1024 ? 0 : i3;
        int i5 = 2048 - i4;
        int iMin = Math.min(charSequence.length() - i2, i5 - Math.min(i, (int) (((double) i5) * 0.8d)));
        int iMin2 = Math.min(i, i5 - iMin);
        int i6 = i - iMin2;
        if (IsEnabledMessageCompanion(charSequence, i6, 0)) {
            i6++;
            iMin2--;
        }
        if (IsEnabledMessageCompanion(charSequence, (i2 + iMin) - 1, 1)) {
            iMin--;
        }
        if (i4 != i3) {
            charSequenceSubSequence = TextUtils.concat(charSequence.subSequence(i6, i6 + iMin2), charSequence.subSequence(i2, iMin + i2));
        } else {
            charSequenceSubSequence = charSequence.subSequence(i6, iMin2 + i4 + iMin + i6);
        }
        ColorUtils(editorInfo, charSequenceSubSequence, iMin2, i4 + iMin2);
    }

    private static boolean IsEnabledMessageCompanion(CharSequence charSequence, int i, int i2) {
        if (i2 == 0) {
            return Character.isLowSurrogate(charSequence.charAt(i));
        }
        if (i2 != 1) {
            return false;
        }
        return Character.isHighSurrogate(charSequence.charAt(i));
    }

    private static void ColorUtils(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    @Deprecated
    public EditorInfoCompat() {
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static void ColorUtilsCompanion(EditorInfo editorInfo, CharSequence charSequence, int i) {
            editorInfo.setInitialSurroundingSubText(charSequence, i);
        }
    }
}
