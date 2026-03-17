package br.com.xp.components.chart.bar;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.content.ContextCompat;
import br.com.xp.components.chart.bar.GestureDetector;
import br.com.xp.xpviewcomponents.R;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: classes2.dex */
public class XPBarChart extends View implements GestureDetector.ScrubListener {
    private static int IEngagementSignalsCallbackStubProxy = 0;
    private static int IPostMessageServiceDefault = 1;
    private float ArtificialStackFrames;
    private BarChartAdapter ColorUtils;
    private int ColorUtilsCompanion;
    private GestureDetector CoroutineDebuggingKt;
    int FlutterError;
    private float ICustomTabsCallback;
    private final RectF ICustomTabsCallbackDefault;
    private ScaleHelper ICustomTabsCallbackStub;
    private int ICustomTabsCallbackStubProxy;
    private float ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private final Path ICustomTabsServiceDefault;
    private Paint ICustomTabsServiceStub;
    private OnScrubEndListener ICustomTabsServiceStubProxy;
    private OnScrubStartListener ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallback;
    private OnScrubListener IEngagementSignalsCallbackDefault;
    private Paint IEngagementSignalsCallbackStub;
    private List<Float> IEngagementSignalsCallback_Parcel;
    private List<Float> IPostMessageService;
    final DataSetObserver IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;
    private int Messages_gKt;
    private int ToggleMessage;
    private Paint ToggleMessageCompanion;
    private final Path WakelockPlusApi;
    private Paint WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private float WakelockPlusApiCompanionExternalSyntheticLambda0;
    private RectF WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Path WakelockPlusApiCompanioncodec2;
    private Paint _BOUNDARY;
    private final Path _CREATION;

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnScrubEndListener {
        void onScrubEnd();
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnScrubListener {
        void onScrubbed(Integer num);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnScrubStartListener {
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~(i7 | i6);
        int i9 = (~(i2 | i)) | i8;
        int i10 = (~(i | (~i6))) | (~((~i2) | i7)) | i8;
        int i11 = i7 | i2 | i6;
        int i12 = i2 + i6 + i5 + (1050315579 * i3) + (2086215248 * i4);
        int i13 = i12 * i12;
        int i14 = (i2 * (-1156115713)) + 1671168000 + ((-1156115713) * i6) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i5) + ((-1303117824) * i3) + (314572800 * i4) + (431423488 * i13);
        int i15 = ((i2 * (-961373039)) - 1316831794) + (i6 * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i5 * (-961372049)) + (i3 * 755842709) + (i4 * (-1858722640)) + (i13 * (-2040987648));
        return i14 + ((i15 * i15) * 1361641472) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public XPBarChart(Context context) {
        super(context);
        this.ICustomTabsServiceDefault = new Path();
        this.WakelockPlusApi = new Path();
        this._CREATION = new Path();
        this.WakelockPlusApiCompanioncodec2 = new Path();
        this.ICustomTabsServiceStub = new Paint();
        this.FlutterError = -1;
        this.ToggleMessageCompanion = new Paint(1);
        this._BOUNDARY = new Paint(1);
        this.IEngagementSignalsCallbackStub = new Paint(1);
        this.WakelockPlusApiCodec = new Paint(1);
        this.ICustomTabsCallbackDefault = new RectF();
        this.ArtificialStackFrames = getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new RectF();
        this.IsEnabledMessageCompanion = true;
        this.ICustomTabsCallback_Parcel = getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.IsEnabledMessage = new DataSetObserver() { // from class: br.com.xp.components.chart.bar.XPBarChart.1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 59;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onChanged();
                XPBarChart.ColorUtilsCompanion(XPBarChart.this);
                int i4 = FlutterError + 37;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                int i4 = FlutterError + 91;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        };
        IsEnabledMessageCompanion(context, null, R.attr.FlutterError, R.style.ColorUtilsCompanion);
    }

    public XPBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ICustomTabsServiceDefault = new Path();
        this.WakelockPlusApi = new Path();
        this._CREATION = new Path();
        this.WakelockPlusApiCompanioncodec2 = new Path();
        this.ICustomTabsServiceStub = new Paint();
        this.FlutterError = -1;
        this.ToggleMessageCompanion = new Paint(1);
        this._BOUNDARY = new Paint(1);
        this.IEngagementSignalsCallbackStub = new Paint(1);
        this.WakelockPlusApiCodec = new Paint(1);
        this.ICustomTabsCallbackDefault = new RectF();
        this.ArtificialStackFrames = getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new RectF();
        this.IsEnabledMessageCompanion = true;
        this.ICustomTabsCallback_Parcel = getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.IsEnabledMessage = new DataSetObserver() { // from class: br.com.xp.components.chart.bar.XPBarChart.1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 59;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onChanged();
                XPBarChart.ColorUtilsCompanion(XPBarChart.this);
                int i4 = FlutterError + 37;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                int i4 = FlutterError + 91;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, R.attr.FlutterError, R.style.ColorUtilsCompanion);
    }

    public XPBarChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ICustomTabsServiceDefault = new Path();
        this.WakelockPlusApi = new Path();
        this._CREATION = new Path();
        this.WakelockPlusApiCompanioncodec2 = new Path();
        this.ICustomTabsServiceStub = new Paint();
        this.FlutterError = -1;
        this.ToggleMessageCompanion = new Paint(1);
        this._BOUNDARY = new Paint(1);
        this.IEngagementSignalsCallbackStub = new Paint(1);
        this.WakelockPlusApiCodec = new Paint(1);
        this.ICustomTabsCallbackDefault = new RectF();
        this.ArtificialStackFrames = getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new RectF();
        this.IsEnabledMessageCompanion = true;
        this.ICustomTabsCallback_Parcel = getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.IsEnabledMessage = new DataSetObserver() { // from class: br.com.xp.components.chart.bar.XPBarChart.1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public void onChanged() {
                int i2 = 2 % 2;
                int i22 = ColorUtilsCompanion + 59;
                FlutterError = i22 % 128;
                int i3 = i22 % 2;
                super.onChanged();
                XPBarChart.ColorUtilsCompanion(XPBarChart.this);
                int i4 = FlutterError + 37;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = ColorUtilsCompanion + 7;
                FlutterError = i22 % 128;
                int i3 = i22 % 2;
                super.onInvalidated();
                XPBarChart.IsEnabledMessageCompanion(XPBarChart.this);
                int i4 = FlutterError + 91;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, i, R.style.ColorUtilsCompanion);
    }

    private void IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OnBackPressedDispatcheraddCancellableCallback1, i, i2);
        this.ICustomTabsCallbackStubProxy = typedArrayObtainStyledAttributes.getColor(R.styleable.PipHintTrackerKttrackPipAnimationHintView2, ContextCompat.getColor(context, R.color.ArtificialStackFrames));
        this.ICustomTabsCallback = typedArrayObtainStyledAttributes.getDimension(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1ExternalSyntheticLambda1, 0.0f);
        this.ICustomTabsCallback_Parcel = typedArrayObtainStyledAttributes.getDimension(R.styleable.OnBackPressedDispatcherOwner, getResources().getDimension(R.dimen.ColorUtilsCompanion));
        this.ToggleMessage = typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackPressedDispatcherKtaddCallbackcallback1, ContextCompat.getColor(context, R.color.ICustomTabsCallbackDefault));
        this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow11, this.ICustomTabsCallbackStubProxy);
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackPressedDispatcherKt, this.ICustomTabsCallbackStubProxy);
        this.ICustomTabsService = typedArrayObtainStyledAttributes.getColor(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1ExternalSyntheticLambda0, -1);
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1attachStateChangeListener1, 90);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getDimension(R.styleable.OnBackPressedDispatcherOwner, 0.0f);
        this.IEngagementSignalsCallback = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PipHintTrackerKt, true);
        typedArrayObtainStyledAttributes.recycle();
        this.ToggleMessageCompanion.setStyle(Paint.Style.STROKE);
        this.ToggleMessageCompanion.setColor(this.ICustomTabsCallbackStubProxy);
        this.ToggleMessageCompanion.setStrokeWidth(this.ICustomTabsCallback_Parcel);
        this._BOUNDARY.setStyle(Paint.Style.STROKE);
        this._BOUNDARY.setColor(this.ColorUtilsCompanion);
        this._BOUNDARY.setStrokeWidth(this.ICustomTabsCallback_Parcel);
        Paint paint = new Paint(this.ToggleMessageCompanion);
        this.IEngagementSignalsCallbackStub = paint;
        paint.setColor(this.Messages_gKt);
        this.IEngagementSignalsCallbackStub.setAlpha(this.WakelockPlusApiCompanion);
        this.WakelockPlusApiCodec.setStyle(Paint.Style.STROKE);
        this.WakelockPlusApiCodec.setColor(this.ToggleMessage);
        this.WakelockPlusApiCodec.setStrokeWidth(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.ICustomTabsServiceStub.setAntiAlias(true);
        this.ICustomTabsServiceStub.setColor(this.ICustomTabsService);
        this.ICustomTabsServiceStub.setAlpha(90);
        this.ICustomTabsServiceStub.setStyle(Paint.Style.FILL);
        this.ICustomTabsServiceStub.setTextSize(getResources().getDimension(R.dimen.FlutterError));
        if (this.ICustomTabsCallback > 0.0f) {
            this.ToggleMessageCompanion.setPathEffect(new CornerPathEffect(this.ICustomTabsCallback));
            this.IEngagementSignalsCallbackStub.setPathEffect(new CornerPathEffect(this.ICustomTabsCallback));
        }
        GestureDetector gestureDetector = new GestureDetector(this, new Handler(), ViewConfiguration.get(context).getScaledTouchSlop());
        this.CoroutineDebuggingKt = gestureDetector;
        gestureDetector.IsEnabledMessageCompanion(this.IEngagementSignalsCallback);
        setOnTouchListener(this.CoroutineDebuggingKt);
        this.IPostMessageService = new ArrayList();
        this.IEngagementSignalsCallback_Parcel = new ArrayList();
        int i4 = IEngagementSignalsCallbackStubProxy + 95;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5 = 2 % 2;
        int i6 = IEngagementSignalsCallbackStubProxy + 103;
        IPostMessageServiceDefault = i6 % 128;
        if (i6 % 2 == 0) {
            super.onSizeChanged(i, i2, i3, i4);
            ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), -106870479, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), 106870479, new Object[]{this});
            ColorUtils();
            int i7 = 51 / 0;
        } else {
            super.onSizeChanged(i, i2, i3, i4);
            ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), -106870479, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), 106870479, new Object[]{this});
            ColorUtils();
        }
        int i8 = IEngagementSignalsCallbackStubProxy + 49;
        IPostMessageServiceDefault = i8 % 128;
        if (i8 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 107;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        if (this.ColorUtils == null || getWidth() == 0) {
            return;
        }
        int i4 = IPostMessageServiceDefault + 3;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        if (getHeight() != 0) {
            int iColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
            if (iColorUtilsCompanion < 2) {
                ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), -842684763, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), 842684764, new Object[]{this});
                return;
            }
            this.ICustomTabsCallbackStub = new ScaleHelper(this.ColorUtils, this.ICustomTabsCallbackDefault, this.ICustomTabsServiceStub.measureText("M"), getResources().getDimension(R.dimen.IsEnabledMessage) * 2.0f, this.ICustomTabsCallback_Parcel);
            this.IPostMessageService.clear();
            this.IEngagementSignalsCallback_Parcel.clear();
            this.WakelockPlusApi.reset();
            this._CREATION.reset();
            int i6 = IEngagementSignalsCallbackStubProxy + 19;
            IPostMessageServiceDefault = i6 % 128;
            int i7 = i6 % 2;
            for (int i8 = 0; i8 < iColorUtilsCompanion; i8++) {
                this.IPostMessageService.add(Float.valueOf(this.ICustomTabsCallbackStub.ColorUtilsCompanion(BarChartAdapter.ColorUtils(i8))));
                this.IEngagementSignalsCallback_Parcel.add(Float.valueOf(this.ICustomTabsCallbackStub.IsEnabledMessage(this.ColorUtils.IsEnabledMessage(i8))));
                if (this.ColorUtils.ColorUtilsCompanion(i8)) {
                    int i9 = IPostMessageServiceDefault + 1;
                    IEngagementSignalsCallbackStubProxy = i9 % 128;
                    int i10 = i9 % 2;
                    this.WakelockPlusApi.addRect(this.ICustomTabsCallbackStub.ColorUtilsCompanion(i8), Path.Direction.CW);
                    int i11 = IEngagementSignalsCallbackStubProxy + 57;
                    IPostMessageServiceDefault = i11 % 128;
                    int i12 = i11 % 2;
                } else {
                    this._CREATION.addRect(this.ICustomTabsCallbackStub.ColorUtilsCompanion(i8), Path.Direction.CW);
                }
            }
            this.WakelockPlusApiCompanioncodec2.reset();
            if (!(!this.ColorUtils.FlutterError())) {
                float fIsEnabledMessage = this.ICustomTabsCallbackStub.IsEnabledMessage(this.ColorUtils.IsEnabledMessageCompanion());
                this.WakelockPlusApiCompanioncodec2.moveTo(0.0f, fIsEnabledMessage);
                this.WakelockPlusApiCompanioncodec2.lineTo(getWidth(), fIsEnabledMessage);
            }
            this.ICustomTabsServiceDefault.reset();
            this.ICustomTabsServiceDefault.addPath(this.WakelockPlusApi);
            invalidate();
        }
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = 2 % 2;
        int i6 = IEngagementSignalsCallbackStubProxy + 45;
        IPostMessageServiceDefault = i6 % 128;
        int i7 = i6 % 2;
        super.setPadding(i, i2, i3, i4);
        ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), -106870479, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), 106870479, new Object[]{this});
        ColorUtils();
        int i8 = IPostMessageServiceDefault + 71;
        IEngagementSignalsCallbackStubProxy = i8 % 128;
        int i9 = i8 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[PHI: r7
      0x00a4: PHI (r7v10 int) = (r7v9 int), (r7v13 int) binds: [B:22:0x00a2, B:19:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r12) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.bar.XPBarChart.onDraw(android.graphics.Canvas):void");
    }

    public void setClipAmount(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 61;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ArtificialStackFrames = Math.max(0.0f, Math.min(1.0f, f));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.right = (this.ICustomTabsCallbackDefault.right * this.ArtificialStackFrames) + (this.ICustomTabsCallback_Parcel * 2.0f);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.left = (this.ICustomTabsCallbackDefault.right * this.ArtificialStackFrames) - (this.ICustomTabsCallback_Parcel * 2.0f);
        invalidate();
        int i4 = IEngagementSignalsCallbackStubProxy + 23;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 43;
        IPostMessageServiceDefault = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.ICustomTabsCallbackStubProxy = i;
            this.ToggleMessageCompanion.setColor(i);
            invalidate();
            throw null;
        }
        this.ICustomTabsCallbackStubProxy = i;
        this.ToggleMessageCompanion.setColor(i);
        invalidate();
        int i4 = IPostMessageServiceDefault + 75;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public void setCornerRadius(float f) {
        int i;
        int i2;
        int i3 = 2 % 2;
        this.ICustomTabsCallback = f;
        if (f != 0.0f) {
            this.ToggleMessageCompanion.setPathEffect(new CornerPathEffect(f));
            i = IPostMessageServiceDefault + 113;
            i2 = i % 128;
        } else {
            this.ToggleMessageCompanion.setPathEffect(null);
            i = IPostMessageServiceDefault + 87;
            i2 = i % 128;
        }
        IEngagementSignalsCallbackStubProxy = i2;
        int i4 = i % 2;
        invalidate();
        int i5 = IPostMessageServiceDefault + 29;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public void setBarLinePaint(Paint paint) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 63;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion = paint;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ToggleMessageCompanion = paint;
        invalidate();
        int i3 = IPostMessageServiceDefault + 43;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
    }

    public void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 119;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        this.ToggleMessage = i;
        this.WakelockPlusApiCodec.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStubProxy + 121;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public void setBaseLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 9;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f;
        this.WakelockPlusApiCodec.setStrokeWidth(f);
        invalidate();
        int i4 = IPostMessageServiceDefault + 1;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public void setBaseLinePaint(Paint paint) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 29;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCodec = paint;
        invalidate();
        int i4 = IEngagementSignalsCallbackStubProxy + 33;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
    }

    public void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 83;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            this.IEngagementSignalsCallback = z;
            this.CoroutineDebuggingKt.IsEnabledMessageCompanion(z);
            invalidate();
        } else {
            this.IEngagementSignalsCallback = z;
            this.CoroutineDebuggingKt.IsEnabledMessageCompanion(z);
            invalidate();
            throw null;
        }
    }

    public void setAdapter(BarChartAdapter barChartAdapter) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 111;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        BarChartAdapter barChartAdapter2 = this.ColorUtils;
        if (barChartAdapter2 != null) {
            int i4 = i3 + 73;
            IPostMessageServiceDefault = i4 % 128;
            if (i4 % 2 == 0) {
                barChartAdapter2.ColorUtils(this.IsEnabledMessage);
                throw null;
            }
            barChartAdapter2.ColorUtils(this.IsEnabledMessage);
        }
        this.ColorUtils = barChartAdapter;
        if (barChartAdapter != null) {
            int i5 = IEngagementSignalsCallbackStubProxy + 35;
            IPostMessageServiceDefault = i5 % 128;
            int i6 = i5 % 2;
            barChartAdapter.FlutterError(this.IsEnabledMessage);
        }
        ColorUtils();
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.FlutterError = -1;
        setClipAmount(1.0f);
        OnScrubEndListener onScrubEndListener = this.ICustomTabsServiceStubProxy;
        if (onScrubEndListener != null) {
            int i2 = IPostMessageServiceDefault + 121;
            IEngagementSignalsCallbackStubProxy = i2 % 128;
            int i3 = i2 % 2;
            onScrubEndListener.onScrubEnd();
            if (i3 != 0) {
                int i4 = 72 / 0;
            }
        }
        int i5 = IEngagementSignalsCallbackStubProxy + 81;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    class ScaleHelper {
        private static int ArtificialStackFrames = 1;
        private static int WakelockPlusApiCompanioncodec2;
        final float ColorUtils;
        final float ColorUtilsCompanion;
        final int FlutterError;
        final BarChartAdapter IsEnabledMessageCompanion;
        final float Messages_gKt;
        private final float ToggleMessage;
        final float ToggleMessageCompanion;
        final float WakelockPlusApi;
        final float WakelockPlusApiCompanion;

        public ScaleHelper(BarChartAdapter barChartAdapter, RectF rectF, float f, float f2, float f3) {
            float f4;
            float f5 = rectF.left;
            float f6 = rectF.top;
            this.ToggleMessage = f3;
            this.IsEnabledMessageCompanion = barChartAdapter;
            float f7 = f - f3;
            float fWidth = rectF.width() - f7;
            this.ColorUtilsCompanion = fWidth;
            float fHeight = rectF.height() - (f3 + f2);
            this.ColorUtils = fHeight;
            this.FlutterError = barChartAdapter.ColorUtilsCompanion();
            RectF rectFColorUtils = barChartAdapter.ColorUtils();
            float f8 = 0.0f;
            if (rectFColorUtils.width() == 0.0f) {
                f4 = -1.0f;
            } else {
                int i = ArtificialStackFrames + 117;
                WakelockPlusApiCompanioncodec2 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
                f4 = 0.0f;
            }
            if (rectFColorUtils.height() == 0.0f) {
                int i3 = ArtificialStackFrames + 115;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                int i4 = 2 % 2;
                f8 = -1.0f;
            }
            rectFColorUtils.inset(f4, f8);
            float f9 = rectFColorUtils.left;
            float f10 = rectFColorUtils.right;
            float f11 = rectFColorUtils.top;
            float f12 = rectFColorUtils.bottom;
            float f13 = fWidth / (f10 - f9);
            this.WakelockPlusApi = f13;
            this.WakelockPlusApiCompanion = (f5 - (f9 * f13)) + (f7 / 2.0f);
            float f14 = fHeight / (f12 - f11);
            this.Messages_gKt = f14;
            this.ToggleMessageCompanion = (f11 * f14) + f6 + ((f2 - f3) / 2.0f);
        }

        private float IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApiCompanioncodec2 + 63;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            float fColorUtilsCompanion = ColorUtilsCompanion(BarChartAdapter.ColorUtils(i)) - (this.ToggleMessage / 2.0f);
            int i5 = ArtificialStackFrames + 55;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            return fColorUtilsCompanion;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private float ColorUtils(int r4) {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.components.chart.bar.XPBarChart.ScaleHelper.ArtificialStackFrames
                int r1 = r1 + 55
                int r2 = r1 % 128
                br.com.xp.components.chart.bar.XPBarChart.ScaleHelper.WakelockPlusApiCompanioncodec2 = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L21
                br.com.xp.components.chart.bar.BarChartAdapter r1 = r3.IsEnabledMessageCompanion
                float r1 = r1.IsEnabledMessage(r4)
                br.com.xp.components.chart.bar.BarChartAdapter r2 = r3.IsEnabledMessageCompanion
                boolean r4 = r2.ColorUtilsCompanion(r4)
                r2 = 95
                int r2 = r2 / 0
                if (r4 != 0) goto L3e
                goto L2f
            L21:
                br.com.xp.components.chart.bar.BarChartAdapter r1 = r3.IsEnabledMessageCompanion
                float r1 = r1.IsEnabledMessage(r4)
                br.com.xp.components.chart.bar.BarChartAdapter r2 = r3.IsEnabledMessageCompanion
                boolean r4 = r2.ColorUtilsCompanion(r4)
                if (r4 != 0) goto L3e
            L2f:
                br.com.xp.components.chart.bar.BarChartAdapter r4 = r3.IsEnabledMessageCompanion
                float r1 = r4.Messages_gKt()
                int r4 = br.com.xp.components.chart.bar.XPBarChart.ScaleHelper.ArtificialStackFrames
                int r4 = r4 + 69
                int r2 = r4 % 128
                br.com.xp.components.chart.bar.XPBarChart.ScaleHelper.WakelockPlusApiCompanioncodec2 = r2
                int r4 = r4 % r0
            L3e:
                r4 = 0
                int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r4 < 0) goto L72
                int r4 = br.com.xp.components.chart.bar.XPBarChart.ScaleHelper.WakelockPlusApiCompanioncodec2
                int r4 = r4 + 99
                int r2 = r4 % 128
                br.com.xp.components.chart.bar.XPBarChart.ScaleHelper.ArtificialStackFrames = r2
                int r4 = r4 % r0
                if (r4 != 0) goto L60
                float r4 = r3.IsEnabledMessage(r1)
                br.com.xp.components.chart.bar.XPBarChart r0 = br.com.xp.components.chart.bar.XPBarChart.this
                android.content.res.Resources r0 = r0.getResources()
                int r1 = br.com.xp.xpviewcomponents.R.dimen.IsEnabledMessage
                float r0 = r0.getDimension(r1)
                float r4 = r4 * r0
                goto L83
            L60:
                float r4 = r3.IsEnabledMessage(r1)
                br.com.xp.components.chart.bar.XPBarChart r0 = br.com.xp.components.chart.bar.XPBarChart.this
                android.content.res.Resources r0 = r0.getResources()
                int r1 = br.com.xp.xpviewcomponents.R.dimen.IsEnabledMessage
                float r0 = r0.getDimension(r1)
                float r4 = r4 - r0
                goto L83
            L72:
                float r4 = r3.IsEnabledMessage(r1)
                br.com.xp.components.chart.bar.XPBarChart r0 = br.com.xp.components.chart.bar.XPBarChart.this
                android.content.res.Resources r0 = r0.getResources()
                int r1 = br.com.xp.xpviewcomponents.R.dimen.IsEnabledMessage
                float r0 = r0.getDimension(r1)
                float r4 = r4 + r0
            L83:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.bar.XPBarChart.ScaleHelper.ColorUtils(int):float");
        }

        private float FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ArtificialStackFrames + 47;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            float fColorUtilsCompanion = ColorUtilsCompanion(BarChartAdapter.ColorUtils(i));
            return i4 != 0 ? fColorUtilsCompanion / (this.ToggleMessage - 2.0f) : fColorUtilsCompanion + (this.ToggleMessage / 2.0f);
        }

        private float IsEnabledMessageCompanion(int i) {
            float fIsEnabledMessage;
            float dimension;
            int i2 = 2 % 2;
            float fIsEnabledMessage2 = this.IsEnabledMessageCompanion.IsEnabledMessage(i);
            if (!this.IsEnabledMessageCompanion.ColorUtilsCompanion(i)) {
                int i3 = ArtificialStackFrames + 31;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                fIsEnabledMessage2 = this.IsEnabledMessageCompanion.Messages_gKt();
            }
            if (fIsEnabledMessage2 >= 0.0f) {
                int i5 = WakelockPlusApiCompanioncodec2 + 109;
                ArtificialStackFrames = i5 % 128;
                if (i5 % 2 != 0) {
                    return IsEnabledMessage(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion()) - XPBarChart.this.getResources().getDimension(R.dimen.IsEnabledMessage);
                }
                fIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
                dimension = XPBarChart.this.getResources().getDimension(R.dimen.IsEnabledMessage);
            } else {
                fIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
                dimension = XPBarChart.this.getResources().getDimension(R.dimen.IsEnabledMessage);
            }
            return fIsEnabledMessage + dimension;
        }

        public final RectF ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            RectF rectF = new RectF(IsEnabledMessage(i), ColorUtils(i), FlutterError(i), IsEnabledMessageCompanion(i));
            int i3 = ArtificialStackFrames + 33;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            return rectF;
        }

        public final float IsEnabledMessage(float f) {
            int i = 2 % 2;
            int i2 = ArtificialStackFrames + 125;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            float f2 = this.ColorUtils;
            return i3 != 0 ? (f2 / (f / this.Messages_gKt)) - this.ToggleMessageCompanion : (f2 - (f * this.Messages_gKt)) + this.ToggleMessageCompanion;
        }

        public final float ColorUtilsCompanion(float f) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanioncodec2 + 27;
            int i3 = i2 % 128;
            ArtificialStackFrames = i3;
            int i4 = i2 % 2;
            float f2 = (f * this.WakelockPlusApi) + this.WakelockPlusApiCompanion;
            int i5 = i3 + 119;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            return f2;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPBarChart xPBarChart = (XPBarChart) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 95;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        xPBarChart.ICustomTabsCallbackStub = null;
        xPBarChart.ICustomTabsServiceDefault.reset();
        xPBarChart.WakelockPlusApi.reset();
        xPBarChart._CREATION.reset();
        xPBarChart.invalidate();
        int i4 = IPostMessageServiceDefault + 7;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPBarChart xPBarChart = (XPBarChart) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 75;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        xPBarChart.ICustomTabsCallbackDefault.set(xPBarChart.getPaddingStart(), xPBarChart.getPaddingTop(), xPBarChart.getWidth() - xPBarChart.getPaddingEnd(), xPBarChart.getHeight() - xPBarChart.getPaddingBottom());
        xPBarChart.WakelockPlusApiCompanionExternalSyntheticLambda1.set(xPBarChart.ICustomTabsCallbackDefault);
        xPBarChart.setClipAmount(xPBarChart.ArtificialStackFrames);
        int i4 = IEngagementSignalsCallbackStubProxy + 21;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return null;
    }

    private static int IsEnabledMessage(List<Float> list, float f) {
        int i = 2 % 2;
        int iBinarySearch = Collections.binarySearch(list, Float.valueOf(f));
        if (iBinarySearch >= 0) {
            return iBinarySearch;
        }
        int i2 = (-1) - iBinarySearch;
        if (i2 == 0) {
            int i3 = IPostMessageServiceDefault + 45;
            IEngagementSignalsCallbackStubProxy = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 43 / 0;
            }
            return i2;
        }
        if (i2 != list.size()) {
            int i5 = (-2) - iBinarySearch;
            return list.get(i2).floatValue() - f > f - list.get(i5).floatValue() ? i5 : i2;
        }
        int i6 = (-2) - iBinarySearch;
        int i7 = IPostMessageServiceDefault + 7;
        IEngagementSignalsCallbackStubProxy = i7 % 128;
        if (i7 % 2 == 0) {
            return i6;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r2
      0x0049: PHI (r2v15 br.com.xp.components.chart.bar.XPBarChart$OnScrubListener) = 
      (r2v14 br.com.xp.components.chart.bar.XPBarChart$OnScrubListener)
      (r2v20 br.com.xp.components.chart.bar.XPBarChart$OnScrubListener)
     binds: [B:16:0x0047, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.components.chart.bar.GestureDetector.ScrubListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(float r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.util.List<java.lang.Float> r1 = r5.IPostMessageService
            int r1 = IsEnabledMessage(r1, r6)
            br.com.xp.components.chart.bar.BarChartAdapter r2 = r5.ColorUtils
            if (r2 == 0) goto L8f
            int r2 = r2.ColorUtilsCompanion()
            if (r2 == 0) goto L8f
            br.com.xp.components.chart.bar.BarChartAdapter r2 = r5.ColorUtils
            boolean r2 = r2.ColorUtilsCompanion(r1)
            if (r2 == 0) goto L8f
            int r2 = br.com.xp.components.chart.bar.XPBarChart.IPostMessageServiceDefault
            int r3 = r2 + 81
            int r4 = r3 % 128
            br.com.xp.components.chart.bar.XPBarChart.IEngagementSignalsCallbackStubProxy = r4
            int r3 = r3 % r0
            br.com.xp.components.chart.bar.XPBarChart$OnScrubListener r3 = r5.IEngagementSignalsCallbackDefault
            if (r3 == 0) goto L59
            int r2 = r2 + 19
            int r3 = r2 % 128
            br.com.xp.components.chart.bar.XPBarChart.IEngagementSignalsCallbackStubProxy = r3
            int r2 = r2 % r0
            r3 = 1
            if (r2 == 0) goto L3e
            android.view.ViewParent r2 = r5.getParent()
            r2.requestDisallowInterceptTouchEvent(r3)
            br.com.xp.components.chart.bar.XPBarChart$OnScrubListener r2 = r5.IEngagementSignalsCallbackDefault
            if (r2 == 0) goto L59
            goto L49
        L3e:
            android.view.ViewParent r2 = r5.getParent()
            r2.requestDisallowInterceptTouchEvent(r3)
            br.com.xp.components.chart.bar.XPBarChart$OnScrubListener r2 = r5.IEngagementSignalsCallbackDefault
            if (r2 == 0) goto L59
        L49:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r2.onScrubbed(r3)
            int r2 = br.com.xp.components.chart.bar.XPBarChart.IPostMessageServiceDefault
            int r2 = r2 + 41
            int r3 = r2 % 128
            br.com.xp.components.chart.bar.XPBarChart.IEngagementSignalsCallbackStubProxy = r3
            int r2 = r2 % r0
        L59:
            boolean r2 = r5.IsEnabledMessageCompanion
            if (r2 == 0) goto L8f
            int r2 = br.com.xp.components.chart.bar.XPBarChart.IEngagementSignalsCallbackStubProxy
            int r2 = r2 + 29
            int r3 = r2 % 128
            br.com.xp.components.chart.bar.XPBarChart.IPostMessageServiceDefault = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L71
            int r0 = r5.FlutterError
            r2 = 10
            int r2 = r2 / 0
            if (r0 == r1) goto L8f
            goto L75
        L71:
            int r0 = r5.FlutterError
            if (r0 == r1) goto L8f
        L75:
            r5.FlutterError = r1
            br.com.xp.components.chart.bar.XPBarChart$ScaleHelper r0 = r5.ICustomTabsCallbackStub
            java.util.List<java.lang.Float> r1 = r5.IPostMessageService
            int r6 = IsEnabledMessage(r1, r6)
            float r6 = br.com.xp.components.chart.bar.BarChartAdapter.ColorUtils(r6)
            float r6 = r0.ColorUtilsCompanion(r6)
            android.graphics.RectF r0 = r5.ICustomTabsCallbackDefault
            float r0 = r0.right
            float r6 = r6 / r0
            r5.setClipAmount(r6)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.bar.XPBarChart.IsEnabledMessageCompanion(float):void");
    }

    @Override // br.com.xp.components.chart.bar.GestureDetector.ScrubListener
    public final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 33;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = IsEnabledMessage(this.IPostMessageService, f);
        BarChartAdapter barChartAdapter = this.ColorUtils;
        if (barChartAdapter != null) {
            int i4 = IEngagementSignalsCallbackStubProxy + 121;
            IPostMessageServiceDefault = i4 % 128;
            int i5 = i4 % 2;
            if (barChartAdapter.ColorUtilsCompanion() != 0) {
                int i6 = IPostMessageServiceDefault + 103;
                IEngagementSignalsCallbackStubProxy = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 47 / 0;
                    if (!this.ColorUtils.ColorUtilsCompanion(iIsEnabledMessage)) {
                        return;
                    }
                } else if (!this.ColorUtils.ColorUtilsCompanion(iIsEnabledMessage)) {
                    return;
                }
                if (this.FlutterError != iIsEnabledMessage) {
                    this.FlutterError = iIsEnabledMessage;
                    if (this.IsEnabledMessageCompanion) {
                        setClipAmount(this.ICustomTabsCallbackStub.ColorUtilsCompanion(BarChartAdapter.ColorUtils(IsEnabledMessage(this.IPostMessageService, f))) / this.ICustomTabsCallbackDefault.right);
                    }
                    if (this.IEngagementSignalsCallbackDefault != null) {
                        int i8 = IEngagementSignalsCallbackStubProxy + 47;
                        IPostMessageServiceDefault = i8 % 128;
                        int i9 = i8 % 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.IEngagementSignalsCallbackDefault.onScrubbed(Integer.valueOf(iIsEnabledMessage));
                        return;
                    }
                    return;
                }
                this.FlutterError = -1;
                setClipAmount(1.0f);
                OnScrubEndListener onScrubEndListener = this.ICustomTabsServiceStubProxy;
                if (onScrubEndListener != null) {
                    int i10 = IEngagementSignalsCallbackStubProxy + 99;
                    IPostMessageServiceDefault = i10 % 128;
                    int i11 = i10 % 2;
                    onScrubEndListener.onScrubEnd();
                    if (i11 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
    }

    @Override // br.com.xp.components.chart.bar.GestureDetector.ScrubListener
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 63;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        OnScrubListener onScrubListener = this.IEngagementSignalsCallbackDefault;
        if (onScrubListener != null) {
            onScrubListener.onScrubbed(null);
            int i4 = IEngagementSignalsCallbackStubProxy + 73;
            IPostMessageServiceDefault = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IPostMessageServiceDefault + 121;
        IEngagementSignalsCallbackStubProxy = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 39 / 0;
        }
    }

    @JvmStatic
    public static void setOnScrubStart(XPBarChart xPBarChart, OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 95;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        xPBarChart.ICustomTabsService_Parcel = onScrubStartListener;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 123;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @JvmStatic
    public static void IsEnabledMessageCompanion(XPBarChart xPBarChart, BarChartAdapter barChartAdapter) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 51;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        xPBarChart.setAdapter(barChartAdapter);
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
    }

    public void setScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 49;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.ICustomTabsService_Parcel = onScrubStartListener;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 83;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public void setScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 7;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallbackDefault = onScrubListener;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void setScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 49;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        this.ICustomTabsServiceStubProxy = onScrubEndListener;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 103;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private void FlutterError() {
        ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), -106870479, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), 106870479, new Object[]{this});
    }

    private void ColorUtilsCompanion() {
        ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), -842684763, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), 842684764, new Object[]{this});
    }

    static /* synthetic */ void ColorUtilsCompanion(XPBarChart xPBarChart) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 25;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        xPBarChart.ColorUtils();
        int i4 = IPostMessageServiceDefault + 91;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    static /* synthetic */ void IsEnabledMessageCompanion(XPBarChart xPBarChart) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 43;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(AiLogConfig.AiLogConfigBuilder.FlutterError(), -842684763, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), 842684764, new Object[]{xPBarChart});
        int i4 = IEngagementSignalsCallbackStubProxy + 69;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
