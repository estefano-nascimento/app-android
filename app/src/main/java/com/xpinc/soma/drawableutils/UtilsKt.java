package com.xpinc.soma.drawableutils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000\u001aM\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\r\u001a\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004\u001a&\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004\u001a$\u0010\u0012\u001a\u0004\u0018\u00010\u0001*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¨\u0006\u0017"}, d2 = {"getViewAsDrawable", "Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "width", "", "height", "createRectDrawable", "Landroid/graphics/drawable/GradientDrawable;", "cornerRadius", "", TtmlNode.ATTR_TTS_COLOR, "borderSize", "borderColor", "(Ljava/lang/Integer;Ljava/lang/Integer;FILjava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;", "createCircleDrawableWithMargin", ContentDisposition.Parameters.Size, "marginSize", "createCircleDrawable", "createTriangle", "Landroid/content/Context;", "triangleBaseSize", "triangleHeightSize", "triangleColor", "drawableUtils_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class UtilsKt {
    public static final Drawable ColorUtilsCompanion(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "");
        if (i == 0 || i2 == 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        view.draw(new Canvas(bitmapCreateBitmap));
        return new BitmapDrawable(view.getContext().getResources(), bitmapCreateBitmap);
    }

    public static /* synthetic */ GradientDrawable ColorUtilsCompanion(float f, int i, Integer num, Integer num2, int i2) {
        if ((i2 & 4) != 0) {
            f = 0.0f;
        }
        return IsEnabledMessageCompanion(null, null, f, i, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2);
    }

    public static final GradientDrawable IsEnabledMessageCompanion(Integer num, Integer num2, float f, int i, Integer num3, Integer num4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (num != null && num2 != null) {
            gradientDrawable.setSize(num.intValue(), num2.intValue());
        }
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(i);
        if (num4 != null && num3 != null) {
            gradientDrawable.setStroke(num3.intValue(), num4.intValue());
        }
        return gradientDrawable;
    }

    public static final GradientDrawable IsEnabledMessage(int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        int i4 = i + i2;
        gradientDrawable.setSize(i4, i4);
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(i3);
        gradientDrawable.setStroke(i2, 0);
        return gradientDrawable;
    }

    public static final GradientDrawable ColorUtilsCompanion(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setSize(i, i);
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(i2);
        gradientDrawable.setStroke(i3, i4);
        return gradientDrawable;
    }

    public static final Drawable ColorUtils(Context context, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "");
        TriangleView triangleView = new TriangleView(context);
        triangleView.setTriangleBaseSize(i);
        triangleView.setTriangleHeightSize(i2);
        triangleView.setTriangleColor(i3);
        return TriangleViewKt.IsEnabledMessage(triangleView);
    }
}
