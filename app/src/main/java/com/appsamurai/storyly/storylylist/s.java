package com.appsamurai.storyly.storylylist;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import com.appsamurai.storyly.exoplayer2.common.MediaItem;
import com.appsamurai.storyly.exoplayer2.common.video.VideoSize;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.exoplayer2.core.source.MediaSource;
import com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DefaultDataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DefaultHttpDataSource;
import com.appsamurai.storyly.exoplayer2.hls.HlsMediaSource;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends FrameLayout {
    public VideoSize a;
    public com.appsamurai.storyly.data.m b;
    public final Lazy c;
    public final Lazy d;

    public final class a extends TextureView {
        public final /* synthetic */ s a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s sVar, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(sVar, "");
            Intrinsics.checkNotNullParameter(context, "");
            this.a = sVar;
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            Float f;
            Float f2;
            Float f3;
            setTranslationX(0.0f);
            setTranslationY(0.0f);
            try {
                if (this.a.getVideoSize$storyly_release() == null) {
                    super.onMeasure(i, i2);
                    return;
                }
                int iMin = Math.min(View.MeasureSpec.getSize(i), getMeasuredWidth());
                float f4 = iMin;
                float f5 = f4 / r1.width;
                float fMin = Math.min(View.MeasureSpec.getSize(i2), getMeasuredHeight());
                float f6 = fMin / r1.height;
                com.appsamurai.storyly.data.m focalData$storyly_release = this.a.getFocalData$storyly_release();
                float fFloatValue = (focalData$storyly_release == null || (f3 = focalData$storyly_release.c) == null) ? 1.0f : f3.floatValue();
                if (f5 <= f6) {
                    f5 = f6;
                }
                float f7 = f5 * fFloatValue;
                float f8 = r1.width * f7;
                float f9 = r1.height * f7;
                com.appsamurai.storyly.data.m focalData$storyly_release2 = this.a.getFocalData$storyly_release();
                float fFloatValue2 = 50.0f;
                float fFloatValue3 = (((focalData$storyly_release2 == null || (f2 = focalData$storyly_release2.a) == null) ? 50.0f : f2.floatValue()) * f8) / 100.0f;
                com.appsamurai.storyly.data.m focalData$storyly_release3 = this.a.getFocalData$storyly_release();
                if (focalData$storyly_release3 != null && (f = focalData$storyly_release3.b) != null) {
                    fFloatValue2 = f.floatValue();
                }
                float fMax = Math.max(Math.min((f4 / 2.0f) - fFloatValue3, 0.0f), f4 - f8);
                float fMax2 = Math.max(Math.min((fMin / 2.0f) - ((fFloatValue2 * f9) / 100.0f), 0.0f), fMin - f9);
                setTranslationX(fMax);
                setTranslationY(fMax2);
                setMeasuredDimension((int) f8, (int) f9);
            } catch (Exception unused) {
                super.onMeasure(i, i2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.c = LazyKt.lazy(new c(context));
        this.d = LazyKt.lazy(new b(context));
        a textureView = getTextureView();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 3;
        Unit unit = Unit.INSTANCE;
        addView(textureView, layoutParams);
    }

    private final a getTextureView() {
        return (a) this.d.getValue();
    }

    private final com.appsamurai.storyly.data.managers.cache.a getVideoCache() {
        return (com.appsamurai.storyly.data.managers.cache.a) this.c.getValue();
    }

    public final void a(ExoPlayer exoPlayer, String str) {
        if (str == null) {
            return;
        }
        setVisibility(0);
        StringBuilder sb = new StringBuilder("Storyly/4.15.0 (Linux;Android ");
        sb.append((Object) Build.VERSION.RELEASE);
        sb.append(") Player/2.18.1");
        String string = sb.toString();
        Context context = getContext();
        DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
        factory.setUserAgent(string);
        Unit unit = Unit.INSTANCE;
        DefaultDataSource.Factory factory2 = new DefaultDataSource.Factory(context, factory);
        Uri uri = Uri.parse(str);
        MediaItem mediaItemFromUri = MediaItem.fromUri(uri);
        Intrinsics.checkNotNullExpressionValue(mediaItemFromUri, "");
        String path = uri.getPath();
        MediaSource mediaSourceCreateMediaSource = (path == null || !StringsKt.endsWith$default(path, "m3u8", false, 2, (Object) null)) ? new ProgressiveMediaSource.Factory((DataSource.Factory) getVideoCache().c.getValue()).createMediaSource(mediaItemFromUri) : new HlsMediaSource.Factory(factory2).createMediaSource(mediaItemFromUri);
        Intrinsics.checkNotNullExpressionValue(mediaSourceCreateMediaSource, "");
        if (exoPlayer != null) {
            exoPlayer.setVolume(0.0f);
        }
        if (exoPlayer != null) {
            exoPlayer.setMediaSource(mediaSourceCreateMediaSource);
        }
        if (exoPlayer != null) {
            exoPlayer.prepare();
        }
        if (exoPlayer != null) {
            exoPlayer.setVideoTextureView(getTextureView());
        }
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    public final void a(VideoSize videoSize, com.appsamurai.storyly.data.m mVar) {
        this.a = videoSize;
        this.b = mVar;
        getTextureView().requestLayout();
    }

    public final void a() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            Fade fade = new Fade();
            fade.setDuration(400L);
            fade.addTarget(this);
            fade.addListener(new t(this));
            TransitionManager.ColorUtils(viewGroup, fade);
            setVisibility(8);
        }
        this.a = null;
        this.b = null;
    }

    public static final void a(s sVar) {
        sVar.removeView(sVar.getTextureView());
        a textureView = sVar.getTextureView();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 3;
        Unit unit = Unit.INSTANCE;
        sVar.addView(textureView, layoutParams);
    }

    public final void setVideoSize$storyly_release(VideoSize videoSize) {
        this.a = videoSize;
    }

    public final void setFocalData$storyly_release(com.appsamurai.storyly.data.m mVar) {
        this.b = mVar;
    }

    public static final class b extends Lambda implements Function0<a> {
        public final /* synthetic */ Context b;

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            a aVar = new a(s.this, this.b);
            aVar.setEnabled(false);
            return aVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.b = context;
        }
    }

    public static final class c extends Lambda implements Function0<com.appsamurai.storyly.data.managers.cache.a> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.cache.a invoke() {
            StringBuilder sb = new StringBuilder("Storyly/4.15.0 (Linux;Android ");
            sb.append((Object) Build.VERSION.RELEASE);
            sb.append(") Player/2.18.1");
            return new com.appsamurai.storyly.data.managers.cache.a(this.a, sb.toString());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final VideoSize getVideoSize$storyly_release() {
        return this.a;
    }

    public final com.appsamurai.storyly.data.m getFocalData$storyly_release() {
        return this.b;
    }
}
