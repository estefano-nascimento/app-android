package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GifFrameLoader {
    DelayTarget ArtificialStackFrames;
    final List<FrameCallback> ColorUtils;
    final BitmapPool ColorUtilsCompanion;
    private RequestBuilder<Bitmap> CoroutineDebuggingKt;
    public Bitmap FlutterError;
    private Transformation<Bitmap> ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    int IsEnabledMessage;
    DelayTarget IsEnabledMessageCompanion;
    public final GifDecoder Messages_gKt;
    DelayTarget ToggleMessage;
    boolean ToggleMessageCompanion;
    boolean WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    final RequestManager WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Handler WakelockPlusApiCompanioncodec2;
    private OnEveryFrameListener _BOUNDARY;

    public interface FrameCallback {
        void IsEnabledMessageCompanion();
    }

    interface OnEveryFrameListener {
    }

    private GifFrameLoader(BitmapPool bitmapPool, RequestManager requestManager, GifDecoder gifDecoder, RequestBuilder<Bitmap> requestBuilder, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.ColorUtils = new ArrayList();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = requestManager;
        Handler handler = new Handler(Looper.getMainLooper(), new FrameLoaderCallback());
        this.ColorUtilsCompanion = bitmapPool;
        this.WakelockPlusApiCompanioncodec2 = handler;
        this.CoroutineDebuggingKt = requestBuilder;
        this.Messages_gKt = gifDecoder;
        ColorUtilsCompanion(transformation, bitmap);
    }

    final void ColorUtilsCompanion(Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.ICustomTabsCallback = (Transformation) Preconditions.IsEnabledMessage(transformation);
        this.FlutterError = (Bitmap) Preconditions.IsEnabledMessage(bitmap);
        this.CoroutineDebuggingKt = this.CoroutineDebuggingKt.IsEnabledMessageCompanion(new RequestOptions().IsEnabledMessageCompanion(transformation, true));
        this.IsEnabledMessage = Util.IsEnabledMessage(bitmap);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = bitmap.getWidth();
        this.WakelockPlusApiCompanion = bitmap.getHeight();
    }

    final void ColorUtils() {
        if (!this.ToggleMessageCompanion || this.WakelockPlusApiCodec) {
            return;
        }
        if (this.ICustomTabsCallbackDefault) {
            Preconditions.ColorUtilsCompanion(this.ArtificialStackFrames == null, "Pending target must be null when starting from the first frame");
            this.Messages_gKt.ToggleMessageCompanion();
            this.ICustomTabsCallbackDefault = false;
        }
        DelayTarget delayTarget = this.ArtificialStackFrames;
        if (delayTarget != null) {
            this.ArtificialStackFrames = null;
            IsEnabledMessageCompanion(delayTarget);
            return;
        }
        this.WakelockPlusApiCodec = true;
        int iWakelockPlusApi = this.Messages_gKt.WakelockPlusApi();
        this.Messages_gKt.ColorUtilsCompanion();
        this.ToggleMessage = new DelayTarget(this.WakelockPlusApiCompanioncodec2, this.Messages_gKt.ColorUtils(), SystemClock.uptimeMillis() + ((long) iWakelockPlusApi));
        RequestBuilder<Bitmap> requestBuilderIsEnabledMessageCompanion = this.CoroutineDebuggingKt.IsEnabledMessageCompanion(RequestOptions.FlutterError(new ObjectKey(Double.valueOf(Math.random()))));
        requestBuilderIsEnabledMessageCompanion.ColorUtilsCompanion = this.Messages_gKt;
        requestBuilderIsEnabledMessageCompanion.ColorUtils = true;
        requestBuilderIsEnabledMessageCompanion.ColorUtilsCompanion(this.ToggleMessage, null, requestBuilderIsEnabledMessageCompanion, Executors.FlutterError());
    }

    final void IsEnabledMessageCompanion(DelayTarget delayTarget) {
        this.WakelockPlusApiCodec = false;
        if (this.WakelockPlusApi) {
            this.WakelockPlusApiCompanioncodec2.obtainMessage(2, delayTarget).sendToTarget();
            return;
        }
        if (!this.ToggleMessageCompanion) {
            this.ArtificialStackFrames = delayTarget;
            return;
        }
        if (delayTarget.IsEnabledMessageCompanion != null) {
            Bitmap bitmap = this.FlutterError;
            if (bitmap != null) {
                this.ColorUtilsCompanion.FlutterError(bitmap);
                this.FlutterError = null;
            }
            DelayTarget delayTarget2 = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = delayTarget;
            for (int size = this.ColorUtils.size() - 1; size >= 0; size--) {
                this.ColorUtils.get(size).IsEnabledMessageCompanion();
            }
            if (delayTarget2 != null) {
                this.WakelockPlusApiCompanioncodec2.obtainMessage(2, delayTarget2).sendToTarget();
            }
        }
        ColorUtils();
    }

    class FrameLoaderCallback implements Handler.Callback {
        FrameLoaderCallback() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                GifFrameLoader.this.IsEnabledMessageCompanion((DelayTarget) message.obj);
                return true;
            }
            if (message.what != 2) {
                return false;
            }
            GifFrameLoader.this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils((DelayTarget) message.obj);
            return false;
        }
    }

    static class DelayTarget extends CustomTarget<Bitmap> {
        private final Handler ColorUtilsCompanion;
        private final long FlutterError;
        final int IsEnabledMessage;
        Bitmap IsEnabledMessageCompanion;

        @Override // com.bumptech.glide.request.target.Target
        public final /* synthetic */ void ColorUtilsCompanion(Object obj, Transition transition) {
            this.IsEnabledMessageCompanion = (Bitmap) obj;
            this.ColorUtilsCompanion.sendMessageAtTime(this.ColorUtilsCompanion.obtainMessage(1, this), this.FlutterError);
        }

        DelayTarget(Handler handler, int i, long j) {
            this.ColorUtilsCompanion = handler;
            this.IsEnabledMessage = i;
            this.FlutterError = j;
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtils(Drawable drawable) {
            this.IsEnabledMessageCompanion = null;
        }
    }

    GifFrameLoader(Glide glide, GifDecoder gifDecoder, int i, int i2, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this(glide.ColorUtils, Glide.ColorUtils(glide.ColorUtilsCompanion.getBaseContext()), gifDecoder, Glide.ColorUtils(glide.ColorUtilsCompanion.getBaseContext()).ColorUtilsCompanion().IsEnabledMessageCompanion(RequestOptions.IsEnabledMessageCompanion(DiskCacheStrategy.FlutterError).ColorUtilsCompanion(true).WakelockPlusApiCompanioncodec2().ColorUtilsCompanion(i, i2)), transformation, bitmap);
    }
}
