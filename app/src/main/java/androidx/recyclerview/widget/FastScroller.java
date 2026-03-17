package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
class FastScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {
    private static final int[] ICustomTabsCallbackDefault = {R.attr.state_pressed};
    private static final int[] _CREATION = new int[0];
    final ValueAnimator ArtificialStackFrames;
    int ColorUtilsCompanion;
    final Drawable CoroutineDebuggingKt;
    float FlutterError;
    private final Drawable ICustomTabsCallbackStub;
    private final int ICustomTabsCallbackStubProxy;
    private final StateListDrawable ICustomTabsCallback_Parcel;
    private final Runnable ICustomTabsServiceDefault;
    private final int ICustomTabsServiceStub;
    private final int ICustomTabsServiceStubProxy;
    private final RecyclerView.OnScrollListener ICustomTabsService_Parcel;
    private final int IEngagementSignalsCallbackDefault;
    private final int IPostMessageServiceDefault;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    RecyclerView Messages_gKt;
    final int WakelockPlusApi;
    int WakelockPlusApiCodec;
    final StateListDrawable WakelockPlusApiCompanionExternalSyntheticLambda1;
    float WakelockPlusApiCompanioncodec2;
    int _BOUNDARY;
    int ToggleMessageCompanion = 0;
    int WakelockPlusApiCompanion = 0;
    boolean ToggleMessage = false;
    boolean ColorUtils = false;
    int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private int ICustomTabsCallback = 0;
    private final int[] IEngagementSignalsCallback = new int[2];
    private final int[] ICustomTabsService = new int[2];

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(boolean z) {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.FastScroller$1 */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FastScroller fastScroller = FastScroller.this;
            int i = fastScroller.IsEnabledMessageCompanion;
            if (i == 1) {
                fastScroller.ArtificialStackFrames.cancel();
            } else if (i != 2) {
                return;
            }
            fastScroller.IsEnabledMessageCompanion = 3;
            ValueAnimator valueAnimator = fastScroller.ArtificialStackFrames;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            fastScroller.ArtificialStackFrames.setDuration(500L);
            fastScroller.ArtificialStackFrames.start();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.FastScroller$2 */
    class AnonymousClass2 extends RecyclerView.OnScrollListener {
        AnonymousClass2() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            FastScroller fastScroller = FastScroller.this;
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int iComputeVerticalScrollRange = fastScroller.Messages_gKt.computeVerticalScrollRange();
            int i3 = fastScroller.WakelockPlusApiCompanion;
            fastScroller.ToggleMessage = iComputeVerticalScrollRange - i3 > 0 && i3 >= fastScroller.WakelockPlusApi;
            int iComputeHorizontalScrollRange = fastScroller.Messages_gKt.computeHorizontalScrollRange();
            int i4 = fastScroller.ToggleMessageCompanion;
            boolean z = iComputeHorizontalScrollRange - i4 > 0 && i4 >= fastScroller.WakelockPlusApi;
            fastScroller.ColorUtils = z;
            boolean z2 = fastScroller.ToggleMessage;
            if (!z2 && !z) {
                if (fastScroller.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0) {
                    fastScroller.ColorUtils(0);
                    return;
                }
                return;
            }
            if (z2) {
                float f = i3;
                fastScroller.WakelockPlusApiCodec = (int) ((f * (iComputeVerticalScrollOffset + (f / 2.0f))) / iComputeVerticalScrollRange);
                fastScroller._BOUNDARY = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
            }
            if (fastScroller.ColorUtils) {
                float f2 = iComputeHorizontalScrollOffset;
                float f3 = i4;
                fastScroller.IsEnabledMessage = (int) ((f3 * (f2 + (f3 / 2.0f))) / iComputeHorizontalScrollRange);
                fastScroller.ColorUtilsCompanion = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
            }
            int i5 = fastScroller.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (i5 == 0 || i5 == 1) {
                fastScroller.ColorUtils(1);
            }
        }
    }

    FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.ArtificialStackFrames = valueAnimatorOfFloat;
        this.IsEnabledMessageCompanion = 0;
        AnonymousClass1 anonymousClass1 = new Runnable() { // from class: androidx.recyclerview.widget.FastScroller.1
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FastScroller fastScroller = FastScroller.this;
                int i4 = fastScroller.IsEnabledMessageCompanion;
                if (i4 == 1) {
                    fastScroller.ArtificialStackFrames.cancel();
                } else if (i4 != 2) {
                    return;
                }
                fastScroller.IsEnabledMessageCompanion = 3;
                ValueAnimator valueAnimator = fastScroller.ArtificialStackFrames;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                fastScroller.ArtificialStackFrames.setDuration(500L);
                fastScroller.ArtificialStackFrames.start();
            }
        };
        this.ICustomTabsServiceDefault = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.FastScroller.2
            AnonymousClass2() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i4, int i22) {
                FastScroller fastScroller = FastScroller.this;
                int iComputeHorizontalScrollOffset = recyclerView2.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
                int iComputeVerticalScrollRange = fastScroller.Messages_gKt.computeVerticalScrollRange();
                int i32 = fastScroller.WakelockPlusApiCompanion;
                fastScroller.ToggleMessage = iComputeVerticalScrollRange - i32 > 0 && i32 >= fastScroller.WakelockPlusApi;
                int iComputeHorizontalScrollRange = fastScroller.Messages_gKt.computeHorizontalScrollRange();
                int i42 = fastScroller.ToggleMessageCompanion;
                boolean z = iComputeHorizontalScrollRange - i42 > 0 && i42 >= fastScroller.WakelockPlusApi;
                fastScroller.ColorUtils = z;
                boolean z2 = fastScroller.ToggleMessage;
                if (!z2 && !z) {
                    if (fastScroller.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0) {
                        fastScroller.ColorUtils(0);
                        return;
                    }
                    return;
                }
                if (z2) {
                    float f = i32;
                    fastScroller.WakelockPlusApiCodec = (int) ((f * (iComputeVerticalScrollOffset + (f / 2.0f))) / iComputeVerticalScrollRange);
                    fastScroller._BOUNDARY = Math.min(i32, (i32 * i32) / iComputeVerticalScrollRange);
                }
                if (fastScroller.ColorUtils) {
                    float f2 = iComputeHorizontalScrollOffset;
                    float f3 = i42;
                    fastScroller.IsEnabledMessage = (int) ((f3 * (f2 + (f3 / 2.0f))) / iComputeHorizontalScrollRange);
                    fastScroller.ColorUtilsCompanion = Math.min(i42, (i42 * i42) / iComputeHorizontalScrollRange);
                }
                int i5 = fastScroller.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (i5 == 0 || i5 == 1) {
                    fastScroller.ColorUtils(1);
                }
            }
        };
        this.ICustomTabsService_Parcel = anonymousClass2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = stateListDrawable;
        this.CoroutineDebuggingKt = drawable;
        this.ICustomTabsCallback_Parcel = stateListDrawable2;
        this.ICustomTabsCallbackStub = drawable2;
        this.IEngagementSignalsCallbackDefault = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.IPostMessageServiceDefault = Math.max(i, drawable.getIntrinsicWidth());
        this.ICustomTabsCallbackStubProxy = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.ICustomTabsServiceStubProxy = Math.max(i, drawable2.getIntrinsicWidth());
        this.WakelockPlusApi = i2;
        this.ICustomTabsServiceStub = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new AnimatorListener());
        valueAnimatorOfFloat.addUpdateListener(new AnimatorUpdater());
        RecyclerView recyclerView2 = this.Messages_gKt;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.Messages_gKt.removeOnItemTouchListener(this);
                this.Messages_gKt.removeOnScrollListener(anonymousClass2);
                this.Messages_gKt.removeCallbacks(anonymousClass1);
            }
            this.Messages_gKt = recyclerView;
            recyclerView.addItemDecoration(this);
            this.Messages_gKt.addOnItemTouchListener(this);
            this.Messages_gKt.addOnScrollListener(anonymousClass2);
        }
    }

    final void ColorUtils(int i) {
        if (i == 2 && this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 2) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setState(ICustomTabsCallbackDefault);
            this.Messages_gKt.removeCallbacks(this.ICustomTabsServiceDefault);
        }
        if (i != 0) {
            ColorUtilsCompanion();
        } else {
            this.Messages_gKt.invalidate();
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 2 && i != 2) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setState(_CREATION);
            FlutterError(1200);
        } else if (i == 1) {
            FlutterError(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
    }

    private void ColorUtilsCompanion() {
        int i = this.IsEnabledMessageCompanion;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.ArtificialStackFrames.cancel();
            }
        }
        this.IsEnabledMessageCompanion = 1;
        ValueAnimator valueAnimator = this.ArtificialStackFrames;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.ArtificialStackFrames.setDuration(500L);
        this.ArtificialStackFrames.setStartDelay(0L);
        this.ArtificialStackFrames.start();
    }

    private void FlutterError(int i) {
        this.Messages_gKt.removeCallbacks(this.ICustomTabsServiceDefault);
        this.Messages_gKt.postDelayed(this.ICustomTabsServiceDefault, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.ToggleMessageCompanion != this.Messages_gKt.getWidth() || this.WakelockPlusApiCompanion != this.Messages_gKt.getHeight()) {
            this.ToggleMessageCompanion = this.Messages_gKt.getWidth();
            this.WakelockPlusApiCompanion = this.Messages_gKt.getHeight();
            ColorUtils(0);
            return;
        }
        if (this.IsEnabledMessageCompanion != 0) {
            if (this.ToggleMessage) {
                int i = this.ToggleMessageCompanion;
                int i2 = this.IEngagementSignalsCallbackDefault;
                int i3 = i - i2;
                int i4 = this.WakelockPlusApiCodec;
                int i5 = this._BOUNDARY;
                int i6 = i4 - (i5 / 2);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.setBounds(0, 0, i2, i5);
                this.CoroutineDebuggingKt.setBounds(0, 0, this.IPostMessageServiceDefault, this.WakelockPlusApiCompanion);
                if (ViewCompat.WakelockPlusApiCompanioncodec2(this.Messages_gKt) == 1) {
                    this.CoroutineDebuggingKt.draw(canvas);
                    canvas.translate(this.IEngagementSignalsCallbackDefault, i6);
                    canvas.scale(-1.0f, 1.0f);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-this.IEngagementSignalsCallbackDefault, -i6);
                } else {
                    canvas.translate(i3, 0.0f);
                    this.CoroutineDebuggingKt.draw(canvas);
                    canvas.translate(0.0f, i6);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.draw(canvas);
                    canvas.translate(-i3, -i6);
                }
            }
            if (this.ColorUtils) {
                int i7 = this.WakelockPlusApiCompanion;
                int i8 = this.ICustomTabsCallbackStubProxy;
                int i9 = this.IsEnabledMessage;
                int i10 = this.ColorUtilsCompanion;
                this.ICustomTabsCallback_Parcel.setBounds(0, 0, i10, i8);
                this.ICustomTabsCallbackStub.setBounds(0, 0, this.ToggleMessageCompanion, this.ICustomTabsServiceStubProxy);
                canvas.translate(0.0f, i7 - i8);
                this.ICustomTabsCallbackStub.draw(canvas);
                canvas.translate(i9 - (i10 / 2), 0.0f);
                this.ICustomTabsCallback_Parcel.draw(canvas);
                canvas.translate(-r2, -r7);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean ColorUtilsCompanion(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i == 1) {
            boolean zIsEnabledMessage = IsEnabledMessage(motionEvent.getX(), motionEvent.getY());
            boolean zColorUtilsCompanion = ColorUtilsCompanion(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zIsEnabledMessage && !zColorUtilsCompanion) {
                return false;
            }
            if (zColorUtilsCompanion) {
                this.ICustomTabsCallback = 1;
                this.FlutterError = (int) motionEvent.getX();
            } else if (zIsEnabledMessage) {
                this.ICustomTabsCallback = 2;
                this.WakelockPlusApiCompanioncodec2 = (int) motionEvent.getY();
            }
            ColorUtils(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(MotionEvent motionEvent) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zIsEnabledMessage = IsEnabledMessage(motionEvent.getX(), motionEvent.getY());
            boolean zColorUtilsCompanion = ColorUtilsCompanion(motionEvent.getX(), motionEvent.getY());
            if (zIsEnabledMessage || zColorUtilsCompanion) {
                if (zColorUtilsCompanion) {
                    this.ICustomTabsCallback = 1;
                    this.FlutterError = (int) motionEvent.getX();
                } else if (zIsEnabledMessage) {
                    this.ICustomTabsCallback = 2;
                    this.WakelockPlusApiCompanioncodec2 = (int) motionEvent.getY();
                }
                ColorUtils(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 2) {
            this.WakelockPlusApiCompanioncodec2 = 0.0f;
            this.FlutterError = 0.0f;
            ColorUtils(1);
            this.ICustomTabsCallback = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 2) {
            ColorUtilsCompanion();
            if (this.ICustomTabsCallback == 1) {
                float x2 = motionEvent.getX();
                int[] iArr = this.ICustomTabsService;
                int i = this.ICustomTabsServiceStub;
                iArr[0] = i;
                int i2 = this.ToggleMessageCompanion - i;
                iArr[1] = i2;
                float fMax = Math.max(i, Math.min(i2, x2));
                if (Math.abs(this.IsEnabledMessage - fMax) >= 2.0f) {
                    int iIsEnabledMessage = IsEnabledMessage(this.FlutterError, fMax, iArr, this.Messages_gKt.computeHorizontalScrollRange(), this.Messages_gKt.computeHorizontalScrollOffset(), this.ToggleMessageCompanion);
                    if (iIsEnabledMessage != 0) {
                        this.Messages_gKt.scrollBy(iIsEnabledMessage, 0);
                    }
                    this.FlutterError = fMax;
                }
            }
            if (this.ICustomTabsCallback == 2) {
                float y = motionEvent.getY();
                int[] iArr2 = this.IEngagementSignalsCallback;
                int i3 = this.ICustomTabsServiceStub;
                iArr2[0] = i3;
                int i4 = this.WakelockPlusApiCompanion - i3;
                iArr2[1] = i4;
                float fMax2 = Math.max(i3, Math.min(i4, y));
                if (Math.abs(this.WakelockPlusApiCodec - fMax2) >= 2.0f) {
                    int iIsEnabledMessage2 = IsEnabledMessage(this.WakelockPlusApiCompanioncodec2, fMax2, iArr2, this.Messages_gKt.computeVerticalScrollRange(), this.Messages_gKt.computeVerticalScrollOffset(), this.WakelockPlusApiCompanion);
                    if (iIsEnabledMessage2 != 0) {
                        this.Messages_gKt.scrollBy(0, iIsEnabledMessage2);
                    }
                    this.WakelockPlusApiCompanioncodec2 = fMax2;
                }
            }
        }
    }

    private static int IsEnabledMessage(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    private boolean IsEnabledMessage(float f, float f2) {
        if (ViewCompat.WakelockPlusApiCompanioncodec2(this.Messages_gKt) == 1 ? f <= this.IEngagementSignalsCallbackDefault : f >= this.ToggleMessageCompanion - this.IEngagementSignalsCallbackDefault) {
            int i = this.WakelockPlusApiCodec;
            int i2 = this._BOUNDARY / 2;
            if (f2 >= i - i2 && f2 <= i + i2) {
                return true;
            }
        }
        return false;
    }

    private boolean ColorUtilsCompanion(float f, float f2) {
        if (f2 >= this.WakelockPlusApiCompanion - this.ICustomTabsCallbackStubProxy) {
            int i = this.IsEnabledMessage;
            int i2 = this.ColorUtilsCompanion / 2;
            if (f >= i - i2 && f <= i + i2) {
                return true;
            }
        }
        return false;
    }

    class AnimatorListener extends AnimatorListenerAdapter {
        private boolean ColorUtilsCompanion = false;

        AnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = false;
            } else if (((Float) FastScroller.this.ArtificialStackFrames.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller.this.IsEnabledMessageCompanion = 0;
                FastScroller.this.ColorUtils(0);
            } else {
                FastScroller.this.IsEnabledMessageCompanion = 2;
                FastScroller.this.Messages_gKt.invalidate();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.ColorUtilsCompanion = true;
        }
    }

    class AnimatorUpdater implements ValueAnimator.AnimatorUpdateListener {
        AnimatorUpdater() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.WakelockPlusApiCompanionExternalSyntheticLambda1.setAlpha(iFloatValue);
            FastScroller.this.CoroutineDebuggingKt.setAlpha(iFloatValue);
            FastScroller.this.Messages_gKt.invalidate();
        }
    }
}
