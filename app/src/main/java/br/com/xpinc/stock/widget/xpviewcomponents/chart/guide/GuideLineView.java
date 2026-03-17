package br.com.xpinc.stock.widget.xpviewcomponents.chart.guide;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u001aR*\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010'\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R*\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00101\u001a\u00020*2\u0006\u0010 \u001a\u00020*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R*\u00104\u001a\u00020*2\u0006\u0010 \u001a\u00020*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R.\u00108\u001a\u0004\u0018\u0001072\b\u0010 \u001a\u0004\u0018\u0001078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010\u0011\u001a\u00020>8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010?R\u0014\u0010\u0015\u001a\u00020@8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020@0C8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010A\u001a\u00020>8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bF\u0010?R\u0014\u0010J\u001a\u00020G8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010F\u001a\u00020G8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010IR\u0018\u0010D\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u0010MR\u0014\u0010H\u001a\u00020O8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010P"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "value", "guideColor", "I", "getGuideColor", "()I", "setGuideColor", "(I)V", "subtitleColor", "getSubtitleColor", "setSubtitleColor", "", "guideWidth", CoreConstants.Wrapper.Type.FLUTTER, "getGuideWidth", "()F", "setGuideWidth", "(F)V", "verticalGuideMargin", "getVerticalGuideMargin", "setVerticalGuideMargin", "horizontalGuideMargin", "getHorizontalGuideMargin", "setHorizontalGuideMargin", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineAdapter;", "adapter", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineAdapter;", "getAdapter", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineAdapter;", "setAdapter", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineAdapter;)V", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "Landroid/graphics/Path;", "ColorUtils", "Landroid/graphics/Path;", "", "Messages_gKt", "Ljava/util/List;", "WakelockPlusApi", "Landroid/graphics/RectF;", "ToggleMessage", "Landroid/graphics/RectF;", "FlutterError", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineView$dataSetObserver$1;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineView$dataSetObserver$1;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GuideLineView extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Path IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ScaleHelper ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RectF WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final GuideLineView$dataSetObserver$1 ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<Path> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RectF FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Paint ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private ScaleHelper Messages_gKt;
    private GuideLineAdapter adapter;
    private int guideColor;
    private float guideWidth;
    private float horizontalGuideMargin;
    private int subtitleColor;
    private float verticalGuideMargin;

    public static final /* synthetic */ void ColorUtilsCompanion(GuideLineView guideLineView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        guideLineView.ColorUtilsCompanion();
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setGuideColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        this.guideColor = i;
        invalidate();
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSubtitleColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        this.subtitleColor = i;
        invalidate();
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setGuideWidth(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.guideWidth = f;
        invalidate();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setVerticalGuideMargin(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.verticalGuideMargin = f;
        invalidate();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setHorizontalGuideMargin(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.horizontalGuideMargin = f;
        invalidate();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAdapter(GuideLineAdapter guideLineAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.adapter = guideLineAdapter;
        if (guideLineAdapter != null) {
            guideLineAdapter.ColorUtils(this.ToggleMessage);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView$dataSetObserver$1] */
    public GuideLineView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new ArrayList();
        this.ColorUtils = new Paint();
        this.FlutterError = new RectF();
        this.WakelockPlusApi = new RectF();
        this.ToggleMessage = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 115;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                super.onChanged();
                GuideLineView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = ColorUtils + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    int i3 = IsEnabledMessage + 93;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 83 / 0;
                        return;
                    }
                    return;
                }
                super.onInvalidated();
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                throw null;
            }
        };
        IsEnabledMessageCompanion(context, null, R.attr.ColorUtilsCompanion, R.style.IsEnabledMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView$dataSetObserver$1] */
    public GuideLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new ArrayList();
        this.ColorUtils = new Paint();
        this.FlutterError = new RectF();
        this.WakelockPlusApi = new RectF();
        this.ToggleMessage = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 115;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                super.onChanged();
                GuideLineView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = ColorUtils + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    int i3 = IsEnabledMessage + 93;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 83 / 0;
                        return;
                    }
                    return;
                }
                super.onInvalidated();
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                throw null;
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, R.attr.ColorUtilsCompanion, R.style.IsEnabledMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView$dataSetObserver$1] */
    public GuideLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new ArrayList();
        this.ColorUtils = new Paint();
        this.FlutterError = new RectF();
        this.WakelockPlusApi = new RectF();
        this.ToggleMessage = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 115;
                IsEnabledMessage = i22 % 128;
                int i3 = i22 % 2;
                super.onChanged();
                GuideLineView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = ColorUtils + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 119;
                IsEnabledMessage = i22 % 128;
                if (i22 % 2 == 0) {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    int i3 = IsEnabledMessage + 93;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 83 / 0;
                        return;
                    }
                    return;
                }
                super.onInvalidated();
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                throw null;
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, i, R.style.IsEnabledMessage);
    }

    private final void IsEnabledMessageCompanion(Context p0, AttributeSet p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, p2, p3);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setGuideColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserServiceCallbackImpl, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        setSubtitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatSearchCallback, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        setGuideWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatServiceBinderWrapper, getResources().getDimension(R.dimen.ColorUtils)));
        setVerticalGuideMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatSearchResultReceiver, getResources().getDimension(R.dimen.WakelockPlusApiCompanioncodec2)));
        setHorizontalGuideMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatSubscription, getResources().getDimension(R.dimen.FlutterError)));
        typedArrayObtainStyledAttributes.recycle();
        this.IsEnabledMessageCompanion.setStyle(Paint.Style.FILL_AND_STROKE);
        this.IsEnabledMessageCompanion.setColor(this.guideColor);
        this.IsEnabledMessageCompanion.setStrokeWidth(this.guideWidth);
        this.IsEnabledMessageCompanion.setStrokeCap(Paint.Cap.SQUARE);
        this.ColorUtils.setAntiAlias(true);
        this.ColorUtils.setColor(this.subtitleColor);
        this.ColorUtils.setStyle(Paint.Style.FILL);
        this.ColorUtils.setTextSize(getResources().getDimension(R.dimen.WakelockPlusApiCompanionExternalSyntheticLambda0));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            this.IsEnabledMessage.reset();
            this.ColorUtilsCompanion.clear();
            throw null;
        }
        this.IsEnabledMessage.reset();
        this.ColorUtilsCompanion.clear();
        GuideLineAdapter guideLineAdapter = this.adapter;
        if (guideLineAdapter != null) {
            float fColorUtilsCompanion = (this.WakelockPlusApi.bottom / guideLineAdapter.ColorUtilsCompanion()) / 2.0f;
            GuideLineAdapter guideLineAdapter2 = guideLineAdapter;
            this.Messages_gKt = new ScaleHelper(guideLineAdapter2, this.FlutterError, this.guideWidth, false);
            this.ToggleMessageCompanion = new ScaleHelper(guideLineAdapter2, this.WakelockPlusApi, this.guideWidth, false);
            Path path = this.IsEnabledMessage;
            int iIsEnabledMessageCompanion = guideLineAdapter.IsEnabledMessageCompanion();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            for (int i6 = 1; i6 < iIsEnabledMessageCompanion + 1; i6++) {
                int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
                int i8 = i7 % 2;
                ScaleHelper scaleHelper = this.Messages_gKt;
                Intrinsics.checkNotNull(scaleHelper);
                path.moveTo(scaleHelper.FlutterError(GuideLineAdapter.ColorUtils(i6)), this.FlutterError.bottom);
                ScaleHelper scaleHelper2 = this.Messages_gKt;
                Intrinsics.checkNotNull(scaleHelper2);
                path.lineTo(scaleHelper2.FlutterError(GuideLineAdapter.ColorUtils(i6)), this.FlutterError.top);
            }
            int iColorUtilsCompanion = guideLineAdapter.ColorUtilsCompanion();
            int i9 = 0;
            while (i9 < iColorUtilsCompanion) {
                float f = this.FlutterError.left;
                ScaleHelper scaleHelper3 = this.ToggleMessageCompanion;
                Intrinsics.checkNotNull(scaleHelper3);
                float fIsEnabledMessageCompanion = scaleHelper3.IsEnabledMessageCompanion(guideLineAdapter.IsEnabledMessage(i9));
                float f2 = this.WakelockPlusApi.right;
                ScaleHelper scaleHelper4 = this.ToggleMessageCompanion;
                Intrinsics.checkNotNull(scaleHelper4);
                path.addRect(f, fIsEnabledMessageCompanion, f2, scaleHelper4.IsEnabledMessageCompanion(guideLineAdapter.IsEnabledMessage(i9)) - this.guideWidth, Path.Direction.CW);
                Path path2 = new Path();
                Rect rect = new Rect();
                this.ColorUtils.getTextBounds(guideLineAdapter.IsEnabledMessageCompanion(i9), 0, guideLineAdapter.IsEnabledMessageCompanion(i9).length() - 1, rect);
                float f3 = this.WakelockPlusApi.right;
                float fMeasureText = this.ColorUtils.measureText(guideLineAdapter.IsEnabledMessageCompanion(i9));
                ScaleHelper scaleHelper5 = this.ToggleMessageCompanion;
                Intrinsics.checkNotNull(scaleHelper5);
                float fIsEnabledMessageCompanion2 = scaleHelper5.IsEnabledMessageCompanion(guideLineAdapter.IsEnabledMessage(i9));
                float f4 = rect.top / i;
                float f5 = this.WakelockPlusApi.right;
                ScaleHelper scaleHelper6 = this.ToggleMessageCompanion;
                Intrinsics.checkNotNull(scaleHelper6);
                path2.addRect(f3 - fMeasureText, fIsEnabledMessageCompanion2 - (f4 + fColorUtilsCompanion), f5, scaleHelper6.IsEnabledMessageCompanion(guideLineAdapter.IsEnabledMessage(i9)), Path.Direction.CW);
                this.ColorUtilsCompanion.add(path2);
                i9++;
                i = 2;
            }
        }
        invalidate();
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.set(getPaddingStart(), getPaddingTop(), (getWidth() - getPaddingEnd()) - this.horizontalGuideMargin, getHeight() - getPaddingBottom());
        this.WakelockPlusApi.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.reset();
        invalidate();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = 0;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
        }
        super.onDraw(p0);
        p0.drawPath(this.IsEnabledMessage, this.IsEnabledMessageCompanion);
        for (Object obj : this.ColorUtilsCompanion) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Path path = (Path) obj;
            GuideLineAdapter guideLineAdapter = this.adapter;
            p0.drawTextOnPath((guideLineAdapter == null || (strIsEnabledMessageCompanion = guideLineAdapter.IsEnabledMessageCompanion(i3)) == null) ? "" : strIsEnabledMessageCompanion, path, 0.0f, 0.0f, this.ColorUtils);
            i3++;
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            IsEnabledMessage();
            ColorUtilsCompanion();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onSizeChanged(p0, p1, p2, p3);
        IsEnabledMessage();
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        IsEnabledMessage();
        ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineView;", "p0", "", "", "p1", "", "p2", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/guide/GuideLineView;Ljava/util/List;Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @BindingAdapter(requireAll = true, value = {"guideValues", "guideVerticalLines"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(GuideLineView p0, List<String> p1, Integer p2) {
            GuideLineAdapter adapter;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null || (adapter = p0.getAdapter()) == null) {
                return;
            }
            int i2 = FlutterError;
            int i3 = i2 + 93;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int iIntValue = 0;
            if (p2 != null) {
                int i5 = i2 + 115;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 6 / 0;
                    iIntValue = p2.intValue();
                } else {
                    iIntValue = p2.intValue();
                }
            }
            adapter.FlutterError(iIntValue, p1);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final float getVerticalGuideMargin() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.verticalGuideMargin;
        }
        throw null;
    }

    public final int getSubtitleColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.subtitleColor;
        if (i3 == 0) {
            int i5 = 68 / 0;
        }
        return i4;
    }

    public final float getHorizontalGuideMargin() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        float f = this.horizontalGuideMargin;
        int i5 = i3 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getGuideWidth() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        float f = this.guideWidth;
        int i5 = i2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return f;
    }

    public final int getGuideColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.guideColor;
        int i6 = i2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final GuideLineAdapter getAdapter() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.adapter;
        }
        throw null;
    }

    @BindingAdapter(requireAll = true, value = {"guideValues", "guideVerticalLines"})
    @JvmStatic
    public static final void setMaxlengthAdapterMaxLength(GuideLineView guideLineView, List<String> list, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(guideLineView, list, num);
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
