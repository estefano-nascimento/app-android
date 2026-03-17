package br.com.xp.components.chart.multipleline;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import br.com.xp.components.chart.line.LineChartView;
import br.com.xp.components.chart.listener.OnScrubEndListener;
import br.com.xp.components.chart.listener.OnScrubIndexChangeListener;
import br.com.xp.components.chart.listener.OnScrubListener;
import br.com.xp.components.chart.listener.OnScrubStartListener;
import br.com.xp.components.chart.listener.ScrubLineChangeListener;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import br.com.xpinc.finance.transference.ted.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010!J/\u0010\"\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\"\u0010#J/\u0010(\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010#J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020)2\u0006\u0010\r\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0017J\u000f\u0010,\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010\u0017R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R.\u00103\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001018\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0014\u0010/\u001a\u0002098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010:"}, d2 = {"Lbr/com/xp/components/chart/multipleline/MultipleLineChartView;", "Lbr/com/xp/components/chart/line/LineChartView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "IsEnabledMessage", "(Landroid/content/res/TypedArray;)V", "IEngagementSignalsCallback_Parcel", "()V", "IEngagementSignalsCallbackStub", "IPostMessageServiceDefault", "IEngagementSignalsCallbackStubProxy", "ICustomTabsServiceStub", "IPostMessageService", "IPostMessageServiceStub", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "(I)I", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "", "FlutterError", "(F)V", "ColorUtils", "Ljava/util/ArrayList;", "Landroid/graphics/Path;", "ColorUtilsCompanion", "Ljava/util/ArrayList;", "Lbr/com/xp/components/chart/multipleline/MultipleLineChartAdapter;", "adapter", "multipleAdapter", "Lbr/com/xp/components/chart/multipleline/MultipleLineChartAdapter;", "getMultipleAdapter", "()Lbr/com/xp/components/chart/multipleline/MultipleLineChartAdapter;", "setMultipleAdapter", "(Lbr/com/xp/components/chart/multipleline/MultipleLineChartAdapter;)V", "Lbr/com/xp/components/chart/multipleline/MultipleLineChartView$dataSetObserver$1;", "Lbr/com/xp/components/chart/multipleline/MultipleLineChartView$dataSetObserver$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartView extends LineChartView {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ArrayList<Path> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MultipleLineChartView$dataSetObserver$1 ColorUtilsCompanion;
    private MultipleLineChartAdapter multipleAdapter;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i4);
        int i9 = (~(i5 | i2)) | i8;
        int i10 = (~(i2 | (~i4))) | (~((~i5) | i7)) | i8;
        int i11 = i7 | i5 | i4;
        int i12 = i5 + i4 + i + (1050315579 * i6) + (2086215248 * i3);
        int i13 = i12 * i12;
        int i14 = (i5 * (-1156115713)) + 1671168000 + ((-1156115713) * i4) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i) + ((-1303117824) * i6) + (314572800 * i3) + (431423488 * i13);
        int i15 = ((i5 * (-961373039)) - 1316831794) + (i4 * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i * (-961372049)) + (i6 * 755842709) + (i3 * (-1858722640)) + (i13 * (-2040987648));
        int i16 = i14 + (i15 * i15 * 1361641472);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public static final /* synthetic */ void access$clearData(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.ColorUtilsCompanion();
        int i4 = ColorUtils + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
    }

    public static final /* synthetic */ void access$doPathAnimation(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.FlutterError();
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$populateMultiplePaths(MultipleLineChartView multipleLineChartView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.IPostMessageServiceStub();
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
    }

    public final void setMultipleAdapter(MultipleLineChartAdapter multipleLineChartAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MultipleLineChartAdapter multipleLineChartAdapter2 = this.multipleAdapter;
        if (multipleLineChartAdapter2 != null) {
            int i4 = i2 + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            multipleLineChartAdapter2.ColorUtils(this.ColorUtilsCompanion);
            int i6 = IsEnabledMessageCompanion + 87;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        this.multipleAdapter = multipleLineChartAdapter;
        if (multipleLineChartAdapter != null) {
            multipleLineChartAdapter.FlutterError(this.ColorUtilsCompanion);
        }
        IPostMessageServiceStub();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xp.components.chart.multipleline.MultipleLineChartView$dataSetObserver$1] */
    public MultipleLineChartView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xp.components.chart.multipleline.MultipleLineChartView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 9;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    MultipleLineChartView.access$populateMultiplePaths(this.IsEnabledMessage);
                    if (this.IsEnabledMessage.getChartAnimator() != null) {
                        MultipleLineChartView.access$doPathAnimation(this.IsEnabledMessage);
                    }
                    int i3 = ColorUtilsCompanion + 77;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                super.onChanged();
                MultipleLineChartView.access$populateMultiplePaths(this.IsEnabledMessage);
                this.IsEnabledMessage.getChartAnimator();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 83;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                MultipleLineChartView.access$clearData(this.IsEnabledMessage);
                int i4 = ColorUtils + 17;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        IsEnabledMessageCompanion(context, null, R.attr.ColorUtilsCompanion, R.style.IsEnabledMessageCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xp.components.chart.multipleline.MultipleLineChartView$dataSetObserver$1] */
    public MultipleLineChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xp.components.chart.multipleline.MultipleLineChartView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 9;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    MultipleLineChartView.access$populateMultiplePaths(this.IsEnabledMessage);
                    if (this.IsEnabledMessage.getChartAnimator() != null) {
                        MultipleLineChartView.access$doPathAnimation(this.IsEnabledMessage);
                    }
                    int i3 = ColorUtilsCompanion + 77;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                super.onChanged();
                MultipleLineChartView.access$populateMultiplePaths(this.IsEnabledMessage);
                this.IsEnabledMessage.getChartAnimator();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 83;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                MultipleLineChartView.access$clearData(this.IsEnabledMessage);
                int i4 = ColorUtils + 17;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, R.attr.ColorUtilsCompanion, R.style.IsEnabledMessageCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xp.components.chart.multipleline.MultipleLineChartView$dataSetObserver$1] */
    public MultipleLineChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xp.components.chart.multipleline.MultipleLineChartView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = ColorUtilsCompanion + 9;
                ColorUtils = i22 % 128;
                if (i22 % 2 != 0) {
                    super.onChanged();
                    MultipleLineChartView.access$populateMultiplePaths(this.IsEnabledMessage);
                    if (this.IsEnabledMessage.getChartAnimator() != null) {
                        MultipleLineChartView.access$doPathAnimation(this.IsEnabledMessage);
                    }
                    int i3 = ColorUtilsCompanion + 77;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                super.onChanged();
                MultipleLineChartView.access$populateMultiplePaths(this.IsEnabledMessage);
                this.IsEnabledMessage.getChartAnimator();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 83;
                ColorUtilsCompanion = i22 % 128;
                int i3 = i22 % 2;
                super.onInvalidated();
                MultipleLineChartView.access$clearData(this.IsEnabledMessage);
                int i4 = ColorUtils + 17;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, i, R.style.IsEnabledMessageCompanion);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(android.content.Context r5, android.util.AttributeSet r6, int r7, int r8) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.chart.multipleline.MultipleLineChartView.ColorUtils
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xp.components.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L2a
            int[] r1 = br.com.xp.xpviewcomponents.R.styleable.MediaControllerCompatMediaControllerImpl
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r1, r7, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            r4.IsEnabledMessage(r5)
            r4.IEngagementSignalsCallback_Parcel()
            r4.setLayerType(r0, r2)
            boolean r5 = r4.IsEnabledMessageCompanion()
            if (r5 == 0) goto L4c
            goto L42
        L2a:
            int[] r1 = br.com.xp.xpviewcomponents.R.styleable.MediaControllerCompatMediaControllerImpl
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r1, r7, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            r4.IsEnabledMessage(r5)
            r4.IEngagementSignalsCallback_Parcel()
            r4.setLayerType(r0, r2)
            boolean r5 = r4.IsEnabledMessageCompanion()
            if (r5 == 0) goto L4c
        L42:
            br.com.xp.components.chart.line.LineChartAnimator r5 = new br.com.xp.components.chart.line.LineChartAnimator
            r5.<init>()
            br.com.xp.components.chart.animation.ChartAnimator r5 = (br.com.xp.components.chart.animation.ChartAnimator) r5
            r4.setChartAnimator(r5)
        L4c:
            int r5 = br.com.xp.components.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion
            int r5 = r5 + 119
            int r6 = r5 % 128
            br.com.xp.components.chart.multipleline.MultipleLineChartView.ColorUtils = r6
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.multipleline.MultipleLineChartView.IsEnabledMessageCompanion(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    private final void IsEnabledMessage(TypedArray p0) {
        int i = 2 % 2;
        int i2 = R.styleable.MediaControllerCompatTransportControlsBase;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        int i3 = 0;
        setLineColor(p0.getColor(i2, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
        int i4 = R.styleable.MediaControllerCompatTransportControlsApi24;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        IsEnabledMessage(p0.getColor(i4, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
        setLineWidth(p0.getDimension(R.styleable.MediaControllerCompatTransportControlsApi29, getResources().getDimension(R.dimen.ColorUtilsCompanion)));
        ColorUtilsCompanion(p0.getDimension(R.styleable.MediaControllerCompatTransportControls, 0.0f));
        int i5 = R.styleable.MediaControllerCompatMediaControllerImplBase;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        setBaseLineColor(p0.getColor(i5, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context3, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
        IsEnabledMessageCompanion(p0.getDimension(R.styleable.MediaControllerCompatPlaybackInfo, 0.0f));
        setScrubEnabled(p0.getBoolean(R.styleable.MediaSessionCompat, true));
        int i6 = R.styleable.MediaSessionCompat1;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "");
        setScrubLineColor(p0.getColor(i6, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context4, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
        setScrubLineWidth(p0.getDimension(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, getLineWidth()));
        FlutterError(p0.getBoolean(R.styleable.MediaControllerCompatTransportControlsApi21, false));
        int i7 = R.styleable.MediaControllerCompatTransportControlsApi23;
        if (p0.getBoolean(R.styleable.MediaControllerCompatMediaControllerImplApi29, false)) {
            int i8 = IsEnabledMessageCompanion + 83;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            i3 = 2;
        }
        ColorUtilsCompanion(p0.getInt(i7, i3));
        p0.recycle();
        int i10 = ColorUtils + 117;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private final void IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = R.animator.FlutterError();
        IsEnabledMessageCompanion(R.animator.FlutterError(), iFlutterError, R.animator.FlutterError(), 1581389911, new Object[]{this}, -1581389910, R.animator.FlutterError());
        IPostMessageServiceDefault();
        int iFlutterError2 = R.animator.FlutterError();
        IsEnabledMessageCompanion(R.animator.FlutterError(), iFlutterError2, R.animator.FlutterError(), -2103064220, new Object[]{this}, 2103064220, R.animator.FlutterError());
        ICustomTabsServiceStub();
        IPostMessageService();
        int i4 = ColorUtils + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        MultipleLineChartView multipleLineChartView = (MultipleLineChartView) objArr[0];
        int i = 2 % 2;
        multipleLineChartView.ICustomTabsServiceDefault().setStyle(Paint.Style.STROKE);
        multipleLineChartView.ICustomTabsServiceDefault().setColor(multipleLineChartView.getLineColor());
        multipleLineChartView.ICustomTabsServiceDefault().setStrokeWidth(multipleLineChartView.getLineWidth());
        multipleLineChartView.ICustomTabsServiceDefault().setStrokeMiter(2.0f);
        multipleLineChartView.ICustomTabsServiceDefault().setStrokeCap(Paint.Cap.SQUARE);
        multipleLineChartView.ICustomTabsServiceDefault().setPathEffect(new CornerPathEffect(0.0f));
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private final void IPostMessageServiceDefault() {
        int i = 2 % 2;
        ColorUtilsCompanion(new Paint(ICustomTabsServiceDefault()));
        ICustomTabsCallbackStub().setStrokeWidth(2.0f);
        ICustomTabsCallbackStub().setColor(-7829368);
        ICustomTabsCallbackStub().setPathEffect(new CornerPathEffect(0.0f));
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        MultipleLineChartView multipleLineChartView = (MultipleLineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartView.ICustomTabsCallbackStubProxy().set(multipleLineChartView.ICustomTabsServiceDefault());
        multipleLineChartView.ICustomTabsCallbackStubProxy().setColor(multipleLineChartView.WakelockPlusApiCompanionExternalSyntheticLambda1());
        multipleLineChartView.ICustomTabsCallbackStubProxy().setStyle(Paint.Style.FILL);
        multipleLineChartView.ICustomTabsCallbackStubProxy().setStrokeWidth(0.0f);
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return null;
    }

    private final void ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion().setStyle(Paint.Style.STROKE);
        WakelockPlusApiCompanion().setColor(getBaseLineColor());
        WakelockPlusApiCompanion().setStrokeWidth(Messages_gKt());
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IPostMessageService() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            _CREATION().setStyle(Paint.Style.STROKE);
            _CREATION().setStrokeWidth(getScrubLineWidth());
            _CREATION().setColor(getScrubLineColor());
            _CREATION().setStrokeCap(Paint.Cap.ROUND);
            int i3 = 24 / 0;
            return;
        }
        _CREATION().setStyle(Paint.Style.STROKE);
        _CREATION().setStrokeWidth(getScrubLineWidth());
        _CREATION().setColor(getScrubLineColor());
        _CREATION().setStrokeCap(Paint.Cap.ROUND);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IPostMessageServiceStub() {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.multipleline.MultipleLineChartView.IPostMessageServiceStub():void");
    }

    @Override // br.com.xp.components.chart.line.LineChartView, android.view.View
    public final void onDraw(Canvas p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.drawPath(WakelockPlusApi(), WakelockPlusApiCompanion());
        if (WakelockPlusApiCompanioncodec2() != 0) {
            p0.drawPath(CoroutineDebuggingKt(), ICustomTabsCallbackStubProxy());
        }
        if (ToggleMessage() < 1.0f) {
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            p0.save();
            p0.clipRect(_BOUNDARY());
            p0.drawPath(CoroutineDebuggingKt(), ICustomTabsCallbackStub());
            p0.restore();
            p0.clipRect(ToggleMessageCompanion());
            int i4 = ColorUtils + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        CoroutineDebuggingKt().reset();
        int size = this.IsEnabledMessageCompanion.size();
        for (int i6 = 0; i6 < size; i6++) {
            int i7 = ColorUtils + 103;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            CoroutineDebuggingKt().addPath(this.IsEnabledMessageCompanion.get(i6));
            ICustomTabsServiceDefault().setColor(IsEnabledMessageCompanion(i6));
            p0.drawPath(this.IsEnabledMessageCompanion.get(i6), ICustomTabsServiceDefault());
        }
        p0.drawPath(ICustomTabsCallback(), _CREATION());
    }

    private final int IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.ICustomTabsCallbackStub)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        if (p0 == 1) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.ICustomTabsService)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        int i4 = i2 + 75;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        if (i4 % 2 == 0 ? p0 == 2 : p0 == 3) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context3, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanioncodec2)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        int i6 = i5 + 51;
        int i7 = i6 % 128;
        ColorUtils = i7;
        if (i6 % 2 != 0 ? p0 == 3 : p0 == 5) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context4, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        int i8 = i7 + 63;
        int i9 = i8 % 128;
        IsEnabledMessageCompanion = i9;
        if (i8 % 2 == 0 ? p0 == 4 : p0 == 2) {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "");
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context5, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCodec)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        if (p0 == 5) {
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "");
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context6, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApi)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        int i10 = i9 + 3;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "");
        int iIntValue = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context7, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.ICustomTabsService)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        int i12 = ColorUtils + 77;
        IsEnabledMessageCompanion = i12 % 128;
        int i13 = i12 % 2;
        return iIntValue;
    }

    @Override // br.com.xp.components.chart.line.LineChartView, android.view.View
    public final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(p0, p1, p2, p3);
        IPostMessageServiceStub();
        int i4 = ColorUtils + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.components.chart.line.LineChartView, android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        IPostMessageServiceStub();
        int i4 = ColorUtils + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MultipleLineChartView multipleLineChartView = (MultipleLineChartView) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        MultipleLineChartAdapter multipleLineChartAdapter = multipleLineChartView.multipleAdapter;
        if (multipleLineChartAdapter != null) {
            if (multipleLineChartAdapter.ColorUtilsCompanion() <= 0) {
                multipleLineChartAdapter = null;
            }
            if (multipleLineChartAdapter != null) {
                int i2 = IsEnabledMessageCompanion + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                multipleLineChartView.getParent().requestDisallowInterceptTouchEvent(true);
                int iIsEnabledMessage = IsEnabledMessage(multipleLineChartView.getXPoints(), fFloatValue);
                OnScrubListener scrubListener = multipleLineChartView.getScrubListener();
                if (scrubListener != null) {
                    int i4 = IsEnabledMessageCompanion + 111;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    scrubListener.onScrubbed(iIsEnabledMessage);
                }
                ScrubLineChangeListener scrubLineChangeListener = multipleLineChartView.getScrubLineChangeListener();
                if (scrubLineChangeListener != null) {
                    scrubLineChangeListener.onScrubLineChange(fFloatValue);
                    int i6 = ColorUtils + 9;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
                Integer numWakelockPlusApiCompanionExternalSyntheticLambda0 = multipleLineChartView.WakelockPlusApiCompanionExternalSyntheticLambda0();
                if (numWakelockPlusApiCompanionExternalSyntheticLambda0 == null || iIsEnabledMessage != numWakelockPlusApiCompanionExternalSyntheticLambda0.intValue()) {
                    OnScrubIndexChangeListener scrubIndexListener = multipleLineChartView.getScrubIndexListener();
                    if (scrubIndexListener != null) {
                        int i8 = ColorUtils + 123;
                        IsEnabledMessageCompanion = i8 % 128;
                        if (i8 % 2 != 0) {
                            scrubIndexListener.onScrubIndexChange(Integer.valueOf(iIsEnabledMessage));
                            throw null;
                        }
                        scrubIndexListener.onScrubIndexChange(Integer.valueOf(iIsEnabledMessage));
                    }
                    multipleLineChartView.IsEnabledMessageCompanion(Integer.valueOf(iIsEnabledMessage));
                    int i9 = IsEnabledMessageCompanion + 119;
                    ColorUtils = i9 % 128;
                    int i10 = i9 % 2;
                }
                multipleLineChartView.IsEnabledMessage(fFloatValue);
                if (multipleLineChartView.getClipOnScrub() && fFloatValue > 1.0f) {
                    multipleLineChartView.setClipAmountValue(fFloatValue / multipleLineChartView.ArtificialStackFrames().right);
                    int i11 = IsEnabledMessageCompanion + 23;
                    ColorUtils = i11 % 128;
                    int i12 = i11 % 2;
                }
            }
        }
        return null;
    }

    @Override // br.com.xp.components.chart.line.LineChartView, br.com.xp.components.chart.helper.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OnScrubEndListener scrubEndListener = getScrubEndListener();
        if (scrubEndListener != null) {
            int i4 = ColorUtils + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            scrubEndListener.onScrubEnd();
            int i6 = ColorUtils + 123;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        ICustomTabsCallback().reset();
        OnScrubListener scrubListener = getScrubListener();
        if (scrubListener != null) {
            scrubListener.onScrubbed(-1);
        }
        OnScrubIndexChangeListener scrubIndexListener = getScrubIndexListener();
        if (scrubIndexListener != null) {
            scrubIndexListener.onScrubIndexChange(null);
        }
        setClipAmountValue(1.0f);
        invalidate();
    }

    @Override // br.com.xp.components.chart.line.LineChartView, br.com.xp.components.chart.helper.ScrubGestureDetector.ScrubListener
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            getScrubStartListener();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OnScrubStartListener scrubStartListener = getScrubStartListener();
        if (scrubStartListener != null) {
            int i3 = IsEnabledMessageCompanion + 7;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            scrubStartListener.onScrubStart();
        }
    }

    @Override // br.com.xp.components.chart.line.LineChartView, br.com.xp.components.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError(float f) {
        Object[] objArr = {this, Float.valueOf(f)};
        IsEnabledMessageCompanion(R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), 1159829782, objArr, -1159829780, R.animator.FlutterError());
    }

    public final MultipleLineChartAdapter getMultipleAdapter() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        MultipleLineChartAdapter multipleLineChartAdapter = this.multipleAdapter;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return multipleLineChartAdapter;
        }
        throw null;
    }

    private final void IEngagementSignalsCallbackStub() {
        int iFlutterError = R.animator.FlutterError();
        IsEnabledMessageCompanion(R.animator.FlutterError(), iFlutterError, R.animator.FlutterError(), 1581389911, new Object[]{this}, -1581389910, R.animator.FlutterError());
    }

    private final void IEngagementSignalsCallbackStubProxy() {
        int iFlutterError = R.animator.FlutterError();
        IsEnabledMessageCompanion(R.animator.FlutterError(), iFlutterError, R.animator.FlutterError(), -2103064220, new Object[]{this}, 2103064220, R.animator.FlutterError());
    }
}
