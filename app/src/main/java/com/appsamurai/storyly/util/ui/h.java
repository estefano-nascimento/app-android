package com.appsamurai.storyly.util.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends BitmapTransformation {
    public static final byte[] d;
    public final com.appsamurai.storyly.data.m a;
    public final Paint b = new Paint(6);
    public final Lock c;

    static {
        Charset charset = BitmapTransformation.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(charset, "");
        byte[] bytes = "com.appsamurai.storyly.util.ui.FocalTransformation".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        d = bytes;
    }

    public h(com.appsamurai.storyly.data.m mVar) {
        this.a = mVar;
        this.c = new HashSet(CollectionsKt.mutableListOf("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079")).contains(Build.MODEL) ? new ReentrantLock() : new k();
    }

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        return (obj instanceof h) && Intrinsics.areEqual(((h) obj).a, this.a);
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        return -1510458026;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public final Bitmap transform(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        float width;
        Bitmap.Config config;
        Float f;
        Float f2;
        Float f3;
        Intrinsics.checkNotNullParameter(bitmapPool, "");
        Intrinsics.checkNotNullParameter(bitmap, "");
        float fFloatValue = 1.0f;
        if (bitmap.getHeight() == 0 && bitmap.getWidth() == 0) {
            width = 1.0f;
        } else {
            width = i / bitmap.getWidth();
            float height = i2 / bitmap.getHeight();
            if (width <= height) {
                width = height;
            }
        }
        com.appsamurai.storyly.data.m mVar = this.a;
        if (mVar != null && (f3 = mVar.c) != null) {
            fFloatValue = f3.floatValue();
        }
        float f4 = width * fFloatValue;
        float width2 = bitmap.getWidth();
        com.appsamurai.storyly.data.m mVar2 = this.a;
        float fFloatValue2 = 50.0f;
        float fFloatValue3 = (width2 * ((mVar2 == null || (f2 = mVar2.a) == null) ? 50.0f : f2.floatValue())) / 100.0f;
        float height2 = bitmap.getHeight();
        com.appsamurai.storyly.data.m mVar3 = this.a;
        if (mVar3 != null && (f = mVar3.b) != null) {
            fFloatValue2 = f.floatValue();
        }
        float f5 = (height2 * fFloatValue2) / 100.0f;
        float width3 = bitmap.getWidth();
        float height3 = bitmap.getHeight();
        float f6 = i;
        float f7 = i2;
        float fMax = Math.max(Math.min((f6 / 2.0f) - (fFloatValue3 * f4), 0.0f), f6 - (width3 * f4));
        float fMax2 = Math.max(Math.min((f7 / 2.0f) - (f5 * f4), 0.0f), f7 - (height3 * f4));
        Matrix matrix = new Matrix();
        matrix.setScale(f4, f4);
        matrix.postTranslate(fMax, fMax2);
        if (bitmap.getConfig() != null) {
            config = bitmap.getConfig();
            Intrinsics.checkNotNullExpressionValue(config, "");
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage(i, i2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapIsEnabledMessage, "");
        TransformationUtils.IsEnabledMessage(bitmap, bitmapIsEnabledMessage);
        this.c.lock();
        try {
            Canvas canvas = new Canvas(bitmapIsEnabledMessage);
            canvas.drawBitmap(bitmap, matrix, this.b);
            canvas.setBitmap(null);
            return bitmapIsEnabledMessage;
        } finally {
            this.c.unlock();
        }
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "");
        messageDigest.update(d);
    }
}
