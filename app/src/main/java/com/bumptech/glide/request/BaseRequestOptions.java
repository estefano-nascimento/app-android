package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.DrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableTransformation;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.signature.EmptySignature;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {
    private int ColorUtilsCompanion;
    boolean ICustomTabsCallback;
    int ICustomTabsService;
    Resources.Theme ICustomTabsServiceDefault;
    boolean ICustomTabsService_Parcel;
    boolean IEngagementSignalsCallback;
    int Messages_gKt;
    Drawable ToggleMessageCompanion;
    public boolean WakelockPlusApiCodec;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    Drawable WakelockPlusApiCompanionExternalSyntheticLambda1;
    public boolean WakelockPlusApiCompanioncodec2;
    boolean _BOUNDARY;
    Drawable _CREATION;
    float ICustomTabsCallbackStubProxy = 1.0f;
    DiskCacheStrategy WakelockPlusApiCompanion = DiskCacheStrategy.ColorUtilsCompanion;
    private Priority IsEnabledMessage = Priority.NORMAL;
    public boolean ArtificialStackFrames = true;
    private int IsEnabledMessageCompanion = -1;
    private int ColorUtils = -1;
    Key ICustomTabsCallbackStub = EmptySignature.IsEnabledMessage();
    private boolean FlutterError = true;
    Options CoroutineDebuggingKt = new Options();
    Map<Class<?>, Transformation<?>> IEngagementSignalsCallbackDefault = new CachedHashCodeArrayMap();
    Class<?> ICustomTabsCallback_Parcel = Object.class;
    boolean ICustomTabsCallbackDefault = true;

    public final T IsEnabledMessageCompanion(float f) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        baseRequestOptionsClone.ICustomTabsCallbackStubProxy = f;
        baseRequestOptionsClone.ColorUtilsCompanion |= 2;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final T ColorUtilsCompanion(boolean z) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.IEngagementSignalsCallback = true;
        baseRequestOptionsClone.ColorUtilsCompanion |= 1048576;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final T ColorUtils(DiskCacheStrategy diskCacheStrategy) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.WakelockPlusApiCompanion = (DiskCacheStrategy) Preconditions.IsEnabledMessage(diskCacheStrategy);
        baseRequestOptionsClone.ColorUtilsCompanion |= 4;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final T ColorUtils(Priority priority) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.IsEnabledMessage = (Priority) Preconditions.IsEnabledMessage(priority);
        baseRequestOptionsClone.ColorUtilsCompanion |= 8;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final T WakelockPlusApiCompanioncodec2() {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.ArtificialStackFrames = false;
        baseRequestOptionsClone.ColorUtilsCompanion |= 256;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final T ColorUtilsCompanion(int i, int i2) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.ColorUtils = i;
        baseRequestOptionsClone.IsEnabledMessageCompanion = i2;
        baseRequestOptionsClone.ColorUtilsCompanion |= 512;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final T ColorUtilsCompanion(Key key) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.ICustomTabsCallbackStub = (Key) Preconditions.IsEnabledMessage(key);
        baseRequestOptionsClone.ColorUtilsCompanion |= 1024;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    @Override // 
    /* JADX INFO: renamed from: IsEnabledMessage */
    public T clone() {
        try {
            T t = (T) super.clone();
            Options options = new Options();
            t.CoroutineDebuggingKt = options;
            options.IsEnabledMessage.putAll((SimpleArrayMap<? extends Option<?>, ? extends Object>) this.CoroutineDebuggingKt.IsEnabledMessage);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t.IEngagementSignalsCallbackDefault = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.IEngagementSignalsCallbackDefault);
            t.WakelockPlusApiCodec = false;
            t.WakelockPlusApiCompanioncodec2 = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    private <Y> T IsEnabledMessageCompanion(Option<Y> option, Y y) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        Preconditions.IsEnabledMessage(option);
        Preconditions.IsEnabledMessage(y);
        baseRequestOptionsClone.CoroutineDebuggingKt.IsEnabledMessage.put(option, y);
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final T FlutterError(Class<?> cls) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.ICustomTabsCallback_Parcel = (Class) Preconditions.IsEnabledMessage(cls);
        baseRequestOptionsClone.ColorUtilsCompanion |= 4096;
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public final boolean WakelockPlusApiCompanion() {
        return (this.ColorUtilsCompanion & 2048) != 0;
    }

    public final T WakelockPlusApi() {
        DownsampleStrategy downsampleStrategy = DownsampleStrategy.FlutterError;
        CenterCrop centerCrop = new CenterCrop();
        if (this.WakelockPlusApiCompanioncodec2) {
            return (T) clone().ColorUtils(downsampleStrategy, centerCrop);
        }
        IsEnabledMessageCompanion((Option<Object>) DownsampleStrategy.WakelockPlusApi, Preconditions.IsEnabledMessage(downsampleStrategy));
        return (T) IsEnabledMessageCompanion((Transformation<Bitmap>) centerCrop, false);
    }

    public final T ArtificialStackFrames() {
        return (T) FlutterError(DownsampleStrategy.ToggleMessage, new FitCenter());
    }

    public final T Messages_gKt() {
        return (T) FlutterError(DownsampleStrategy.ColorUtilsCompanion, new CenterInside());
    }

    private T ColorUtils(DownsampleStrategy downsampleStrategy, Transformation<Bitmap> transformation) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        baseRequestOptionsClone.IsEnabledMessageCompanion((Option<Object>) DownsampleStrategy.WakelockPlusApi, Preconditions.IsEnabledMessage(downsampleStrategy));
        return (T) baseRequestOptionsClone.IsEnabledMessageCompanion(transformation, false);
    }

    public final T ColorUtils(Transformation<Bitmap> transformation) {
        return (T) IsEnabledMessageCompanion(transformation, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T IsEnabledMessageCompanion(Transformation<Bitmap> transformation, boolean z) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        DrawableTransformation drawableTransformation = new DrawableTransformation(transformation, z);
        baseRequestOptionsClone.ColorUtils(Bitmap.class, transformation, z);
        baseRequestOptionsClone.ColorUtils(Drawable.class, drawableTransformation, z);
        baseRequestOptionsClone.ColorUtils(BitmapDrawable.class, drawableTransformation, z);
        baseRequestOptionsClone.ColorUtils(GifDrawable.class, new GifDrawableTransformation(transformation), z);
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    private <Y> T ColorUtils(Class<Y> cls, Transformation<Y> transformation, boolean z) {
        BaseRequestOptions<T> baseRequestOptionsClone = this;
        while (baseRequestOptionsClone.WakelockPlusApiCompanioncodec2) {
            baseRequestOptionsClone = baseRequestOptionsClone.clone();
        }
        Preconditions.IsEnabledMessage(cls);
        Preconditions.IsEnabledMessage(transformation);
        baseRequestOptionsClone.IEngagementSignalsCallbackDefault.put(cls, transformation);
        int i = baseRequestOptionsClone.ColorUtilsCompanion;
        baseRequestOptionsClone.FlutterError = true;
        baseRequestOptionsClone.ColorUtilsCompanion = 67584 | i;
        baseRequestOptionsClone.ICustomTabsCallbackDefault = false;
        if (z) {
            baseRequestOptionsClone.ColorUtilsCompanion = i | 198656;
            baseRequestOptionsClone._BOUNDARY = true;
        }
        if (baseRequestOptionsClone.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return baseRequestOptionsClone;
    }

    public T ColorUtils(BaseRequestOptions<?> baseRequestOptions) {
        if (this.WakelockPlusApiCompanioncodec2) {
            return (T) clone().ColorUtils(baseRequestOptions);
        }
        int i = baseRequestOptions.ColorUtilsCompanion;
        if ((i & 2) != 0) {
            this.ICustomTabsCallbackStubProxy = baseRequestOptions.ICustomTabsCallbackStubProxy;
        }
        if ((262144 & i) != 0) {
            this.ICustomTabsService_Parcel = baseRequestOptions.ICustomTabsService_Parcel;
        }
        if ((1048576 & i) != 0) {
            this.IEngagementSignalsCallback = baseRequestOptions.IEngagementSignalsCallback;
        }
        if ((i & 4) != 0) {
            this.WakelockPlusApiCompanion = baseRequestOptions.WakelockPlusApiCompanion;
        }
        if ((i & 8) != 0) {
            this.IsEnabledMessage = baseRequestOptions.IsEnabledMessage;
        }
        if ((i & 16) != 0) {
            this.ToggleMessageCompanion = baseRequestOptions.ToggleMessageCompanion;
            this.Messages_gKt = 0;
            this.ColorUtilsCompanion &= -33;
        }
        if ((baseRequestOptions.ColorUtilsCompanion & 32) != 0) {
            this.Messages_gKt = baseRequestOptions.Messages_gKt;
            this.ToggleMessageCompanion = null;
            this.ColorUtilsCompanion &= -17;
        }
        if ((baseRequestOptions.ColorUtilsCompanion & 64) != 0) {
            this._CREATION = baseRequestOptions._CREATION;
            this.ICustomTabsService = 0;
            this.ColorUtilsCompanion &= -129;
        }
        if ((baseRequestOptions.ColorUtilsCompanion & 128) != 0) {
            this.ICustomTabsService = baseRequestOptions.ICustomTabsService;
            this._CREATION = null;
            this.ColorUtilsCompanion &= -65;
        }
        int i2 = baseRequestOptions.ColorUtilsCompanion;
        if ((i2 & 256) != 0) {
            this.ArtificialStackFrames = baseRequestOptions.ArtificialStackFrames;
        }
        if ((i2 & 512) != 0) {
            this.ColorUtils = baseRequestOptions.ColorUtils;
            this.IsEnabledMessageCompanion = baseRequestOptions.IsEnabledMessageCompanion;
        }
        if ((i2 & 1024) != 0) {
            this.ICustomTabsCallbackStub = baseRequestOptions.ICustomTabsCallbackStub;
        }
        if ((i2 & 4096) != 0) {
            this.ICustomTabsCallback_Parcel = baseRequestOptions.ICustomTabsCallback_Parcel;
        }
        if ((i2 & 8192) != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = baseRequestOptions.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
            this.ColorUtilsCompanion &= -16385;
        }
        if ((baseRequestOptions.ColorUtilsCompanion & 16384) != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = baseRequestOptions.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            this.ColorUtilsCompanion &= -8193;
        }
        int i3 = baseRequestOptions.ColorUtilsCompanion;
        if ((32768 & i3) != 0) {
            this.ICustomTabsServiceDefault = baseRequestOptions.ICustomTabsServiceDefault;
        }
        if ((65536 & i3) != 0) {
            this.FlutterError = baseRequestOptions.FlutterError;
        }
        if ((131072 & i3) != 0) {
            this._BOUNDARY = baseRequestOptions._BOUNDARY;
        }
        if ((i3 & 2048) != 0) {
            this.IEngagementSignalsCallbackDefault.putAll(baseRequestOptions.IEngagementSignalsCallbackDefault);
            this.ICustomTabsCallbackDefault = baseRequestOptions.ICustomTabsCallbackDefault;
        }
        if ((baseRequestOptions.ColorUtilsCompanion & 524288) != 0) {
            this.ICustomTabsCallback = baseRequestOptions.ICustomTabsCallback;
        }
        if (!this.FlutterError) {
            this.IEngagementSignalsCallbackDefault.clear();
            int i4 = this.ColorUtilsCompanion;
            this._BOUNDARY = false;
            this.ColorUtilsCompanion = i4 & (-133121);
            this.ICustomTabsCallbackDefault = true;
        }
        this.ColorUtilsCompanion |= baseRequestOptions.ColorUtilsCompanion;
        this.CoroutineDebuggingKt.IsEnabledMessage.putAll((SimpleArrayMap<? extends Option<?>, ? extends Object>) baseRequestOptions.CoroutineDebuggingKt.IsEnabledMessage);
        if (this.WakelockPlusApiCodec) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions baseRequestOptions = (BaseRequestOptions) obj;
        return Float.compare(baseRequestOptions.ICustomTabsCallbackStubProxy, this.ICustomTabsCallbackStubProxy) == 0 && this.Messages_gKt == baseRequestOptions.Messages_gKt && Util.ColorUtilsCompanion(this.ToggleMessageCompanion, baseRequestOptions.ToggleMessageCompanion) && this.ICustomTabsService == baseRequestOptions.ICustomTabsService && Util.ColorUtilsCompanion(this._CREATION, baseRequestOptions._CREATION) && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == baseRequestOptions.WakelockPlusApiCompanionExternalSyntheticLambda0 && Util.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, baseRequestOptions.WakelockPlusApiCompanionExternalSyntheticLambda1) && this.ArtificialStackFrames == baseRequestOptions.ArtificialStackFrames && this.IsEnabledMessageCompanion == baseRequestOptions.IsEnabledMessageCompanion && this.ColorUtils == baseRequestOptions.ColorUtils && this._BOUNDARY == baseRequestOptions._BOUNDARY && this.FlutterError == baseRequestOptions.FlutterError && this.ICustomTabsService_Parcel == baseRequestOptions.ICustomTabsService_Parcel && this.ICustomTabsCallback == baseRequestOptions.ICustomTabsCallback && this.WakelockPlusApiCompanion.equals(baseRequestOptions.WakelockPlusApiCompanion) && this.IsEnabledMessage == baseRequestOptions.IsEnabledMessage && this.CoroutineDebuggingKt.equals(baseRequestOptions.CoroutineDebuggingKt) && this.IEngagementSignalsCallbackDefault.equals(baseRequestOptions.IEngagementSignalsCallbackDefault) && this.ICustomTabsCallback_Parcel.equals(baseRequestOptions.ICustomTabsCallback_Parcel) && Util.ColorUtilsCompanion(this.ICustomTabsCallbackStub, baseRequestOptions.ICustomTabsCallbackStub) && Util.ColorUtilsCompanion(this.ICustomTabsServiceDefault, baseRequestOptions.ICustomTabsServiceDefault);
    }

    public int hashCode() {
        return Util.IsEnabledMessageCompanion(this.ICustomTabsServiceDefault, Util.IsEnabledMessageCompanion(this.ICustomTabsCallbackStub, Util.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel, Util.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackDefault, Util.IsEnabledMessageCompanion(this.CoroutineDebuggingKt, Util.IsEnabledMessageCompanion(this.IsEnabledMessage, Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, Util.ColorUtilsCompanion(this.ICustomTabsCallback, Util.ColorUtilsCompanion(this.ICustomTabsService_Parcel, Util.ColorUtilsCompanion(this.FlutterError, Util.ColorUtilsCompanion(this._BOUNDARY, Util.IsEnabledMessage(this.ColorUtils, Util.IsEnabledMessage(this.IsEnabledMessageCompanion, Util.ColorUtilsCompanion(this.ArtificialStackFrames, Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, Util.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Util.IsEnabledMessageCompanion(this._CREATION, Util.IsEnabledMessage(this.ICustomTabsService, Util.IsEnabledMessageCompanion(this.ToggleMessageCompanion, Util.IsEnabledMessage(this.Messages_gKt, Util.IsEnabledMessageCompanion(this.ICustomTabsCallbackStubProxy)))))))))))))))))))));
    }

    public final boolean IsEnabledMessageCompanion() {
        return (this.ColorUtilsCompanion & 8) != 0;
    }

    public final boolean ToggleMessageCompanion() {
        return Util.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion);
    }

    private T FlutterError(DownsampleStrategy downsampleStrategy, Transformation<Bitmap> transformation) {
        T t;
        if (this.WakelockPlusApiCompanioncodec2) {
            t = (T) clone().ColorUtils(downsampleStrategy, transformation);
        } else {
            IsEnabledMessageCompanion((Option<Object>) DownsampleStrategy.WakelockPlusApi, Preconditions.IsEnabledMessage(downsampleStrategy));
            t = (T) IsEnabledMessageCompanion(transformation, false);
        }
        t.ICustomTabsCallbackDefault = true;
        return t;
    }

    public final boolean ToggleMessage() {
        return this.FlutterError;
    }

    public final Priority FlutterError() {
        return this.IsEnabledMessage;
    }

    public final int ColorUtils() {
        return this.ColorUtils;
    }

    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
