package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0001\u001a\u00020\u000f*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0001\u0010\u0010\u001a\u0017\u0010\u0004\u001a\u00020\u0011*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0004\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\t*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0014\u0010\u000b\u001a\u0017\u0010\u0015\u001a\u00020\t*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0015\u0010\u000b\u001a\u001f\u0010\n\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u0018\u001a\"\u0010\n\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u001a\u001a\"\u0010\n\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u001b\u001a!\u0010\n\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\n\u0010\u001d\u001a\"\u0010\u0004\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\u000fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u001a\u001a!\u0010\u0004\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b\u0004\u0010\u001f\u001a'\u0010\n\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u000e\u0010\u0016\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0000¢\u0006\u0004\b\n\u0010\"\u001a\"\u0010\u0001\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u001a\u001a\"\u0010\u0006\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\u0012H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u001a\u001a\u001f\u0010\u0001\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0001\u0010\u0018\u001a\u001f\u0010\u0004\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0004\u0010\u0018\u001a\"\u0010\r\u001a\u00020\u0017*\u00060\u0003j\u0002`\b2\u0006\u0010\u0016\u001a\u00020#H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u001a*\n\u0010\u0001\"\u00020\u00032\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Paint;", "ColorUtilsCompanion", "()Landroidx/compose/ui/graphics/Paint;", "Landroid/graphics/Paint;", "FlutterError", "()Landroid/graphics/Paint;", "ColorUtils", "(Landroid/graphics/Paint;)Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/ColorUtilsCompanion;", "", "IsEnabledMessageCompanion", "(Landroid/graphics/Paint;)F", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "(Landroid/graphics/Paint;)J", "Landroidx/compose/ui/graphics/FilterQuality;", "(Landroid/graphics/Paint;)I", "Landroidx/compose/ui/graphics/StrokeCap;", "Landroidx/compose/ui/graphics/StrokeJoin;", "Messages_gKt", "ToggleMessage", "ToggleMessageCompanion", "p0", "", "(Landroid/graphics/Paint;F)V", "Landroidx/compose/ui/graphics/BlendMode;", "(Landroid/graphics/Paint;I)V", "(Landroid/graphics/Paint;J)V", "Landroidx/compose/ui/graphics/ColorFilter;", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/PathEffect;", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/PathEffect;)V", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "(Landroid/graphics/Paint;Landroid/graphics/Shader;)V", "Landroidx/compose/ui/graphics/PaintingStyle;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidPaint_androidKt {
    public static final Paint ColorUtilsCompanion() {
        return new AndroidPaint();
    }

    public static final Paint ColorUtils(android.graphics.Paint paint) {
        return new AndroidPaint(paint);
    }

    public static final android.graphics.Paint FlutterError() {
        return new android.graphics.Paint(7);
    }

    public static final void IsEnabledMessageCompanion(android.graphics.Paint paint, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            WrapperVerificationHelperMethods wrapperVerificationHelperMethods = WrapperVerificationHelperMethods.INSTANCE;
            WrapperVerificationHelperMethods.ColorUtils(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AndroidBlendMode_androidKt.ColorUtilsCompanion(i)));
        }
    }

    public static final void IsEnabledMessageCompanion(android.graphics.Paint paint, ColorFilter colorFilter) {
        paint.setColorFilter(colorFilter != null ? AndroidColorFilter_androidKt.ColorUtils(colorFilter) : null);
    }

    public static final float IsEnabledMessageCompanion(android.graphics.Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final void IsEnabledMessageCompanion(android.graphics.Paint paint, float f) {
        paint.setAlpha((int) Math.rint(f * 255.0f));
    }

    public static final long IsEnabledMessage(android.graphics.Paint paint) {
        return ColorKt.FlutterError(paint.getColor());
    }

    public static final void IsEnabledMessageCompanion(android.graphics.Paint paint, long j) {
        paint.setColor(ColorKt.FlutterError(j));
    }

    public static final void IsEnabledMessage(android.graphics.Paint paint, int i) {
        PaintingStyle.Companion companion = PaintingStyle.INSTANCE;
        paint.setStyle(PaintingStyle.ColorUtils(i, PaintingStyle.Companion.ColorUtilsCompanion()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public static final float ToggleMessageCompanion(android.graphics.Paint paint) {
        return paint.getStrokeWidth();
    }

    public static final void FlutterError(android.graphics.Paint paint, float f) {
        paint.setStrokeWidth(f);
    }

    public static final int FlutterError(android.graphics.Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i = strokeCap == null ? -1 : WhenMappings.$EnumSwitchMapping$1[strokeCap.ordinal()];
        if (i == 1) {
            StrokeCap.Companion companion = StrokeCap.INSTANCE;
            return StrokeCap.Companion.IsEnabledMessageCompanion();
        }
        if (i == 2) {
            StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
            return StrokeCap.Companion.FlutterError();
        }
        if (i == 3) {
            StrokeCap.Companion companion3 = StrokeCap.INSTANCE;
            return StrokeCap.Companion.ColorUtils();
        }
        StrokeCap.Companion companion4 = StrokeCap.INSTANCE;
        return StrokeCap.Companion.IsEnabledMessageCompanion();
    }

    public static final void ColorUtilsCompanion(android.graphics.Paint paint, int i) {
        Paint.Cap cap;
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        if (StrokeCap.FlutterError(i, StrokeCap.Companion.ColorUtils())) {
            cap = Paint.Cap.SQUARE;
        } else {
            StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
            if (StrokeCap.FlutterError(i, StrokeCap.Companion.FlutterError())) {
                cap = Paint.Cap.ROUND;
            } else {
                StrokeCap.Companion companion3 = StrokeCap.INSTANCE;
                StrokeCap.FlutterError(i, StrokeCap.Companion.IsEnabledMessageCompanion());
                cap = Paint.Cap.BUTT;
            }
        }
        paint.setStrokeCap(cap);
    }

    public static final int Messages_gKt(android.graphics.Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i = strokeJoin == null ? -1 : WhenMappings.$EnumSwitchMapping$2[strokeJoin.ordinal()];
        if (i == 1) {
            StrokeJoin.Companion companion = StrokeJoin.INSTANCE;
            return StrokeJoin.Companion.IsEnabledMessage();
        }
        if (i == 2) {
            StrokeJoin.Companion companion2 = StrokeJoin.INSTANCE;
            return StrokeJoin.Companion.FlutterError();
        }
        if (i == 3) {
            StrokeJoin.Companion companion3 = StrokeJoin.INSTANCE;
            return StrokeJoin.Companion.ColorUtilsCompanion();
        }
        StrokeJoin.Companion companion4 = StrokeJoin.INSTANCE;
        return StrokeJoin.Companion.IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(android.graphics.Paint r1, int r2) {
        /*
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.INSTANCE
            int r0 = androidx.compose.ui.graphics.StrokeJoin.Companion.IsEnabledMessage()
            boolean r0 = androidx.compose.ui.graphics.StrokeJoin.ColorUtils(r2, r0)
            if (r0 != 0) goto L2a
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.INSTANCE
            int r0 = androidx.compose.ui.graphics.StrokeJoin.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.graphics.StrokeJoin.ColorUtils(r2, r0)
            if (r0 == 0) goto L1b
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.BEVEL
            goto L2c
        L1b:
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.INSTANCE
            int r0 = androidx.compose.ui.graphics.StrokeJoin.Companion.ColorUtilsCompanion()
            boolean r2 = androidx.compose.ui.graphics.StrokeJoin.ColorUtils(r2, r0)
            if (r2 == 0) goto L2a
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.ROUND
            goto L2c
        L2a:
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
        L2c:
            r1.setStrokeJoin(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.AndroidPaint_androidKt.ColorUtils(android.graphics.Paint, int):void");
    }

    public static final float ToggleMessage(android.graphics.Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final void ColorUtilsCompanion(android.graphics.Paint paint, float f) {
        paint.setStrokeMiter(f);
    }

    public static final int ColorUtilsCompanion(android.graphics.Paint paint) {
        if (!paint.isFilterBitmap()) {
            FilterQuality.Companion companion = FilterQuality.INSTANCE;
            return FilterQuality.Companion.ColorUtilsCompanion();
        }
        FilterQuality.Companion companion2 = FilterQuality.INSTANCE;
        return FilterQuality.Companion.FlutterError();
    }

    public static final void FlutterError(android.graphics.Paint paint, int i) {
        FilterQuality.Companion companion = FilterQuality.INSTANCE;
        paint.setFilterBitmap(!FilterQuality.FlutterError(i, FilterQuality.Companion.ColorUtilsCompanion()));
    }

    public static final void IsEnabledMessageCompanion(android.graphics.Paint paint, Shader shader) {
        paint.setShader(shader);
    }

    public static final void FlutterError(android.graphics.Paint paint, PathEffect pathEffect) {
        AndroidPathEffect androidPathEffect = (AndroidPathEffect) pathEffect;
        paint.setPathEffect(androidPathEffect != null ? androidPathEffect.getColorUtils() : null);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }
}
