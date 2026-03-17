package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Optimizer;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.android.flexbox.FlexItem;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.0.4";
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected ConstraintLayoutStates mConstraintLayoutSpec;
    private ConstraintSet mConstraintSet;
    private int mConstraintSetId;
    private ConstraintsChangedListener mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    public ConstraintWidgetContainer mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    Measurer mMeasurer;
    private Metrics mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<ConstraintWidget> mTempMapIdToWidget;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void setDesignInformation(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public Object getDesignInformation(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = TsExtractor.TS_STREAM_TYPE_AIT;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = TsExtractor.TS_STREAM_TYPE_AIT;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = TsExtractor.TS_STREAM_TYPE_AIT;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = TsExtractor.TS_STREAM_TYPE_AIT;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i, i2);
    }

    @Override // android.view.View
    public void setId(int i) {
        this.mChildrenByIds.remove(getId());
        super.setId(i);
        this.mChildrenByIds.put(getId(), this);
    }

    class Measurer implements BasicMeasure.Measurer {
        int ColorUtils;
        ConstraintLayout ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;
        int Messages_gKt;
        int ToggleMessage;

        public Measurer(ConstraintLayout constraintLayout) {
            this.ColorUtilsCompanion = constraintLayout;
        }

        private static boolean FlutterError(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        @Override // androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer
        public final void ColorUtils() {
            int childCount = this.ColorUtilsCompanion.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.ColorUtilsCompanion.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    Placeholder placeholder = (Placeholder) childAt;
                    if (placeholder.IsEnabledMessageCompanion != null) {
                        LayoutParams layoutParams = (LayoutParams) placeholder.getLayoutParams();
                        LayoutParams layoutParams2 = (LayoutParams) placeholder.IsEnabledMessageCompanion.getLayoutParams();
                        layoutParams2.MediaBrowserCompatCustomActionResultReceiver.MediaBrowserCompatMediaBrowserImplApi214 = 0;
                        if (layoutParams.MediaBrowserCompatCustomActionResultReceiver.ITrustedWebActivityService[0] != ConstraintWidget.DimensionBehaviour.FIXED) {
                            ConstraintWidget constraintWidget = layoutParams.MediaBrowserCompatCustomActionResultReceiver;
                            ConstraintWidget constraintWidget2 = layoutParams2.MediaBrowserCompatCustomActionResultReceiver;
                            constraintWidget.WakelockPlusApi(constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.MediaBrowserCompatMediaBrowserImplApi217);
                        }
                        if (layoutParams.MediaBrowserCompatCustomActionResultReceiver.ITrustedWebActivityService[1] != ConstraintWidget.DimensionBehaviour.FIXED) {
                            ConstraintWidget constraintWidget3 = layoutParams.MediaBrowserCompatCustomActionResultReceiver;
                            ConstraintWidget constraintWidget4 = layoutParams2.MediaBrowserCompatCustomActionResultReceiver;
                            constraintWidget3.ColorUtilsCompanion(constraintWidget4.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget4.IEngagementSignalsCallback);
                        }
                        layoutParams2.MediaBrowserCompatCustomActionResultReceiver.MediaBrowserCompatMediaBrowserImplApi214 = 8;
                    }
                }
            }
            int size = this.ColorUtilsCompanion.mConstraintHelpers.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                }
            }
        }

        @Override // androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer
        public final void FlutterError(ConstraintWidget constraintWidget, BasicMeasure.Measure measure) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int i;
            int iMin;
            boolean z;
            int measuredHeight;
            int i2;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 && !constraintWidget.WakelockPlusApiCompanion) {
                measure.ArtificialStackFrames = 0;
                measure.WakelockPlusApi = 0;
                measure.Messages_gKt = 0;
                return;
            }
            if (constraintWidget.MediaBrowserCompatCallbackHandler == null) {
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.ColorUtils;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = measure.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = measure.ColorUtilsCompanion;
            int i4 = measure.WakelockPlusApiCompanioncodec2;
            int i5 = this.ToggleMessage + this.IsEnabledMessage;
            int i6 = this.Messages_gKt;
            View view = (View) constraintWidget.ICustomTabsCallbackStubProxy;
            int i7 = AnonymousClass1.IsEnabledMessageCompanion[dimensionBehaviour.ordinal()];
            if (i7 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            } else if (i7 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.IsEnabledMessageCompanion, i6, -2);
            } else if (i7 == 3) {
                int i8 = this.IsEnabledMessageCompanion;
                ConstraintAnchor constraintAnchor = constraintWidget.ITrustedWebActivityCallbackStubProxy;
                int i9 = constraintAnchor != null ? constraintAnchor.IsEnabledMessageCompanion : 0;
                ConstraintAnchor constraintAnchor2 = constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
                if (constraintAnchor2 != null) {
                    i9 += constraintAnchor2.IsEnabledMessageCompanion;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i8, i6 + i9, -1);
            } else if (i7 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.IsEnabledMessageCompanion, i6, -2);
                boolean z2 = constraintWidget.INotificationSideChannel == 1;
                if (measure.WakelockPlusApiCompanion == BasicMeasure.Measure.FlutterError || measure.WakelockPlusApiCompanion == BasicMeasure.Measure.IsEnabledMessageCompanion) {
                    boolean z3 = view.getMeasuredHeight() == (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback);
                    if (measure.WakelockPlusApiCompanion == BasicMeasure.Measure.IsEnabledMessageCompanion || !z2 || ((z2 && z3) || (view instanceof Placeholder) || constraintWidget.ColorUtils())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217, 1073741824);
                    }
                }
            }
            int i10 = AnonymousClass1.IsEnabledMessageCompanion[dimensionBehaviour2.ordinal()];
            if (i10 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            } else if (i10 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.FlutterError, i5, -2);
            } else if (i10 == 3) {
                int i11 = this.FlutterError;
                int i12 = constraintWidget.ITrustedWebActivityCallbackStubProxy != null ? constraintWidget.MediaBrowserCompatMediaBrowserImpl.IsEnabledMessageCompanion : 0;
                if (constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 != null) {
                    i12 += constraintWidget.ArtificialStackFrames.IsEnabledMessageCompanion;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, i5 + i12, -1);
            } else if (i10 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.FlutterError, i5, -2);
                boolean z4 = constraintWidget.ITrustedWebActivityServiceStubProxy == 1;
                if (measure.WakelockPlusApiCompanion == BasicMeasure.Measure.FlutterError || measure.WakelockPlusApiCompanion == BasicMeasure.Measure.IsEnabledMessageCompanion) {
                    boolean z5 = view.getMeasuredWidth() == (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217);
                    if (measure.WakelockPlusApiCompanion == BasicMeasure.Measure.IsEnabledMessageCompanion || !z4 || ((z4 && z5) || (view instanceof Placeholder) || constraintWidget.ColorUtilsCompanion())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback, 1073741824);
                    }
                }
            }
            ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget.MediaBrowserCompatCallbackHandler;
            if (constraintWidgetContainer != null && Optimizer.IsEnabledMessageCompanion(ConstraintLayout.this.mOptimizationLevel, 256)) {
                if (view.getMeasuredWidth() == (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217)) {
                    if (view.getMeasuredWidth() < (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217)) {
                        if (view.getMeasuredHeight() == (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback)) {
                            if (view.getMeasuredHeight() < (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.IEngagementSignalsCallback) && view.getBaseline() == constraintWidget.WakelockPlusApiCodec && (!constraintWidget.AudioAttributesImplApi26Parcelizer || constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8)) {
                                if (FlutterError(constraintWidget.IPostMessageService_Parcel, iMakeMeasureSpec, constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217)) {
                                    if (FlutterError(constraintWidget.ITrustedWebActivityCallbackStub, iMakeMeasureSpec2, constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback)) {
                                        measure.ArtificialStackFrames = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
                                        measure.WakelockPlusApi = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback;
                                        measure.Messages_gKt = constraintWidget.WakelockPlusApiCodec;
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            boolean z6 = dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z7 = dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z8 = dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z9 = dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z10 = z6 && constraintWidget.ICustomTabsCallbackStub > 0.0f;
            boolean z11 = z7 && constraintWidget.ICustomTabsCallbackStub > 0.0f;
            if (view == null) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (measure.WakelockPlusApiCompanion != BasicMeasure.Measure.FlutterError && measure.WakelockPlusApiCompanion != BasicMeasure.Measure.IsEnabledMessageCompanion && z6 && constraintWidget.INotificationSideChannel == 0 && z7 && constraintWidget.ITrustedWebActivityServiceStubProxy == 0) {
                i2 = -1;
                measuredHeight = 0;
                z = false;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (constraintWidget instanceof androidx.constraintlayout.solver.widgets.VirtualLayout)) {
                    ((VirtualLayout) view).IsEnabledMessageCompanion((androidx.constraintlayout.solver.widgets.VirtualLayout) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                constraintWidget.IPostMessageService_Parcel = iMakeMeasureSpec;
                constraintWidget.ITrustedWebActivityCallbackStub = iMakeMeasureSpec2;
                constraintWidget.AudioAttributesImplApi26Parcelizer = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = constraintWidget.INotificationSideChannelStubProxy > 0 ? Math.max(constraintWidget.INotificationSideChannelStubProxy, measuredWidth) : measuredWidth;
                if (constraintWidget.ITrustedWebActivityService_Parcel > 0) {
                    iMax = Math.min(constraintWidget.ITrustedWebActivityService_Parcel, iMax);
                }
                if (constraintWidget.read > 0) {
                    iMin = Math.max(constraintWidget.read, measuredHeight2);
                    i = iMakeMeasureSpec2;
                } else {
                    i = iMakeMeasureSpec2;
                    iMin = measuredHeight2;
                }
                if (constraintWidget.INotificationSideChannelDefault > 0) {
                    iMin = Math.min(constraintWidget.INotificationSideChannelDefault, iMin);
                }
                if (!Optimizer.IsEnabledMessageCompanion(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z10 && z8) {
                        iMax = (int) ((iMin * constraintWidget.ICustomTabsCallbackStub) + 0.5f);
                    } else if (z11 && z9) {
                        iMin = (int) ((iMax / constraintWidget.ICustomTabsCallbackStub) + 0.5f);
                    }
                }
                if (measuredWidth == iMax && measuredHeight2 == iMin) {
                    measuredHeight = iMin;
                    i2 = -1;
                    z = false;
                } else {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    int iMakeMeasureSpec3 = measuredHeight2 != iMin ? View.MeasureSpec.makeMeasureSpec(iMin, 1073741824) : i;
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                    constraintWidget.IPostMessageService_Parcel = iMakeMeasureSpec;
                    constraintWidget.ITrustedWebActivityCallbackStub = iMakeMeasureSpec3;
                    z = false;
                    constraintWidget.AudioAttributesImplApi26Parcelizer = false;
                    int measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    iMax = measuredWidth2;
                    baseline = view.getBaseline();
                    i2 = -1;
                }
            }
            boolean z12 = baseline != i2 ? true : z;
            measure.ToggleMessageCompanion = (iMax == measure.ColorUtilsCompanion && measuredHeight == measure.WakelockPlusApiCompanioncodec2) ? z : true;
            if (layoutParams.ITrustedWebActivityCallbackStub) {
                z12 = true;
            }
            if (z12 && baseline != -1 && constraintWidget.WakelockPlusApiCodec != baseline) {
                measure.ToggleMessageCompanion = true;
            }
            measure.ArtificialStackFrames = iMax;
            measure.WakelockPlusApi = measuredHeight;
            measure.ToggleMessage = z12;
            measure.Messages_gKt = baseline;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    protected void parseLayoutDescription(int i) {
        this.mConstraintLayoutSpec = new ConstraintLayoutStates(getContext(), this, i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof androidx.constraintlayout.solver.widgets.Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.MediaBrowserCompatCustomActionResultReceiver = new androidx.constraintlayout.solver.widgets.Guideline();
            layoutParams.IPostMessageServiceDefault = true;
            ((androidx.constraintlayout.solver.widgets.Guideline) layoutParams.MediaBrowserCompatCustomActionResultReceiver).WakelockPlusApiCompanioncodec2(layoutParams.ITrustedWebActivityServiceStub);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.FlutterError();
            ((LayoutParams) view.getLayoutParams()).IEngagementSignalsCallback_Parcel = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        ConstraintWidget viewWidget = getViewWidget(view);
        this.mLayoutWidget.RatingCompat.remove(viewWidget);
        viewWidget.ICustomTabsCallbackDefault();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void setMinWidth(int i) {
        if (i == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i;
        requestLayout();
    }

    public void setMaxHeight(int i) {
        if (i == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i;
        requestLayout();
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            setChildrenConstraints();
        }
        return z;
    }

    private void setChildrenConstraints() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ConstraintWidget viewWidget = getViewWidget(getChildAt(i));
            if (viewWidget != null) {
                viewWidget.ICustomTabsCallbackDefault();
            }
        }
        if (zIsInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).ICustomTabsCallback_Parcel = resourceName;
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                    Constraints constraints = (Constraints) childAt2;
                    if (constraints.ColorUtilsCompanion == null) {
                        constraints.ColorUtilsCompanion = new ConstraintSet();
                    }
                    ConstraintSet constraintSet = constraints.ColorUtilsCompanion;
                    int childCount2 = constraints.getChildCount();
                    constraintSet.IsEnabledMessage.clear();
                    for (int i4 = 0; i4 < childCount2; i4++) {
                        View childAt3 = constraints.getChildAt(i4);
                        Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt3.getLayoutParams();
                        int id = childAt3.getId();
                        if (constraintSet.FlutterError && id == -1) {
                            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                        }
                        if (!constraintSet.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                            constraintSet.IsEnabledMessage.put(Integer.valueOf(id), new ConstraintSet.Constraint());
                        }
                        ConstraintSet.Constraint constraint = constraintSet.IsEnabledMessage.get(Integer.valueOf(id));
                        if (childAt3 instanceof ConstraintHelper) {
                            ConstraintSet.Constraint.ColorUtilsCompanion(constraint, (ConstraintHelper) childAt3, id, layoutParams);
                        }
                        constraint.ColorUtilsCompanion(id, layoutParams);
                    }
                    this.mConstraintSet = constraints.ColorUtilsCompanion;
                }
            }
        }
        ConstraintSet constraintSet2 = this.mConstraintSet;
        if (constraintSet2 != null) {
            constraintSet2.ColorUtilsCompanion(this);
        }
        this.mLayoutWidget.RatingCompat.clear();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i5 = 0; i5 < size; i5++) {
                this.mConstraintHelpers.get(i5).IsEnabledMessage(this);
            }
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            if (childAt4 instanceof Placeholder) {
                Placeholder placeholder = (Placeholder) childAt4;
                if (placeholder.IsEnabledMessage == -1 && !placeholder.isInEditMode()) {
                    placeholder.setVisibility(placeholder.ColorUtils);
                }
                View viewFindViewById = findViewById(placeholder.IsEnabledMessage);
                placeholder.IsEnabledMessageCompanion = viewFindViewById;
                if (viewFindViewById != null) {
                    ((LayoutParams) viewFindViewById.getLayoutParams()).IEngagementSignalsCallbackStubProxy = true;
                    placeholder.IsEnabledMessageCompanion.setVisibility(0);
                    placeholder.setVisibility(0);
                }
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            this.mTempMapIdToWidget.put(childAt5.getId(), getViewWidget(childAt5));
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt6 = getChildAt(i8);
            ConstraintWidget viewWidget2 = getViewWidget(childAt6);
            if (viewWidget2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) childAt6.getLayoutParams();
                this.mLayoutWidget.IsEnabledMessage(viewWidget2);
                applyConstraintsFromLayoutParams(zIsInEditMode, childAt6, viewWidget2, layoutParams2, this.mTempMapIdToWidget);
            }
        }
    }

    public void applyConstraintsFromLayoutParams(boolean z, View view, ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        layoutParams.ColorUtils();
        layoutParams.IEngagementSignalsCallbackDefault = false;
        constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 = view.getVisibility();
        if (layoutParams.IEngagementSignalsCallbackStubProxy) {
            constraintWidget.WakelockPlusApiCompanion = true;
            constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 = 8;
        }
        constraintWidget.ICustomTabsCallbackStubProxy = view;
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).IsEnabledMessage(constraintWidget, this.mLayoutWidget.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
        }
        if (layoutParams.IPostMessageServiceDefault) {
            androidx.constraintlayout.solver.widgets.Guideline guideline = (androidx.constraintlayout.solver.widgets.Guideline) constraintWidget;
            int i = layoutParams.ITrustedWebActivityServiceStubProxy;
            int i2 = layoutParams.INotificationSideChannel;
            float f = layoutParams.INotificationSideChannel_Parcel;
            if (f != -1.0f) {
                guideline.ColorUtilsCompanion(f);
                return;
            } else if (i != -1) {
                guideline.WakelockPlusApiCodec(i);
                return;
            } else {
                if (i2 != -1) {
                    guideline.WakelockPlusApiCompanionExternalSyntheticLambda0(i2);
                    return;
                }
                return;
            }
        }
        int i3 = layoutParams.RemoteActionCompatParcelizer;
        int i4 = layoutParams.read;
        int i5 = layoutParams.INotificationSideChannelStub;
        int i6 = layoutParams.AudioAttributesImplApi21Parcelizer;
        int i7 = layoutParams.ITrustedWebActivityService_Parcel;
        int i8 = layoutParams.INotificationSideChannelDefault;
        float f2 = layoutParams.INotificationSideChannelStubProxy;
        if (layoutParams.ColorUtils != -1) {
            ConstraintWidget constraintWidget6 = sparseArray.get(layoutParams.ColorUtils);
            if (constraintWidget6 != null) {
                float f3 = layoutParams.IsEnabledMessage;
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.CENTER).FlutterError(constraintWidget6.IsEnabledMessage(ConstraintAnchor.Type.CENTER), layoutParams.ToggleMessageCompanion, 0, true);
                constraintWidget._CREATION = f3;
            }
        } else {
            if (i3 != -1) {
                ConstraintWidget constraintWidget7 = sparseArray.get(i3);
                if (constraintWidget7 != null) {
                    constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.LEFT).FlutterError(constraintWidget7.IsEnabledMessage(ConstraintAnchor.Type.LEFT), layoutParams.leftMargin, i7, true);
                }
            } else if (i4 != -1 && (constraintWidget2 = sparseArray.get(i4)) != null) {
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.LEFT).FlutterError(constraintWidget2.IsEnabledMessage(ConstraintAnchor.Type.RIGHT), layoutParams.leftMargin, i7, true);
            }
            if (i5 != -1) {
                ConstraintWidget constraintWidget8 = sparseArray.get(i5);
                if (constraintWidget8 != null) {
                    constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.RIGHT).FlutterError(constraintWidget8.IsEnabledMessage(ConstraintAnchor.Type.LEFT), layoutParams.rightMargin, i8, true);
                }
            } else if (i6 != -1 && (constraintWidget3 = sparseArray.get(i6)) != null) {
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.RIGHT).FlutterError(constraintWidget3.IsEnabledMessage(ConstraintAnchor.Type.RIGHT), layoutParams.rightMargin, i8, true);
            }
            if (layoutParams.MediaBrowserCompatApi21Impl != -1) {
                ConstraintWidget constraintWidget9 = sparseArray.get(layoutParams.MediaBrowserCompatApi21Impl);
                if (constraintWidget9 != null) {
                    constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.TOP).FlutterError(constraintWidget9.IsEnabledMessage(ConstraintAnchor.Type.TOP), layoutParams.topMargin, layoutParams.ICustomTabsCallbackStub, true);
                }
            } else if (layoutParams.MediaBrowserCompatConnectionCallback != -1 && (constraintWidget4 = sparseArray.get(layoutParams.MediaBrowserCompatConnectionCallback)) != null) {
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.TOP).FlutterError(constraintWidget4.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM), layoutParams.topMargin, layoutParams.ICustomTabsCallbackStub, true);
            }
            if (layoutParams.FlutterError != -1) {
                ConstraintWidget constraintWidget10 = sparseArray.get(layoutParams.FlutterError);
                if (constraintWidget10 != null) {
                    constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM).FlutterError(constraintWidget10.IsEnabledMessage(ConstraintAnchor.Type.TOP), layoutParams.bottomMargin, layoutParams._BOUNDARY, true);
                }
            } else if (layoutParams.ColorUtilsCompanion != -1 && (constraintWidget5 = sparseArray.get(layoutParams.ColorUtilsCompanion)) != null) {
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM).FlutterError(constraintWidget5.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM), layoutParams.bottomMargin, layoutParams._BOUNDARY, true);
            }
            if (layoutParams.IsEnabledMessageCompanion != -1) {
                View view2 = this.mChildrenByIds.get(layoutParams.IsEnabledMessageCompanion);
                ConstraintWidget constraintWidget11 = sparseArray.get(layoutParams.IsEnabledMessageCompanion);
                if (constraintWidget11 != null && view2 != null && (view2.getLayoutParams() instanceof LayoutParams)) {
                    LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                    layoutParams.ITrustedWebActivityCallbackStub = true;
                    layoutParams2.ITrustedWebActivityCallbackStub = true;
                    constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BASELINE).FlutterError(constraintWidget11.IsEnabledMessage(ConstraintAnchor.Type.BASELINE), 0, -1, true);
                    constraintWidget.WakelockPlusApi = true;
                    layoutParams2.MediaBrowserCompatCustomActionResultReceiver.WakelockPlusApi = true;
                    constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.TOP).ColorUtilsCompanion();
                    constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM).ColorUtilsCompanion();
                }
            }
            if (f2 >= 0.0f) {
                constraintWidget.IPostMessageServiceDefault = f2;
            }
            if (layoutParams.MediaBrowserCompat >= 0.0f) {
                constraintWidget.MediaBrowserCompatMediaBrowserImplApi21 = layoutParams.MediaBrowserCompat;
            }
        }
        if (z && (layoutParams.WakelockPlusApiCompanionExternalSyntheticLambda1 != -1 || layoutParams.ArtificialStackFrames != -1)) {
            constraintWidget.ColorUtilsCompanion(layoutParams.WakelockPlusApiCompanionExternalSyntheticLambda1, layoutParams.ArtificialStackFrames);
        }
        if (!layoutParams.ICustomTabsServiceStubProxy) {
            if (layoutParams.width == -1) {
                if (layoutParams.WakelockPlusApi) {
                    constraintWidget.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                } else {
                    constraintWidget.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                }
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.LEFT).IsEnabledMessageCompanion = layoutParams.leftMargin;
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.RIGHT).IsEnabledMessageCompanion = layoutParams.rightMargin;
            } else {
                constraintWidget.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                constraintWidget.WakelockPlusApi(0);
            }
        } else {
            constraintWidget.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.FIXED;
            constraintWidget.WakelockPlusApi(layoutParams.width);
            if (layoutParams.width == -2) {
                constraintWidget.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
        }
        if (!layoutParams.MediaBrowserCompatCallbackHandler) {
            if (layoutParams.height == -1) {
                if (layoutParams.Messages_gKt) {
                    constraintWidget.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                } else {
                    constraintWidget.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                }
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.TOP).IsEnabledMessageCompanion = layoutParams.topMargin;
                constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM).IsEnabledMessageCompanion = layoutParams.bottomMargin;
            } else {
                constraintWidget.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                constraintWidget.ColorUtilsCompanion(0);
            }
        } else {
            constraintWidget.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.FIXED;
            constraintWidget.ColorUtilsCompanion(layoutParams.height);
            if (layoutParams.height == -2) {
                constraintWidget.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
        }
        constraintWidget.ColorUtils(layoutParams.ToggleMessage);
        constraintWidget.MediaBrowserCompatMediaBrowserImplApi213[0] = layoutParams.ICustomTabsService_Parcel;
        constraintWidget.MediaBrowserCompatMediaBrowserImplApi213[1] = layoutParams.MediaBrowserCompatCustomActionCallback;
        constraintWidget.IEngagementSignalsCallback_Parcel = layoutParams.IEngagementSignalsCallback;
        constraintWidget.MediaBrowserCompatItemCallbackItemCallbackApi23 = layoutParams.AudioAttributesImplBaseParcelizer;
        int i9 = layoutParams.ITrustedWebActivityCallbackDefault;
        int i10 = layoutParams.ITrustedWebActivityService;
        int i11 = layoutParams.IPostMessageService_Parcel;
        float f4 = layoutParams.ITrustedWebActivityServiceDefault;
        constraintWidget.INotificationSideChannel = i9;
        constraintWidget.INotificationSideChannelStubProxy = i10;
        if (i11 == Integer.MAX_VALUE) {
            i11 = 0;
        }
        constraintWidget.ITrustedWebActivityService_Parcel = i11;
        constraintWidget.RemoteActionCompatParcelizer = f4;
        if (f4 > 0.0f && f4 < 1.0f && i9 == 0) {
            constraintWidget.INotificationSideChannel = 2;
        }
        int i12 = layoutParams.ITrustedWebActivityCallback;
        int i13 = layoutParams.ITrustedWebActivityCallbackStubProxy;
        int i14 = layoutParams.IPostMessageServiceStubProxy;
        float f5 = layoutParams.ITrustedWebActivityCallback_Parcel;
        constraintWidget.ITrustedWebActivityServiceStubProxy = i12;
        constraintWidget.read = i13;
        constraintWidget.INotificationSideChannelDefault = i14 != Integer.MAX_VALUE ? i14 : 0;
        constraintWidget.INotificationSideChannel_Parcel = f5;
        if (f5 <= 0.0f || f5 >= 1.0f || i12 != 0) {
            return;
        }
        constraintWidget.ITrustedWebActivityServiceStubProxy = 2;
    }

    private final ConstraintWidget getTargetWidget(int i) {
        if (i == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).MediaBrowserCompatCustomActionResultReceiver;
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).MediaBrowserCompatCustomActionResultReceiver;
    }

    public void fillMetrics(Metrics metrics) {
        this.mMetrics = metrics;
        this.mLayoutWidget.ColorUtils(metrics);
    }

    public void resolveSystem(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i4 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        Measurer measurer = this.mMeasurer;
        measurer.ToggleMessage = iMax;
        measurer.IsEnabledMessage = iMax2;
        measurer.Messages_gKt = paddingWidth;
        measurer.ColorUtils = i4;
        measurer.IsEnabledMessageCompanion = i2;
        measurer.FlutterError = i3;
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (isRtl()) {
                iMax3 = iMax4;
            }
        } else {
            iMax3 = Math.max(0, getPaddingLeft());
        }
        int i5 = size - paddingWidth;
        int i6 = size2 - i4;
        setSelfDimensionBehaviour(constraintWidgetContainer, mode, i5, mode2, i6);
        constraintWidgetContainer.IsEnabledMessage(i, mode, i5, mode2, i6, iMax3, iMax);
    }

    public void resolveMeasuredDimension(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        int i5 = this.mMeasurer.ColorUtils;
        int iResolveSizeAndState = resolveSizeAndState(i3 + this.mMeasurer.Messages_gKt, i, 0);
        int iResolveSizeAndState2 = resolveSizeAndState(i4 + i5, i2, 0);
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & FlexItem.MAX_SIZE);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2 & FlexItem.MAX_SIZE);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                if (getChildAt(i3).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
                i3++;
            }
        }
        if (!this.mDirtyHierarchy) {
            int i4 = this.mOnMeasureWidthMeasureSpec;
            if (i4 != i || this.mOnMeasureHeightMeasureSpec != i2) {
                if (i4 == i && View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.mOnMeasureHeightMeasureSpec) == Integer.MIN_VALUE) {
                    int size = View.MeasureSpec.getSize(i2);
                    ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
                    if (size >= (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.IEngagementSignalsCallback)) {
                        this.mOnMeasureWidthMeasureSpec = i;
                        this.mOnMeasureHeightMeasureSpec = i2;
                        ConstraintWidgetContainer constraintWidgetContainer2 = this.mLayoutWidget;
                        int i5 = constraintWidgetContainer2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer2.MediaBrowserCompatMediaBrowserImplApi217;
                        ConstraintWidgetContainer constraintWidgetContainer3 = this.mLayoutWidget;
                        resolveMeasuredDimension(i, i2, i5, constraintWidgetContainer3.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidgetContainer3.IEngagementSignalsCallback : 0, this.mLayoutWidget.MediaDescriptionCompatApi23Impl, this.mLayoutWidget.MediaBrowserCompatMediaBrowserImplBase2);
                        return;
                    }
                }
            } else {
                ConstraintWidgetContainer constraintWidgetContainer4 = this.mLayoutWidget;
                int i6 = constraintWidgetContainer4.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer4.MediaBrowserCompatMediaBrowserImplApi217;
                ConstraintWidgetContainer constraintWidgetContainer5 = this.mLayoutWidget;
                resolveMeasuredDimension(i, i2, i6, constraintWidgetContainer5.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidgetContainer5.IEngagementSignalsCallback : 0, this.mLayoutWidget.MediaDescriptionCompatApi23Impl, this.mLayoutWidget.MediaBrowserCompatMediaBrowserImplBase2);
                return;
            }
        }
        this.mOnMeasureWidthMeasureSpec = i;
        this.mOnMeasureHeightMeasureSpec = i2;
        this.mLayoutWidget.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                ConstraintWidgetContainer constraintWidgetContainer6 = this.mLayoutWidget;
                constraintWidgetContainer6.IsEnabledMessage.ColorUtils(constraintWidgetContainer6);
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i, i2);
        ConstraintWidgetContainer constraintWidgetContainer7 = this.mLayoutWidget;
        int i7 = constraintWidgetContainer7.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer7.MediaBrowserCompatMediaBrowserImplApi217;
        ConstraintWidgetContainer constraintWidgetContainer8 = this.mLayoutWidget;
        resolveMeasuredDimension(i, i2, i7, constraintWidgetContainer8.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidgetContainer8.IEngagementSignalsCallback : 0, this.mLayoutWidget.MediaDescriptionCompatApi23Impl, this.mLayoutWidget.MediaBrowserCompatMediaBrowserImplBase2);
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 && 1 == getLayoutDirection();
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[PHI: r2
      0x002f: PHI (r2v4 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r2v3 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
      (r2v0 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:9:0x0026, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[PHI: r3
      0x0055: PHI (r3v4 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r3v3 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
      (r3v0 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:21:0x004c, B:17:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void setSelfDimensionBehaviour(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer r9, int r10, int r11, int r12, int r13) {
        /*
            r8 = this;
            androidx.constraintlayout.widget.ConstraintLayout$Measurer r0 = r8.mMeasurer
            int r0 = r0.ColorUtils
            androidx.constraintlayout.widget.ConstraintLayout$Measurer r1 = r8.mMeasurer
            int r1 = r1.Messages_gKt
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            int r4 = r8.getChildCount()
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = 0
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 == r7) goto L31
            if (r10 == 0) goto L24
            if (r10 == r5) goto L1c
            goto L2f
        L1c:
            int r10 = r8.mMaxWidth
            int r10 = r10 - r1
            int r11 = java.lang.Math.min(r10, r11)
            goto L3b
        L24:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r4 != 0) goto L2f
            int r10 = r8.mMinWidth
            int r11 = java.lang.Math.max(r6, r10)
            goto L3b
        L2f:
            r11 = r6
            goto L3b
        L31:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r4 != 0) goto L3b
            int r10 = r8.mMinWidth
            int r11 = java.lang.Math.max(r6, r10)
        L3b:
            if (r12 == r7) goto L57
            if (r12 == 0) goto L4a
            if (r12 == r5) goto L42
            goto L55
        L42:
            int r10 = r8.mMaxHeight
            int r10 = r10 - r0
            int r13 = java.lang.Math.min(r10, r13)
            goto L61
        L4a:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r4 != 0) goto L55
            int r10 = r8.mMinHeight
            int r13 = java.lang.Math.max(r6, r10)
            goto L61
        L55:
            r13 = r6
            goto L61
        L57:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r4 != 0) goto L61
            int r10 = r8.mMinHeight
            int r13 = java.lang.Math.max(r6, r10)
        L61:
            int r10 = r9.MediaBrowserCompatMediaBrowserImplApi214
            r12 = 8
            if (r10 != r12) goto L69
            r10 = r6
            goto L6b
        L69:
            int r10 = r9.MediaBrowserCompatMediaBrowserImplApi217
        L6b:
            r4 = 1
            if (r11 != r10) goto L78
            int r10 = r9.MediaBrowserCompatMediaBrowserImplApi214
            if (r10 != r12) goto L74
            r10 = r6
            goto L76
        L74:
            int r10 = r9.IEngagementSignalsCallback
        L76:
            if (r13 == r10) goto L7c
        L78:
            androidx.constraintlayout.solver.widgets.analyzer.DependencyGraph r10 = r9.ColorUtils
            r10.ToggleMessageCompanion = r4
        L7c:
            r9.WakelockPlusApiCompanion(r6)
            r9.ToggleMessage(r6)
            int r10 = r8.mMaxWidth
            int r10 = r10 - r1
            int[] r12 = r9.INotificationSideChannelStub
            r12[r6] = r10
            int r10 = r8.mMaxHeight
            int r10 = r10 - r0
            int[] r12 = r9.INotificationSideChannelStub
            r12[r4] = r10
            r9.Messages_gKt(r6)
            r9.ToggleMessageCompanion(r6)
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour[] r10 = r9.ITrustedWebActivityService
            r10[r6] = r2
            r9.WakelockPlusApi(r11)
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour[] r10 = r9.ITrustedWebActivityService
            r10[r4] = r3
            r9.ColorUtilsCompanion(r13)
            int r10 = r8.mMinWidth
            int r10 = r10 - r1
            r9.Messages_gKt(r10)
            int r10 = r8.mMinHeight
            int r10 = r10 - r0
            r9.ToggleMessageCompanion(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.setSelfDimensionBehaviour(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer, int, int, int, int):void");
    }

    public void setState(int i, int i2, int i3) {
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.IsEnabledMessageCompanion(i, i2, i3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.MediaBrowserCompatCustomActionResultReceiver;
            if ((childAt.getVisibility() != 8 || layoutParams.IPostMessageServiceDefault || layoutParams.IEngagementSignalsCallback_Parcel || layoutParams.IPostMessageService || zIsInEditMode) && !layoutParams.IEngagementSignalsCallbackStubProxy) {
                int iWakelockPlusApiCompanionExternalSyntheticLambda1 = constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1();
                int iWakelockPlusApiCompanionExternalSyntheticLambda0 = constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda0();
                int i6 = (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217) + iWakelockPlusApiCompanionExternalSyntheticLambda1;
                int i7 = (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback) + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                childAt.layout(iWakelockPlusApiCompanionExternalSyntheticLambda1, iWakelockPlusApiCompanionExternalSyntheticLambda0, i6, i7);
                if ((childAt instanceof Placeholder) && (view = ((Placeholder) childAt).IsEnabledMessageCompanion) != null) {
                    view.setVisibility(0);
                    view.layout(iWakelockPlusApiCompanionExternalSyntheticLambda1, iWakelockPlusApiCompanionExternalSyntheticLambda0, i6, i7);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                this.mConstraintHelpers.get(i8).IsEnabledMessageCompanion();
            }
        }
    }

    public void setOptimizationLevel(int i) {
        this.mOptimizationLevel = i;
        this.mLayoutWidget.ArtificialStackFrames(i);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public View getViewById(int i) {
        return this.mChildrenByIds.get(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.mConstraintHelpers.get(i).ColorUtils(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public void loadLayoutDescription(int i) {
        if (i != 0) {
            try {
                this.mConstraintLayoutSpec = new ConstraintLayoutStates(getContext(), this, i);
                return;
            } catch (Resources.NotFoundException unused) {
            }
        }
        this.mConstraintLayoutSpec = null;
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int ArtificialStackFrames;
        public int AudioAttributesCompatParcelizer;
        int AudioAttributesImplApi21Parcelizer;
        public int AudioAttributesImplApi26Parcelizer;
        public int AudioAttributesImplBaseParcelizer;
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public int CoroutineDebuggingKt;
        public int FlutterError;
        public int ICustomTabsCallback;
        public int ICustomTabsCallbackDefault;
        public int ICustomTabsCallbackStub;
        public int ICustomTabsCallbackStubProxy;
        public int ICustomTabsCallback_Parcel;
        public float ICustomTabsService;
        public int ICustomTabsServiceDefault;
        public float ICustomTabsServiceStub;
        boolean ICustomTabsServiceStubProxy;
        public float ICustomTabsService_Parcel;
        public int IEngagementSignalsCallback;
        public boolean IEngagementSignalsCallbackDefault;
        public int IEngagementSignalsCallbackStub;
        boolean IEngagementSignalsCallbackStubProxy;
        boolean IEngagementSignalsCallback_Parcel;
        int INotificationSideChannel;
        int INotificationSideChannelDefault;
        int INotificationSideChannelStub;
        float INotificationSideChannelStubProxy;
        float INotificationSideChannel_Parcel;
        boolean IPostMessageService;
        boolean IPostMessageServiceDefault;
        public int IPostMessageServiceStub;
        public int IPostMessageServiceStubProxy;
        public int IPostMessageService_Parcel;
        public int ITrustedWebActivityCallback;
        public int ITrustedWebActivityCallbackDefault;
        boolean ITrustedWebActivityCallbackStub;
        public int ITrustedWebActivityCallbackStubProxy;
        public float ITrustedWebActivityCallback_Parcel;
        public int ITrustedWebActivityService;
        public float ITrustedWebActivityServiceDefault;
        public int ITrustedWebActivityServiceStub;
        int ITrustedWebActivityServiceStubProxy;
        int ITrustedWebActivityService_Parcel;
        public int IconCompatParcelizer;
        public float IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        public float MediaBrowserCompat;
        public int MediaBrowserCompatApi21Impl;
        boolean MediaBrowserCompatCallbackHandler;
        public int MediaBrowserCompatConnectionCallback;
        public float MediaBrowserCompatCustomActionCallback;
        public ConstraintWidget MediaBrowserCompatCustomActionResultReceiver;
        public boolean Messages_gKt;
        int RemoteActionCompatParcelizer;
        public String ToggleMessage;
        public int ToggleMessageCompanion;
        public boolean WakelockPlusApi;
        public int WakelockPlusApiCodec;
        public String WakelockPlusApiCompanion;
        float WakelockPlusApiCompanionExternalSyntheticLambda0;
        public int WakelockPlusApiCompanionExternalSyntheticLambda1;
        int WakelockPlusApiCompanioncodec2;
        public int _BOUNDARY;
        public int _CREATION;
        int read;
        public int write;

        /* JADX INFO: loaded from: classes2.dex */
        static class Table {
            public static final SparseIntArray ColorUtilsCompanion;

            private Table() {
            }

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                ColorUtilsCompanion = sparseIntArray;
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBase1, 8);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBase, 9);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBase2, 10);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBase4, 11);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection, 12);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, 13);
                sparseIntArray.append(R.styleable.MediaBrowserCompatApi21Impl, 14);
                sparseIntArray.append(R.styleable.AudioAttributesImplBaseParcelizer, 15);
                sparseIntArray.append(R.styleable.MediaBrowserCompat, 16);
                sparseIntArray.append(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, 2);
                sparseIntArray.append(R.styleable.MediaBrowserCompatItemCallback, 3);
                sparseIntArray.append(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, 4);
                sparseIntArray.append(R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26, 49);
                sparseIntArray.append(R.styleable.MediaBrowserCompatSubscriptionCallback, 50);
                sparseIntArray.append(R.styleable.MediaBrowserCompatItemCallbackItemCallbackApi23, 5);
                sparseIntArray.append(R.styleable.MediaBrowserCompatItemReceiver, 6);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi21, 7);
                sparseIntArray.append(R.styleable.ICustomTabsServiceDefault, 1);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBase5, 17);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBase6, 18);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImpl, 19);
                sparseIntArray.append(R.styleable.MediaBrowserCompatCustomActionCallback, 20);
                sparseIntArray.append(R.styleable.MediaDescriptionCompat, 21);
                sparseIntArray.append(R.styleable.MediaMetadataCompat1, 22);
                sparseIntArray.append(R.styleable.MediaDescriptionCompatBuilder, 23);
                sparseIntArray.append(R.styleable.MediaDescriptionCompat1, 24);
                sparseIntArray.append(R.styleable.MediaMetadataCompat, 25);
                sparseIntArray.append(R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21, 26);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi215, 29);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1, 30);
                sparseIntArray.append(R.styleable.MediaBrowserCompatCustomActionResultReceiver, 44);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi26, 45);
                sparseIntArray.append(R.styleable.MediaBrowserCompatSearchResultReceiver, 46);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi213, 47);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserServiceCallbackImpl, 48);
                sparseIntArray.append(R.styleable.IconCompatParcelizer, 27);
                sparseIntArray.append(R.styleable.write, 28);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaItem1, 31);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi211, 32);
                sparseIntArray.append(R.styleable.MediaBrowserCompatSearchCallback, 33);
                sparseIntArray.append(R.styleable.MediaBrowserCompatSubscription, 34);
                sparseIntArray.append(R.styleable.MediaBrowserCompatServiceBinderWrapper, 35);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi212, 36);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi214, 37);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi216, 38);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi23, 39);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaItem, 40);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplApi217, 41);
                sparseIntArray.append(R.styleable.MediaBrowserCompatCallbackHandler, 42);
                sparseIntArray.append(R.styleable.MediaBrowserCompatConnectionCallback, 43);
                sparseIntArray.append(R.styleable.MediaBrowserCompatMediaBrowserImplBase3, 51);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            int i;
            super(context, attributeSet);
            this.ICustomTabsCallback_Parcel = -1;
            this.ICustomTabsServiceDefault = -1;
            this.ICustomTabsService = -1.0f;
            this.IEngagementSignalsCallbackStub = -1;
            this.IPostMessageServiceStub = -1;
            this.IconCompatParcelizer = -1;
            this.AudioAttributesImplApi26Parcelizer = -1;
            this.MediaBrowserCompatApi21Impl = -1;
            this.MediaBrowserCompatConnectionCallback = -1;
            this.FlutterError = -1;
            this.ColorUtilsCompanion = -1;
            this.IsEnabledMessageCompanion = -1;
            this.ColorUtils = -1;
            this.ToggleMessageCompanion = 0;
            this.IsEnabledMessage = 0.0f;
            this.AudioAttributesCompatParcelizer = -1;
            this.write = -1;
            this._CREATION = -1;
            this.WakelockPlusApiCodec = -1;
            this.CoroutineDebuggingKt = -1;
            this.ICustomTabsCallbackStub = -1;
            this.ICustomTabsCallbackDefault = -1;
            this._BOUNDARY = -1;
            this.ICustomTabsCallbackStubProxy = -1;
            this.ICustomTabsCallback = -1;
            this.ICustomTabsServiceStub = 0.5f;
            this.MediaBrowserCompat = 0.5f;
            this.ToggleMessage = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0.0f;
            this.WakelockPlusApiCompanioncodec2 = 1;
            this.ICustomTabsService_Parcel = -1.0f;
            this.MediaBrowserCompatCustomActionCallback = -1.0f;
            this.IEngagementSignalsCallback = 0;
            this.AudioAttributesImplBaseParcelizer = 0;
            this.ITrustedWebActivityCallbackDefault = 0;
            this.ITrustedWebActivityCallback = 0;
            this.ITrustedWebActivityService = 0;
            this.ITrustedWebActivityCallbackStubProxy = 0;
            this.IPostMessageService_Parcel = 0;
            this.IPostMessageServiceStubProxy = 0;
            this.ITrustedWebActivityServiceDefault = 1.0f;
            this.ITrustedWebActivityCallback_Parcel = 1.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
            this.ArtificialStackFrames = -1;
            this.ITrustedWebActivityServiceStub = -1;
            this.WakelockPlusApi = false;
            this.Messages_gKt = false;
            this.WakelockPlusApiCompanion = null;
            this.ICustomTabsServiceStubProxy = true;
            this.MediaBrowserCompatCallbackHandler = true;
            this.ITrustedWebActivityCallbackStub = false;
            this.IPostMessageServiceDefault = false;
            this.IEngagementSignalsCallback_Parcel = false;
            this.IEngagementSignalsCallbackStubProxy = false;
            this.IPostMessageService = false;
            this.RemoteActionCompatParcelizer = -1;
            this.read = -1;
            this.INotificationSideChannelStub = -1;
            this.AudioAttributesImplApi21Parcelizer = -1;
            this.ITrustedWebActivityService_Parcel = -1;
            this.INotificationSideChannelDefault = -1;
            this.INotificationSideChannelStubProxy = 0.5f;
            this.MediaBrowserCompatCustomActionResultReceiver = new ConstraintWidget();
            this.IEngagementSignalsCallbackDefault = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CoroutineDebuggingKt);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int i3 = Table.ColorUtilsCompanion.get(index);
                switch (i3) {
                    case 1:
                        this.ITrustedWebActivityServiceStub = typedArrayObtainStyledAttributes.getInt(index, this.ITrustedWebActivityServiceStub);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.ColorUtils);
                        this.ColorUtils = resourceId;
                        if (resourceId == -1) {
                            this.ColorUtils = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ToggleMessageCompanion);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.IsEnabledMessage) % 360.0f;
                        this.IsEnabledMessage = f;
                        if (f < 0.0f) {
                            this.IsEnabledMessage = (360.0f - f) % 360.0f;
                        }
                        break;
                    case 5:
                        this.ICustomTabsCallback_Parcel = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ICustomTabsCallback_Parcel);
                        break;
                    case 6:
                        this.ICustomTabsServiceDefault = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ICustomTabsServiceDefault);
                        break;
                    case 7:
                        this.ICustomTabsService = typedArrayObtainStyledAttributes.getFloat(index, this.ICustomTabsService);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.IEngagementSignalsCallbackStub);
                        this.IEngagementSignalsCallbackStub = resourceId2;
                        if (resourceId2 == -1) {
                            this.IEngagementSignalsCallbackStub = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.IPostMessageServiceStub);
                        this.IPostMessageServiceStub = resourceId3;
                        if (resourceId3 == -1) {
                            this.IPostMessageServiceStub = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.IconCompatParcelizer);
                        this.IconCompatParcelizer = resourceId4;
                        if (resourceId4 == -1) {
                            this.IconCompatParcelizer = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.AudioAttributesImplApi26Parcelizer);
                        this.AudioAttributesImplApi26Parcelizer = resourceId5;
                        if (resourceId5 == -1) {
                            this.AudioAttributesImplApi26Parcelizer = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.MediaBrowserCompatApi21Impl);
                        this.MediaBrowserCompatApi21Impl = resourceId6;
                        if (resourceId6 == -1) {
                            this.MediaBrowserCompatApi21Impl = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.MediaBrowserCompatConnectionCallback);
                        this.MediaBrowserCompatConnectionCallback = resourceId7;
                        if (resourceId7 == -1) {
                            this.MediaBrowserCompatConnectionCallback = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.FlutterError);
                        this.FlutterError = resourceId8;
                        if (resourceId8 == -1) {
                            this.FlutterError = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.ColorUtilsCompanion);
                        this.ColorUtilsCompanion = resourceId9;
                        if (resourceId9 == -1) {
                            this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.IsEnabledMessageCompanion);
                        this.IsEnabledMessageCompanion = resourceId10;
                        if (resourceId10 == -1) {
                            this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.AudioAttributesCompatParcelizer);
                        this.AudioAttributesCompatParcelizer = resourceId11;
                        if (resourceId11 == -1) {
                            this.AudioAttributesCompatParcelizer = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.write);
                        this.write = resourceId12;
                        if (resourceId12 == -1) {
                            this.write = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this._CREATION);
                        this._CREATION = resourceId13;
                        if (resourceId13 == -1) {
                            this._CREATION = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.WakelockPlusApiCodec);
                        this.WakelockPlusApiCodec = resourceId14;
                        if (resourceId14 == -1) {
                            this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.CoroutineDebuggingKt = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.CoroutineDebuggingKt);
                        break;
                    case 22:
                        this.ICustomTabsCallbackStub = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsCallbackStub);
                        break;
                    case 23:
                        this.ICustomTabsCallbackDefault = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsCallbackDefault);
                        break;
                    case 24:
                        this._BOUNDARY = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this._BOUNDARY);
                        break;
                    case 25:
                        this.ICustomTabsCallbackStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsCallbackStubProxy);
                        break;
                    case 26:
                        this.ICustomTabsCallback = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsCallback);
                        break;
                    case 27:
                        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getBoolean(index, this.WakelockPlusApi);
                        break;
                    case 28:
                        this.Messages_gKt = typedArrayObtainStyledAttributes.getBoolean(index, this.Messages_gKt);
                        break;
                    case 29:
                        this.ICustomTabsServiceStub = typedArrayObtainStyledAttributes.getFloat(index, this.ICustomTabsServiceStub);
                        break;
                    case 30:
                        this.MediaBrowserCompat = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompat);
                        break;
                    case 31:
                        this.ITrustedWebActivityCallbackDefault = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.ITrustedWebActivityCallback = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.ITrustedWebActivityService = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ITrustedWebActivityService);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.ITrustedWebActivityService) == -2) {
                                this.ITrustedWebActivityService = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.IPostMessageService_Parcel = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.IPostMessageService_Parcel);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.IPostMessageService_Parcel) == -2) {
                                this.IPostMessageService_Parcel = -2;
                            }
                        }
                        break;
                    case 35:
                        this.ITrustedWebActivityServiceDefault = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.ITrustedWebActivityServiceDefault));
                        this.ITrustedWebActivityCallbackDefault = 2;
                        break;
                    case 36:
                        try {
                            this.ITrustedWebActivityCallbackStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ITrustedWebActivityCallbackStubProxy);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.ITrustedWebActivityCallbackStubProxy) == -2) {
                                this.ITrustedWebActivityCallbackStubProxy = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.IPostMessageServiceStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.IPostMessageServiceStubProxy);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.IPostMessageServiceStubProxy) == -2) {
                                this.IPostMessageServiceStubProxy = -2;
                            }
                        }
                        break;
                    case 38:
                        this.ITrustedWebActivityCallback_Parcel = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.ITrustedWebActivityCallback_Parcel));
                        this.ITrustedWebActivityCallback = 2;
                        break;
                    default:
                        switch (i3) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.ToggleMessage = string;
                                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.NaN;
                                this.WakelockPlusApiCompanioncodec2 = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.ToggleMessage.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String strSubstring = this.ToggleMessage.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.WakelockPlusApiCompanioncodec2 = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.WakelockPlusApiCompanioncodec2 = 1;
                                        }
                                        i = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.ToggleMessage.indexOf(58);
                                    if (iIndexOf2 >= 0 && iIndexOf2 < length - 1) {
                                        String strSubstring2 = this.ToggleMessage.substring(i, iIndexOf2);
                                        String strSubstring3 = this.ToggleMessage.substring(iIndexOf2 + 1);
                                        if (strSubstring2.length() > 0 && strSubstring3.length() > 0) {
                                            try {
                                                float f2 = Float.parseFloat(strSubstring2);
                                                float f3 = Float.parseFloat(strSubstring3);
                                                if (f2 > 0.0f && f3 > 0.0f) {
                                                    if (this.WakelockPlusApiCompanioncodec2 == 1) {
                                                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Math.abs(f3 / f2);
                                                    } else {
                                                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Math.abs(f2 / f3);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    } else {
                                        String strSubstring4 = this.ToggleMessage.substring(i);
                                        if (strSubstring4.length() > 0) {
                                            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.parseFloat(strSubstring4);
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.ICustomTabsService_Parcel = typedArrayObtainStyledAttributes.getFloat(index, this.ICustomTabsService_Parcel);
                                break;
                            case 46:
                                this.MediaBrowserCompatCustomActionCallback = typedArrayObtainStyledAttributes.getFloat(index, this.MediaBrowserCompatCustomActionCallback);
                                break;
                            case 47:
                                this.IEngagementSignalsCallback = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.AudioAttributesImplBaseParcelizer = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                break;
                            case 50:
                                this.ArtificialStackFrames = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ArtificialStackFrames);
                                break;
                            case 51:
                                this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            ColorUtils();
        }

        public final void ColorUtils() {
            this.IPostMessageServiceDefault = false;
            this.ICustomTabsServiceStubProxy = true;
            this.MediaBrowserCompatCallbackHandler = true;
            if (this.width == -2 && this.WakelockPlusApi) {
                this.ICustomTabsServiceStubProxy = false;
                if (this.ITrustedWebActivityCallbackDefault == 0) {
                    this.ITrustedWebActivityCallbackDefault = 1;
                }
            }
            if (this.height == -2 && this.Messages_gKt) {
                this.MediaBrowserCompatCallbackHandler = false;
                if (this.ITrustedWebActivityCallback == 0) {
                    this.ITrustedWebActivityCallback = 1;
                }
            }
            if (this.width == 0 || this.width == -1) {
                this.ICustomTabsServiceStubProxy = false;
                if (this.width == 0 && this.ITrustedWebActivityCallbackDefault == 1) {
                    this.width = -2;
                    this.WakelockPlusApi = true;
                }
            }
            if (this.height == 0 || this.height == -1) {
                this.MediaBrowserCompatCallbackHandler = false;
                if (this.height == 0 && this.ITrustedWebActivityCallback == 1) {
                    this.height = -2;
                    this.Messages_gKt = true;
                }
            }
            if (this.ICustomTabsService == -1.0f && this.ICustomTabsCallback_Parcel == -1 && this.ICustomTabsServiceDefault == -1) {
                return;
            }
            this.IPostMessageServiceDefault = true;
            this.ICustomTabsServiceStubProxy = true;
            this.MediaBrowserCompatCallbackHandler = true;
            if (!(this.MediaBrowserCompatCustomActionResultReceiver instanceof androidx.constraintlayout.solver.widgets.Guideline)) {
                this.MediaBrowserCompatCustomActionResultReceiver = new androidx.constraintlayout.solver.widgets.Guideline();
            }
            ((androidx.constraintlayout.solver.widgets.Guideline) this.MediaBrowserCompatCustomActionResultReceiver).WakelockPlusApiCompanioncodec2(this.ITrustedWebActivityServiceStub);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.ICustomTabsCallback_Parcel = -1;
            this.ICustomTabsServiceDefault = -1;
            this.ICustomTabsService = -1.0f;
            this.IEngagementSignalsCallbackStub = -1;
            this.IPostMessageServiceStub = -1;
            this.IconCompatParcelizer = -1;
            this.AudioAttributesImplApi26Parcelizer = -1;
            this.MediaBrowserCompatApi21Impl = -1;
            this.MediaBrowserCompatConnectionCallback = -1;
            this.FlutterError = -1;
            this.ColorUtilsCompanion = -1;
            this.IsEnabledMessageCompanion = -1;
            this.ColorUtils = -1;
            this.ToggleMessageCompanion = 0;
            this.IsEnabledMessage = 0.0f;
            this.AudioAttributesCompatParcelizer = -1;
            this.write = -1;
            this._CREATION = -1;
            this.WakelockPlusApiCodec = -1;
            this.CoroutineDebuggingKt = -1;
            this.ICustomTabsCallbackStub = -1;
            this.ICustomTabsCallbackDefault = -1;
            this._BOUNDARY = -1;
            this.ICustomTabsCallbackStubProxy = -1;
            this.ICustomTabsCallback = -1;
            this.ICustomTabsServiceStub = 0.5f;
            this.MediaBrowserCompat = 0.5f;
            this.ToggleMessage = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0.0f;
            this.WakelockPlusApiCompanioncodec2 = 1;
            this.ICustomTabsService_Parcel = -1.0f;
            this.MediaBrowserCompatCustomActionCallback = -1.0f;
            this.IEngagementSignalsCallback = 0;
            this.AudioAttributesImplBaseParcelizer = 0;
            this.ITrustedWebActivityCallbackDefault = 0;
            this.ITrustedWebActivityCallback = 0;
            this.ITrustedWebActivityService = 0;
            this.ITrustedWebActivityCallbackStubProxy = 0;
            this.IPostMessageService_Parcel = 0;
            this.IPostMessageServiceStubProxy = 0;
            this.ITrustedWebActivityServiceDefault = 1.0f;
            this.ITrustedWebActivityCallback_Parcel = 1.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
            this.ArtificialStackFrames = -1;
            this.ITrustedWebActivityServiceStub = -1;
            this.WakelockPlusApi = false;
            this.Messages_gKt = false;
            this.WakelockPlusApiCompanion = null;
            this.ICustomTabsServiceStubProxy = true;
            this.MediaBrowserCompatCallbackHandler = true;
            this.ITrustedWebActivityCallbackStub = false;
            this.IPostMessageServiceDefault = false;
            this.IEngagementSignalsCallback_Parcel = false;
            this.IEngagementSignalsCallbackStubProxy = false;
            this.IPostMessageService = false;
            this.RemoteActionCompatParcelizer = -1;
            this.read = -1;
            this.INotificationSideChannelStub = -1;
            this.AudioAttributesImplApi21Parcelizer = -1;
            this.ITrustedWebActivityService_Parcel = -1;
            this.INotificationSideChannelDefault = -1;
            this.INotificationSideChannelStubProxy = 0.5f;
            this.MediaBrowserCompatCustomActionResultReceiver = new ConstraintWidget();
            this.IEngagementSignalsCallbackDefault = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ICustomTabsCallback_Parcel = -1;
            this.ICustomTabsServiceDefault = -1;
            this.ICustomTabsService = -1.0f;
            this.IEngagementSignalsCallbackStub = -1;
            this.IPostMessageServiceStub = -1;
            this.IconCompatParcelizer = -1;
            this.AudioAttributesImplApi26Parcelizer = -1;
            this.MediaBrowserCompatApi21Impl = -1;
            this.MediaBrowserCompatConnectionCallback = -1;
            this.FlutterError = -1;
            this.ColorUtilsCompanion = -1;
            this.IsEnabledMessageCompanion = -1;
            this.ColorUtils = -1;
            this.ToggleMessageCompanion = 0;
            this.IsEnabledMessage = 0.0f;
            this.AudioAttributesCompatParcelizer = -1;
            this.write = -1;
            this._CREATION = -1;
            this.WakelockPlusApiCodec = -1;
            this.CoroutineDebuggingKt = -1;
            this.ICustomTabsCallbackStub = -1;
            this.ICustomTabsCallbackDefault = -1;
            this._BOUNDARY = -1;
            this.ICustomTabsCallbackStubProxy = -1;
            this.ICustomTabsCallback = -1;
            this.ICustomTabsServiceStub = 0.5f;
            this.MediaBrowserCompat = 0.5f;
            this.ToggleMessage = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0.0f;
            this.WakelockPlusApiCompanioncodec2 = 1;
            this.ICustomTabsService_Parcel = -1.0f;
            this.MediaBrowserCompatCustomActionCallback = -1.0f;
            this.IEngagementSignalsCallback = 0;
            this.AudioAttributesImplBaseParcelizer = 0;
            this.ITrustedWebActivityCallbackDefault = 0;
            this.ITrustedWebActivityCallback = 0;
            this.ITrustedWebActivityService = 0;
            this.ITrustedWebActivityCallbackStubProxy = 0;
            this.IPostMessageService_Parcel = 0;
            this.IPostMessageServiceStubProxy = 0;
            this.ITrustedWebActivityServiceDefault = 1.0f;
            this.ITrustedWebActivityCallback_Parcel = 1.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
            this.ArtificialStackFrames = -1;
            this.ITrustedWebActivityServiceStub = -1;
            this.WakelockPlusApi = false;
            this.Messages_gKt = false;
            this.WakelockPlusApiCompanion = null;
            this.ICustomTabsServiceStubProxy = true;
            this.MediaBrowserCompatCallbackHandler = true;
            this.ITrustedWebActivityCallbackStub = false;
            this.IPostMessageServiceDefault = false;
            this.IEngagementSignalsCallback_Parcel = false;
            this.IEngagementSignalsCallbackStubProxy = false;
            this.IPostMessageService = false;
            this.RemoteActionCompatParcelizer = -1;
            this.read = -1;
            this.INotificationSideChannelStub = -1;
            this.AudioAttributesImplApi21Parcelizer = -1;
            this.ITrustedWebActivityService_Parcel = -1;
            this.INotificationSideChannelDefault = -1;
            this.INotificationSideChannelStubProxy = 0.5f;
            this.MediaBrowserCompatCustomActionResultReceiver = new ConstraintWidget();
            this.IEngagementSignalsCallbackDefault = false;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r10) {
            /*
                Method dump skipped, instruction units count: 250
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    private void init(AttributeSet attributeSet, int i, int i2) {
        this.mLayoutWidget.ICustomTabsCallbackStubProxy = this;
        this.mLayoutWidget.IsEnabledMessageCompanion(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CoroutineDebuggingKt, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.ICustomTabsCallbackStub) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == R.styleable.ICustomTabsService) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == R.styleable.ICustomTabsCallbackStubProxy) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == R.styleable.ICustomTabsCallback_Parcel) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == R.styleable.MediaDescriptionCompatApi21Impl) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == R.styleable.AudioAttributesCompatParcelizer) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == R.styleable.ITrustedWebActivityCallbackDefault) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.mConstraintSet = constraintSet;
                        constraintSet.ColorUtils(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.ArtificialStackFrames(this.mOptimizationLevel);
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.MediaBrowserCompatSubscription;
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.mConstraintsChangedListener = constraintsChangedListener;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.ColorUtilsCompanion = constraintsChangedListener;
        }
    }

    public void setConstraintSet(ConstraintSet constraintSet) {
        this.mConstraintSet = constraintSet;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }
}
