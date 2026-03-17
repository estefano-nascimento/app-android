package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewStubCompat extends View {
    private OnInflateListener ColorUtils;
    private LayoutInflater ColorUtilsCompanion;
    private int FlutterError;
    private int IsEnabledMessage;
    private WeakReference<View> IsEnabledMessageCompanion;

    public interface OnInflateListener {
        void ColorUtils(ViewStubCompat viewStubCompat, View view);
    }

    @Override // android.view.View
    protected final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.IsEnabledMessage = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.getViewModelStore, i, 0);
        this.FlutterError = typedArrayObtainStyledAttributes.getResourceId(R.styleable.initializeViewTreeOwners, -1);
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getResourceId(R.styleable.invalidateMenu, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(R.styleable.onActivityResult, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        WeakReference<View> weakReference = this.IsEnabledMessageCompanion;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            FlutterError();
        }
    }

    public final View FlutterError() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.IsEnabledMessage != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflaterFrom = this.ColorUtilsCompanion;
            if (layoutInflaterFrom == null) {
                layoutInflaterFrom = LayoutInflater.from(getContext());
            }
            View viewInflate = layoutInflaterFrom.inflate(this.IsEnabledMessage, viewGroup, false);
            int i = this.FlutterError;
            if (i != -1) {
                viewInflate.setId(i);
            }
            int iIndexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
            } else {
                viewGroup.addView(viewInflate, iIndexOfChild);
            }
            this.IsEnabledMessageCompanion = new WeakReference<>(viewInflate);
            OnInflateListener onInflateListener = this.ColorUtils;
            if (onInflateListener != null) {
                onInflateListener.ColorUtils(this, viewInflate);
            }
            return viewInflate;
        }
        throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
    }

    public final void setOnInflateListener(OnInflateListener onInflateListener) {
        this.ColorUtils = onInflateListener;
    }

    public final void setLayoutResource(int i) {
        this.IsEnabledMessage = i;
    }

    public final void setLayoutInflater(LayoutInflater layoutInflater) {
        this.ColorUtilsCompanion = layoutInflater;
    }

    public final void setInflatedId(int i) {
        this.FlutterError = i;
    }
}
