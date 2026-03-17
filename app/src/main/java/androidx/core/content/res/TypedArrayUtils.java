package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
public class TypedArrayUtils {
    public static boolean ColorUtilsCompanion(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static TypedArray ColorUtils(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static boolean IsEnabledMessageCompanion(TypedArray typedArray, int i, int i2, boolean z) {
        return typedArray.getBoolean(i, typedArray.getBoolean(i2, z));
    }

    public static Drawable IsEnabledMessage(TypedArray typedArray, int i, int i2) {
        Drawable drawable = typedArray.getDrawable(i);
        return drawable == null ? typedArray.getDrawable(i2) : drawable;
    }

    public static int ColorUtils(TypedArray typedArray, int i, int i2) {
        return typedArray.getInt(i, typedArray.getInt(i2, Integer.MAX_VALUE));
    }

    public static int ColorUtils(TypedArray typedArray, int i, int i2, int i3) {
        return typedArray.getResourceId(i, typedArray.getResourceId(i2, i3));
    }

    public static String FlutterError(TypedArray typedArray, int i, int i2) {
        String string = typedArray.getString(i);
        return string == null ? typedArray.getString(i2) : string;
    }

    public static CharSequence IsEnabledMessageCompanion(TypedArray typedArray, int i, int i2) {
        CharSequence text = typedArray.getText(i);
        return text == null ? typedArray.getText(i2) : text;
    }

    public static CharSequence[] ColorUtilsCompanion(TypedArray typedArray, int i, int i2) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        return textArray == null ? typedArray.getTextArray(i2) : textArray;
    }

    public static int IsEnabledMessageCompanion(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    private TypedArrayUtils() {
    }

    public static boolean ColorUtils(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, boolean z) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null ? typedArray.getBoolean(i, z) : z;
    }

    public static int IsEnabledMessage(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return typedArray.getColor(i, 0);
        }
        return 0;
    }

    public static ColorStateList ColorUtilsCompanion(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) == null) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        if (typedValue.type == 2) {
            StringBuilder sb = new StringBuilder("Failed to resolve attribute at index ");
            sb.append(i);
            sb.append(": ");
            sb.append(typedValue);
            throw new UnsupportedOperationException(sb.toString());
        }
        if (typedValue.type < 28 || typedValue.type > 31) {
            return ColorStateListInflaterCompat.FlutterError(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
        }
        return ColorStateList.valueOf(typedValue.data);
    }

    public static ComplexColorCompat ColorUtilsCompanion(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i, int i2) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            if (typedValue.type >= 28 && typedValue.type <= 31) {
                return ComplexColorCompat.IsEnabledMessageCompanion(typedValue.data);
            }
            ComplexColorCompat complexColorCompatColorUtils = ComplexColorCompat.ColorUtils(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (complexColorCompatColorUtils != null) {
                return complexColorCompatColorUtils;
            }
        }
        return ComplexColorCompat.IsEnabledMessageCompanion(0);
    }

    public static float IsEnabledMessage(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null ? typedArray.getFloat(i, f) : f;
    }

    public static int ColorUtilsCompanion(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null ? typedArray.getInt(i, i2) : i2;
    }

    public static int ColorUtils(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return typedArray.getResourceId(i, 0);
        }
        return 0;
    }

    public static String FlutterError(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return typedArray.getString(i);
        }
        return null;
    }

    public static TypedValue IsEnabledMessageCompanion(TypedArray typedArray, XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return typedArray.peekValue(0);
        }
        return null;
    }
}
