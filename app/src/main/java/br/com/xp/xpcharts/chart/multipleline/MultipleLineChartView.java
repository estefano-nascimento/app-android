package br.com.xp.xpcharts.chart.multipleline;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.line.LineChartView;
import br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorImp;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.location.zzct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use MultipleLineChartViewV2")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ/\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010#\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u001eJ\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020$H\u0016¢\u0006\u0004\b\u001c\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u0010R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010)R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)R.\u0010,\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R6\u00104\u001a\b\u0012\u0004\u0012\u00020\u0006022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R6\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0006022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R6\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0006022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u00105\u001a\u0004\b>\u00107\"\u0004\b?\u00109R6\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0006022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00105\u001a\u0004\bA\u00107\"\u0004\bB\u00109R\u0014\u0010D\u001a\u00020C8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bD\u0010E"}, d2 = {"Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartView;", "Lbr/com/xp/xpcharts/chart/line/LineChartView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "", "ColorUtils", "(Landroid/content/res/TypedArray;)V", "IEngagementSignalsCallbackDefault", "()V", "IEngagementSignalsCallback_Parcel", "IEngagementSignalsCallbackStubProxy", "IEngagementSignalsCallback", "ICustomTabsService_Parcel", "ICustomTabsServiceStub", "IPostMessageServiceDefault", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "IsEnabledMessageCompanion", "(I)I", "IsEnabledMessage", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "", "(F)V", "FlutterError", "Ljava/util/ArrayList;", "Landroid/graphics/Path;", "Ljava/util/ArrayList;", "Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartAdapter;", "adapter", "multipleAdapter", "Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartAdapter;", "getMultipleAdapter", "()Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartAdapter;", "setMultipleAdapter", "(Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartAdapter;)V", "", "value", "colorList", "Ljava/util/List;", "getColorList", "()Ljava/util/List;", "setColorList", "(Ljava/util/List;)V", "attrColorList", "getAttrColorList", "setAttrColorList", "circleColorList", "getCircleColorList", "setCircleColorList", "circleIndices", "getCircleIndices", "setCircleIndices", "Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartView$dataSetObserver$1;", "ColorUtilsCompanion", "Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartView$dataSetObserver$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartView extends LineChartView {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ArrayList<Path> IsEnabledMessageCompanion;
    private final MultipleLineChartView$dataSetObserver$1 ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ArrayList<Path> ColorUtils;
    private List<Integer> attrColorList;
    private List<Integer> circleColorList;
    private List<Integer> circleIndices;
    private List<Integer> colorList;
    private MultipleLineChartAdapter multipleAdapter;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = (~(i7 | i8 | (~i))) | (~(i2 | i3 | i));
        int i10 = (~(i8 | i)) | (~(i8 | i2));
        int i11 = (~(i | i3)) | i2;
        int i12 = i2 + i3 + i4 + (1661237432 * i5) + (961048624 * i6);
        int i13 = i12 * i12;
        int i14 = ((119520104 * i2) - 281083904) + ((-1329838950) * i3) + (i9 * 724679527) + (724679527 * i10) + ((-724679527) * i11) + ((-605159424) * i4) + ((-1559232512) * i5) + (1553989632 * i6) + (2020540416 * i13);
        int i15 = (i2 * (-2040814728)) + 92927091 + (i3 * (-2040813538)) + (i9 * (-595)) + (i10 * (-595)) + (i11 * 595) + (i4 * (-2040814133)) + (i5 * (-1614655000)) + (i6 * 500164112) + (i13 * 184877056);
        int i16 = i14 + (i15 * i15 * 1800994816);
        if (i16 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i16 == 2) {
            MultipleLineChartView multipleLineChartView = (MultipleLineChartView) objArr[0];
            int i17 = 2 % 2;
            multipleLineChartView.IsEnabledMessageCompanion(new Paint(multipleLineChartView._CREATION()));
            multipleLineChartView.ICustomTabsCallback_Parcel().setStrokeWidth(2.0f);
            multipleLineChartView.ICustomTabsCallback_Parcel().setColor(-7829368);
            multipleLineChartView.ICustomTabsCallback_Parcel().setPathEffect(new CornerPathEffect(0.0f));
            int i18 = Messages_gKt + 53;
            IsEnabledMessageCompanion = i18 % 128;
            int i19 = i18 % 2;
            return null;
        }
        MultipleLineChartView multipleLineChartView2 = (MultipleLineChartView) objArr[0];
        int i20 = 2 % 2;
        int i21 = Messages_gKt + 103;
        IsEnabledMessageCompanion = i21 % 128;
        if (i21 % 2 != 0) {
            multipleLineChartView2._BOUNDARY().set(multipleLineChartView2._CREATION());
            multipleLineChartView2._BOUNDARY().setColor(multipleLineChartView2.getFillColor());
            multipleLineChartView2._BOUNDARY().setStyle(Paint.Style.FILL);
            multipleLineChartView2._BOUNDARY().setStrokeWidth(2.0f);
            return null;
        }
        multipleLineChartView2._BOUNDARY().set(multipleLineChartView2._CREATION());
        multipleLineChartView2._BOUNDARY().setColor(multipleLineChartView2.getFillColor());
        multipleLineChartView2._BOUNDARY().setStyle(Paint.Style.FILL);
        multipleLineChartView2._BOUNDARY().setStrokeWidth(0.0f);
        return null;
    }

    public static final /* synthetic */ void access$clearData(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.ColorUtilsCompanion();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void access$doPathAnimation(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.ColorUtils();
        int i4 = Messages_gKt + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$populateMultiplePaths(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.IPostMessageServiceDefault();
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultipleLineChartView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 4) != 0) {
            int i4 = Messages_gKt + 103;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = R.attr.IsEnabledMessage;
                throw null;
            }
            i = R.attr.IsEnabledMessage;
            int i6 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i7 = Messages_gKt + 95;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = R.style.IsEnabledMessage;
                obj.hashCode();
                throw null;
            }
            i2 = R.style.IsEnabledMessage;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v6, types: [br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView$dataSetObserver$1] */
    private MultipleLineChartView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new ArrayList<>();
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.colorList = CollectionsKt.emptyList();
        this.attrColorList = CollectionsKt.emptyList();
        this.circleColorList = CollectionsKt.emptyList();
        this.circleIndices = CollectionsKt.emptyList();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView$dataSetObserver$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 47;
                IsEnabledMessage = i4 % 128;
                Object obj = null;
                if (i4 % 2 == 0) {
                    super.onChanged();
                    MultipleLineChartView.access$populateMultiplePaths(this.ColorUtilsCompanion);
                    if (this.ColorUtilsCompanion.getChartAnimator() != null) {
                        MultipleLineChartView.access$doPathAnimation(this.ColorUtilsCompanion);
                    }
                    int i5 = FlutterError + 121;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        throw null;
                    }
                    return;
                }
                super.onChanged();
                MultipleLineChartView.access$populateMultiplePaths(this.ColorUtilsCompanion);
                this.ColorUtilsCompanion.getChartAnimator();
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 115;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                super.onInvalidated();
                MultipleLineChartView.access$clearData(this.ColorUtilsCompanion);
                int i6 = IsEnabledMessage + 83;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ParcelableVolumeInfo1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        ColorUtils(typedArrayObtainStyledAttributes);
        FlutterError(zzct.ColorUtils(), -1755500166, 1755500167, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this});
        setLayerType(2, null);
        if (getAnimateChanges()) {
            setChartAnimator(new LineChartAnimatorImp());
            int i3 = IsEnabledMessageCompanion + 51;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        int i6 = IsEnabledMessageCompanion + 85;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 94 / 0;
        }
    }

    public final void setMultipleAdapter(MultipleLineChartAdapter multipleLineChartAdapter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MultipleLineChartAdapter multipleLineChartAdapter2 = this.multipleAdapter;
        if (multipleLineChartAdapter2 != null) {
            multipleLineChartAdapter2.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        }
        this.multipleAdapter = multipleLineChartAdapter;
        if (multipleLineChartAdapter != null) {
            multipleLineChartAdapter.ColorUtils(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessageCompanion + 81;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        IPostMessageServiceDefault();
        int i6 = Messages_gKt + 37;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setColorList(List<Integer> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.colorList = list;
        IPostMessageServiceDefault();
        int i4 = Messages_gKt + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAttrColorList(List<Integer> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.attrColorList = list;
        IPostMessageServiceDefault();
        int i4 = IsEnabledMessageCompanion + 19;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    public final void setCircleColorList(List<Integer> list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.circleColorList = list;
            IPostMessageServiceDefault();
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        this.circleColorList = list;
        IPostMessageServiceDefault();
        int i3 = IsEnabledMessageCompanion + 23;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setCircleIndices(List<Integer> list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.circleIndices = list;
        IPostMessageServiceDefault();
        int i4 = IsEnabledMessageCompanion + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(TypedArray p0) {
        int i = 2;
        int i2 = 2 % 2;
        setLineColor(p0.getColor(R.styleable.Api34Impl, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setFillColor(p0.getColor(R.styleable.BackEventCompatCompanion, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setCircleColor(p0.getColor(R.styleable.ActivityViewModelLazyKtviewModels2, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setCircleSize(p0.getDimension(R.styleable.ActivityViewModelLazyKtviewModels3, 6.0f));
        setCircleEnabled(p0.getBoolean(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1, false));
        setLineWidth(p0.getDimension(R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0, getResources().getDimension(R.dimen.CoroutineDebuggingKt)));
        ColorUtilsCompanion(p0.getDimension(R.styleable.ActivityViewModelLazyKtviewModels4, 0.0f));
        setBaseLineColor(p0.getColor(R.styleable.ResultReceiver1, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        ColorUtils(p0.getDimension(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2, 0.0f));
        setScrubEnabled(p0.getBoolean(R.styleable.Cancellable, true));
        setScrubLineColor(p0.getColor(R.styleable.r8lambda2cjYUgBL_h3GYXosVpuLYmdKjEI, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setScrubLineWidth(p0.getDimension(R.styleable.ComponentActivity, getLineWidth()));
        setAnimateChanges(p0.getBoolean(R.styleable.ActivityViewModelLazyKtviewModels1, false));
        int i3 = R.styleable.BackEventCompat;
        if (!(!p0.getBoolean(R.styleable.Api26Impl, false))) {
            int i4 = Messages_gKt + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = Messages_gKt + 125;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        }
        FlutterError(p0.getInt(i3, i));
        ColorUtils(p0.getBoolean(R.styleable.BackEventCompatSwipeEdge, false));
        p0.recycle();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MultipleLineChartView multipleLineChartView = (MultipleLineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.IEngagementSignalsCallback_Parcel();
        FlutterError(zzct.ColorUtils(), -729515401, 729515403, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{multipleLineChartView});
        FlutterError(zzct.ColorUtils(), -1865093171, 1865093171, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{multipleLineChartView});
        multipleLineChartView.ICustomTabsService_Parcel();
        multipleLineChartView.ICustomTabsServiceStub();
        int i4 = IsEnabledMessageCompanion + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        _CREATION().setStyle(Paint.Style.STROKE);
        _CREATION().setColor(getLineColor());
        _CREATION().setStrokeWidth(getLineWidth());
        _CREATION().setStrokeMiter(2.0f);
        _CREATION().setStrokeCap(Paint.Cap.SQUARE);
        _CREATION().setPathEffect(new CornerPathEffect(0.0f));
        int i2 = Messages_gKt + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion().setStyle(Paint.Style.STROKE);
            IsEnabledMessageCompanion().setColor(getBaseLineColor());
            IsEnabledMessageCompanion().setStrokeWidth(ToggleMessageCompanion());
            int i3 = IsEnabledMessageCompanion + 91;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        IsEnabledMessageCompanion().setStyle(Paint.Style.STROKE);
        IsEnabledMessageCompanion().setColor(getBaseLineColor());
        IsEnabledMessageCompanion().setStrokeWidth(ToggleMessageCompanion());
        throw null;
    }

    private final void ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault().setStyle(Paint.Style.STROKE);
        ICustomTabsCallbackDefault().setStrokeWidth(getScrubLineWidth());
        ICustomTabsCallbackDefault().setColor(getScrubLineColor());
        ICustomTabsCallbackDefault().setStrokeCap(Paint.Cap.ROUND);
        int i4 = IsEnabledMessageCompanion + 81;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IPostMessageServiceDefault() {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.IPostMessageServiceDefault():void");
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartView, android.view.View
    public final void onDraw(Canvas p0) {
        int iIsEnabledMessageCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.drawPath(Messages_gKt(), IsEnabledMessageCompanion());
        if (ToggleMessage() < 1.0f) {
            p0.save();
            p0.clipRect(CoroutineDebuggingKt());
            p0.drawPath(WakelockPlusApiCompanionExternalSyntheticLambda0(), ICustomTabsCallback_Parcel());
            p0.restore();
            p0.clipRect(WakelockPlusApi());
        }
        if (ICustomTabsService()) {
            int i2 = Messages_gKt + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int size = this.ColorUtils.size();
            int i4 = IsEnabledMessageCompanion + 15;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 % 5;
            }
            int i6 = 0;
            while (i6 < size) {
                int i7 = Messages_gKt + 43;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    ColorUtils(IsEnabledMessageCompanion(i6));
                    p0.drawPath(this.ColorUtils.get(i6), _BOUNDARY());
                    i6 += 58;
                } else {
                    ColorUtils(IsEnabledMessageCompanion(i6));
                    p0.drawPath(this.ColorUtils.get(i6), _BOUNDARY());
                    i6++;
                }
            }
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0().reset();
        int size2 = this.ColorUtils.size();
        for (int i8 = 0; i8 < size2; i8++) {
            int i9 = Messages_gKt + 105;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            WakelockPlusApiCompanionExternalSyntheticLambda0().addPath(this.ColorUtils.get(i8));
            _CREATION().setColor(IsEnabledMessageCompanion(i8));
            p0.drawPath(this.ColorUtils.get(i8), _CREATION());
        }
        if (getCircleEnabled()) {
            int size3 = this.IsEnabledMessageCompanion.size();
            for (int i11 = 0; i11 < size3; i11++) {
                if (this.circleIndices.isEmpty() || this.circleIndices.contains(Integer.valueOf(i11))) {
                    WakelockPlusApiCompanionExternalSyntheticLambda0().addPath(this.IsEnabledMessageCompanion.get(i11));
                    Paint paintWakelockPlusApiCompanion = WakelockPlusApiCompanion();
                    if (this.circleColorList.size() > i11) {
                        iIsEnabledMessageCompanion = IsEnabledMessage(i11);
                    } else {
                        iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i11);
                        int i12 = Messages_gKt + 35;
                        IsEnabledMessageCompanion = i12 % 128;
                        int i13 = i12 % 2;
                    }
                    paintWakelockPlusApiCompanion.setColor(iIsEnabledMessageCompanion);
                    p0.drawPath(this.IsEnabledMessageCompanion.get(i11), WakelockPlusApiCompanion());
                }
            }
        }
        p0.drawPath(ICustomTabsCallback(), ICustomTabsCallbackDefault());
    }

    private final int IsEnabledMessageCompanion(int p0) {
        int color;
        int i = 2 % 2;
        Integer num = (Integer) CollectionsKt.getOrNull(this.colorList, p0);
        if (num != null) {
            color = ContextCompat.getColor(getContext(), num.intValue());
        } else {
            Integer num2 = (Integer) CollectionsKt.getOrNull(this.attrColorList, p0);
            if (num2 != null) {
                color = num2.intValue();
                int i2 = IsEnabledMessageCompanion + 41;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
            } else if (p0 != 0) {
                int i4 = Messages_gKt + 95;
                IsEnabledMessageCompanion = i4 % 128;
                color = (i4 % 2 == 0 ? p0 == 1 : p0 == 1) ? ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion) : ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion);
            } else {
                color = ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion);
            }
        }
        int i5 = Messages_gKt + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return color;
    }

    private final int IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = (Integer) CollectionsKt.getOrNull(this.circleColorList, p0);
        if (num != null) {
            int i3 = Messages_gKt + 109;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return ContextCompat.getColor(getContext(), num.intValue());
        }
        if (p0 != 0) {
            int i5 = Messages_gKt + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return p0 != 1 ? ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion) : ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion);
        }
        int color = ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion);
        int i7 = IsEnabledMessageCompanion + 19;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return color;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartView, android.view.View
    public final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            IPostMessageServiceDefault();
            int i3 = IsEnabledMessageCompanion + 75;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 43 / 0;
                return;
            }
            return;
        }
        super.onSizeChanged(p0, p1, p2, p3);
        IPostMessageServiceDefault();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartView, android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            super.setPadding(left, top, right, bottom);
            IPostMessageServiceDefault();
            int i3 = Messages_gKt + 39;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 61 / 0;
                return;
            }
            return;
        }
        super.setPadding(left, top, right, bottom);
        IPostMessageServiceDefault();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    @Override // br.com.xp.xpcharts.chart.line.LineChartView, br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(float r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartAdapter r1 = r7.multipleAdapter
            r2 = 0
            if (r1 == 0) goto L97
            int r3 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.Messages_gKt
            int r3 = r3 + 95
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L1e
            int r3 = r1.IsEnabledMessageCompanion()
            r4 = 9
            int r4 = r4 / 0
            if (r3 > 0) goto L25
            goto L24
        L1e:
            int r3 = r1.IsEnabledMessageCompanion()
            if (r3 > 0) goto L25
        L24:
            r1 = r2
        L25:
            if (r1 == 0) goto L97
            android.view.ViewParent r1 = r7.getParent()
            r3 = 1
            r1.requestDisallowInterceptTouchEvent(r3)
            java.util.List r1 = r7.getXPoints()
            int r1 = FlutterError(r1, r8)
            r7.getScrubListener()
            r7.getScrubLineChangeListener()
            java.lang.Integer r4 = r7.ArtificialStackFrames()
            if (r4 == 0) goto L59
            int r5 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.Messages_gKt
            int r5 = r5 + 27
            int r6 = r5 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L55
            int r4 = r4.intValue()
            if (r1 == r4) goto L6c
            goto L59
        L55:
            r4.intValue()
            throw r2
        L59:
            r7.getScrubIndexListener()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7.ColorUtilsCompanion(r1)
            int r1 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.Messages_gKt
            int r1 = r1 + 73
            int r4 = r1 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion = r4
            int r1 = r1 % r0
        L6c:
            r7.FlutterError(r8)
            boolean r1 = r7.getClipOnScrub()
            if (r1 == 0) goto L97
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 <= 0) goto L97
            int r1 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.Messages_gKt
            int r1 = r1 + r3
            int r3 = r1 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L8d
            android.graphics.RectF r1 = r7.WakelockPlusApiCodec()
            float r1 = r1.right
            float r8 = r8 * r1
            goto L94
        L8d:
            android.graphics.RectF r1 = r7.WakelockPlusApiCodec()
            float r1 = r1.right
            float r8 = r8 / r1
        L94:
            r7.setClipAmountValue(r8)
        L97:
            int r8 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion
            int r8 = r8 + 45
            int r1 = r8 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.Messages_gKt = r1
            int r8 = r8 % r0
            if (r8 == 0) goto La3
            return
        La3:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.multipleline.MultipleLineChartView.IsEnabledMessage(float):void");
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartView, br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        getScrubEndListener();
        ICustomTabsCallback().reset();
        getScrubListener();
        getScrubIndexListener();
        setClipAmountValue(1.0f);
        invalidate();
        int i4 = IsEnabledMessageCompanion + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartView, br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        getScrubStartListener();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 113;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    public final MultipleLineChartAdapter getMultipleAdapter() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        MultipleLineChartAdapter multipleLineChartAdapter = this.multipleAdapter;
        int i5 = i3 + 123;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return multipleLineChartAdapter;
        }
        throw null;
    }

    public final List<Integer> getColorList() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.colorList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Integer> getCircleIndices() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.circleIndices;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<Integer> getCircleColorList() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<Integer> list = this.circleColorList;
        int i4 = i3 + 65;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return list;
    }

    public final List<Integer> getAttrColorList() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<Integer> list = this.attrColorList;
        int i5 = i3 + 21;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    private final void IEngagementSignalsCallbackStubProxy() {
        FlutterError(zzct.ColorUtils(), -729515401, 729515403, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this});
    }

    private final void IEngagementSignalsCallback() {
        FlutterError(zzct.ColorUtils(), -1865093171, 1865093171, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this});
    }

    private final void IEngagementSignalsCallbackDefault() {
        FlutterError(zzct.ColorUtils(), -1755500166, 1755500167, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this});
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultipleLineChartView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultipleLineChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }
}
