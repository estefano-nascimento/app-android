package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class LruBitmapPool implements BitmapPool {
    private static final Bitmap.Config ColorUtilsCompanion = Bitmap.Config.ARGB_8888;
    private final BitmapTracker ArtificialStackFrames;
    private int ColorUtils;
    private int FlutterError;
    private long IsEnabledMessage;
    private final Set<Bitmap.Config> IsEnabledMessageCompanion;
    private final LruPoolStrategy Messages_gKt;
    private int ToggleMessage;
    private int ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final long WakelockPlusApiCompanion;

    interface BitmapTracker {
        void FlutterError(Bitmap bitmap);

        void IsEnabledMessageCompanion(Bitmap bitmap);
    }

    private LruBitmapPool(long j, LruPoolStrategy lruPoolStrategy, Set<Bitmap.Config> set) {
        this.WakelockPlusApiCompanion = j;
        this.WakelockPlusApi = j;
        this.Messages_gKt = lruPoolStrategy;
        this.IsEnabledMessageCompanion = set;
        this.ArtificialStackFrames = new NullBitmapTracker();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public final void FlutterError(Bitmap bitmap) {
        synchronized (this) {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.Messages_gKt.IsEnabledMessage(bitmap) <= this.WakelockPlusApi && this.IsEnabledMessageCompanion.contains(bitmap.getConfig())) {
                int iIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(bitmap);
                this.Messages_gKt.ColorUtils(bitmap);
                this.ArtificialStackFrames.FlutterError(bitmap);
                this.ToggleMessage++;
                this.IsEnabledMessage += (long) iIsEnabledMessage;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.Messages_gKt.FlutterError(bitmap);
                }
                ColorUtils(this.WakelockPlusApi);
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.Messages_gKt.FlutterError(bitmap);
                bitmap.isMutable();
                this.IsEnabledMessageCompanion.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public final Bitmap IsEnabledMessage(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapColorUtilsCompanion = ColorUtilsCompanion(i, i2, config);
        if (bitmapColorUtilsCompanion != null) {
            bitmapColorUtilsCompanion.eraseColor(0);
            return bitmapColorUtilsCompanion;
        }
        if (config == null) {
            config = ColorUtilsCompanion;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public final Bitmap ColorUtils(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapColorUtilsCompanion = ColorUtilsCompanion(i, i2, config);
        if (bitmapColorUtilsCompanion != null) {
            return bitmapColorUtilsCompanion;
        }
        if (config == null) {
            config = ColorUtilsCompanion;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    private Bitmap ColorUtilsCompanion(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapIsEnabledMessageCompanion;
        synchronized (this) {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                StringBuilder sb = new StringBuilder("Cannot create a mutable Bitmap with config: ");
                sb.append(config);
                sb.append(". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
                throw new IllegalArgumentException(sb.toString());
            }
            bitmapIsEnabledMessageCompanion = this.Messages_gKt.IsEnabledMessageCompanion(i, i2, config != null ? config : ColorUtilsCompanion);
            if (bitmapIsEnabledMessageCompanion == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.Messages_gKt.FlutterError(i, i2, config);
                }
                this.ToggleMessageCompanion++;
            } else {
                this.ColorUtils++;
                this.IsEnabledMessage -= (long) this.Messages_gKt.IsEnabledMessage(bitmapIsEnabledMessageCompanion);
                this.ArtificialStackFrames.IsEnabledMessageCompanion(bitmapIsEnabledMessageCompanion);
                bitmapIsEnabledMessageCompanion.setHasAlpha(true);
                bitmapIsEnabledMessageCompanion.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.Messages_gKt.FlutterError(i, i2, config);
            }
        }
        return bitmapIsEnabledMessageCompanion;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public final void ColorUtilsCompanion() {
        ColorUtils(0L);
    }

    private void ColorUtils(long j) {
        synchronized (this) {
            while (this.IsEnabledMessage > j) {
                Bitmap bitmapColorUtils = this.Messages_gKt.ColorUtils();
                if (bitmapColorUtils == null) {
                    this.IsEnabledMessage = 0L;
                    return;
                }
                this.ArtificialStackFrames.IsEnabledMessageCompanion(bitmapColorUtils);
                this.IsEnabledMessage -= (long) this.Messages_gKt.IsEnabledMessage(bitmapColorUtils);
                this.FlutterError++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.Messages_gKt.FlutterError(bitmapColorUtils);
                }
                bitmapColorUtils.recycle();
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class ThrowingBitmapTracker implements BitmapTracker {
        private final Set<Bitmap> IsEnabledMessage = Collections.synchronizedSet(new HashSet());

        private ThrowingBitmapTracker() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public final void FlutterError(Bitmap bitmap) {
            if (this.IsEnabledMessage.contains(bitmap)) {
                StringBuilder sb = new StringBuilder("Can't add already added bitmap: ");
                sb.append(bitmap);
                sb.append(" [");
                sb.append(bitmap.getWidth());
                sb.append("x");
                sb.append(bitmap.getHeight());
                sb.append("]");
                throw new IllegalStateException(sb.toString());
            }
            this.IsEnabledMessage.add(bitmap);
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public final void IsEnabledMessageCompanion(Bitmap bitmap) {
            if (!this.IsEnabledMessage.contains(bitmap)) {
                throw new IllegalStateException("Cannot remove bitmap not in tracker");
            }
            this.IsEnabledMessage.remove(bitmap);
        }
    }

    static final class NullBitmapTracker implements BitmapTracker {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public final void FlutterError(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public final void IsEnabledMessageCompanion(Bitmap bitmap) {
        }

        NullBitmapTracker() {
        }
    }

    public LruBitmapPool(long j) {
        SizeConfigStrategy sizeConfigStrategy = new SizeConfigStrategy();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        this(j, sizeConfigStrategy, Collections.unmodifiableSet(hashSet));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public final void IsEnabledMessageCompanion(int i) {
        if (i >= 40 || i >= 20) {
            ColorUtils(0L);
        } else if (i >= 20 || i == 15) {
            ColorUtils(this.WakelockPlusApi / 2);
        }
    }
}
