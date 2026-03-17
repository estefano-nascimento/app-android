package com.xpinc.soma.utils;

import android.content.res.TypedArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/content/res/TypedArray;", "", "p0", "IsEnabledMessage", "(Landroid/content/res/TypedArray;I)I", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "(Landroid/content/res/TypedArray;I)F", "p1", "ColorUtils", "(Landroid/content/res/TypedArray;II)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AttrExtensionKt {
    public static final int IsEnabledMessage(TypedArray typedArray, int i) {
        Intrinsics.checkNotNullParameter(typedArray, "");
        return typedArray.getColor(i, 0);
    }

    public static final int ColorUtilsCompanion(TypedArray typedArray, int i) {
        Intrinsics.checkNotNullParameter(typedArray, "");
        return typedArray.getDimensionPixelSize(i, 0);
    }

    public static final float IsEnabledMessageCompanion(TypedArray typedArray, int i) {
        Intrinsics.checkNotNullParameter(typedArray, "");
        return typedArray.getDimension(i, 0.0f);
    }

    public static final int ColorUtils(TypedArray typedArray, int i, int i2) {
        Intrinsics.checkNotNullParameter(typedArray, "");
        return typedArray.getInt(i, i2);
    }
}
