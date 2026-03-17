package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
public class ConstraintAttribute {
    private float ColorUtils;
    boolean ColorUtilsCompanion;
    public AttributeType FlutterError;
    String IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private String ToggleMessage;
    private int ToggleMessageCompanion;

    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintAttribute$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[AttributeType.values().length];
            FlutterError = iArr;
            try {
                iArr[AttributeType.COLOR_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[AttributeType.INT_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[AttributeType.FLOAT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[AttributeType.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[AttributeType.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[AttributeType.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public final float ColorUtils() {
        switch (AnonymousClass1.FlutterError[this.FlutterError.ordinal()]) {
            case 1:
            case 2:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 3:
                return this.ToggleMessageCompanion;
            case 4:
                return this.ColorUtils;
            case 5:
                throw new RuntimeException("Cannot interpolate String");
            case 6:
                return this.ColorUtilsCompanion ? 1.0f : 0.0f;
            case 7:
                return this.ColorUtils;
            default:
                return Float.NaN;
        }
    }

    public final void IsEnabledMessageCompanion(float[] fArr) {
        switch (AnonymousClass1.FlutterError[this.FlutterError.ordinal()]) {
            case 1:
            case 2:
                int i = this.IsEnabledMessageCompanion;
                float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = ((i >> 24) & 255) / 255.0f;
                return;
            case 3:
                fArr[0] = this.ToggleMessageCompanion;
                return;
            case 4:
                fArr[0] = this.ColorUtils;
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                fArr[0] = this.ColorUtilsCompanion ? 1.0f : 0.0f;
                return;
            case 7:
                fArr[0] = this.ColorUtils;
                return;
            default:
                return;
        }
    }

    private ConstraintAttribute(String str, AttributeType attributeType, Object obj) {
        this.IsEnabledMessage = str;
        this.FlutterError = attributeType;
        IsEnabledMessage(obj);
    }

    private ConstraintAttribute(ConstraintAttribute constraintAttribute, Object obj) {
        this.IsEnabledMessage = constraintAttribute.IsEnabledMessage;
        this.FlutterError = constraintAttribute.FlutterError;
        IsEnabledMessage(obj);
    }

    private void IsEnabledMessage(Object obj) {
        switch (AnonymousClass1.FlutterError[this.FlutterError.ordinal()]) {
            case 1:
            case 2:
                this.IsEnabledMessageCompanion = ((Integer) obj).intValue();
                break;
            case 3:
                this.ToggleMessageCompanion = ((Integer) obj).intValue();
                break;
            case 4:
                this.ColorUtils = ((Float) obj).floatValue();
                break;
            case 5:
                this.ToggleMessage = (String) obj;
                break;
            case 6:
                this.ColorUtilsCompanion = ((Boolean) obj).booleanValue();
                break;
            case 7:
                this.ColorUtils = ((Float) obj).floatValue();
                break;
        }
    }

    public static HashMap<String, ConstraintAttribute> IsEnabledMessageCompanion(HashMap<String, ConstraintAttribute> map, View view) {
        HashMap<String, ConstraintAttribute> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("getMap");
                    sb.append(str);
                    map2.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod(sb.toString(), new Class[0]).invoke(view, new Object[0])));
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
        return map2;
    }

    public static void IsEnabledMessageCompanion(View view, HashMap<String, ConstraintAttribute> map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = map.get(str);
            StringBuilder sb = new StringBuilder("set");
            sb.append(str);
            String string = sb.toString();
            try {
                switch (AnonymousClass1.FlutterError[constraintAttribute.FlutterError.ordinal()]) {
                    case 1:
                        cls.getMethod(string, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.IsEnabledMessageCompanion));
                        break;
                    case 2:
                        Method method = cls.getMethod(string, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(constraintAttribute.IsEnabledMessageCompanion);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(string, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.ToggleMessageCompanion));
                        break;
                    case 4:
                        cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.ColorUtils));
                        break;
                    case 5:
                        cls.getMethod(string, CharSequence.class).invoke(view, constraintAttribute.ToggleMessage);
                        break;
                    case 6:
                        cls.getMethod(string, Boolean.TYPE).invoke(view, Boolean.valueOf(constraintAttribute.ColorUtilsCompanion));
                        break;
                    case 7:
                        cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.ColorUtils));
                        break;
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.getMessage();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
    }

    public final void IsEnabledMessage(View view, float[] fArr) {
        Class<?> cls = view.getClass();
        StringBuilder sb = new StringBuilder("set");
        sb.append(this.IsEnabledMessage);
        String string = sb.toString();
        try {
            boolean z = true;
            switch (AnonymousClass1.FlutterError[this.FlutterError.ordinal()]) {
                case 1:
                    Method method = cls.getMethod(string, Integer.TYPE);
                    int iPow = (int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f);
                    int i = (iPow & (~(iPow >> 31))) - 255;
                    int iPow2 = (int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f);
                    int i2 = (iPow2 & (~(iPow2 >> 31))) - 255;
                    int iPow3 = (int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f);
                    int i3 = (iPow3 & (~(iPow3 >> 31))) - 255;
                    int i4 = (int) (fArr[3] * 255.0f);
                    int i5 = (i4 & (~(i4 >> 31))) - 255;
                    method.invoke(view, Integer.valueOf((((i5 & (i5 >> 31)) + 255) << 24) | (((i & (i >> 31)) + 255) << 16) | (((i2 & (i2 >> 31)) + 255) << 8) | ((i3 & (i3 >> 31)) + 255)));
                    return;
                case 2:
                    Method method2 = cls.getMethod(string, Drawable.class);
                    int iPow4 = (int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f);
                    int i6 = (iPow4 & (~(iPow4 >> 31))) - 255;
                    int iPow5 = (int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f);
                    int i7 = (iPow5 & (~(iPow5 >> 31))) - 255;
                    int iPow6 = (int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f);
                    int i8 = (iPow6 & (~(iPow6 >> 31))) - 255;
                    int i9 = (int) (fArr[3] * 255.0f);
                    int i10 = (i9 & (~(i9 >> 31))) - 255;
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor((((i10 & (i10 >> 31)) + 255) << 24) | (((i6 & (i6 >> 31)) + 255) << 16) | (((i7 & (i7 >> 31)) + 255) << 8) | ((i8 & (i8 >> 31)) + 255));
                    method2.invoke(view, colorDrawable);
                    return;
                case 3:
                    cls.getMethod(string, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 4:
                    cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 5:
                    StringBuilder sb2 = new StringBuilder("unable to interpolate strings ");
                    sb2.append(this.IsEnabledMessage);
                    throw new RuntimeException(sb2.toString());
                case 6:
                    Method method3 = cls.getMethod(string, Boolean.TYPE);
                    Object[] objArr = new Object[1];
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    objArr[0] = Boolean.valueOf(z);
                    method3.invoke(view, objArr);
                    return;
                case 7:
                    cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e) {
            Debug.ColorUtils(view);
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            Debug.ColorUtils(view);
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    public static void ColorUtils(Context context, XmlPullParser xmlPullParser, HashMap<String, ConstraintAttribute> map) {
        AttributeType attributeType;
        Object string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.BackEventCompat);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        AttributeType attributeType2 = null;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.Api26Impl) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Character.toUpperCase(string2.charAt(0)));
                    sb.append(string2.substring(1));
                    string2 = sb.toString();
                }
            } else if (index == R.styleable.BackEventCompatCompanion) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                attributeType2 = AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == R.styleable.ComponentActivity) {
                    attributeType = AttributeType.COLOR_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R.styleable.BackEventCompatSwipeEdge) {
                    attributeType = AttributeType.COLOR_DRAWABLE_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == R.styleable.r8lambda7aKmqYuIF_m7fi95T1aOJxSNE) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R.styleable.r8lambda2cjYUgBL_h3GYXosVpuLYmdKjEI) {
                    attributeType = AttributeType.FLOAT_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == R.styleable.Cancellable) {
                    attributeType = AttributeType.INT_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == R.styleable._init_lambda3) {
                    attributeType = AttributeType.STRING_TYPE;
                    string = typedArrayObtainStyledAttributes.getString(index);
                }
                Object obj = string;
                attributeType2 = attributeType;
                objValueOf = obj;
            }
        }
        if (string2 != null && objValueOf != null) {
            map.put(string2, new ConstraintAttribute(string2, attributeType2, objValueOf));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
