package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Request;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class RequestCreator {
    private static final AtomicInteger FlutterError = new AtomicInteger();
    private boolean ArtificialStackFrames;
    public final Request.Builder ColorUtils;
    public boolean ColorUtilsCompanion;
    public boolean IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    private final Picasso Messages_gKt;
    private Drawable ToggleMessage;
    private int ToggleMessageCompanion;
    private int WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private Drawable WakelockPlusApiCompanionExternalSyntheticLambda0;

    RequestCreator(Picasso picasso, Uri uri) {
        this.ArtificialStackFrames = true;
        if (picasso.ArtificialStackFrames) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.Messages_gKt = picasso;
        this.ColorUtils = new Request.Builder(uri, 0, picasso.ColorUtilsCompanion);
    }

    RequestCreator() {
        this.ArtificialStackFrames = true;
        this.Messages_gKt = null;
        this.ColorUtils = new Request.Builder(null, 0, null);
    }

    public final RequestCreator ColorUtils(int i) {
        if (!this.ArtificialStackFrames) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (i == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.WakelockPlusApiCodec = i;
        return this;
    }

    public final RequestCreator FlutterError(Drawable drawable) {
        if (!this.ArtificialStackFrames) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (this.WakelockPlusApiCodec != 0) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = drawable;
        return this;
    }

    public final RequestCreator IsEnabledMessage(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Error image resource invalid.");
        }
        if (this.ToggleMessage != null) {
            throw new IllegalStateException("Error image already set.");
        }
        this.ToggleMessageCompanion = i;
        return this;
    }

    public final RequestCreator ColorUtilsCompanion(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Error image may not be null.");
        }
        if (this.ToggleMessageCompanion != 0) {
            throw new IllegalStateException("Error image already set.");
        }
        this.ToggleMessage = drawable;
        return this;
    }

    public final void IsEnabledMessage(Target target) {
        Bitmap bitmapIsEnabledMessage;
        long jNanoTime = System.nanoTime();
        Utils.ColorUtilsCompanion();
        if (target == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (this.ColorUtilsCompanion) {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
        Request.Builder builder = this.ColorUtils;
        Drawable drawable = null;
        if (!((builder.ICustomTabsCallback == null && builder.WakelockPlusApi == 0) ? false : true)) {
            Picasso picasso = this.Messages_gKt;
            if (target == null) {
                throw new IllegalArgumentException("target cannot be null.");
            }
            picasso.IsEnabledMessageCompanion(target);
            if (this.ArtificialStackFrames) {
                drawable = this.WakelockPlusApiCodec != 0 ? this.Messages_gKt.IsEnabledMessageCompanion.getDrawable(this.WakelockPlusApiCodec) : this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            target.FlutterError(drawable);
            return;
        }
        Request requestColorUtilsCompanion = ColorUtilsCompanion(jNanoTime);
        String strColorUtils = Utils.ColorUtils(requestColorUtilsCompanion);
        if (!MemoryPolicy.ColorUtils(this.WakelockPlusApi) || (bitmapIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(strColorUtils)) == null) {
            if (this.ArtificialStackFrames) {
                drawable = this.WakelockPlusApiCodec != 0 ? this.Messages_gKt.IsEnabledMessageCompanion.getDrawable(this.WakelockPlusApiCodec) : this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            target.FlutterError(drawable);
            this.Messages_gKt.IsEnabledMessage(new TargetAction(this.Messages_gKt, target, requestColorUtilsCompanion, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.ToggleMessage, strColorUtils, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion));
            return;
        }
        Picasso picasso2 = this.Messages_gKt;
        if (target == null) {
            throw new IllegalArgumentException("target cannot be null.");
        }
        picasso2.IsEnabledMessageCompanion(target);
        Picasso.LoadedFrom loadedFrom = Picasso.LoadedFrom.MEMORY;
        target.IsEnabledMessage(bitmapIsEnabledMessage);
    }

    public final void IsEnabledMessage(ImageView imageView, Callback callback) {
        Bitmap bitmapIsEnabledMessage;
        long jNanoTime = System.nanoTime();
        Utils.ColorUtilsCompanion();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        Request.Builder builder = this.ColorUtils;
        if (builder.ICustomTabsCallback == null && builder.WakelockPlusApi == 0) {
            Picasso picasso = this.Messages_gKt;
            if (imageView == null) {
                throw new IllegalArgumentException("view cannot be null.");
            }
            picasso.IsEnabledMessageCompanion(imageView);
            if (this.ArtificialStackFrames) {
                PicassoDrawable.IsEnabledMessageCompanion(imageView, this.WakelockPlusApiCodec != 0 ? this.Messages_gKt.IsEnabledMessageCompanion.getDrawable(this.WakelockPlusApiCodec) : this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                return;
            }
            return;
        }
        if (this.ColorUtilsCompanion) {
            Request.Builder builder2 = this.ColorUtils;
            if (builder2.WakelockPlusApiCodec != 0 || builder2.ArtificialStackFrames != 0) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0) {
                if (this.ArtificialStackFrames) {
                    PicassoDrawable.IsEnabledMessageCompanion(imageView, this.WakelockPlusApiCodec != 0 ? this.Messages_gKt.IsEnabledMessageCompanion.getDrawable(this.WakelockPlusApiCodec) : this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                }
                Picasso picasso2 = this.Messages_gKt;
                DeferredRequestCreator deferredRequestCreator = new DeferredRequestCreator(this, imageView, callback);
                if (picasso2.ICustomTabsCallbackDefault.containsKey(imageView)) {
                    picasso2.IsEnabledMessageCompanion(imageView);
                }
                picasso2.ICustomTabsCallbackDefault.put(imageView, deferredRequestCreator);
                return;
            }
            this.ColorUtils.IsEnabledMessage(width, height);
        }
        Request requestColorUtilsCompanion = ColorUtilsCompanion(jNanoTime);
        String strColorUtils = Utils.ColorUtils(requestColorUtilsCompanion);
        if (!MemoryPolicy.ColorUtils(this.WakelockPlusApi) || (bitmapIsEnabledMessage = this.Messages_gKt.IsEnabledMessage(strColorUtils)) == null) {
            if (this.ArtificialStackFrames) {
                PicassoDrawable.IsEnabledMessageCompanion(imageView, this.WakelockPlusApiCodec != 0 ? this.Messages_gKt.IsEnabledMessageCompanion.getDrawable(this.WakelockPlusApiCodec) : this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
            this.Messages_gKt.IsEnabledMessage(new ImageViewAction(this.Messages_gKt, imageView, requestColorUtilsCompanion, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.ToggleMessage, strColorUtils, this.IsEnabledMessageCompanion, callback, this.IsEnabledMessage));
            return;
        }
        Picasso picasso3 = this.Messages_gKt;
        if (imageView == null) {
            throw new IllegalArgumentException("view cannot be null.");
        }
        picasso3.IsEnabledMessageCompanion(imageView);
        PicassoDrawable.IsEnabledMessage(imageView, this.Messages_gKt.IsEnabledMessageCompanion, bitmapIsEnabledMessage, Picasso.LoadedFrom.MEMORY, this.IsEnabledMessage, this.Messages_gKt.WakelockPlusApiCompanion);
        if (this.Messages_gKt.WakelockPlusApi) {
            StringBuilder sb = new StringBuilder("[R");
            sb.append(requestColorUtilsCompanion.ToggleMessageCompanion);
            sb.append(']');
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("from ");
            sb2.append(Picasso.LoadedFrom.MEMORY);
            Utils.IsEnabledMessageCompanion("Main", "completed", string, sb2.toString());
        }
        if (callback != null) {
            callback.ColorUtilsCompanion();
        }
    }

    private Request ColorUtilsCompanion(long j) {
        int andIncrement = FlutterError.getAndIncrement();
        Request.Builder builder = this.ColorUtils;
        boolean z = builder.ColorUtils;
        if (z && builder.IsEnabledMessage) {
            throw new IllegalStateException("Center crop and center inside can not be used together.");
        }
        if (builder.IsEnabledMessage && builder.WakelockPlusApiCodec == 0 && builder.ArtificialStackFrames == 0) {
            throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
        }
        if (z && builder.WakelockPlusApiCodec == 0 && builder.ArtificialStackFrames == 0) {
            throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
        }
        if (builder.WakelockPlusApiCompanion == null) {
            builder.WakelockPlusApiCompanion = Picasso.Priority.NORMAL;
        }
        Request request = new Request(builder.ICustomTabsCallback, builder.WakelockPlusApi, builder.WakelockPlusApiCompanioncodec2, builder._CREATION, builder.WakelockPlusApiCodec, builder.ArtificialStackFrames, builder.IsEnabledMessage, builder.ColorUtils, builder.ColorUtilsCompanion, builder.ToggleMessage, builder.ToggleMessageCompanion, builder.WakelockPlusApiCompanionExternalSyntheticLambda1, builder.WakelockPlusApiCompanionExternalSyntheticLambda0, builder.FlutterError, builder.Messages_gKt, builder.IsEnabledMessageCompanion, builder.WakelockPlusApiCompanion, (byte) 0);
        request.ToggleMessageCompanion = andIncrement;
        request._CREATION = j;
        boolean z2 = this.Messages_gKt.WakelockPlusApi;
        if (z2) {
            StringBuilder sb = new StringBuilder("[R");
            sb.append(request.ToggleMessageCompanion);
            sb.append(']');
            Utils.IsEnabledMessageCompanion("Main", "created", sb.toString(), request.toString());
        }
        Picasso picasso = this.Messages_gKt;
        Request requestFlutterError = picasso.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(request);
        if (requestFlutterError == null) {
            StringBuilder sb2 = new StringBuilder("Request transformer ");
            sb2.append(picasso.WakelockPlusApiCompanionExternalSyntheticLambda1.getClass().getCanonicalName());
            sb2.append(" returned null for ");
            sb2.append(request);
            throw new IllegalStateException(sb2.toString());
        }
        if (requestFlutterError != request) {
            requestFlutterError.ToggleMessageCompanion = andIncrement;
            requestFlutterError._CREATION = j;
            if (z2) {
                String strIsEnabledMessage = requestFlutterError.IsEnabledMessage();
                StringBuilder sb3 = new StringBuilder("into ");
                sb3.append(requestFlutterError);
                Utils.IsEnabledMessageCompanion("Main", "changed", strIsEnabledMessage, sb3.toString());
            }
        }
        return requestFlutterError;
    }
}
