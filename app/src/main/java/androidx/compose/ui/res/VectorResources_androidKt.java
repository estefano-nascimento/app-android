package androidx.compose.ui.res;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.compat.AndroidVectorParser;
import androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt;
import androidx.compose.ui.res.ImageVectorCache;
import kotlin.Metadata;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\t\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0018\u00010\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "p0", "p1", "Landroid/content/res/XmlResourceParser;", "p2", "", "p3", "Landroidx/compose/ui/res/ImageVectorCache$ImageVectorEntry;", "IsEnabledMessage", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Landroidx/compose/ui/res/ImageVectorCache$ImageVectorEntry;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VectorResources_androidKt {
    public static final ImageVectorCache.ImageVectorEntry IsEnabledMessage(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i) throws XmlPullParserException {
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser2);
        AndroidVectorParser androidVectorParser = new AndroidVectorParser(xmlResourceParser2, 0, 2, null);
        ImageVector.Builder builderIsEnabledMessage = XmlVectorParser_androidKt.IsEnabledMessage(androidVectorParser, resources, theme, attributeSetAsAttributeSet);
        int iColorUtilsCompanion = 0;
        while (!XmlVectorParser_androidKt.FlutterError(xmlResourceParser2)) {
            iColorUtilsCompanion = XmlVectorParser_androidKt.ColorUtilsCompanion(androidVectorParser, resources, attributeSetAsAttributeSet, theme, builderIsEnabledMessage, iColorUtilsCompanion);
            xmlResourceParser.next();
        }
        return new ImageVectorCache.ImageVectorEntry(builderIsEnabledMessage.IsEnabledMessageCompanion(), i);
    }
}
