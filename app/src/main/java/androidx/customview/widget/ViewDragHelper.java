package androidx.customview.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDragHelper {
    private static final Interpolator WakelockPlusApiCompanionExternalSyntheticLambda0 = new Interpolator() { // from class: androidx.customview.widget.ViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public int ArtificialStackFrames;
    public int ColorUtilsCompanion;
    private int[] CoroutineDebuggingKt;
    public View FlutterError;
    private float ICustomTabsCallback;
    private int[] ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private final ViewGroup ICustomTabsCallbackStubProxy;
    private OverScroller ICustomTabsService;
    public int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public float[] Messages_gKt;
    public float[] ToggleMessage;
    public float[] ToggleMessageCompanion;
    public float WakelockPlusApi;
    public VelocityTracker WakelockPlusApiCodec;
    public float[] WakelockPlusApiCompanion;
    public int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public int WakelockPlusApiCompanioncodec2;
    private int[] _BOUNDARY;
    private final Callback _CREATION;
    public int ColorUtils = -1;
    private final Runnable ICustomTabsServiceDefault = new Runnable() { // from class: androidx.customview.widget.ViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.ColorUtils(0);
        }
    };

    public static abstract class Callback {
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            return 0;
        }

        public int clampViewPositionVertical(View view, int i, int i2) {
            return 0;
        }

        public int getOrderedChildIndex(int i) {
            return i;
        }

        public int getViewHorizontalDragRange(View view) {
            return 0;
        }

        public int getViewVerticalDragRange(View view) {
            return 0;
        }

        public void onEdgeDragStarted(int i, int i2) {
        }

        public boolean onEdgeLock(int i) {
            return false;
        }

        public void onEdgeTouched(int i, int i2) {
        }

        public void onViewCaptured(View view, int i) {
        }

        public void onViewDragStateChanged(int i) {
        }

        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
        }

        public void onViewReleased(View view, float f, float f2) {
        }

        public abstract boolean tryCaptureView(View view, int i);
    }

    public static ViewDragHelper IsEnabledMessage(ViewGroup viewGroup, Callback callback) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    private ViewDragHelper(Context context, ViewGroup viewGroup, Callback callback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (callback == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.ICustomTabsCallbackStubProxy = viewGroup;
        this._CREATION = callback;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = i;
        this.ArtificialStackFrames = viewConfiguration.getScaledTouchSlop();
        this.ICustomTabsCallback = viewConfiguration.getScaledMaximumFlingVelocity();
        this.WakelockPlusApi = viewConfiguration.getScaledMinimumFlingVelocity();
        this.ICustomTabsService = new OverScroller(context, WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final void IsEnabledMessage(View view, int i) {
        if (view.getParent() != this.ICustomTabsCallbackStubProxy) {
            StringBuilder sb = new StringBuilder("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
            sb.append(this.ICustomTabsCallbackStubProxy);
            sb.append(")");
            throw new IllegalArgumentException(sb.toString());
        }
        this.FlutterError = view;
        this.ColorUtils = i;
        this._CREATION.onViewCaptured(view, i);
        ColorUtils(1);
    }

    public final void ColorUtilsCompanion() {
        this.ColorUtils = -1;
        FlutterError();
        VelocityTracker velocityTracker = this.WakelockPlusApiCodec;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.WakelockPlusApiCodec = null;
        }
        if (this.IsEnabledMessage == 2) {
            int currX = this.ICustomTabsService.getCurrX();
            int currY = this.ICustomTabsService.getCurrY();
            this.ICustomTabsService.abortAnimation();
            int currX2 = this.ICustomTabsService.getCurrX();
            int currY2 = this.ICustomTabsService.getCurrY();
            this._CREATION.onViewPositionChanged(this.FlutterError, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        ColorUtils(0);
    }

    public final boolean ColorUtilsCompanion(View view, int i, int i2) {
        this.FlutterError = view;
        this.ColorUtils = -1;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, i2, 0, 0);
        if (!zIsEnabledMessageCompanion && this.IsEnabledMessage == 0 && this.FlutterError != null) {
            this.FlutterError = null;
        }
        return zIsEnabledMessageCompanion;
    }

    public final boolean ColorUtils(int i, int i2) {
        if (!this.ICustomTabsCallbackStub) {
            throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        }
        return IsEnabledMessageCompanion(i, i2, (int) this.WakelockPlusApiCodec.getXVelocity(this.ColorUtils), (int) this.WakelockPlusApiCodec.getYVelocity(this.ColorUtils));
    }

    private boolean IsEnabledMessageCompanion(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.FlutterError.getLeft();
        int top = this.FlutterError.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        int i7 = 0;
        if (i5 == 0 && i6 == 0) {
            this.ICustomTabsService.abortAnimation();
            ColorUtils(0);
            return false;
        }
        View view = this.FlutterError;
        int i8 = (int) this.WakelockPlusApi;
        int i9 = (int) this.ICustomTabsCallback;
        int iAbs = Math.abs(i3);
        if (iAbs < i8) {
            i3 = 0;
        } else if (iAbs > i9) {
            i3 = i3 <= 0 ? -i9 : i9;
        }
        int i10 = (int) this.WakelockPlusApi;
        int i11 = (int) this.ICustomTabsCallback;
        int iAbs2 = Math.abs(i4);
        if (iAbs2 < i10) {
            i4 = i7;
        } else if (iAbs2 > i11) {
            if (i4 <= 0) {
                i7 = -i11;
                i4 = i7;
            } else {
                i4 = i11;
            }
        }
        int iAbs3 = Math.abs(i5);
        int iAbs4 = Math.abs(i6);
        int iAbs5 = Math.abs(i3);
        int iAbs6 = Math.abs(i4);
        int i12 = iAbs5 + iAbs6;
        int i13 = iAbs3 + iAbs4;
        if (i3 != 0) {
            f = iAbs5;
            f2 = i12;
        } else {
            f = iAbs3;
            f2 = i13;
        }
        float f5 = f / f2;
        if (i4 != 0) {
            f3 = iAbs6;
            f4 = i12;
        } else {
            f3 = iAbs4;
            f4 = i13;
        }
        this.ICustomTabsService.startScroll(left, top, i5, i6, (int) ((IsEnabledMessageCompanion(i5, i3, this._CREATION.getViewHorizontalDragRange(view)) * f5) + (IsEnabledMessageCompanion(i6, i4, this._CREATION.getViewVerticalDragRange(view)) * (f3 / f4))));
        ColorUtils(2);
        return true;
    }

    private int IsEnabledMessageCompanion(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        float width = this.ICustomTabsCallbackStubProxy.getWidth() / 2;
        float fSin = (float) Math.sin((Math.min(1.0f, Math.abs(i) / r0) - 0.5f) * 0.47123894f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs((width + (fSin * width)) / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, 600);
    }

    public final boolean ColorUtils() {
        if (this.IsEnabledMessage == 2) {
            boolean zComputeScrollOffset = this.ICustomTabsService.computeScrollOffset();
            int currX = this.ICustomTabsService.getCurrX();
            int currY = this.ICustomTabsService.getCurrY();
            int left = currX - this.FlutterError.getLeft();
            int top = currY - this.FlutterError.getTop();
            if (left != 0) {
                ViewCompat.ColorUtils(this.FlutterError, left);
            }
            if (top != 0) {
                ViewCompat.FlutterError(this.FlutterError, top);
            }
            if (left != 0 || top != 0) {
                this._CREATION.onViewPositionChanged(this.FlutterError, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.ICustomTabsService.getFinalX() && currY == this.ICustomTabsService.getFinalY()) {
                this.ICustomTabsService.abortAnimation();
            } else if (!zComputeScrollOffset) {
            }
            this.ICustomTabsCallbackStubProxy.post(this.ICustomTabsServiceDefault);
        }
        return this.IsEnabledMessage == 2;
    }

    private void FlutterError(float f, float f2) {
        this.ICustomTabsCallbackStub = true;
        this._CREATION.onViewReleased(this.FlutterError, f, f2);
        this.ICustomTabsCallbackStub = false;
        if (this.IsEnabledMessage == 1) {
            ColorUtils(0);
        }
    }

    public final void FlutterError() {
        float[] fArr = this.Messages_gKt;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.WakelockPlusApiCompanion, 0.0f);
        Arrays.fill(this.ToggleMessageCompanion, 0.0f);
        Arrays.fill(this.ToggleMessage, 0.0f);
        Arrays.fill(this._BOUNDARY, 0);
        Arrays.fill(this.CoroutineDebuggingKt, 0);
        Arrays.fill(this.ICustomTabsCallbackDefault, 0);
        this.WakelockPlusApiCompanioncodec2 = 0;
    }

    private void FlutterError(float f, float f2, int i) {
        float[] fArr = this.Messages_gKt;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.WakelockPlusApiCompanion;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.ToggleMessageCompanion;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.ToggleMessage;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this._BOUNDARY;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.CoroutineDebuggingKt;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.ICustomTabsCallbackDefault;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.Messages_gKt = fArr2;
            this.WakelockPlusApiCompanion = fArr3;
            this.ToggleMessageCompanion = fArr4;
            this.ToggleMessage = fArr5;
            this._BOUNDARY = iArr;
            this.CoroutineDebuggingKt = iArr2;
            this.ICustomTabsCallbackDefault = iArr3;
        }
        float[] fArr9 = this.Messages_gKt;
        this.ToggleMessageCompanion[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.WakelockPlusApiCompanion;
        this.ToggleMessage[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this._BOUNDARY;
        int i3 = (int) f;
        int i4 = (int) f2;
        int i5 = i3 < this.ICustomTabsCallbackStubProxy.getLeft() + this.ColorUtilsCompanion ? 1 : 0;
        if (i4 < this.ICustomTabsCallbackStubProxy.getTop() + this.ColorUtilsCompanion) {
            i5 |= 4;
        }
        if (i3 > this.ICustomTabsCallbackStubProxy.getRight() - this.ColorUtilsCompanion) {
            i5 |= 2;
        }
        if (i4 > this.ICustomTabsCallbackStubProxy.getBottom() - this.ColorUtilsCompanion) {
            i5 |= 8;
        }
        iArr7[i] = i5;
        this.WakelockPlusApiCompanioncodec2 |= 1 << i;
    }

    private void FlutterError(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if ((this.WakelockPlusApiCompanioncodec2 & (1 << pointerId)) != 0) {
                float x2 = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.ToggleMessageCompanion[pointerId] = x2;
                this.ToggleMessage[pointerId] = y;
            }
        }
    }

    final void ColorUtils(int i) {
        this.ICustomTabsCallbackStubProxy.removeCallbacks(this.ICustomTabsServiceDefault);
        if (this.IsEnabledMessage != i) {
            this.IsEnabledMessage = i;
            this._CREATION.onViewDragStateChanged(i);
            if (this.IsEnabledMessage == 0) {
                this.FlutterError = null;
            }
        }
    }

    private boolean FlutterError(View view, int i) {
        if (view == this.FlutterError && this.ColorUtils == i) {
            return true;
        }
        if (view == null || !this._CREATION.tryCaptureView(view, i)) {
            return false;
        }
        this.ColorUtils = i;
        IsEnabledMessage(view, i);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.ViewDragHelper.IsEnabledMessageCompanion(android.view.MotionEvent):boolean");
    }

    public final void ColorUtilsCompanion(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            this.ColorUtils = -1;
            FlutterError();
            VelocityTracker velocityTracker = this.WakelockPlusApiCodec;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.WakelockPlusApiCodec = null;
            }
        }
        if (this.WakelockPlusApiCodec == null) {
            this.WakelockPlusApiCodec = VelocityTracker.obtain();
        }
        this.WakelockPlusApiCodec.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewColorUtilsCompanion = ColorUtilsCompanion((int) x2, (int) y);
            FlutterError(x2, y, pointerId);
            FlutterError(viewColorUtilsCompanion, pointerId);
            int i = this._BOUNDARY[pointerId] & this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i != 0) {
                this._CREATION.onEdgeTouched(i, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.IsEnabledMessage == 1) {
                IsEnabledMessage();
            }
            this.ColorUtils = -1;
            FlutterError();
            VelocityTracker velocityTracker2 = this.WakelockPlusApiCodec;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.WakelockPlusApiCodec = null;
                return;
            }
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.IsEnabledMessage == 1) {
                    FlutterError(0.0f, 0.0f);
                }
                this.ColorUtils = -1;
                FlutterError();
                VelocityTracker velocityTracker3 = this.WakelockPlusApiCodec;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.WakelockPlusApiCodec = null;
                    return;
                }
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x3 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                FlutterError(x3, y2, pointerId2);
                if (this.IsEnabledMessage == 0) {
                    FlutterError(ColorUtilsCompanion((int) x3, (int) y2), pointerId2);
                    int i2 = this._BOUNDARY[pointerId2] & this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    if (i2 != 0) {
                        this._CREATION.onEdgeTouched(i2, pointerId2);
                        return;
                    }
                    return;
                }
                if (IsEnabledMessage(this.FlutterError, (int) x3, (int) y2)) {
                    FlutterError(this.FlutterError, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.IsEnabledMessage == 1 && pointerId3 == this.ColorUtils) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i >= pointerCount) {
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i);
                        if (pointerId4 != this.ColorUtils) {
                            View viewColorUtilsCompanion2 = ColorUtilsCompanion((int) motionEvent.getX(i), (int) motionEvent.getY(i));
                            View view = this.FlutterError;
                            if (viewColorUtilsCompanion2 == view && FlutterError(view, pointerId4)) {
                                if (this.ColorUtils == -1) {
                                    break;
                                }
                            }
                        }
                        i++;
                    }
                    IsEnabledMessage();
                }
                ColorUtilsCompanion(pointerId3);
                return;
            }
            return;
        }
        if (this.IsEnabledMessage != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            for (int i3 = 0; i3 < pointerCount2; i3++) {
                int pointerId5 = motionEvent.getPointerId(i3);
                if ((this.WakelockPlusApiCompanioncodec2 & (1 << pointerId5)) != 0) {
                    float x4 = motionEvent.getX(i3);
                    float y3 = motionEvent.getY(i3);
                    float f = x4 - this.Messages_gKt[pointerId5];
                    float f2 = y3 - this.WakelockPlusApiCompanion[pointerId5];
                    ColorUtils(f, f2, pointerId5);
                    if (this.IsEnabledMessage == 1) {
                        break;
                    }
                    View viewColorUtilsCompanion3 = ColorUtilsCompanion((int) x4, (int) y3);
                    if (IsEnabledMessage(viewColorUtilsCompanion3, f, f2) && FlutterError(viewColorUtilsCompanion3, pointerId5)) {
                        break;
                    }
                }
            }
            FlutterError(motionEvent);
            return;
        }
        int i4 = this.ColorUtils;
        if (((this.WakelockPlusApiCompanioncodec2 & (1 << i4)) != 0 ? 1 : 0) != 0) {
            int iFindPointerIndex = motionEvent.findPointerIndex(i4);
            float x5 = motionEvent.getX(iFindPointerIndex);
            float y4 = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.ToggleMessageCompanion;
            int i5 = this.ColorUtils;
            int i6 = (int) (x5 - fArr[i5]);
            int i7 = (int) (y4 - this.ToggleMessage[i5]);
            int left = this.FlutterError.getLeft() + i6;
            int top = this.FlutterError.getTop() + i7;
            int left2 = this.FlutterError.getLeft();
            int top2 = this.FlutterError.getTop();
            if (i6 != 0) {
                left = this._CREATION.clampViewPositionHorizontal(this.FlutterError, left, i6);
                ViewCompat.ColorUtils(this.FlutterError, left - left2);
            }
            int i8 = left;
            if (i7 != 0) {
                top = this._CREATION.clampViewPositionVertical(this.FlutterError, top, i7);
                ViewCompat.FlutterError(this.FlutterError, top - top2);
            }
            int i9 = top;
            if (i6 != 0 || i7 != 0) {
                this._CREATION.onViewPositionChanged(this.FlutterError, i8, i9, i8 - left2, i9 - top2);
            }
            FlutterError(motionEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.ViewDragHelper$Callback] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void ColorUtils(float f, float f2, int i) {
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(f, f2, i, 1);
        ?? r0 = zIsEnabledMessageCompanion;
        if (IsEnabledMessageCompanion(f2, f, i, 4)) {
            r0 = (zIsEnabledMessageCompanion ? 1 : 0) | 4;
        }
        ?? r02 = r0;
        if (IsEnabledMessageCompanion(f, f2, i, 2)) {
            r02 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r03 = r02;
        if (IsEnabledMessageCompanion(f2, f, i, 8)) {
            r03 = (r02 == true ? 1 : 0) | 8;
        }
        if (r03 != 0) {
            int[] iArr = this.CoroutineDebuggingKt;
            iArr[i] = iArr[i] | r03;
            this._CREATION.onEdgeDragStarted(r03, i);
        }
    }

    private boolean IsEnabledMessageCompanion(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this._BOUNDARY[i] & i2) != i2 || (this.WakelockPlusApiCompanionExternalSyntheticLambda1 & i2) == 0 || (this.ICustomTabsCallbackDefault[i] & i2) == i2 || (this.CoroutineDebuggingKt[i] & i2) == i2) {
            return false;
        }
        float f3 = this.ArtificialStackFrames;
        if (fAbs <= f3 && fAbs2 <= f3) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this._CREATION.onEdgeLock(i2)) {
            return (this.CoroutineDebuggingKt[i] & i2) == 0 && fAbs > ((float) this.ArtificialStackFrames);
        }
        int[] iArr = this.ICustomTabsCallbackDefault;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    private boolean IsEnabledMessage(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this._CREATION.getViewHorizontalDragRange(view) > 0;
        boolean z2 = this._CREATION.getViewVerticalDragRange(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.ArtificialStackFrames) : z2 && Math.abs(f2) > ((float) this.ArtificialStackFrames);
        }
        int i = this.ArtificialStackFrames;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    private void IsEnabledMessage() {
        this.WakelockPlusApiCodec.computeCurrentVelocity(1000, this.ICustomTabsCallback);
        float xVelocity = this.WakelockPlusApiCodec.getXVelocity(this.ColorUtils);
        float f = this.WakelockPlusApi;
        float f2 = this.ICustomTabsCallback;
        float fAbs = Math.abs(xVelocity);
        float f3 = 0.0f;
        if (fAbs < f) {
            xVelocity = 0.0f;
        } else if (fAbs > f2) {
            xVelocity = xVelocity <= 0.0f ? -f2 : f2;
        }
        float yVelocity = this.WakelockPlusApiCodec.getYVelocity(this.ColorUtils);
        float f4 = this.WakelockPlusApi;
        float f5 = this.ICustomTabsCallback;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f4) {
            if (fAbs2 <= f5) {
                f3 = yVelocity;
            } else if (yVelocity <= 0.0f) {
                yVelocity = -f5;
                f3 = yVelocity;
            } else {
                f3 = f5;
            }
        }
        FlutterError(xVelocity, f3);
    }

    public static boolean IsEnabledMessage(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    public final View ColorUtilsCompanion(int i, int i2) {
        for (int childCount = this.ICustomTabsCallbackStubProxy.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.ICustomTabsCallbackStubProxy.getChildAt(this._CREATION.getOrderedChildIndex(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    private void ColorUtilsCompanion(int i) {
        float[] fArr = this.Messages_gKt;
        if (fArr != null) {
            int i2 = this.WakelockPlusApiCompanioncodec2;
            int i3 = 1 << i;
            if ((i3 & i2) == 0) {
                return;
            }
            fArr[i] = 0.0f;
            this.WakelockPlusApiCompanion[i] = 0.0f;
            this.ToggleMessageCompanion[i] = 0.0f;
            this.ToggleMessage[i] = 0.0f;
            this._BOUNDARY[i] = 0;
            this.CoroutineDebuggingKt[i] = 0;
            this.ICustomTabsCallbackDefault[i] = 0;
            this.WakelockPlusApiCompanioncodec2 = (~i3) & i2;
        }
    }

    public static ViewDragHelper FlutterError(ViewGroup viewGroup, float f, Callback callback) {
        ViewDragHelper viewDragHelper = new ViewDragHelper(viewGroup.getContext(), viewGroup, callback);
        viewDragHelper.ArtificialStackFrames = (int) (viewDragHelper.ArtificialStackFrames * (1.0f / f));
        return viewDragHelper;
    }
}
