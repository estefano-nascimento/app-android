package com.bumptech.glide.load.resource;

import android.content.Context;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class UnitTransformation<T> implements Transformation<T> {
    private static final Transformation<?> ColorUtilsCompanion = new UnitTransformation();

    @Override // com.bumptech.glide.load.Transformation
    public final Resource<T> transform(Context context, Resource<T> resource, int i, int i2) {
        return resource;
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    public static <T> UnitTransformation<T> IsEnabledMessage() {
        return (UnitTransformation) ColorUtilsCompanion;
    }

    private UnitTransformation() {
    }
}
