package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class ComplexColorCompat {
    private final Shader ColorUtils;
    private int ColorUtilsCompanion;
    private final ColorStateList IsEnabledMessage;

    private ComplexColorCompat(Shader shader, ColorStateList colorStateList, int i) {
        this.ColorUtils = shader;
        this.IsEnabledMessage = colorStateList;
        this.ColorUtilsCompanion = i;
    }

    static ComplexColorCompat IsEnabledMessageCompanion(Shader shader) {
        return new ComplexColorCompat(shader, null, 0);
    }

    static ComplexColorCompat ColorUtils(ColorStateList colorStateList) {
        return new ComplexColorCompat(null, colorStateList, colorStateList.getDefaultColor());
    }

    static ComplexColorCompat IsEnabledMessageCompanion(int i) {
        return new ComplexColorCompat(null, null, i);
    }

    public final boolean IsEnabledMessageCompanion() {
        ColorStateList colorStateList;
        return this.ColorUtils == null && (colorStateList = this.IsEnabledMessage) != null && colorStateList.isStateful();
    }

    public final boolean ColorUtilsCompanion(int[] iArr) {
        if (IsEnabledMessageCompanion()) {
            ColorStateList colorStateList = this.IsEnabledMessage;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = colorForState;
                return true;
            }
        }
        return false;
    }

    public final boolean FlutterError() {
        return ColorUtilsCompanion() || this.ColorUtilsCompanion != 0;
    }

    public static ComplexColorCompat ColorUtils(Resources resources, int i, Resources.Theme theme) {
        try {
            return IsEnabledMessageCompanion(resources, i, theme);
        } catch (Exception unused) {
            return null;
        }
    }

    private static ComplexColorCompat IsEnabledMessageCompanion(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (name.equals("gradient")) {
            return IsEnabledMessageCompanion(GradientColorInflaterCompat.ColorUtilsCompanion(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return ColorUtils(ColorStateListInflaterCompat.IsEnabledMessageCompanion(resources, xml, attributeSetAsAttributeSet, theme));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(xml.getPositionDescription());
        sb.append(": unsupported complex color tag ");
        sb.append(name);
        throw new XmlPullParserException(sb.toString());
    }

    public final void IsEnabledMessage(int i) {
        this.ColorUtilsCompanion = i;
    }

    public final boolean ColorUtilsCompanion() {
        return this.ColorUtils != null;
    }

    public final Shader ColorUtils() {
        return this.ColorUtils;
    }

    public final int IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}
