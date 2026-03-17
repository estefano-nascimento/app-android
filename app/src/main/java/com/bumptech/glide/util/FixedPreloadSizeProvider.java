package com.bumptech.glide.util;

import com.bumptech.glide.ListPreloader;

/* JADX INFO: loaded from: classes9.dex */
public class FixedPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T> {
    private final int[] IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.ListPreloader.PreloadSizeProvider
    public final int[] IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
