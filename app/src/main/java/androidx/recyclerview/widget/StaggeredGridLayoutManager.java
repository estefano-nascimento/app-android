package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {
    OrientationHelper ColorUtilsCompanion;
    private SavedState CoroutineDebuggingKt;
    private final LayoutState ICustomTabsCallback;
    private int[] ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStubProxy;
    private int ICustomTabsCallback_Parcel;
    OrientationHelper Messages_gKt;
    Span[] ToggleMessageCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;
    private BitSet _CREATION;
    boolean ColorUtils = false;
    boolean WakelockPlusApi = false;
    int IsEnabledMessage = -1;
    int FlutterError = Integer.MIN_VALUE;
    LazySpanLookup IsEnabledMessageCompanion = new LazySpanLookup();
    private int WakelockPlusApiCodec = 2;
    private final Rect ICustomTabsServiceDefault = new Rect();
    private final AnchorInfo WakelockPlusApiCompanion = new AnchorInfo();
    private boolean ArtificialStackFrames = false;
    private boolean ICustomTabsCallbackStub = true;
    private final Runnable ToggleMessage = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.IsEnabledMessageCompanion();
        }
    };

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.ICustomTabsCallbackStubProxy = -1;
        RecyclerView.LayoutManager.Properties properties = getProperties(context, attributeSet, i, i2);
        int i3 = properties.IsEnabledMessage;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i3 != this._BOUNDARY) {
            this._BOUNDARY = i3;
            OrientationHelper orientationHelper = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = this.Messages_gKt;
            this.Messages_gKt = orientationHelper;
            requestLayout();
        }
        int i4 = properties.ColorUtilsCompanion;
        assertNotInLayoutOrScroll(null);
        if (i4 != this.ICustomTabsCallbackStubProxy) {
            LazySpanLookup lazySpanLookup = this.IsEnabledMessageCompanion;
            int[] iArr = lazySpanLookup.ColorUtils;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            lazySpanLookup.FlutterError = null;
            requestLayout();
            this.ICustomTabsCallbackStubProxy = i4;
            this._CREATION = new BitSet(this.ICustomTabsCallbackStubProxy);
            this.ToggleMessageCompanion = new Span[this.ICustomTabsCallbackStubProxy];
            for (int i5 = 0; i5 < this.ICustomTabsCallbackStubProxy; i5++) {
                this.ToggleMessageCompanion[i5] = new Span(i5);
            }
            requestLayout();
        }
        IsEnabledMessage(properties.ColorUtils);
        this.ICustomTabsCallback = new LayoutState();
        this.ColorUtilsCompanion = OrientationHelper.ColorUtils(this, this._BOUNDARY);
        this.Messages_gKt = OrientationHelper.ColorUtils(this, 1 - this._BOUNDARY);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[PHI: r0
      0x0036: PHI (r0v9 int) = (r0v6 int), (r0v21 int) binds: [B:23:0x004c, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean IsEnabledMessageCompanion() {
        /*
            r7 = this;
            int r0 = r7.getChildCount()
            r1 = 0
            if (r0 == 0) goto Lb3
            int r0 = r7.WakelockPlusApiCodec
            if (r0 == 0) goto Lb3
            boolean r0 = r7.isAttachedToWindow()
            if (r0 == 0) goto Lb3
            boolean r0 = r7.WakelockPlusApi
            r2 = 1
            if (r0 == 0) goto L38
            int r0 = r7.getChildCount()
            if (r0 != 0) goto L1e
            r0 = r1
            goto L27
        L1e:
            int r0 = r0 - r2
            android.view.View r0 = r7.getChildAt(r0)
            int r0 = r7.getPosition(r0)
        L27:
            int r3 = r7.getChildCount()
            if (r3 == 0) goto L36
            android.view.View r3 = r7.getChildAt(r1)
            int r3 = r7.getPosition(r3)
            goto L58
        L36:
            r3 = r1
            goto L58
        L38:
            int r0 = r7.getChildCount()
            if (r0 == 0) goto L47
            android.view.View r0 = r7.getChildAt(r1)
            int r0 = r7.getPosition(r0)
            goto L48
        L47:
            r0 = r1
        L48:
            int r3 = r7.getChildCount()
            if (r3 != 0) goto L4f
            goto L36
        L4f:
            int r3 = r3 - r2
            android.view.View r3 = r7.getChildAt(r3)
            int r3 = r7.getPosition(r3)
        L58:
            r4 = -1
            if (r0 != 0) goto L74
            android.view.View r5 = r7.FlutterError()
            if (r5 == 0) goto L74
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r7.IsEnabledMessageCompanion
            int[] r1 = r0.ColorUtils
            if (r1 == 0) goto L6a
            java.util.Arrays.fill(r1, r4)
        L6a:
            r1 = 0
            r0.FlutterError = r1
            r7.requestSimpleAnimationsInNextLayout()
            r7.requestLayout()
            return r2
        L74:
            boolean r5 = r7.ArtificialStackFrames
            if (r5 != 0) goto L79
            return r1
        L79:
            boolean r5 = r7.WakelockPlusApi
            if (r5 == 0) goto L7f
            r5 = r4
            goto L80
        L7f:
            r5 = r2
        L80:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r6 = r7.IsEnabledMessageCompanion
            int r3 = r3 + r2
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r6 = r6.ColorUtilsCompanion(r0, r3, r5)
            if (r6 != 0) goto L91
            r7.ArtificialStackFrames = r1
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r7.IsEnabledMessageCompanion
            r0.ColorUtilsCompanion(r3)
            return r1
        L91:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r7.IsEnabledMessageCompanion
            int r3 = r6.mPosition
            int r5 = r5 * r4
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = r1.ColorUtilsCompanion(r0, r3, r5)
            if (r0 != 0) goto La4
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r7.IsEnabledMessageCompanion
            int r1 = r6.mPosition
            r0.ColorUtilsCompanion(r1)
            goto Lac
        La4:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r7.IsEnabledMessageCompanion
            int r0 = r0.mPosition
            int r0 = r0 + r2
            r1.ColorUtilsCompanion(r0)
        Lac:
            r7.requestSimpleAnimationsInNextLayout()
            r7.requestLayout()
            return r2
        Lb3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.IsEnabledMessageCompanion():boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        removeCallbacks(this.ToggleMessage);
        for (int i = 0; i < this.ICustomTabsCallbackStubProxy; i++) {
            Span span = this.ToggleMessageCompanion[i];
            span.IsEnabledMessageCompanion.clear();
            span.ColorUtils = Integer.MIN_VALUE;
            span.ColorUtilsCompanion = Integer.MIN_VALUE;
            span.FlutterError = 0;
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View FlutterError() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.ICustomTabsCallbackStubProxy
            r2.<init>(r3)
            int r3 = r12.ICustomTabsCallbackStubProxy
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12._BOUNDARY
            r6 = -1
            if (r3 != r5) goto L22
            int r3 = r12.getLayoutDirection()
            if (r3 == r5) goto L20
            goto L22
        L20:
            r3 = r5
            goto L23
        L22:
            r3 = r6
        L23:
            boolean r7 = r12.WakelockPlusApi
            if (r7 == 0) goto L29
            r0 = r6
            goto L2a
        L29:
            r1 = r4
        L2a:
            if (r1 >= r0) goto L2d
            r6 = r5
        L2d:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.ColorUtils
            int r9 = r9.IsEnabledMessage
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L53
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.ColorUtils
            boolean r9 = r12.IsEnabledMessageCompanion(r9)
            if (r9 == 0) goto L4c
            return r7
        L4c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r8.ColorUtils
            int r9 = r9.IsEnabledMessage
            r2.clear(r9)
        L53:
            boolean r9 = r8.IsEnabledMessage
            if (r9 != 0) goto La2
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.WakelockPlusApi
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.OrientationHelper r10 = r12.ColorUtilsCompanion
            int r10 = r10.ColorUtils(r7)
            androidx.recyclerview.widget.OrientationHelper r11 = r12.ColorUtilsCompanion
            int r11 = r11.ColorUtils(r9)
            if (r10 >= r11) goto L72
            return r7
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.OrientationHelper r10 = r12.ColorUtilsCompanion
            int r10 = r10.ColorUtilsCompanion(r7)
            androidx.recyclerview.widget.OrientationHelper r11 = r12.ColorUtilsCompanion
            int r11 = r11.ColorUtilsCompanion(r9)
            if (r10 <= r11) goto L84
            return r7
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r8 = r8.ColorUtils
            int r8 = r8.IsEnabledMessage
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span r9 = r9.ColorUtils
            int r9 = r9.IsEnabledMessage
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = r5
            goto L9a
        L99:
            r8 = r4
        L9a:
            if (r3 >= 0) goto L9e
            r9 = r5
            goto L9f
        L9e:
            r9 = r4
        L9f:
            if (r8 == r9) goto La2
            return r7
        La2:
            int r1 = r1 + r6
            goto L2d
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.FlutterError():android.view.View");
    }

    private boolean IsEnabledMessageCompanion(Span span) {
        boolean z;
        if (this.WakelockPlusApi) {
            int i = span.ColorUtilsCompanion;
            if (i == Integer.MIN_VALUE) {
                span.IsEnabledMessage();
                i = span.ColorUtilsCompanion;
            }
            if (i < this.ColorUtilsCompanion.ColorUtilsCompanion()) {
                z = Span.IsEnabledMessage(span.IsEnabledMessageCompanion.get(span.IsEnabledMessageCompanion.size() - 1)).IsEnabledMessage;
                return !z;
            }
            return false;
        }
        int i2 = span.ColorUtils;
        if (i2 == Integer.MIN_VALUE) {
            span.IsEnabledMessageCompanion();
            i2 = span.ColorUtils;
        }
        if (i2 > this.ColorUtilsCompanion.ToggleMessage()) {
            z = Span.IsEnabledMessage(span.IsEnabledMessageCompanion.get(0)).IsEnabledMessage;
            return !z;
        }
        return false;
    }

    private void IsEnabledMessage(boolean z) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.CoroutineDebuggingKt;
        if (savedState != null && savedState.mReverseLayout != z) {
            this.CoroutineDebuggingKt.mReverseLayout = z;
        }
        this.ColorUtils = z;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.CoroutineDebuggingKt == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this._BOUNDARY == 1) {
            iChooseSize2 = chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = chooseSize(i, (this.ICustomTabsCallback_Parcel * this.ICustomTabsCallbackStubProxy) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = chooseSize(i2, (this.ICustomTabsCallback_Parcel * this.ICustomTabsCallbackStubProxy) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0169  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r13, androidx.recyclerview.widget.RecyclerView.State r14) {
        /*
            Method dump skipped, instruction units count: 1231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        LazySpanLookup lazySpanLookup = this.IsEnabledMessageCompanion;
        int[] iArr = lazySpanLookup.ColorUtils;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        lazySpanLookup.FlutterError = null;
        for (int i = 0; i < this.ICustomTabsCallbackStubProxy; i++) {
            Span span = this.ToggleMessageCompanion[i];
            span.IsEnabledMessageCompanion.clear();
            span.ColorUtils = Integer.MIN_VALUE;
            span.ColorUtilsCompanion = Integer.MIN_VALUE;
            span.FlutterError = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.IsEnabledMessage = -1;
        this.FlutterError = Integer.MIN_VALUE;
        this.CoroutineDebuggingKt = null;
        this.WakelockPlusApiCompanion.IsEnabledMessage();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return ColorUtils(state);
    }

    private int ColorUtils(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.IsEnabledMessageCompanion(state, this.ColorUtilsCompanion, IsEnabledMessageCompanion(!this.ICustomTabsCallbackStub), FlutterError(!this.ICustomTabsCallbackStub), this, this.ICustomTabsCallbackStub, this.WakelockPlusApi);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return ColorUtils(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return ColorUtilsCompanion(state);
    }

    private int ColorUtilsCompanion(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.ColorUtils(state, this.ColorUtilsCompanion, IsEnabledMessageCompanion(!this.ICustomTabsCallbackStub), FlutterError(!this.ICustomTabsCallbackStub), this, this.ICustomTabsCallbackStub);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return ColorUtilsCompanion(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return FlutterError(state);
    }

    private int FlutterError(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.IsEnabledMessageCompanion(state, this.ColorUtilsCompanion, IsEnabledMessageCompanion(!this.ICustomTabsCallbackStub), FlutterError(!this.ICustomTabsCallbackStub), this, this.ICustomTabsCallbackStub);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return FlutterError(state);
    }

    private void FlutterError(View view, int i, int i2, boolean z) {
        calculateItemDecorationsForChild(view, this.ICustomTabsServiceDefault);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iColorUtilsCompanion = ColorUtilsCompanion(i, layoutParams.leftMargin + this.ICustomTabsServiceDefault.left, layoutParams.rightMargin + this.ICustomTabsServiceDefault.right);
        int iColorUtilsCompanion2 = ColorUtilsCompanion(i2, layoutParams.topMargin + this.ICustomTabsServiceDefault.top, layoutParams.bottomMargin + this.ICustomTabsServiceDefault.bottom);
        if (shouldMeasureChild(view, iColorUtilsCompanion, iColorUtilsCompanion2, layoutParams)) {
            view.measure(iColorUtilsCompanion, iColorUtilsCompanion2);
        }
    }

    private static int ColorUtilsCompanion(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.CoroutineDebuggingKt = savedState;
            if (this.IsEnabledMessage != -1) {
                savedState.mSpanOffsets = null;
                savedState.mSpanOffsetsSize = 0;
                savedState.mAnchorPosition = -1;
                savedState.mVisibleAnchorPosition = -1;
                SavedState savedState2 = this.CoroutineDebuggingKt;
                savedState2.mSpanOffsets = null;
                savedState2.mSpanOffsetsSize = 0;
                savedState2.mSpanLookupSize = 0;
                savedState2.mSpanLookup = null;
                savedState2.mFullSpanItems = null;
            }
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Parcelable onSaveInstanceState() {
        /*
            r5 = this;
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = r5.CoroutineDebuggingKt
            if (r0 == 0) goto Lc
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r1 = r5.CoroutineDebuggingKt
            r0.<init>(r1)
            return r0
        Lc:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState r0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
            r0.<init>()
            boolean r1 = r5.ColorUtils
            r0.mReverseLayout = r1
            boolean r1 = r5.WakelockPlusApiCompanionExternalSyntheticLambda0
            r0.mAnchorLayoutFromEnd = r1
            boolean r1 = r5.WakelockPlusApiCompanioncodec2
            r0.mLastLayoutRTL = r1
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r5.IsEnabledMessageCompanion
            r2 = 0
            if (r1 == 0) goto L38
            int[] r1 = r1.ColorUtils
            if (r1 == 0) goto L38
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r5.IsEnabledMessageCompanion
            int[] r1 = r1.ColorUtils
            r0.mSpanLookup = r1
            int[] r1 = r0.mSpanLookup
            int r1 = r1.length
            r0.mSpanLookupSize = r1
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r1 = r5.IsEnabledMessageCompanion
            java.util.List<androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> r1 = r1.FlutterError
            r0.mFullSpanItems = r1
            goto L3a
        L38:
            r0.mSpanLookupSize = r2
        L3a:
            int r1 = r5.getChildCount()
            r3 = -1
            if (r1 <= 0) goto Lbb
            boolean r1 = r5.WakelockPlusApiCompanionExternalSyntheticLambda0
            r4 = 1
            if (r1 == 0) goto L58
            int r1 = r5.getChildCount()
            if (r1 != 0) goto L4e
        L4c:
            r1 = r2
            goto L66
        L4e:
            int r1 = r1 - r4
            android.view.View r1 = r5.getChildAt(r1)
            int r1 = r5.getPosition(r1)
            goto L66
        L58:
            int r1 = r5.getChildCount()
            if (r1 == 0) goto L4c
            android.view.View r1 = r5.getChildAt(r2)
            int r1 = r5.getPosition(r1)
        L66:
            r0.mAnchorPosition = r1
            boolean r1 = r5.WakelockPlusApi
            if (r1 == 0) goto L71
            android.view.View r1 = r5.FlutterError(r4)
            goto L75
        L71:
            android.view.View r1 = r5.IsEnabledMessageCompanion(r4)
        L75:
            if (r1 != 0) goto L78
            goto L7c
        L78:
            int r3 = r5.getPosition(r1)
        L7c:
            r0.mVisibleAnchorPosition = r3
            int r1 = r5.ICustomTabsCallbackStubProxy
            r0.mSpanOffsetsSize = r1
            int r1 = r5.ICustomTabsCallbackStubProxy
            int[] r1 = new int[r1]
            r0.mSpanOffsets = r1
        L88:
            int r1 = r5.ICustomTabsCallbackStubProxy
            if (r2 >= r1) goto Lc1
            boolean r1 = r5.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto La3
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r5.ToggleMessageCompanion
            r1 = r1[r2]
            int r1 = r1.IsEnabledMessageCompanion(r3)
            if (r1 == r3) goto Lb4
            androidx.recyclerview.widget.OrientationHelper r3 = r5.ColorUtilsCompanion
            int r3 = r3.ColorUtilsCompanion()
            goto Lb3
        La3:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] r1 = r5.ToggleMessageCompanion
            r1 = r1[r2]
            int r1 = r1.ColorUtils(r3)
            if (r1 == r3) goto Lb4
            androidx.recyclerview.widget.OrientationHelper r3 = r5.ColorUtilsCompanion
            int r3 = r3.ToggleMessage()
        Lb3:
            int r1 = r1 - r3
        Lb4:
            int[] r3 = r0.mSpanOffsets
            r3[r2] = r1
            int r2 = r2 + 1
            goto L88
        Lbb:
            r0.mAnchorPosition = r3
            r0.mVisibleAnchorPosition = r3
            r0.mSpanOffsetsSize = r2
        Lc1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onSaveInstanceState():android.os.Parcelable");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewIsEnabledMessageCompanion = IsEnabledMessageCompanion(false);
            View viewFlutterError = FlutterError(false);
            if (viewIsEnabledMessageCompanion == null || viewFlutterError == null) {
                return;
            }
            int position = getPosition(viewIsEnabledMessageCompanion);
            int position2 = getPosition(viewFlutterError);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    private View IsEnabledMessageCompanion(boolean z) {
        int iToggleMessage = this.ColorUtilsCompanion.ToggleMessage();
        int iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int iColorUtilsCompanion2 = this.ColorUtilsCompanion.ColorUtilsCompanion(childAt);
            if (this.ColorUtilsCompanion.ColorUtils(childAt) > iToggleMessage && iColorUtilsCompanion2 < iColorUtilsCompanion) {
                if (iColorUtilsCompanion2 >= iToggleMessage || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    private View FlutterError(boolean z) {
        int iToggleMessage = this.ColorUtilsCompanion.ToggleMessage();
        int iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iColorUtilsCompanion2 = this.ColorUtilsCompanion.ColorUtilsCompanion(childAt);
            int iColorUtils = this.ColorUtilsCompanion.ColorUtils(childAt);
            if (iColorUtils > iToggleMessage && iColorUtilsCompanion2 < iColorUtilsCompanion) {
                if (iColorUtils <= iColorUtilsCompanion || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    private void IsEnabledMessage(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iColorUtilsCompanion;
        int iColorUtils = ColorUtils(Integer.MIN_VALUE);
        if (iColorUtils != Integer.MIN_VALUE && (iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion() - iColorUtils) > 0) {
            int i = iColorUtilsCompanion - (-ColorUtils(-iColorUtilsCompanion, recycler, state));
            if (!z || i <= 0) {
                return;
            }
            this.ColorUtilsCompanion.IsEnabledMessage(i);
        }
    }

    private void FlutterError(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iToggleMessage;
        int iFlutterError = FlutterError(Integer.MAX_VALUE);
        if (iFlutterError != Integer.MAX_VALUE && (iToggleMessage = iFlutterError - this.ColorUtilsCompanion.ToggleMessage()) > 0) {
            int iColorUtils = iToggleMessage - ColorUtils(iToggleMessage, recycler, state);
            if (!z || iColorUtils <= 0) {
                return;
            }
            this.ColorUtilsCompanion.IsEnabledMessage(-iColorUtils);
        }
    }

    private void FlutterError(int i, RecyclerView.State state) {
        int iMessages_gKt;
        int iMessages_gKt2;
        int i2;
        boolean z = false;
        this.ICustomTabsCallback.ColorUtilsCompanion = 0;
        this.ICustomTabsCallback.ColorUtils = i;
        if (!isSmoothScrolling() || (i2 = state.WakelockPlusApiCompanionExternalSyntheticLambda1) == -1) {
            iMessages_gKt = 0;
            iMessages_gKt2 = 0;
        } else {
            if (this.WakelockPlusApi == (i2 < i)) {
                iMessages_gKt = this.ColorUtilsCompanion.Messages_gKt();
                iMessages_gKt2 = 0;
            } else {
                iMessages_gKt2 = this.ColorUtilsCompanion.Messages_gKt();
                iMessages_gKt = 0;
            }
        }
        if (getClipToPadding()) {
            this.ICustomTabsCallback.ToggleMessageCompanion = this.ColorUtilsCompanion.ToggleMessage() - iMessages_gKt2;
            this.ICustomTabsCallback.IsEnabledMessage = this.ColorUtilsCompanion.ColorUtilsCompanion() + iMessages_gKt;
        } else {
            this.ICustomTabsCallback.IsEnabledMessage = this.ColorUtilsCompanion.FlutterError() + iMessages_gKt;
            this.ICustomTabsCallback.ToggleMessageCompanion = -iMessages_gKt2;
        }
        this.ICustomTabsCallback.WakelockPlusApiCompanion = false;
        this.ICustomTabsCallback.ToggleMessage = true;
        LayoutState layoutState = this.ICustomTabsCallback;
        if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() == 0 && this.ColorUtilsCompanion.FlutterError() == 0) {
            z = true;
        }
        layoutState.FlutterError = z;
    }

    private void Messages_gKt(int i) {
        this.ICustomTabsCallback.Messages_gKt = i;
        this.ICustomTabsCallback.IsEnabledMessageCompanion = this.WakelockPlusApi != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
            this.ToggleMessageCompanion[i2].ColorUtilsCompanion(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
            this.ToggleMessageCompanion[i2].ColorUtilsCompanion(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        IsEnabledMessageCompanion(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        IsEnabledMessageCompanion(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        LazySpanLookup lazySpanLookup = this.IsEnabledMessageCompanion;
        int[] iArr = lazySpanLookup.ColorUtils;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        lazySpanLookup.FlutterError = null;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        IsEnabledMessageCompanion(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        IsEnabledMessageCompanion(i, i2, 4);
    }

    private int IsEnabledMessageCompanion(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state) {
        int i;
        int i2;
        int iToggleMessage;
        int iColorUtils;
        Span span;
        int i3;
        int i4;
        int iFlutterError;
        int iFlutterError2;
        LayoutParams layoutParams;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        RecyclerView.Recycler recycler2 = recycler;
        int i9 = 0;
        this._CREATION.set(0, this.ICustomTabsCallbackStubProxy, true);
        if (this.ICustomTabsCallback.FlutterError) {
            i2 = layoutState.Messages_gKt == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            if (layoutState.Messages_gKt == 1) {
                i = layoutState.IsEnabledMessage + layoutState.ColorUtilsCompanion;
            } else {
                i = layoutState.ToggleMessageCompanion - layoutState.ColorUtilsCompanion;
            }
            i2 = i;
        }
        IsEnabledMessageCompanion(layoutState.Messages_gKt, i2);
        if (this.WakelockPlusApi) {
            iToggleMessage = this.ColorUtilsCompanion.ColorUtilsCompanion();
        } else {
            iToggleMessage = this.ColorUtilsCompanion.ToggleMessage();
        }
        int i10 = iToggleMessage;
        boolean z2 = false;
        while (layoutState.ColorUtils(state) && (this.ICustomTabsCallback.FlutterError || !this._CREATION.isEmpty())) {
            View viewFlutterError = recycler2.FlutterError(layoutState.ColorUtils);
            layoutState.ColorUtils += layoutState.IsEnabledMessageCompanion;
            LayoutParams layoutParams2 = (LayoutParams) viewFlutterError.getLayoutParams();
            int viewLayoutPosition = layoutParams2.getViewLayoutPosition();
            int[] iArr = this.IsEnabledMessageCompanion.ColorUtils;
            int i11 = (iArr == null || viewLayoutPosition >= iArr.length) ? -1 : iArr[viewLayoutPosition];
            int i12 = i11 == -1 ? 1 : i9;
            if (i12 != 0) {
                if (layoutParams2.IsEnabledMessage) {
                    span = this.ToggleMessageCompanion[i9];
                } else {
                    if (ToggleMessageCompanion(layoutState.Messages_gKt)) {
                        i7 = this.ICustomTabsCallbackStubProxy - 1;
                        i6 = -1;
                        i8 = -1;
                    } else {
                        i6 = this.ICustomTabsCallbackStubProxy;
                        i7 = i9;
                        i8 = 1;
                    }
                    Span span2 = null;
                    if (layoutState.Messages_gKt == 1) {
                        int iToggleMessage2 = this.ColorUtilsCompanion.ToggleMessage();
                        int i13 = Integer.MAX_VALUE;
                        while (i7 != i6) {
                            Span span3 = this.ToggleMessageCompanion[i7];
                            int iIsEnabledMessageCompanion = span3.IsEnabledMessageCompanion(iToggleMessage2);
                            if (iIsEnabledMessageCompanion < i13) {
                                span2 = span3;
                                i13 = iIsEnabledMessageCompanion;
                            }
                            i7 += i8;
                        }
                    } else {
                        int iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
                        int i14 = Integer.MIN_VALUE;
                        while (i7 != i6) {
                            Span span4 = this.ToggleMessageCompanion[i7];
                            int iColorUtils2 = span4.ColorUtils(iColorUtilsCompanion);
                            if (iColorUtils2 > i14) {
                                span2 = span4;
                                i14 = iColorUtils2;
                            }
                            i7 += i8;
                        }
                    }
                    span = span2;
                }
                LazySpanLookup lazySpanLookup = this.IsEnabledMessageCompanion;
                lazySpanLookup.IsEnabledMessage(viewLayoutPosition);
                lazySpanLookup.ColorUtils[viewLayoutPosition] = span.IsEnabledMessage;
            } else {
                span = this.ToggleMessageCompanion[i11];
            }
            Span span5 = span;
            layoutParams2.ColorUtils = span5;
            if (layoutState.Messages_gKt == 1) {
                addView(viewFlutterError);
            } else {
                addView(viewFlutterError, 0);
            }
            if (layoutParams2.IsEnabledMessage) {
                if (this._BOUNDARY == 1) {
                    FlutterError(viewFlutterError, this.WakelockPlusApiCompanionExternalSyntheticLambda1, getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), layoutParams2.height, true), false);
                } else {
                    FlutterError(viewFlutterError, getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), layoutParams2.width, true), this.WakelockPlusApiCompanionExternalSyntheticLambda1, false);
                }
            } else if (this._BOUNDARY == 1) {
                FlutterError(viewFlutterError, getChildMeasureSpec(this.ICustomTabsCallback_Parcel, getWidthMode(), 0, layoutParams2.width, false), getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), layoutParams2.height, true), false);
            } else {
                FlutterError(viewFlutterError, getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), layoutParams2.width, true), getChildMeasureSpec(this.ICustomTabsCallback_Parcel, getHeightMode(), 0, layoutParams2.height, false), false);
            }
            if (layoutState.Messages_gKt == 1) {
                int iColorUtils3 = layoutParams2.IsEnabledMessage ? ColorUtils(i10) : span5.IsEnabledMessageCompanion(i10);
                int iFlutterError3 = this.ColorUtilsCompanion.FlutterError(viewFlutterError);
                if (i12 != 0 && layoutParams2.IsEnabledMessage) {
                    LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
                    fullSpanItem.mGapPerSpan = new int[this.ICustomTabsCallbackStubProxy];
                    for (int i15 = 0; i15 < this.ICustomTabsCallbackStubProxy; i15++) {
                        fullSpanItem.mGapPerSpan[i15] = iColorUtils3 - this.ToggleMessageCompanion[i15].IsEnabledMessageCompanion(iColorUtils3);
                    }
                    fullSpanItem.mGapDir = -1;
                    fullSpanItem.mPosition = viewLayoutPosition;
                    this.IsEnabledMessageCompanion.IsEnabledMessage(fullSpanItem);
                }
                i4 = iColorUtils3;
                i3 = iFlutterError3 + iColorUtils3;
            } else {
                int iFlutterError4 = layoutParams2.IsEnabledMessage ? FlutterError(i10) : span5.ColorUtils(i10);
                int iFlutterError5 = iFlutterError4 - this.ColorUtilsCompanion.FlutterError(viewFlutterError);
                if (i12 != 0 && layoutParams2.IsEnabledMessage) {
                    LazySpanLookup.FullSpanItem fullSpanItem2 = new LazySpanLookup.FullSpanItem();
                    fullSpanItem2.mGapPerSpan = new int[this.ICustomTabsCallbackStubProxy];
                    for (int i16 = 0; i16 < this.ICustomTabsCallbackStubProxy; i16++) {
                        fullSpanItem2.mGapPerSpan[i16] = this.ToggleMessageCompanion[i16].ColorUtils(iFlutterError4) - iFlutterError4;
                    }
                    fullSpanItem2.mGapDir = 1;
                    fullSpanItem2.mPosition = viewLayoutPosition;
                    this.IsEnabledMessageCompanion.IsEnabledMessage(fullSpanItem2);
                }
                i3 = iFlutterError4;
                i4 = iFlutterError5;
            }
            if (layoutParams2.IsEnabledMessage && layoutState.IsEnabledMessageCompanion == -1) {
                if (i12 == 0) {
                    if (layoutState.Messages_gKt == 1) {
                        int iIsEnabledMessageCompanion2 = this.ToggleMessageCompanion[0].IsEnabledMessageCompanion(Integer.MIN_VALUE);
                        for (int i17 = 1; i17 < this.ICustomTabsCallbackStubProxy; i17++) {
                            if (this.ToggleMessageCompanion[i17].IsEnabledMessageCompanion(Integer.MIN_VALUE) != iIsEnabledMessageCompanion2) {
                                z = false;
                                break;
                            }
                        }
                        z = true;
                    } else {
                        int iColorUtils4 = this.ToggleMessageCompanion[0].ColorUtils(Integer.MIN_VALUE);
                        for (int i18 = 1; i18 < this.ICustomTabsCallbackStubProxy; i18++) {
                            if (this.ToggleMessageCompanion[i18].ColorUtils(Integer.MIN_VALUE) != iColorUtils4) {
                                z = false;
                                break;
                            }
                        }
                        z = true;
                    }
                    if (!z) {
                        LazySpanLookup.FullSpanItem fullSpanItemIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(viewLayoutPosition);
                        if (fullSpanItemIsEnabledMessageCompanion != null) {
                            fullSpanItemIsEnabledMessageCompanion.mHasUnwantedGapAfter = true;
                        }
                    }
                }
                this.ArtificialStackFrames = true;
            }
            if (layoutState.Messages_gKt == 1) {
                if (layoutParams2.IsEnabledMessage) {
                    for (int i19 = this.ICustomTabsCallbackStubProxy - 1; i19 >= 0; i19--) {
                        this.ToggleMessageCompanion[i19].ColorUtils(viewFlutterError);
                    }
                } else {
                    layoutParams2.ColorUtils.ColorUtils(viewFlutterError);
                }
            } else if (layoutParams2.IsEnabledMessage) {
                for (int i20 = this.ICustomTabsCallbackStubProxy - 1; i20 >= 0; i20--) {
                    this.ToggleMessageCompanion[i20].IsEnabledMessageCompanion(viewFlutterError);
                }
            } else {
                layoutParams2.ColorUtils.IsEnabledMessageCompanion(viewFlutterError);
            }
            if (getLayoutDirection() == 1 && this._BOUNDARY == 1) {
                int iColorUtilsCompanion2 = layoutParams2.IsEnabledMessage ? this.Messages_gKt.ColorUtilsCompanion() : this.Messages_gKt.ColorUtilsCompanion() - (((this.ICustomTabsCallbackStubProxy - 1) - span5.IsEnabledMessage) * this.ICustomTabsCallback_Parcel);
                iFlutterError2 = iColorUtilsCompanion2;
                iFlutterError = iColorUtilsCompanion2 - this.Messages_gKt.FlutterError(viewFlutterError);
            } else {
                int iToggleMessage3 = layoutParams2.IsEnabledMessage ? this.Messages_gKt.ToggleMessage() : (span5.IsEnabledMessage * this.ICustomTabsCallback_Parcel) + this.Messages_gKt.ToggleMessage();
                iFlutterError = iToggleMessage3;
                iFlutterError2 = this.Messages_gKt.FlutterError(viewFlutterError) + iToggleMessage3;
            }
            if (this._BOUNDARY == 1) {
                layoutDecoratedWithMargins(viewFlutterError, iFlutterError, i4, iFlutterError2, i3);
                layoutParams = layoutParams2;
            } else {
                int i21 = i4;
                int i22 = i3;
                layoutParams = layoutParams2;
                layoutDecoratedWithMargins(viewFlutterError, i21, iFlutterError, i22, iFlutterError2);
            }
            if (layoutParams.IsEnabledMessage) {
                IsEnabledMessageCompanion(this.ICustomTabsCallback.Messages_gKt, i2);
            } else {
                IsEnabledMessageCompanion(span5, this.ICustomTabsCallback.Messages_gKt, i2);
            }
            IsEnabledMessageCompanion(recycler, this.ICustomTabsCallback);
            if (!this.ICustomTabsCallback.WakelockPlusApiCompanion || !viewFlutterError.hasFocusable()) {
                i5 = 0;
            } else if (layoutParams.IsEnabledMessage) {
                this._CREATION.clear();
                i5 = 0;
            } else {
                i5 = 0;
                this._CREATION.set(span5.IsEnabledMessage, false);
            }
            recycler2 = recycler;
            i9 = i5;
            z2 = true;
        }
        RecyclerView.Recycler recycler3 = recycler2;
        int i23 = i9;
        if (!z2) {
            IsEnabledMessageCompanion(recycler3, this.ICustomTabsCallback);
        }
        if (this.ICustomTabsCallback.Messages_gKt == -1) {
            iColorUtils = this.ColorUtilsCompanion.ToggleMessage() - FlutterError(this.ColorUtilsCompanion.ToggleMessage());
        } else {
            iColorUtils = ColorUtils(this.ColorUtilsCompanion.ColorUtilsCompanion()) - this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
        return iColorUtils > 0 ? Math.min(layoutState.ColorUtilsCompanion, iColorUtils) : i23;
    }

    private void IsEnabledMessageCompanion(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int iMin;
        int iMin2;
        if (!layoutState.ToggleMessage || layoutState.FlutterError) {
            return;
        }
        if (layoutState.ColorUtilsCompanion == 0) {
            if (layoutState.Messages_gKt == -1) {
                IsEnabledMessage(recycler, layoutState.IsEnabledMessage);
                return;
            } else {
                ColorUtils(recycler, layoutState.ToggleMessageCompanion);
                return;
            }
        }
        if (layoutState.Messages_gKt == -1) {
            int iIsEnabledMessageCompanion = layoutState.ToggleMessageCompanion - IsEnabledMessageCompanion(layoutState.ToggleMessageCompanion);
            if (iIsEnabledMessageCompanion < 0) {
                iMin2 = layoutState.IsEnabledMessage;
            } else {
                iMin2 = layoutState.IsEnabledMessage - Math.min(iIsEnabledMessageCompanion, layoutState.ColorUtilsCompanion);
            }
            IsEnabledMessage(recycler, iMin2);
            return;
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(layoutState.IsEnabledMessage) - layoutState.IsEnabledMessage;
        if (iColorUtilsCompanion < 0) {
            iMin = layoutState.ToggleMessageCompanion;
        } else {
            iMin = Math.min(iColorUtilsCompanion, layoutState.ColorUtilsCompanion) + layoutState.ToggleMessageCompanion;
        }
        ColorUtils(recycler, iMin);
    }

    private void IsEnabledMessageCompanion(int i, int i2) {
        for (int i3 = 0; i3 < this.ICustomTabsCallbackStubProxy; i3++) {
            if (!this.ToggleMessageCompanion[i3].IsEnabledMessageCompanion.isEmpty()) {
                IsEnabledMessageCompanion(this.ToggleMessageCompanion[i3], i, i2);
            }
        }
    }

    private int IsEnabledMessageCompanion(int i) {
        int iColorUtils = this.ToggleMessageCompanion[0].ColorUtils(i);
        for (int i2 = 1; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
            int iColorUtils2 = this.ToggleMessageCompanion[i2].ColorUtils(i);
            if (iColorUtils2 > iColorUtils) {
                iColorUtils = iColorUtils2;
            }
        }
        return iColorUtils;
    }

    private int FlutterError(int i) {
        int iColorUtils = this.ToggleMessageCompanion[0].ColorUtils(i);
        for (int i2 = 1; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
            int iColorUtils2 = this.ToggleMessageCompanion[i2].ColorUtils(i);
            if (iColorUtils2 < iColorUtils) {
                iColorUtils = iColorUtils2;
            }
        }
        return iColorUtils;
    }

    private int ColorUtils(int i) {
        int iIsEnabledMessageCompanion = this.ToggleMessageCompanion[0].IsEnabledMessageCompanion(i);
        for (int i2 = 1; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
            int iIsEnabledMessageCompanion2 = this.ToggleMessageCompanion[i2].IsEnabledMessageCompanion(i);
            if (iIsEnabledMessageCompanion2 > iIsEnabledMessageCompanion) {
                iIsEnabledMessageCompanion = iIsEnabledMessageCompanion2;
            }
        }
        return iIsEnabledMessageCompanion;
    }

    private int ColorUtilsCompanion(int i) {
        int iIsEnabledMessageCompanion = this.ToggleMessageCompanion[0].IsEnabledMessageCompanion(i);
        for (int i2 = 1; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
            int iIsEnabledMessageCompanion2 = this.ToggleMessageCompanion[i2].IsEnabledMessageCompanion(i);
            if (iIsEnabledMessageCompanion2 < iIsEnabledMessageCompanion) {
                iIsEnabledMessageCompanion = iIsEnabledMessageCompanion2;
            }
        }
        return iIsEnabledMessageCompanion;
    }

    private void ColorUtils(RecyclerView.Recycler recycler, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.ColorUtilsCompanion.ColorUtils(childAt) > i || this.ColorUtilsCompanion.IsEnabledMessageCompanion(childAt) > i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.IsEnabledMessage) {
                for (int i2 = 0; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
                    if (this.ToggleMessageCompanion[i2].IsEnabledMessageCompanion.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.ICustomTabsCallbackStubProxy; i3++) {
                    this.ToggleMessageCompanion[i3].ToggleMessage();
                }
            } else if (layoutParams.ColorUtils.IsEnabledMessageCompanion.size() == 1) {
                return;
            } else {
                layoutParams.ColorUtils.ToggleMessage();
            }
            removeAndRecycleView(childAt, recycler);
        }
    }

    private void IsEnabledMessage(RecyclerView.Recycler recycler, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.ColorUtilsCompanion.ColorUtilsCompanion(childAt) < i || this.ColorUtilsCompanion.ToggleMessage(childAt) < i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.IsEnabledMessage) {
                for (int i2 = 0; i2 < this.ICustomTabsCallbackStubProxy; i2++) {
                    if (this.ToggleMessageCompanion[i2].IsEnabledMessageCompanion.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.ICustomTabsCallbackStubProxy; i3++) {
                    this.ToggleMessageCompanion[i3].FlutterError();
                }
            } else if (layoutParams.ColorUtils.IsEnabledMessageCompanion.size() == 1) {
                return;
            } else {
                layoutParams.ColorUtils.FlutterError();
            }
            removeAndRecycleView(childAt, recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return ColorUtils(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return ColorUtils(i, recycler, state);
    }

    private int IsEnabledMessage(int i) {
        if (getChildCount() == 0) {
            return this.WakelockPlusApi ? 1 : -1;
        }
        return (i < (getChildCount() != 0 ? getPosition(getChildAt(0)) : 0)) == this.WakelockPlusApi ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        int iIsEnabledMessage = IsEnabledMessage(i);
        PointF pointF = new PointF();
        if (iIsEnabledMessage == 0) {
            return null;
        }
        if (this._BOUNDARY == 0) {
            pointF.x = iIsEnabledMessage;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iIsEnabledMessage;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        SavedState savedState = this.CoroutineDebuggingKt;
        if (savedState != null && savedState.mAnchorPosition != i) {
            SavedState savedState2 = this.CoroutineDebuggingKt;
            savedState2.mSpanOffsets = null;
            savedState2.mSpanOffsetsSize = 0;
            savedState2.mAnchorPosition = -1;
            savedState2.mVisibleAnchorPosition = -1;
        }
        this.IsEnabledMessage = i;
        this.FlutterError = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int iIsEnabledMessageCompanion;
        int iColorUtils;
        if (this._BOUNDARY != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        ColorUtils(i, state);
        int[] iArr = this.ICustomTabsCallbackDefault;
        if (iArr == null || iArr.length < this.ICustomTabsCallbackStubProxy) {
            this.ICustomTabsCallbackDefault = new int[this.ICustomTabsCallbackStubProxy];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.ICustomTabsCallbackStubProxy; i4++) {
            if (this.ICustomTabsCallback.IsEnabledMessageCompanion == -1) {
                iIsEnabledMessageCompanion = this.ICustomTabsCallback.ToggleMessageCompanion;
                iColorUtils = this.ToggleMessageCompanion[i4].ColorUtils(this.ICustomTabsCallback.ToggleMessageCompanion);
            } else {
                iIsEnabledMessageCompanion = this.ToggleMessageCompanion[i4].IsEnabledMessageCompanion(this.ICustomTabsCallback.IsEnabledMessage);
                iColorUtils = this.ICustomTabsCallback.IsEnabledMessage;
            }
            int i5 = iIsEnabledMessageCompanion - iColorUtils;
            if (i5 >= 0) {
                this.ICustomTabsCallbackDefault[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.ICustomTabsCallbackDefault, 0, i3);
        for (int i6 = 0; i6 < i3 && this.ICustomTabsCallback.ColorUtils(state); i6++) {
            layoutPrefetchRegistry.ColorUtils(this.ICustomTabsCallback.ColorUtils, this.ICustomTabsCallbackDefault[i6]);
            this.ICustomTabsCallback.ColorUtils += this.ICustomTabsCallback.IsEnabledMessageCompanion;
        }
    }

    private int ColorUtils(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ColorUtils(i, state);
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(recycler, this.ICustomTabsCallback, state);
        if (this.ICustomTabsCallback.ColorUtilsCompanion >= iIsEnabledMessageCompanion) {
            i = i < 0 ? -iIsEnabledMessageCompanion : iIsEnabledMessageCompanion;
        }
        this.ColorUtilsCompanion.IsEnabledMessage(-i);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApi;
        this.ICustomTabsCallback.ColorUtilsCompanion = 0;
        IsEnabledMessageCompanion(recycler, this.ICustomTabsCallback);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this._BOUNDARY == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006f  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r11, int r12, androidx.recyclerview.widget.RecyclerView.Recycler r13, androidx.recyclerview.widget.RecyclerView.State r14) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):android.view.View");
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        Span ColorUtils;
        boolean IsEnabledMessage;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    class Span {
        final int IsEnabledMessage;
        ArrayList<View> IsEnabledMessageCompanion = new ArrayList<>();
        int ColorUtils = Integer.MIN_VALUE;
        int ColorUtilsCompanion = Integer.MIN_VALUE;
        int FlutterError = 0;

        Span(int i) {
            this.IsEnabledMessage = i;
        }

        final int ColorUtils(int i) {
            int i2 = this.ColorUtils;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.IsEnabledMessageCompanion.size() == 0) {
                return i;
            }
            IsEnabledMessageCompanion();
            return this.ColorUtils;
        }

        final void IsEnabledMessageCompanion() {
            LazySpanLookup.FullSpanItem fullSpanItemIsEnabledMessageCompanion;
            View view = this.IsEnabledMessageCompanion.get(0);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            this.ColorUtils = StaggeredGridLayoutManager.this.ColorUtilsCompanion.ColorUtilsCompanion(view);
            if (layoutParams.IsEnabledMessage && (fullSpanItemIsEnabledMessageCompanion = StaggeredGridLayoutManager.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(layoutParams.getViewLayoutPosition())) != null && fullSpanItemIsEnabledMessageCompanion.mGapDir == -1) {
                int i = this.ColorUtils;
                int i2 = this.IsEnabledMessage;
                int[] iArr = fullSpanItemIsEnabledMessageCompanion.mGapPerSpan;
                this.ColorUtils = i - (iArr != null ? iArr[i2] : 0);
            }
        }

        final int IsEnabledMessageCompanion(int i) {
            int i2 = this.ColorUtilsCompanion;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.IsEnabledMessageCompanion.size() == 0) {
                return i;
            }
            IsEnabledMessage();
            return this.ColorUtilsCompanion;
        }

        final void IsEnabledMessage() {
            LazySpanLookup.FullSpanItem fullSpanItemIsEnabledMessageCompanion;
            ArrayList<View> arrayList = this.IsEnabledMessageCompanion;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            this.ColorUtilsCompanion = StaggeredGridLayoutManager.this.ColorUtilsCompanion.ColorUtils(view);
            if (layoutParams.IsEnabledMessage && (fullSpanItemIsEnabledMessageCompanion = StaggeredGridLayoutManager.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(layoutParams.getViewLayoutPosition())) != null && fullSpanItemIsEnabledMessageCompanion.mGapDir == 1) {
                int i = this.ColorUtilsCompanion;
                int i2 = this.IsEnabledMessage;
                int[] iArr = fullSpanItemIsEnabledMessageCompanion.mGapPerSpan;
                this.ColorUtilsCompanion = i + (iArr == null ? 0 : iArr[i2]);
            }
        }

        final void FlutterError() {
            int size = this.IsEnabledMessageCompanion.size();
            View viewRemove = this.IsEnabledMessageCompanion.remove(size - 1);
            LayoutParams layoutParams = (LayoutParams) viewRemove.getLayoutParams();
            layoutParams.ColorUtils = null;
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.FlutterError -= StaggeredGridLayoutManager.this.ColorUtilsCompanion.FlutterError(viewRemove);
            }
            if (size == 1) {
                this.ColorUtils = Integer.MIN_VALUE;
            }
            this.ColorUtilsCompanion = Integer.MIN_VALUE;
        }

        final void ToggleMessage() {
            View viewRemove = this.IsEnabledMessageCompanion.remove(0);
            LayoutParams layoutParams = (LayoutParams) viewRemove.getLayoutParams();
            layoutParams.ColorUtils = null;
            if (this.IsEnabledMessageCompanion.size() == 0) {
                this.ColorUtilsCompanion = Integer.MIN_VALUE;
            }
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.FlutterError -= StaggeredGridLayoutManager.this.ColorUtilsCompanion.FlutterError(viewRemove);
            }
            this.ColorUtils = Integer.MIN_VALUE;
        }

        static LayoutParams IsEnabledMessage(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        public final int ColorUtils() {
            if (StaggeredGridLayoutManager.this.ColorUtils) {
                return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.size() - 1, -1, true);
            }
            return IsEnabledMessageCompanion(0, this.IsEnabledMessageCompanion.size(), true);
        }

        public final int ColorUtilsCompanion() {
            if (StaggeredGridLayoutManager.this.ColorUtils) {
                return IsEnabledMessageCompanion(0, this.IsEnabledMessageCompanion.size(), true);
            }
            return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.size() - 1, -1, true);
        }

        private int IsEnabledMessageCompanion(int i, int i2, boolean z) {
            int iToggleMessage = StaggeredGridLayoutManager.this.ColorUtilsCompanion.ToggleMessage();
            int iColorUtilsCompanion = StaggeredGridLayoutManager.this.ColorUtilsCompanion.ColorUtilsCompanion();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.IsEnabledMessageCompanion.get(i);
                int iColorUtilsCompanion2 = StaggeredGridLayoutManager.this.ColorUtilsCompanion.ColorUtilsCompanion(view);
                int iColorUtils = StaggeredGridLayoutManager.this.ColorUtilsCompanion.ColorUtils(view);
                boolean z2 = iColorUtilsCompanion2 <= iColorUtilsCompanion;
                boolean z3 = iColorUtils >= iToggleMessage;
                if (z2 && z3 && (iColorUtilsCompanion2 < iToggleMessage || iColorUtils > iColorUtilsCompanion)) {
                    return StaggeredGridLayoutManager.this.getPosition(view);
                }
                i += i3;
            }
            return -1;
        }

        public final View ColorUtils(int i, int i2) {
            View view = null;
            if (i2 == -1) {
                int size = this.IsEnabledMessageCompanion.size();
                int i3 = 0;
                while (i3 < size) {
                    View view2 = this.IsEnabledMessageCompanion.get(i3);
                    if ((StaggeredGridLayoutManager.this.ColorUtils && StaggeredGridLayoutManager.this.getPosition(view2) <= i) || ((!StaggeredGridLayoutManager.this.ColorUtils && StaggeredGridLayoutManager.this.getPosition(view2) >= i) || !view2.hasFocusable())) {
                        break;
                    }
                    i3++;
                    view = view2;
                }
            } else {
                int size2 = this.IsEnabledMessageCompanion.size() - 1;
                while (size2 >= 0) {
                    View view3 = this.IsEnabledMessageCompanion.get(size2);
                    if ((StaggeredGridLayoutManager.this.ColorUtils && StaggeredGridLayoutManager.this.getPosition(view3) >= i) || ((!StaggeredGridLayoutManager.this.ColorUtils && StaggeredGridLayoutManager.this.getPosition(view3) <= i) || !view3.hasFocusable())) {
                        break;
                    }
                    size2--;
                    view = view3;
                }
            }
            return view;
        }

        final void ColorUtils(View view) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.ColorUtils = this;
            this.IsEnabledMessageCompanion.add(view);
            this.ColorUtilsCompanion = Integer.MIN_VALUE;
            if (this.IsEnabledMessageCompanion.size() == 1) {
                this.ColorUtils = Integer.MIN_VALUE;
            }
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.FlutterError += StaggeredGridLayoutManager.this.ColorUtilsCompanion.FlutterError(view);
            }
        }

        final void IsEnabledMessageCompanion(View view) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.ColorUtils = this;
            this.IsEnabledMessageCompanion.add(0, view);
            this.ColorUtils = Integer.MIN_VALUE;
            if (this.IsEnabledMessageCompanion.size() == 1) {
                this.ColorUtilsCompanion = Integer.MIN_VALUE;
            }
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.FlutterError += StaggeredGridLayoutManager.this.ColorUtilsCompanion.FlutterError(view);
            }
        }

        final void ColorUtilsCompanion(int i) {
            int i2 = this.ColorUtils;
            if (i2 != Integer.MIN_VALUE) {
                this.ColorUtils = i2 + i;
            }
            int i3 = this.ColorUtilsCompanion;
            if (i3 != Integer.MIN_VALUE) {
                this.ColorUtilsCompanion = i3 + i;
            }
        }
    }

    static class LazySpanLookup {
        int[] ColorUtils;
        List<FullSpanItem> FlutterError;

        LazySpanLookup() {
        }

        final int ColorUtilsCompanion(int i) {
            List<FullSpanItem> list = this.FlutterError;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.FlutterError.get(size).mPosition >= i) {
                        this.FlutterError.remove(size);
                    }
                }
            }
            return ColorUtils(i);
        }

        final int ColorUtils(int i) {
            int[] iArr = this.ColorUtils;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iFlutterError = FlutterError(i);
            if (iFlutterError == -1) {
                int[] iArr2 = this.ColorUtils;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.ColorUtils.length;
            }
            int iMin = Math.min(iFlutterError + 1, this.ColorUtils.length);
            Arrays.fill(this.ColorUtils, i, iMin, -1);
            return iMin;
        }

        final void IsEnabledMessage(int i) {
            int[] iArr = this.ColorUtils;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.ColorUtils = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int length = iArr.length;
                while (length <= i) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.ColorUtils = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.ColorUtils;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        final void FlutterError(int i, int i2) {
            int[] iArr = this.ColorUtils;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            IsEnabledMessage(i3);
            int[] iArr2 = this.ColorUtils;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.ColorUtils;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            IsEnabledMessage(i, i2);
        }

        private void IsEnabledMessage(int i, int i2) {
            List<FullSpanItem> list = this.FlutterError;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.FlutterError.get(size);
                if (fullSpanItem.mPosition >= i) {
                    if (fullSpanItem.mPosition < i + i2) {
                        this.FlutterError.remove(size);
                    } else {
                        fullSpanItem.mPosition -= i2;
                    }
                }
            }
        }

        final void IsEnabledMessageCompanion(int i, int i2) {
            int[] iArr = this.ColorUtils;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            IsEnabledMessage(i3);
            int[] iArr2 = this.ColorUtils;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.ColorUtils, i, i3, -1);
            ColorUtilsCompanion(i, i2);
        }

        private void ColorUtilsCompanion(int i, int i2) {
            List<FullSpanItem> list = this.FlutterError;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.FlutterError.get(size);
                if (fullSpanItem.mPosition >= i) {
                    fullSpanItem.mPosition += i2;
                }
            }
        }

        private int FlutterError(int i) {
            if (this.FlutterError == null) {
                return -1;
            }
            FullSpanItem fullSpanItemIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (fullSpanItemIsEnabledMessageCompanion != null) {
                this.FlutterError.remove(fullSpanItemIsEnabledMessageCompanion);
            }
            int size = this.FlutterError.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.FlutterError.get(i2).mPosition >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.FlutterError.get(i2);
            this.FlutterError.remove(i2);
            return fullSpanItem.mPosition;
        }

        public final void IsEnabledMessage(FullSpanItem fullSpanItem) {
            if (this.FlutterError == null) {
                this.FlutterError = new ArrayList();
            }
            int size = this.FlutterError.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.FlutterError.get(i);
                if (fullSpanItem2.mPosition == fullSpanItem.mPosition) {
                    this.FlutterError.remove(i);
                }
                if (fullSpanItem2.mPosition >= fullSpanItem.mPosition) {
                    this.FlutterError.add(i, fullSpanItem);
                    return;
                }
            }
            this.FlutterError.add(fullSpanItem);
        }

        public final FullSpanItem IsEnabledMessageCompanion(int i) {
            List<FullSpanItem> list = this.FlutterError;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.FlutterError.get(size);
                if (fullSpanItem.mPosition == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public final FullSpanItem ColorUtilsCompanion(int i, int i2, int i3) {
            List<FullSpanItem> list = this.FlutterError;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.FlutterError.get(i4);
                if (fullSpanItem.mPosition >= i2) {
                    return null;
                }
                if (fullSpanItem.mPosition >= i && (i3 == 0 || fullSpanItem.mGapDir == i3 || fullSpanItem.mHasUnwantedGapAfter)) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new Parcelable.Creator<FullSpanItem>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.1
                @Override // android.os.Parcelable.Creator
                public /* synthetic */ FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            };
            int mGapDir;
            int[] mGapPerSpan;
            boolean mHasUnwantedGapAfter;
            int mPosition;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            FullSpanItem(Parcel parcel) {
                this.mPosition = parcel.readInt();
                this.mGapDir = parcel.readInt();
                this.mHasUnwantedGapAfter = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.mGapPerSpan = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            FullSpanItem() {
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.mPosition);
                parcel.writeInt(this.mGapDir);
                parcel.writeInt(this.mHasUnwantedGapAfter ? 1 : 0);
                int[] iArr = this.mGapPerSpan;
                if (iArr != null && iArr.length > 0) {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.mGapPerSpan);
                } else {
                    parcel.writeInt(0);
                }
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("FullSpanItem{mPosition=");
                sb.append(this.mPosition);
                sb.append(", mGapDir=");
                sb.append(this.mGapDir);
                sb.append(", mHasUnwantedGapAfter=");
                sb.append(this.mHasUnwantedGapAfter);
                sb.append(", mGapPerSpan=");
                sb.append(Arrays.toString(this.mGapPerSpan));
                sb.append('}');
                return sb.toString();
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean mAnchorLayoutFromEnd;
        int mAnchorPosition;
        List<LazySpanLookup.FullSpanItem> mFullSpanItems;
        boolean mLastLayoutRTL;
        boolean mReverseLayout;
        int[] mSpanLookup;
        int mSpanLookupSize;
        int[] mSpanOffsets;
        int mSpanOffsetsSize;
        int mVisibleAnchorPosition;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mVisibleAnchorPosition = parcel.readInt();
            int i = parcel.readInt();
            this.mSpanOffsetsSize = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.mSpanOffsets = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.mSpanLookupSize = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.mSpanLookup = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.mReverseLayout = parcel.readInt() == 1;
            this.mAnchorLayoutFromEnd = parcel.readInt() == 1;
            this.mLastLayoutRTL = parcel.readInt() == 1;
            this.mFullSpanItems = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.mSpanOffsetsSize = savedState.mSpanOffsetsSize;
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mVisibleAnchorPosition = savedState.mVisibleAnchorPosition;
            this.mSpanOffsets = savedState.mSpanOffsets;
            this.mSpanLookupSize = savedState.mSpanLookupSize;
            this.mSpanLookup = savedState.mSpanLookup;
            this.mReverseLayout = savedState.mReverseLayout;
            this.mAnchorLayoutFromEnd = savedState.mAnchorLayoutFromEnd;
            this.mLastLayoutRTL = savedState.mLastLayoutRTL;
            this.mFullSpanItems = savedState.mFullSpanItems;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mVisibleAnchorPosition);
            parcel.writeInt(this.mSpanOffsetsSize);
            if (this.mSpanOffsetsSize > 0) {
                parcel.writeIntArray(this.mSpanOffsets);
            }
            parcel.writeInt(this.mSpanLookupSize);
            if (this.mSpanLookupSize > 0) {
                parcel.writeIntArray(this.mSpanLookup);
            }
            parcel.writeInt(this.mReverseLayout ? 1 : 0);
            parcel.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
            parcel.writeInt(this.mLastLayoutRTL ? 1 : 0);
            parcel.writeList(this.mFullSpanItems);
        }
    }

    class AnchorInfo {
        int ColorUtils;
        boolean ColorUtilsCompanion;
        boolean FlutterError;
        int IsEnabledMessage;
        int[] IsEnabledMessageCompanion;
        boolean WakelockPlusApiCompanion;

        AnchorInfo() {
            IsEnabledMessage();
        }

        final void IsEnabledMessage() {
            this.ColorUtils = -1;
            this.IsEnabledMessage = Integer.MIN_VALUE;
            this.ColorUtilsCompanion = false;
            this.FlutterError = false;
            this.WakelockPlusApiCompanion = false;
            int[] iArr = this.IsEnabledMessageCompanion;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessageCompanion(int r8, int r9, int r10) {
        /*
            r7 = this;
            boolean r0 = r7.WakelockPlusApi
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            int r0 = r7.getChildCount()
            if (r0 != 0) goto Le
        Lc:
            r0 = r1
            goto L26
        Le:
            int r0 = r0 - r2
            android.view.View r0 = r7.getChildAt(r0)
            int r0 = r7.getPosition(r0)
            goto L26
        L18:
            int r0 = r7.getChildCount()
            if (r0 == 0) goto Lc
            android.view.View r0 = r7.getChildAt(r1)
            int r0 = r7.getPosition(r0)
        L26:
            r3 = 8
            if (r10 != r3) goto L33
            if (r8 >= r9) goto L2f
            int r4 = r9 + 1
            goto L35
        L2f:
            int r4 = r8 + 1
            r5 = r9
            goto L36
        L33:
            int r4 = r8 + r9
        L35:
            r5 = r8
        L36:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r6 = r7.IsEnabledMessageCompanion
            r6.ColorUtils(r5)
            if (r10 == r2) goto L53
            r6 = 2
            if (r10 == r6) goto L4d
            if (r10 != r3) goto L58
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r10 = r7.IsEnabledMessageCompanion
            r10.FlutterError(r8, r2)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r8 = r7.IsEnabledMessageCompanion
            r8.IsEnabledMessageCompanion(r9, r2)
            goto L58
        L4d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r10 = r7.IsEnabledMessageCompanion
            r10.FlutterError(r8, r9)
            goto L58
        L53:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r10 = r7.IsEnabledMessageCompanion
            r10.IsEnabledMessageCompanion(r8, r9)
        L58:
            if (r4 > r0) goto L5b
            return
        L5b:
            boolean r8 = r7.WakelockPlusApi
            if (r8 == 0) goto L6e
            int r8 = r7.getChildCount()
            if (r8 == 0) goto L7e
            android.view.View r8 = r7.getChildAt(r1)
            int r1 = r7.getPosition(r8)
            goto L7e
        L6e:
            int r8 = r7.getChildCount()
            if (r8 != 0) goto L75
            goto L7e
        L75:
            int r8 = r8 - r2
            android.view.View r8 = r7.getChildAt(r8)
            int r1 = r7.getPosition(r8)
        L7e:
            if (r5 > r1) goto L83
            r7.requestLayout()
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.IsEnabledMessageCompanion(int, int, int):void");
    }

    private boolean ToggleMessageCompanion(int i) {
        if (this._BOUNDARY == 0) {
            return (i == -1) != this.WakelockPlusApi;
        }
        return ((i == -1) == this.WakelockPlusApi) == (getLayoutDirection() == 1);
    }

    private void ColorUtils() {
        this.WakelockPlusApi = (this._BOUNDARY == 1 || getLayoutDirection() != 1) ? this.ColorUtils : !this.ColorUtils;
    }

    private void IsEnabledMessageCompanion(Span span, int i, int i2) {
        int i3 = span.FlutterError;
        if (i == -1) {
            int i4 = span.ColorUtils;
            if (i4 == Integer.MIN_VALUE) {
                span.IsEnabledMessageCompanion();
                i4 = span.ColorUtils;
            }
            if (i4 + i3 <= i2) {
                this._CREATION.set(span.IsEnabledMessage, false);
                return;
            }
            return;
        }
        int i5 = span.ColorUtilsCompanion;
        if (i5 == Integer.MIN_VALUE) {
            span.IsEnabledMessage();
            i5 = span.ColorUtilsCompanion;
        }
        if (i5 - i3 >= i2) {
            this._CREATION.set(span.IsEnabledMessage, false);
        }
    }

    private void ColorUtils(int i, RecyclerView.State state) {
        int position;
        int i2;
        if (i > 0) {
            int childCount = getChildCount();
            position = childCount != 0 ? getPosition(getChildAt(childCount - 1)) : 0;
            i2 = 1;
        } else {
            position = getChildCount() != 0 ? getPosition(getChildAt(0)) : 0;
            i2 = -1;
        }
        this.ICustomTabsCallback.ToggleMessage = true;
        FlutterError(position, state);
        Messages_gKt(i2);
        LayoutState layoutState = this.ICustomTabsCallback;
        layoutState.ColorUtils = position + layoutState.IsEnabledMessageCompanion;
        this.ICustomTabsCallback.ColorUtilsCompanion = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.CoroutineDebuggingKt == null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return this.WakelockPlusApiCodec != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this._BOUNDARY == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this._BOUNDARY == 0;
    }
}
