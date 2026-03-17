package com.facetec.sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.facetec.sdk.gj;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
class di extends FrameLayout {
    int[] a;
    private ImageView b;
    int c;
    private ImageView d;
    boolean e;
    private boolean g;
    private Handler h;
    private RoundedBitmapDrawable[] i;

    public di(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i = 0;
        this.i = new RoundedBitmapDrawable[0];
        this.a = new int[0];
        this.c = 0;
        this.e = true;
        if (((int[]) dm.b(gj.AnonymousClass19.a(), -230834020, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 230834030)).length == 0) {
            return;
        }
        this.h = new Handler(Looper.getMainLooper());
        this.d = new ImageView(context);
        this.b = new ImageView(context);
        this.d.setAlpha(1.0f);
        this.b.setAlpha(0.0f);
        this.d.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.d.setAdjustViewBounds(true);
        this.b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.b.setAdjustViewBounds(true);
        this.g = true;
        addView(this.d);
        addView(this.b);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ay.d((int) (dm.z() * dm.b())));
        gradientDrawable.setStroke((int) ay.d(Math.max(dm.k() == 0 ? 0 : 1, (int) (dm.k() * dm.b()))), dm.r(context));
        gradientDrawable.setColor(0);
        setBackground(gradientDrawable);
        setClipToOutline(true);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        if (FaceTecSDK.a.g.enableRetryScreenSlideshowShuffle) {
            int[] iArr = (int[]) dm.b(gj.AnonymousClass19.a(), -230834020, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 230834030);
            Random random = new Random();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                int iNextInt = random.nextInt(iArr.length);
                int i3 = iArr[iNextInt];
                iArr[iNextInt] = iArr[i2];
                iArr[i2] = i3;
            }
            this.a = iArr;
        } else {
            this.a = (int[]) dm.b(gj.AnonymousClass19.a(), -230834020, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 230834030);
        }
        Resources resources = getResources();
        this.i = new RoundedBitmapDrawable[this.a.length];
        while (true) {
            int[] iArr2 = this.a;
            if (i < iArr2.length) {
                this.i[i] = RoundedBitmapDrawableFactory.ColorUtilsCompanion(resources, BitmapFactory.decodeResource(resources, iArr2[i]));
                i++;
            } else {
                this.d.setImageDrawable(this.i[this.c]);
                return;
            }
        }
    }

    final void e() {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.h = null;
        }
    }

    private int d() {
        int i = this.c;
        if (i == this.i.length - 1) {
            return 0;
        }
        return i + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void i() {
        int iD = d();
        this.c = iD;
        RoundedBitmapDrawable roundedBitmapDrawable = this.i[iD];
        if (this.g) {
            this.b.setImageDrawable(roundedBitmapDrawable);
        } else {
            this.d.setImageDrawable(roundedBitmapDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void a() {
        Handler handler;
        if (!this.e) {
            if (this.g) {
                this.b.animate().alpha(1.0f).setDuration(800L).setListener(null).start();
                this.d.animate().alpha(0.0f).setDuration(800L).setListener(null).start();
            } else {
                this.b.animate().alpha(0.0f).setDuration(800L).setListener(null).start();
                this.d.animate().alpha(1.0f).setDuration(800L).setListener(null).start();
            }
            this.g = !this.g;
            Handler handler2 = this.h;
            if (handler2 != null) {
                handler2.postDelayed(new Runnable() { // from class: com.facetec.sdk.di$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.i();
                    }
                }, 800L);
            }
        }
        int i = FaceTecSDK.a.g.retryScreenSlideshowInterval;
        if (this.e) {
            i /= 2;
            this.e = false;
        }
        int iMax = Math.max(500, i);
        if (this.a.length <= 1 || (handler = this.h) == null) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.facetec.sdk.di$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        }, iMax);
    }
}
