package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
public class PatternPathMotion extends PathMotion {
    private final Matrix ColorUtilsCompanion;
    private final Path FlutterError;
    private Path IsEnabledMessage;

    public PatternPathMotion() {
        Path path = new Path();
        this.FlutterError = path;
        this.ColorUtilsCompanion = new Matrix();
        path.lineTo(1.0f, 0.0f);
        this.IsEnabledMessage = path;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.FlutterError = new Path();
        this.ColorUtilsCompanion = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.IsEnabledMessageCompanion);
        try {
            String strFlutterError = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (strFlutterError == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            ColorUtilsCompanion(PathParser.FlutterError(strFlutterError));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.FlutterError = new Path();
        this.ColorUtilsCompanion = new Matrix();
        ColorUtilsCompanion(path);
    }

    private void ColorUtilsCompanion(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f = fArr[0];
        float f2 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f3 = fArr[0];
        float f4 = fArr[1];
        if (f3 == f && f4 == f2) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.ColorUtilsCompanion.setTranslate(-f3, -f4);
        float f5 = f2 - f4;
        float fSqrt = 1.0f / ((float) Math.sqrt((r2 * r2) + (f5 * f5)));
        this.ColorUtilsCompanion.postScale(fSqrt, fSqrt);
        this.ColorUtilsCompanion.postRotate((float) Math.toDegrees(-Math.atan2(f5, f - f3)));
        path.transform(this.ColorUtilsCompanion, this.FlutterError);
        this.IsEnabledMessage = path;
    }

    @Override // androidx.transition.PathMotion
    public Path getPath(float f, float f2, float f3, float f4) {
        float f5 = f4 - f2;
        float fSqrt = (float) Math.sqrt((r6 * r6) + (f5 * f5));
        double dAtan2 = Math.atan2(f5, f3 - f);
        this.ColorUtilsCompanion.setScale(fSqrt, fSqrt);
        this.ColorUtilsCompanion.postRotate((float) Math.toDegrees(dAtan2));
        this.ColorUtilsCompanion.postTranslate(f, f2);
        Path path = new Path();
        this.FlutterError.transform(this.ColorUtilsCompanion, path);
        return path;
    }
}
