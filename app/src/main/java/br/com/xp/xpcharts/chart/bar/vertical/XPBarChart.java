package br.com.xp.xpcharts.chart.bar.vertical;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.bar.vertical.BarChartGestureDetector;
import com.appsamurai.storyly.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class XPBarChart extends View implements BarChartGestureDetector.ScrubListener {
    private static int INotificationSideChannelDefault = 1;
    private static int ITrustedWebActivityServiceStub;
    private Paint ArtificialStackFrames;
    private int ColorUtils;
    private float ColorUtilsCompanion;
    private float CoroutineDebuggingKt;
    private BarChartAdapter FlutterError;
    private float ICustomTabsCallback;
    private RectF ICustomTabsCallbackDefault;
    private final Path ICustomTabsCallbackStub;
    private Paint ICustomTabsCallbackStubProxy;
    private BarChartGestureDetector ICustomTabsCallback_Parcel;
    private boolean ICustomTabsService;
    private int ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private float ICustomTabsServiceStubProxy;
    private final Paint ICustomTabsService_Parcel;
    private float IEngagementSignalsCallback;
    private float IEngagementSignalsCallbackDefault;
    private OnScrubEndListener IEngagementSignalsCallbackStub;
    private ScaleHelper IEngagementSignalsCallbackStubProxy;
    private OnScrubListener IEngagementSignalsCallback_Parcel;
    private boolean IPostMessageService;
    private final Path IPostMessageServiceDefault;
    private boolean IPostMessageServiceStub;
    private boolean IPostMessageServiceStubProxy;
    private boolean IPostMessageService_Parcel;
    private boolean ITrustedWebActivityCallback;
    private OnScrubStartListener ITrustedWebActivityCallbackDefault;
    private boolean ITrustedWebActivityCallbackStub;
    private Paint ITrustedWebActivityCallbackStubProxy;
    private List<Float> ITrustedWebActivityCallback_Parcel;
    private List<Float> ITrustedWebActivityService;
    private Paint ITrustedWebActivityServiceDefault;
    public boolean IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private int Messages_gKt;
    private Paint ToggleMessage;
    private int ToggleMessageCompanion;
    private final Path WakelockPlusApi;
    private float WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final Path WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Path WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private final RectF _BOUNDARY;
    private final DataSetObserver _CREATION;

    public interface OnScrubEndListener {
    }

    public interface OnScrubListener {
    }

    public interface OnScrubStartListener {
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i3);
        int i9 = ~i3;
        int i10 = i8 | (~(i9 | i));
        int i11 = (~(i3 | i)) | (~((~i) | i7 | i9));
        int i12 = i7 | i | i9;
        int i13 = i + i5 + i4 + (1362283521 * i6) + ((-853422242) * i2);
        int i14 = i13 * i13;
        int i15 = ((1713903284 * i) - 1228931072) + ((-782767794) * i5) + (i10 * 1248335539) + (1248335539 * i11) + ((-1248335539) * i12) + (i4 * 465567744) + (465567744 * i6) + (1887436800 * i2) + ((-1154482176) * i14);
        int i16 = ((i * 722868660) - 41817558) + (i5 * 722869710) + (i10 * (-525)) + (i11 * (-525)) + (i12 * 525) + (i4 * 722869185) + (i6 * 1172694977) + (i2 * (-747618338)) + (i14 * 791674880);
        int i17 = i15 + (i16 * i16 * 751828992);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public XPBarChart(Context context) {
        super(context);
        this.IPostMessageServiceDefault = new Path();
        this.WakelockPlusApi = new Path();
        this.ICustomTabsCallbackStub = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Path();
        this.ITrustedWebActivityCallbackStubProxy = new Paint();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Path();
        this.IsEnabledMessageCompanion = -1;
        this.ToggleMessage = new Paint(1);
        this.ICustomTabsCallbackStubProxy = new Paint(1);
        this.ICustomTabsService_Parcel = new Paint(1);
        this.ITrustedWebActivityServiceDefault = new Paint(1);
        this.ArtificialStackFrames = new Paint(1);
        this._BOUNDARY = new RectF();
        this.ICustomTabsCallback = getResources().getDimension(R.dimen.CoroutineDebuggingKt);
        this.ICustomTabsCallbackDefault = new RectF();
        this.IsEnabledMessage = true;
        this.IPostMessageServiceStubProxy = false;
        this.ITrustedWebActivityCallbackStub = false;
        this.IPostMessageServiceStub = false;
        this.IPostMessageService_Parcel = true;
        this.ICustomTabsService = true;
        this.ITrustedWebActivityCallback = true;
        this.IEngagementSignalsCallback = getResources().getDimension(R.dimen.CoroutineDebuggingKt);
        this.ColorUtilsCompanion = 0.0f;
        this.ICustomTabsServiceStubProxy = 0.0f;
        this.IEngagementSignalsCallbackDefault = 0.0f;
        this._CREATION = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public void onChanged() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                } else {
                    super.onChanged();
                    XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onInvalidated();
                    XPBarChart.IsEnabledMessage(XPBarChart.this);
                } else {
                    super.onInvalidated();
                    XPBarChart.IsEnabledMessage(XPBarChart.this);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        };
        FlutterError(context, null, R.attr.ColorUtilsCompanion, R.style.WakelockPlusApiCompanion);
    }

    public XPBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IPostMessageServiceDefault = new Path();
        this.WakelockPlusApi = new Path();
        this.ICustomTabsCallbackStub = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Path();
        this.ITrustedWebActivityCallbackStubProxy = new Paint();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Path();
        this.IsEnabledMessageCompanion = -1;
        this.ToggleMessage = new Paint(1);
        this.ICustomTabsCallbackStubProxy = new Paint(1);
        this.ICustomTabsService_Parcel = new Paint(1);
        this.ITrustedWebActivityServiceDefault = new Paint(1);
        this.ArtificialStackFrames = new Paint(1);
        this._BOUNDARY = new RectF();
        this.ICustomTabsCallback = getResources().getDimension(R.dimen.CoroutineDebuggingKt);
        this.ICustomTabsCallbackDefault = new RectF();
        this.IsEnabledMessage = true;
        this.IPostMessageServiceStubProxy = false;
        this.ITrustedWebActivityCallbackStub = false;
        this.IPostMessageServiceStub = false;
        this.IPostMessageService_Parcel = true;
        this.ICustomTabsService = true;
        this.ITrustedWebActivityCallback = true;
        this.IEngagementSignalsCallback = getResources().getDimension(R.dimen.CoroutineDebuggingKt);
        this.ColorUtilsCompanion = 0.0f;
        this.ICustomTabsServiceStubProxy = 0.0f;
        this.IEngagementSignalsCallbackDefault = 0.0f;
        this._CREATION = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public void onChanged() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                } else {
                    super.onChanged();
                    XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onInvalidated();
                    XPBarChart.IsEnabledMessage(XPBarChart.this);
                } else {
                    super.onInvalidated();
                    XPBarChart.IsEnabledMessage(XPBarChart.this);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        };
        FlutterError(context, attributeSet, R.attr.ColorUtilsCompanion, R.style.WakelockPlusApiCompanion);
    }

    public XPBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.IPostMessageServiceDefault = new Path();
        this.WakelockPlusApi = new Path();
        this.ICustomTabsCallbackStub = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Path();
        this.ITrustedWebActivityCallbackStubProxy = new Paint();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Path();
        this.IsEnabledMessageCompanion = -1;
        this.ToggleMessage = new Paint(1);
        this.ICustomTabsCallbackStubProxy = new Paint(1);
        this.ICustomTabsService_Parcel = new Paint(1);
        this.ITrustedWebActivityServiceDefault = new Paint(1);
        this.ArtificialStackFrames = new Paint(1);
        this._BOUNDARY = new RectF();
        this.ICustomTabsCallback = getResources().getDimension(R.dimen.CoroutineDebuggingKt);
        this.ICustomTabsCallbackDefault = new RectF();
        this.IsEnabledMessage = true;
        this.IPostMessageServiceStubProxy = false;
        this.ITrustedWebActivityCallbackStub = false;
        this.IPostMessageServiceStub = false;
        this.IPostMessageService_Parcel = true;
        this.ICustomTabsService = true;
        this.ITrustedWebActivityCallback = true;
        this.IEngagementSignalsCallback = getResources().getDimension(R.dimen.CoroutineDebuggingKt);
        this.ColorUtilsCompanion = 0.0f;
        this.ICustomTabsServiceStubProxy = 0.0f;
        this.IEngagementSignalsCallbackDefault = 0.0f;
        this._CREATION = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public void onChanged() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    super.onChanged();
                    XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                } else {
                    super.onChanged();
                    XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    super.onInvalidated();
                    XPBarChart.IsEnabledMessage(XPBarChart.this);
                } else {
                    super.onInvalidated();
                    XPBarChart.IsEnabledMessage(XPBarChart.this);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        };
        FlutterError(context, attributeSet, i, R.style.WakelockPlusApiCompanion);
    }

    private void FlutterError(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.onPictureInPictureModeChanged, i, i2);
        this.ICustomTabsServiceStub = typedArrayObtainStyledAttributes.getColor(R.styleable.peekAvailableContext, Color.parseColor("#ffc709"));
        this.CoroutineDebuggingKt = typedArrayObtainStyledAttributes.getDimension(R.styleable.onSaveInstanceState, 0.0f);
        this.IEngagementSignalsCallback = typedArrayObtainStyledAttributes.getDimension(R.styleable.registerForActivityResult, getResources().getDimension(R.dimen.CoroutineDebuggingKt));
        this.WakelockPlusApiCompanioncodec2 = typedArrayObtainStyledAttributes.getColor(R.styleable.onRetainNonConfigurationInstance, Color.parseColor("#18191A"));
        this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnMultiWindowModeChangedListener, this.ICustomTabsServiceStub);
        this.ColorUtils = typedArrayObtainStyledAttributes.getColor(R.styleable.onTrimMemory, 0);
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnConfigurationChangedListener, this.ICustomTabsServiceStub);
        this.ICustomTabsServiceDefault = typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnPictureInPictureModeChangedListener, -1);
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnContextAvailableListener, 90);
        this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getDimension(R.styleable.registerForActivityResult, 0.0f);
        this.IPostMessageService = typedArrayObtainStyledAttributes.getBoolean(R.styleable.removeMenuProvider, true);
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getDimension(R.styleable.onUserLeaveHint, getResources().getDimension(R.dimen.FlutterError));
        this.ICustomTabsServiceStubProxy = typedArrayObtainStyledAttributes.getDimension(R.styleable.ComponentActivityExternalSyntheticLambda0, getResources().getDimension(R.dimen.IsEnabledMessage));
        this.IEngagementSignalsCallbackDefault = typedArrayObtainStyledAttributes.getDimension(R.styleable.removeOnTrimMemoryListener, getResources().getDimension(R.dimen.ColorUtils));
        this.IPostMessageServiceStubProxy = typedArrayObtainStyledAttributes.getBoolean(R.styleable.removeOnUserLeaveHintListener, false);
        this.ITrustedWebActivityCallbackStub = typedArrayObtainStyledAttributes.getBoolean(R.styleable.startIntentSenderForResult, false);
        this.IPostMessageServiceStub = typedArrayObtainStyledAttributes.getBoolean(R.styleable.onRetainCustomNonConfigurationInstance, false);
        this.IPostMessageService_Parcel = typedArrayObtainStyledAttributes.getBoolean(R.styleable.setContentView, true);
        this.ICustomTabsService = typedArrayObtainStyledAttributes.getBoolean(R.styleable.removeOnNewIntentListener, true);
        this.ITrustedWebActivityCallback = typedArrayObtainStyledAttributes.getBoolean(R.styleable.reportFullyDrawn, true);
        typedArrayObtainStyledAttributes.recycle();
        WakelockPlusApi();
        this.ITrustedWebActivityServiceDefault = new Paint(this.ToggleMessage);
        this.ICustomTabsCallbackStubProxy = new Paint(this.ToggleMessage);
        ColorUtils();
        WakelockPlusApiCompanion();
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        ColorUtils(-2055364518, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 2055364519, new Object[]{this}, j.ColorUtils());
        if (this.CoroutineDebuggingKt > 0.0f) {
            this.ToggleMessage.setPathEffect(new CornerPathEffect(this.CoroutineDebuggingKt));
            this.ITrustedWebActivityServiceDefault.setPathEffect(new CornerPathEffect(this.CoroutineDebuggingKt));
        }
        BarChartGestureDetector barChartGestureDetector = new BarChartGestureDetector(this, new Handler(), ViewConfiguration.get(context).getScaledTouchSlop());
        this.ICustomTabsCallback_Parcel = barChartGestureDetector;
        barChartGestureDetector.ColorUtilsCompanion(this.IPostMessageService);
        setOnTouchListener(this.ICustomTabsCallback_Parcel);
        this.ITrustedWebActivityCallback_Parcel = new ArrayList();
        this.ITrustedWebActivityService = new ArrayList();
        int i4 = INotificationSideChannelDefault + 65;
        ITrustedWebActivityServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 1;
        INotificationSideChannelDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage.setStyle(Paint.Style.STROKE);
        this.ToggleMessage.setColor(this.ICustomTabsServiceStub);
        this.ToggleMessage.setStrokeWidth(this.IEngagementSignalsCallback);
        int i4 = INotificationSideChannelDefault + 45;
        ITrustedWebActivityServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
    }

    private void ColorUtils() {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 55;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallbackStubProxy.setColor(this.ToggleMessageCompanion);
        if (this.ICustomTabsService) {
            int i4 = ITrustedWebActivityServiceStub + 125;
            INotificationSideChannelDefault = i4 % 128;
            if (i4 % 2 == 0) {
                this.ICustomTabsCallbackStubProxy.setStyle(Paint.Style.FILL);
                throw null;
            }
            this.ICustomTabsCallbackStubProxy.setStyle(Paint.Style.FILL);
        } else {
            this.ICustomTabsCallbackStubProxy.setStrokeWidth(getResources().getDimension(R.dimen.WakelockPlusApi));
        }
        if (!this.IPostMessageServiceStub || this.CoroutineDebuggingKt <= 0.0f) {
            return;
        }
        this.ICustomTabsCallbackStubProxy.setPathEffect(new CornerPathEffect(this.CoroutineDebuggingKt));
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPBarChart xPBarChart = (XPBarChart) objArr[0];
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 19;
        ITrustedWebActivityServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            xPBarChart.ICustomTabsService_Parcel.setColor(xPBarChart.ColorUtils);
            throw null;
        }
        xPBarChart.ICustomTabsService_Parcel.setColor(xPBarChart.ColorUtils);
        int i3 = ITrustedWebActivityServiceStub + 107;
        INotificationSideChannelDefault = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 47;
        INotificationSideChannelDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.ITrustedWebActivityServiceDefault.setColor(this.Messages_gKt);
            this.ITrustedWebActivityServiceDefault.setAlpha(this.WakelockPlusApiCompanion);
            int i3 = 30 / 0;
            if (!this.IPostMessageServiceStubProxy) {
                return;
            }
        } else {
            this.ITrustedWebActivityServiceDefault.setColor(this.Messages_gKt);
            this.ITrustedWebActivityServiceDefault.setAlpha(this.WakelockPlusApiCompanion);
            if (!this.IPostMessageServiceStubProxy) {
                return;
            }
        }
        this.ITrustedWebActivityServiceDefault.setStrokeWidth(this.IEngagementSignalsCallback);
        int i4 = ITrustedWebActivityServiceStub + 35;
        INotificationSideChannelDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 33;
        INotificationSideChannelDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ArtificialStackFrames.setStyle(Paint.Style.STROKE);
            this.ArtificialStackFrames.setColor(this.WakelockPlusApiCompanioncodec2);
            this.ArtificialStackFrames.setStrokeWidth(this.WakelockPlusApiCodec);
            obj.hashCode();
            throw null;
        }
        this.ArtificialStackFrames.setStyle(Paint.Style.STROKE);
        this.ArtificialStackFrames.setColor(this.WakelockPlusApiCompanioncodec2);
        this.ArtificialStackFrames.setStrokeWidth(this.WakelockPlusApiCodec);
        int i3 = ITrustedWebActivityServiceStub + 115;
        INotificationSideChannelDefault = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 11;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.ITrustedWebActivityCallbackStubProxy.setAntiAlias(true);
        this.ITrustedWebActivityCallbackStubProxy.setColor(this.ICustomTabsServiceDefault);
        this.ITrustedWebActivityCallbackStubProxy.setAlpha(90);
        this.ITrustedWebActivityCallbackStubProxy.setStyle(Paint.Style.FILL);
        this.ITrustedWebActivityCallbackStubProxy.setTextSize(getResources().getDimension(R.dimen.ICustomTabsCallbackStubProxy));
        int i4 = ITrustedWebActivityServiceStub + 65;
        INotificationSideChannelDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5 = 2 % 2;
        int i6 = ITrustedWebActivityServiceStub + 89;
        INotificationSideChannelDefault = i6 % 128;
        int i7 = i6 % 2;
        super.onSizeChanged(i, i2, i3, i4);
        ToggleMessage();
        ColorUtils(-1069398384, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1069398387, new Object[]{this}, j.ColorUtils());
        int i8 = INotificationSideChannelDefault + 99;
        ITrustedWebActivityServiceStub = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 11 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPBarChart xPBarChart = (XPBarChart) objArr[0];
        int i = 2 % 2;
        Object obj = null;
        if (xPBarChart.FlutterError != null && xPBarChart.getWidth() != 0) {
            int i2 = ITrustedWebActivityServiceStub + 119;
            INotificationSideChannelDefault = i2 % 128;
            int i3 = i2 % 2;
            if (xPBarChart.getHeight() != 0) {
                xPBarChart.IsEnabledMessage();
                int iIsEnabledMessageCompanion = xPBarChart.FlutterError.IsEnabledMessageCompanion();
                if (iIsEnabledMessageCompanion < 2) {
                    int i4 = ITrustedWebActivityServiceStub + 67;
                    INotificationSideChannelDefault = i4 % 128;
                    int i5 = i4 % 2;
                    xPBarChart.FlutterError();
                    return null;
                }
                xPBarChart.IEngagementSignalsCallbackStubProxy = xPBarChart.new ScaleHelper(xPBarChart.FlutterError, xPBarChart._BOUNDARY, xPBarChart.ITrustedWebActivityCallbackStubProxy.measureText("M"), xPBarChart.getResources().getDimension(R.dimen.WakelockPlusApiCodec) * 2.0f, xPBarChart.IEngagementSignalsCallback, xPBarChart.ITrustedWebActivityCallback);
                xPBarChart.ITrustedWebActivityCallback_Parcel.clear();
                xPBarChart.ITrustedWebActivityService.clear();
                xPBarChart.WakelockPlusApi.reset();
                xPBarChart.ICustomTabsCallbackStub.reset();
                xPBarChart.WakelockPlusApiCompanionExternalSyntheticLambda0.reset();
                for (int i6 = 0; i6 < iIsEnabledMessageCompanion; i6++) {
                    int i7 = INotificationSideChannelDefault + 77;
                    ITrustedWebActivityServiceStub = i7 % 128;
                    int i8 = i7 % 2;
                    List<Float> list = xPBarChart.ITrustedWebActivityCallback_Parcel;
                    ScaleHelper scaleHelper = xPBarChart.IEngagementSignalsCallbackStubProxy;
                    BarChartAdapter barChartAdapter = xPBarChart.FlutterError;
                    list.add(Float.valueOf(scaleHelper.FlutterError(BarChartAdapter.IsEnabledMessageCompanion(i6))));
                    xPBarChart.ITrustedWebActivityService.add(Float.valueOf(xPBarChart.IEngagementSignalsCallbackStubProxy.ColorUtils(xPBarChart.FlutterError.ColorUtilsCompanion(i6))));
                    if (xPBarChart.FlutterError.FlutterError(i6)) {
                        int i9 = INotificationSideChannelDefault + 113;
                        ITrustedWebActivityServiceStub = i9 % 128;
                        if (i9 % 2 != 0) {
                            xPBarChart.WakelockPlusApi.addRect(xPBarChart.IEngagementSignalsCallbackStubProxy.ColorUtils(i6), Path.Direction.CW);
                            obj.hashCode();
                            throw null;
                        }
                        xPBarChart.WakelockPlusApi.addRect(xPBarChart.IEngagementSignalsCallbackStubProxy.ColorUtils(i6), Path.Direction.CW);
                    } else {
                        xPBarChart.ICustomTabsCallbackStub.addRect(xPBarChart.IEngagementSignalsCallbackStubProxy.ColorUtils(i6), Path.Direction.CW);
                    }
                }
                xPBarChart.WakelockPlusApiCompanionExternalSyntheticLambda1.reset();
                if (xPBarChart.FlutterError.IsEnabledMessage()) {
                    float fColorUtils = xPBarChart.IEngagementSignalsCallbackStubProxy.ColorUtils(xPBarChart.FlutterError.FlutterError());
                    xPBarChart.WakelockPlusApiCompanionExternalSyntheticLambda1.moveTo(0.0f, fColorUtils);
                    xPBarChart.WakelockPlusApiCompanionExternalSyntheticLambda1.lineTo(xPBarChart.getWidth(), fColorUtils);
                }
                xPBarChart.IPostMessageServiceDefault.reset();
                xPBarChart.IPostMessageServiceDefault.addPath(xPBarChart.WakelockPlusApi);
                xPBarChart.invalidate();
            }
        }
        return null;
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        float fMax = 0.0f;
        int i2 = 0;
        float fMin = 0.0f;
        while (i2 < this.FlutterError.IsEnabledMessageCompanion()) {
            int i3 = INotificationSideChannelDefault + 87;
            ITrustedWebActivityServiceStub = i3 % 128;
            if (i3 % 2 != 0) {
                fMax = Math.max(this.FlutterError.IsEnabledMessage(i2).ColorUtils(), fMax);
                fMin = Math.min(this.FlutterError.IsEnabledMessage(i2).ColorUtils(), fMin);
                i2 += 24;
            } else {
                fMax = Math.max(this.FlutterError.IsEnabledMessage(i2).ColorUtils(), fMax);
                fMin = Math.min(this.FlutterError.IsEnabledMessage(i2).ColorUtils(), fMin);
                i2++;
            }
            int i4 = ITrustedWebActivityServiceStub + 69;
            INotificationSideChannelDefault = i4 % 128;
            int i5 = i4 % 2;
        }
        ColorUtils(Math.abs(fMax + Math.abs(fMin)));
    }

    private void ColorUtils(float f) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 55;
        INotificationSideChannelDefault = i2 % 128;
        for (int i3 = i2 % 2 == 0 ? 1 : 0; i3 < this.FlutterError.IsEnabledMessageCompanion(); i3++) {
            if (this.FlutterError.IsEnabledMessage(i3).ColorUtils() > 0.0f) {
                int i4 = ITrustedWebActivityServiceStub + 19;
                INotificationSideChannelDefault = i4 % 128;
                if (i4 % 2 == 0) {
                    ColorUtils(i3, Float.valueOf(f)).floatValue();
                    throw null;
                }
                float fFloatValue = ColorUtils(i3, Float.valueOf(f)).floatValue();
                float f2 = this.ICustomTabsServiceStubProxy;
                if (fFloatValue < f2) {
                    fFloatValue = f2;
                }
                IsEnabledMessageCompanion(i3, Float.valueOf(fFloatValue));
            } else if (this.FlutterError.IsEnabledMessage(i3).ColorUtils() < 0.0f) {
                float fFloatValue2 = ColorUtils(i3, Float.valueOf(f)).floatValue();
                float f3 = -this.ICustomTabsServiceStubProxy;
                if (fFloatValue2 > f3) {
                    fFloatValue2 = f3;
                }
                IsEnabledMessageCompanion(i3, Float.valueOf(fFloatValue2));
            } else {
                IsEnabledMessageCompanion(i3, Float.valueOf(this.IEngagementSignalsCallbackDefault));
            }
        }
    }

    private void IsEnabledMessageCompanion(int i, Float f) {
        int i2 = 2 % 2;
        int i3 = INotificationSideChannelDefault + 111;
        ITrustedWebActivityServiceStub = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError.IsEnabledMessage(i).IsEnabledMessageCompanion(f.floatValue());
        int i5 = INotificationSideChannelDefault + 115;
        ITrustedWebActivityServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
    }

    private Float ColorUtils(int i, Float f) {
        int i2 = 2 % 2;
        int i3 = INotificationSideChannelDefault + 25;
        ITrustedWebActivityServiceStub = i3 % 128;
        int i4 = i3 % 2;
        Float fValueOf = Float.valueOf((this.FlutterError.IsEnabledMessage(i).ColorUtils() / f.floatValue()) * 100.0f);
        int i5 = ITrustedWebActivityServiceStub + 29;
        INotificationSideChannelDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return fValueOf;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = 2 % 2;
        int i6 = ITrustedWebActivityServiceStub + 25;
        INotificationSideChannelDefault = i6 % 128;
        if (i6 % 2 != 0) {
            super.setPadding(i, i2, i3, i4);
            ToggleMessage();
            ColorUtils(-1069398384, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1069398387, new Object[]{this}, j.ColorUtils());
            return;
        }
        super.setPadding(i, i2, i3, i4);
        ToggleMessage();
        ColorUtils(-1069398384, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1069398387, new Object[]{this}, j.ColorUtils());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i = 2 % 2;
        super.onDraw(canvas);
        if (this.ICustomTabsCallback < 1.0f) {
            canvas.drawPath(this.IPostMessageServiceDefault, this.ITrustedWebActivityServiceDefault);
            canvas.drawPath(this.ICustomTabsCallbackStub, this.ICustomTabsCallbackStubProxy);
            canvas.save();
            canvas.clipRect(this.ICustomTabsCallbackDefault);
            this.ToggleMessage.setStrokeWidth(this.IEngagementSignalsCallback * (this.IPostMessageService_Parcel ? 2.0f : 1.0f));
        } else {
            this.ToggleMessage.setStrokeWidth(this.IEngagementSignalsCallback);
        }
        canvas.drawPath(this.IPostMessageServiceDefault, this.ToggleMessage);
        canvas.drawPath(this.ICustomTabsCallbackStub, this.ICustomTabsCallbackStubProxy);
        if (this.ICustomTabsCallback < 1.0f) {
            int i2 = ITrustedWebActivityServiceStub + 5;
            INotificationSideChannelDefault = i2 % 128;
            int i3 = i2 % 2;
            canvas.restore();
        }
        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ArtificialStackFrames);
        if (this.FlutterError != null) {
            for (int i4 = 0; i4 < this.FlutterError.IsEnabledMessageCompanion(); i4++) {
                int i5 = ITrustedWebActivityServiceStub + 61;
                INotificationSideChannelDefault = i5 % 128;
                int i6 = i5 % 2;
                float fFlutterError = this.IEngagementSignalsCallbackStubProxy.FlutterError(BarChartAdapter.IsEnabledMessageCompanion(i4));
                float fMeasureText = this.ITrustedWebActivityCallbackStubProxy.measureText(this.FlutterError.ColorUtils(i4)) / 2.0f;
                if (this.FlutterError.FlutterError(i4)) {
                    int i7 = this.IsEnabledMessageCompanion;
                    if (i7 == -1) {
                        this.ITrustedWebActivityCallbackStubProxy.setAlpha(255);
                    } else if (i4 == i7) {
                        int i8 = ITrustedWebActivityServiceStub + 121;
                        INotificationSideChannelDefault = i8 % 128;
                        int i9 = i8 % 2;
                        this.ITrustedWebActivityCallbackStubProxy.setAlpha(255);
                    } else {
                        this.ITrustedWebActivityCallbackStubProxy.setAlpha(102);
                    }
                } else {
                    this.ITrustedWebActivityCallbackStubProxy.setAlpha(51);
                }
                canvas.drawText(this.FlutterError.ColorUtils(i4), fFlutterError - fMeasureText, this.IEngagementSignalsCallbackStubProxy.ColorUtils(this.FlutterError.FlutterError()) + (this.ITrustedWebActivityCallbackStubProxy.measureText("A") / 2.0f), this.ITrustedWebActivityCallbackStubProxy);
                FlutterError(canvas, i4, this.FlutterError);
            }
        }
    }

    private void FlutterError(Canvas canvas, int i, BarChartAdapter barChartAdapter) {
        float f;
        int i2 = 2 % 2;
        int i3 = INotificationSideChannelDefault + 15;
        ITrustedWebActivityServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this.ITrustedWebActivityCallbackStub && barChartAdapter.IsEnabledMessage(i).ColorUtilsCompanion()) {
            if (barChartAdapter.IsEnabledMessage(i).ColorUtils() < 0.0f) {
                int i4 = INotificationSideChannelDefault + 117;
                ITrustedWebActivityServiceStub = i4 % 128;
                int i5 = i4 % 2;
                f = -this.ColorUtilsCompanion;
            } else {
                f = this.ColorUtilsCompanion;
            }
            float fIsEnabledMessageCompanion = this.IEngagementSignalsCallbackStubProxy.IsEnabledMessageCompanion(i);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.addCircle(this.IEngagementSignalsCallbackStubProxy.FlutterError(BarChartAdapter.IsEnabledMessageCompanion(i)), fIsEnabledMessageCompanion + f, this.ColorUtilsCompanion, Path.Direction.CW);
            canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ICustomTabsService_Parcel);
        }
        int i6 = INotificationSideChannelDefault + 15;
        ITrustedWebActivityServiceStub = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 37 / 0;
        }
    }

    public void setClipAmount(float f) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 97;
        INotificationSideChannelDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallback = Math.max(0.0f, Math.min(1.0f, f));
        this.ICustomTabsCallbackDefault.right = (this._BOUNDARY.right * this.ICustomTabsCallback) + (this.IEngagementSignalsCallback * 2.0f);
        this.ICustomTabsCallbackDefault.left = (this._BOUNDARY.right * this.ICustomTabsCallback) - (this.IEngagementSignalsCallback * 2.0f);
        invalidate();
        int i4 = INotificationSideChannelDefault + 91;
        ITrustedWebActivityServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = ITrustedWebActivityServiceStub + 79;
        INotificationSideChannelDefault = i3 % 128;
        if (i3 % 2 != 0) {
            this.ICustomTabsServiceStub = i;
            WakelockPlusApi();
            invalidate();
        } else {
            this.ICustomTabsServiceStub = i;
            WakelockPlusApi();
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public void setCornerRadius(float f) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 75;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.CoroutineDebuggingKt = f;
        if (f != 0.0f) {
            this.ToggleMessage.setPathEffect(new CornerPathEffect(f));
        } else {
            this.ToggleMessage.setPathEffect(null);
        }
        invalidate();
        int i4 = ITrustedWebActivityServiceStub + 7;
        INotificationSideChannelDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setBarLinePaint(Paint paint) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 117;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage = paint;
        invalidate();
        int i4 = ITrustedWebActivityServiceStub + 99;
        INotificationSideChannelDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = ITrustedWebActivityServiceStub + 63;
        INotificationSideChannelDefault = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanioncodec2 = i;
        ColorUtilsCompanion();
        invalidate();
        int i5 = ITrustedWebActivityServiceStub + 39;
        INotificationSideChannelDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void setBaseLineWidth(float f) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 71;
        ITrustedWebActivityServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCodec = f;
            ColorUtilsCompanion();
            invalidate();
        } else {
            this.WakelockPlusApiCodec = f;
            ColorUtilsCompanion();
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public void setBaseLinePaint(Paint paint) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 83;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.ArtificialStackFrames = paint;
        invalidate();
        int i4 = ITrustedWebActivityServiceStub + 29;
        INotificationSideChannelDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 43;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.IPostMessageService = z;
        this.ICustomTabsCallback_Parcel.ColorUtilsCompanion(z);
        invalidate();
        int i4 = INotificationSideChannelDefault + 109;
        ITrustedWebActivityServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setLineWidth(float f) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 123;
        ITrustedWebActivityServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            this.IEngagementSignalsCallback = f;
            WakelockPlusApi();
            ColorUtils();
            invalidate();
            return;
        }
        this.IEngagementSignalsCallback = f;
        WakelockPlusApi();
        ColorUtils();
        invalidate();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void setShowBarDecorator(boolean z) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 121;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.ITrustedWebActivityCallbackStub = z;
        invalidate();
        int i4 = INotificationSideChannelDefault + 119;
        ITrustedWebActivityServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setFillUnfocusedBar(boolean z) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 57;
        INotificationSideChannelDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.IPostMessageServiceStubProxy = z;
            WakelockPlusApiCompanion();
            invalidate();
            int i3 = 95 / 0;
        } else {
            this.IPostMessageServiceStubProxy = z;
            WakelockPlusApiCompanion();
            invalidate();
        }
        int i4 = INotificationSideChannelDefault + 97;
        ITrustedWebActivityServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setDrawCornerRadiusToDisabledBar(boolean z) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 73;
        INotificationSideChannelDefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.IPostMessageServiceStub = z;
            ColorUtils();
            invalidate();
        } else {
            this.IPostMessageServiceStub = z;
            ColorUtils();
            invalidate();
            int i3 = 54 / 0;
        }
    }

    public void setFillDisabledBar(boolean z) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 3;
        INotificationSideChannelDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsService = z;
        ColorUtils();
        invalidate();
        int i4 = ITrustedWebActivityServiceStub + 25;
        INotificationSideChannelDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
    }

    public void setBarUnfocusedColor(int i) {
        int i2 = 2 % 2;
        int i3 = ITrustedWebActivityServiceStub + 89;
        INotificationSideChannelDefault = i3 % 128;
        if (i3 % 2 != 0) {
            this.Messages_gKt = i;
            WakelockPlusApiCompanion();
            invalidate();
        } else {
            this.Messages_gKt = i;
            WakelockPlusApiCompanion();
            invalidate();
            throw null;
        }
    }

    public void setLabelTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ITrustedWebActivityServiceStub + 115;
        INotificationSideChannelDefault = i3 % 128;
        int i4 = i3 % 2;
        this.ICustomTabsServiceDefault = i;
        IsEnabledMessageCompanion();
        invalidate();
        int i5 = ITrustedWebActivityServiceStub + 77;
        INotificationSideChannelDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
    }

    public void setBarDisabledColor(int i) {
        int i2 = 2 % 2;
        int i3 = ITrustedWebActivityServiceStub + 43;
        INotificationSideChannelDefault = i3 % 128;
        int i4 = i3 % 2;
        this.ToggleMessageCompanion = i;
        ColorUtils();
        invalidate();
        int i5 = ITrustedWebActivityServiceStub + 115;
        INotificationSideChannelDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void setBarDecoratorColor(int i) {
        int i2 = 2 % 2;
        int i3 = ITrustedWebActivityServiceStub + 77;
        INotificationSideChannelDefault = i3 % 128;
        if (i3 % 2 != 0) {
            this.ColorUtils = i;
            ColorUtils(-2055364518, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 2055364519, new Object[]{this}, j.ColorUtils());
            invalidate();
            return;
        }
        this.ColorUtils = i;
        ColorUtils(-2055364518, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 2055364519, new Object[]{this}, j.ColorUtils());
        invalidate();
        int i4 = 2 / 0;
    }

    public void setAdapter(BarChartAdapter barChartAdapter) {
        int i = 2 % 2;
        BarChartAdapter barChartAdapter2 = this.FlutterError;
        Object obj = null;
        if (barChartAdapter2 != null) {
            int i2 = ITrustedWebActivityServiceStub + 15;
            INotificationSideChannelDefault = i2 % 128;
            if (i2 % 2 == 0) {
                barChartAdapter2.IsEnabledMessageCompanion(this._CREATION);
                obj.hashCode();
                throw null;
            }
            barChartAdapter2.IsEnabledMessageCompanion(this._CREATION);
        }
        this.FlutterError = barChartAdapter;
        if (barChartAdapter != null) {
            int i3 = ITrustedWebActivityServiceStub + 75;
            INotificationSideChannelDefault = i3 % 128;
            if (i3 % 2 == 0) {
                barChartAdapter.ColorUtils(this._CREATION);
                obj.hashCode();
                throw null;
            }
            barChartAdapter.ColorUtils(this._CREATION);
        }
        ColorUtils(-1069398384, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1069398387, new Object[]{this}, j.ColorUtils());
    }

    class ScaleHelper {
        private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        private static int WakelockPlusApiCompanioncodec2 = 1;
        private final boolean ArtificialStackFrames;
        final int ColorUtils;
        final float ColorUtilsCompanion;
        final float FlutterError;
        final BarChartAdapter IsEnabledMessageCompanion;
        final float Messages_gKt;
        final float ToggleMessage;
        final float ToggleMessageCompanion;
        final float WakelockPlusApi;
        private final float WakelockPlusApiCompanion;

        public ScaleHelper(BarChartAdapter barChartAdapter, RectF rectF, float f, float f2, float f3, boolean z) {
            float f4;
            float f5 = rectF.left;
            float f6 = rectF.top;
            this.WakelockPlusApiCompanion = f3;
            this.IsEnabledMessageCompanion = barChartAdapter;
            float f7 = f - f3;
            float fWidth = rectF.width() - f7;
            this.ColorUtilsCompanion = fWidth;
            float fHeight = rectF.height() - (f3 + f2);
            this.FlutterError = fHeight;
            this.ColorUtils = barChartAdapter.IsEnabledMessageCompanion();
            RectF rectFColorUtilsCompanion = barChartAdapter.ColorUtilsCompanion();
            float f8 = 0.0f;
            if (rectFColorUtilsCompanion.width() == 0.0f) {
                int i = WakelockPlusApiCompanioncodec2 + 87;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
                f4 = -1.0f;
            } else {
                f4 = 0.0f;
            }
            if (rectFColorUtilsCompanion.height() == 0.0f) {
                int i3 = 2 % 2;
                f8 = -1.0f;
            }
            rectFColorUtilsCompanion.inset(f4, f8);
            float f9 = rectFColorUtilsCompanion.left;
            float f10 = rectFColorUtilsCompanion.right;
            float f11 = rectFColorUtilsCompanion.top;
            float f12 = rectFColorUtilsCompanion.bottom;
            float f13 = fWidth / (f10 - f9);
            this.ToggleMessage = f13;
            this.Messages_gKt = (f5 - (f9 * f13)) + (f7 / 2.0f);
            float fFlutterError = fHeight / ((f12 - f11) + XPBarChart.FlutterError(XPBarChart.this));
            this.WakelockPlusApi = fFlutterError;
            this.ToggleMessageCompanion = (f11 * fFlutterError) + f6 + ((f2 - f3) / 2.0f);
            this.ArtificialStackFrames = z;
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        private float FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                FlutterError(BarChartAdapter.IsEnabledMessageCompanion(i));
                this.IsEnabledMessageCompanion.FlutterError(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            float fFlutterError = FlutterError(BarChartAdapter.IsEnabledMessageCompanion(i)) - ((!(this.IsEnabledMessageCompanion.FlutterError(i) ^ true) || this.ArtificialStackFrames) ? this.WakelockPlusApiCompanion / 2.0f : this.WakelockPlusApiCompanion);
            int i4 = WakelockPlusApiCompanioncodec2 + 79;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            return fFlutterError;
        }

        public final float IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            float fColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
            if (!this.IsEnabledMessageCompanion.FlutterError(i)) {
                fColorUtilsCompanion = this.ArtificialStackFrames ? this.IsEnabledMessageCompanion.ToggleMessage() : this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
            }
            if (fColorUtilsCompanion < 0.0f) {
                return ColorUtils(fColorUtilsCompanion) + XPBarChart.this.getResources().getDimension(R.dimen.WakelockPlusApiCodec);
            }
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            float fIsEnabledMessage = IsEnabledMessage(fColorUtilsCompanion);
            int i5 = WakelockPlusApiCompanioncodec2 + 59;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            return fIsEnabledMessage;
        }

        private float IsEnabledMessage(float f) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            float dimension = XPBarChart.this.getResources().getDimension(R.dimen.WakelockPlusApiCodec);
            if (ColorUtils(f) < dimension) {
                return dimension - ColorUtils(f);
            }
            float fColorUtils = ColorUtils(f) - dimension;
            int i4 = WakelockPlusApiCompanioncodec2 + 41;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                return fColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[PHI: r1
          0x004a: PHI (r1v6 float) = (r1v5 float), (r1v9 float), (r1v11 float) binds: [B:8:0x0031, B:10:0x0035, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[PHI: r1
          0x0033: PHI (r1v9 float) = (r1v5 float), (r1v11 float) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private float IsEnabledMessage(int r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0
                int r1 = r1 + 69
                int r2 = r1 % 128
                br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ScaleHelper.WakelockPlusApiCompanioncodec2 = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L23
                float r1 = br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter.IsEnabledMessageCompanion(r5)
                float r1 = r4.FlutterError(r1)
                br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r2 = r4.IsEnabledMessageCompanion
                boolean r5 = r2.FlutterError(r5)
                r2 = 33
                int r2 = r2 / 0
                if (r5 == 0) goto L33
                goto L4a
            L23:
                float r1 = br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter.IsEnabledMessageCompanion(r5)
                float r1 = r4.FlutterError(r1)
                br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r2 = r4.IsEnabledMessageCompanion
                boolean r5 = r2.FlutterError(r5)
                if (r5 != 0) goto L4a
            L33:
                boolean r5 = r4.ArtificialStackFrames
                if (r5 != 0) goto L4a
                int r5 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ScaleHelper.WakelockPlusApiCompanioncodec2
                int r5 = r5 + 1
                int r2 = r5 % 128
                br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
                int r5 = r5 % r0
                if (r5 != 0) goto L45
                float r5 = r4.WakelockPlusApiCompanion
                goto L58
            L45:
                r5 = 0
                r5.hashCode()
                throw r5
            L4a:
                float r5 = r4.WakelockPlusApiCompanion
                r2 = 1073741824(0x40000000, float:2.0)
                float r5 = r5 / r2
                int r2 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ScaleHelper.WakelockPlusApiCompanionExternalSyntheticLambda0
                int r2 = r2 + 65
                int r3 = r2 % 128
                br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ScaleHelper.WakelockPlusApiCompanioncodec2 = r3
                int r2 = r2 % r0
            L58:
                float r1 = r1 + r5
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ScaleHelper.IsEnabledMessage(int):float");
        }

        private float ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApiCompanioncodec2 + 1;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            float fColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
            if (!this.IsEnabledMessageCompanion.FlutterError(i)) {
                if (!this.ArtificialStackFrames) {
                    fColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
                } else {
                    int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
                    WakelockPlusApiCompanioncodec2 = i5 % 128;
                    if (i5 % 2 == 0) {
                        this.IsEnabledMessageCompanion.ToggleMessage();
                        throw null;
                    }
                    fColorUtilsCompanion = this.IsEnabledMessageCompanion.ToggleMessage();
                }
            }
            return fColorUtilsCompanion >= 0.0f ? ColorUtils(this.IsEnabledMessageCompanion.FlutterError()) - XPBarChart.this.getResources().getDimension(R.dimen.WakelockPlusApiCodec) : ColorUtils(this.IsEnabledMessageCompanion.FlutterError()) + XPBarChart.this.getResources().getDimension(R.dimen.WakelockPlusApiCodec);
        }

        public final RectF ColorUtils(int i) {
            int i2 = 2 % 2;
            RectF rectF = new RectF(FlutterError(i), IsEnabledMessageCompanion(i), IsEnabledMessage(i), ColorUtilsCompanion(i));
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 0 / 0;
            }
            return rectF;
        }

        public final float ColorUtils(float f) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            int i3 = i2 % 128;
            WakelockPlusApiCompanioncodec2 = i3;
            int i4 = i2 % 2;
            float f2 = (this.FlutterError - (f * this.WakelockPlusApi)) + this.ToggleMessageCompanion;
            int i5 = i3 + 39;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            return f2;
        }

        public final float FlutterError(float f) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            float f2 = f * this.ToggleMessage;
            return i3 == 0 ? f2 % this.Messages_gKt : f2 + this.Messages_gKt;
        }
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 89;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallbackStubProxy = null;
        this.IPostMessageServiceDefault.reset();
        this.WakelockPlusApi.reset();
        this.ICustomTabsCallbackStub.reset();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.reset();
        invalidate();
        int i4 = INotificationSideChannelDefault + 15;
        ITrustedWebActivityServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ToggleMessage() {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 97;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this._BOUNDARY.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        this.ICustomTabsCallbackDefault.set(this._BOUNDARY);
        setClipAmount(this.ICustomTabsCallback);
        int i4 = ITrustedWebActivityServiceStub + 121;
        INotificationSideChannelDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private static int FlutterError(List<Float> list, float f) {
        int i = 2 % 2;
        int iBinarySearch = Collections.binarySearch(list, Float.valueOf(f));
        if (iBinarySearch >= 0) {
            return iBinarySearch;
        }
        int i2 = (-1) - iBinarySearch;
        if (i2 == 0) {
            int i3 = ITrustedWebActivityServiceStub + 59;
            INotificationSideChannelDefault = i3 % 128;
            if (i3 % 2 != 0) {
                return i2;
            }
            throw null;
        }
        if (i2 == list.size()) {
            int i4 = INotificationSideChannelDefault + 99;
            ITrustedWebActivityServiceStub = i4 % 128;
            return i4 % 2 != 0 ? 119 - iBinarySearch : (-2) - iBinarySearch;
        }
        int i5 = (-2) - iBinarySearch;
        if (list.get(i2).floatValue() - f > f - list.get(i5).floatValue()) {
            i2 = i5;
        }
        int i6 = INotificationSideChannelDefault + 15;
        ITrustedWebActivityServiceStub = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 97 / 0;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035 A[PHI: r4 r6
      0x0035: PHI (r4v5 int) = (r4v4 int), (r4v7 int) binds: [B:8:0x0033, B:5:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r6v1 br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter) = 
      (r6v0 br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter)
      (r6v3 br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter)
     binds: [B:8:0x0033, B:5:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart r1 = (br.com.xp.xpcharts.chart.bar.vertical.XPBarChart) r1
            r2 = 1
            r8 = r8[r2]
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.INotificationSideChannelDefault
            int r4 = r4 + 55
            int r5 = r4 % 128
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ITrustedWebActivityServiceStub = r5
            int r4 = r4 % r3
            r5 = 0
            if (r4 == 0) goto L2b
            java.util.List<java.lang.Float> r4 = r1.ITrustedWebActivityCallback_Parcel
            int r4 = FlutterError(r4, r8)
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r6 = r1.FlutterError
            r7 = 42
            int r7 = r7 / r0
            if (r6 == 0) goto L88
            goto L35
        L2b:
            java.util.List<java.lang.Float> r0 = r1.ITrustedWebActivityCallback_Parcel
            int r4 = FlutterError(r0, r8)
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r6 = r1.FlutterError
            if (r6 == 0) goto L88
        L35:
            int r0 = r6.IsEnabledMessageCompanion()
            if (r0 == 0) goto L88
            int r0 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ITrustedWebActivityServiceStub
            int r0 = r0 + r2
            int r6 = r0 % 128
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.INotificationSideChannelDefault = r6
            int r0 = r0 % r3
            if (r0 == 0) goto L7f
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r0 = r1.FlutterError
            boolean r0 = r0.FlutterError(r4)
            if (r0 == 0) goto L88
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart$OnScrubListener r0 = r1.IEngagementSignalsCallback_Parcel
            if (r0 == 0) goto L5a
            android.view.ViewParent r0 = r1.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart$OnScrubListener r0 = r1.IEngagementSignalsCallback_Parcel
        L5a:
            boolean r0 = r1.IsEnabledMessage
            if (r0 == 0) goto L88
            int r0 = r1.IsEnabledMessageCompanion
            if (r0 == r4) goto L88
            r1.IsEnabledMessageCompanion = r4
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart$ScaleHelper r0 = r1.IEngagementSignalsCallbackStubProxy
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r2 = r1.FlutterError
            java.util.List<java.lang.Float> r2 = r1.ITrustedWebActivityCallback_Parcel
            int r8 = FlutterError(r2, r8)
            float r8 = br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter.IsEnabledMessageCompanion(r8)
            float r8 = r0.FlutterError(r8)
            android.graphics.RectF r0 = r1._BOUNDARY
            float r0 = r0.right
            float r8 = r8 / r0
            r1.setClipAmount(r8)
            goto L88
        L7f:
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r8 = r1.FlutterError
            r8.FlutterError(r4)
            r5.hashCode()
            throw r5
        L88:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r9) {
        /*
            r0 = 0
            r1 = r9[r0]
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart r1 = (br.com.xp.xpcharts.chart.bar.vertical.XPBarChart) r1
            r2 = 1
            r9 = r9[r2]
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ITrustedWebActivityServiceStub
            int r4 = r4 + 25
            int r5 = r4 % 128
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.INotificationSideChannelDefault = r5
            int r4 = r4 % r3
            java.util.List<java.lang.Float> r4 = r1.ITrustedWebActivityCallback_Parcel
            int r4 = FlutterError(r4, r9)
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r5 = r1.FlutterError
            r6 = 0
            if (r5 == 0) goto La4
            int r7 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.INotificationSideChannelDefault
            int r7 = r7 + 115
            int r8 = r7 % 128
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ITrustedWebActivityServiceStub = r8
            int r7 = r7 % r3
            if (r7 != 0) goto L9d
            int r5 = r5.IsEnabledMessageCompanion()
            if (r5 == 0) goto La4
            int r5 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.INotificationSideChannelDefault
            int r5 = r5 + 11
            int r7 = r5 % 128
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ITrustedWebActivityServiceStub = r7
            int r5 = r5 % r3
            if (r5 == 0) goto L4d
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r5 = r1.FlutterError
            boolean r5 = r5.FlutterError(r4)
            r7 = 78
            int r7 = r7 / r0
            if (r5 == r2) goto L55
            goto La4
        L4d:
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r0 = r1.FlutterError
            boolean r0 = r0.FlutterError(r4)
            if (r0 == 0) goto La4
        L55:
            int r0 = r1.IsEnabledMessageCompanion
            if (r0 == r4) goto L92
            r1.IsEnabledMessageCompanion = r4
            boolean r0 = r1.IsEnabledMessage
            if (r0 == 0) goto L79
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart$ScaleHelper r0 = r1.IEngagementSignalsCallbackStubProxy
            br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter r4 = r1.FlutterError
            java.util.List<java.lang.Float> r4 = r1.ITrustedWebActivityCallback_Parcel
            int r9 = FlutterError(r4, r9)
            float r9 = br.com.xp.xpcharts.chart.bar.vertical.BarChartAdapter.IsEnabledMessageCompanion(r9)
            float r9 = r0.FlutterError(r9)
            android.graphics.RectF r0 = r1._BOUNDARY
            float r0 = r0.right
            float r9 = r9 / r0
            r1.setClipAmount(r9)
        L79:
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart$OnScrubListener r9 = r1.IEngagementSignalsCallback_Parcel
            if (r9 == 0) goto La4
            int r9 = br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ITrustedWebActivityServiceStub
            int r9 = r9 + 123
            int r0 = r9 % 128
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.INotificationSideChannelDefault = r0
            int r9 = r9 % r3
            goto L8d
        L87:
            r9.requestDisallowInterceptTouchEvent(r2)
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart$OnScrubListener r9 = r1.IEngagementSignalsCallback_Parcel
            return r6
        L8d:
            android.view.ViewParent r9 = r1.getParent()
            goto L87
        L92:
            r9 = -1
            r1.IsEnabledMessageCompanion = r9
            r9 = 1065353216(0x3f800000, float:1.0)
            r1.setClipAmount(r9)
            br.com.xp.xpcharts.chart.bar.vertical.XPBarChart$OnScrubEndListener r9 = r1.IEngagementSignalsCallbackStub
            goto La4
        L9d:
            r5.IsEnabledMessageCompanion()
            r6.hashCode()
            throw r6
        La4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.bar.vertical.XPBarChart.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    public void setShouldScaleIncrease(boolean z) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub;
        int i3 = i2 + 43;
        INotificationSideChannelDefault = i3 % 128;
        int i4 = i3 % 2;
        this.IPostMessageService_Parcel = z;
        int i5 = i2 + 93;
        INotificationSideChannelDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public void setScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub;
        int i3 = i2 + 83;
        INotificationSideChannelDefault = i3 % 128;
        int i4 = i3 % 2;
        this.ITrustedWebActivityCallbackDefault = onScrubStartListener;
        int i5 = i2 + 29;
        INotificationSideChannelDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void setScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 85;
        int i3 = i2 % 128;
        INotificationSideChannelDefault = i3;
        int i4 = i2 % 2;
        this.IEngagementSignalsCallback_Parcel = onScrubListener;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 9;
        ITrustedWebActivityServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
    }

    public void setScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 59;
        ITrustedWebActivityServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallbackStub = onScrubEndListener;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
    }

    @Override // br.com.xp.xpcharts.chart.bar.vertical.BarChartGestureDetector.ScrubListener
    public final void IsEnabledMessage(float f) {
        ColorUtils(64466061, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), -64466059, new Object[]{this, Float.valueOf(f)}, j.ColorUtils());
    }

    @Override // br.com.xp.xpcharts.chart.bar.vertical.BarChartGestureDetector.ScrubListener
    public final void FlutterError(float f) {
        ColorUtils(1033952697, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), -1033952697, new Object[]{this, Float.valueOf(f)}, j.ColorUtils());
    }

    private void Messages_gKt() {
        ColorUtils(-1069398384, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1069398387, new Object[]{this}, j.ColorUtils());
    }

    private void ToggleMessageCompanion() {
        ColorUtils(-2055364518, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 2055364519, new Object[]{this}, j.ColorUtils());
    }

    static /* synthetic */ void IsEnabledMessageCompanion(XPBarChart xPBarChart) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 65;
        INotificationSideChannelDefault = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(-1069398384, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1069398387, new Object[]{xPBarChart}, j.ColorUtils());
        int i4 = ITrustedWebActivityServiceStub + 115;
        INotificationSideChannelDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    static /* synthetic */ void IsEnabledMessage(XPBarChart xPBarChart) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityServiceStub + 11;
        INotificationSideChannelDefault = i2 % 128;
        int i3 = i2 % 2;
        xPBarChart.FlutterError();
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        int i5 = INotificationSideChannelDefault + 91;
        ITrustedWebActivityServiceStub = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static /* synthetic */ float FlutterError(XPBarChart xPBarChart) {
        int i = 2 % 2;
        int i2 = INotificationSideChannelDefault + 61;
        int i3 = i2 % 128;
        ITrustedWebActivityServiceStub = i3;
        int i4 = i2 % 2;
        float f = xPBarChart.IEngagementSignalsCallbackDefault;
        int i5 = i3 + 27;
        INotificationSideChannelDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
