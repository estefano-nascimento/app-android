package androidx.transition;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
class ViewOverlayApi14 implements ViewOverlayImpl {
    protected OverlayViewGroup ColorUtilsCompanion;

    @Override // androidx.transition.ViewOverlayImpl
    public void ColorUtils(Drawable drawable) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void IsEnabledMessage(Drawable drawable) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(drawable);
    }

    static class OverlayViewGroup extends ViewGroup {
        static Method FlutterError;
        View ColorUtils;
        private boolean ColorUtilsCompanion;
        ArrayList<Drawable> IsEnabledMessage;
        ViewGroup IsEnabledMessageCompanion;

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        static {
            try {
                FlutterError = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", Integer.TYPE, Integer.TYPE, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        public void IsEnabledMessageCompanion(Drawable drawable) {
            IsEnabledMessage();
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new ArrayList<>();
            }
            if (this.IsEnabledMessage.contains(drawable)) {
                return;
            }
            this.IsEnabledMessage.add(drawable);
            invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }

        public void ColorUtilsCompanion(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.IsEnabledMessage;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                FlutterError();
            }
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.IsEnabledMessage) != null && arrayList.contains(drawable));
        }

        public void IsEnabledMessageCompanion(View view) {
            IsEnabledMessage();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.IsEnabledMessageCompanion && viewGroup.getParent() != null && ViewCompat.IEngagementSignalsCallbackStubProxy(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.IsEnabledMessageCompanion.getLocationOnScreen(iArr2);
                    ViewCompat.ColorUtils(view, iArr[0] - iArr2[0]);
                    ViewCompat.FlutterError(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        public void IsEnabledMessage(View view) {
            super.removeView(view);
            FlutterError();
        }

        private void IsEnabledMessage() {
            if (this.ColorUtilsCompanion) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        private void FlutterError() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.IsEnabledMessage;
                if (arrayList == null || arrayList.size() == 0) {
                    this.ColorUtilsCompanion = true;
                    this.IsEnabledMessageCompanion.removeView(this);
                }
            }
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            this.IsEnabledMessageCompanion.getLocationOnScreen(new int[2]);
            this.ColorUtils.getLocationOnScreen(new int[2]);
            canvas.translate(r0[0] - r1[0], r0[1] - r1[1]);
            canvas.clipRect(new Rect(0, 0, this.ColorUtils.getWidth(), this.ColorUtils.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.IsEnabledMessage;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.IsEnabledMessage.get(i).draw(canvas);
            }
        }

        private void FlutterError(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.IsEnabledMessageCompanion.getLocationOnScreen(iArr2);
            this.ColorUtils.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.IsEnabledMessageCompanion == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.IsEnabledMessageCompanion != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                FlutterError(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }
    }
}
