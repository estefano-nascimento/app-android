package br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.facetec.sdk.fp;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b#\u0010$J/\u0010)\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010$J\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020*2\u0006\u0010\r\u001a\u00020*H\u0016¢\u0006\u0004\b\u0011\u0010+J\u000f\u0010,\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010\u0017J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0017R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010/R.\u00102\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001008\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010\u0014\u001a\u0002088\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010:"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartView;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "FlutterError", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "IsEnabledMessage", "(Landroid/content/res/TypedArray;)V", "IEngagementSignalsCallbackDefault", "()V", "IEngagementSignalsCallback_Parcel", "IEngagementSignalsCallbackStub", "IPostMessageService", "IEngagementSignalsCallback", "ICustomTabsServiceStubProxy", "IPostMessageServiceDefault", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "ColorUtils", "(I)I", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "", "(FF)V", "ColorUtilsCompanion", "Ljava/util/ArrayList;", "Landroid/graphics/Path;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartAdapter;", "adapter", "multipleAdapter", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartAdapter;", "getMultipleAdapter", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartAdapter;", "setMultipleAdapter", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartAdapter;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartView$dataSetObserver$1;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/multipleline/MultipleLineChartView$dataSetObserver$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartView extends LineChartView {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final ArrayList<Path> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MultipleLineChartView$dataSetObserver$1 IsEnabledMessage;
    private MultipleLineChartAdapter multipleAdapter;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | (~i5) | i2)) | (~(i2 | i6 | i5));
        int i10 = ~i2;
        int i11 = (~(i5 | i6)) | (~(i10 | i5)) | (~(i10 | i6));
        int i12 = i2 + i6 + i3 + (1698977638 * i) + (1466394737 * i4);
        int i13 = i12 * i12;
        int i14 = (((-1250291696) * i2) - 490274816) + ((-1116082190) * i6) + (i8 * (-67104753)) + ((-67104753) * i9) + (67104753 * i11) + ((-1183186944) * i3) + (1553727488 * i) + (1859780608 * i4) + (925827072 * i13);
        int i15 = ((i2 * (-1787956080)) - 1478154965) + (i6 * (-1787955198)) + (i8 * (-441)) + (i9 * (-441)) + (i11 * 441) + (i3 * (-1787955639)) + (i * 552005654) + (i4 * (-2013897159)) + (i13 * (-429457408));
        int i16 = i14 + (i15 * i15 * (-402587648));
        if (i16 == 1) {
            return IsEnabledMessage(objArr);
        }
        int i17 = 0;
        if (i16 == 2) {
            MultipleLineChartView multipleLineChartView = (MultipleLineChartView) objArr[0];
            int i18 = 2 % 2;
            multipleLineChartView.FlutterError(new Paint(multipleLineChartView.ICustomTabsServiceDefault()));
            multipleLineChartView.ICustomTabsCallback_Parcel().setStrokeWidth(2.0f);
            multipleLineChartView.ICustomTabsCallback_Parcel().setColor(-7829368);
            multipleLineChartView.ICustomTabsCallback_Parcel().setPathEffect(new CornerPathEffect(0.0f));
            int i19 = ColorUtilsCompanion + 61;
            Messages_gKt = i19 % 128;
            int i20 = i19 % 2;
            return null;
        }
        MultipleLineChartView multipleLineChartView2 = (MultipleLineChartView) objArr[0];
        TypedArray typedArray = (TypedArray) objArr[1];
        int i21 = 2 % 2;
        int i22 = ColorUtilsCompanion + 11;
        Messages_gKt = i22 % 128;
        int i23 = i22 % 2;
        int i24 = R.styleable.PlaybackStateCompatShuffleMode;
        Context context = multipleLineChartView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        multipleLineChartView2.setLineColor(typedArray.getColor(i24, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanion)));
        int i25 = R.styleable.IResultReceiver;
        Context context2 = multipleLineChartView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        multipleLineChartView2.IsEnabledMessage(typedArray.getColor(i25, ContextExtensionKt.IsEnabledMessageCompanion(context2, R.attr.WakelockPlusApiCompanion)));
        multipleLineChartView2.setLineWidth(typedArray.getDimension(R.styleable.IResultReceiverDefault, multipleLineChartView2.getResources().getDimension(R.dimen.WakelockPlusApi)));
        multipleLineChartView2.IsEnabledMessageCompanion(typedArray.getDimension(R.styleable.PlaybackStateCompatState, 0.0f));
        int i26 = R.styleable.PlaybackStateCompatApi22Impl;
        Context context3 = multipleLineChartView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        multipleLineChartView2.setBaseLineColor(typedArray.getColor(i26, ContextExtensionKt.IsEnabledMessageCompanion(context3, R.attr.WakelockPlusApiCompanion)));
        multipleLineChartView2.IsEnabledMessage(typedArray.getDimension(R.styleable.PlaybackStateCompatCustomAction, 0.0f));
        multipleLineChartView2.setScrubEnabled(typedArray.getBoolean(R.styleable.IResultReceiver2, true));
        int i27 = R.styleable.IResultReceiverStub;
        Context context4 = multipleLineChartView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "");
        multipleLineChartView2.setScrubLineColor(typedArray.getColor(i27, ContextExtensionKt.IsEnabledMessageCompanion(context4, R.attr.WakelockPlusApiCompanion)));
        multipleLineChartView2.setScrubLineWidth(typedArray.getDimension(R.styleable.IResultReceiver_Parcel, multipleLineChartView2.getLineWidth()));
        multipleLineChartView2.IsEnabledMessage(typedArray.getBoolean(R.styleable.PlaybackStateCompatCustomAction1, false));
        int i28 = R.styleable.PlaybackStateCompatMediaKeyAction;
        if (typedArray.getBoolean(R.styleable.PlaybackStateCompatRepeatMode, false)) {
            int i29 = Messages_gKt + 83;
            ColorUtilsCompanion = i29 % 128;
            i17 = i29 % 2 != 0 ? 4 : 2;
        }
        multipleLineChartView2.FlutterError(typedArray.getInt(i28, i17));
        typedArray.recycle();
        return null;
    }

    public static final /* synthetic */ void ColorUtils(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.ColorUtils();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
    }

    public static final /* synthetic */ void FlutterError(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.IPostMessageServiceDefault();
        int i4 = Messages_gKt + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMultipleAdapter(MultipleLineChartAdapter multipleLineChartAdapter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MultipleLineChartAdapter multipleLineChartAdapter2 = this.multipleAdapter;
        if (multipleLineChartAdapter2 != null) {
            multipleLineChartAdapter2.IsEnabledMessageCompanion(this.IsEnabledMessage);
        }
        this.multipleAdapter = multipleLineChartAdapter;
        if (multipleLineChartAdapter != null) {
            int i3 = ColorUtilsCompanion + 79;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            multipleLineChartAdapter.ColorUtils(this.IsEnabledMessage);
            int i5 = Messages_gKt + 117;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        IPostMessageServiceDefault();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView$dataSetObserver$1] */
    public MultipleLineChartView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = new ArrayList<>();
        this.IsEnabledMessage = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView$dataSetObserver$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                super.onChanged();
                MultipleLineChartView.FlutterError(this.FlutterError);
                if (this.FlutterError.getChartAnimator() != null) {
                    MultipleLineChartView.ColorUtils(this.FlutterError);
                    int i2 = IsEnabledMessageCompanion + 81;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                }
                int i4 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                MultipleLineChartView.ColorUtilsCompanion(this.FlutterError);
                int i4 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        FlutterError(context, null, R.attr.FlutterError, R.style.FlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView$dataSetObserver$1] */
    public MultipleLineChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new ArrayList<>();
        this.IsEnabledMessage = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView$dataSetObserver$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                super.onChanged();
                MultipleLineChartView.FlutterError(this.FlutterError);
                if (this.FlutterError.getChartAnimator() != null) {
                    MultipleLineChartView.ColorUtils(this.FlutterError);
                    int i2 = IsEnabledMessageCompanion + 81;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                }
                int i4 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                MultipleLineChartView.ColorUtilsCompanion(this.FlutterError);
                int i4 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        FlutterError(context, attributeSet, R.attr.FlutterError, R.style.FlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView$dataSetObserver$1] */
    public MultipleLineChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new ArrayList<>();
        this.IsEnabledMessage = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView$dataSetObserver$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                super.onChanged();
                MultipleLineChartView.FlutterError(this.FlutterError);
                if (this.FlutterError.getChartAnimator() != null) {
                    MultipleLineChartView.ColorUtils(this.FlutterError);
                    int i22 = IsEnabledMessageCompanion + 81;
                    IsEnabledMessage = i22 % 128;
                    int i3 = i22 % 2;
                }
                int i4 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i22 % 128;
                int i3 = i22 % 2;
                super.onInvalidated();
                MultipleLineChartView.ColorUtilsCompanion(this.FlutterError);
                int i4 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        FlutterError(context, attributeSet, i, R.style.FlutterError);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(android.content.Context r19, android.util.AttributeSet r20, int r21, int r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = 2
            int r6 = r5 % r5
            int r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.Messages_gKt
            int r6 = r6 + 27
            int r7 = r6 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.ColorUtilsCompanion = r7
            int r6 = r6 % r5
            r7 = 0
            r8 = 1
            java.lang.String r9 = ""
            r10 = 0
            if (r6 == 0) goto L53
            int[] r6 = br.com.xpinc.stock.widget.R.styleable.PlaybackStateCompatCustomActionBuilder
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r2, r6, r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r9)
            java.lang.Object[] r14 = new java.lang.Object[r5]
            r14[r10] = r0
            r14[r8] = r1
            int r16 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            int r13 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            int r11 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            int r15 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            r12 = -1391167461(0xffffffffad14781b, float:-8.439495E-12)
            r17 = 1391167461(0x52eb87e5, float:5.0579862E11)
            FlutterError(r11, r12, r13, r14, r15, r16, r17)
            r18.IEngagementSignalsCallbackDefault()
            r1 = 3
            r0.setLayerType(r1, r7)
            boolean r1 = r18.IsEnabledMessageCompanion()
            if (r1 == 0) goto L91
            goto L87
        L53:
            int[] r6 = br.com.xpinc.stock.widget.R.styleable.PlaybackStateCompatCustomActionBuilder
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r2, r6, r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r9)
            java.lang.Object[] r14 = new java.lang.Object[r5]
            r14[r10] = r0
            r14[r8] = r1
            int r16 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            int r13 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            int r11 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            int r15 = com.facetec.sdk.fp.AnonymousClass4.ColorUtils()
            r12 = -1391167461(0xffffffffad14781b, float:-8.439495E-12)
            r17 = 1391167461(0x52eb87e5, float:5.0579862E11)
            FlutterError(r11, r12, r13, r14, r15, r16, r17)
            r18.IEngagementSignalsCallbackDefault()
            r0.setLayerType(r5, r7)
            boolean r1 = r18.IsEnabledMessageCompanion()
            if (r1 == 0) goto L91
        L87:
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAnimator r1 = new br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAnimator
            r1.<init>()
            br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator r1 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator) r1
            r0.setChartAnimator(r1)
        L91:
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.ColorUtilsCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.Messages_gKt = r2
            int r1 = r1 % r5
            if (r1 != 0) goto L9e
            r1 = 7
            int r1 = r1 / r10
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.FlutterError(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    private final void IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback_Parcel();
        int iColorUtils = fp.AnonymousClass4.ColorUtils();
        FlutterError(fp.AnonymousClass4.ColorUtils(), 67460364, fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), iColorUtils, -67460362);
        IPostMessageService();
        IEngagementSignalsCallback();
        ICustomTabsServiceStubProxy();
        int i4 = Messages_gKt + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        ICustomTabsServiceDefault().setStyle(Paint.Style.STROKE);
        ICustomTabsServiceDefault().setColor(getLineColor());
        ICustomTabsServiceDefault().setStrokeWidth(getLineWidth());
        ICustomTabsServiceDefault().setStrokeMiter(2.0f);
        ICustomTabsServiceDefault().setStrokeCap(Paint.Cap.SQUARE);
        ICustomTabsServiceDefault().setPathEffect(new CornerPathEffect(0.0f));
        int i2 = Messages_gKt + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IPostMessageService() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStub().set(ICustomTabsServiceDefault());
        ICustomTabsCallbackStub().setColor(WakelockPlusApiCodec());
        ICustomTabsCallbackStub().setStyle(Paint.Style.FILL);
        ICustomTabsCallbackStub().setStrokeWidth(0.0f);
        int i4 = ColorUtilsCompanion + 23;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi().setStyle(Paint.Style.STROKE);
            WakelockPlusApi().setColor(getBaseLineColor());
            WakelockPlusApi().setStrokeWidth(ToggleMessage());
            int i3 = 74 / 0;
        } else {
            WakelockPlusApi().setStyle(Paint.Style.STROKE);
            WakelockPlusApi().setColor(getBaseLineColor());
            WakelockPlusApi().setStrokeWidth(ToggleMessage());
        }
        int i4 = ColorUtilsCompanion + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            CoroutineDebuggingKt().setStyle(Paint.Style.STROKE);
            CoroutineDebuggingKt().setStrokeWidth(getScrubLineWidth());
            CoroutineDebuggingKt().setColor(getScrubLineColor());
            CoroutineDebuggingKt().setStrokeCap(Paint.Cap.ROUND);
            int i3 = ColorUtilsCompanion + 93;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        CoroutineDebuggingKt().setStyle(Paint.Style.STROKE);
        CoroutineDebuggingKt().setStrokeWidth(getScrubLineWidth());
        CoroutineDebuggingKt().setColor(getScrubLineColor());
        CoroutineDebuggingKt().setStrokeCap(Paint.Cap.ROUND);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IPostMessageServiceDefault() {
        ScaleHelper scaleHelperICustomTabsCallbackDefault;
        int i = 2 % 2;
        MultipleLineChartAdapter multipleLineChartAdapter = this.multipleAdapter;
        if (multipleLineChartAdapter != null) {
            int i2 = ColorUtilsCompanion + 109;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            if (getWidth() == 0 || getHeight() == 0) {
                int i4 = Messages_gKt + 13;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                multipleLineChartAdapter = null;
            }
            if (multipleLineChartAdapter != null) {
                this.ColorUtils.clear();
                ICustomTabsCallback().reset();
                ColorUtilsCompanion(new ScaleHelper(multipleLineChartAdapter, WakelockPlusApiCompanionExternalSyntheticLambda1(), getLineWidth(), ICustomTabsServiceStub()));
                int iIsEnabledMessageCompanion = multipleLineChartAdapter.IsEnabledMessageCompanion();
                for (int i6 = 0; i6 < iIsEnabledMessageCompanion; i6++) {
                    getXPoints().clear();
                    getYPoints().clear();
                    Path path = new Path();
                    int iIsEnabledMessageCompanion2 = multipleLineChartAdapter.IsEnabledMessageCompanion(i6);
                    for (int i7 = 0; i7 < iIsEnabledMessageCompanion2; i7++) {
                        ScaleHelper scaleHelperICustomTabsCallbackDefault2 = ICustomTabsCallbackDefault();
                        if (scaleHelperICustomTabsCallbackDefault2 != null) {
                            float fFlutterError = scaleHelperICustomTabsCallbackDefault2.FlutterError(MultipleLineChartAdapter.ColorUtils(i7));
                            float fIsEnabledMessageCompanion = scaleHelperICustomTabsCallbackDefault2.IsEnabledMessageCompanion(multipleLineChartAdapter.IsEnabledMessage(i6, i7));
                            getXPoints().add(Float.valueOf(fFlutterError));
                            getYPoints().add(Float.valueOf(fIsEnabledMessageCompanion));
                            if (i7 == 0) {
                                path.moveTo(fFlutterError, fIsEnabledMessageCompanion);
                            } else {
                                path.lineTo(fFlutterError, fIsEnabledMessageCompanion);
                            }
                        }
                    }
                    Float fWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
                    if (fWakelockPlusApiCompanioncodec2 != null) {
                        float fFloatValue = fWakelockPlusApiCompanioncodec2.floatValue();
                        ScaleHelper scaleHelperICustomTabsCallbackDefault3 = ICustomTabsCallbackDefault();
                        if (scaleHelperICustomTabsCallbackDefault3 != null) {
                            path.lineTo(scaleHelperICustomTabsCallbackDefault3.FlutterError(multipleLineChartAdapter.IsEnabledMessageCompanion(i6) - 1), fFloatValue);
                            path.lineTo(getPaddingStart(), fFloatValue);
                            path.close();
                        }
                    }
                    WakelockPlusApiCompanion().reset();
                    if (multipleLineChartAdapter.I_() && (scaleHelperICustomTabsCallbackDefault = ICustomTabsCallbackDefault()) != null) {
                        float fIsEnabledMessageCompanion2 = scaleHelperICustomTabsCallbackDefault.IsEnabledMessageCompanion(multipleLineChartAdapter.H_());
                        WakelockPlusApiCompanion().moveTo(0.0f, fIsEnabledMessageCompanion2);
                        WakelockPlusApiCompanion().lineTo(getWidth(), fIsEnabledMessageCompanion2);
                    }
                    this.ColorUtils.add(path);
                }
                invalidate();
            }
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, android.view.View
    public final void onDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.drawPath(WakelockPlusApiCompanion(), WakelockPlusApi());
        if (ArtificialStackFrames() != 0) {
            p0.drawPath(ICustomTabsCallback(), ICustomTabsCallbackStub());
        }
        if (ToggleMessageCompanion() < 1.0f) {
            int i4 = ColorUtilsCompanion + 105;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                p0.save();
                p0.clipRect(_CREATION());
                p0.drawPath(ICustomTabsCallback(), ICustomTabsCallback_Parcel());
                p0.restore();
                p0.clipRect(Messages_gKt());
                throw null;
            }
            p0.save();
            p0.clipRect(_CREATION());
            p0.drawPath(ICustomTabsCallback(), ICustomTabsCallback_Parcel());
            p0.restore();
            p0.clipRect(Messages_gKt());
        }
        ICustomTabsCallback().reset();
        int size = this.ColorUtils.size();
        for (int i5 = 0; i5 < size; i5++) {
            ICustomTabsCallback().addPath(this.ColorUtils.get(i5));
            ICustomTabsServiceDefault().setColor(ColorUtils(i5));
            p0.drawPath(this.ColorUtils.get(i5), ICustomTabsServiceDefault());
        }
        p0.drawPath(_BOUNDARY(), CoroutineDebuggingKt());
    }

    private final int ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0 == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            return br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context, R.color.ArtificialStackFrames);
        }
        if (p0 == 1) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            int iColorUtils = br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context2, R.color.WakelockPlusApiCodec);
            int i5 = ColorUtilsCompanion + 31;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return iColorUtils;
        }
        if (p0 == 2) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            return br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context3, R.color.ToggleMessageCompanion);
        }
        if (p0 == 3) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            return br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context4, R.color.ColorUtils);
        }
        if (p0 == 4) {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "");
            return br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context5, R.color.Messages_gKt);
        }
        if (p0 == 5) {
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "");
            return br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context6, R.color.FlutterError);
        }
        int i7 = i2 + 73;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            Context context7 = getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "");
            return br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context7, R.color.WakelockPlusApiCodec);
        }
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "");
        br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context8, R.color.WakelockPlusApiCodec);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, android.view.View
    public final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            IPostMessageServiceDefault();
            int i3 = ColorUtilsCompanion + 117;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        super.onSizeChanged(p0, p1, p2, p3);
        IPostMessageServiceDefault();
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        IPostMessageServiceDefault();
        int i4 = ColorUtilsCompanion + 63;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView r1 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView) r1
            r2 = 1
            r3 = r8[r2]
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4 = 2
            r8 = r8[r4]
            java.lang.Number r8 = (java.lang.Number) r8
            r8.floatValue()
            int r8 = r4 % r4
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartAdapter r8 = r1.multipleAdapter
            r5 = 0
            if (r8 == 0) goto L96
            int r6 = r8.IsEnabledMessageCompanion()
            if (r6 > 0) goto L24
            r8 = r5
        L24:
            if (r8 == 0) goto L96
            android.view.ViewParent r8 = r1.getParent()
            r8.requestDisallowInterceptTouchEvent(r2)
            java.util.List r8 = r1.getXPoints()
            int r8 = FlutterError(r8, r3)
            br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener r2 = r1.getScrubListener()
            if (r2 == 0) goto L47
            int r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.Messages_gKt
            int r6 = r6 + 123
            int r7 = r6 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.ColorUtilsCompanion = r7
            int r6 = r6 % r4
            r2.ColorUtilsCompanion(r8)
        L47:
            r1.getScrubLineChangeListener()
            java.lang.Integer r2 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0()
            if (r2 == 0) goto L6a
            int r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.Messages_gKt
            int r6 = r6 + 59
            int r7 = r6 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.ColorUtilsCompanion = r7
            int r6 = r6 % r4
            if (r6 == 0) goto L64
            int r2 = r2.intValue()
            r6 = 7
            int r6 = r6 / r0
            if (r8 == r2) goto L74
            goto L6a
        L64:
            int r0 = r2.intValue()
            if (r8 == r0) goto L74
        L6a:
            r1.getScrubIndexListener()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r1.FlutterError(r8)
        L74:
            r1.FlutterError(r3)
            boolean r8 = r1.getClipOnScrub()
            if (r8 == 0) goto L96
            r8 = 1065353216(0x3f800000, float:1.0)
            int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r8 <= 0) goto L96
            int r8 = br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.ColorUtilsCompanion
            int r8 = r8 + 59
            int r0 = r8 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.Messages_gKt = r0
            int r8 = r8 % r4
            android.graphics.RectF r8 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1()
            float r8 = r8.right
            float r3 = r3 / r8
            r1.setClipAmountValue(r3)
        L96:
            int r8 = br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.ColorUtilsCompanion
            int r8 = r8 + 83
            int r0 = r8 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.Messages_gKt = r0
            int r8 = r8 % r4
            if (r8 == 0) goto La2
            return r5
        La2:
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.multipleline.MultipleLineChartView.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        OnScrubEndListener scrubEndListener = getScrubEndListener();
        if (scrubEndListener != null) {
            int i2 = ColorUtilsCompanion + 3;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            scrubEndListener.ColorUtils();
        }
        _BOUNDARY().reset();
        OnScrubListener scrubListener = getScrubListener();
        if (scrubListener != null) {
            int i4 = Messages_gKt + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            scrubListener.ColorUtilsCompanion(-1);
            int i6 = ColorUtilsCompanion + 15;
            Messages_gKt = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 / 4;
            }
        }
        getScrubIndexListener();
        setClipAmountValue(1.0f);
        invalidate();
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OnScrubStartListener scrubStartListener = getScrubStartListener();
        if (scrubStartListener != null) {
            scrubStartListener.IsEnabledMessageCompanion();
            int i4 = ColorUtilsCompanion + 99;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError(float p0, float p1) {
        FlutterError(fp.AnonymousClass4.ColorUtils(), 54841399, fp.AnonymousClass4.ColorUtils(), new Object[]{this, Float.valueOf(p0), Float.valueOf(p1)}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -54841398);
    }

    public final MultipleLineChartAdapter getMultipleAdapter() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.multipleAdapter;
        }
        throw null;
    }

    private final void IsEnabledMessage(TypedArray p0) {
        int iColorUtils = fp.AnonymousClass4.ColorUtils();
        FlutterError(fp.AnonymousClass4.ColorUtils(), -1391167461, fp.AnonymousClass4.ColorUtils(), new Object[]{this, p0}, fp.AnonymousClass4.ColorUtils(), iColorUtils, 1391167461);
    }

    private final void IEngagementSignalsCallbackStub() {
        int iColorUtils = fp.AnonymousClass4.ColorUtils();
        FlutterError(fp.AnonymousClass4.ColorUtils(), 67460364, fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), iColorUtils, -67460362);
    }
}
