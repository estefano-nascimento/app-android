package androidx.compose.ui.graphics.vector.compat;

import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.TypedArrayUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0018\u00010\fR\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0017\u0010\"\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!"}, d2 = {"Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;", "", "Lorg/xmlpull/v1/XmlPullParser;", "p0", "", "p1", "<init>", "(Lorg/xmlpull/v1/XmlPullParser;I)V", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/res/TypedArray;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "", "p2", "p3", "p4", "Landroidx/core/content/res/ComplexColorCompat;", "FlutterError", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)Landroidx/core/content/res/ComplexColorCompat;", "", "IsEnabledMessageCompanion", "(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F", "ColorUtilsCompanion", "(Landroid/content/res/TypedArray;Ljava/lang/String;II)I", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "Lorg/xmlpull/v1/XmlPullParser;", "IsEnabledMessage", "()Lorg/xmlpull/v1/XmlPullParser;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AndroidVectorParser {
    public int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final XmlPullParser ColorUtils;

    private AndroidVectorParser(XmlPullParser xmlPullParser, int i) {
        this.ColorUtils = xmlPullParser;
        this.ColorUtilsCompanion = i;
    }

    public /* synthetic */ AndroidVectorParser(XmlPullParser xmlPullParser, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(xmlPullParser, (i2 & 2) != 0 ? 0 : i);
    }

    public final int ColorUtilsCompanion(TypedArray p0, String p1, int p2, int p3) {
        int iColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(p0, this.ColorUtils, p1, p2, p3);
        this.ColorUtilsCompanion = p0.getChangingConfigurations() | this.ColorUtilsCompanion;
        return iColorUtilsCompanion;
    }

    public final float IsEnabledMessageCompanion(TypedArray p0, String p1, int p2, float p3) {
        float fIsEnabledMessage = TypedArrayUtils.IsEnabledMessage(p0, this.ColorUtils, p1, p2, p3);
        this.ColorUtilsCompanion = p0.getChangingConfigurations() | this.ColorUtilsCompanion;
        return fIsEnabledMessage;
    }

    public final ComplexColorCompat FlutterError(TypedArray typedArray, Resources.Theme theme, String str, int i) {
        ComplexColorCompat complexColorCompatColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArray, this.ColorUtils, theme, str, i, 0);
        this.ColorUtilsCompanion = typedArray.getChangingConfigurations() | this.ColorUtilsCompanion;
        return complexColorCompatColorUtilsCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final XmlPullParser getColorUtils() {
        return this.ColorUtils;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AndroidVectorParser)) {
            return false;
        }
        AndroidVectorParser androidVectorParser = (AndroidVectorParser) p0;
        return Intrinsics.areEqual(this.ColorUtils, androidVectorParser.ColorUtils) && this.ColorUtilsCompanion == androidVectorParser.ColorUtilsCompanion;
    }
}
