package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatTextViewAutoSizeHelper {
    private final Context Messages_gKt;
    private final Impl ToggleMessage;
    private final TextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    private TextPaint WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final RectF IsEnabledMessageCompanion = new RectF();
    private static ConcurrentHashMap<String, Method> IsEnabledMessage = new ConcurrentHashMap<>();
    private int ToggleMessageCompanion = 0;
    private boolean ArtificialStackFrames = false;
    private float FlutterError = -1.0f;
    private float ColorUtils = -1.0f;
    private float ColorUtilsCompanion = -1.0f;
    private int[] WakelockPlusApi = new int[0];
    private boolean WakelockPlusApiCompanion = false;

    static class Impl {
        void IsEnabledMessage(StaticLayout.Builder builder, TextView textView) {
        }

        Impl() {
        }

        boolean IsEnabledMessage(TextView textView) {
            return ((Boolean) AppCompatTextViewAutoSizeHelper.ColorUtils(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    static class Impl23 extends Impl {
        Impl23() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        void IsEnabledMessage(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) AppCompatTextViewAutoSizeHelper.ColorUtils(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    static class Impl29 extends Impl23 {
        Impl29() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        boolean IsEnabledMessage(TextView textView) {
            return textView.isHorizontallyScrollable();
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl23, androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        void IsEnabledMessage(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }
    }

    AppCompatTextViewAutoSizeHelper(TextView textView) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = textView;
        this.Messages_gKt = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.ToggleMessage = new Impl29();
        } else {
            this.ToggleMessage = new Impl23();
        }
    }

    void ColorUtilsCompanion(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.Messages_gKt.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatConnectionCallback, i, 0);
        TextView textView = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        ViewCompat.IsEnabledMessage(textView, textView.getContext(), R.styleable.MediaBrowserCompatConnectionCallback, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal)) {
            this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(R.styleable.MediaBrowserCompatCallbackHandler) ? typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatCallbackHandler, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.MediaBrowserCompatApi21Impl) ? typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatApi21Impl, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(R.styleable.AudioAttributesImplBaseParcelizer) ? typedArrayObtainStyledAttributes.getDimension(R.styleable.AudioAttributesImplBaseParcelizer, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MediaBrowserCompat) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaBrowserCompat, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            FlutterError(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            this.ToggleMessageCompanion = 0;
            return;
        }
        if (this.ToggleMessageCompanion == 1) {
            if (!this.WakelockPlusApiCompanion) {
                DisplayMetrics displayMetrics = this.Messages_gKt.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                FlutterError(dimension2, dimension3, dimension);
            }
            ToggleMessage();
        }
    }

    void ColorUtilsCompanion(int i) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            if (i == 0) {
                WakelockPlusApiCompanion();
                return;
            }
            if (i == 1) {
                DisplayMetrics displayMetrics = this.Messages_gKt.getResources().getDisplayMetrics();
                FlutterError(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                if (ToggleMessage()) {
                    FlutterError();
                    return;
                }
                return;
            }
            StringBuilder sb = new StringBuilder("Unknown auto-size text type: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    void IsEnabledMessageCompanion(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            DisplayMetrics displayMetrics = this.Messages_gKt.getResources().getDisplayMetrics();
            FlutterError(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (ToggleMessage()) {
                FlutterError();
            }
        }
    }

    void ColorUtils(int[] iArr, int i) throws IllegalArgumentException {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.Messages_gKt.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.WakelockPlusApi = FlutterError(iArrCopyOf);
                if (!ToggleMessageCompanion()) {
                    StringBuilder sb = new StringBuilder("None of the preset sizes is valid: ");
                    sb.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(sb.toString());
                }
            } else {
                this.WakelockPlusApiCompanion = false;
            }
            if (ToggleMessage()) {
                FlutterError();
            }
        }
    }

    int ColorUtilsCompanion() {
        return Math.round(this.FlutterError);
    }

    int IsEnabledMessage() {
        return Math.round(this.ColorUtils);
    }

    int IsEnabledMessageCompanion() {
        return Math.round(this.ColorUtilsCompanion);
    }

    private void FlutterError(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.WakelockPlusApi = FlutterError(iArr);
            ToggleMessageCompanion();
        }
    }

    private boolean ToggleMessageCompanion() {
        boolean z = this.WakelockPlusApi.length > 0;
        this.WakelockPlusApiCompanion = z;
        if (z) {
            this.ToggleMessageCompanion = 1;
            this.ColorUtils = r0[0];
            this.ColorUtilsCompanion = r0[r1 - 1];
            this.FlutterError = -1.0f;
        }
        return z;
    }

    private int[] FlutterError(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        return iArr2;
    }

    private void FlutterError(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            StringBuilder sb = new StringBuilder("Minimum auto-size text size (");
            sb.append(f);
            sb.append("px) is less or equal to (0px)");
            throw new IllegalArgumentException(sb.toString());
        }
        if (f2 <= f) {
            StringBuilder sb2 = new StringBuilder("Maximum auto-size text size (");
            sb2.append(f2);
            sb2.append("px) is less or equal to minimum auto-size text size (");
            sb2.append(f);
            sb2.append("px)");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (f3 <= 0.0f) {
            StringBuilder sb3 = new StringBuilder("The auto-size step granularity (");
            sb3.append(f3);
            sb3.append("px) is less or equal to (0px)");
            throw new IllegalArgumentException(sb3.toString());
        }
        this.ToggleMessageCompanion = 1;
        this.ColorUtils = f;
        this.ColorUtilsCompanion = f2;
        this.FlutterError = f3;
        this.WakelockPlusApiCompanion = false;
    }

    private boolean ToggleMessage() {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() && this.ToggleMessageCompanion == 1) {
            if (!this.WakelockPlusApiCompanion || this.WakelockPlusApi.length == 0) {
                int iFloor = ((int) Math.floor((this.ColorUtilsCompanion - this.ColorUtils) / this.FlutterError)) + 1;
                int[] iArr = new int[iFloor];
                for (int i = 0; i < iFloor; i++) {
                    iArr[i] = Math.round(this.ColorUtils + (i * this.FlutterError));
                }
                this.WakelockPlusApi = FlutterError(iArr);
            }
            this.ArtificialStackFrames = true;
        } else {
            this.ArtificialStackFrames = false;
        }
        return this.ArtificialStackFrames;
    }

    void FlutterError() {
        int measuredWidth;
        if (WakelockPlusApi()) {
            if (this.ArtificialStackFrames) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.getMeasuredHeight() <= 0 || this.WakelockPlusApiCompanionExternalSyntheticLambda0.getMeasuredWidth() <= 0) {
                    return;
                }
                if (this.ToggleMessage.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
                    measuredWidth = 1048576;
                } else {
                    measuredWidth = (this.WakelockPlusApiCompanionExternalSyntheticLambda0.getMeasuredWidth() - this.WakelockPlusApiCompanionExternalSyntheticLambda0.getTotalPaddingLeft()) - this.WakelockPlusApiCompanionExternalSyntheticLambda0.getTotalPaddingRight();
                }
                int height = (this.WakelockPlusApiCompanionExternalSyntheticLambda0.getHeight() - this.WakelockPlusApiCompanionExternalSyntheticLambda0.getCompoundPaddingBottom()) - this.WakelockPlusApiCompanionExternalSyntheticLambda0.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = IsEnabledMessageCompanion;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(rectF);
                    if (fIsEnabledMessageCompanion != this.WakelockPlusApiCompanionExternalSyntheticLambda0.getTextSize()) {
                        FlutterError(0, fIsEnabledMessageCompanion);
                    }
                }
            }
            this.ArtificialStackFrames = true;
        }
    }

    void FlutterError(int i, float f) {
        Resources resources;
        Context context = this.Messages_gKt;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        ColorUtils(TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    private void ColorUtils(float f) {
        if (f != this.WakelockPlusApiCompanionExternalSyntheticLambda0.getPaint().getTextSize()) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.getPaint().setTextSize(f);
            boolean zIsInLayout = this.WakelockPlusApiCompanionExternalSyntheticLambda0.isInLayout();
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.getLayout() != null) {
                this.ArtificialStackFrames = false;
                try {
                    Method methodIsEnabledMessage = IsEnabledMessage("nullLayouts");
                    if (methodIsEnabledMessage != null) {
                        methodIsEnabledMessage.invoke(this.WakelockPlusApiCompanionExternalSyntheticLambda0, new Object[0]);
                    }
                } catch (Exception unused) {
                }
                if (!zIsInLayout) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.requestLayout();
                } else {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.forceLayout();
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.invalidate();
            }
        }
    }

    private int IsEnabledMessageCompanion(RectF rectF) {
        int length = this.WakelockPlusApi.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i = 1;
        int i2 = length - 1;
        int i3 = 0;
        while (i <= i2) {
            int i4 = (i + i2) / 2;
            if (FlutterError(this.WakelockPlusApi[i4], rectF)) {
                int i5 = i4 + 1;
                i3 = i;
                i = i5;
            } else {
                i3 = i4 - 1;
                i2 = i3;
            }
        }
        return this.WakelockPlusApi[i3];
    }

    void IsEnabledMessage(int i) {
        TextPaint textPaint = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (textPaint == null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.set(this.WakelockPlusApiCompanionExternalSyntheticLambda0.getPaint());
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTextSize(i);
    }

    StaticLayout ColorUtilsCompanion(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        return Api23Impl.ColorUtils(charSequence, alignment, i, i2, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ToggleMessage);
    }

    private boolean FlutterError(int i, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getText();
        TransformationMethod transformationMethod = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.WakelockPlusApiCompanionExternalSyntheticLambda0)) != null) {
            text = transformation;
        }
        int maxLines = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getMaxLines();
        IsEnabledMessage(i);
        StaticLayout staticLayoutColorUtilsCompanion = ColorUtilsCompanion(text, (Layout.Alignment) ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutColorUtilsCompanion.getLineCount() <= maxLines && staticLayoutColorUtilsCompanion.getLineEnd(staticLayoutColorUtilsCompanion.getLineCount() - 1) == text.length())) && ((float) staticLayoutColorUtilsCompanion.getHeight()) <= rectF.bottom;
    }

    static <T> T ColorUtils(Object obj, String str, T t) {
        try {
            return (T) IsEnabledMessage(str).invoke(obj, new Object[0]);
        } catch (Exception unused) {
            return t;
        }
    }

    private static Method IsEnabledMessage(String str) {
        try {
            Method declaredMethod = IsEnabledMessage.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                IsEnabledMessage.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    boolean WakelockPlusApi() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1() && this.ToggleMessageCompanion != 0;
    }

    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return !(this.WakelockPlusApiCompanionExternalSyntheticLambda0 instanceof AppCompatEditText);
    }

    static final class Api23Impl {
        private Api23Impl() {
        }

        static StaticLayout ColorUtils(CharSequence charSequence, Layout.Alignment alignment, int i, int i2, TextView textView, TextPaint textPaint, Impl impl) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i2 == -1) {
                i2 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i2);
            try {
                impl.IsEnabledMessage(builderObtain, textView);
            } catch (ClassCastException unused) {
            }
            return builderObtain.build();
        }
    }

    int Messages_gKt() {
        return this.ToggleMessageCompanion;
    }

    int[] ColorUtils() {
        return this.WakelockPlusApi;
    }

    private void WakelockPlusApiCompanion() {
        this.ToggleMessageCompanion = 0;
        this.ColorUtils = -1.0f;
        this.ColorUtilsCompanion = -1.0f;
        this.FlutterError = -1.0f;
        this.WakelockPlusApi = new int[0];
        this.ArtificialStackFrames = false;
    }
}
