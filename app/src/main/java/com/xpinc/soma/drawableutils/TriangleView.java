package com.xpinc.soma.drawableutils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR*\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001a"}, d2 = {"Lcom/xpinc/soma/drawableutils/TriangleView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "p0", "", "onDraw", "(Landroid/graphics/Canvas;)V", "FlutterError", "()V", "Landroid/graphics/Path;", "ColorUtilsCompanion", "Landroid/graphics/Path;", "Landroid/graphics/Paint;", "ColorUtils", "Landroid/graphics/Paint;", "", "value", "triangleBaseSize", "I", "getTriangleBaseSize", "()I", "setTriangleBaseSize", "(I)V", "triangleHeightSize", "getTriangleHeightSize", "setTriangleHeightSize", "triangleColor", "getTriangleColor", "setTriangleColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TriangleView extends View {
    private final Paint ColorUtils;
    private Path ColorUtilsCompanion;
    private int triangleBaseSize;
    private int triangleColor;
    private int triangleHeightSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriangleView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = new Path();
        this.ColorUtils = new Paint();
    }

    public final void setTriangleBaseSize(int i) {
        this.triangleBaseSize = i;
        FlutterError();
        invalidate();
    }

    public final void setTriangleHeightSize(int i) {
        this.triangleHeightSize = i;
        FlutterError();
        invalidate();
    }

    public final void setTriangleColor(int i) {
        this.triangleColor = i;
        this.ColorUtils.setColor(i);
        invalidate();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        p0.drawPath(this.ColorUtilsCompanion, this.ColorUtils);
    }

    private final void FlutterError() {
        Path path = new Path();
        this.ColorUtilsCompanion = path;
        float f = this.triangleBaseSize;
        float f2 = f / 2.0f;
        float f3 = this.triangleHeightSize;
        path.moveTo(f2, 0.0f);
        this.ColorUtilsCompanion.lineTo(0.0f, f3);
        this.ColorUtilsCompanion.lineTo(f, f3);
        this.ColorUtilsCompanion.lineTo(f2, 0.0f);
        this.ColorUtilsCompanion.close();
    }

    public final int getTriangleHeightSize() {
        return this.triangleHeightSize;
    }

    public final int getTriangleColor() {
        return this.triangleColor;
    }

    public final int getTriangleBaseSize() {
        return this.triangleBaseSize;
    }
}
