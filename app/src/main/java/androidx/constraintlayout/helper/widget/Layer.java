package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes6.dex */
public class Layer extends ConstraintHelper {
    protected float ColorUtils;
    protected float ColorUtilsCompanion;
    private float CoroutineDebuggingKt;
    protected float FlutterError;
    private boolean ICustomTabsCallback;
    private float ICustomTabsCallbackStub;
    private float ICustomTabsCallbackStubProxy;
    private float ICustomTabsCallback_Parcel;
    private float ICustomTabsService;
    private float ICustomTabsServiceDefault;
    protected float IsEnabledMessage;
    protected float IsEnabledMessageCompanion;
    protected float Messages_gKt;
    View[] ToggleMessageCompanion;
    boolean WakelockPlusApi;
    ConstraintLayout WakelockPlusApiCompanion;
    private boolean _BOUNDARY;
    private float _CREATION;

    public Layer(Context context) {
        super(context);
        this.CoroutineDebuggingKt = Float.NaN;
        this.ICustomTabsCallback_Parcel = Float.NaN;
        this._CREATION = Float.NaN;
        this.ICustomTabsServiceDefault = 1.0f;
        this.ICustomTabsCallbackStubProxy = 1.0f;
        this.FlutterError = Float.NaN;
        this.ColorUtilsCompanion = Float.NaN;
        this.ColorUtils = Float.NaN;
        this.IsEnabledMessageCompanion = Float.NaN;
        this.IsEnabledMessage = Float.NaN;
        this.Messages_gKt = Float.NaN;
        this.WakelockPlusApi = true;
        this.ToggleMessageCompanion = null;
        this.ICustomTabsCallbackStub = 0.0f;
        this.ICustomTabsService = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.CoroutineDebuggingKt = Float.NaN;
        this.ICustomTabsCallback_Parcel = Float.NaN;
        this._CREATION = Float.NaN;
        this.ICustomTabsServiceDefault = 1.0f;
        this.ICustomTabsCallbackStubProxy = 1.0f;
        this.FlutterError = Float.NaN;
        this.ColorUtilsCompanion = Float.NaN;
        this.ColorUtils = Float.NaN;
        this.IsEnabledMessageCompanion = Float.NaN;
        this.IsEnabledMessage = Float.NaN;
        this.Messages_gKt = Float.NaN;
        this.WakelockPlusApi = true;
        this.ToggleMessageCompanion = null;
        this.ICustomTabsCallbackStub = 0.0f;
        this.ICustomTabsService = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.CoroutineDebuggingKt = Float.NaN;
        this.ICustomTabsCallback_Parcel = Float.NaN;
        this._CREATION = Float.NaN;
        this.ICustomTabsServiceDefault = 1.0f;
        this.ICustomTabsCallbackStubProxy = 1.0f;
        this.FlutterError = Float.NaN;
        this.ColorUtilsCompanion = Float.NaN;
        this.ColorUtils = Float.NaN;
        this.IsEnabledMessageCompanion = Float.NaN;
        this.IsEnabledMessage = Float.NaN;
        this.Messages_gKt = Float.NaN;
        this.WakelockPlusApi = true;
        this.ToggleMessageCompanion = null;
        this.ICustomTabsCallbackStub = 0.0f;
        this.ICustomTabsService = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtilsCompanion(AttributeSet attributeSet) {
        super.ColorUtilsCompanion(attributeSet);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CoroutineDebuggingKt);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.IPostMessageService) {
                    this._BOUNDARY = true;
                } else if (index == R.styleable.ICustomTabsCallback) {
                    this.ICustomTabsCallback = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.WakelockPlusApiCompanion = (ConstraintLayout) getParent();
        if (this._BOUNDARY || this.ICustomTabsCallback) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.ToggleMessage; i++) {
                View viewById = this.WakelockPlusApiCompanion.getViewById(this.ArtificialStackFrames[i]);
                if (viewById != null) {
                    if (this._BOUNDARY) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.ICustomTabsCallback && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtils(ConstraintLayout constraintLayout) {
        this.WakelockPlusApiCompanion = constraintLayout;
        float rotation = getRotation();
        if (rotation == 0.0f && Float.isNaN(this._CREATION)) {
            return;
        }
        this._CREATION = rotation;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this._CREATION = f;
        ToggleMessageCompanion();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.ICustomTabsServiceDefault = f;
        ToggleMessageCompanion();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.ICustomTabsCallbackStubProxy = f;
        ToggleMessageCompanion();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.CoroutineDebuggingKt = f;
        ToggleMessageCompanion();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.ICustomTabsCallback_Parcel = f;
        ToggleMessageCompanion();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.ICustomTabsCallbackStub = f;
        ToggleMessageCompanion();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.ICustomTabsService = f;
        ToggleMessageCompanion();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ColorUtils();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ColorUtils();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void IsEnabledMessageCompanion() {
        IsEnabledMessage();
        this.FlutterError = Float.NaN;
        this.ColorUtilsCompanion = Float.NaN;
        ConstraintWidget constraintWidget = ((ConstraintLayout.LayoutParams) getLayoutParams()).MediaBrowserCompatCustomActionResultReceiver;
        constraintWidget.WakelockPlusApi(0);
        constraintWidget.ColorUtilsCompanion(0);
        WakelockPlusApiCompanion();
        layout(((int) this.IsEnabledMessage) - getPaddingLeft(), ((int) this.Messages_gKt) - getPaddingTop(), ((int) this.ColorUtils) + getPaddingRight(), ((int) this.IsEnabledMessageCompanion) + getPaddingBottom());
        ToggleMessageCompanion();
    }

    private void IsEnabledMessage() {
        if (this.WakelockPlusApiCompanion == null || this.ToggleMessage == 0) {
            return;
        }
        View[] viewArr = this.ToggleMessageCompanion;
        if (viewArr == null || viewArr.length != this.ToggleMessage) {
            this.ToggleMessageCompanion = new View[this.ToggleMessage];
        }
        for (int i = 0; i < this.ToggleMessage; i++) {
            this.ToggleMessageCompanion[i] = this.WakelockPlusApiCompanion.getViewById(this.ArtificialStackFrames[i]);
        }
    }

    private void WakelockPlusApiCompanion() {
        if (this.WakelockPlusApiCompanion == null) {
            return;
        }
        if (this.WakelockPlusApi || Float.isNaN(this.FlutterError) || Float.isNaN(this.ColorUtilsCompanion)) {
            if (!Float.isNaN(this.CoroutineDebuggingKt) && !Float.isNaN(this.ICustomTabsCallback_Parcel)) {
                this.ColorUtilsCompanion = this.ICustomTabsCallback_Parcel;
                this.FlutterError = this.CoroutineDebuggingKt;
                return;
            }
            View[] viewArrColorUtilsCompanion = ColorUtilsCompanion(this.WakelockPlusApiCompanion);
            int left = viewArrColorUtilsCompanion[0].getLeft();
            int top = viewArrColorUtilsCompanion[0].getTop();
            int right = viewArrColorUtilsCompanion[0].getRight();
            int bottom = viewArrColorUtilsCompanion[0].getBottom();
            for (int i = 0; i < this.ToggleMessage; i++) {
                View view = viewArrColorUtilsCompanion[i];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.ColorUtils = right;
            this.IsEnabledMessageCompanion = bottom;
            this.IsEnabledMessage = left;
            this.Messages_gKt = top;
            this.FlutterError = Float.isNaN(this.CoroutineDebuggingKt) ? (left + right) / 2 : this.CoroutineDebuggingKt;
            if (Float.isNaN(this.ICustomTabsCallback_Parcel)) {
                this.ColorUtilsCompanion = (top + bottom) / 2;
            } else {
                this.ColorUtilsCompanion = this.ICustomTabsCallback_Parcel;
            }
        }
    }

    private void ToggleMessageCompanion() {
        if (this.WakelockPlusApiCompanion == null) {
            return;
        }
        if (this.ToggleMessageCompanion == null) {
            IsEnabledMessage();
        }
        WakelockPlusApiCompanion();
        double radians = Float.isNaN(this._CREATION) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : Math.toRadians(this._CREATION);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f = this.ICustomTabsServiceDefault;
        float f2 = this.ICustomTabsCallbackStubProxy;
        float f3 = -f2;
        for (int i = 0; i < this.ToggleMessage; i++) {
            View view = this.ToggleMessageCompanion[i];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f4 = left - this.FlutterError;
            float f5 = top - this.ColorUtilsCompanion;
            float f6 = this.ICustomTabsCallbackStub;
            float f7 = this.ICustomTabsService;
            view.setTranslationX(((((f * fCos) * f4) + ((f3 * fSin) * f5)) - f4) + f6);
            view.setTranslationY((((f4 * (f * fSin)) + ((f2 * fCos) * f5)) - f5) + f7);
            view.setScaleY(this.ICustomTabsCallbackStubProxy);
            view.setScaleX(this.ICustomTabsServiceDefault);
            if (!Float.isNaN(this._CREATION)) {
                view.setRotation(this._CREATION);
            }
        }
    }
}
