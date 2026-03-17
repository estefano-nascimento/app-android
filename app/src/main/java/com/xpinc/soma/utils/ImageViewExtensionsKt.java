package com.xpinc.soma.utils;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import androidx.core.widget.ImageViewCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/widget/ImageView;", "", "p0", "", "IsEnabledMessage", "(Landroid/widget/ImageView;I)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ImageViewExtensionsKt {
    public static final void IsEnabledMessage(ImageView imageView, int i) {
        Intrinsics.checkNotNullParameter(imageView, "");
        ImageViewCompat.IsEnabledMessage(imageView, ColorStateList.valueOf(i));
    }
}
