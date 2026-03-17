package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {
    ConstraintSet ColorUtilsCompanion;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }

    public static class LayoutParams extends ConstraintLayout.LayoutParams {
        public float MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        public boolean MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
        public float MediaBrowserCompatItemCallback;
        public float MediaBrowserCompatItemCallbackItemCallbackApi23;
        public float MediaBrowserCompatItemReceiver;
        public float MediaBrowserCompatMediaBrowserImpl;
        public float MediaBrowserCompatMediaBrowserImplApi21;
        public float MediaBrowserCompatMediaBrowserImplApi211;
        public float MediaBrowserCompatMediaBrowserImplApi212;
        public float MediaBrowserCompatMediaBrowserImplApi213;
        public float MediaBrowserCompatMediaBrowserImplApi214;
        public float MediaBrowserCompatMediaBrowserImplApi215;
        public float MediaBrowserCompatMediaBrowserImplApi216;

        public LayoutParams() {
            super(-2, -2);
            this.MediaBrowserCompatItemCallback = 1.0f;
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = false;
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi21 = 0.0f;
            this.MediaBrowserCompatItemReceiver = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi211 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImpl = 1.0f;
            this.MediaBrowserCompatItemCallbackItemCallbackApi23 = 1.0f;
            this.MediaBrowserCompatMediaBrowserImplApi213 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi214 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi212 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi216 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi215 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.MediaBrowserCompatItemCallback = 1.0f;
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = false;
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi21 = 0.0f;
            this.MediaBrowserCompatItemReceiver = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi211 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImpl = 1.0f;
            this.MediaBrowserCompatItemCallbackItemCallbackApi23 = 1.0f;
            this.MediaBrowserCompatMediaBrowserImplApi213 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi214 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi212 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi216 = 0.0f;
            this.MediaBrowserCompatMediaBrowserImplApi215 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RatingCompatStarStyle);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.RatingCompatApi19Impl) {
                    this.MediaBrowserCompatItemCallback = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatItemCallback);
                } else if (index == R.styleable.RatingCompat1) {
                    this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
                    this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = true;
                } else if (index == R.styleable.IMediaControllerCallbackStub) {
                    this.MediaBrowserCompatItemReceiver = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatItemReceiver);
                } else if (index == R.styleable.RatingCompatStyle) {
                    this.MediaBrowserCompatMediaBrowserImplApi211 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImplApi211);
                } else if (index == R.styleable.IMediaControllerCallbackStubProxy) {
                    this.MediaBrowserCompatMediaBrowserImplApi21 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImplApi21);
                } else if (index == R.styleable.IMediaControllerCallbackDefault) {
                    this.MediaBrowserCompatMediaBrowserImpl = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImpl);
                } else if (index == R.styleable.IMediaControllerCallback) {
                    this.MediaBrowserCompatItemCallbackItemCallbackApi23 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatItemCallbackItemCallbackApi23);
                } else if (index == R.styleable.IMediaSessionDefault) {
                    this.MediaBrowserCompatMediaBrowserImplApi213 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImplApi213);
                } else if (index == R.styleable.IMediaControllerCallback_Parcel) {
                    this.MediaBrowserCompatMediaBrowserImplApi214 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImplApi214);
                } else if (index == R.styleable.IMediaSessionStub) {
                    this.MediaBrowserCompatMediaBrowserImplApi212 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImplApi212);
                } else if (index == R.styleable.IMediaSession) {
                    this.MediaBrowserCompatMediaBrowserImplApi216 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImplApi216);
                } else if (index == R.styleable.IMediaSessionStubProxy) {
                    this.MediaBrowserCompatMediaBrowserImplApi215 = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatMediaBrowserImplApi215);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
