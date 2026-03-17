package br.com.xpinc.mobile.soma.list.util.transform;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.squareup.picasso.Transformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/util/transform/CircleTransform;", "Lcom/squareup/picasso/Transformation;", "<init>", "()V", "Landroid/graphics/Bitmap;", "p0", "ColorUtils", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "ColorUtilsCompanion", "()Ljava/lang/String;", "", "FlutterError", "I", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CircleTransform implements Transformation {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    @Override // com.squareup.picasso.Transformation
    public final Bitmap ColorUtils(Bitmap p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iMin = Math.min(p0.getWidth(), p0.getHeight());
        this.IsEnabledMessage = (p0.getWidth() - iMin) / 2;
        int height = (p0.getHeight() - iMin) / 2;
        this.FlutterError = height;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(p0, this.IsEnabledMessage, height, iMin, iMin);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        if (bitmapCreateBitmap != p0) {
            int i2 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            p0.recycle();
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f = iMin / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        bitmapCreateBitmap.recycle();
        int i4 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bitmapCreateBitmap2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.squareup.picasso.Transformation
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = this.IsEnabledMessage;
        int i3 = this.FlutterError;
        StringBuilder sb = new StringBuilder("circle(x=");
        sb.append(i2);
        sb.append(",y=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        throw null;
    }
}
