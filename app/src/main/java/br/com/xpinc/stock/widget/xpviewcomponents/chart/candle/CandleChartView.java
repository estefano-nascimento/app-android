package br.com.xpinc.stock.widget.xpviewcomponents.chart.candle;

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
import androidx.databinding.BindingAdapter;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u009b\u00012\u00020\u00012\u00020\u0002:\u0002\u009b\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J%\u0010\u0019\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u000e\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0019\u0010\u001fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0018J\u0015\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\n¢\u0006\u0004\b!\u0010\u0018J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J/\u0010%\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b%\u0010&J/\u0010+\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010&J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u001eH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\u0015R.\u00100\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u00106\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010<\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R*\u0010?\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u00107\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R\"\u0010B\u001a\u00020\u001e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R*\u0010E\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u0018R*\u0010J\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010H\"\u0004\bL\u0010\u0018R*\u0010M\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010F\u001a\u0004\bN\u0010H\"\u0004\bO\u0010\u0018R*\u0010P\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010F\u001a\u0004\bQ\u0010H\"\u0004\bR\u0010\u0018R*\u0010S\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010F\u001a\u0004\bT\u0010H\"\u0004\bU\u0010\u0018R*\u0010W\u001a\u00020V2\u0006\u0010/\u001a\u00020V8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bW\u0010Y\"\u0004\bZ\u0010[R*\u0010\\\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u00107\u001a\u0004\b]\u00109\"\u0004\b^\u0010;R$\u0010`\u001a\u0004\u0018\u00010_8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010f8\u0004@\u0004X\u0085\f¢\u0006\u0006\n\u0004\b\u0017\u0010gR\u0016\u0010\u001b\u001a\u0004\u0018\u00010f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR$\u0010k\u001a\u0004\u0018\u00010j8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR$\u0010r\u001a\u0004\u0018\u00010q8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR$\u0010y\u001a\u0004\u0018\u00010x8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u0016\u0010,\u001a\u00020\u007f8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u0019\u001a\u00030\u0082\u00018\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0083\u0001R\u0016\u0010\u0017\u001a\u00030\u0082\u00018\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bh\u0010\u0083\u0001R\u0017\u0010\u0016\u001a\u00030\u0082\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0083\u0001R\u0016\u0010\u001a\u001a\u00030\u0082\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010\u0083\u0001R\u0017\u0010h\u001a\u00030\u0082\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0001R\u0019\u0010\u001c\u001a\u00030\u0086\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u0014\u001a\u00030\u0086\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0088\u0001R\u0018\u0010\u008a\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u00107R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u0091\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u00107R\u0017\u0010\u008f\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u00107R\u0018\u0010\u0087\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u00107R\u0018\u0010\u0085\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010FR\u0018\u0010\u008c\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010FR\u0017\u0010\u0097\u0001\u001a\u00020V8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010XR\u0019\u0010\u0095\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b\u0012\u0010\u0088\u0001R\u0019\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b\u0014\u0010\u0088\u0001R\u0019\u0010\u0092\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0083.¢\u0006\u0007\n\u0005\b\u0019\u0010\u0088\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0098\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0099\u0001"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;", "Landroid/view/View;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ToggleMessage", "()V", "ToggleMessageCompanion", "ColorUtilsCompanion", "(I)V", "IsEnabledMessage", "Messages_gKt", "ColorUtils", "WakelockPlusApi", "", "", "(Ljava/util/List;F)I", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "FlutterError", "(FF)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAdapter;", "value", "candleAdapter", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAdapter;", "getCandleAdapter", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAdapter;", "setCandleAdapter", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAdapter;)V", "minSpacing", CoreConstants.Wrapper.Type.FLUTTER, "getMinSpacing", "()F", "setMinSpacing", "(F)V", "maxSpacing", "getMaxSpacing", "setMaxSpacing", "maxCandleWidth", "getMaxCandleWidth", "setMaxCandleWidth", "minCandleHeight", "getMinCandleHeight", "setMinCandleHeight", "scrubLineColor", "I", "getScrubLineColor", "()I", "setScrubLineColor", "positiveColor", "getPositiveColor", "setPositiveColor", "negativeColor", "getNegativeColor", "setNegativeColor", "positiveAlphaColor", "getPositiveAlphaColor", "setPositiveAlphaColor", "negativeAlphaColor", "getNegativeAlphaColor", "setNegativeAlphaColor", "", "isScrubEnabled", "Z", "()Z", "setScrubEnabled", "(Z)V", "scrubLineWidth", "getScrubLineWidth", "setScrubLineWidth", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAnimator;", "candleChartAnimator", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAnimator;", "getCandleChartAnimator", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAnimator;", "setCandleChartAnimator", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAnimator;)V", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "WakelockPlusApiCompanion", "()Landroid/animation/Animator;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "onScrubListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "getOnScrubListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "setOnScrubListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "onScrubEndListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "getOnScrubEndListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "setOnScrubEndListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "onScrubStartListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "getOnScrubStartListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "setOnScrubStartListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;)V", "Landroid/graphics/RectF;", "WakelockPlusApiCompanioncodec2", "Landroid/graphics/RectF;", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "WakelockPlusApiCodec", "_CREATION", "Landroid/graphics/Paint;", "ICustomTabsCallbackDefault", "Landroid/graphics/Paint;", "ICustomTabsCallbackStub", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "ICustomTabsCallback", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "_BOUNDARY", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "", "ICustomTabsServiceDefault", "Ljava/util/List;", "ArtificialStackFrames", "ICustomTabsCallbackStubProxy", "WakelockPlusApiCompanionExternalSyntheticLambda0", "CoroutineDebuggingKt", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView$dataSetObserver$1;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView$dataSetObserver$1;", "ICustomTabsCallback_Parcel", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleChartView extends View implements ScrubGestureDetector.ScrubListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsService = 0;
    private static int ICustomTabsServiceStub = 0;
    private static int ICustomTabsServiceStubProxy = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final CandleChartView$dataSetObserver$1 ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    protected Animator IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private int _CREATION;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private ScrubGestureDetector WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private Paint WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final List<Float> ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Paint ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Paint ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Path IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Paint ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Paint ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Path Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Path ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Path ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private int ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final RectF FlutterError;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private ScaleHelper WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final Path WakelockPlusApiCompanion;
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

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~((~i) | i8 | i2);
        int i11 = i9 | i10;
        int i12 = ~(i8 | i2);
        int i13 = (~(i | i7)) | (~(i7 | i4)) | i10;
        int i14 = i2 + i4 + i3 + (1787548100 * i5) + (1101416392 * i6);
        int i15 = i14 * i14;
        int i16 = (((-61410478) * i2) - 623378432) + (561581232 * i4) + (i11 * (-311495855)) + ((-311495855) * i12) + (311495855 * i13) + (250085376 * i3) + ((-778043392) * i5) + ((-46137344) * i6) + (324403200 * i15);
        int i17 = (i2 * (-930662234)) + 656878810 + (i4 * (-930660720)) + (i11 * (-757)) + (i12 * (-757)) + (i13 * 757) + (i3 * (-930661477)) + (i5 * 2052861356) + (i6 * 749768216) + (i15 * (-2028863488));
        int i18 = i16 + (i17 * i17 * (-1850081280));
        return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public static final /* synthetic */ void FlutterError(CandleChartView candleChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 27;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        candleChartView.Messages_gKt();
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(CandleChartView candleChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 87;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        candleChartView.ToggleMessageCompanion();
        int i4 = ICustomTabsServiceStubProxy + 61;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setCandleAdapter(br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView.ICustomTabsServiceStubProxy
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView.ICustomTabsServiceStub = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            r3.candleAdapter = r4
            r1 = 39
            int r1 = r1 / 0
            if (r4 == 0) goto L22
            goto L1b
        L17:
            r3.candleAdapter = r4
            if (r4 == 0) goto L22
        L1b:
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView$dataSetObserver$1 r1 = r3.ICustomTabsCallback_Parcel
            android.database.DataSetObserver r1 = (android.database.DataSetObserver) r1
            r4.ColorUtils(r1)
        L22:
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView.ICustomTabsServiceStubProxy
            int r4 = r4 + 27
            int r1 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView.ICustomTabsServiceStub = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView.setCandleAdapter(br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter):void");
    }

    public final void setMinSpacing(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 19;
        ICustomTabsServiceStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.minSpacing = f;
            ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 223841822, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -223841820, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            throw null;
        }
        this.minSpacing = f;
        ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 223841822, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -223841820, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        int i3 = ICustomTabsServiceStub + 77;
        ICustomTabsServiceStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setMaxSpacing(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 83;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.maxSpacing = f;
            ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 223841822, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -223841820, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.maxSpacing = f;
        ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 223841822, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -223841820, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        int i3 = ICustomTabsServiceStub + 35;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setMaxCandleWidth(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 19;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.maxCandleWidth = f;
        ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 223841822, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -223841820, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        int i4 = ICustomTabsServiceStub + 115;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setScrubLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 11;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.scrubLineColor = i;
        invalidate();
        int i5 = ICustomTabsServiceStub + 11;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPositiveColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 81;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        this.positiveColor = i;
        invalidate();
        int i5 = ICustomTabsServiceStub + 9;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNegativeColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 93;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.negativeColor = i;
        invalidate();
        int i5 = ICustomTabsServiceStubProxy + 15;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPositiveAlphaColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 123;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        this.positiveAlphaColor = i;
        invalidate();
        int i5 = ICustomTabsServiceStubProxy + 7;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setNegativeAlphaColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 21;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 == 0) {
            this.negativeAlphaColor = i;
            invalidate();
        } else {
            this.negativeAlphaColor = i;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 95;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.isScrubEnabled = z;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.WakelockPlusApiCodec;
        if (scrubGestureDetector != null) {
            scrubGestureDetector.IsEnabledMessage(z);
        }
        int i3 = ICustomTabsServiceStubProxy + 67;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setScrubLineWidth(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 93;
        ICustomTabsServiceStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.scrubLineWidth = f;
            invalidate();
            throw null;
        }
        this.scrubLineWidth = f;
        invalidate();
        int i3 = ICustomTabsServiceStub + 123;
        ICustomTabsServiceStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final Animator WakelockPlusApiCompanion() {
        int i = 2 % 2;
        CandleChartAnimator candleChartAnimator = this.candleChartAnimator;
        if (candleChartAnimator == null) {
            return null;
        }
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 103;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this.candleAdapter == null) {
            return null;
        }
        int i4 = i2 + 79;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        Intrinsics.checkNotNull(candleChartAnimator);
        CandleChartAdapter candleChartAdapter = this.candleAdapter;
        Intrinsics.checkNotNull(candleChartAdapter);
        Animator animatorColorUtilsCompanion = candleChartAnimator.ColorUtilsCompanion(this, candleChartAdapter.IsEnabledMessageCompanion());
        int i6 = ICustomTabsServiceStub + 7;
        ICustomTabsServiceStubProxy = i6 % 128;
        int i7 = i6 % 2;
        return animatorColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView$dataSetObserver$1] */
    public CandleChartView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.scrubLineWidth = 1.0f;
        this.FlutterError = new RectF();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Path();
        this.ToggleMessageCompanion = new Path();
        this.Messages_gKt = new Path();
        this.WakelockPlusApiCompanion = new Path();
        this.WakelockPlusApi = new Paint(1);
        this.ToggleMessage = new Paint(1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.maxSpacing;
        this.ArtificialStackFrames = new ArrayList();
        this._CREATION = -1;
        this.ICustomTabsCallback = -1;
        this.ICustomTabsCallback_Parcel = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 23;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    CandleChartView.IsEnabledMessageCompanion(this.IsEnabledMessage);
                    CandleChartView.ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
                    int i3 = 48 / 0;
                    return;
                }
                super.onChanged();
                CandleChartView.IsEnabledMessageCompanion(this.IsEnabledMessage);
                CandleChartView.ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 65;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                CandleChartView.FlutterError(this.IsEnabledMessage);
                int i4 = ColorUtils + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        IsEnabledMessageCompanion(context, null, R.attr.ColorUtils, R.style.ColorUtilsCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView$dataSetObserver$1] */
    public CandleChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.scrubLineWidth = 1.0f;
        this.FlutterError = new RectF();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Path();
        this.ToggleMessageCompanion = new Path();
        this.Messages_gKt = new Path();
        this.WakelockPlusApiCompanion = new Path();
        this.WakelockPlusApi = new Paint(1);
        this.ToggleMessage = new Paint(1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.maxSpacing;
        this.ArtificialStackFrames = new ArrayList();
        this._CREATION = -1;
        this.ICustomTabsCallback = -1;
        this.ICustomTabsCallback_Parcel = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 23;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    CandleChartView.IsEnabledMessageCompanion(this.IsEnabledMessage);
                    CandleChartView.ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
                    int i3 = 48 / 0;
                    return;
                }
                super.onChanged();
                CandleChartView.IsEnabledMessageCompanion(this.IsEnabledMessage);
                CandleChartView.ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 65;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                CandleChartView.FlutterError(this.IsEnabledMessage);
                int i4 = ColorUtils + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, R.attr.ColorUtils, R.style.ColorUtilsCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView$dataSetObserver$1] */
    public CandleChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.scrubLineWidth = 1.0f;
        this.FlutterError = new RectF();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Path();
        this.ToggleMessageCompanion = new Path();
        this.Messages_gKt = new Path();
        this.WakelockPlusApiCompanion = new Path();
        this.WakelockPlusApi = new Paint(1);
        this.ToggleMessage = new Paint(1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.maxSpacing;
        this.ArtificialStackFrames = new ArrayList();
        this._CREATION = -1;
        this.ICustomTabsCallback = -1;
        this.ICustomTabsCallback_Parcel = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 23;
                FlutterError = i22 % 128;
                if (i22 % 2 != 0) {
                    super.onChanged();
                    CandleChartView.IsEnabledMessageCompanion(this.IsEnabledMessage);
                    CandleChartView.ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
                    int i3 = 48 / 0;
                    return;
                }
                super.onChanged();
                CandleChartView.IsEnabledMessageCompanion(this.IsEnabledMessage);
                CandleChartView.ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 65;
                FlutterError = i22 % 128;
                int i3 = i22 % 2;
                super.onInvalidated();
                CandleChartView.FlutterError(this.IsEnabledMessage);
                int i4 = ColorUtils + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        IsEnabledMessageCompanion(context, attributeSet, i, R.style.ColorUtilsCompanion);
    }

    private final void IsEnabledMessageCompanion(Context p0, AttributeSet p1, int p2, int p3) {
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, R.styleable.IEngagementSignalsCallback_Parcel, p2, p3);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setPositiveColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageServiceStubProxy, ContextExtensionKt.ColorUtils(p0, R.color.ColorUtils)));
        setNegativeColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageService_Parcel, ContextExtensionKt.ColorUtils(p0, R.color.ToggleMessageCompanion)));
        setPositiveAlphaColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ITrustedWebActivityCallbackDefault, ContextExtensionKt.ColorUtils(p0, R.color.ColorUtils)));
        setNegativeAlphaColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageServiceStub, ContextExtensionKt.ColorUtils(p0, R.color.ToggleMessageCompanion)));
        setScrubLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ITrustedWebActivityCallback_Parcel, ContextExtensionKt.ColorUtils(p0, R.color.WakelockPlusApiCodec)));
        setScrubLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityCallbackStub, getResources().getDimension(R.dimen.WakelockPlusApiCompanion)));
        setMinSpacing(typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityCallback, getResources().getDimension(R.dimen.ToggleMessageCompanion)));
        setMaxSpacing(typedArrayObtainStyledAttributes.getDimension(R.styleable.IPostMessageServiceDefault, getResources().getDimension(R.dimen.Messages_gKt)));
        setMaxCandleWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.IEngagementSignalsCallbackStubProxy, getResources().getDimension(R.dimen.IsEnabledMessage)));
        this.CoroutineDebuggingKt = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IEngagementSignalsCallbackStub, false);
        this.minCandleHeight = typedArrayObtainStyledAttributes.getDimension(R.styleable.IPostMessageService, getResources().getDimension(R.dimen.ToggleMessage));
        typedArrayObtainStyledAttributes.recycle();
        this.ToggleMessage.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ToggleMessage.setColor(this.positiveColor);
        this.ToggleMessage.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint = new Paint(this.ToggleMessage);
        this.ICustomTabsCallbackStubProxy = paint;
        paint.setColor(this.negativeColor);
        Paint paint2 = new Paint(this.ToggleMessage);
        this.ICustomTabsCallbackStub = paint2;
        paint2.setColor(this.positiveAlphaColor);
        Paint paint3 = new Paint(this.ToggleMessage);
        this.ICustomTabsServiceDefault = paint3;
        paint3.setColor(this.negativeAlphaColor);
        Paint paint4 = new Paint(1);
        this.WakelockPlusApi = paint4;
        paint4.setStyle(Paint.Style.STROKE);
        this.WakelockPlusApi.setStrokeWidth(this.scrubLineWidth);
        this.WakelockPlusApi.setColor(this.scrubLineColor);
        this.WakelockPlusApi.setStrokeCap(Paint.Cap.ROUND);
        ToggleMessage();
        if (this.CoroutineDebuggingKt) {
            this.candleChartAnimator = new CandleChartAnimator();
        }
        if (isInEditMode()) {
            setCandleAdapter(new CandleChartAdapter());
            CandleChartAdapter candleChartAdapter = this.candleAdapter;
            Intrinsics.checkNotNull(candleChartAdapter);
            candleChartAdapter.ColorUtils(CollectionsKt.arrayListOf(new Candle(5.0f, 10.0f, 8.0f, 6.0f, true), new Candle(25.0f, 50.0f, 38.0f, 30.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(30.0f, 50.0f, 32.0f, 31.0f, true), new Candle(45.0f, 50.0f, 48.0f, 46.0f, true), new Candle(20.0f, 30.0f, 28.0f, 22.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(5.0f, 12.0f, 10.0f, 5.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(45.0f, 50.0f, 48.0f, 46.0f, false), new Candle(20.0f, 30.0f, 28.0f, 22.0f, true)));
            int i2 = ICustomTabsServiceStub + 69;
            ICustomTabsServiceStubProxy = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ICustomTabsServiceStubProxy + 69;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop(), 0L, 8, null);
        this.WakelockPlusApiCodec = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(this.isScrubEnabled);
        setOnTouchListener(this.WakelockPlusApiCodec);
        int i2 = ICustomTabsServiceStubProxy + 7;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessageCompanion() {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView.ToggleMessageCompanion():void");
    }

    public final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 63;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            this.ICustomTabsCallback = p0;
            ToggleMessageCompanion();
            int i3 = 98 / 0;
        } else {
            this.ICustomTabsCallback = p0;
            ToggleMessageCompanion();
        }
        int i4 = ICustomTabsServiceStubProxy + 111;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CandleChartView candleChartView = (CandleChartView) objArr[0];
        int i = 2 % 2;
        Animator animator = candleChartView.IsEnabledMessageCompanion;
        if (animator != null) {
            int i2 = ICustomTabsServiceStub + 85;
            ICustomTabsServiceStubProxy = i2 % 128;
            if (i2 % 2 == 0) {
                animator.cancel();
                throw null;
            }
            animator.cancel();
        }
        Animator animatorWakelockPlusApiCompanion = candleChartView.WakelockPlusApiCompanion();
        candleChartView.IsEnabledMessageCompanion = animatorWakelockPlusApiCompanion;
        if (animatorWakelockPlusApiCompanion != null) {
            int i3 = ICustomTabsServiceStub + 73;
            ICustomTabsServiceStubProxy = i3 % 128;
            int i4 = i3 % 2;
            animatorWakelockPlusApiCompanion.start();
        }
        return null;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 87;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.reset();
            this.ColorUtilsCompanion.reset();
            this.ToggleMessageCompanion.reset();
            this.Messages_gKt.reset();
            invalidate();
            throw null;
        }
        this.IsEnabledMessage.reset();
        this.ColorUtilsCompanion.reset();
        this.ToggleMessageCompanion.reset();
        this.Messages_gKt.reset();
        invalidate();
        int i3 = ICustomTabsServiceStub + 69;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int iIsEnabledMessageCompanion;
        CandleChartView candleChartView = (CandleChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 111;
        ICustomTabsServiceStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            CandleChartAdapter candleChartAdapter = candleChartView.candleAdapter;
            obj.hashCode();
            throw null;
        }
        CandleChartAdapter candleChartAdapter2 = candleChartView.candleAdapter;
        if (candleChartAdapter2 != null) {
            float f = candleChartView.FlutterError.right;
            Integer numColorUtilsCompanion = candleChartAdapter2.ColorUtilsCompanion();
            if (numColorUtilsCompanion != null) {
                int i3 = ICustomTabsServiceStubProxy + 17;
                ICustomTabsServiceStub = i3 % 128;
                if (i3 % 2 != 0) {
                    numColorUtilsCompanion.intValue();
                    throw null;
                }
                iIsEnabledMessageCompanion = numColorUtilsCompanion.intValue();
            } else {
                iIsEnabledMessageCompanion = candleChartAdapter2.IsEnabledMessageCompanion();
            }
            float f2 = f / iIsEnabledMessageCompanion;
            Float fValueOf = Float.valueOf(f2);
            float fFloatValue = fValueOf.floatValue();
            float f3 = candleChartView.maxCandleWidth;
            if (fFloatValue <= f3) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                f2 = f3;
            }
            float f4 = f2 * 0.3f;
            candleChartView.WakelockPlusApiCompanionExternalSyntheticLambda1 = f4;
            float f5 = candleChartView.minSpacing;
            if (f4 < f5) {
                candleChartView.WakelockPlusApiCompanionExternalSyntheticLambda1 = f5;
                int i4 = ICustomTabsServiceStub + 11;
                ICustomTabsServiceStubProxy = i4 % 128;
                int i5 = i4 % 2;
                return null;
            }
            float f6 = candleChartView.maxSpacing;
            if (f4 > f6) {
                candleChartView.WakelockPlusApiCompanionExternalSyntheticLambda1 = f6;
            }
        }
        return null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 117;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        int i4 = ICustomTabsServiceStubProxy + 103;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static int IsEnabledMessage(List<Float> p0, float p1) {
        int i = 2 % 2;
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            int i2 = ICustomTabsServiceStubProxy + 27;
            ICustomTabsServiceStub = i2 % 128;
            if (i2 % 2 == 0) {
                return iBinarySearch;
            }
            throw null;
        }
        int i3 = (-1) - iBinarySearch;
        if (i3 == 0) {
            return i3;
        }
        if (i3 == p0.size()) {
            int i4 = (-2) - iBinarySearch;
            int i5 = ICustomTabsServiceStub + 103;
            ICustomTabsServiceStubProxy = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }
        int i7 = (-2) - iBinarySearch;
        if (p0.get(i3).floatValue() - p1 <= p1 - p0.get(i7).floatValue()) {
            return i3;
        }
        int i8 = ICustomTabsServiceStubProxy + 59;
        ICustomTabsServiceStub = i8 % 128;
        int i9 = i8 % 2;
        return i7;
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 71;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        CandleChartAdapter candleChartAdapter = this.candleAdapter;
        Object obj = null;
        if (candleChartAdapter != null) {
            int i5 = i3 + 41;
            int i6 = i5 % 128;
            ICustomTabsServiceStubProxy = i6;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            ScaleHelper scaleHelper = this.WakelockPlusApiCompanioncodec2;
            if (scaleHelper != null) {
                int i7 = i6 + 35;
                ICustomTabsServiceStub = i7 % 128;
                int i8 = i7 % 2;
                float fFlutterError = (scaleHelper.FlutterError(CandleChartAdapter.ColorUtils(p0)) + (this._BOUNDARY / 2.0f)) - (this.ICustomTabsCallbackDefault / 2.0f);
                this.WakelockPlusApiCompanion.reset();
                this.WakelockPlusApiCompanion.moveTo(fFlutterError, this.FlutterError.bottom);
                this.WakelockPlusApiCompanion.lineTo(fFlutterError, scaleHelper.IsEnabledMessageCompanion(candleChartAdapter.IsEnabledMessageCompanion(p0)) + (Resources.getSystem().getDisplayMetrics().density * 5.0f));
                this.WakelockPlusApiCompanion.moveTo(fFlutterError, scaleHelper.IsEnabledMessageCompanion(candleChartAdapter.IsEnabledMessage(p0)) - (Resources.getSystem().getDisplayMetrics().density * 5.0f));
                this.WakelockPlusApiCompanion.lineTo(fFlutterError, this.FlutterError.top);
                this._CREATION = p0;
            }
        }
        int i9 = ICustomTabsServiceStubProxy + 45;
        ICustomTabsServiceStub = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
    }

    public final void setIndexSelected(int index) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 125;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        if (index < 0) {
            this.WakelockPlusApiCompanion.reset();
            this._CREATION = -1;
        } else {
            int i5 = i3 + 27;
            ICustomTabsServiceStubProxy = i5 % 128;
            if (i5 % 2 == 0) {
                IsEnabledMessageCompanion(index);
                throw null;
            }
            IsEnabledMessageCompanion(index);
        }
        ToggleMessageCompanion();
        invalidate();
        int i6 = ICustomTabsServiceStubProxy + 83;
        ICustomTabsServiceStub = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 78 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CandleChartView candleChartView = (CandleChartView) objArr[0];
        Canvas canvas = (Canvas) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 111;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(canvas, "");
        super.onDraw(canvas);
        canvas.drawPath(candleChartView.IsEnabledMessage, candleChartView.ToggleMessage);
        Path path = candleChartView.ColorUtilsCompanion;
        Paint paint = candleChartView.ICustomTabsCallbackStubProxy;
        if (paint == null) {
            int i4 = ICustomTabsServiceStubProxy + 85;
            ICustomTabsServiceStub = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint = null;
        }
        canvas.drawPath(path, paint);
        Path path2 = candleChartView.ToggleMessageCompanion;
        Paint paint2 = candleChartView.ICustomTabsCallbackStub;
        if (paint2 == null) {
            int i6 = ICustomTabsServiceStubProxy + 85;
            ICustomTabsServiceStub = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint2 = null;
        }
        canvas.drawPath(path2, paint2);
        Path path3 = candleChartView.Messages_gKt;
        Paint paint3 = candleChartView.ICustomTabsServiceDefault;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint3 = null;
        }
        canvas.drawPath(path3, paint3);
        canvas.drawPath(candleChartView.WakelockPlusApiCompanion, candleChartView.WakelockPlusApi);
        return null;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 17;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            WakelockPlusApi();
            ToggleMessageCompanion();
            int i3 = 43 / 0;
        } else {
            super.onSizeChanged(p0, p1, p2, p3);
            WakelockPlusApi();
            ToggleMessageCompanion();
        }
        int i4 = ICustomTabsServiceStub + 95;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 109;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        WakelockPlusApi();
        ToggleMessageCompanion();
        int i4 = ICustomTabsServiceStub + 31;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError(float p0, float p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 97;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = IsEnabledMessage(this.ArtificialStackFrames, p0);
        OnScrubListener onScrubListener = this.onScrubListener;
        if (onScrubListener != null) {
            int i4 = ICustomTabsServiceStubProxy + 61;
            ICustomTabsServiceStub = i4 % 128;
            if (i4 % 2 != 0) {
                onScrubListener.ColorUtilsCompanion(iIsEnabledMessage);
                int i5 = 12 / 0;
            } else {
                onScrubListener.ColorUtilsCompanion(iIsEnabledMessage);
            }
        }
        IsEnabledMessageCompanion(iIsEnabledMessage);
        ToggleMessageCompanion();
        invalidate();
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 29;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.reset();
        OnScrubEndListener onScrubEndListener = this.onScrubEndListener;
        if (onScrubEndListener != null) {
            onScrubEndListener.ColorUtils();
            int i4 = ICustomTabsServiceStubProxy + 81;
            ICustomTabsServiceStub = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 4;
            }
        }
        this._CREATION = -1;
        ToggleMessageCompanion();
        invalidate();
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 105;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        OnScrubStartListener onScrubStartListener = this.onScrubStartListener;
        if (onScrubStartListener != null) {
            onScrubStartListener.IsEnabledMessageCompanion();
        }
        int i4 = ICustomTabsServiceStub + 67;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\nJ!\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\r\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;Ljava/lang/Integer;)V", "", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/Candle;", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;Ljava/util/List;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartView;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @BindingAdapter({"maxLengthAdapterMaxLength"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(CandleChartView p0, Integer p1) {
            int iIntValue;
            CandleChartAdapter candleAdapter;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = ColorUtilsCompanion + 81;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    iIntValue = p1.intValue();
                    candleAdapter = p0.getCandleAdapter();
                    int i3 = 73 / 0;
                    if (candleAdapter == null) {
                        return;
                    }
                } else {
                    iIntValue = p1.intValue();
                    candleAdapter = p0.getCandleAdapter();
                    if (candleAdapter == null) {
                        return;
                    }
                }
                int i4 = ColorUtilsCompanion + 13;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                candleAdapter.ColorUtilsCompanion(Integer.valueOf(iIntValue));
            }
        }

        @BindingAdapter({"maxLengthAdapterData"})
        @JvmStatic
        public static void FlutterError(CandleChartView p0, List<Candle> p1) {
            CandleChartAdapter candleAdapter;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null || (candleAdapter = p0.getCandleAdapter()) == null) {
                return;
            }
            int i3 = FlutterError + 113;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            candleAdapter.ColorUtils(p1);
            if (i4 == 0) {
                throw null;
            }
        }

        @BindingAdapter({"indexSelected"})
        @JvmStatic
        public static void IsEnabledMessage(CandleChartView p0, Integer p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setIndexSelected(p1.intValue());
                int i2 = FlutterError + 25;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = ColorUtilsCompanion + 111;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @BindingAdapter({"onScrubed"})
        @JvmStatic
        public static void ColorUtilsCompanion(CandleChartView p0, OnScrubListener p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setOnScrubListener(p1);
            }
            int i4 = ColorUtilsCompanion + 91;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 21 / 0;
            }
        }

        @BindingAdapter({"onScrubEnd"})
        @JvmStatic
        public static void FlutterError(CandleChartView p0, OnScrubEndListener p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setOnScrubEndListener(p1);
            }
            int i3 = ColorUtilsCompanion + 105;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setOnScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 37;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        this.onScrubStartListener = onScrubStartListener;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 67;
        ICustomTabsServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
    }

    public final void setOnScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 13;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        this.onScrubListener = onScrubListener;
        int i5 = i3 + 1;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 117;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        this.onScrubEndListener = onScrubEndListener;
        if (i4 == 0) {
            int i5 = 4 / 0;
        }
        int i6 = i3 + 67;
        ICustomTabsServiceStub = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setMinCandleHeight(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 37;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        this.minCandleHeight = f;
        int i5 = i2 + 105;
        ICustomTabsServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
    }

    public final void setCandleChartAnimator(CandleChartAnimator candleChartAnimator) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 77;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        this.candleChartAnimator = candleChartAnimator;
        int i5 = i3 + 123;
        ICustomTabsServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 111;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallback = -1;
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -96064470, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 96064471, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this, p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    public final boolean isScrubEnabled() {
        boolean z;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 23;
        ICustomTabsServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isScrubEnabled;
            int i4 = 45 / 0;
        } else {
            z = this.isScrubEnabled;
        }
        int i5 = i2 + 85;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final float getScrubLineWidth() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 15;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        float f = this.scrubLineWidth;
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return f;
    }

    public final int getScrubLineColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 109;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.scrubLineColor;
        int i6 = i2 + 125;
        ICustomTabsServiceStub = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getPositiveColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 61;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.positiveColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getPositiveAlphaColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 121;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.positiveAlphaColor;
        }
        throw null;
    }

    public final OnScrubStartListener getOnScrubStartListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 85;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OnScrubStartListener onScrubStartListener = this.onScrubStartListener;
        int i4 = i3 + 95;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return onScrubStartListener;
    }

    public final OnScrubListener getOnScrubListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 43;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        OnScrubListener onScrubListener = this.onScrubListener;
        int i5 = i2 + 5;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return onScrubListener;
    }

    public final OnScrubEndListener getOnScrubEndListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 65;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        OnScrubEndListener onScrubEndListener = this.onScrubEndListener;
        int i5 = i2 + 51;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return onScrubEndListener;
    }

    public final int getNegativeColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 17;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.negativeColor;
        }
        throw null;
    }

    public final int getNegativeAlphaColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 75;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.negativeAlphaColor;
        if (i3 != 0) {
            int i5 = 30 / 0;
        }
        return i4;
    }

    public final float getMinSpacing() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 81;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        float f = this.minSpacing;
        int i5 = i2 + 53;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float getMinCandleHeight() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 95;
        ICustomTabsServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.minCandleHeight;
        int i4 = i2 + 71;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final float getMaxSpacing() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 113;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        float f = this.maxSpacing;
        int i5 = i2 + 99;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public final float getMaxCandleWidth() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 25;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        float f = this.maxCandleWidth;
        int i5 = i3 + 3;
        ICustomTabsServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CandleChartAnimator getCandleChartAnimator() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 91;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        CandleChartAnimator candleChartAnimator = this.candleChartAnimator;
        int i5 = i3 + 3;
        ICustomTabsServiceStub = i5 % 128;
        if (i5 % 2 == 0) {
            return candleChartAnimator;
        }
        throw null;
    }

    public final CandleChartAdapter getCandleAdapter() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 95;
        ICustomTabsServiceStub = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        CandleChartAdapter candleChartAdapter = this.candleAdapter;
        int i4 = i2 + 75;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return candleChartAdapter;
        }
        obj.hashCode();
        throw null;
    }

    protected final void IsEnabledMessageCompanion() {
        ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1171994289, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    @BindingAdapter({"onScrubed"})
    @JvmStatic
    public static final void setOnScrubed(CandleChartView candleChartView, OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 17;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(candleChartView, onScrubListener);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ICustomTabsServiceStub + 51;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"onScrubEnd"})
    @JvmStatic
    public static final void setOnScrubEnd(CandleChartView candleChartView, OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 85;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(candleChartView, onScrubEndListener);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"maxLengthAdapterMaxLength"})
    @JvmStatic
    public static final void setMaxlengthAdapterMaxLength(CandleChartView candleChartView, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 71;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(candleChartView, num);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ICustomTabsServiceStubProxy + 73;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"maxLengthAdapterData"})
    @JvmStatic
    public static final void setMaxlengthAdapterData(CandleChartView candleChartView, List<Candle> list) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 93;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(candleChartView, list);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"indexSelected"})
    @JvmStatic
    public static final void setIndexSelected(CandleChartView candleChartView, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 35;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(candleChartView, num);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ICustomTabsServiceStub + 81;
        ICustomTabsServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        ColorUtilsCompanion(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 223841822, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -223841820, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    static {
        int i = ICustomTabsService + 119;
        ICustomTabsCallback_Parcel = i % 128;
        int i2 = i % 2;
    }
}
