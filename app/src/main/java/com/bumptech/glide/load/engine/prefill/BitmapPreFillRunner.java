package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import java.security.MessageDigest;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
final class BitmapPreFillRunner implements Runnable {
    private final Clock ColorUtilsCompanion;
    private final BitmapPool FlutterError;
    private long IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private final MemoryCache ToggleMessage;
    private final Set<PreFillType> ToggleMessageCompanion;
    private final Handler WakelockPlusApi;
    private final PreFillQueue WakelockPlusApiCompanion;
    private static final Clock IsEnabledMessage = new Clock();
    static final long ColorUtils = TimeUnit.SECONDS.toMillis(1);

    static final class UniqueKey implements Key {
        UniqueKey() {
        }

        @Override // com.bumptech.glide.load.Key
        public final void updateDiskCacheKey(MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    static class Clock {
        Clock() {
        }

        static long IsEnabledMessage() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapCreateBitmap;
        long jIsEnabledMessage = Clock.IsEnabledMessage();
        while (this.WakelockPlusApiCompanion.FlutterError != 0 && Clock.IsEnabledMessage() - jIsEnabledMessage < 32) {
            PreFillQueue preFillQueue = this.WakelockPlusApiCompanion;
            PreFillType preFillType = preFillQueue.IsEnabledMessage.get(preFillQueue.ColorUtils);
            Integer num = preFillQueue.IsEnabledMessageCompanion.get(preFillType);
            if (num.intValue() == 1) {
                preFillQueue.IsEnabledMessageCompanion.remove(preFillType);
                preFillQueue.IsEnabledMessage.remove(preFillQueue.ColorUtils);
            } else {
                preFillQueue.IsEnabledMessageCompanion.put(preFillType, Integer.valueOf(num.intValue() - 1));
            }
            preFillQueue.FlutterError--;
            preFillQueue.ColorUtils = preFillQueue.IsEnabledMessage.isEmpty() ? 0 : (preFillQueue.ColorUtils + 1) % preFillQueue.IsEnabledMessage.size();
            if (!this.ToggleMessageCompanion.contains(preFillType)) {
                this.ToggleMessageCompanion.add(preFillType);
                bitmapCreateBitmap = this.FlutterError.ColorUtils(preFillType.ColorUtilsCompanion, preFillType.FlutterError, preFillType.IsEnabledMessage);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(preFillType.ColorUtilsCompanion, preFillType.FlutterError, preFillType.IsEnabledMessage);
            }
            if (this.ToggleMessage.getMaxSize() - this.ToggleMessage.getCurrentSize() >= Util.IsEnabledMessage(bitmapCreateBitmap)) {
                this.ToggleMessage.IsEnabledMessage(new UniqueKey(), BitmapResource.IsEnabledMessage(bitmapCreateBitmap, this.FlutterError));
            } else {
                this.FlutterError.FlutterError(bitmapCreateBitmap);
            }
            if (Log.isLoggable("PreFillRunner", 3)) {
                int i = preFillType.ColorUtilsCompanion;
                int i2 = preFillType.FlutterError;
                Bitmap.Config config = preFillType.IsEnabledMessage;
            }
        }
        if (this.Messages_gKt || this.WakelockPlusApiCompanion.FlutterError == 0) {
            return;
        }
        Handler handler = this.WakelockPlusApi;
        long j = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = Math.min(4 * j, ColorUtils);
        handler.postDelayed(this, j);
    }
}
