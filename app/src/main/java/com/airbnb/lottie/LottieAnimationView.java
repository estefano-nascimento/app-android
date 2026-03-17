package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieDrawable.AnonymousClass3;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import okio.Okio;

/* JADX INFO: loaded from: classes4.dex */
public class LottieAnimationView extends AppCompatImageView {
    private Set<LottieOnCompositionLoadedListener> ArtificialStackFrames;
    private boolean ColorUtils;
    private int ColorUtilsCompanion;
    private String FlutterError;
    public boolean IsEnabledMessage;
    public final LottieDrawable IsEnabledMessageCompanion;
    private final LottieListener<Throwable> Messages_gKt;
    private boolean ToggleMessage;
    private LottieTask<LottieComposition> ToggleMessageCompanion;
    private LottieComposition WakelockPlusApi;
    private final LottieListener<LottieComposition> WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private RenderMode WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$1 */
    class AnonymousClass1 implements LottieListener<LottieComposition> {
        AnonymousClass1() {
        }

        @Override // com.airbnb.lottie.LottieListener
        public final /* synthetic */ void IsEnabledMessageCompanion(LottieComposition lottieComposition) {
            LottieAnimationView.this.setComposition(lottieComposition);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$2 */
    class AnonymousClass2 implements LottieListener<Throwable> {
        AnonymousClass2() {
        }

        @Override // com.airbnb.lottie.LottieListener
        public final /* synthetic */ void IsEnabledMessageCompanion(Throwable th) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.WakelockPlusApiCompanion = new LottieListener<LottieComposition>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            AnonymousClass1() {
            }

            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(LottieComposition lottieComposition) {
                LottieAnimationView.this.setComposition(lottieComposition);
            }
        };
        this.Messages_gKt = new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.2
            AnonymousClass2() {
            }

            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(Throwable th) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
        };
        this.IsEnabledMessageCompanion = new LottieDrawable();
        this.IsEnabledMessage = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.ColorUtils = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = RenderMode.AUTOMATIC;
        this.ArtificialStackFrames = new HashSet();
        ColorUtilsCompanion(null);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.WakelockPlusApiCompanion = new LottieListener<LottieComposition>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            AnonymousClass1() {
            }

            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(LottieComposition lottieComposition) {
                LottieAnimationView.this.setComposition(lottieComposition);
            }
        };
        this.Messages_gKt = new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.2
            AnonymousClass2() {
            }

            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(Throwable th) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
        };
        this.IsEnabledMessageCompanion = new LottieDrawable();
        this.IsEnabledMessage = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.ColorUtils = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = RenderMode.AUTOMATIC;
        this.ArtificialStackFrames = new HashSet();
        ColorUtilsCompanion(attributeSet);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.WakelockPlusApiCompanion = new LottieListener<LottieComposition>() { // from class: com.airbnb.lottie.LottieAnimationView.1
            AnonymousClass1() {
            }

            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(LottieComposition lottieComposition) {
                LottieAnimationView.this.setComposition(lottieComposition);
            }
        };
        this.Messages_gKt = new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieAnimationView.2
            AnonymousClass2() {
            }

            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(Throwable th) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
        };
        this.IsEnabledMessageCompanion = new LottieDrawable();
        this.IsEnabledMessage = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.ColorUtils = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = RenderMode.AUTOMATIC;
        this.ArtificialStackFrames = new HashSet();
        ColorUtilsCompanion(attributeSet);
    }

    private void ColorUtilsCompanion(AttributeSet attributeSet) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.IEngagementSignalsCallback);
        if (!isInEditMode()) {
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.ITrustedWebActivityCallbackDefault);
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.IEngagementSignalsCallbackStub);
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R.styleable.ITrustedWebActivityCallback_Parcel);
            if (zHasValue && zHasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (zHasValue) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ITrustedWebActivityCallbackDefault, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.IEngagementSignalsCallbackStub);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R.styleable.ITrustedWebActivityCallback_Parcel)) != null) {
                setAnimationFromUrl(string);
            }
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.IEngagementSignalsCallbackDefault, false)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            this.ColorUtils = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.IPostMessageServiceDefault, false)) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.IPostMessageService_Parcel)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R.styleable.IPostMessageService_Parcel, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.IPostMessageServiceStub)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R.styleable.IPostMessageServiceStub, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ITrustedWebActivityCallbackStub)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R.styleable.ITrustedWebActivityCallbackStub, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R.styleable.IEngagementSignalsCallbackStubProxy));
        setProgress(typedArrayObtainStyledAttributes.getFloat(R.styleable.ITrustedWebActivityCallback, 0.0f));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IPostMessageService, false);
        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
        if (lottieDrawable.IsEnabledMessageCompanion != z) {
            lottieDrawable.IsEnabledMessageCompanion = z;
            if (lottieDrawable.ColorUtils != null) {
                lottieDrawable.FlutterError();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.IEngagementSignalsCallback_Parcel)) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(new KeyPath("**"), LottieProperty.IsEnabledMessage, new LottieValueCallback(new SimpleColorFilter(typedArrayObtainStyledAttributes.getColor(R.styleable.IEngagementSignalsCallback_Parcel, 0))));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ITrustedWebActivityServiceDefault)) {
            LottieDrawable lottieDrawable2 = this.IsEnabledMessageCompanion;
            lottieDrawable2.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getFloat(R.styleable.ITrustedWebActivityServiceDefault, 1.0f);
            lottieDrawable2.ColorUtils();
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.IPostMessageServiceStubProxy)) {
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(R.styleable.IPostMessageServiceStubProxy, RenderMode.AUTOMATIC.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = RenderMode.AUTOMATIC.ordinal();
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = RenderMode.values()[iOrdinal];
        }
        typedArrayObtainStyledAttributes.recycle();
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = Boolean.valueOf(Utils.IsEnabledMessage(getContext()) != 0.0f).booleanValue();
        ColorUtilsCompanion();
        this.ToggleMessage = true;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        ColorUtils();
        super.setImageResource(i);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ColorUtils();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        ColorUtils();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.FlutterError;
        savedState.animationResId = this.ColorUtilsCompanion;
        savedState.progress = this.IsEnabledMessageCompanion.ColorUtilsCompanion.ColorUtilsCompanion();
        savedState.isAnimating = this.IsEnabledMessageCompanion.ColorUtilsCompanion.isRunning();
        savedState.imageAssetsFolder = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
        savedState.repeatMode = this.IsEnabledMessageCompanion.ColorUtilsCompanion.getRepeatMode();
        savedState.repeatCount = this.IsEnabledMessageCompanion.ColorUtilsCompanion.getRepeatCount();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.animationName;
        this.FlutterError = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.FlutterError);
        }
        int i = savedState.animationResId;
        this.ColorUtilsCompanion = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(savedState.progress);
        if (savedState.isAnimating) {
            if (isShown()) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                ColorUtilsCompanion();
            } else {
                this.IsEnabledMessage = true;
            }
        }
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion = savedState.imageAssetsFolder;
        setRepeatMode(savedState.repeatMode);
        setRepeatCount(savedState.repeatCount);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        if (this.ToggleMessage) {
            if (isShown()) {
                if (this.IsEnabledMessage) {
                    if (isShown()) {
                        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
                        if (lottieDrawable.FlutterError == null) {
                            lottieDrawable.WakelockPlusApiCompanioncodec2.add(lottieDrawable.new AnonymousClass3());
                        } else {
                            lottieDrawable.ColorUtilsCompanion.Messages_gKt();
                        }
                        ColorUtilsCompanion();
                    } else {
                        this.IsEnabledMessage = true;
                    }
                    this.IsEnabledMessage = false;
                    return;
                }
                return;
            }
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion.isRunning()) {
                this.ColorUtils = false;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
                this.IsEnabledMessage = false;
                LottieDrawable lottieDrawable2 = this.IsEnabledMessageCompanion;
                lottieDrawable2.WakelockPlusApiCompanioncodec2.clear();
                lottieDrawable2.ColorUtilsCompanion.WakelockPlusApi();
                ColorUtilsCompanion();
                this.IsEnabledMessage = true;
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.ColorUtils || this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            if (isShown()) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                ColorUtilsCompanion();
            } else {
                this.IsEnabledMessage = true;
            }
            this.ColorUtils = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (this.IsEnabledMessageCompanion.ColorUtilsCompanion.isRunning()) {
            this.IsEnabledMessage = false;
            LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
            lottieDrawable.WakelockPlusApiCompanioncodec2.clear();
            lottieDrawable.ColorUtilsCompanion.cancel();
            ColorUtilsCompanion();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        }
        super.onDetachedFromWindow();
    }

    public void setAnimation(int i) {
        this.ColorUtilsCompanion = i;
        this.FlutterError = null;
        IsEnabledMessageCompanion(LottieCompositionFactory.ColorUtils(getContext(), i));
    }

    public void setAnimation(String str) {
        this.FlutterError = str;
        this.ColorUtilsCompanion = 0;
        IsEnabledMessageCompanion(LottieCompositionFactory.ColorUtilsCompanion(getContext(), str));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromJson(String str, String str2) {
        setAnimation(JsonReader.IsEnabledMessage(Okio.IsEnabledMessage(Okio.FlutterError(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    public void setAnimation(JsonReader jsonReader, String str) {
        IsEnabledMessageCompanion(LottieCompositionFactory.FlutterError(jsonReader, str));
    }

    public void setAnimationFromUrl(String str) {
        IsEnabledMessageCompanion(LottieCompositionFactory.IsEnabledMessageCompanion(getContext(), str));
    }

    private void IsEnabledMessageCompanion(LottieTask<LottieComposition> lottieTask) {
        this.WakelockPlusApi = null;
        this.IsEnabledMessageCompanion.IsEnabledMessage();
        ColorUtils();
        this.ToggleMessageCompanion = lottieTask.ColorUtilsCompanion(this.WakelockPlusApiCompanion).ColorUtils(this.Messages_gKt);
    }

    private void ColorUtils() {
        LottieTask<LottieComposition> lottieTask = this.ToggleMessageCompanion;
        if (lottieTask != null) {
            lottieTask.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
            this.ToggleMessageCompanion.FlutterError(this.Messages_gKt);
        }
    }

    public void setComposition(LottieComposition lottieComposition) {
        boolean z = L.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion.setCallback(this);
        this.WakelockPlusApi = lottieComposition;
        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
        if (lottieDrawable.ColorUtils != lottieComposition) {
            lottieDrawable.ToggleMessage = false;
            lottieDrawable.IsEnabledMessage();
            lottieDrawable.ColorUtils = lottieComposition;
            lottieDrawable.FlutterError();
            LottieValueAnimator lottieValueAnimator = lottieDrawable.ColorUtilsCompanion;
            z = lottieValueAnimator.ColorUtils == null;
            lottieValueAnimator.ColorUtils = lottieComposition;
            if (z) {
                lottieValueAnimator.ColorUtilsCompanion((int) Math.max(lottieValueAnimator.FlutterError, lottieComposition.WakelockPlusApiCompanioncodec2), (int) Math.min(lottieValueAnimator.ColorUtilsCompanion, lottieComposition.ColorUtilsCompanion));
            } else {
                lottieValueAnimator.ColorUtilsCompanion((int) lottieComposition.WakelockPlusApiCompanioncodec2, (int) lottieComposition.ColorUtilsCompanion);
            }
            float f = lottieValueAnimator.IsEnabledMessageCompanion;
            lottieValueAnimator.IsEnabledMessageCompanion = 0.0f;
            lottieValueAnimator.ColorUtilsCompanion((int) f);
            lottieDrawable.IsEnabledMessage(lottieDrawable.ColorUtilsCompanion.getAnimatedFraction());
            lottieDrawable.WakelockPlusApiCodec = lottieDrawable.WakelockPlusApiCodec;
            lottieDrawable.ColorUtils();
            lottieDrawable.ColorUtils();
            Iterator it = new ArrayList(lottieDrawable.WakelockPlusApiCompanioncodec2).iterator();
            while (it.hasNext()) {
                ((LottieDrawable.LazyCompositionTask) it.next()).ColorUtils();
                it.remove();
            }
            lottieDrawable.WakelockPlusApiCompanioncodec2.clear();
            lottieComposition.WakelockPlusApiCodec.IsEnabledMessageCompanion = lottieDrawable.ArtificialStackFrames;
            z = true;
        }
        ColorUtilsCompanion();
        if (getDrawable() != this.IsEnabledMessageCompanion || z) {
            setImageDrawable(null);
            setImageDrawable(this.IsEnabledMessageCompanion);
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            for (LottieOnCompositionLoadedListener lottieOnCompositionLoadedListener : this.ArtificialStackFrames) {
            }
        }
    }

    public void setMinFrame(int i) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
    }

    public void setMinProgress(float f) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(f);
    }

    public void setMaxFrame(int i) {
        this.IsEnabledMessageCompanion.ColorUtils(i);
    }

    public void setMaxProgress(float f) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(f);
    }

    public void setMinFrame(String str) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(str);
    }

    public void setMaxFrame(String str) {
        this.IsEnabledMessageCompanion.ColorUtils(str);
    }

    public void setMinAndMaxFrame(String str) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(str);
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(i, i2);
    }

    public void setMinAndMaxProgress(float f, float f2) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(f, f2);
    }

    public void setSpeed(float f) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.WakelockPlusApiCompanion = f;
    }

    public void setRepeatMode(int i) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setRepeatMode(i);
    }

    public void setRepeatCount(int i) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setRepeatCount(i);
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
        lottieDrawable.WakelockPlusApi = imageAssetDelegate;
        ImageAssetManager imageAssetManager = lottieDrawable.Messages_gKt;
        if (imageAssetManager != null) {
            imageAssetManager.ColorUtilsCompanion = imageAssetDelegate;
        }
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
        lottieDrawable.IsEnabledMessage = fontAssetDelegate;
        FontAssetManager fontAssetManager = lottieDrawable.ToggleMessageCompanion;
        if (fontAssetManager != null) {
            fontAssetManager.ColorUtils = fontAssetDelegate;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$3 */
    class AnonymousClass3<T> extends LottieValueCallback<T> {
        final /* synthetic */ SimpleLottieValueCallback ColorUtils;

        @Override // com.airbnb.lottie.value.LottieValueCallback
        public final T IsEnabledMessage(LottieFrameInfo<T> lottieFrameInfo) {
            return (T) this.ColorUtils.ColorUtils();
        }
    }

    public void setScale(float f) {
        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
        lottieDrawable.WakelockPlusApiCodec = f;
        lottieDrawable.ColorUtils();
        if (getDrawable() == this.IsEnabledMessageCompanion) {
            setImageDrawable(null);
            setImageDrawable(this.IsEnabledMessageCompanion);
        }
    }

    public void setFrame(int i) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i);
    }

    public void setProgress(float f) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(f);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        LottieDrawable lottieDrawable = this.IsEnabledMessageCompanion;
        lottieDrawable.ArtificialStackFrames = z;
        LottieComposition lottieComposition = lottieDrawable.ColorUtils;
        if (lottieComposition != null) {
            lottieComposition.WakelockPlusApiCodec.IsEnabledMessageCompanion = z;
        }
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z) {
        super.buildDrawingCache(z);
        if (getLayerType() == 1 && getDrawingCache(z) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
    }

    public void setRenderMode(RenderMode renderMode) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = renderMode;
        ColorUtilsCompanion();
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$4 */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[RenderMode.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final void ColorUtilsCompanion() {
        LottieComposition lottieComposition;
        LottieComposition lottieComposition2;
        int i = AnonymousClass4.IsEnabledMessageCompanion[this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
        int i2 = 2;
        if (i != 1 && (i == 2 || i != 3 || (((lottieComposition = this.WakelockPlusApi) != null && lottieComposition.WakelockPlusApi && Build.VERSION.SDK_INT < 28) || ((lottieComposition2 = this.WakelockPlusApi) != null && lottieComposition2.WakelockPlusApiCompanionExternalSyntheticLambda1 > 4)))) {
            i2 = 1;
        }
        if (i2 != getLayerType()) {
            setLayerType(i2, null);
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.airbnb.lottie.LottieAnimationView.SavedState.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String animationName;
        int animationResId;
        String imageAssetsFolder;
        boolean isAnimating;
        float progress;
        int repeatCount;
        int repeatMode;

        /* synthetic */ SavedState(Parcel parcel, AnonymousClass1 anonymousClass1) {
            this(parcel);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.animationName = parcel.readString();
            this.progress = parcel.readFloat();
            this.isAnimating = parcel.readInt() == 1;
            this.imageAssetsFolder = parcel.readString();
            this.repeatMode = parcel.readInt();
            this.repeatCount = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.animationName);
            parcel.writeFloat(this.progress);
            parcel.writeInt(this.isAnimating ? 1 : 0);
            parcel.writeString(this.imageAssetsFolder);
            parcel.writeInt(this.repeatMode);
            parcel.writeInt(this.repeatCount);
        }

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$1 */
        static final class AnonymousClass1 implements Parcelable.Creator<SavedState> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }
    }

    public void setImageAssetsFolder(String str) {
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion = str;
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0 = textDelegate;
    }
}
