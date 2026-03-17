package com.bumptech.glide.request;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

/* JADX INFO: loaded from: classes4.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {
    public static RequestOptions IsEnabledMessageCompanion(DiskCacheStrategy diskCacheStrategy) {
        return new RequestOptions().ColorUtils(diskCacheStrategy);
    }

    public static RequestOptions FlutterError(Key key) {
        return new RequestOptions().ColorUtilsCompanion(key);
    }

    public static RequestOptions IsEnabledMessageCompanion(Transformation<Bitmap> transformation) {
        return new RequestOptions().ColorUtils(transformation);
    }

    public static RequestOptions IsEnabledMessage(Class<?> cls) {
        return new RequestOptions().FlutterError(cls);
    }
}
