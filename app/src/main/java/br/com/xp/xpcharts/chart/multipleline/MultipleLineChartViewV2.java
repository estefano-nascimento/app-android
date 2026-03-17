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
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import br.com.xp.xpcharts.chart.line.LineChartViewV2;
import br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorV2Imp;
import br.com.xp.xpcharts.chart.scale.ScaleHelper;
import br.com.xp.xpcharts.chart.util.ColorUtilKt;
import br.com.xp.xpcharts.chart.util.ContextExtKt;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010\u001bJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0010\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\"J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010#J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010#J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010#J/\u0010$\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b$\u0010%J/\u0010*\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010%J\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+H\u0016¢\u0006\u0004\b\u0010\u0010,J\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010-J\u001f\u0010\u001a\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010.J\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00103R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103R6\u00106\u001a\b\u0012\u0004\u0012\u00020\u0006042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R6\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0006042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R6\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0006042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u00107\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R6\u0010B\u001a\b\u0012\u0004\u0012\u00020\u0006042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R6\u0010F\u001a\b\u0012\u0004\u0012\u00020!0E2\f\u00105\u001a\b\u0012\u0004\u0012\u00020!0E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u00107\u001a\u0004\bG\u00109\"\u0004\bH\u0010;R6\u0010I\u001a\b\u0012\u0004\u0012\u00020\u0006042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u00107\u001a\u0004\bJ\u00109\"\u0004\bK\u0010;R\u001a\u00102\u001a\u00020L8\u0015X\u0095\u0004¢\u0006\f\n\u0004\b\u001a\u0010M\u001a\u0004\bN\u0010O"}, d2 = {"Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartViewV2;", "Lbr/com/xp/xpcharts/chart/line/LineChartViewV2;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ITrustedWebActivityCallback", "()V", "WakelockPlusApi", "Landroid/content/res/TypedArray;", "IsEnabledMessage", "(Landroid/content/res/TypedArray;)V", "IPostMessageService_Parcel", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityCallbackStubProxy", "ITrustedWebActivityCallbackDefault", "IPostMessageServiceStub", "IPostMessageServiceStubProxy", "ITrustedWebActivityServiceDefault", "Landroid/graphics/Canvas;", "IsEnabledMessageCompanion", "(Landroid/graphics/Canvas;)V", "onDraw", "ColorUtils", "FlutterError", "Messages_gKt", "WakelockPlusApiCompanion", "Landroid/graphics/Paint;", "(I)Landroid/graphics/Paint;", "(I)I", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "", "(F)V", "(FI)V", "(II)F", "ITrustedWebActivityService", "Ljava/util/ArrayList;", "Landroid/graphics/Path;", "ColorUtilsCompanion", "Ljava/util/ArrayList;", "", "value", "colorList", "Ljava/util/List;", "getColorList", "()Ljava/util/List;", "setColorList", "(Ljava/util/List;)V", "underLineColorList", "getUnderLineColorList", "setUnderLineColorList", "circleColorList", "getCircleColorList", "setCircleColorList", "circleIndices", "getCircleIndices", "setCircleIndices", "", "scrubCirclePaints", "getScrubCirclePaints", "setScrubCirclePaints", "scrubCircleColorList", "getScrubCircleColorList", "setScrubCircleColorList", "Landroid/database/DataSetObserver;", "Landroid/database/DataSetObserver;", "CoroutineDebuggingKt", "()Landroid/database/DataSetObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartViewV2 extends LineChartViewV2 {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ArrayList<Path> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ArrayList<Path> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DataSetObserver ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ArrayList<Path> ColorUtils;
    private List<Integer> circleColorList;
    private List<Integer> circleIndices;
    private List<Integer> colorList;
    private List<Integer> scrubCircleColorList;
    private List<Paint> scrubCirclePaints;
    private List<Integer> underLineColorList;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i8 | i));
        int i10 = ~i;
        int i11 = i9 | (~(i10 | i6 | i4));
        int i12 = i8 | i6;
        int i13 = (~(i | i6)) | (~i12);
        int i14 = i12 | i10;
        int i15 = i6 + i4 + i3 + ((-1468046718) * i2) + (327422179 * i5);
        int i16 = i15 * i15;
        int i17 = (677926197 * i6) + 1810235392 + (1154460365 * i4) + (i11 * (-238267084)) + ((-238267084) * i13) + (238267084 * i14) + (916193280 * i3) + (1933049856 * i2) + (743702528 * i5) + (286654464 * i16);
        int i18 = (i6 * (-645773371)) + 280972133 + (i4 * (-645772067)) + (i11 * (-652)) + (i13 * (-652)) + (i14 * 652) + (i3 * (-645772719)) + (i2 * 1523302178) + (i5 * 1475409363) + (i16 * (-1007288320));
        int i19 = i17 + (i18 * i18 * (-492175360));
        if (i19 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i19 == 3) {
            return ColorUtils(objArr);
        }
        if (i19 != 4) {
            return IsEnabledMessageCompanion(objArr);
        }
        MultipleLineChartViewV2 multipleLineChartViewV2 = (MultipleLineChartViewV2) objArr[0];
        int i20 = 2 % 2;
        int i21 = ToggleMessage + 51;
        WakelockPlusApi = i21 % 128;
        int i22 = i21 % 2;
        multipleLineChartViewV2.IsEnabledMessageCompanion();
        multipleLineChartViewV2.getScrubEndListener();
        multipleLineChartViewV2.ICustomTabsServiceDefault().reset();
        multipleLineChartViewV2.ITrustedWebActivityService();
        multipleLineChartViewV2.getScrubListener();
        multipleLineChartViewV2.getScrubIndexListener();
        multipleLineChartViewV2.setClipAmountValue(1.0f);
        multipleLineChartViewV2.invalidate();
        int i23 = ToggleMessage + 97;
        WakelockPlusApi = i23 % 128;
        int i24 = i23 % 2;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultipleLineChartViewV2(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 4) != 0) {
            int i4 = WakelockPlusApi + 95;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            i = R.attr.CoroutineDebuggingKt;
            int i6 = ToggleMessage + 3;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i9 = WakelockPlusApi + 27;
            ToggleMessage = i9 % 128;
            if (i9 % 2 == 0) {
                i2 = R.style.ColorUtilsCompanion;
                int i10 = 94 / 0;
            } else {
                i2 = R.style.ColorUtilsCompanion;
            }
            int i11 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    public static final /* synthetic */ void access$clearData(MultipleLineChartViewV2 multipleLineChartViewV2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartViewV2.ColorUtilsCompanion();
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$doPathAnimation(MultipleLineChartViewV2 multipleLineChartViewV2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartViewV2.ToggleMessageCompanion();
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$populateMultiplePaths(MultipleLineChartViewV2 multipleLineChartViewV2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        multipleLineChartViewV2.ITrustedWebActivityServiceDefault();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MultipleLineChartViewV2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.FlutterError = new ArrayList<>();
        this.ColorUtils = new ArrayList<>();
        this.colorList = CollectionsKt.emptyList();
        this.underLineColorList = CollectionsKt.emptyList();
        this.circleColorList = CollectionsKt.emptyList();
        this.circleIndices = CollectionsKt.emptyList();
        this.scrubCirclePaints = new ArrayList();
        this.scrubCircleColorList = CollectionsKt.emptyList();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 11;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                super.onChanged();
                MultipleLineChartViewV2.access$populateMultiplePaths(this.ColorUtilsCompanion);
                if (this.ColorUtilsCompanion.getChartAnimator() != null) {
                    int i6 = ColorUtils + 73;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    MultipleLineChartViewV2.access$doPathAnimation(this.ColorUtilsCompanion);
                }
                int i8 = IsEnabledMessageCompanion + 119;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 37;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                super.onInvalidated();
                MultipleLineChartViewV2.access$clearData(this.ColorUtilsCompanion);
                int i6 = ColorUtils + 31;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompat1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        IsEnabledMessage(typedArrayObtainStyledAttributes);
        IPostMessageService_Parcel();
        setLayerType(2, null);
        if (getAnimateChanges()) {
            setChartAnimator(new LineChartAnimatorV2Imp());
            int i3 = WakelockPlusApi + 9;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
        }
        ToggleMessage();
        int i5 = WakelockPlusApi + 73;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setColorList(List<Integer> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.colorList = list;
            ITrustedWebActivityServiceDefault();
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        this.colorList = list;
        ITrustedWebActivityServiceDefault();
        int i3 = WakelockPlusApi + 119;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setUnderLineColorList(List<Integer> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.underLineColorList = list;
        ITrustedWebActivityServiceDefault();
        int i4 = WakelockPlusApi + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCircleColorList(List<Integer> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.circleColorList = list;
            ITrustedWebActivityServiceDefault();
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.circleColorList = list;
            ITrustedWebActivityServiceDefault();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setCircleIndices(List<Integer> list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.circleIndices = list;
        ITrustedWebActivityServiceDefault();
        int i4 = ToggleMessage + 57;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setScrubCirclePaints(List<Paint> list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.scrubCirclePaints = list;
        invalidate();
        int i4 = ToggleMessage + 63;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
    }

    public final void setScrubCircleColorList(List<Integer> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.scrubCircleColorList = list;
        ITrustedWebActivityCallback();
        invalidate();
        int i4 = WakelockPlusApi + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ITrustedWebActivityCallback() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.scrubCirclePaints.clear();
        Iterator<T> it = (this.scrubCircleColorList.isEmpty() ^ true ? this.scrubCircleColorList : this.colorList).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List<Paint> list = this.scrubCirclePaints;
            Paint paint = new Paint(1);
            paint.setColor(iIntValue);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStyle(Paint.Style.FILL);
            list.add(paint);
        }
        int i4 = WakelockPlusApi + 101;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceDefault();
        int i4 = WakelockPlusApi + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IPostMessageService_Parcel() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ITrustedWebActivityCallbackStub();
            ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -1973269456, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1973269456);
            ITrustedWebActivityCallbackDefault();
            IPostMessageServiceStub();
            IPostMessageServiceStubProxy();
            ITrustedWebActivityCallback();
            int i3 = ToggleMessage + 49;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        ITrustedWebActivityCallbackStub();
        ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -1973269456, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1973269456);
        ITrustedWebActivityCallbackDefault();
        IPostMessageServiceStub();
        IPostMessageServiceStubProxy();
        ITrustedWebActivityCallback();
        throw null;
    }

    private final void ITrustedWebActivityCallbackStub() {
        int i = 2 % 2;
        ICustomTabsService_Parcel().setStyle(Paint.Style.STROKE);
        ICustomTabsService_Parcel().setColor(getLineColor());
        ICustomTabsService_Parcel().setStrokeWidth(getLineWidth());
        ICustomTabsService_Parcel().setStrokeMiter(2.0f);
        ICustomTabsService_Parcel().setStrokeCap(Paint.Cap.SQUARE);
        ICustomTabsService_Parcel().setPathEffect(new CornerPathEffect(0.0f));
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MultipleLineChartViewV2 multipleLineChartViewV2 = (MultipleLineChartViewV2) objArr[0];
        int i = 2 % 2;
        multipleLineChartViewV2.ColorUtilsCompanion(new Paint(multipleLineChartViewV2.ICustomTabsService_Parcel()));
        multipleLineChartViewV2.ICustomTabsServiceStubProxy().setStrokeWidth(multipleLineChartViewV2.getUnderLineWidth());
        multipleLineChartViewV2.ICustomTabsServiceStubProxy().setColor(-7829368);
        multipleLineChartViewV2.ICustomTabsServiceStubProxy().setPathEffect(new CornerPathEffect(0.0f));
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final void ITrustedWebActivityCallbackDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback().set(ICustomTabsService_Parcel());
        IEngagementSignalsCallback().setColor(getFillColor());
        IEngagementSignalsCallback().setStyle(Paint.Style.FILL);
        IEngagementSignalsCallback().setStrokeWidth(0.0f);
        int i4 = WakelockPlusApi + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IPostMessageServiceStub() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt().setStyle(Paint.Style.STROKE);
        Messages_gKt().setColor(getBaseLineColor());
        Messages_gKt().setStrokeWidth(WakelockPlusApiCodec());
        int i4 = WakelockPlusApi + 87;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IPostMessageServiceStubProxy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService().setStyle(Paint.Style.STROKE);
        ICustomTabsService().setStrokeWidth(getScrubLineWidth());
        ICustomTabsService().setColor(getScrubLineColor());
        ICustomTabsService().setStrokeCap(Paint.Cap.ROUND);
        int i4 = WakelockPlusApi + 55;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ITrustedWebActivityServiceDefault() {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.ITrustedWebActivityServiceDefault():void");
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2
    public final void IsEnabledMessageCompanion(Canvas p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iCount = CollectionsKt.count(CollectionsKt.getIndices(this.IsEnabledMessageCompanion)) - 1;
        while (iCount >= 0) {
            int i4 = ToggleMessage + 85;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            int iColorUtils = ColorUtils(iCount);
            if (IPostMessageService()) {
                ColorUtilsCompanion(iColorUtils);
            } else {
                IEngagementSignalsCallback().setColor(iColorUtils);
            }
            p0.drawPath(this.IsEnabledMessageCompanion.get(iCount), IEngagementSignalsCallback());
            iCount--;
            int i6 = ToggleMessage + 5;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = ToggleMessage + 93;
        WakelockPlusApi = i8 % 128;
        int i9 = i8 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2, android.view.View
    public final void onDraw(Canvas p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.drawPath(WakelockPlusApiCompanion(), Messages_gKt());
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() < 1.0f) {
            p0.save();
            p0.drawPath(ICustomTabsCallback_Parcel(), ICustomTabsServiceStubProxy());
            WakelockPlusApiCompanion(p0);
            Messages_gKt(p0);
            IsEnabledMessage(p0);
            p0.clipRect(ICustomTabsCallbackStubProxy());
            p0.restore();
            p0.clipRect(_BOUNDARY());
            int i2 = WakelockPlusApi + 27;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        if (IPostMessageServiceDefault()) {
            int i4 = ToggleMessage + 3;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                IsEnabledMessageCompanion(p0);
                int i5 = 55 / 0;
            } else {
                IsEnabledMessageCompanion(p0);
            }
        }
        ICustomTabsCallback_Parcel().reset();
        ColorUtils(p0);
        ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this, p0}, -506108778, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 506108780);
        p0.drawPath(ICustomTabsServiceDefault(), ICustomTabsService());
        IsEnabledMessage(p0);
        IEngagementSignalsCallbackStubProxy();
        ColorUtilsCompanion(p0);
    }

    private final void ColorUtils(Canvas p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        for (int iCount = CollectionsKt.count(CollectionsKt.getIndices(this.IsEnabledMessageCompanion)) - 1; iCount >= 0; iCount--) {
            ICustomTabsService_Parcel().setColor(ColorUtils(iCount));
            p0.drawPath(this.IsEnabledMessageCompanion.get(iCount), ICustomTabsService_Parcel());
        }
        int i4 = ToggleMessage + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r6) {
        /*
            r0 = 0
            r0 = r6[r0]
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2 r0 = (br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2) r0
            r1 = 1
            r6 = r6[r1]
            android.graphics.Canvas r6 = (android.graphics.Canvas) r6
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.ToggleMessage
            int r3 = r3 + 21
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.WakelockPlusApi = r4
            int r3 = r3 % r2
            boolean r3 = r0.getCircleEnabled()
            r4 = 0
            if (r3 == 0) goto L8b
            java.util.ArrayList<android.graphics.Path> r3 = r0.FlutterError
            java.util.Collection r3 = (java.util.Collection) r3
            kotlin.ranges.IntRange r3 = kotlin.collections.CollectionsKt.getIndices(r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            int r3 = kotlin.collections.CollectionsKt.count(r3)
            int r3 = r3 - r1
        L2c:
            if (r3 < 0) goto L8b
            int r1 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.WakelockPlusApi
            int r1 = r1 + 9
            int r5 = r1 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.ToggleMessage = r5
            int r1 = r1 % r2
            java.util.List<java.lang.Integer> r1 = r0.circleIndices
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L61
            int r1 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.ToggleMessage
            int r1 = r1 + 15
            int r5 = r1 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.WakelockPlusApi = r5
            int r1 = r1 % r2
            if (r1 != 0) goto L57
            java.util.List<java.lang.Integer> r1 = r0.circleIndices
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r1 = r1.contains(r5)
            if (r1 == 0) goto L88
            goto L61
        L57:
            java.util.List<java.lang.Integer> r6 = r0.circleIndices
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r6.contains(r0)
            throw r4
        L61:
            android.graphics.Paint r1 = r0.WakelockPlusApiCompanioncodec2()
            java.util.List<java.lang.Integer> r5 = r0.circleColorList
            int r5 = r5.size()
            if (r5 <= r3) goto L72
            int r5 = r0.IsEnabledMessage(r3)
            goto L76
        L72:
            int r5 = r0.ColorUtils(r3)
        L76:
            r1.setColor(r5)
            java.util.ArrayList<android.graphics.Path> r1 = r0.FlutterError
            java.lang.Object r1 = r1.get(r3)
            android.graphics.Path r1 = (android.graphics.Path) r1
            android.graphics.Paint r5 = r0.WakelockPlusApiCompanioncodec2()
            r6.drawPath(r1, r5)
        L88:
            int r3 = r3 + (-1)
            goto L2c
        L8b:
            int r6 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.ToggleMessage
            int r6 = r6 + 45
            int r0 = r6 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.WakelockPlusApi = r0
            int r6 = r6 % r2
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private final void Messages_gKt(Canvas p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (!(!getCircleEnabled())) {
            int i4 = ToggleMessage + 71;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            int i6 = WakelockPlusApi + 93;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 / 4;
            }
            for (int iCount = CollectionsKt.count(CollectionsKt.getIndices(this.FlutterError)) - 1; iCount >= 0; iCount--) {
                if (this.circleIndices.isEmpty() || !(!this.circleIndices.contains(Integer.valueOf(iCount)))) {
                    WakelockPlusApiCompanionExternalSyntheticLambda0().setColor(WakelockPlusApi(iCount));
                    p0.drawPath(this.FlutterError.get(iCount), WakelockPlusApiCompanionExternalSyntheticLambda0());
                }
            }
        }
    }

    private final void WakelockPlusApiCompanion(Canvas p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        for (int iCount = CollectionsKt.count(CollectionsKt.getIndices(this.IsEnabledMessageCompanion)) - 1; iCount >= 0; iCount--) {
            int i4 = ToggleMessage + 73;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            ICustomTabsServiceStubProxy().setColor(WakelockPlusApi(iCount));
            p0.drawPath(this.IsEnabledMessageCompanion.get(iCount), ICustomTabsServiceStubProxy());
        }
        int i6 = WakelockPlusApi + 59;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void IsEnabledMessage(Canvas p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (getScrubCircleEnabled()) {
            int i4 = WakelockPlusApi + 101;
            ToggleMessage = i4 % 128;
            for (int iCount = i4 % 2 == 0 ? CollectionsKt.count(CollectionsKt.getIndices(this.ColorUtils)) >>> 1 : CollectionsKt.count(CollectionsKt.getIndices(this.ColorUtils)) - 1; iCount >= 0; iCount--) {
                p0.drawPath(this.ColorUtils.get(iCount), Messages_gKt(iCount));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.graphics.Paint Messages_gKt(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.ToggleMessage
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            java.util.List<android.graphics.Paint> r1 = r3.scrubCirclePaints
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r4)
            android.graphics.Paint r1 = (android.graphics.Paint) r1
            r2 = 58
            int r2 = r2 / 0
            if (r1 != 0) goto L39
            goto L27
        L1d:
            java.util.List<android.graphics.Paint> r1 = r3.scrubCirclePaints
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r4)
            android.graphics.Paint r1 = (android.graphics.Paint) r1
            if (r1 != 0) goto L39
        L27:
            android.graphics.Paint r1 = new android.graphics.Paint
            r2 = 1
            r1.<init>(r2)
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r1.setStyle(r2)
            int r4 = r3.ColorUtils(r4)
            r1.setColor(r4)
        L39:
            int r4 = br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.ToggleMessage
            int r4 = r4 + 103
            int r2 = r4 % 128
            br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.WakelockPlusApi = r2
            int r4 = r4 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2.Messages_gKt(int):android.graphics.Paint");
    }

    private final int WakelockPlusApi(int p0) {
        int iColorUtilsCompanion;
        int i;
        int i2 = 2 % 2;
        Integer num = (Integer) CollectionsKt.getOrNull(this.underLineColorList, p0);
        if (num != null) {
            iColorUtilsCompanion = num.intValue();
            i = ToggleMessage + 19;
        } else {
            iColorUtilsCompanion = ColorUtilKt.ColorUtilsCompanion(ColorUtils(p0));
            i = ToggleMessage + 111;
        }
        WakelockPlusApi = i % 128;
        int i3 = i % 2;
        int i4 = ToggleMessage + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return iColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final int ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Integer num = (Integer) CollectionsKt.getOrNull(this.colorList, p0);
        if (num != null) {
            return num.intValue();
        }
        if (p0 == 0) {
            return ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion);
        }
        int i4 = WakelockPlusApi + 71;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return p0 != 1 ? ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion) : ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion);
    }

    private final int IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = (Integer) CollectionsKt.getOrNull(this.circleColorList, p0);
        if (num != null) {
            int i3 = ToggleMessage + 113;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                return num.intValue();
            }
            num.intValue();
            obj.hashCode();
            throw null;
        }
        if (p0 == 0) {
            return ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion);
        }
        if (p0 != 1) {
            return ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion);
        }
        int color = ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion);
        int i4 = WakelockPlusApi + 63;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return color;
        }
        int i5 = 3 / 2;
        return color;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        MultipleLineChartViewV2 multipleLineChartViewV2 = (MultipleLineChartViewV2) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int iIntValue3 = ((Number) objArr[3]).intValue();
        int iIntValue4 = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        multipleLineChartViewV2.ITrustedWebActivityServiceDefault();
        int i4 = WakelockPlusApi + 77;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2, android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        ITrustedWebActivityServiceDefault();
        int i4 = WakelockPlusApi + 105;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        MultipleLineChartAdapter multipleLineChartAdapter;
        MultipleLineChartViewV2 multipleLineChartViewV2 = (MultipleLineChartViewV2) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        ChartAdapter adapter = multipleLineChartViewV2.getAdapter();
        if (adapter instanceof MultipleLineChartAdapter) {
            int i2 = WakelockPlusApi + 93;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                multipleLineChartAdapter = (MultipleLineChartAdapter) adapter;
                int i3 = 9 / 0;
            } else {
                multipleLineChartAdapter = (MultipleLineChartAdapter) adapter;
            }
        } else {
            multipleLineChartAdapter = null;
        }
        if (multipleLineChartAdapter != null) {
            if (multipleLineChartAdapter.IsEnabledMessageCompanion() <= 0) {
                multipleLineChartAdapter = null;
            }
            if (multipleLineChartAdapter != null) {
                multipleLineChartViewV2.getParent().requestDisallowInterceptTouchEvent(true);
                int iColorUtilsCompanion = ColorUtilsCompanion(multipleLineChartViewV2.getXPoints(), fFloatValue);
                multipleLineChartViewV2.getScrubListener();
                multipleLineChartViewV2.getScrubMarkerChangeListener();
                Integer numICustomTabsCallbackDefault = multipleLineChartViewV2.ICustomTabsCallbackDefault();
                if (numICustomTabsCallbackDefault == null || iColorUtilsCompanion != numICustomTabsCallbackDefault.intValue()) {
                    multipleLineChartViewV2.getScrubIndexListener();
                    multipleLineChartViewV2.FlutterError(Integer.valueOf(iColorUtilsCompanion));
                }
                multipleLineChartViewV2.ColorUtils();
                multipleLineChartViewV2.FlutterError(iColorUtilsCompanion);
                if (!(!multipleLineChartViewV2.getClipOnScrub())) {
                    int i4 = WakelockPlusApi;
                    int i5 = i4 + 113;
                    ToggleMessage = i5 % 128;
                    if (i5 % 2 != 0 ? fFloatValue > 1.0f : fFloatValue > 2.0f) {
                        int i6 = i4 + 123;
                        ToggleMessage = i6 % 128;
                        int i7 = i6 % 2;
                        float fFloatValue2 = multipleLineChartViewV2.getXPoints().get(iColorUtilsCompanion).floatValue();
                        float f = multipleLineChartViewV2._CREATION().right;
                        multipleLineChartViewV2.setClipAmountValue(i7 == 0 ? fFloatValue2 + f : fFloatValue2 / f);
                    }
                }
            }
        }
        return null;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2
    public final void ColorUtils(float p0, int p1) {
        float fFlutterError;
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
        setScrubX(fIsEnabledMessageCompanion);
        ICustomTabsServiceDefault().reset();
        ICustomTabsServiceDefault().moveTo(fIsEnabledMessageCompanion, getPaddingTop());
        ICustomTabsServiceDefault().lineTo(fIsEnabledMessageCompanion, getHeight() - getPaddingBottom());
        ITrustedWebActivityService();
        ChartAdapter adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        MultipleLineChartAdapter multipleLineChartAdapter = (MultipleLineChartAdapter) adapter;
        int iIsEnabledMessageCompanion = multipleLineChartAdapter.IsEnabledMessageCompanion();
        for (int i4 = 0; i4 < iIsEnabledMessageCompanion; i4++) {
            Path path = new Path();
            ScaleHelper scaleHelperICustomTabsCallbackStub = ICustomTabsCallbackStub();
            if (scaleHelperICustomTabsCallbackStub != null) {
                fFlutterError = scaleHelperICustomTabsCallbackStub.FlutterError(multipleLineChartAdapter.IsEnabledMessage(i4, p1));
            } else {
                int i5 = WakelockPlusApi + 39;
                ToggleMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 5 / 4;
                }
                fFlutterError = 0.0f;
            }
            path.addCircle(fIsEnabledMessageCompanion, fFlutterError, getScrubCircleSize(), Path.Direction.CW);
            this.ColorUtils.add(path);
        }
        invalidate();
    }

    private final float IsEnabledMessageCompanion(int p0, int p1) {
        int i = 2 % 2;
        ScaleHelper scaleHelperICustomTabsCallbackStub = ICustomTabsCallbackStub();
        if (scaleHelperICustomTabsCallbackStub == null) {
            return 0.0f;
        }
        int i2 = WakelockPlusApi + 63;
        ToggleMessage = i2 % 128;
        MultipleLineChartAdapter multipleLineChartAdapter = null;
        if (i2 % 2 != 0) {
            ChartAdapter adapter = getAdapter();
            if (adapter instanceof MultipleLineChartAdapter) {
                multipleLineChartAdapter = (MultipleLineChartAdapter) adapter;
            } else {
                int i3 = ToggleMessage + 5;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
            }
            return scaleHelperICustomTabsCallbackStub.FlutterError(multipleLineChartAdapter != null ? multipleLineChartAdapter.IsEnabledMessage(p0, p1) : 0.0f);
        }
        boolean z = getAdapter() instanceof MultipleLineChartAdapter;
        multipleLineChartAdapter.hashCode();
        throw null;
    }

    private final void ITrustedWebActivityService() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = this.ColorUtils.iterator();
        int i4 = ToggleMessage + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        while (it.hasNext()) {
            int i6 = WakelockPlusApi + 67;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            ((Path) it.next()).reset();
        }
        this.ColorUtils.clear();
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2, br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        getScrubStartListener();
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 7;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(TypedArray p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 21;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = R.styleable.PlaybackStateCompatRepeatMode;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setLineColor(p0.getColor(i5, ContextExtKt.FlutterError$default(context, R.attr.ICustomTabsCallbackDefault, 0, 2, null)));
        int i6 = R.styleable.PlaybackStateCompatApi22Impl;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        setFillColor(p0.getColor(i6, ContextExtKt.FlutterError$default(context2, R.attr._BOUNDARY, 0, 2, null)));
        int i7 = R.styleable.PlaybackStateCompatCustomAction;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        setCircleColor(p0.getColor(i7, ContextExtKt.FlutterError$default(context3, R.attr.ToggleMessage, 0, 2, null)));
        int i8 = R.styleable.PlaybackStateCompatBuilder;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "");
        setCircleSize(p0.getDimension(i8, ContextExtKt.ColorUtilsCompanion$default(context4, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1, 0, 2, null)));
        int i9 = R.styleable.PlaybackStateCompatCustomActionBuilder;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "");
        setCircleEnabled(p0.getBoolean(i9, ContextExtKt.ColorUtils(context5, R.attr.WakelockPlusApiCompanion)));
        int i10 = R.styleable.PlaybackStateCompatMediaKeyAction;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "");
        setLineWidth(p0.getDimension(i10, ContextExtKt.ColorUtilsCompanion$default(context6, R.attr._CREATION, 0, 2, null)));
        int i11 = R.styleable.PlaybackStateCompatCustomAction1;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "");
        ColorUtils(p0.getDimension(i11, ContextExtKt.ColorUtilsCompanion$default(context7, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda0, 0, 2, null)));
        int i12 = R.styleable.PlaybackStateCompatApi21Impl;
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "");
        setBaseLineColor(p0.getColor(i12, ContextExtKt.FlutterError$default(context8, R.attr.Messages_gKt, 0, 2, null)));
        int i13 = R.styleable.PlaybackStateCompat;
        Context context9 = getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "");
        FlutterError(p0.getDimension(i13, ContextExtKt.ColorUtilsCompanion$default(context9, R.attr.WakelockPlusApi, 0, 2, null)));
        int i14 = R.styleable.IResultReceiver_Parcel;
        Context context10 = getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "");
        setScrubEnabled(p0.getBoolean(i14, ContextExtKt.ColorUtils(context10, R.attr.ICustomTabsCallbackStub)));
        int i15 = R.styleable.IResultReceiverStubProxy;
        Context context11 = getContext();
        Intrinsics.checkNotNullExpressionValue(context11, "");
        setScrubLineColor(p0.getColor(i15, ContextExtKt.FlutterError$default(context11, R.attr.ICustomTabsService, 0, 2, null)));
        int i16 = R.styleable.IResultReceiverDefault;
        Context context12 = getContext();
        Intrinsics.checkNotNullExpressionValue(context12, "");
        setScrubLineWidth(p0.getDimension(i16, ContextExtKt.ColorUtilsCompanion$default(context12, R.attr.ICustomTabsServiceStubProxy, 0, 2, null)));
        int i17 = R.styleable.PlaybackStateCompatActions;
        Context context13 = getContext();
        Intrinsics.checkNotNullExpressionValue(context13, "");
        setAnimateChanges(p0.getBoolean(i17, ContextExtKt.ColorUtils(context13, R.attr.IsEnabledMessageCompanion)));
        int i18 = R.styleable.PlaybackStateCompatState;
        if (!(!p0.getBoolean(R.styleable.IResultReceiver, false))) {
            int i19 = ToggleMessage;
            int i20 = i19 + 57;
            WakelockPlusApi = i20 % 128;
            int i21 = i20 % 2;
            int i22 = i19 + 103;
            WakelockPlusApi = i22 % 128;
            int i23 = i22 % 2;
            i = 2;
        } else {
            i = 0;
        }
        IsEnabledMessageCompanion(p0.getInt(i18, i));
        int i24 = R.styleable.IResultReceiver2;
        Context context14 = getContext();
        Intrinsics.checkNotNullExpressionValue(context14, "");
        setScrubCircleEnabled(p0.getBoolean(i24, ContextExtKt.ColorUtils(context14, R.attr.ICustomTabsCallbackStubProxy)));
        int i25 = R.styleable.PlaybackStateCompatShuffleMode;
        Context context15 = getContext();
        Intrinsics.checkNotNullExpressionValue(context15, "");
        ColorUtils(p0.getBoolean(i25, ContextExtKt.ColorUtils(context15, R.attr.ICustomTabsCallback)));
        int i26 = R.styleable.IResultReceiverStub;
        Context context16 = getContext();
        Intrinsics.checkNotNullExpressionValue(context16, "");
        setScrubCircleSize(p0.getDimension(i26, ContextExtKt.ColorUtilsCompanion$default(context16, R.attr.ICustomTabsServiceDefault, 0, 2, null)));
        int i27 = R.styleable.ResultReceiver;
        Context context17 = getContext();
        Intrinsics.checkNotNullExpressionValue(context17, "");
        setScrubMarkerEnabled(p0.getBoolean(i27, ContextExtKt.ColorUtils(context17, R.attr.IEngagementSignalsCallback)));
        int i28 = R.styleable.ActivityViewModelLazyKt;
        Context context18 = getContext();
        Intrinsics.checkNotNullExpressionValue(context18, "");
        setScrubMarkerSize(p0.getDimension(i28, ContextExtKt.ColorUtilsCompanion$default(context18, R.attr.IEngagementSignalsCallbackStubProxy, 0, 2, null)));
        setScrubMarkerImage(p0.getDrawable(R.styleable.IResultReceiver2Default));
        int i29 = R.styleable.ResultReceiverMyResultReceiver;
        Context context19 = getContext();
        Intrinsics.checkNotNullExpressionValue(context19, "");
        setScrubMarkerMargin(p0.getDimension(i29, ContextExtKt.ColorUtilsCompanion$default(context19, R.attr.IPostMessageService, 0, 2, null)));
        setScrubMarkerGravity(LineChartViewV2.ScrubMarkerGravity.values()[p0.getInt(R.styleable.IResultReceiver2Stub, LineChartViewV2.ScrubMarkerGravity.ColorUtils.ordinal())]);
        int i30 = R.styleable.IResultReceiver2_Parcel;
        Context context20 = getContext();
        Intrinsics.checkNotNullExpressionValue(context20, "");
        setScrubMarkerLineColor(p0.getColor(i30, ContextExtKt.FlutterError$default(context20, R.attr.ICustomTabsServiceStub, 0, 2, null)));
        int i31 = R.styleable.ResultReceiverMyRunnable;
        Context context21 = getContext();
        Intrinsics.checkNotNullExpressionValue(context21, "");
        setScrubMarkerLineWidth(p0.getDimension(i31, ContextExtKt.ColorUtilsCompanion$default(context21, R.attr.ICustomTabsService_Parcel, 0, 2, null)));
        int i32 = R.styleable.IResultReceiver2StubProxy;
        Context context22 = getContext();
        Intrinsics.checkNotNullExpressionValue(context22, "");
        setScrubMarkerLineEnabled(p0.getBoolean(i32, ContextExtKt.ColorUtils(context22, R.attr.IEngagementSignalsCallbackDefault)));
        Unit unit = Unit.INSTANCE;
        p0.recycle();
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2, android.view.View
    public final void onSizeChanged(int p0, int p1, int p2, int p3) {
        ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), Integer.valueOf(p2), Integer.valueOf(p3)}, 1074699892, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1074699889);
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2, br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage(float f) {
        ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this, Float.valueOf(f)}, 36534192, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -36534191);
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2, br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1709654671, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1709654667);
    }

    public final List<Integer> getUnderLineColorList() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        List<Integer> list = this.underLineColorList;
        int i5 = i3 + 123;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
        return list;
    }

    public final List<Paint> getScrubCirclePaints() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        List<Paint> list = this.scrubCirclePaints;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return list;
    }

    public final List<Integer> getScrubCircleColorList() {
        List<Integer> list;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 105;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.scrubCircleColorList;
            int i4 = 72 / 0;
        } else {
            list = this.scrubCircleColorList;
        }
        int i5 = i2 + 11;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartViewV2
    public final DataSetObserver CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        DataSetObserver dataSetObserver = this.ColorUtilsCompanion;
        int i4 = i3 + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return dataSetObserver;
    }

    public final List<Integer> getColorList() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.colorList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Integer> getCircleIndices() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        List<Integer> list = this.circleIndices;
        int i5 = i3 + 69;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Integer> getCircleColorList() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        List<Integer> list = this.circleColorList;
        int i5 = i3 + 113;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    private final void FlutterError(Canvas p0) {
        ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this, p0}, -506108778, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 506108780);
    }

    private final void ITrustedWebActivityCallbackStubProxy() {
        ColorUtils(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -1973269456, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1973269456);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultipleLineChartViewV2(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultipleLineChartViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }
}
