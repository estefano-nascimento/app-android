package br.com.xp.xpcharts.chart.candle;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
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
import androidx.core.content.ContextCompat;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.scale.ScaleHelper;
import br.com.xp.xpcharts.chart.scrub.OnScrubEndListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubStartListener;
import br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.wallet.WalletConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b\u000e\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J%\u0010\u001d\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0006\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u0015\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0017J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J/\u0010%\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010&J/\u0010+\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010&J\u000f\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010\u0011J\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010-J\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0011R.\u00100\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u00106\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010-R*\u0010;\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u00107\u001a\u0004\b<\u00109\"\u0004\b=\u0010-R*\u0010>\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u00107\u001a\u0004\b?\u00109\"\u0004\b@\u0010-R\"\u0010A\u001a\u00020\u001c8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u00107\u001a\u0004\bB\u00109\"\u0004\bC\u0010-R*\u0010D\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010\u0017R*\u0010I\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010G\"\u0004\bK\u0010\u0017R*\u0010L\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010E\u001a\u0004\bM\u0010G\"\u0004\bN\u0010\u0017R*\u0010O\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010E\u001a\u0004\bP\u0010G\"\u0004\bQ\u0010\u0017R*\u0010R\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010E\u001a\u0004\bS\u0010G\"\u0004\bT\u0010\u0017R*\u0010V\u001a\u00020U2\u0006\u0010/\u001a\u00020U8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bV\u0010X\"\u0004\bY\u0010ZR*\u0010[\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u00107\u001a\u0004\b\\\u00109\"\u0004\b]\u0010-R$\u0010_\u001a\u0004\u0018\u00010^8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010f\u001a\u0004\u0018\u00010e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010m\u001a\u0004\u0018\u00010l8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010t\u001a\u0004\u0018\u00010s8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0018\u0010\u000e\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010{R\u0014\u0010\u001d\u001a\u00020|8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010}R\u0014\u0010\u001f\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u007fR\u0014\u0010\u0019\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u007fR\u0014\u0010\u0016\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u007fR\u0014\u0010\u0010\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u007fR\u0015\u0010\u0018\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u007fR\u0019\u0010\u0013\u001a\u00030\u0081\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0012\u001a\u00030\u0081\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u0083\u0001R\u0017\u0010\u0014\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u00107R\u001b\u0010\u0015\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010,\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0017\u0010\u001a\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u00107R\u0017\u0010\u0090\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u00107R\u0018\u0010\u0091\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u00107R\u0018\u0010\u0080\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010ER\u0017\u0010\u0089\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010ER\u0017\u0010\u0082\u0001\u001a\u00020U8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010WR\u0019\u0010\u0086\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b\u0019\u0010\u0083\u0001R\u0019\u0010\u0092\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b\u0010\u0010\u0083\u0001R\u0019\u0010\u008f\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b\u000e\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u0004\u0018\u00010z8CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0093\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0094\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0095\u0001"}, d2 = {"Lbr/com/xp/xpcharts/chart/candle/CandleChartView;", "Landroid/view/View;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "", "ColorUtilsCompanion", "(Landroid/content/res/TypedArray;)V", "WakelockPlusApiCompanion", "()V", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ColorUtils", "(I)V", "Messages_gKt", "IsEnabledMessageCompanion", "WakelockPlusApiCompanioncodec2", "", "", "IsEnabledMessage", "(Ljava/util/List;F)I", "FlutterError", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "WakelockPlusApiCodec", "(F)V", "Lbr/com/xp/xpcharts/chart/candle/CandleChartAdapter;", "value", "candleAdapter", "Lbr/com/xp/xpcharts/chart/candle/CandleChartAdapter;", "getCandleAdapter", "()Lbr/com/xp/xpcharts/chart/candle/CandleChartAdapter;", "setCandleAdapter", "(Lbr/com/xp/xpcharts/chart/candle/CandleChartAdapter;)V", "minSpacing", CoreConstants.Wrapper.Type.FLUTTER, "getMinSpacing", "()F", "setMinSpacing", "maxSpacing", "getMaxSpacing", "setMaxSpacing", "maxCandleWidth", "getMaxCandleWidth", "setMaxCandleWidth", "minCandleHeight", "getMinCandleHeight", "setMinCandleHeight", "scrubLineColor", "I", "getScrubLineColor", "()I", "setScrubLineColor", "positiveColor", "getPositiveColor", "setPositiveColor", "negativeColor", "getNegativeColor", "setNegativeColor", "positiveAlphaColor", "getPositiveAlphaColor", "setPositiveAlphaColor", "negativeAlphaColor", "getNegativeAlphaColor", "setNegativeAlphaColor", "", "isScrubEnabled", "Z", "()Z", "setScrubEnabled", "(Z)V", "scrubLineWidth", "getScrubLineWidth", "setScrubLineWidth", "Lbr/com/xp/xpcharts/chart/candle/CandleChartAnimator;", "candleChartAnimator", "Lbr/com/xp/xpcharts/chart/candle/CandleChartAnimator;", "getCandleChartAnimator", "()Lbr/com/xp/xpcharts/chart/candle/CandleChartAnimator;", "setCandleChartAnimator", "(Lbr/com/xp/xpcharts/chart/candle/CandleChartAnimator;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "onScrubListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "getOnScrubListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "setOnScrubListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "onScrubEndListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "getOnScrubEndListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "setOnScrubEndListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "onScrubStartListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "getOnScrubStartListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "setOnScrubStartListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;)V", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "CoroutineDebuggingKt", "Landroid/graphics/Paint;", "_CREATION", "Landroid/graphics/Paint;", "ICustomTabsCallbackStubProxy", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "ICustomTabsCallback", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "_BOUNDARY", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "", "ICustomTabsCallback_Parcel", "Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsServiceDefault", "ArtificialStackFrames", "ICustomTabsCallbackDefault", "ICustomTabsCallbackStub", "()Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/candle/CandleChartView$dataSetObserver$1;", "Lbr/com/xp/xpcharts/chart/candle/CandleChartView$dataSetObserver$1;", "ICustomTabsService"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleChartView extends View implements ScrubGestureDetector.ScrubListener {
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsService = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean _CREATION;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Paint ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Path Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ArtificialStackFrames;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private ScrubGestureDetector WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private float ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final List<Float> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Paint ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Paint ICustomTabsCallback;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Path WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Path FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Path ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Path IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Paint ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final RectF IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final CandleChartView$dataSetObserver$1 ICustomTabsService;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private Animator ColorUtilsCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private ScaleHelper WakelockPlusApiCodec;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private Paint WakelockPlusApi;
    private CandleChartAdapter candleAdapter;
    private CandleChartAnimator candleChartAnimator;
    private boolean isScrubEnabled;
    private float maxCandleWidth;
    private float maxSpacing;
    private float minCandleHeight;
    private float minSpacing;
    private int negativeAlphaColor;
    private int negativeColor;
    private OnScrubEndListener onScrubEndListener;
    private OnScrubListener onScrubListener;
    private OnScrubStartListener onScrubStartListener;
    private int positiveAlphaColor;
    private int positiveColor;
    private int scrubLineColor;
    private float scrubLineWidth;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = i7 | i3;
        int i9 = ~(i8 | i6);
        int i10 = (~i6) | (~((~i3) | i2));
        int i11 = (~(i6 | i3)) | (~(i7 | i6)) | (~i8);
        int i12 = i2 + i3 + i5 + ((-953487067) * i4) + ((-1992133889) * i);
        int i13 = i12 * i12;
        int i14 = (1737059190 * i2) + 1765277696 + (1051104396 * i3) + (i9 * (-342977397)) + (342977397 * i10) + ((-342977397) * i11) + (1394081792 * i5) + ((-1703411712) * i4) + (1961361408 * i) + (907935744 * i13);
        int i15 = ((i2 * 272661978) - 2115615402) + (i3 * 272662804) + (i9 * WalletConstants.ERROR_CODE_UNKNOWN) + (i10 * (-413)) + (i11 * WalletConstants.ERROR_CODE_UNKNOWN) + (i5 * 272662391) + (i4 * 2077717299) + (i * 1957688713) + (i13 * 166854656);
        int i16 = i14 + (i15 * i15 * (-213778432));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CandleChartView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 4) != 0) {
            int i4 = ICustomTabsService + 101;
            ICustomTabsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            i = R.attr.FlutterError;
            int i6 = ICustomTabsCallbackStub + 33;
            ICustomTabsService = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.IsEnabledMessageCompanion;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    public static final /* synthetic */ void access$clearData(CandleChartView candleChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 9;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        candleChartView.Messages_gKt();
        int i4 = ICustomTabsService + 41;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$populateCandlePath(CandleChartView candleChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 55;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        candleChartView.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = ICustomTabsCallbackStub + 57;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 90 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v13, types: [br.com.xp.xpcharts.chart.candle.CandleChartView$dataSetObserver$1] */
    private CandleChartView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.scrubLineWidth = 1.0f;
        this.IsEnabledMessage = new RectF();
        this.FlutterError = new Path();
        this.IsEnabledMessageCompanion = new Path();
        this.ColorUtils = new Path();
        this.WakelockPlusApiCompanion = new Path();
        this.Messages_gKt = new Path();
        this.WakelockPlusApi = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.ToggleMessage = this.maxSpacing;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList();
        this.CoroutineDebuggingKt = -1;
        this._BOUNDARY = -1;
        this.ICustomTabsService = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.candle.CandleChartView$dataSetObserver$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    super.onChanged();
                    CandleChartView.access$populateCandlePath(this.IsEnabledMessage);
                    Object[] objArr = {this.IsEnabledMessage};
                    int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
                    CandleChartView.IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), objArr, -1490552195, 1490552198, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
                    return;
                }
                super.onChanged();
                CandleChartView.access$populateCandlePath(this.IsEnabledMessage);
                Object[] objArr2 = {this.IsEnabledMessage};
                int iColorUtilsCompanion2 = CancellableContinuationKt.ColorUtilsCompanion();
                CandleChartView.IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), objArr2, -1490552195, 1490552198, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i4 % 128;
                Object obj = null;
                if (i4 % 2 == 0) {
                    super.onInvalidated();
                    CandleChartView.access$clearData(this.IsEnabledMessage);
                    int i5 = ColorUtilsCompanion + 67;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
                super.onInvalidated();
                CandleChartView.access$clearData(this.IsEnabledMessage);
                obj.hashCode();
                throw null;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IPostMessageServiceDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        ColorUtilsCompanion(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        WakelockPlusApiCompanion();
        ToggleMessage();
        WakelockPlusApi();
        ToggleMessageCompanion();
    }

    public final void setCandleAdapter(CandleChartAdapter candleChartAdapter) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 91;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.candleAdapter = candleChartAdapter;
            int i3 = 12 / 0;
            if (candleChartAdapter == null) {
                return;
            }
        } else {
            this.candleAdapter = candleChartAdapter;
            if (candleChartAdapter == null) {
                return;
            }
        }
        candleChartAdapter.ColorUtils(this.ICustomTabsService);
        int i4 = ICustomTabsCallbackStub + 61;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMinSpacing(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 27;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            this.minSpacing = f;
            int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
            IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this}, -1317896620, 1317896622, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
            throw null;
        }
        this.minSpacing = f;
        int iColorUtilsCompanion2 = CancellableContinuationKt.ColorUtilsCompanion();
        IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this}, -1317896620, 1317896622, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion2);
        int i3 = ICustomTabsService + 41;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setMaxSpacing(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 45;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        this.maxSpacing = f;
        int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
        IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this}, -1317896620, 1317896622, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
        int i4 = ICustomTabsCallbackStub + 93;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setMaxCandleWidth(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 25;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        this.maxCandleWidth = f;
        int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
        IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this}, -1317896620, 1317896622, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
        int i4 = ICustomTabsCallbackStub + 21;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setScrubLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService + 51;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.scrubLineColor = i;
        invalidate();
        int i5 = ICustomTabsCallbackStub + 61;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPositiveColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 13;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 != 0) {
            this.positiveColor = i;
            invalidate();
        } else {
            this.positiveColor = i;
            invalidate();
            throw null;
        }
    }

    public final void setNegativeColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 21;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        this.negativeColor = i;
        invalidate();
        int i5 = ICustomTabsService + 107;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPositiveAlphaColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 75;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            this.positiveAlphaColor = i;
            invalidate();
            throw null;
        }
        this.positiveAlphaColor = i;
        invalidate();
        int i4 = ICustomTabsService + 27;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }

    public final void setNegativeAlphaColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 125;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        this.negativeAlphaColor = i;
        invalidate();
        int i5 = ICustomTabsService + 71;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsService;
        int i3 = i2 + 41;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (scrubGestureDetector != null) {
            int i5 = i2 + 113;
            ICustomTabsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            scrubGestureDetector.IsEnabledMessage(z);
            if (i6 != 0) {
                throw null;
            }
            int i7 = ICustomTabsService + 15;
            ICustomTabsCallbackStub = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    public final void setScrubLineWidth(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 89;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.scrubLineWidth = f;
        invalidate();
        int i4 = ICustomTabsService + 75;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Animator ArtificialStackFrames() {
        int i = 2 % 2;
        CandleChartAnimator candleChartAnimator = this.candleChartAnimator;
        if (candleChartAnimator == null || this.candleAdapter == null) {
            int i2 = ICustomTabsCallbackStub + 113;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        Intrinsics.checkNotNull(candleChartAnimator);
        CandleChartAdapter candleChartAdapter = this.candleAdapter;
        Intrinsics.checkNotNull(candleChartAdapter);
        Animator animatorIsEnabledMessage = candleChartAnimator.IsEnabledMessage(this, candleChartAdapter.IsEnabledMessageCompanion());
        int i4 = ICustomTabsService + 89;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return animatorIsEnabledMessage;
        }
        int i5 = 3 / 4;
        return animatorIsEnabledMessage;
    }

    private final void ColorUtilsCompanion(TypedArray p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 31;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        setPositiveColor(p0.getColor(R.styleable.ITrustedWebActivityCallbackStub, ContextCompat.getColor(getContext(), R.color.ColorUtilsCompanion)));
        setNegativeColor(p0.getColor(R.styleable.IPostMessageServiceStubProxy, ContextCompat.getColor(getContext(), R.color.FlutterError)));
        setPositiveAlphaColor(p0.getColor(R.styleable.ITrustedWebActivityServiceDefault, ContextCompat.getColor(getContext(), R.color.ColorUtils)));
        setNegativeAlphaColor(p0.getColor(R.styleable.ITrustedWebActivityCallback, ContextCompat.getColor(getContext(), R.color.WakelockPlusApi)));
        setScrubLineColor(p0.getColor(R.styleable.ITrustedWebActivityCallback_Parcel, ContextCompat.getColor(getContext(), R.color.ToggleMessageCompanion)));
        setScrubLineWidth(p0.getDimension(R.styleable.ITrustedWebActivityService, getResources().getDimension(R.dimen._BOUNDARY)));
        setMinSpacing(p0.getDimension(R.styleable.IPostMessageService_Parcel, getResources().getDimension(R.dimen._CREATION)));
        setMaxSpacing(p0.getDimension(R.styleable.ITrustedWebActivityCallbackDefault, getResources().getDimension(R.dimen.WakelockPlusApiCompanioncodec2)));
        setMaxCandleWidth(p0.getDimension(R.styleable.IEngagementSignalsCallbackStub, getResources().getDimension(R.dimen.WakelockPlusApiCompanionExternalSyntheticLambda0)));
        this._CREATION = p0.getBoolean(R.styleable.IPostMessageService, false);
        this.minCandleHeight = p0.getDimension(R.styleable.IPostMessageServiceStub, getResources().getDimension(R.dimen.ICustomTabsCallbackDefault));
        int i4 = ICustomTabsCallbackStub + 7;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        this.ToggleMessageCompanion.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ToggleMessageCompanion.setColor(this.positiveColor);
        this.ToggleMessageCompanion.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint = new Paint(this.ToggleMessageCompanion);
        this.ICustomTabsCallback = paint;
        paint.setColor(this.negativeColor);
        Paint paint2 = new Paint(this.ToggleMessageCompanion);
        this.ICustomTabsCallbackStub = paint2;
        paint2.setColor(this.positiveAlphaColor);
        Paint paint3 = new Paint(this.ToggleMessageCompanion);
        this.ICustomTabsServiceDefault = paint3;
        paint3.setColor(this.negativeAlphaColor);
        Paint paint4 = new Paint(1);
        this.WakelockPlusApi = paint4;
        paint4.setStyle(Paint.Style.STROKE);
        this.WakelockPlusApi.setStrokeWidth(this.scrubLineWidth);
        this.WakelockPlusApi.setColor(this.scrubLineColor);
        this.WakelockPlusApi.setStrokeCap(Paint.Cap.ROUND);
        int i2 = ICustomTabsCallbackStub + 121;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 111;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        if (isInEditMode()) {
            setCandleAdapter(new CandleChartAdapter());
            CandleChartAdapter candleChartAdapter = this.candleAdapter;
            Intrinsics.checkNotNull(candleChartAdapter);
            candleChartAdapter.IsEnabledMessage(CollectionsKt.arrayListOf(new Candle(5.0f, 10.0f, 8.0f, 6.0f, true), new Candle(25.0f, 50.0f, 38.0f, 30.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(30.0f, 50.0f, 32.0f, 31.0f, true), new Candle(45.0f, 50.0f, 48.0f, 46.0f, true), new Candle(20.0f, 30.0f, 28.0f, 22.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(5.0f, 12.0f, 10.0f, 5.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(20.0f, 30.0f, 28.0f, 22.0f, true)));
            int i4 = ICustomTabsService + 49;
            ICustomTabsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 27;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this._CREATION) {
            this.candleChartAnimator = new CandleChartAnimator();
            int i3 = ICustomTabsService + 65;
            ICustomTabsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop());
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(this.isScrubEnabled);
        setOnTouchListener(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int i2 = ICustomTabsCallbackStub + 111;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int iIsEnabledMessageCompanion;
        float fFlutterError;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 89;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        CandleChartAdapter candleChartAdapter = this.candleAdapter;
        if (candleChartAdapter != null) {
            int i5 = i2 + 41;
            ICustomTabsService = i5 % 128;
            int i6 = i5 % 2;
            this.FlutterError.reset();
            this.IsEnabledMessageCompanion.reset();
            this.ColorUtils.reset();
            this.WakelockPlusApiCompanion.reset();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
            IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this}, -1317896620, 1317896622, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion());
            float f = this.IsEnabledMessage.right;
            Integer numWakelockPlusApiCompanion = candleChartAdapter.WakelockPlusApiCompanion();
            if (numWakelockPlusApiCompanion != null) {
                int i7 = ICustomTabsService + 63;
                ICustomTabsCallbackStub = i7 % 128;
                if (i7 % 2 != 0) {
                    iIsEnabledMessageCompanion = numWakelockPlusApiCompanion.intValue();
                    int i8 = 59 / 0;
                } else {
                    iIsEnabledMessageCompanion = numWakelockPlusApiCompanion.intValue();
                }
            } else {
                iIsEnabledMessageCompanion = candleChartAdapter.IsEnabledMessageCompanion();
            }
            float f2 = f - (iIsEnabledMessageCompanion * this.ToggleMessage);
            this.WakelockPlusApiCompanioncodec2 = f2;
            float fIntValue = f2 / (candleChartAdapter.WakelockPlusApiCompanion() != null ? r5.intValue() : candleChartAdapter.IsEnabledMessageCompanion());
            this.ArtificialStackFrames = fIntValue;
            Float fValueOf = Float.valueOf(fIntValue);
            float fFloatValue = fValueOf.floatValue();
            float f3 = this.maxCandleWidth;
            if (fFloatValue <= f3) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                this.ArtificialStackFrames = f3;
                int i9 = ICustomTabsService + 77;
                ICustomTabsCallbackStub = i9 % 128;
                int i10 = i9 % 2;
            }
            float f4 = this.ArtificialStackFrames;
            this.ICustomTabsCallbackDefault = f4 / 8.0f;
            this.WakelockPlusApiCodec = new ScaleHelper(candleChartAdapter, this.IsEnabledMessage, f4, true);
            int iIsEnabledMessageCompanion2 = this._BOUNDARY;
            if (iIsEnabledMessageCompanion2 < 0) {
                int i11 = ICustomTabsService + 37;
                ICustomTabsCallbackStub = i11 % 128;
                if (i11 % 2 != 0) {
                    candleChartAdapter.IsEnabledMessageCompanion();
                    throw null;
                }
                iIsEnabledMessageCompanion2 = candleChartAdapter.IsEnabledMessageCompanion();
                int i12 = ICustomTabsCallbackStub + 111;
                ICustomTabsService = i12 % 128;
                int i13 = i12 % 2;
            }
            int iIsEnabledMessageCompanion3 = candleChartAdapter.IsEnabledMessageCompanion();
            for (int i14 = 0; i14 < iIsEnabledMessageCompanion3; i14++) {
                if (i14 < iIsEnabledMessageCompanion2) {
                    int i15 = ICustomTabsCallbackStub + 69;
                    ICustomTabsService = i15 % 128;
                    int i16 = i15 % 2;
                    float fFlutterError2 = candleChartAdapter.FlutterError(i14);
                    float fColorUtils = candleChartAdapter.ColorUtils(i14);
                    float fIsEnabledMessage = candleChartAdapter.IsEnabledMessage(i14);
                    float fColorUtilsCompanion = candleChartAdapter.ColorUtilsCompanion(i14);
                    ScaleHelper scaleHelper = this.WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(scaleHelper);
                    float fFlutterError3 = scaleHelper.FlutterError(fFlutterError2);
                    ScaleHelper scaleHelper2 = this.WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(scaleHelper2);
                    if (fFlutterError3 == scaleHelper2.FlutterError(fColorUtils)) {
                        int i17 = ICustomTabsCallbackStub + 17;
                        ICustomTabsService = i17 % 128;
                        if (i17 % 2 == 0) {
                            ScaleHelper scaleHelper3 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper3);
                            fFlutterError = scaleHelper3.FlutterError(fFlutterError2) % this.minCandleHeight;
                        } else {
                            ScaleHelper scaleHelper4 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper4);
                            fFlutterError = scaleHelper4.FlutterError(fFlutterError2) + this.minCandleHeight;
                        }
                    } else if (!candleChartAdapter.Messages_gKt(i14)) {
                        ScaleHelper scaleHelper5 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper5);
                        fFlutterError = scaleHelper5.FlutterError(fFlutterError2);
                    } else {
                        ScaleHelper scaleHelper6 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper6);
                        fFlutterError = scaleHelper6.FlutterError(fColorUtils);
                    }
                    float f5 = fFlutterError;
                    ScaleHelper scaleHelper7 = this.WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(scaleHelper7);
                    float fIsEnabledMessageCompanion = (scaleHelper7.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14)) + (this.ArtificialStackFrames / 2.0f)) - (this.ICustomTabsCallbackDefault / 2.0f);
                    int i18 = this.CoroutineDebuggingKt;
                    if (i18 < 0 || i14 == i18) {
                        if (candleChartAdapter.Messages_gKt(i14)) {
                            Path path = this.FlutterError;
                            ScaleHelper scaleHelper8 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper8);
                            float fIsEnabledMessageCompanion2 = scaleHelper8.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                            ScaleHelper scaleHelper9 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper9);
                            float fFlutterError4 = scaleHelper9.FlutterError(fFlutterError2);
                            ScaleHelper scaleHelper10 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper10);
                            path.addRect(fIsEnabledMessageCompanion2, fFlutterError4, scaleHelper10.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14)) + this.ArtificialStackFrames, f5, Path.Direction.CW);
                            Path path2 = this.FlutterError;
                            ScaleHelper scaleHelper11 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper11);
                            float fFlutterError5 = scaleHelper11.FlutterError(fColorUtilsCompanion);
                            ScaleHelper scaleHelper12 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper12);
                            float fIsEnabledMessageCompanion3 = scaleHelper12.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                            float f6 = this.ArtificialStackFrames / 2.0f;
                            float f7 = this.ICustomTabsCallbackDefault / 2.0f;
                            ScaleHelper scaleHelper13 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper13);
                            path2.addRect(fIsEnabledMessageCompanion, fFlutterError5, fIsEnabledMessageCompanion3 + f6 + f7, scaleHelper13.FlutterError(fIsEnabledMessage), Path.Direction.CW);
                        } else {
                            Path path3 = this.IsEnabledMessageCompanion;
                            ScaleHelper scaleHelper14 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper14);
                            float fIsEnabledMessageCompanion4 = scaleHelper14.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                            ScaleHelper scaleHelper15 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper15);
                            float fFlutterError6 = scaleHelper15.FlutterError(fColorUtils);
                            ScaleHelper scaleHelper16 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper16);
                            path3.addRect(fIsEnabledMessageCompanion4, fFlutterError6, scaleHelper16.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14)) + this.ArtificialStackFrames, f5, Path.Direction.CW);
                            Path path4 = this.IsEnabledMessageCompanion;
                            ScaleHelper scaleHelper17 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper17);
                            float fFlutterError7 = scaleHelper17.FlutterError(fColorUtilsCompanion);
                            ScaleHelper scaleHelper18 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper18);
                            float fIsEnabledMessageCompanion5 = scaleHelper18.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                            float f8 = this.ArtificialStackFrames / 2.0f;
                            float f9 = this.ICustomTabsCallbackDefault / 2.0f;
                            ScaleHelper scaleHelper19 = this.WakelockPlusApiCodec;
                            Intrinsics.checkNotNull(scaleHelper19);
                            path4.addRect(fIsEnabledMessageCompanion, fFlutterError7, fIsEnabledMessageCompanion5 + f8 + f9, scaleHelper19.FlutterError(fIsEnabledMessage), Path.Direction.CW);
                        }
                    } else if (candleChartAdapter.Messages_gKt(i14)) {
                        int i19 = ICustomTabsService + 25;
                        ICustomTabsCallbackStub = i19 % 128;
                        int i20 = i19 % 2;
                        Path path5 = this.ColorUtils;
                        ScaleHelper scaleHelper20 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper20);
                        float fIsEnabledMessageCompanion6 = scaleHelper20.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                        ScaleHelper scaleHelper21 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper21);
                        float fFlutterError8 = scaleHelper21.FlutterError(fFlutterError2);
                        ScaleHelper scaleHelper22 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper22);
                        path5.addRect(fIsEnabledMessageCompanion6, fFlutterError8, scaleHelper22.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14)) + this.ArtificialStackFrames, f5, Path.Direction.CW);
                        Path path6 = this.ColorUtils;
                        ScaleHelper scaleHelper23 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper23);
                        float fFlutterError9 = scaleHelper23.FlutterError(fColorUtilsCompanion);
                        ScaleHelper scaleHelper24 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper24);
                        float fIsEnabledMessageCompanion7 = scaleHelper24.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                        float f10 = this.ArtificialStackFrames / 2.0f;
                        float f11 = this.ICustomTabsCallbackDefault / 2.0f;
                        ScaleHelper scaleHelper25 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper25);
                        path6.addRect(fIsEnabledMessageCompanion, fFlutterError9, fIsEnabledMessageCompanion7 + f10 + f11, scaleHelper25.FlutterError(fIsEnabledMessage), Path.Direction.CW);
                    } else {
                        Path path7 = this.WakelockPlusApiCompanion;
                        ScaleHelper scaleHelper26 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper26);
                        float fIsEnabledMessageCompanion8 = scaleHelper26.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                        ScaleHelper scaleHelper27 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper27);
                        float fFlutterError10 = scaleHelper27.FlutterError(fColorUtils);
                        ScaleHelper scaleHelper28 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper28);
                        path7.addRect(fIsEnabledMessageCompanion8, fFlutterError10, scaleHelper28.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14)) + this.ArtificialStackFrames, f5, Path.Direction.CW);
                        Path path8 = this.WakelockPlusApiCompanion;
                        ScaleHelper scaleHelper29 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper29);
                        float fFlutterError11 = scaleHelper29.FlutterError(fColorUtilsCompanion);
                        ScaleHelper scaleHelper30 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper30);
                        float fIsEnabledMessageCompanion9 = scaleHelper30.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(i14));
                        float f12 = this.ArtificialStackFrames / 2.0f;
                        float f13 = this.ICustomTabsCallbackDefault / 2.0f;
                        ScaleHelper scaleHelper31 = this.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(scaleHelper31);
                        path8.addRect(fIsEnabledMessageCompanion, fFlutterError11, fIsEnabledMessageCompanion9 + f12 + f13, scaleHelper31.FlutterError(fIsEnabledMessage), Path.Direction.CW);
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(Float.valueOf(fIsEnabledMessageCompanion));
                }
            }
        }
        invalidate();
    }

    public final void ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 55;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        this._BOUNDARY = p0;
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = ICustomTabsCallbackStub + 101;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CandleChartView candleChartView = (CandleChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService;
        int i3 = i2 + 105;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        Animator animator = candleChartView.ColorUtilsCompanion;
        if (animator != null) {
            int i5 = i2 + 43;
            ICustomTabsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            animator.cancel();
            int i7 = ICustomTabsService + 23;
            ICustomTabsCallbackStub = i7 % 128;
            int i8 = i7 % 2;
        }
        Animator animatorArtificialStackFrames = candleChartView.ArtificialStackFrames();
        candleChartView.ColorUtilsCompanion = animatorArtificialStackFrames;
        if (animatorArtificialStackFrames == null) {
            return null;
        }
        animatorArtificialStackFrames.start();
        return null;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 93;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.reset();
        this.IsEnabledMessageCompanion.reset();
        this.ColorUtils.reset();
        this.WakelockPlusApiCompanion.reset();
        invalidate();
        int i4 = ICustomTabsService + 3;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int iIsEnabledMessageCompanion;
        CandleChartView candleChartView = (CandleChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 3;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        CandleChartAdapter candleChartAdapter = candleChartView.candleAdapter;
        if (candleChartAdapter != null) {
            float f = candleChartView.IsEnabledMessage.right;
            Integer numWakelockPlusApiCompanion = candleChartAdapter.WakelockPlusApiCompanion();
            if (numWakelockPlusApiCompanion != null) {
                int i4 = ICustomTabsCallbackStub + 37;
                ICustomTabsService = i4 % 128;
                int i5 = i4 % 2;
                iIsEnabledMessageCompanion = numWakelockPlusApiCompanion.intValue();
            } else {
                iIsEnabledMessageCompanion = candleChartAdapter.IsEnabledMessageCompanion();
            }
            float f2 = f / iIsEnabledMessageCompanion;
            Float fValueOf = Float.valueOf(f2);
            float fFloatValue = fValueOf.floatValue();
            float f3 = candleChartView.maxCandleWidth;
            if (fFloatValue <= f3) {
                int i6 = ICustomTabsCallbackStub + 119;
                ICustomTabsService = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 26 / 0;
                }
                fValueOf = null;
            }
            if (fValueOf != null) {
                int i8 = ICustomTabsCallbackStub + 59;
                ICustomTabsService = i8 % 128;
                int i9 = i8 % 2;
                f2 = f3;
            }
            float f4 = f2 * 0.3f;
            candleChartView.ToggleMessage = f4;
            float f5 = candleChartView.minSpacing;
            if (f4 < f5) {
                candleChartView.ToggleMessage = f5;
                return null;
            }
            float f6 = candleChartView.maxSpacing;
            if (f4 > f6) {
                candleChartView.ToggleMessage = f6;
            }
        }
        return null;
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 83;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        int i4 = ICustomTabsCallbackStub + 113;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
    }

    private static int IsEnabledMessage(List<Float> p0, float p1) {
        int i = 2 % 2;
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            return iBinarySearch;
        }
        int i2 = (-1) - iBinarySearch;
        if (i2 == 0) {
            return i2;
        }
        if (i2 == p0.size()) {
            int i3 = ICustomTabsCallbackStub + 93;
            ICustomTabsService = i3 % 128;
            int i4 = i3 % 2;
            return (-2) - iBinarySearch;
        }
        int i5 = (-2) - iBinarySearch;
        if (p0.get(i2).floatValue() - p1 > p1 - p0.get(i5).floatValue()) {
            int i6 = ICustomTabsService + 57;
            ICustomTabsCallbackStub = i6 % 128;
            int i7 = i6 % 2;
            i2 = i5;
        }
        int i8 = ICustomTabsCallbackStub + 27;
        ICustomTabsService = i8 % 128;
        int i9 = i8 % 2;
        return i2;
    }

    private final void FlutterError(int p0) {
        CandleChartAdapter candleChartAdapter;
        int i = 2 % 2;
        int i2 = ICustomTabsService + 113;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            candleChartAdapter = this.candleAdapter;
            int i3 = 85 / 0;
            if (candleChartAdapter == null) {
                return;
            }
        } else {
            candleChartAdapter = this.candleAdapter;
            if (candleChartAdapter == null) {
                return;
            }
        }
        ScaleHelper scaleHelper = this.WakelockPlusApiCodec;
        if (scaleHelper != null) {
            float fIsEnabledMessageCompanion = (scaleHelper.IsEnabledMessageCompanion(CandleChartAdapter.IsEnabledMessageCompanion(p0)) + (this.ArtificialStackFrames / 2.0f)) - (this.ICustomTabsCallbackDefault / 2.0f);
            this.Messages_gKt.reset();
            this.Messages_gKt.moveTo(fIsEnabledMessageCompanion, this.IsEnabledMessage.bottom);
            this.Messages_gKt.lineTo(fIsEnabledMessageCompanion, scaleHelper.FlutterError(candleChartAdapter.IsEnabledMessage(p0)) + (Resources.getSystem().getDisplayMetrics().density * 5.0f));
            this.Messages_gKt.moveTo(fIsEnabledMessageCompanion, scaleHelper.FlutterError(candleChartAdapter.ColorUtilsCompanion(p0)) - (Resources.getSystem().getDisplayMetrics().density * 5.0f));
            this.Messages_gKt.lineTo(fIsEnabledMessageCompanion, this.IsEnabledMessage.top);
            this.CoroutineDebuggingKt = p0;
            int i4 = ICustomTabsService + 43;
            ICustomTabsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setIndexSelected(int index) {
        int i = 2 % 2;
        if (index >= 0) {
            FlutterError(index);
            int i2 = ICustomTabsCallbackStub + 71;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
        } else {
            this.Messages_gKt.reset();
            this.CoroutineDebuggingKt = -1;
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        invalidate();
        int i4 = ICustomTabsCallbackStub + 47;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CandleChartView candleChartView = (CandleChartView) objArr[0];
        Canvas canvas = (Canvas) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(canvas, "");
        super.onDraw(canvas);
        canvas.drawPath(candleChartView.FlutterError, candleChartView.ToggleMessageCompanion);
        Path path = candleChartView.IsEnabledMessageCompanion;
        Paint paint = candleChartView.ICustomTabsCallback;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint = null;
        }
        canvas.drawPath(path, paint);
        Path path2 = candleChartView.ColorUtils;
        Paint paint2 = candleChartView.ICustomTabsCallbackStub;
        if (paint2 == null) {
            int i2 = ICustomTabsCallbackStub + 53;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint2 = null;
        }
        canvas.drawPath(path2, paint2);
        Path path3 = candleChartView.WakelockPlusApiCompanion;
        Paint paint3 = candleChartView.ICustomTabsServiceDefault;
        if (paint3 == null) {
            int i4 = ICustomTabsService + 51;
            ICustomTabsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint3 = null;
        }
        canvas.drawPath(path3, paint3);
        canvas.drawPath(candleChartView.Messages_gKt, candleChartView.WakelockPlusApi);
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CandleChartView candleChartView = (CandleChartView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int iIntValue3 = ((Number) objArr[3]).intValue();
        int iIntValue4 = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsService + 79;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            super.onSizeChanged(iIntValue, iIntValue2, iIntValue3, iIntValue4);
            candleChartView.WakelockPlusApiCodec();
            int i3 = 44 / 0;
            return null;
        }
        super.onSizeChanged(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        candleChartView.WakelockPlusApiCodec();
        return null;
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 31;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            super.setPadding(left, top, right, bottom);
            WakelockPlusApiCodec();
        } else {
            super.setPadding(left, top, right, bottom);
            WakelockPlusApiCodec();
            throw null;
        }
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 7;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanioncodec2();
            WakelockPlusApiCompanionExternalSyntheticLambda0();
            int i3 = 64 / 0;
        } else {
            WakelockPlusApiCompanioncodec2();
            WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        int i4 = ICustomTabsService + 87;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 69;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, f));
            WakelockPlusApiCompanionExternalSyntheticLambda0();
            invalidate();
        } else {
            FlutterError(IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, f));
            WakelockPlusApiCompanionExternalSyntheticLambda0();
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 3;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.reset();
        this.CoroutineDebuggingKt = -1;
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        invalidate();
        int i4 = ICustomTabsService + 83;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 113;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 105;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 33;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        this.onScrubStartListener = onScrubStartListener;
        int i5 = i3 + 19;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 27;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.onScrubListener = onScrubListener;
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
    }

    public final void setOnScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 71;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        this.onScrubEndListener = onScrubEndListener;
        int i5 = i3 + 43;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinCandleHeight(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 37;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.minCandleHeight = f;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
    }

    public final void setCandleChartAnimator(CandleChartAnimator candleChartAnimator) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 119;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.candleChartAnimator = candleChartAnimator;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 87;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 35;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this._BOUNDARY = -1;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        Object[] objArr = {this, Integer.valueOf(p0), Integer.valueOf(p1), Integer.valueOf(p2), Integer.valueOf(p3)};
        int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
        IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), objArr, -1925381763, 1925381763, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
        IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this, p0}, 102784856, -102784855, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    public final boolean isScrubEnabled() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 29;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isScrubEnabled;
        int i4 = i2 + 63;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final float getScrubLineWidth() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 19;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        float f = this.scrubLineWidth;
        int i5 = i2 + 23;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public final int getScrubLineColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 1;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scrubLineColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getPositiveColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 43;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        int i4 = i2 % 2;
        int i5 = this.positiveColor;
        int i6 = i3 + 71;
        ICustomTabsCallbackStub = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 10 / 0;
        }
        return i5;
    }

    public final int getPositiveAlphaColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 57;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return this.positiveAlphaColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OnScrubStartListener getOnScrubStartListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 79;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        OnScrubStartListener onScrubStartListener = this.onScrubStartListener;
        int i4 = i3 + 29;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return onScrubStartListener;
    }

    public final OnScrubListener getOnScrubListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 65;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        int i4 = i2 % 2;
        OnScrubListener onScrubListener = this.onScrubListener;
        int i5 = i3 + 75;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return onScrubListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OnScrubEndListener getOnScrubEndListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 81;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onScrubEndListener;
        }
        throw null;
    }

    public final int getNegativeColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 79;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.negativeColor;
        int i6 = i2 + 29;
        ICustomTabsService = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getNegativeAlphaColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsService;
        int i3 = i2 + 93;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.negativeAlphaColor;
        int i6 = i2 + 117;
        ICustomTabsCallbackStub = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final float getMinSpacing() {
        float f;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 13;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        if (i2 % 2 == 0) {
            f = this.minSpacing;
            int i4 = 43 / 0;
        } else {
            f = this.minSpacing;
        }
        int i5 = i3 + 57;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        throw null;
    }

    public final float getMinCandleHeight() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 39;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        float f = this.minCandleHeight;
        int i5 = i2 + 37;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public final float getMaxSpacing() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 119;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.maxSpacing;
        int i4 = i3 + 95;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final float getMaxCandleWidth() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 67;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.maxCandleWidth;
        }
        throw null;
    }

    public final CandleChartAnimator getCandleChartAnimator() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 51;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        CandleChartAnimator candleChartAnimator = this.candleChartAnimator;
        int i5 = i2 + 99;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
        return candleChartAnimator;
    }

    public final CandleChartAdapter getCandleAdapter() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 51;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        CandleChartAdapter candleChartAdapter = this.candleAdapter;
        int i5 = i2 + 51;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
        return candleChartAdapter;
    }

    protected final void ColorUtilsCompanion() {
        int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
        IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this}, -1490552195, 1490552198, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    private final void IsEnabledMessageCompanion() {
        int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
        IsEnabledMessageCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this}, -1317896620, 1317896622, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CandleChartView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CandleChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }
}
