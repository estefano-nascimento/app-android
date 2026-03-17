package br.com.xp.xpcharts.chart.guide;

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
import androidx.core.content.ContextCompat;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.scale.ScaleHelper;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0015R*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R*\u0010&\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010,\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R*\u0010/\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010'\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R.\u00103\u001a\u0004\u0018\u0001022\b\u0010\u001b\u001a\u0004\u0018\u0001028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0014\u0010\u0010\u001a\u0002098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010:R\u0014\u0010\u000f\u001a\u00020;8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020;0=8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\f\u001a\u0002098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bA\u0010:R\u0014\u0010\u000e\u001a\u00020B8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010>\u001a\u00020B8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010GR\u0014\u0010C\u001a\u00020I8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010J"}, d2 = {"Lbr/com/xp/xpcharts/chart/guide/GuideLineView;", "Landroid/view/View;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "value", "guideColor", "I", "getGuideColor", "()I", "setGuideColor", "(I)V", "subtitleColor", "getSubtitleColor", "setSubtitleColor", "", "guideWidth", CoreConstants.Wrapper.Type.FLUTTER, "getGuideWidth", "()F", "setGuideWidth", "(F)V", "verticalGuideMargin", "getVerticalGuideMargin", "setVerticalGuideMargin", "horizontalGuideMargin", "getHorizontalGuideMargin", "setHorizontalGuideMargin", "Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;", "adapter", "Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;", "getAdapter", "()Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;", "setAdapter", "(Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;)V", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "", "WakelockPlusApi", "Ljava/util/List;", "ColorUtils", "ToggleMessageCompanion", "Landroid/graphics/RectF;", "Messages_gKt", "Landroid/graphics/RectF;", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "ToggleMessage", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "WakelockPlusApiCompanion", "Lbr/com/xp/xpcharts/chart/guide/GuideLineView$dataSetObserver$1;", "Lbr/com/xp/xpcharts/chart/guide/GuideLineView$dataSetObserver$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GuideLineView extends View {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RectF WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final GuideLineView$dataSetObserver$1 Messages_gKt;
    private final Path FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ScaleHelper WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Paint IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RectF ColorUtilsCompanion;
    private ScaleHelper ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<Path> ColorUtils;
    private GuideLineAdapter adapter;
    private int guideColor;
    private float guideWidth;
    private float horizontalGuideMargin;
    private int subtitleColor;
    private float verticalGuideMargin;

    public static final /* synthetic */ void access$populateGuidePath(GuideLineView guideLineView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        guideLineView.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 71;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GuideLineView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 4) != 0) {
            i = R.attr.ColorUtils;
            int i4 = WakelockPlusApiCompanion + 17;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
        }
        if ((i3 & 8) != 0) {
            int i6 = WakelockPlusApiCompanion + 5;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
            i2 = R.style.ColorUtils;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v7, types: [br.com.xp.xpcharts.chart.guide.GuideLineView$dataSetObserver$1] */
    private GuideLineView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessage = new Paint(1);
        this.FlutterError = new Path();
        this.ColorUtils = new ArrayList();
        this.IsEnabledMessageCompanion = new Paint();
        this.ColorUtilsCompanion = new RectF();
        this.WakelockPlusApi = new RectF();
        this.Messages_gKt = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.guide.GuideLineView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 47;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    super.onChanged();
                    GuideLineView.access$populateGuidePath(this.FlutterError);
                } else {
                    super.onChanged();
                    GuideLineView.access$populateGuidePath(this.FlutterError);
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 79;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                super.onInvalidated();
                this.FlutterError.IsEnabledMessage();
                int i6 = IsEnabledMessage + 57;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 72 / 0;
                }
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplApi26, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setGuideColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplBase, ContextCompat.getColor(context, R.color.IsEnabledMessageCompanion)));
        setSubtitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplBase2, ContextCompat.getColor(context, R.color.IsEnabledMessageCompanion)));
        setGuideWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatMediaBrowserImplBase1, getResources().getDimension(R.dimen.WakelockPlusApiCompanion)));
        setVerticalGuideMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatMediaBrowserImplBase6, getResources().getDimension(R.dimen.ICustomTabsCallback_Parcel)));
        setHorizontalGuideMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatMediaBrowserImplApi23, getResources().getDimension(R.dimen.Messages_gKt)));
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessageCompanion();
    }

    public final void setGuideColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.guideColor = i;
            invalidate();
        } else {
            this.guideColor = i;
            invalidate();
            throw null;
        }
    }

    public final void setSubtitleColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 123;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            this.subtitleColor = i;
            invalidate();
        } else {
            this.subtitleColor = i;
            invalidate();
            int i4 = 27 / 0;
        }
    }

    public final void setGuideWidth(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.guideWidth = f;
            invalidate();
            throw null;
        }
        this.guideWidth = f;
        invalidate();
        int i3 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setVerticalGuideMargin(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.verticalGuideMargin = f;
            invalidate();
        } else {
            this.verticalGuideMargin = f;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setHorizontalGuideMargin(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.horizontalGuideMargin = f;
            invalidate();
            int i3 = 13 / 0;
        } else {
            this.horizontalGuideMargin = f;
            invalidate();
        }
        int i4 = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAdapter(GuideLineAdapter guideLineAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 121;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.adapter = guideLineAdapter;
        if (guideLineAdapter != null) {
            int i5 = i2 + 109;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            guideLineAdapter.ColorUtils(this.Messages_gKt);
            int i7 = WakelockPlusApiCodec + 23;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setStyle(Paint.Style.FILL_AND_STROKE);
        this.IsEnabledMessage.setColor(this.guideColor);
        this.IsEnabledMessage.setStrokeWidth(this.guideWidth);
        this.IsEnabledMessage.setStrokeCap(Paint.Cap.SQUARE);
        this.IsEnabledMessageCompanion.setAntiAlias(true);
        this.IsEnabledMessageCompanion.setColor(this.subtitleColor);
        this.IsEnabledMessageCompanion.setStyle(Paint.Style.FILL);
        this.IsEnabledMessageCompanion.setTextSize(getResources().getDimension(R.dimen.ICustomTabsService));
        int i4 = WakelockPlusApiCompanion + 25;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.FlutterError.reset();
        this.ColorUtils.clear();
        GuideLineAdapter guideLineAdapter = this.adapter;
        if (guideLineAdapter != null) {
            float fWakelockPlusApi = (this.WakelockPlusApi.bottom / guideLineAdapter.WakelockPlusApi()) / 2.0f;
            GuideLineAdapter guideLineAdapter2 = guideLineAdapter;
            this.ToggleMessage = new ScaleHelper(guideLineAdapter2, this.ColorUtilsCompanion, this.guideWidth, false);
            this.WakelockPlusApiCompanion = new ScaleHelper(guideLineAdapter2, this.WakelockPlusApi, this.guideWidth, false);
            Path path = this.FlutterError;
            int iIsEnabledMessageCompanion = guideLineAdapter.IsEnabledMessageCompanion();
            int i2 = 1;
            while (i2 < iIsEnabledMessageCompanion + 1) {
                ScaleHelper scaleHelper = this.ToggleMessage;
                Intrinsics.checkNotNull(scaleHelper);
                path.moveTo(scaleHelper.IsEnabledMessageCompanion(GuideLineAdapter.IsEnabledMessageCompanion(i2)), this.ColorUtilsCompanion.bottom);
                ScaleHelper scaleHelper2 = this.ToggleMessage;
                Intrinsics.checkNotNull(scaleHelper2);
                path.lineTo(scaleHelper2.IsEnabledMessageCompanion(GuideLineAdapter.IsEnabledMessageCompanion(i2)), this.ColorUtilsCompanion.top);
                i2++;
                int i3 = WakelockPlusApiCompanion + 125;
                WakelockPlusApiCodec = i3 % 128;
                int i4 = i3 % 2;
            }
            int iWakelockPlusApi = guideLineAdapter.WakelockPlusApi();
            int i5 = WakelockPlusApiCompanion + 3;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            for (int i7 = 0; i7 < iWakelockPlusApi; i7++) {
                float f = this.ColorUtilsCompanion.left;
                ScaleHelper scaleHelper3 = this.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(scaleHelper3);
                float fFlutterError = scaleHelper3.FlutterError(guideLineAdapter.ColorUtilsCompanion(i7));
                float f2 = this.WakelockPlusApi.right;
                ScaleHelper scaleHelper4 = this.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(scaleHelper4);
                path.addRect(f, fFlutterError, f2, scaleHelper4.FlutterError(guideLineAdapter.ColorUtilsCompanion(i7)) - this.guideWidth, Path.Direction.CW);
                Path path2 = new Path();
                Rect rect = new Rect();
                this.IsEnabledMessageCompanion.getTextBounds(guideLineAdapter.ColorUtils(i7), 0, guideLineAdapter.ColorUtils(i7).length() - 1, rect);
                float f3 = this.WakelockPlusApi.right;
                float fMeasureText = this.IsEnabledMessageCompanion.measureText(guideLineAdapter.ColorUtils(i7));
                ScaleHelper scaleHelper5 = this.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(scaleHelper5);
                float fFlutterError2 = scaleHelper5.FlutterError(guideLineAdapter.ColorUtilsCompanion(i7));
                float f4 = rect.top / 2;
                float f5 = this.WakelockPlusApi.right;
                ScaleHelper scaleHelper6 = this.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(scaleHelper6);
                path2.addRect(f3 - fMeasureText, fFlutterError2 - (f4 + fWakelockPlusApi), f5, scaleHelper6.FlutterError(guideLineAdapter.ColorUtilsCompanion(i7)), Path.Direction.CW);
                this.ColorUtils.add(path2);
            }
        }
        invalidate();
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.set(getPaddingStart(), getPaddingTop(), (getWidth() - getPaddingEnd()) - this.horizontalGuideMargin, getHeight() - getPaddingBottom());
        this.WakelockPlusApi.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), (getHeight() - getPaddingBottom()) - this.verticalGuideMargin);
        int i4 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.reset();
            invalidate();
            throw null;
        }
        this.FlutterError.reset();
        invalidate();
        int i3 = WakelockPlusApiCompanion + 67;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        p0.drawPath(this.FlutterError, this.IsEnabledMessage);
        int i4 = WakelockPlusApiCompanion + 1;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 % 5;
        }
        int i6 = 0;
        for (Object obj : this.ColorUtils) {
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Path path = (Path) obj;
            if (p0 != null) {
                GuideLineAdapter guideLineAdapter = this.adapter;
                p0.drawTextOnPath((guideLineAdapter == null || (strColorUtils = guideLineAdapter.ColorUtils(i6)) == null) ? "" : strColorUtils, path, 0.0f, 0.0f, this.IsEnabledMessageCompanion);
            }
            i6++;
            int i7 = WakelockPlusApiCompanion + 5;
            WakelockPlusApiCodec = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            FlutterError();
            ColorUtilsCompanion();
            int i3 = WakelockPlusApiCodec + 25;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onSizeChanged(p0, p1, p2, p3);
        FlutterError();
        ColorUtilsCompanion();
        throw null;
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        FlutterError();
        ColorUtilsCompanion();
        int i4 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final float getVerticalGuideMargin() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.verticalGuideMargin;
        }
        throw null;
    }

    public final int getSubtitleColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 123;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.subtitleColor;
        int i6 = i2 + 41;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final float getHorizontalGuideMargin() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.horizontalGuideMargin;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getGuideWidth() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 117;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        float f = this.guideWidth;
        int i5 = i2 + 93;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return f;
    }

    public final int getGuideColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        int i5 = this.guideColor;
        int i6 = i3 + 109;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final GuideLineAdapter getAdapter() {
        GuideLineAdapter guideLineAdapter;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 == 0) {
            guideLineAdapter = this.adapter;
            int i4 = 84 / 0;
        } else {
            guideLineAdapter = this.adapter;
        }
        int i5 = i3 + 121;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return guideLineAdapter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideLineView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }
}
