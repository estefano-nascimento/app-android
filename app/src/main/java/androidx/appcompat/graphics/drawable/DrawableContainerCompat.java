package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes2.dex */
public class DrawableContainerCompat extends Drawable implements Drawable.Callback {
    private Runnable ColorUtils;
    private Drawable IsEnabledMessage;
    private BlockInvalidateCallback IsEnabledMessageCompanion;
    private long Messages_gKt;
    private long ToggleMessage;
    private DrawableContainerState ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private Rect WakelockPlusApiCompanion;
    private Drawable WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanioncodec2;
    private int FlutterError = 255;
    private int ColorUtilsCompanion = -1;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.ToggleMessageCompanion.getChangingConfigurations();
    }

    private boolean ColorUtilsCompanion() {
        return isAutoMirrored() && DrawableCompat.IsEnabledMessage(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectWakelockPlusApiCompanion = this.ToggleMessageCompanion.WakelockPlusApiCompanion();
        if (rectWakelockPlusApiCompanion != null) {
            rect.set(rectWakelockPlusApiCompanion);
            padding = (rectWakelockPlusApiCompanion.right | ((rectWakelockPlusApiCompanion.left | rectWakelockPlusApiCompanion.top) | rectWakelockPlusApiCompanion.bottom)) != 0;
        } else {
            Drawable drawable = this.IsEnabledMessage;
            if (drawable != null) {
                padding = drawable.getPadding(rect);
            } else {
                padding = super.getPadding(rect);
            }
        }
        if (ColorUtilsCompanion()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            Api21Impl.ColorUtils(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.WakelockPlusApi && this.FlutterError == i) {
            return;
        }
        this.WakelockPlusApi = true;
        this.FlutterError = i;
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            if (this.ToggleMessage == 0) {
                drawable.setAlpha(i);
            } else {
                ColorUtilsCompanion(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        if (this.ToggleMessageCompanion.ICustomTabsCallback != z) {
            this.ToggleMessageCompanion.ICustomTabsCallback = z;
            Drawable drawable = this.IsEnabledMessage;
            if (drawable != null) {
                drawable.setDither(this.ToggleMessageCompanion.ICustomTabsCallback);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ToggleMessageCompanion.ICustomTabsService = true;
        if (this.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2 != colorFilter) {
            this.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2 = colorFilter;
            Drawable drawable = this.IsEnabledMessage;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.ToggleMessageCompanion.ICustomTabsService_Parcel = true;
        if (this.ToggleMessageCompanion.IEngagementSignalsCallback_Parcel != colorStateList) {
            this.ToggleMessageCompanion.IEngagementSignalsCallback_Parcel = colorStateList;
            DrawableCompat.ColorUtils(this.IsEnabledMessage, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.ToggleMessageCompanion.IEngagementSignalsCallbackDefault = true;
        if (this.ToggleMessageCompanion.IPostMessageService_Parcel != mode) {
            this.ToggleMessageCompanion.IPostMessageService_Parcel = mode;
            DrawableCompat.FlutterError(this.IsEnabledMessage, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.IsEnabledMessage;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.ToggleMessageCompanion.WakelockPlusApiCodec();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.ToggleMessageCompanion.ColorUtilsCompanion != z) {
            this.ToggleMessageCompanion.ColorUtilsCompanion = z;
            Drawable drawable = this.IsEnabledMessage;
            if (drawable != null) {
                DrawableCompat.FlutterError(drawable, this.ToggleMessageCompanion.ColorUtilsCompanion);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.ToggleMessageCompanion.ColorUtilsCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.IsEnabledMessage;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.WakelockPlusApi) {
                this.IsEnabledMessage.setAlpha(this.FlutterError);
            }
        }
        if (this.Messages_gKt != 0) {
            this.Messages_gKt = 0L;
        } else {
            z2 = z;
        }
        if (this.ToggleMessage != 0) {
            this.ToggleMessage = 0L;
        } else if (!z2) {
            return;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            DrawableCompat.IsEnabledMessage(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.WakelockPlusApiCompanion;
        if (rect == null) {
            this.WakelockPlusApiCompanion = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            DrawableCompat.ColorUtils(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.WakelockPlusApiCompanion;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.IsEnabledMessage;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.IsEnabledMessage;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.ToggleMessageCompanion.FlutterError(i, FlutterError());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            return this.ToggleMessageCompanion.WakelockPlusApi();
        }
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            return this.ToggleMessageCompanion.Messages_gKt();
        }
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            return this.ToggleMessageCompanion.ToggleMessage();
        }
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            return this.ToggleMessageCompanion.ToggleMessageCompanion();
        }
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        DrawableContainerState drawableContainerState = this.ToggleMessageCompanion;
        if (drawableContainerState != null) {
            drawableContainerState.WakelockPlusApiCompanioncodec2();
        }
        if (drawable != this.IsEnabledMessage || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.IsEnabledMessage || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.IsEnabledMessage || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.IsEnabledMessage;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.IsEnabledMessage;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.ToggleMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    boolean FlutterError(int i) {
        if (i == this.ColorUtilsCompanion) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.ToggleMessageCompanion.ICustomTabsCallbackStubProxy > 0) {
            Drawable drawable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.IsEnabledMessage;
            if (drawable2 != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = drawable2;
                this.Messages_gKt = ((long) this.ToggleMessageCompanion.ICustomTabsCallbackStubProxy) + jUptimeMillis;
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                this.Messages_gKt = 0L;
            }
        } else {
            Drawable drawable3 = this.IsEnabledMessage;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i < 0 || i >= this.ToggleMessageCompanion.ICustomTabsServiceStub) {
            this.IsEnabledMessage = null;
            this.ColorUtilsCompanion = -1;
        } else {
            Drawable drawableColorUtilsCompanion = this.ToggleMessageCompanion.ColorUtilsCompanion(i);
            this.IsEnabledMessage = drawableColorUtilsCompanion;
            this.ColorUtilsCompanion = i;
            if (drawableColorUtilsCompanion != null) {
                if (this.ToggleMessageCompanion.ICustomTabsServiceDefault > 0) {
                    this.ToggleMessage = jUptimeMillis + ((long) this.ToggleMessageCompanion.ICustomTabsServiceDefault);
                }
                IsEnabledMessage(drawableColorUtilsCompanion);
            }
        }
        if (this.ToggleMessage != 0 || this.Messages_gKt != 0) {
            Runnable runnable = this.ColorUtils;
            if (runnable == null) {
                this.ColorUtils = new Runnable() { // from class: androidx.appcompat.graphics.drawable.DrawableContainerCompat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DrawableContainerCompat.this.ColorUtilsCompanion(true);
                        DrawableContainerCompat.this.invalidateSelf();
                    }
                };
            } else {
                unscheduleSelf(runnable);
            }
            ColorUtilsCompanion(true);
        }
        invalidateSelf();
        return true;
    }

    private void IsEnabledMessage(Drawable drawable) {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new BlockInvalidateCallback();
        }
        drawable.setCallback(this.IsEnabledMessageCompanion.IsEnabledMessage(drawable.getCallback()));
        try {
            if (this.ToggleMessageCompanion.ICustomTabsServiceDefault <= 0 && this.WakelockPlusApi) {
                drawable.setAlpha(this.FlutterError);
            }
            if (this.ToggleMessageCompanion.ICustomTabsService) {
                drawable.setColorFilter(this.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2);
            } else {
                if (this.ToggleMessageCompanion.ICustomTabsService_Parcel) {
                    DrawableCompat.ColorUtils(drawable, this.ToggleMessageCompanion.IEngagementSignalsCallback_Parcel);
                }
                if (this.ToggleMessageCompanion.IEngagementSignalsCallbackDefault) {
                    DrawableCompat.FlutterError(drawable, this.ToggleMessageCompanion.IPostMessageService_Parcel);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.ToggleMessageCompanion.ICustomTabsCallback);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            DrawableCompat.IsEnabledMessageCompanion(drawable, DrawableCompat.IsEnabledMessage(this));
            DrawableCompat.FlutterError(drawable, this.ToggleMessageCompanion.ColorUtilsCompanion);
            Rect rect = this.WakelockPlusApiCompanion;
            if (rect != null) {
                DrawableCompat.ColorUtils(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.IsEnabledMessageCompanion.IsEnabledMessage());
        }
    }

    void ColorUtilsCompanion(boolean z) {
        boolean z2;
        boolean z3 = true;
        this.WakelockPlusApi = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.IsEnabledMessage;
        if (drawable != null) {
            long j = this.ToggleMessage;
            if (j == 0) {
                z2 = false;
            } else if (j <= jUptimeMillis) {
                drawable.setAlpha(this.FlutterError);
                this.ToggleMessage = 0L;
                z2 = false;
            } else {
                this.IsEnabledMessage.setAlpha(((255 - (((int) ((j - jUptimeMillis) * 255)) / this.ToggleMessageCompanion.ICustomTabsServiceDefault)) * this.FlutterError) / 255);
                z2 = true;
            }
        } else {
            this.ToggleMessage = 0L;
            z2 = false;
        }
        Drawable drawable2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (drawable2 != null) {
            long j2 = this.Messages_gKt;
            if (j2 == 0) {
                z3 = z2;
            } else if (j2 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                this.Messages_gKt = 0L;
                z3 = z2;
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.setAlpha(((((int) ((j2 - jUptimeMillis) * 255)) / this.ToggleMessageCompanion.ICustomTabsCallbackStubProxy) * this.FlutterError) / 255);
            }
        } else {
            this.Messages_gKt = 0L;
            z3 = z2;
        }
        if (z && z3) {
            scheduleSelf(this.ColorUtils, jUptimeMillis + 16);
        }
    }

    final void ColorUtils(Resources resources) {
        this.ToggleMessageCompanion.ColorUtilsCompanion(resources);
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.ToggleMessageCompanion.ColorUtilsCompanion(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.ToggleMessageCompanion.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.ToggleMessageCompanion.FlutterError()) {
            return null;
        }
        this.ToggleMessageCompanion.IsEnabledMessageCompanion = getChangingConfigurations();
        return this.ToggleMessageCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.WakelockPlusApiCompanioncodec2 && super.mutate() == this) {
            DrawableContainerState drawableContainerStateIsEnabledMessage = IsEnabledMessage();
            drawableContainerStateIsEnabledMessage.IsEnabledMessageCompanion();
            IsEnabledMessage(drawableContainerStateIsEnabledMessage);
            this.WakelockPlusApiCompanioncodec2 = true;
        }
        return this;
    }

    static abstract class DrawableContainerState extends Drawable.ConstantState {
        int ArtificialStackFrames;
        boolean ColorUtilsCompanion;
        int CoroutineDebuggingKt;
        boolean FlutterError;
        boolean ICustomTabsCallback;
        int ICustomTabsCallbackDefault;
        Drawable[] ICustomTabsCallbackStub;
        int ICustomTabsCallbackStubProxy;
        SparseArray<Drawable.ConstantState> ICustomTabsCallback_Parcel;
        boolean ICustomTabsService;
        int ICustomTabsServiceDefault;
        int ICustomTabsServiceStub;
        boolean ICustomTabsServiceStubProxy;
        boolean ICustomTabsService_Parcel;
        int IEngagementSignalsCallback;
        boolean IEngagementSignalsCallbackDefault;
        Resources IEngagementSignalsCallbackStub;
        int IEngagementSignalsCallbackStubProxy;
        ColorStateList IEngagementSignalsCallback_Parcel;
        boolean IPostMessageService;
        final DrawableContainerCompat IPostMessageServiceDefault;
        PorterDuff.Mode IPostMessageService_Parcel;
        boolean ITrustedWebActivityCallback;
        int IsEnabledMessageCompanion;
        boolean Messages_gKt;
        boolean ToggleMessage;
        boolean ToggleMessageCompanion;
        boolean WakelockPlusApi;
        int WakelockPlusApiCodec;
        boolean WakelockPlusApiCompanion;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        int WakelockPlusApiCompanionExternalSyntheticLambda1;
        ColorFilter WakelockPlusApiCompanioncodec2;
        Rect _BOUNDARY;
        boolean _CREATION;

        DrawableContainerState(DrawableContainerState drawableContainerState, DrawableContainerCompat drawableContainerCompat, Resources resources) {
            Resources resources2;
            this.ITrustedWebActivityCallback = false;
            this._CREATION = false;
            this.ICustomTabsCallback = true;
            this.ICustomTabsServiceDefault = 0;
            this.ICustomTabsCallbackStubProxy = 0;
            this.IPostMessageServiceDefault = drawableContainerCompat;
            if (resources != null) {
                resources2 = resources;
            } else {
                resources2 = drawableContainerState != null ? drawableContainerState.IEngagementSignalsCallbackStub : null;
            }
            this.IEngagementSignalsCallbackStub = resources2;
            int iFlutterError = DrawableContainerCompat.FlutterError(resources, drawableContainerState != null ? drawableContainerState.CoroutineDebuggingKt : 0);
            this.CoroutineDebuggingKt = iFlutterError;
            if (drawableContainerState == null) {
                this.ICustomTabsCallbackStub = new Drawable[10];
                this.ICustomTabsServiceStub = 0;
                return;
            }
            this.IsEnabledMessageCompanion = drawableContainerState.IsEnabledMessageCompanion;
            this.ArtificialStackFrames = drawableContainerState.ArtificialStackFrames;
            this.WakelockPlusApi = true;
            this.FlutterError = true;
            this.ITrustedWebActivityCallback = drawableContainerState.ITrustedWebActivityCallback;
            this._CREATION = drawableContainerState._CREATION;
            this.ICustomTabsCallback = drawableContainerState.ICustomTabsCallback;
            this.ICustomTabsServiceStubProxy = drawableContainerState.ICustomTabsServiceStubProxy;
            this.IEngagementSignalsCallback = drawableContainerState.IEngagementSignalsCallback;
            this.ICustomTabsServiceDefault = drawableContainerState.ICustomTabsServiceDefault;
            this.ICustomTabsCallbackStubProxy = drawableContainerState.ICustomTabsCallbackStubProxy;
            this.ColorUtilsCompanion = drawableContainerState.ColorUtilsCompanion;
            this.WakelockPlusApiCompanioncodec2 = drawableContainerState.WakelockPlusApiCompanioncodec2;
            this.ICustomTabsService = drawableContainerState.ICustomTabsService;
            this.IEngagementSignalsCallback_Parcel = drawableContainerState.IEngagementSignalsCallback_Parcel;
            this.IPostMessageService_Parcel = drawableContainerState.IPostMessageService_Parcel;
            this.ICustomTabsService_Parcel = drawableContainerState.ICustomTabsService_Parcel;
            this.IEngagementSignalsCallbackDefault = drawableContainerState.IEngagementSignalsCallbackDefault;
            if (drawableContainerState.CoroutineDebuggingKt == iFlutterError) {
                if (drawableContainerState.ToggleMessageCompanion) {
                    this._BOUNDARY = drawableContainerState._BOUNDARY != null ? new Rect(drawableContainerState._BOUNDARY) : null;
                    this.ToggleMessageCompanion = true;
                }
                if (drawableContainerState.Messages_gKt) {
                    this.ICustomTabsCallbackDefault = drawableContainerState.ICustomTabsCallbackDefault;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = drawableContainerState.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    this.WakelockPlusApiCodec = drawableContainerState.WakelockPlusApiCodec;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = drawableContainerState.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    this.Messages_gKt = true;
                }
            }
            if (drawableContainerState.WakelockPlusApiCompanion) {
                this.IEngagementSignalsCallbackStubProxy = drawableContainerState.IEngagementSignalsCallbackStubProxy;
                this.WakelockPlusApiCompanion = true;
            }
            if (drawableContainerState.ToggleMessage) {
                this.IPostMessageService = drawableContainerState.IPostMessageService;
                this.ToggleMessage = true;
            }
            Drawable[] drawableArr = drawableContainerState.ICustomTabsCallbackStub;
            this.ICustomTabsCallbackStub = new Drawable[drawableArr.length];
            this.ICustomTabsServiceStub = drawableContainerState.ICustomTabsServiceStub;
            SparseArray<Drawable.ConstantState> sparseArray = drawableContainerState.ICustomTabsCallback_Parcel;
            if (sparseArray != null) {
                this.ICustomTabsCallback_Parcel = sparseArray.clone();
            } else {
                this.ICustomTabsCallback_Parcel = new SparseArray<>(this.ICustomTabsServiceStub);
            }
            int i = this.ICustomTabsServiceStub;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.ICustomTabsCallback_Parcel.put(i2, constantState);
                    } else {
                        this.ICustomTabsCallbackStub[i2] = drawableArr[i2];
                    }
                }
            }
        }

        public final int IsEnabledMessageCompanion(Drawable drawable) {
            int i = this.ICustomTabsServiceStub;
            if (i >= this.ICustomTabsCallbackStub.length) {
                IsEnabledMessage(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.IPostMessageServiceDefault);
            this.ICustomTabsCallbackStub[i] = drawable;
            this.ICustomTabsServiceStub++;
            this.ArtificialStackFrames = drawable.getChangingConfigurations() | this.ArtificialStackFrames;
            WakelockPlusApiCompanioncodec2();
            this._BOUNDARY = null;
            this.ToggleMessageCompanion = false;
            this.Messages_gKt = false;
            this.WakelockPlusApi = false;
            return i;
        }

        final int ColorUtilsCompanion() {
            return this.ICustomTabsCallbackStub.length;
        }

        private void ArtificialStackFrames() {
            SparseArray<Drawable.ConstantState> sparseArray = this.ICustomTabsCallback_Parcel;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.ICustomTabsCallbackStub[this.ICustomTabsCallback_Parcel.keyAt(i)] = FlutterError(this.ICustomTabsCallback_Parcel.valueAt(i).newDrawable(this.IEngagementSignalsCallbackStub));
                }
                this.ICustomTabsCallback_Parcel = null;
            }
        }

        private Drawable FlutterError(Drawable drawable) {
            DrawableCompat.IsEnabledMessageCompanion(drawable, this.IEngagementSignalsCallback);
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.IPostMessageServiceDefault);
            return drawableMutate;
        }

        public final Drawable ColorUtilsCompanion(int i) {
            int iIndexOfKey;
            Drawable drawable = this.ICustomTabsCallbackStub[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.ICustomTabsCallback_Parcel;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable drawableFlutterError = FlutterError(this.ICustomTabsCallback_Parcel.valueAt(iIndexOfKey).newDrawable(this.IEngagementSignalsCallbackStub));
            this.ICustomTabsCallbackStub[i] = drawableFlutterError;
            this.ICustomTabsCallback_Parcel.removeAt(iIndexOfKey);
            if (this.ICustomTabsCallback_Parcel.size() == 0) {
                this.ICustomTabsCallback_Parcel = null;
            }
            return drawableFlutterError;
        }

        final boolean FlutterError(int i, int i2) {
            int i3 = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable != null) {
                    boolean zIsEnabledMessageCompanion = DrawableCompat.IsEnabledMessageCompanion(drawable, i);
                    if (i4 == i2) {
                        z = zIsEnabledMessageCompanion;
                    }
                }
            }
            this.IEngagementSignalsCallback = i;
            return z;
        }

        final void ColorUtilsCompanion(Resources resources) {
            if (resources != null) {
                this.IEngagementSignalsCallbackStub = resources;
                int iFlutterError = DrawableContainerCompat.FlutterError(resources, this.CoroutineDebuggingKt);
                int i = this.CoroutineDebuggingKt;
                this.CoroutineDebuggingKt = iFlutterError;
                if (i != iFlutterError) {
                    this.Messages_gKt = false;
                    this.ToggleMessageCompanion = false;
                }
            }
        }

        final void ColorUtilsCompanion(Resources.Theme theme) {
            if (theme != null) {
                ArtificialStackFrames();
                int i = this.ICustomTabsServiceStub;
                Drawable[] drawableArr = this.ICustomTabsCallbackStub;
                for (int i2 = 0; i2 < i; i2++) {
                    Drawable drawable = drawableArr[i2];
                    if (drawable != null && DrawableCompat.IsEnabledMessageCompanion(drawable)) {
                        DrawableCompat.ColorUtilsCompanion(drawableArr[i2], theme);
                        this.ArtificialStackFrames |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                ColorUtilsCompanion(Api21Impl.IsEnabledMessageCompanion(theme));
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    if (DrawableCompat.IsEnabledMessageCompanion(drawable)) {
                        return true;
                    }
                } else {
                    Drawable.ConstantState constantState = this.ICustomTabsCallback_Parcel.get(i2);
                    if (constantState != null && Api21Impl.ColorUtils(constantState)) {
                        return true;
                    }
                }
            }
            return false;
        }

        void IsEnabledMessageCompanion() {
            int i = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.ICustomTabsServiceStubProxy = true;
        }

        public final Rect WakelockPlusApiCompanion() {
            Rect rect = null;
            if (this.ITrustedWebActivityCallback) {
                return null;
            }
            Rect rect2 = this._BOUNDARY;
            if (rect2 != null || this.ToggleMessageCompanion) {
                return rect2;
            }
            ArtificialStackFrames();
            Rect rect3 = new Rect();
            int i = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    if (rect3.left > rect.left) {
                        rect.left = rect3.left;
                    }
                    if (rect3.top > rect.top) {
                        rect.top = rect3.top;
                    }
                    if (rect3.right > rect.right) {
                        rect.right = rect3.right;
                    }
                    if (rect3.bottom > rect.bottom) {
                        rect.bottom = rect3.bottom;
                    }
                }
            }
            this.ToggleMessageCompanion = true;
            this._BOUNDARY = rect;
            return rect;
        }

        public final int WakelockPlusApi() {
            if (!this.Messages_gKt) {
                IsEnabledMessage();
            }
            return this.ICustomTabsCallbackDefault;
        }

        public final int Messages_gKt() {
            if (!this.Messages_gKt) {
                IsEnabledMessage();
            }
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        public final int ToggleMessage() {
            if (!this.Messages_gKt) {
                IsEnabledMessage();
            }
            return this.WakelockPlusApiCodec;
        }

        public final int ToggleMessageCompanion() {
            if (!this.Messages_gKt) {
                IsEnabledMessage();
            }
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        protected void IsEnabledMessage() {
            this.Messages_gKt = true;
            ArtificialStackFrames();
            int i = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
            this.ICustomTabsCallbackDefault = -1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            this.WakelockPlusApiCodec = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.ICustomTabsCallbackDefault) {
                    this.ICustomTabsCallbackDefault = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.WakelockPlusApiCodec) {
                    this.WakelockPlusApiCodec = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = minimumHeight;
                }
            }
        }

        public final int WakelockPlusApiCompanionExternalSyntheticLambda0() {
            if (this.WakelockPlusApiCompanion) {
                return this.IEngagementSignalsCallbackStubProxy;
            }
            ArtificialStackFrames();
            int i = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.IEngagementSignalsCallbackStubProxy = opacity;
            this.WakelockPlusApiCompanion = true;
            return opacity;
        }

        public final boolean WakelockPlusApiCodec() {
            if (this.ToggleMessage) {
                return this.IPostMessageService;
            }
            ArtificialStackFrames();
            int i = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    break;
                }
                if (drawableArr[i2].isStateful()) {
                    z = true;
                    break;
                }
                i2++;
            }
            this.IPostMessageService = z;
            this.ToggleMessage = true;
            return z;
        }

        public void IsEnabledMessage(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            Drawable[] drawableArr2 = this.ICustomTabsCallbackStub;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i);
            }
            this.ICustomTabsCallbackStub = drawableArr;
        }

        public boolean FlutterError() {
            if (this.WakelockPlusApi) {
                return this.FlutterError;
            }
            ArtificialStackFrames();
            this.WakelockPlusApi = true;
            int i = this.ICustomTabsServiceStub;
            Drawable[] drawableArr = this.ICustomTabsCallbackStub;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.FlutterError = false;
                    return false;
                }
            }
            this.FlutterError = true;
            return true;
        }

        public final void IsEnabledMessage(boolean z) {
            this.ITrustedWebActivityCallback = z;
        }

        public final void FlutterError(int i) {
            this.ICustomTabsCallbackStubProxy = i;
        }

        public final void IsEnabledMessageCompanion(int i) {
            this.ICustomTabsServiceDefault = i;
        }

        public final void ColorUtilsCompanion(boolean z) {
            this._CREATION = z;
        }

        public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
            return this._CREATION;
        }

        void WakelockPlusApiCompanioncodec2() {
            this.WakelockPlusApiCompanion = false;
            this.ToggleMessage = false;
        }

        public final int ColorUtils() {
            return this.ICustomTabsServiceStub;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.IsEnabledMessageCompanion | this.ArtificialStackFrames;
        }
    }

    void IsEnabledMessage(DrawableContainerState drawableContainerState) {
        this.ToggleMessageCompanion = drawableContainerState;
        int i = this.ColorUtilsCompanion;
        if (i >= 0) {
            Drawable drawableColorUtilsCompanion = drawableContainerState.ColorUtilsCompanion(i);
            this.IsEnabledMessage = drawableColorUtilsCompanion;
            if (drawableColorUtilsCompanion != null) {
                IsEnabledMessage(drawableColorUtilsCompanion);
            }
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    }

    static class BlockInvalidateCallback implements Drawable.Callback {
        private Drawable.Callback ColorUtils;

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        BlockInvalidateCallback() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.ColorUtils;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.ColorUtils;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        public BlockInvalidateCallback IsEnabledMessage(Drawable.Callback callback) {
            this.ColorUtils = callback;
            return this;
        }

        public Drawable.Callback IsEnabledMessage() {
            Drawable.Callback callback = this.ColorUtils;
            this.ColorUtils = null;
            return callback;
        }
    }

    static int FlutterError(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        public static boolean ColorUtils(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static Resources IsEnabledMessageCompanion(Resources.Theme theme) {
            return theme.getResources();
        }

        public static void ColorUtils(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    int FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.IsEnabledMessage;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.FlutterError;
    }

    DrawableContainerState IsEnabledMessage() {
        return this.ToggleMessageCompanion;
    }
}
