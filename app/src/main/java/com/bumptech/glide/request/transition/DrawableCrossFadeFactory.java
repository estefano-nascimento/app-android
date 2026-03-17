package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes4.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {
    private final int ColorUtils;
    private final boolean ColorUtilsCompanion;
    private DrawableCrossFadeTransition FlutterError;

    protected DrawableCrossFadeFactory(int i, boolean z) {
        this.ColorUtils = i;
        this.ColorUtilsCompanion = z;
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public final Transition<Drawable> FlutterError(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return NoTransition.ColorUtilsCompanion();
        }
        if (this.FlutterError == null) {
            this.FlutterError = new DrawableCrossFadeTransition(this.ColorUtils, this.ColorUtilsCompanion);
        }
        return this.FlutterError;
    }

    public static class Builder {
        private final int ColorUtilsCompanion;
        private boolean IsEnabledMessageCompanion;

        public Builder() {
            this(300);
        }

        public Builder(int i) {
            this.ColorUtilsCompanion = i;
        }

        public final DrawableCrossFadeFactory ColorUtils() {
            return new DrawableCrossFadeFactory(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
        }
    }
}
