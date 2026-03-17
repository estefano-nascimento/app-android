package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.gif.GifFrameLoader;
import com.bumptech.glide.util.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GifDrawable extends Drawable implements GifFrameLoader.FrameCallback, Animatable, Animatable2Compat {
    private boolean ColorUtils;
    private Rect ColorUtilsCompanion;
    private List<Animatable2Compat.AnimationCallback> FlutterError;
    public final GifState IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private int Messages_gKt;
    private boolean ToggleMessage;
    private boolean ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private Paint WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public GifDrawable(Context context, GifDecoder gifDecoder, Transformation<Bitmap> transformation, int i, int i2, Bitmap bitmap) {
        this(new GifState(new GifFrameLoader(Glide.IsEnabledMessageCompanion(context), gifDecoder, i, i2, transformation, bitmap)));
    }

    GifDrawable(GifState gifState) {
        this.ToggleMessageCompanion = true;
        this.Messages_gKt = -1;
        this.IsEnabledMessage = (GifState) Preconditions.IsEnabledMessage(gifState);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.WakelockPlusApi = false;
        FlutterError();
    }

    private void IsEnabledMessage() {
        Preconditions.ColorUtilsCompanion(!this.IsEnabledMessageCompanion, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.IsEnabledMessage.FlutterError.Messages_gKt.Messages_gKt() != 1) {
            if (this.ToggleMessage) {
                return;
            }
            this.ToggleMessage = true;
            GifFrameLoader gifFrameLoader = this.IsEnabledMessage.FlutterError;
            if (gifFrameLoader.WakelockPlusApi) {
                throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
            }
            if (gifFrameLoader.ColorUtils.contains(this)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean zIsEmpty = gifFrameLoader.ColorUtils.isEmpty();
            gifFrameLoader.ColorUtils.add(this);
            if (zIsEmpty && !gifFrameLoader.ToggleMessageCompanion) {
                gifFrameLoader.ToggleMessageCompanion = true;
                gifFrameLoader.WakelockPlusApi = false;
                gifFrameLoader.ColorUtils();
            }
        }
        invalidateSelf();
    }

    private void FlutterError() {
        this.ToggleMessage = false;
        GifFrameLoader gifFrameLoader = this.IsEnabledMessage.FlutterError;
        gifFrameLoader.ColorUtils.remove(this);
        if (gifFrameLoader.ColorUtils.isEmpty()) {
            gifFrameLoader.ToggleMessageCompanion = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Preconditions.ColorUtilsCompanion(!this.IsEnabledMessageCompanion, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.ToggleMessageCompanion = z;
        if (!z) {
            FlutterError();
        } else if (this.WakelockPlusApi) {
            IsEnabledMessage();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.IsEnabledMessage.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.IsEnabledMessage.FlutterError.WakelockPlusApiCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.ColorUtils = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap;
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        if (this.ColorUtils) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.ColorUtilsCompanion);
            this.ColorUtils = false;
        }
        GifFrameLoader gifFrameLoader = this.IsEnabledMessage.FlutterError;
        GifFrameLoader.DelayTarget delayTarget = gifFrameLoader.IsEnabledMessageCompanion;
        if (delayTarget == null) {
            bitmap = gifFrameLoader.FlutterError;
        } else {
            bitmap = delayTarget.IsEnabledMessageCompanion;
        }
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new Rect();
        }
        Rect rect = this.ColorUtilsCompanion;
        if (this.WakelockPlusApiCodec == null) {
            this.WakelockPlusApiCodec = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.WakelockPlusApiCodec);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.WakelockPlusApiCodec == null) {
            this.WakelockPlusApiCodec = new Paint(2);
        }
        this.WakelockPlusApiCodec.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.WakelockPlusApiCodec == null) {
            this.WakelockPlusApiCodec = new Paint(2);
        }
        this.WakelockPlusApiCodec.setColorFilter(colorFilter);
    }

    public static final class GifState extends Drawable.ConstantState {
        public final GifFrameLoader FlutterError;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        GifState(GifFrameLoader gifFrameLoader) {
            this.FlutterError = gifFrameLoader;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }

    @Override // com.bumptech.glide.load.resource.gif.GifFrameLoader.FrameCallback
    public final void IsEnabledMessageCompanion() {
        Object callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        GifFrameLoader.DelayTarget delayTarget = this.IsEnabledMessage.FlutterError.IsEnabledMessageCompanion;
        if ((delayTarget != null ? delayTarget.IsEnabledMessage : -1) == this.IsEnabledMessage.FlutterError.Messages_gKt.Messages_gKt() - 1) {
            this.WakelockPlusApiCompanion++;
        }
        int i = this.Messages_gKt;
        if (i == -1 || this.WakelockPlusApiCompanion < i) {
            return;
        }
        List<Animatable2Compat.AnimationCallback> list = this.FlutterError;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.FlutterError.get(i2).onAnimationEnd(this);
            }
        }
        stop();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.WakelockPlusApi = true;
        this.WakelockPlusApiCompanion = 0;
        if (this.ToggleMessageCompanion) {
            IsEnabledMessage();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.ToggleMessage;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.IsEnabledMessage;
    }
}
