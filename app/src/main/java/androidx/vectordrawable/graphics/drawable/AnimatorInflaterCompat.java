package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class AnimatorInflaterCompat {
    private static boolean FlutterError(int i) {
        return i >= 28 && i <= 31;
    }

    public static Animator ColorUtils(Context context, int i) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 24) {
            return AnimatorInflater.loadAnimator(context, i);
        }
        return IsEnabledMessageCompanion(context, context.getResources(), context.getTheme(), i);
    }

    public static Animator IsEnabledMessageCompanion(Context context, Resources resources, Resources.Theme theme, int i) throws Resources.NotFoundException {
        return FlutterError(context, resources, theme, i, 1.0f);
    }

    public static Animator FlutterError(Context context, Resources resources, Resources.Theme theme, int i, float f) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i);
                    return IsEnabledMessageCompanion(context, resources, theme, animation, f);
                } catch (IOException e) {
                    StringBuilder sb = new StringBuilder("Can't load animation resource ID #0x");
                    sb.append(Integer.toHexString(i));
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException(sb.toString());
                    notFoundException.initCause(e);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e2) {
                StringBuilder sb2 = new StringBuilder("Can't load animation resource ID #0x");
                sb2.append(Integer.toHexString(i));
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException(sb2.toString());
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } finally {
            if (animation != null) {
                animation.close();
            }
        }
    }

    static class PathDataEvaluator implements TypeEvaluator<PathParser.PathDataNode[]> {
        private PathParser.PathDataNode[] FlutterError;

        PathDataEvaluator() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public PathParser.PathDataNode[] evaluate(float f, PathParser.PathDataNode[] pathDataNodeArr, PathParser.PathDataNode[] pathDataNodeArr2) {
            if (!PathParser.ColorUtilsCompanion(pathDataNodeArr, pathDataNodeArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!PathParser.ColorUtilsCompanion(this.FlutterError, pathDataNodeArr)) {
                this.FlutterError = PathParser.ColorUtils(pathDataNodeArr);
            }
            for (int i = 0; i < pathDataNodeArr.length; i++) {
                PathParser.PathDataNode pathDataNode = this.FlutterError[i];
                PathParser.PathDataNode pathDataNode2 = pathDataNodeArr[i];
                PathParser.PathDataNode pathDataNode3 = pathDataNodeArr2[i];
                pathDataNode.IsEnabledMessageCompanion = pathDataNode2.IsEnabledMessageCompanion;
                int i2 = 0;
                while (true) {
                    float[] fArr = pathDataNode2.IsEnabledMessage;
                    if (i2 < fArr.length) {
                        pathDataNode.IsEnabledMessage[i2] = (fArr[i2] * (1.0f - f)) + (pathDataNode3.IsEnabledMessage[i2] * f);
                        i2++;
                    }
                }
            }
            return this.FlutterError;
        }
    }

    private static PropertyValuesHolder IsEnabledMessage(TypedArray typedArray, int i, int i2, int i3, String str) {
        int color;
        PropertyValuesHolder propertyValuesHolderOfInt;
        int color2;
        int color3;
        float dimension;
        float dimension2;
        float dimension3;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i4 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        int i5 = z2 ? typedValuePeekValue2.type : 0;
        if (i == 4) {
            i = ((z && FlutterError(i4)) || (z2 && FlutterError(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            PathParser.PathDataNode[] pathDataNodeArrColorUtilsCompanion = PathParser.ColorUtilsCompanion(string);
            PathParser.PathDataNode[] pathDataNodeArrColorUtilsCompanion2 = PathParser.ColorUtilsCompanion(string2);
            if (pathDataNodeArrColorUtilsCompanion == null && pathDataNodeArrColorUtilsCompanion2 == null) {
                return null;
            }
            if (pathDataNodeArrColorUtilsCompanion == null) {
                if (pathDataNodeArrColorUtilsCompanion2 != null) {
                    return PropertyValuesHolder.ofObject(str, new PathDataEvaluator(), pathDataNodeArrColorUtilsCompanion2);
                }
                return null;
            }
            PathDataEvaluator pathDataEvaluator = new PathDataEvaluator();
            if (pathDataNodeArrColorUtilsCompanion2 != null) {
                if (!PathParser.ColorUtilsCompanion(pathDataNodeArrColorUtilsCompanion, pathDataNodeArrColorUtilsCompanion2)) {
                    StringBuilder sb = new StringBuilder(" Can't morph from ");
                    sb.append(string);
                    sb.append(" to ");
                    sb.append(string2);
                    throw new InflateException(sb.toString());
                }
                return PropertyValuesHolder.ofObject(str, pathDataEvaluator, pathDataNodeArrColorUtilsCompanion, pathDataNodeArrColorUtilsCompanion2);
            }
            return PropertyValuesHolder.ofObject(str, pathDataEvaluator, pathDataNodeArrColorUtilsCompanion);
        }
        ArgbEvaluator argbEvaluatorColorUtilsCompanion = i == 3 ? ArgbEvaluator.ColorUtilsCompanion() : null;
        if (z3) {
            if (z) {
                if (i4 == 5) {
                    dimension2 = typedArray.getDimension(i2, 0.0f);
                } else {
                    dimension2 = typedArray.getFloat(i2, 0.0f);
                }
                if (z2) {
                    if (i5 == 5) {
                        dimension3 = typedArray.getDimension(i3, 0.0f);
                    } else {
                        dimension3 = typedArray.getFloat(i3, 0.0f);
                    }
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension2, dimension3);
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension2);
                }
            } else {
                if (i5 == 5) {
                    dimension = typedArray.getDimension(i3, 0.0f);
                } else {
                    dimension = typedArray.getFloat(i3, 0.0f);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension);
            }
        } else {
            if (!z) {
                if (z2) {
                    if (i5 == 5) {
                        color = (int) typedArray.getDimension(i3, 0.0f);
                    } else if (FlutterError(i5)) {
                        color = typedArray.getColor(i3, 0);
                    } else {
                        color = typedArray.getInt(i3, 0);
                    }
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
                }
                if (propertyValuesHolder == null && argbEvaluatorColorUtilsCompanion != null) {
                    propertyValuesHolder.setEvaluator(argbEvaluatorColorUtilsCompanion);
                    return propertyValuesHolder;
                }
            }
            if (i4 == 5) {
                color2 = (int) typedArray.getDimension(i2, 0.0f);
            } else if (FlutterError(i4)) {
                color2 = typedArray.getColor(i2, 0);
            } else {
                color2 = typedArray.getInt(i2, 0);
            }
            if (z2) {
                if (i5 == 5) {
                    color3 = (int) typedArray.getDimension(i3, 0.0f);
                } else if (FlutterError(i5)) {
                    color3 = typedArray.getColor(i3, 0);
                } else {
                    color3 = typedArray.getInt(i3, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        }
        propertyValuesHolder = propertyValuesHolderOfInt;
        return propertyValuesHolder == null ? propertyValuesHolder : propertyValuesHolder;
    }

    private static void ColorUtils(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f, XmlPullParser xmlPullParser) {
        long jColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "duration", 1, 300);
        long jColorUtilsCompanion2 = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "valueType", 7, 4);
        if (TypedArrayUtils.ColorUtilsCompanion(xmlPullParser, "valueFrom") && TypedArrayUtils.ColorUtilsCompanion(xmlPullParser, "valueTo")) {
            if (iColorUtilsCompanion == 4) {
                iColorUtilsCompanion = ColorUtilsCompanion(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderIsEnabledMessage = IsEnabledMessage(typedArray, iColorUtilsCompanion, 5, 6, "");
            if (propertyValuesHolderIsEnabledMessage != null) {
                valueAnimator.setValues(propertyValuesHolderIsEnabledMessage);
            }
        }
        valueAnimator.setDuration(jColorUtilsCompanion);
        valueAnimator.setStartDelay(jColorUtilsCompanion2);
        valueAnimator.setRepeatCount(TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            ColorUtils(valueAnimator, typedArray2, iColorUtilsCompanion, f, xmlPullParser);
        }
    }

    private static void ColorUtils(ValueAnimator valueAnimator, TypedArray typedArray, int i, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strFlutterError = TypedArrayUtils.FlutterError(typedArray, xmlPullParser, "pathData", 1);
        if (strFlutterError != null) {
            String strFlutterError2 = TypedArrayUtils.FlutterError(typedArray, xmlPullParser, "propertyXName", 2);
            String strFlutterError3 = TypedArrayUtils.FlutterError(typedArray, xmlPullParser, "propertyYName", 3);
            if (strFlutterError2 == null && strFlutterError3 == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(typedArray.getPositionDescription());
                sb.append(" propertyXName or propertyYName is needed for PathData");
                throw new InflateException(sb.toString());
            }
            FlutterError(PathParser.FlutterError(strFlutterError), objectAnimator, f * 0.5f, strFlutterError2, strFlutterError3);
            return;
        }
        objectAnimator.setPropertyName(TypedArrayUtils.FlutterError(typedArray, xmlPullParser, "propertyName", 0));
    }

    private static void FlutterError(Path path, ObjectAnimator objectAnimator, float f, String str, String str2) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f2 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f3 = length / (iMin - 1);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i2)).floatValue(), fArr3, null);
            fArr[i] = fArr3[0];
            fArr2[i] = fArr3[1];
            f2 += f3;
            int i3 = i2 + 1;
            if (i3 < arrayList.size() && f2 > ((Float) arrayList.get(i3)).floatValue()) {
                pathMeasure2.nextContour();
                i2 = i3;
            }
            i++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat2);
        } else if (propertyValuesHolderOfFloat2 == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat);
        } else {
            objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        }
    }

    private static Animator IsEnabledMessageCompanion(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f) throws XmlPullParserException, IOException {
        return ColorUtils(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e2, code lost:
    
        if (r23 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e4, code lost:
    
        if (r13 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f4, code lost:
    
        if (r2.hasNext() == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f6, code lost:
    
        r1[r14] = (android.animation.Animator) r2.next();
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0100, code lost:
    
        if (r24 != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0102, code lost:
    
        r23.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0106, code lost:
    
        r23.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0109, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.animation.Animator ColorUtils(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.ColorUtils(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    private static PropertyValuesHolder[] ColorUtilsCompanion(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.getName().equals("propertyValuesHolder")) {
                    TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.Messages_gKt);
                    String strFlutterError = TypedArrayUtils.FlutterError(typedArrayColorUtils, xmlPullParser, "propertyName", 3);
                    int iColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArrayColorUtils, xmlPullParser, "valueType", 2, 4);
                    PropertyValuesHolder propertyValuesHolderIsEnabledMessage = IsEnabledMessage(context, resources, theme, xmlPullParser, strFlutterError, iColorUtilsCompanion);
                    if (propertyValuesHolderIsEnabledMessage == null) {
                        propertyValuesHolderIsEnabledMessage = IsEnabledMessage(typedArrayColorUtils, iColorUtilsCompanion, 0, 1, strFlutterError);
                    }
                    if (propertyValuesHolderIsEnabledMessage != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(propertyValuesHolderIsEnabledMessage);
                    }
                    typedArrayColorUtils.recycle();
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i = 0; i < size; i++) {
                propertyValuesHolderArr[i] = (PropertyValuesHolder) arrayList.get(i);
            }
        }
        return propertyValuesHolderArr;
    }

    private static int IsEnabledMessage(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.IsEnabledMessageCompanion);
        TypedValue typedValueIsEnabledMessageCompanion = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayColorUtils, xmlPullParser, "value");
        int i = 0;
        if (typedValueIsEnabledMessageCompanion != null && FlutterError(typedValueIsEnabledMessageCompanion.type)) {
            i = 3;
        }
        typedArrayColorUtils.recycle();
        return i;
    }

    private static int ColorUtilsCompanion(TypedArray typedArray, int i, int i2) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        boolean z = typedValuePeekValue != null;
        int i3 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i2);
        boolean z2 = typedValuePeekValue2 != null;
        return ((z && FlutterError(i3)) || (z2 && FlutterError(z2 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
    }

    private static PropertyValuesHolder IsEnabledMessage(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        int size;
        PropertyValuesHolder propertyValuesHolderOfKeyframe = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i == 4) {
                    i = IsEnabledMessage(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe keyframeColorUtilsCompanion = ColorUtilsCompanion(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i, xmlPullParser);
                if (keyframeColorUtilsCompanion != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeColorUtilsCompanion);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), FlutterError(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, FlutterError(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i2 = 0; i2 < size; i2++) {
                Keyframe keyframe3 = keyframeArr[i2];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i2 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i3 = size - 1;
                        if (i2 == i3) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i4 = i2;
                            for (int i5 = i2 + 1; i5 < i3 && keyframeArr[i5].getFraction() < 0.0f; i5++) {
                                i4 = i5;
                            }
                            ColorUtilsCompanion(keyframeArr, keyframeArr[i4 + 1].getFraction() - keyframeArr[i2 - 1].getFraction(), i2, i4);
                        }
                    }
                }
            }
            propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i == 3) {
                propertyValuesHolderOfKeyframe.setEvaluator(ArgbEvaluator.ColorUtilsCompanion());
            }
        }
        return propertyValuesHolderOfKeyframe;
    }

    private static Keyframe FlutterError(Keyframe keyframe, float f) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f);
        }
        if (keyframe.getType() == Integer.TYPE) {
            return Keyframe.ofInt(f);
        }
        return Keyframe.ofObject(f);
    }

    private static void ColorUtilsCompanion(Keyframe[] keyframeArr, float f, int i, int i2) {
        float f2 = f / ((i2 - i) + 2);
        while (i <= i2) {
            keyframeArr[i].setFraction(keyframeArr[i - 1].getFraction() + f2);
            i++;
        }
    }

    private static Keyframe ColorUtilsCompanion(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Keyframe keyframeOfInt;
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.IsEnabledMessageCompanion);
        float fIsEnabledMessage = TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueIsEnabledMessageCompanion = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayColorUtils, xmlPullParser, "value");
        boolean z = typedValueIsEnabledMessageCompanion != null;
        if (i == 4) {
            i = (z && FlutterError(typedValueIsEnabledMessageCompanion.type)) ? 3 : 0;
        }
        if (z) {
            if (i == 0) {
                keyframeOfInt = Keyframe.ofFloat(fIsEnabledMessage, TypedArrayUtils.IsEnabledMessage(typedArrayColorUtils, xmlPullParser, "value", 0, 0.0f));
            } else {
                keyframeOfInt = (i == 1 || i == 3) ? Keyframe.ofInt(fIsEnabledMessage, TypedArrayUtils.ColorUtilsCompanion(typedArrayColorUtils, xmlPullParser, "value", 0, 0)) : null;
            }
        } else if (i == 0) {
            keyframeOfInt = Keyframe.ofFloat(fIsEnabledMessage);
        } else {
            keyframeOfInt = Keyframe.ofInt(fIsEnabledMessage);
        }
        int iColorUtils = TypedArrayUtils.ColorUtils(typedArrayColorUtils, xmlPullParser, "interpolator", 1);
        if (iColorUtils > 0) {
            keyframeOfInt.setInterpolator(AnimationUtilsCompat.IsEnabledMessageCompanion(context, iColorUtils));
        }
        typedArrayColorUtils.recycle();
        return keyframeOfInt;
    }

    private static ObjectAnimator ColorUtilsCompanion(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        ColorUtils(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
        return objectAnimator;
    }

    private static ValueAnimator ColorUtils(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.FlutterError);
        TypedArray typedArrayColorUtils2 = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.WakelockPlusApiCompanion);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        ColorUtils(valueAnimator, typedArrayColorUtils, typedArrayColorUtils2, f, xmlPullParser);
        int iColorUtils = TypedArrayUtils.ColorUtils(typedArrayColorUtils, xmlPullParser, "interpolator", 0);
        if (iColorUtils > 0) {
            valueAnimator.setInterpolator(AnimationUtilsCompat.IsEnabledMessageCompanion(context, iColorUtils));
        }
        typedArrayColorUtils.recycle();
        if (typedArrayColorUtils2 != null) {
            typedArrayColorUtils2.recycle();
        }
        return valueAnimator;
    }

    private AnimatorInflaterCompat() {
    }
}
