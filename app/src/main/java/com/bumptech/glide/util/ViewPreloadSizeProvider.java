package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.ListPreloader;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.transition.Transition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class ViewPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T>, SizeReadyCallback {
    private SizeViewTarget ColorUtils;
    private int[] ColorUtilsCompanion;

    static final class SizeViewTarget extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtilsCompanion(Object obj, Transition<? super Object> transition) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void IsEnabledMessage(Drawable drawable) {
        }
    }

    @Override // com.bumptech.glide.ListPreloader.PreloadSizeProvider
    public final int[] IsEnabledMessageCompanion() {
        int[] iArr = this.ColorUtilsCompanion;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public final void ColorUtilsCompanion(int i, int i2) {
        this.ColorUtilsCompanion = new int[]{i, i2};
        this.ColorUtils = null;
    }
}
