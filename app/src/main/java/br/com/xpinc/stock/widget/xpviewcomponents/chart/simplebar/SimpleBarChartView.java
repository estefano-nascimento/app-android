package br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u0002:\u0002\u0086\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0018\u0010\u0015J\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J%\u0010\u001f\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u000e\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u0019J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020#H\u0014¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b&\u0010'J/\u0010,\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010'J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0012\u0010-J\u000f\u0010\u001f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0015R*\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0019R*\u00104\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00100\u001a\u0004\b5\u00102\"\u0004\b6\u0010\u0019R*\u00107\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010=\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R*\u0010@\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00108\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R.\u0010D\u001a\u0004\u0018\u00010C2\b\u0010.\u001a\u0004\u0018\u00010C8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010K\u001a\u00020J2\u0006\u0010.\u001a\u00020J8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bK\u0010M\"\u0004\bN\u0010OR$\u0010Q\u001a\u0004\u0018\u00010P8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010X\u001a\u0004\u0018\u00010W8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010_\u001a\u0004\u0018\u00010^8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0014\u0010\u001b\u001a\u00020e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010fR\u0014\u0010\u0018\u001a\u00020g8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010hR\u0014\u0010\u001a\u001a\u00020g8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010hR\u0014\u0010\u001f\u001a\u00020i8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010jR\u0016\u0010\u0012\u001a\u00020i8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010jR\u0016\u0010\u001c\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bk\u00108R\u0018\u0010\u0017\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010\u0014\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bo\u00108R\u0016\u0010\u0016\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u00108R\u0016\u0010q\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bp\u00100R\u0016\u0010o\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0016\u0010p\u001a\u00020J8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010LR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001e0r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010m\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bu\u0010wR$\u0010y\u001a\u0004\u0018\u00010x8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u0019\u0010k\u001a\u0004\u0018\u00010\u007f8\u0004@\u0004X\u0085\f¢\u0006\u0007\n\u0005\b\u0018\u0010\u0080\u0001R\u0018\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8CX\u0082\u0004¢\u0006\u0007\u001a\u0005\bq\u0010\u0081\u0001R\u0017\u0010\u0085\u0001\u001a\u00030\u0083\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bq\u0010\u0084\u0001"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;", "Landroid/view/View;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "FlutterError", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ToggleMessage", "()V", "ToggleMessageCompanion", "Messages_gKt", "IsEnabledMessageCompanion", "(I)V", "IsEnabledMessage", "ColorUtils", "WakelockPlusApi", "", "", "ColorUtilsCompanion", "(Ljava/util/List;F)I", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "(FF)V", "value", "barColor", "I", "getBarColor", "()I", "setBarColor", "disabledBarColor", "getDisabledBarColor", "setDisabledBarColor", "minSpacing", CoreConstants.Wrapper.Type.FLUTTER, "getMinSpacing", "()F", "setMinSpacing", "(F)V", "maxSpacing", "getMaxSpacing", "setMaxSpacing", "maxBarSize", "getMaxBarSize", "setMaxBarSize", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/MaxLengthChartAdapter;", "barAdapter", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/MaxLengthChartAdapter;", "getBarAdapter", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/MaxLengthChartAdapter;", "setBarAdapter", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/MaxLengthChartAdapter;)V", "", "isScrubEnabled", "Z", "()Z", "setScrubEnabled", "(Z)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "onScrubListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "getOnScrubListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "setOnScrubListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "onScrubEndListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "getOnScrubEndListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "setOnScrubEndListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "onScrubStartListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "getOnScrubStartListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "setOnScrubStartListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;)V", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "ArtificialStackFrames", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "WakelockPlusApiCompanion", "", "ICustomTabsCallbackDefault", "Ljava/util/List;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartAnimator;", "simpleBarChartAnimator", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartAnimator;", "getSimpleBarChartAnimator", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartAnimator;", "setSimpleBarChartAnimator", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartAnimator;)V", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "()Landroid/animation/Animator;", "_BOUNDARY", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView$dataSetObserver$1;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView$dataSetObserver$1;", "CoroutineDebuggingKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleBarChartView extends View implements ScrubGestureDetector.ScrubListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static int _BOUNDARY = 1;
    private static int _CREATION;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private float WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Paint ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Path IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final List<Float> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    protected Animator ArtificialStackFrames;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Paint FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Path IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final RectF ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SimpleBarChartView$dataSetObserver$1 CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private float ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private ScaleHelper Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private ScrubGestureDetector WakelockPlusApiCompanionExternalSyntheticLambda1;
    private MaxLengthChartAdapter barAdapter;
    private int barColor;
    private int disabledBarColor;
    private boolean isScrubEnabled;
    private float maxBarSize;
    private float maxSpacing;
    private float minSpacing;
    private OnScrubEndListener onScrubEndListener;
    private OnScrubListener onScrubListener;
    private OnScrubStartListener onScrubStartListener;
    private SimpleBarChartAnimator simpleBarChartAnimator;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = (~(i7 | i3)) | (~(i6 | i3));
        int i9 = i6 | i5;
        int i10 = (~(i5 | (~i3))) | (~(i7 | (~i6))) | (~i9);
        int i11 = i6 + i3 + i2 + (1350191703 * i4) + ((-44904237) * i);
        int i12 = i11 * i11;
        int i13 = ((i6 * (-560584373)) - 948043776) + ((-560584373) * i3) + ((-826660534) * i8) + (i9 * 826660534) + (826660534 * i10) + (266076160 * i2) + ((-71041024) * i4) + ((-766246912) * i) + (1339949056 * i12);
        int i14 = (i6 * 1657715387) + 2046152777 + (i3 * 1657715387) + (i8 * (-918)) + (i9 * 918) + (i10 * 918) + (i2 * 1657716305) + (i4 * 1507858311) + (i * 1845144771) + (i12 * 155058176);
        int i15 = i13 + (i14 * i14 * 417464320);
        if (i15 != 1) {
            return i15 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
        }
        SimpleBarChartView simpleBarChartView = (SimpleBarChartView) objArr[0];
        Canvas canvas = (Canvas) objArr[1];
        int i16 = 2 % 2;
        Intrinsics.checkNotNullParameter(canvas, "");
        super.onDraw(canvas);
        canvas.drawPath(simpleBarChartView.IsEnabledMessageCompanion, simpleBarChartView.ColorUtilsCompanion);
        Path path = simpleBarChartView.IsEnabledMessage;
        Paint paint = simpleBarChartView.FlutterError;
        if (paint == null) {
            int i17 = _BOUNDARY + 89;
            ICustomTabsCallback = i17 % 128;
            int i18 = i17 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i19 = ICustomTabsCallback + 91;
            _BOUNDARY = i19 % 128;
            int i20 = i19 % 2;
            paint = null;
        }
        canvas.drawPath(path, paint);
        int i21 = _BOUNDARY + 39;
        ICustomTabsCallback = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(SimpleBarChartView simpleBarChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 37;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = simpleBarChartView;
            int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
            IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, -1359900414, objArr);
            obj.hashCode();
            throw null;
        }
        objArr[0] = simpleBarChartView;
        int iIsEnabledMessage2 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage2, -1359900414, objArr);
        int i3 = ICustomTabsCallback + 3;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void setBarColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 101;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        this.barColor = i;
        invalidate();
        int i5 = _BOUNDARY + 9;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
    }

    public final void setDisabledBarColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 95;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        this.disabledBarColor = i;
        invalidate();
        int i5 = _BOUNDARY + 17;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinSpacing(float f) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.minSpacing = f;
        Messages_gKt();
        int i4 = _BOUNDARY + 13;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMaxSpacing(float f) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            this.maxSpacing = f;
            Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.maxSpacing = f;
        Messages_gKt();
        int i3 = _BOUNDARY + 3;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 8 / 0;
        }
    }

    public final void setMaxBarSize(float f) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.maxBarSize = f;
        Messages_gKt();
        int i4 = ICustomTabsCallback + 53;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBarAdapter(MaxLengthChartAdapter maxLengthChartAdapter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 117;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            this.barAdapter = maxLengthChartAdapter;
            throw null;
        }
        this.barAdapter = maxLengthChartAdapter;
        if (maxLengthChartAdapter != null) {
            int i4 = i2 + 39;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
            maxLengthChartAdapter.ColorUtils(this.CoroutineDebuggingKt);
        }
        int i6 = _BOUNDARY + 107;
        ICustomTabsCallback = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 7 / 0;
        }
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (scrubGestureDetector != null) {
            int i2 = ICustomTabsCallback + 43;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            scrubGestureDetector.IsEnabledMessage(z);
        }
        int i4 = _BOUNDARY + 29;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Animator WakelockPlusApiCompanion() {
        Animator animatorIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 113;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        SimpleBarChartAnimator simpleBarChartAnimator = this.simpleBarChartAnimator;
        if (simpleBarChartAnimator == null || this.barAdapter == null) {
            return null;
        }
        int i5 = i2 + 101;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        Intrinsics.checkNotNull(simpleBarChartAnimator);
        if (i6 == 0) {
            MaxLengthChartAdapter maxLengthChartAdapter = this.barAdapter;
            Intrinsics.checkNotNull(maxLengthChartAdapter);
            animatorIsEnabledMessage = simpleBarChartAnimator.IsEnabledMessage(this, maxLengthChartAdapter.IsEnabledMessageCompanion());
            int i7 = 27 / 0;
        } else {
            MaxLengthChartAdapter maxLengthChartAdapter2 = this.barAdapter;
            Intrinsics.checkNotNull(maxLengthChartAdapter2);
            animatorIsEnabledMessage = simpleBarChartAnimator.IsEnabledMessage(this, maxLengthChartAdapter2.IsEnabledMessageCompanion());
        }
        int i8 = ICustomTabsCallback + 97;
        _BOUNDARY = i8 % 128;
        int i9 = i8 % 2;
        return animatorIsEnabledMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView$dataSetObserver$1] */
    public SimpleBarChartView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = new RectF();
        this.IsEnabledMessageCompanion = new Path();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Paint(1);
        this.WakelockPlusApi = this.maxSpacing;
        this.WakelockPlusApiCompanion = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.WakelockPlusApiCompanioncodec2 = new ArrayList();
        this.CoroutineDebuggingKt = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 113;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    super.onChanged();
                    SimpleBarChartView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    int i3 = IsEnabledMessageCompanion + 107;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                super.onChanged();
                SimpleBarChartView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 37;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.ColorUtils();
                } else {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.ColorUtils();
                    throw null;
                }
            }
        };
        FlutterError(context, null, R.attr.ColorUtilsCompanion, R.style.IsEnabledMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView$dataSetObserver$1] */
    public SimpleBarChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new RectF();
        this.IsEnabledMessageCompanion = new Path();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Paint(1);
        this.WakelockPlusApi = this.maxSpacing;
        this.WakelockPlusApiCompanion = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.WakelockPlusApiCompanioncodec2 = new ArrayList();
        this.CoroutineDebuggingKt = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 113;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    super.onChanged();
                    SimpleBarChartView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    int i3 = IsEnabledMessageCompanion + 107;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                super.onChanged();
                SimpleBarChartView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 37;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.ColorUtils();
                } else {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.ColorUtils();
                    throw null;
                }
            }
        };
        FlutterError(context, attributeSet, R.attr.ColorUtilsCompanion, R.style.IsEnabledMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView$dataSetObserver$1] */
    public SimpleBarChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new RectF();
        this.IsEnabledMessageCompanion = new Path();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Paint(1);
        this.WakelockPlusApi = this.maxSpacing;
        this.WakelockPlusApiCompanion = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.WakelockPlusApiCompanioncodec2 = new ArrayList();
        this.CoroutineDebuggingKt = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 113;
                ColorUtils = i22 % 128;
                if (i22 % 2 == 0) {
                    super.onChanged();
                    SimpleBarChartView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    int i3 = IsEnabledMessageCompanion + 107;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                super.onChanged();
                SimpleBarChartView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 37;
                IsEnabledMessageCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.ColorUtils();
                } else {
                    super.onInvalidated();
                    this.ColorUtilsCompanion.ColorUtils();
                    throw null;
                }
            }
        };
        FlutterError(context, attributeSet, i, R.style.IsEnabledMessage);
    }

    private final void FlutterError(Context p0, AttributeSet p1, int p2, int p3) {
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, R.styleable.getFullyDrawnReporter, p2, p3);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBarColor(typedArrayObtainStyledAttributes.getColor(R.styleable.getOnBackPressedDispatcher, ContextExtensionKt.ColorUtils(p0, R.color.WakelockPlusApiCodec)));
        setDisabledBarColor(typedArrayObtainStyledAttributes.getColor(R.styleable.getLifecycle, ContextExtensionKt.ColorUtils(p0, R.color.FlutterError)));
        setMinSpacing(typedArrayObtainStyledAttributes.getDimension(R.styleable.onActivityResult, getResources().getDimension(R.dimen.ToggleMessageCompanion)));
        setMaxSpacing(typedArrayObtainStyledAttributes.getDimension(R.styleable.getViewModelStore, getResources().getDimension(R.dimen.Messages_gKt)));
        setMaxBarSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.getLastCustomNonConfigurationInstance, getResources().getDimension(R.dimen.IsEnabledMessageCompanion)));
        this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getBoolean(R.styleable.getSavedStateRegistry, false);
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtilsCompanion.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ColorUtilsCompanion.setColor(this.barColor);
        this.ColorUtilsCompanion.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint = new Paint(this.ColorUtilsCompanion);
        this.FlutterError = paint;
        paint.setColor(this.disabledBarColor);
        ToggleMessage();
        if (this.WakelockPlusApiCodec) {
            this.simpleBarChartAnimator = new SimpleBarChartAnimator();
        }
        int i2 = _BOUNDARY + 113;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop(), 0L, 8, null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(this.isScrubEnabled);
        setOnTouchListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int i2 = _BOUNDARY + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int iIsEnabledMessageCompanion;
        int iIsEnabledMessageCompanion2;
        SimpleBarChartView simpleBarChartView = (SimpleBarChartView) objArr[0];
        int i = 2 % 2;
        MaxLengthChartAdapter maxLengthChartAdapter = simpleBarChartView.barAdapter;
        Object obj = null;
        if (maxLengthChartAdapter != null) {
            simpleBarChartView.WakelockPlusApiCompanioncodec2.clear();
            simpleBarChartView.IsEnabledMessageCompanion.reset();
            simpleBarChartView.IsEnabledMessage.reset();
            simpleBarChartView.Messages_gKt();
            float f = simpleBarChartView.ColorUtils.right;
            Integer numColorUtilsCompanion = maxLengthChartAdapter.ColorUtilsCompanion();
            if (numColorUtilsCompanion != null) {
                int i2 = _BOUNDARY + 31;
                ICustomTabsCallback = i2 % 128;
                int i3 = i2 % 2;
                iIsEnabledMessageCompanion = numColorUtilsCompanion.intValue();
            } else {
                iIsEnabledMessageCompanion = maxLengthChartAdapter.IsEnabledMessageCompanion();
            }
            float f2 = f - (iIsEnabledMessageCompanion * simpleBarChartView.WakelockPlusApi);
            simpleBarChartView.ToggleMessage = f2;
            Integer numColorUtilsCompanion2 = maxLengthChartAdapter.ColorUtilsCompanion();
            if (numColorUtilsCompanion2 != null) {
                int i4 = _BOUNDARY + 119;
                ICustomTabsCallback = i4 % 128;
                if (i4 % 2 != 0) {
                    iIsEnabledMessageCompanion2 = numColorUtilsCompanion2.intValue();
                    int i5 = 93 / 0;
                } else {
                    iIsEnabledMessageCompanion2 = numColorUtilsCompanion2.intValue();
                }
            } else {
                iIsEnabledMessageCompanion2 = maxLengthChartAdapter.IsEnabledMessageCompanion();
            }
            float f3 = f2 / iIsEnabledMessageCompanion2;
            simpleBarChartView.ToggleMessageCompanion = f3;
            Float fValueOf = Float.valueOf(f3);
            float fFloatValue = fValueOf.floatValue();
            float f4 = simpleBarChartView.maxBarSize;
            if (fFloatValue <= f4) {
                int i6 = ICustomTabsCallback + 75;
                _BOUNDARY = i6 % 128;
                int i7 = i6 % 2;
                fValueOf = null;
            }
            if (fValueOf != null) {
                simpleBarChartView.ToggleMessageCompanion = f4;
            }
            simpleBarChartView.Messages_gKt = new ScaleHelper(maxLengthChartAdapter, simpleBarChartView.ColorUtils, simpleBarChartView.ToggleMessageCompanion, true);
            int iIsEnabledMessageCompanion3 = simpleBarChartView.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (iIsEnabledMessageCompanion3 < 0) {
                int i8 = _BOUNDARY + 25;
                ICustomTabsCallback = i8 % 128;
                if (i8 % 2 != 0) {
                    maxLengthChartAdapter.IsEnabledMessageCompanion();
                    obj.hashCode();
                    throw null;
                }
                iIsEnabledMessageCompanion3 = maxLengthChartAdapter.IsEnabledMessageCompanion();
                int i9 = ICustomTabsCallback + 23;
                _BOUNDARY = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 5 % 4;
                }
            }
            for (int i11 = 0; i11 < iIsEnabledMessageCompanion3; i11++) {
                if (i11 < maxLengthChartAdapter.IsEnabledMessageCompanion()) {
                    ScaleHelper scaleHelper = simpleBarChartView.Messages_gKt;
                    Intrinsics.checkNotNull(scaleHelper);
                    float fFlutterError = scaleHelper.FlutterError(MaxLengthChartAdapter.ColorUtils(i11));
                    int i12 = simpleBarChartView.WakelockPlusApiCompanion;
                    if (i12 < 0 || i11 == i12) {
                        Path path = simpleBarChartView.IsEnabledMessageCompanion;
                        ScaleHelper scaleHelper2 = simpleBarChartView.Messages_gKt;
                        Intrinsics.checkNotNull(scaleHelper2);
                        path.addRect(fFlutterError, scaleHelper2.IsEnabledMessageCompanion(maxLengthChartAdapter.IsEnabledMessage(i11)), fFlutterError + simpleBarChartView.ToggleMessageCompanion, simpleBarChartView.ColorUtils.bottom, Path.Direction.CW);
                    } else {
                        Path path2 = simpleBarChartView.IsEnabledMessage;
                        ScaleHelper scaleHelper3 = simpleBarChartView.Messages_gKt;
                        Intrinsics.checkNotNull(scaleHelper3);
                        path2.addRect(fFlutterError, scaleHelper3.IsEnabledMessageCompanion(maxLengthChartAdapter.IsEnabledMessage(i11)), fFlutterError + simpleBarChartView.ToggleMessageCompanion, simpleBarChartView.ColorUtils.bottom, Path.Direction.CW);
                    }
                    simpleBarChartView.WakelockPlusApiCompanioncodec2.add(Float.valueOf(fFlutterError));
                }
            }
        }
        simpleBarChartView.invalidate();
        return null;
    }

    private final void Messages_gKt() {
        int iIsEnabledMessageCompanion;
        int i = 2 % 2;
        MaxLengthChartAdapter maxLengthChartAdapter = this.barAdapter;
        if (maxLengthChartAdapter != null) {
            float f = this.ColorUtils.right;
            Integer numColorUtilsCompanion = maxLengthChartAdapter.ColorUtilsCompanion();
            if (numColorUtilsCompanion != null) {
                int i2 = ICustomTabsCallback + 111;
                _BOUNDARY = i2 % 128;
                int i3 = i2 % 2;
                iIsEnabledMessageCompanion = numColorUtilsCompanion.intValue();
            } else {
                iIsEnabledMessageCompanion = maxLengthChartAdapter.IsEnabledMessageCompanion();
            }
            float f2 = f / iIsEnabledMessageCompanion;
            Float fValueOf = Float.valueOf(f2);
            float fFloatValue = fValueOf.floatValue();
            float f3 = this.maxBarSize;
            if (fFloatValue <= f3) {
                int i4 = ICustomTabsCallback + 61;
                _BOUNDARY = i4 % 128;
                int i5 = i4 % 2;
                fValueOf = null;
            }
            if (fValueOf != null) {
                f2 = f3;
            }
            float f4 = f2 * 0.3f;
            this.WakelockPlusApi = f4;
            float f5 = this.minSpacing;
            if (f4 < f5) {
                int i6 = ICustomTabsCallback + 79;
                _BOUNDARY = i6 % 128;
                int i7 = i6 % 2;
                this.WakelockPlusApi = f5;
                return;
            }
            float f6 = this.maxSpacing;
            if (f4 > f6) {
                this.WakelockPlusApi = f6;
                int i8 = ICustomTabsCallback + 15;
                _BOUNDARY = i8 % 128;
                int i9 = i8 % 2;
            }
        }
    }

    public final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 23;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0;
            int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
            IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, -1359900414, new Object[]{this});
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0;
        int iIsEnabledMessage2 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage2, -1359900414, new Object[]{this});
        throw null;
    }

    protected final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Animator animator = this.ArtificialStackFrames;
        if (animator != null) {
            animator.cancel();
        }
        Animator animatorWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        this.ArtificialStackFrames = animatorWakelockPlusApiCompanion;
        if (animatorWakelockPlusApiCompanion != null) {
            animatorWakelockPlusApiCompanion.start();
        }
        int i3 = ICustomTabsCallback + 85;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.reset();
        this.IsEnabledMessageCompanion.reset();
        invalidate();
        int i4 = ICustomTabsCallback + 45;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SimpleBarChartView simpleBarChartView = (SimpleBarChartView) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 53;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        simpleBarChartView.ColorUtils.set(simpleBarChartView.getPaddingStart(), simpleBarChartView.getPaddingTop(), simpleBarChartView.getWidth() - simpleBarChartView.getPaddingEnd(), simpleBarChartView.getHeight() - simpleBarChartView.getPaddingBottom());
        int i4 = ICustomTabsCallback + 107;
        _BOUNDARY = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static int ColorUtilsCompanion(List<Float> p0, float p1) {
        int i = 2 % 2;
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            int i2 = _BOUNDARY + 125;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            return iBinarySearch;
        }
        int i4 = (-1) - iBinarySearch;
        if (i4 == 0) {
            return i4;
        }
        if (i4 == p0.size()) {
            int i5 = (-2) - iBinarySearch;
            int i6 = ICustomTabsCallback + 125;
            _BOUNDARY = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 63 / 0;
            }
            return i5;
        }
        int i8 = (-2) - iBinarySearch;
        if (p0.get(i4).floatValue() - p1 <= p1 - p0.get(i8).floatValue()) {
            return i4;
        }
        int i9 = _BOUNDARY + 7;
        ICustomTabsCallback = i9 % 128;
        return i9 % 2 != 0 ? 69 - iBinarySearch : i8;
    }

    public final void setIndexSelected(int index) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 113;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion = index;
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, -1359900414, new Object[]{this});
        int i4 = _BOUNDARY + 43;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 119;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(p0, p1, p2, p3);
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1310361846, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, 1310361846, new Object[]{this});
        int iIsEnabledMessage2 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage2, -1359900414, new Object[]{this});
        int i4 = _BOUNDARY + 125;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 57;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            super.setPadding(left, top, right, bottom);
            int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
            IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1310361846, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, 1310361846, new Object[]{this});
            int iIsEnabledMessage2 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
            IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage2, -1359900414, new Object[]{this});
            int i3 = 6 / 0;
        } else {
            super.setPadding(left, top, right, bottom);
            int iIsEnabledMessage3 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
            IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1310361846, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage3, 1310361846, new Object[]{this});
            int iIsEnabledMessage4 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
            IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage4, -1359900414, new Object[]{this});
        }
        int i4 = ICustomTabsCallback + 103;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r0 r10
      0x002b: PHI (r0v6 br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener) = 
      (r0v5 br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener)
      (r0v9 br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener)
     binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x002b: PHI (r10v2 int) = (r10v1 int), (r10v7 int) binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(float r10, float r11) {
        /*
            r9 = this;
            r11 = 2
            int r0 = r11 % r11
            int r0 = br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView._BOUNDARY
            int r0 = r0 + 13
            int r1 = r0 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.ICustomTabsCallback = r1
            int r0 = r0 % r11
            r1 = 0
            if (r0 == 0) goto L1f
            java.util.List<java.lang.Float> r0 = r9.WakelockPlusApiCompanioncodec2
            int r10 = ColorUtilsCompanion(r0, r10)
            r9.WakelockPlusApiCompanion = r10
            br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener r0 = r9.onScrubListener
            r2 = 68
            int r2 = r2 / r1
            if (r0 == 0) goto L37
            goto L2b
        L1f:
            java.util.List<java.lang.Float> r0 = r9.WakelockPlusApiCompanioncodec2
            int r10 = ColorUtilsCompanion(r0, r10)
            r9.WakelockPlusApiCompanion = r10
            br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener r0 = r9.onScrubListener
            if (r0 == 0) goto L37
        L2b:
            r0.ColorUtilsCompanion(r10)
            int r10 = br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView._BOUNDARY
            int r10 = r10 + 41
            int r0 = r10 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.ICustomTabsCallback = r0
            int r10 = r10 % r11
        L37:
            r10 = 1
            java.lang.Object[] r8 = new java.lang.Object[r10]
            r8[r1] = r9
            int r6 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r3 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r5 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r2 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            r7 = -1359900414(0xffffffffaef19102, float:-1.098517E-10)
            r4 = 1359900416(0x510e6f00, float:3.8234227E10)
            IsEnabledMessageCompanion(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.FlutterError(float, float):void");
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        OnScrubEndListener onScrubEndListener = this.onScrubEndListener;
        if (onScrubEndListener != null) {
            int i2 = ICustomTabsCallback + 35;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                onScrubEndListener.ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            onScrubEndListener.ColorUtils();
            int i3 = _BOUNDARY + 111;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
        }
        this.WakelockPlusApiCompanion = -1;
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, -1359900414, new Object[]{this});
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        int i = 2 % 2;
        OnScrubStartListener onScrubStartListener = this.onScrubStartListener;
        if (onScrubStartListener != null) {
            int i2 = ICustomTabsCallback + 3;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            onScrubStartListener.IsEnabledMessageCompanion();
            if (i3 == 0) {
                int i4 = 56 / 0;
            }
        }
        int i5 = ICustomTabsCallback + 41;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;", "p0", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;Ljava/lang/Integer;)V", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;[F)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/simplebar/SimpleBarChartView;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @BindingAdapter({"maxLengthAdapterMaxLength"})
        @JvmStatic
        public static void ColorUtils(SimpleBarChartView p0, Integer p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int iIntValue = p1.intValue();
                MaxLengthChartAdapter barAdapter = p0.getBarAdapter();
                if (barAdapter != null) {
                    barAdapter.ColorUtilsCompanion(Integer.valueOf(iIntValue));
                }
            }
            int i3 = FlutterError + 79;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 23 / 0;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        @androidx.databinding.BindingAdapter({"maxLengthAdapterData"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void IsEnabledMessage(br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView r3, float[] r4) {
            /*
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                if (r4 == 0) goto L25
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 91
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.Companion.FlutterError = r2
                int r1 = r1 % r0
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter r3 = r3.getBarAdapter()
                if (r1 == 0) goto L20
                r1 = 53
                int r1 = r1 / 0
                if (r3 == 0) goto L25
                goto L22
            L20:
                if (r3 == 0) goto L25
            L22:
                r3.ColorUtils(r4)
            L25:
                int r3 = br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.Companion.IsEnabledMessageCompanion
                int r3 = r3 + 41
                int r4 = r3 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.Companion.FlutterError = r4
                int r3 = r3 % r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView.Companion.IsEnabledMessage(br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView, float[]):void");
        }

        @BindingAdapter({"indexSelected"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(SimpleBarChartView p0, Integer p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = IsEnabledMessageCompanion + 109;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    p0.setIndexSelected(p1.intValue());
                    int i5 = 95 / 0;
                } else {
                    p0.setIndexSelected(p1.intValue());
                }
                int i6 = IsEnabledMessageCompanion + 99;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        }

        @BindingAdapter({"onScrubed"})
        @JvmStatic
        public static void ColorUtilsCompanion(SimpleBarChartView p0, OnScrubListener p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setOnScrubListener(p1);
                int i3 = IsEnabledMessageCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        @BindingAdapter({"onScrubEnd"})
        @JvmStatic
        public static void IsEnabledMessage(SimpleBarChartView p0, OnScrubEndListener p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 89;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                int i3 = 41 / 0;
                if (p1 == null) {
                    return;
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                if (p1 == null) {
                    return;
                }
            }
            int i4 = FlutterError + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            p0.setOnScrubEndListener(p1);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setSimpleBarChartAnimator(SimpleBarChartAnimator simpleBarChartAnimator) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 119;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        this.simpleBarChartAnimator = simpleBarChartAnimator;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setOnScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 121;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        this.onScrubStartListener = onScrubStartListener;
        int i5 = i2 + 35;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.onScrubListener = onScrubListener;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.onScrubEndListener = onScrubEndListener;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        int i5 = i3 + 75;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -637178462, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, 637178463, new Object[]{this, p0});
    }

    public final boolean isScrubEnabled() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 57;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isScrubEnabled;
        int i5 = i2 + 9;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final SimpleBarChartAnimator getSimpleBarChartAnimator() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 23;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.simpleBarChartAnimator;
        }
        throw null;
    }

    public final OnScrubStartListener getOnScrubStartListener() {
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 39;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        OnScrubStartListener onScrubStartListener = this.onScrubStartListener;
        int i5 = i2 + 69;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return onScrubStartListener;
    }

    public final OnScrubListener getOnScrubListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 19;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OnScrubListener onScrubListener = this.onScrubListener;
        int i4 = i3 + 13;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return onScrubListener;
    }

    public final OnScrubEndListener getOnScrubEndListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 113;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onScrubEndListener;
        }
        throw null;
    }

    public final float getMinSpacing() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 27;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.minSpacing;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getMaxSpacing() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 9;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxSpacing;
        }
        throw null;
    }

    public final float getMaxBarSize() {
        float f;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 91;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        if (i2 % 2 != 0) {
            f = this.maxBarSize;
            int i4 = 57 / 0;
        } else {
            f = this.maxBarSize;
        }
        int i5 = i3 + 71;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getDisabledBarColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 21;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.disabledBarColor;
        int i5 = i3 + 5;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getBarColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 91;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        int i5 = this.barColor;
        int i6 = i3 + 93;
        ICustomTabsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MaxLengthChartAdapter getBarAdapter() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        MaxLengthChartAdapter maxLengthChartAdapter = this.barAdapter;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return maxLengthChartAdapter;
    }

    private final void WakelockPlusApi() {
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1310361846, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, 1310361846, new Object[]{this});
    }

    @BindingAdapter({"onScrubed"})
    @JvmStatic
    public static final void setOnScrubed(SimpleBarChartView simpleBarChartView, OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 107;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Companion.ColorUtilsCompanion(simpleBarChartView, onScrubListener);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 119;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"onScrubEnd"})
    @JvmStatic
    public static final void setOnScrubEnd(SimpleBarChartView simpleBarChartView, OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(simpleBarChartView, onScrubEndListener);
        if (i3 != 0) {
            throw null;
        }
    }

    @BindingAdapter({"maxLengthAdapterMaxLength"})
    @JvmStatic
    public static final void setMaxlengthAdapterMaxLength(SimpleBarChartView simpleBarChartView, Integer num) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 33;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(simpleBarChartView, num);
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        int i5 = _BOUNDARY + 99;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"maxLengthAdapterData"})
    @JvmStatic
    public static final void setMaxlengthAdapterData(SimpleBarChartView simpleBarChartView, float[] fArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(simpleBarChartView, fArr);
        int i4 = ICustomTabsCallback + 121;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
    }

    @BindingAdapter({"indexSelected"})
    @JvmStatic
    public static final void setIndexSelected(SimpleBarChartView simpleBarChartView, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 1;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(simpleBarChartView, num);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 41;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessageCompanion() {
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessageCompanion(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1359900416, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, -1359900414, new Object[]{this});
    }

    static {
        int i = CoroutineDebuggingKt + 105;
        _CREATION = i % 128;
        int i2 = i % 2;
    }
}
