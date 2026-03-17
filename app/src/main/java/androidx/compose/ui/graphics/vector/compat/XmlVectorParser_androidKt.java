package androidx.compose.ui.graphics.vector.compat;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.TypedArrayUtils;
import java.io.IOException;
import kotlin.Metadata;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a1\u0010\f\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00062\f\u0010\b\u001a\b\u0018\u00010\u0007R\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0003\u001a\u00020\u0013*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0018\u00010\u0007R\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0003\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u000e*\u00020\u000eH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018"}, d2 = {"Landroidx/core/content/res/ComplexColorCompat;", "p0", "Landroidx/compose/ui/graphics/Brush;", "ColorUtilsCompanion", "(Landroidx/core/content/res/ComplexColorCompat;)Landroidx/compose/ui/graphics/Brush;", "Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;", "Landroid/content/res/Resources;", "Landroid/content/res/Resources$Theme;", "p1", "Landroid/util/AttributeSet;", "p2", "Landroidx/compose/ui/graphics/vector/ImageVector$Builder;", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;)Landroidx/compose/ui/graphics/vector/ImageVector$Builder;", "Lorg/xmlpull/v1/XmlPullParser;", "", "FlutterError", "(Lorg/xmlpull/v1/XmlPullParser;)Z", "p3", "", "p4", "(Landroidx/compose/ui/graphics/vector/compat/AndroidVectorParser;Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Landroidx/compose/ui/graphics/vector/ImageVector$Builder;I)I", "IsEnabledMessageCompanion", "(Lorg/xmlpull/v1/XmlPullParser;)Lorg/xmlpull/v1/XmlPullParser;", "I", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class XmlVectorParser_androidKt {
    private static final int ColorUtilsCompanion = 0;

    public static final boolean FlutterError(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() != 1) {
            return xmlPullParser.getDepth() <= 0 && xmlPullParser.getEventType() == 3;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int ColorUtilsCompanion(androidx.compose.ui.graphics.vector.compat.AndroidVectorParser r28, android.content.res.Resources r29, android.util.AttributeSet r30, android.content.res.Resources.Theme r31, androidx.compose.ui.graphics.vector.ImageVector.Builder r32, int r33) throws org.xmlpull.v1.XmlPullParserException {
        /*
            Method dump skipped, instruction units count: 691
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt.ColorUtilsCompanion(androidx.compose.ui.graphics.vector.compat.AndroidVectorParser, android.content.res.Resources, android.util.AttributeSet, android.content.res.Resources$Theme, androidx.compose.ui.graphics.vector.ImageVector$Builder, int):int");
    }

    public static final XmlPullParser IsEnabledMessageCompanion(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static final ImageVector.Builder IsEnabledMessage(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet) throws XmlPullParserException {
        long jFlutterError;
        int iICustomTabsServiceStubProxy;
        AndroidVectorResources androidVectorResources = AndroidVectorResources.INSTANCE;
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidVectorResources.IPostMessageService());
        androidVectorParser.ColorUtilsCompanion = typedArrayColorUtils.getChangingConfigurations() | androidVectorParser.ColorUtilsCompanion;
        AndroidVectorResources androidVectorResources2 = AndroidVectorResources.INSTANCE;
        boolean zColorUtils = TypedArrayUtils.ColorUtils(typedArrayColorUtils, androidVectorParser.ColorUtils, "autoMirrored", AndroidVectorResources.ColorUtils(), false);
        androidVectorParser.ColorUtilsCompanion = typedArrayColorUtils.getChangingConfigurations() | androidVectorParser.ColorUtilsCompanion;
        AndroidVectorResources androidVectorResources3 = AndroidVectorResources.INSTANCE;
        float fIsEnabledMessageCompanion = androidVectorParser.IsEnabledMessageCompanion(typedArrayColorUtils, "viewportWidth", AndroidVectorResources.IEngagementSignalsCallbackStubProxy(), 0.0f);
        AndroidVectorResources androidVectorResources4 = AndroidVectorResources.INSTANCE;
        float fIsEnabledMessageCompanion2 = androidVectorParser.IsEnabledMessageCompanion(typedArrayColorUtils, "viewportHeight", AndroidVectorResources.IEngagementSignalsCallback_Parcel(), 0.0f);
        if (fIsEnabledMessageCompanion <= 0.0f) {
            StringBuilder sb = new StringBuilder();
            sb.append(typedArrayColorUtils.getPositionDescription());
            sb.append("<VectorGraphic> tag requires viewportWidth > 0");
            throw new XmlPullParserException(sb.toString());
        }
        if (fIsEnabledMessageCompanion2 <= 0.0f) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(typedArrayColorUtils.getPositionDescription());
            sb2.append("<VectorGraphic> tag requires viewportHeight > 0");
            throw new XmlPullParserException(sb2.toString());
        }
        AndroidVectorResources androidVectorResources5 = AndroidVectorResources.INSTANCE;
        float dimension = typedArrayColorUtils.getDimension(AndroidVectorResources.IEngagementSignalsCallbackStub(), 0.0f);
        androidVectorParser.ColorUtilsCompanion = typedArrayColorUtils.getChangingConfigurations() | androidVectorParser.ColorUtilsCompanion;
        AndroidVectorResources androidVectorResources6 = AndroidVectorResources.INSTANCE;
        float dimension2 = typedArrayColorUtils.getDimension(AndroidVectorResources.WakelockPlusApiCompanionExternalSyntheticLambda1(), 0.0f);
        androidVectorParser.ColorUtilsCompanion = typedArrayColorUtils.getChangingConfigurations() | androidVectorParser.ColorUtilsCompanion;
        AndroidVectorResources androidVectorResources7 = AndroidVectorResources.INSTANCE;
        if (typedArrayColorUtils.hasValue(AndroidVectorResources.IEngagementSignalsCallbackDefault())) {
            TypedValue typedValue = new TypedValue();
            AndroidVectorResources androidVectorResources8 = AndroidVectorResources.INSTANCE;
            typedArrayColorUtils.getValue(AndroidVectorResources.IEngagementSignalsCallbackDefault(), typedValue);
            if (typedValue.type == 2) {
                Color.Companion companion = Color.INSTANCE;
                jFlutterError = Color.Companion.FlutterError();
            } else {
                AndroidVectorResources androidVectorResources9 = AndroidVectorResources.INSTANCE;
                ColorStateList colorStateListColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArrayColorUtils, androidVectorParser.ColorUtils, theme, "tint", AndroidVectorResources.IEngagementSignalsCallbackDefault());
                androidVectorParser.ColorUtilsCompanion = typedArrayColorUtils.getChangingConfigurations() | androidVectorParser.ColorUtilsCompanion;
                if (colorStateListColorUtilsCompanion != null) {
                    jFlutterError = ColorKt.FlutterError(colorStateListColorUtilsCompanion.getDefaultColor());
                } else {
                    Color.Companion companion2 = Color.INSTANCE;
                    jFlutterError = Color.Companion.FlutterError();
                }
            }
        } else {
            Color.Companion companion3 = Color.INSTANCE;
            jFlutterError = Color.Companion.FlutterError();
        }
        long j = jFlutterError;
        AndroidVectorResources androidVectorResources10 = AndroidVectorResources.INSTANCE;
        int i = typedArrayColorUtils.getInt(AndroidVectorResources.IPostMessageServiceDefault(), -1);
        androidVectorParser.ColorUtilsCompanion = typedArrayColorUtils.getChangingConfigurations() | androidVectorParser.ColorUtilsCompanion;
        if (i == -1) {
            BlendMode.Companion companion4 = BlendMode.INSTANCE;
            iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsServiceStubProxy();
        } else if (i == 3) {
            BlendMode.Companion companion5 = BlendMode.INSTANCE;
            iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsServiceStub();
        } else if (i == 5) {
            BlendMode.Companion companion6 = BlendMode.INSTANCE;
            iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsServiceStubProxy();
        } else if (i == 9) {
            BlendMode.Companion companion7 = BlendMode.INSTANCE;
            iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsService();
        } else {
            switch (i) {
                case 14:
                    BlendMode.Companion companion8 = BlendMode.INSTANCE;
                    iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsCallback();
                    break;
                case 15:
                    BlendMode.Companion companion9 = BlendMode.INSTANCE;
                    iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsServiceDefault();
                    break;
                case 16:
                    BlendMode.Companion companion10 = BlendMode.INSTANCE;
                    iICustomTabsServiceStubProxy = BlendMode.Companion._CREATION();
                    break;
                default:
                    BlendMode.Companion companion11 = BlendMode.INSTANCE;
                    iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsServiceStubProxy();
                    break;
            }
        }
        int i2 = iICustomTabsServiceStubProxy;
        float fFlutterError = Dp.FlutterError(dimension / resources.getDisplayMetrics().density);
        float fFlutterError2 = Dp.FlutterError(dimension2 / resources.getDisplayMetrics().density);
        typedArrayColorUtils.recycle();
        return new ImageVector.Builder(null, fFlutterError, fFlutterError2, fIsEnabledMessageCompanion, fIsEnabledMessageCompanion2, j, i2, zColorUtils, 1, null);
    }

    private static final Brush ColorUtilsCompanion(ComplexColorCompat complexColorCompat) {
        if (!complexColorCompat.FlutterError()) {
            return null;
        }
        Shader shaderColorUtils = complexColorCompat.ColorUtils();
        if (shaderColorUtils != null) {
            return BrushKt.IsEnabledMessageCompanion(shaderColorUtils);
        }
        return new SolidColor(ColorKt.FlutterError(complexColorCompat.IsEnabledMessage()), null);
    }
}
