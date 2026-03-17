package com.tencent.could.huiyansdk.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Region;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.cloud.turingmodule.R;
import com.tencent.could.aicamare.CameraHolder;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.turingcam.view.TuringPreviewDisplay;

/* JADX INFO: loaded from: classes10.dex */
public class CameraDateBotGatherView extends RelativeLayout implements com.tencent.could.huiyansdk.turing.a {
    public ImageView a;
    public TuringPreviewDisplay b;
    public int c;
    public int d;
    public int e;
    public Point f;
    public Path g;
    public CameraHolder h;
    public int i;
    public int j;
    public RenderScript k;
    public ScriptIntrinsicYuvToRGB l;
    public ScriptIntrinsicBlur m;
    public Type.Builder n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Type.Builder f238o;
    public Allocation p;
    public Allocation q;
    public Allocation r;
    public HandlerThread s;
    public volatile Handler t;

    public CameraDateBotGatherView(Context context) {
        this(context, null);
    }

    public final void a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(context.getResources().getLayout(R.layout.IsEnabledMessageCompanion), this);
        if (viewInflate == null) {
            e.a.a.a(2, "CameraDateBotGatherView", "create view is null!");
            return;
        }
        this.a = (ImageView) viewInflate.findViewById(R.id.IsEnabledMessage);
        this.b = (TuringPreviewDisplay) viewInflate.findViewById(R.id.ColorUtils);
        this.f = new Point();
        this.g = new Path();
        RenderScript renderScriptCreate = RenderScript.create(HuiYanBaseApi.a.a.a());
        this.k = renderScriptCreate;
        this.l = ScriptIntrinsicYuvToRGB.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        RenderScript renderScript = this.k;
        this.m = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
        HandlerThread handlerThread = new HandlerThread("blur-image");
        this.s = handlerThread;
        handlerThread.start();
        this.t = new Handler(this.s.getLooper());
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.d = size;
        Point point = this.f;
        int i3 = this.c >> 1;
        point.x = i3;
        int i4 = size >> 1;
        point.y = i4;
        if (i3 > i4) {
            i3 = i4;
        }
        this.e = i3;
        this.g.reset();
        Path path = this.g;
        Point point2 = this.f;
        path.addCircle(point2.x, point2.y, this.e, Path.Direction.CCW);
        this.e -= Math.round(getResources().getDisplayMetrics().density * 1.9f);
        setMeasuredDimension(this.c, this.d);
    }

    public class a implements Runnable {
        public final /* synthetic */ Bitmap a;

        public a(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                CameraDateBotGatherView.this.a.setImageBitmap(bitmap);
            }
        }
    }

    public CameraDateBotGatherView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.could.huiyansdk.turing.a
    public void b() {
        CameraHolder cameraHolder = this.h;
        if (cameraHolder != null) {
            cameraHolder.startPreview(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipPath(this.g);
        } else {
            canvas.clipPath(this.g, Region.Op.REPLACE);
        }
        super.dispatchDraw(canvas);
    }

    public CameraDateBotGatherView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.j = 0;
        a(context);
    }

    public void b(byte[] bArr) {
        try {
            if (this.j == 0 || this.i == 0) {
                Camera.Size previewSize = this.h.getCurrentCamera().getParameters().getPreviewSize();
                this.i = previewSize.width;
                this.j = previewSize.height;
            }
            final byte[] bArrA = a(bArr, this.i, this.j);
            this.t.post(new Runnable() { // from class: com.tencent.could.huiyansdk.view.CameraDateBotGatherView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(bArrA);
                }
            });
        } catch (Exception e) {
            e.getLocalizedMessage();
        }
    }

    @Override // com.tencent.could.huiyansdk.turing.a
    public void a() {
        CameraHolder cameraHolder = this.h;
        if (cameraHolder != null) {
            cameraHolder.closeCamera();
        }
        ScriptIntrinsicYuvToRGB scriptIntrinsicYuvToRGB = this.l;
        if (scriptIntrinsicYuvToRGB != null) {
            scriptIntrinsicYuvToRGB.destroy();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.m;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
        }
        if (this.t == null) {
            return;
        }
        this.t.removeCallbacksAndMessages(null);
        this.t = null;
        HandlerThread handlerThread = this.s;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.s.quitSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr) {
        Bitmap bitmapCreateBitmap;
        int i = this.i / 2;
        int i2 = this.j / 2;
        Bitmap bitmapCreateBitmap2 = null;
        try {
            if (this.n == null) {
                RenderScript renderScript = this.k;
                Type.Builder x2 = new Type.Builder(renderScript, Element.U8(renderScript)).setX(bArr.length);
                this.n = x2;
                this.p = Allocation.createTyped(this.k, x2.create(), 1);
                RenderScript renderScript2 = this.k;
                Type.Builder y = new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2)).setX(i).setY(i2);
                this.f238o = y;
                Allocation allocationCreateTyped = Allocation.createTyped(this.k, y.create(), 1);
                this.q = allocationCreateTyped;
                this.r = Allocation.createTyped(this.k, allocationCreateTyped.getType());
            }
            this.p.copyFrom(bArr);
            this.l.setInput(this.p);
            this.l.forEach(this.q);
            this.m.setRadius(7.5f);
            this.m.setInput(this.q);
            this.m.forEach(this.r);
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.r.copyTo(bitmapCreateBitmap);
        } catch (Exception | OutOfMemoryError e) {
            e.getLocalizedMessage();
            bitmapCreateBitmap = null;
        }
        synchronized (com.tencent.could.huiyansdk.view.a.class) {
        }
        if (bitmapCreateBitmap != null) {
            Matrix matrix = new Matrix();
            matrix.postRotate(90.0f);
            matrix.postScale(0.2f, -0.2f);
            try {
                bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                if (bitmapCreateBitmap2 != null) {
                    bitmapCreateBitmap.recycle();
                } else {
                    bitmapCreateBitmap2 = bitmapCreateBitmap;
                }
            } catch (OutOfMemoryError e2) {
                e2.getLocalizedMessage();
            }
        }
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.post(new a(bitmapCreateBitmap2));
        }
    }

    public byte[] a(byte[] bArr, int i, int i2) {
        int i3 = i / 2;
        int i4 = i2 / 2;
        synchronized (com.tencent.could.huiyansdk.view.a.class) {
        }
        byte[] bArr2 = new byte[((i3 * i4) * 3) / 2];
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6 += 2) {
            for (int i7 = 0; i7 < i; i7 += 2) {
                bArr2[i5] = bArr[(i6 * i) + i7];
                i5++;
            }
        }
        for (int i8 = 0; i8 < i4; i8 += 2) {
            for (int i9 = 0; i9 < i; i9 += 4) {
                int i10 = (i * i2) + (i8 * i);
                bArr2[i5] = bArr[i10 + i9];
                bArr2[i5 + 1] = bArr[i10 + i9 + 1];
                i5 += 2;
            }
        }
        return bArr2;
    }

    @Override // com.tencent.could.huiyansdk.turing.a
    public void setCameraHolder(CameraHolder cameraHolder) {
        this.h = cameraHolder;
    }

    public View getTuringPreviewView() {
        return this.b;
    }
}
