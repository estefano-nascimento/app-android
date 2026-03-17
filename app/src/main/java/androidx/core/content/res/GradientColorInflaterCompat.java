package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.core.R;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
final class GradientColorInflaterCompat {
    private GradientColorInflaterCompat() {
    }

    static Shader ColorUtilsCompanion(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            StringBuilder sb = new StringBuilder();
            sb.append(xmlPullParser.getPositionDescription());
            sb.append(": invalid gradient color tag ");
            sb.append(name);
            throw new XmlPullParserException(sb.toString());
        }
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, R.styleable.ICustomTabsServiceStubProxy);
        float fIsEnabledMessage = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "startX", R.styleable.ITrustedWebActivityCallback, 0.0f);
        float fIsEnabledMessage2 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "startY", R.styleable.IPostMessageServiceStub, 0.0f);
        float fIsEnabledMessage3 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "endX", R.styleable.IPostMessageServiceDefault, 0.0f);
        float fIsEnabledMessage4 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "endY", R.styleable.IPostMessageService_Parcel, 0.0f);
        float fIsEnabledMessage5 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "centerX", R.styleable.IEngagementSignalsCallbackStub, 0.0f);
        float fIsEnabledMessage6 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "centerY", R.styleable.IEngagementSignalsCallback_Parcel, 0.0f);
        int iColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArrayColorUtils, xmlPullParser, "type", R.styleable.ITrustedWebActivityCallbackStub, 0);
        int iIsEnabledMessage = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "startColor", R.styleable.IPostMessageServiceStubProxy);
        boolean zColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(xmlPullParser, "centerColor");
        int iIsEnabledMessage2 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "centerColor", R.styleable.IPostMessageService);
        int iIsEnabledMessage3 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "endColor", R.styleable.IEngagementSignalsCallbackStubProxy);
        int iColorUtilsCompanion2 = TypedArrayUtils.ColorUtilsCompanion(typedArrayColorUtils, xmlPullParser, "tileMode", R.styleable.ITrustedWebActivityCallback_Parcel, 0);
        float fIsEnabledMessage7 = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "gradientRadius", R.styleable.ITrustedWebActivityCallbackDefault, 0.0f);
        typedArrayColorUtils.recycle();
        ColorStops colorStopsFlutterError = FlutterError(FlutterError(resources, xmlPullParser, attributeSet, theme), iIsEnabledMessage, iIsEnabledMessage3, zColorUtilsCompanion, iIsEnabledMessage2);
        if (iColorUtilsCompanion != 1) {
            if (iColorUtilsCompanion == 2) {
                return new SweepGradient(fIsEnabledMessage5, fIsEnabledMessage6, colorStopsFlutterError.FlutterError, colorStopsFlutterError.IsEnabledMessage);
            }
            return new LinearGradient(fIsEnabledMessage, fIsEnabledMessage2, fIsEnabledMessage3, fIsEnabledMessage4, colorStopsFlutterError.FlutterError, colorStopsFlutterError.IsEnabledMessage, IsEnabledMessage(iColorUtilsCompanion2));
        }
        if (fIsEnabledMessage7 <= 0.0f) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
        return new RadialGradient(fIsEnabledMessage5, fIsEnabledMessage6, fIsEnabledMessage7, colorStopsFlutterError.FlutterError, colorStopsFlutterError.IsEnabledMessage, IsEnabledMessage(iColorUtilsCompanion2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r4.size() <= 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
    
        return new androidx.core.content.res.GradientColorInflaterCompat.ColorStops(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.core.content.res.GradientColorInflaterCompat.ColorStops FlutterError(android.content.res.Resources r8, org.xmlpull.v1.XmlPullParser r9, android.util.AttributeSet r10, android.content.res.Resources.Theme r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r0 = r9.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r9.next()
            if (r3 == r1) goto L83
            int r5 = r9.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L83
        L21:
            r6 = 2
            if (r3 != r6) goto L12
            if (r5 > r0) goto L12
            java.lang.String r3 = r9.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L12
            int[] r3 = androidx.core.R.styleable.IEngagementSignalsCallback
            android.content.res.TypedArray r3 = androidx.core.content.res.TypedArrayUtils.ColorUtils(r8, r11, r10, r3)
            int r5 = androidx.core.R.styleable.IEngagementSignalsCallbackDefault
            boolean r5 = r3.hasValue(r5)
            int r6 = androidx.core.R.styleable.ICustomTabsServiceStub
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L68
            if (r6 == 0) goto L68
            int r5 = androidx.core.R.styleable.IEngagementSignalsCallbackDefault
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = androidx.core.R.styleable.ICustomTabsServiceStub
            r7 = 0
            float r6 = r3.getFloat(r6, r7)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L68:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r9.getPositionDescription()
            r8.append(r9)
            java.lang.String r9 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r8.append(r9)
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L83:
            int r8 = r4.size()
            if (r8 <= 0) goto L8f
            androidx.core.content.res.GradientColorInflaterCompat$ColorStops r8 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops
            r8.<init>(r4, r2)
            return r8
        L8f:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.GradientColorInflaterCompat.FlutterError(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):androidx.core.content.res.GradientColorInflaterCompat$ColorStops");
    }

    private static ColorStops FlutterError(ColorStops colorStops, int i, int i2, boolean z, int i3) {
        if (colorStops != null) {
            return colorStops;
        }
        if (z) {
            return new ColorStops(i, i3, i2);
        }
        return new ColorStops(i, i2);
    }

    private static Shader.TileMode IsEnabledMessage(int i) {
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i == 2) {
            return Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.CLAMP;
    }

    static final class ColorStops {
        final int[] FlutterError;
        final float[] IsEnabledMessage;

        ColorStops(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.FlutterError = new int[size];
            this.IsEnabledMessage = new float[size];
            for (int i = 0; i < size; i++) {
                this.FlutterError[i] = list.get(i).intValue();
                this.IsEnabledMessage[i] = list2.get(i).floatValue();
            }
        }

        ColorStops(int i, int i2) {
            this.FlutterError = new int[]{i, i2};
            this.IsEnabledMessage = new float[]{0.0f, 1.0f};
        }

        ColorStops(int i, int i2, int i3) {
            this.FlutterError = new int[]{i, i2, i3};
            this.IsEnabledMessage = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
