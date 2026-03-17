package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes5.dex */
public final class LruCache implements Cache {
    final android.util.LruCache<String, BitmapAndSize> ColorUtilsCompanion;

    public LruCache(Context context) {
        this(Utils.IsEnabledMessageCompanion(context));
    }

    private LruCache(int i) {
        this.ColorUtilsCompanion = new android.util.LruCache<String, BitmapAndSize>(i) { // from class: com.squareup.picasso.LruCache.1
            @Override // android.util.LruCache
            protected /* bridge */ /* synthetic */ int sizeOf(String str, BitmapAndSize bitmapAndSize) {
                return bitmapAndSize.FlutterError;
            }
        };
    }

    @Override // com.squareup.picasso.Cache
    public final Bitmap IsEnabledMessage(String str) {
        BitmapAndSize bitmapAndSize = this.ColorUtilsCompanion.get(str);
        if (bitmapAndSize != null) {
            return bitmapAndSize.ColorUtils;
        }
        return null;
    }

    @Override // com.squareup.picasso.Cache
    public final void IsEnabledMessage(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int iIsEnabledMessageCompanion = Utils.IsEnabledMessageCompanion(bitmap);
        if (iIsEnabledMessageCompanion > this.ColorUtilsCompanion.maxSize()) {
            this.ColorUtilsCompanion.remove(str);
        } else {
            this.ColorUtilsCompanion.put(str, new BitmapAndSize(bitmap, iIsEnabledMessageCompanion));
        }
    }

    @Override // com.squareup.picasso.Cache
    public final int FlutterError() {
        return this.ColorUtilsCompanion.size();
    }

    @Override // com.squareup.picasso.Cache
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.maxSize();
    }

    static final class BitmapAndSize {
        final Bitmap ColorUtils;
        final int FlutterError;

        BitmapAndSize(Bitmap bitmap, int i) {
            this.ColorUtils = bitmap;
            this.FlutterError = i;
        }
    }
}
