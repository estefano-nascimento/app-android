package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.math.MathUtils;
import com.google.android.flexbox.FlexItem;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class ColorStateListInflaterCompat {
    private static final ThreadLocal<TypedValue> FlutterError = new ThreadLocal<>();

    private ColorStateListInflaterCompat() {
    }

    public static ColorStateList FlutterError(Resources resources, int i, Resources.Theme theme) {
        try {
            return IsEnabledMessage(resources, resources.getXml(i), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    public static ColorStateList IsEnabledMessage(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        return IsEnabledMessageCompanion(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
    }

    public static ColorStateList IsEnabledMessageCompanion(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            StringBuilder sb = new StringBuilder();
            sb.append(xmlPullParser.getPositionDescription());
            sb.append(": invalid color state list tag ");
            sb.append(name);
            throw new XmlPullParserException(sb.toString());
        }
        return FlutterError(resources, xmlPullParser, attributeSet, theme);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.content.res.ColorStateList FlutterError(android.content.res.Resources r17, org.xmlpull.v1.XmlPullParser r18, android.util.AttributeSet r19, android.content.res.Resources.Theme r20) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ColorStateListInflaterCompat.FlutterError(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }

    private static boolean IsEnabledMessage(Resources resources, int i) {
        TypedValue typedValueIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        resources.getValue(i, typedValueIsEnabledMessageCompanion, true);
        return typedValueIsEnabledMessageCompanion.type >= 28 && typedValueIsEnabledMessageCompanion.type <= 31;
    }

    private static TypedValue IsEnabledMessageCompanion() {
        ThreadLocal<TypedValue> threadLocal = FlutterError;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static TypedArray FlutterError(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    private static int IsEnabledMessage(int i, float f, float f2) {
        boolean z = f2 >= 0.0f && f2 <= 100.0f;
        if (f == 1.0f && !z) {
            return i;
        }
        int iIsEnabledMessageCompanion = MathUtils.IsEnabledMessageCompanion((int) ((Color.alpha(i) * f) + 0.5f), 0, 255);
        if (z) {
            CamColor camColorIsEnabledMessage = CamColor.IsEnabledMessage(i);
            i = CamColor.ColorUtilsCompanion(camColorIsEnabledMessage.FlutterError, camColorIsEnabledMessage.IsEnabledMessage, f2);
        }
        return (i & FlexItem.MAX_SIZE) | (iIsEnabledMessageCompanion << 24);
    }
}
