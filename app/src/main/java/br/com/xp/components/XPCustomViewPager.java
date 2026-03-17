package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import br.com.xp.xpviewcomponents.R;

/* JADX INFO: loaded from: classes6.dex */
public class XPCustomViewPager extends ViewPager {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private int Messages_gKt;

    public XPCustomViewPager(Context context) {
        super(context);
        this.Messages_gKt = 0;
    }

    public XPCustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ColorUtils(context, attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0 ? this.Messages_gKt == 1 : this.Messages_gKt == 1) {
            motionEvent = FlutterError(motionEvent);
            int i3 = WakelockPlusApi + 29;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this.Messages_gKt != 1) {
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            int i4 = ToggleMessage + 47;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return zOnInterceptTouchEvent;
        }
        boolean zOnInterceptHoverEvent = super.onInterceptHoverEvent(FlutterError(motionEvent));
        FlutterError(motionEvent);
        int i6 = ToggleMessage + 103;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        return zOnInterceptHoverEvent;
    }

    public void setSwipeOrientation(int i) {
        int i2 = 2 % 2;
        if (i != 0) {
            int i3 = ToggleMessage + 31;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0 ? i != 1 : i != 1) {
                throw new IllegalStateException("SwipeGesture Orientation can be either XPCustomViewPager.HORIZONTAL or XPCustomViewPager.VERTICAL");
            }
        }
        this.Messages_gKt = i;
        FlutterError();
        int i4 = ToggleMessage + 59;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils(Context context, AttributeSet attributeSet) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OnBackInstancejob11);
        this.Messages_gKt = typedArrayObtainStyledAttributes.getInteger(R.styleable.PredictiveBackHandlerCallback, 0);
        typedArrayObtainStyledAttributes.recycle();
        FlutterError();
        int i4 = WakelockPlusApi + 97;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (this.Messages_gKt == 1) {
            setPageTransformer(true, new VerticalPageTransformer(this, (byte) 0));
            setOverScrollMode(2);
            int i4 = WakelockPlusApi + 33;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private MotionEvent FlutterError(MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        float width = getWidth();
        float height = getHeight();
        motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
        int i4 = ToggleMessage + 9;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return motionEvent;
    }

    class VerticalPageTransformer implements ViewPager.PageTransformer {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private VerticalPageTransformer() {
        }

        @Override // androidx.viewpager.widget.ViewPager.PageTransformer
        public final void IsEnabledMessageCompanion(View view, float f) {
            float height;
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (f >= -1.0f) {
                int i5 = i3 + 89;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                if (f <= 1.0f) {
                    int i7 = i3 + 35;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        view.setAlpha(0.0f);
                        view.setTranslationX(view.getWidth() % (-f));
                        height = f - view.getHeight();
                    } else {
                        view.setAlpha(1.0f);
                        view.setTranslationX(view.getWidth() * (-f));
                        height = f * view.getHeight();
                    }
                    view.setTranslationY(height);
                    return;
                }
            }
            view.setAlpha(0.0f);
            int i8 = ColorUtils + 19;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                throw null;
            }
        }

        /* synthetic */ VerticalPageTransformer(XPCustomViewPager xPCustomViewPager, byte b) {
            this();
        }
    }
}
