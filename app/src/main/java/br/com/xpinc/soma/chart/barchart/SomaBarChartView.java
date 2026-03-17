package br.com.xpinc.soma.chart.barchart;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.soma.chart.R;
import br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartBaseLineHelper;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartDecoratorHelper;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartLabelHelper;
import br.com.xpinc.soma.chart.barchart.helper.SomaBarChartScaleHelper;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLabelStyle;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineCap;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineState;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineStyle;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 £\u00012\u00020\u0001:\u0002£\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0016\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0016\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u0019\u0010\"J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010#J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0013R\"\u0010$\u001a\u00020\u00068\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010*\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\"\u0010-\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R\"\u00100\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R\"\u00103\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R\"\u00106\u001a\u00020\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010<\u001a\u00020\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\"\u0010?\u001a\u00020\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u00107\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R\"\u0010B\u001a\u00020\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R\"\u0010E\u001a\u00020\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u00107\u001a\u0004\bF\u00109\"\u0004\bG\u0010;R\"\u0010H\u001a\u00020\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u00107\u001a\u0004\bI\u00109\"\u0004\bJ\u0010;R*\u0010L\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010R\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010M\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR*\u0010U\u001a\u00020\u001e2\u0006\u0010K\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010[\u001a\u00020\u001e2\u0006\u0010K\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010ZR\"\u0010_\u001a\u00020^8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010s\u001a\u00020\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bs\u00107\u001a\u0004\bt\u00109\"\u0004\bu\u0010;R6\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00150v2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00150v8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010~\u001a\u0004\u0018\u00010\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00118\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b \u0010}\"\u0004\b \u0010\u0013R\u001e\u0010\u0019\u001a\u00020\u007f8CX\u0083\u0084\u0002¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\b\u0016\u0010\u0082\u0001R \u0010\u0012\u001a\u00030\u0083\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0081\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001f\u0010 \u001a\u00030\u0083\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0081\u0001\u001a\u0005\b \u0010\u0086\u0001R\u001f\u0010\u0016\u001a\u00030\u0083\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0081\u0001\u001a\u0005\b\u0012\u0010\u0086\u0001R!\u0010\u0085\u0001\u001a\u00030\u0083\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0081\u0001\u001a\u0006\b\u0087\u0001\u0010\u0086\u0001R\u001f\u0010\u0089\u0001\u001a\u00030\u0083\u00018CX\u0083\u0084\u0002¢\u0006\u000e\n\u0005\b~\u0010\u0081\u0001\u001a\u0005\b~\u0010\u0086\u0001R!\u0010\u0087\u0001\u001a\u00030\u0083\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u0081\u0001\u001a\u0006\b\u0080\u0001\u0010\u0086\u0001R\u0018\u0010\u0080\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008d\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008d\u0001R\u0017\u0010\u008f\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u008d\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008d\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008d\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u008d\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u008b\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u008d\u0001R\u001a\u0010\u0095\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0083.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010\u008c\u0001\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u009a\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u00107R\u0018\u0010\u009b\u0001\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u00107R\u0018\u0010\u0098\u0001\u001a\u00030\u009c\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u009d\u0001R\u0017\u0010 \u0001\u001a\u00030\u009e\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u009f\u0001R\u0018\u0010\u0094\u0001\u001a\u00030¡\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010¢\u0001"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/SomaBarChartView;", "Landroid/view/View;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/Canvas;", "", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;)V", "Landroid/graphics/RectF;", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;", "ColorUtilsCompanion", "(Landroid/graphics/RectF;Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;)V", "", "ColorUtils", "(Landroid/graphics/RectF;F)V", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;", "Landroid/graphics/Paint$Cap;", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;)Landroid/graphics/Paint$Cap;", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;", "Landroid/graphics/Paint$Style;", "FlutterError", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;)Landroid/graphics/Paint$Style;", "(Landroid/graphics/Paint$Style;)F", "()V", "labelTextColor", "I", "getLabelTextColor", "()I", "setLabelTextColor", "(I)V", "lineColor", "getLineColor", "setLineColor", "disableLineColor", "getDisableLineColor", "setDisableLineColor", "decoratorColor", "getDecoratorColor", "setDecoratorColor", "baseLineColor", "getBaseLineColor", "setBaseLineColor", "labelTextSize", CoreConstants.Wrapper.Type.FLUTTER, "getLabelTextSize", "()F", "setLabelTextSize", "(F)V", "lineWidth", "getLineWidth", "setLineWidth", "borderLineWidth", "getBorderLineWidth", "setBorderLineWidth", "baseLineWidth", "getBaseLineWidth", "setBaseLineWidth", "baseLineMargin", "getBaseLineMargin", "setBaseLineMargin", "baseLinePosition", "getBaseLinePosition", "setBaseLinePosition", "value", "lineCap", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;", "getLineCap", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;", "setLineCap", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineCap;)V", "disabledLineCap", "getDisabledLineCap", "setDisabledLineCap", "lineStyle", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;", "getLineStyle", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;", "setLineStyle", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineStyle;)V", "disabledLineStyle", "getDisabledLineStyle", "setDisabledLineStyle", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "barLabelStyle", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "getBarLabelStyle", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;", "setBarLabelStyle", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLabelStyle;)V", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "barChartOrientation", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "getBarChartOrientation", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "setBarChartOrientation", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;)V", "", "useMaxDisabledBarSize", "Z", "getUseMaxDisabledBarSize", "()Z", "setUseMaxDisabledBarSize", "(Z)V", "minimalDisabledBarPercentageSize", "getMinimalDisabledBarPercentageSize", "setMinimalDisabledBarPercentageSize", "", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "IsEnabledMessage", "Landroid/graphics/CornerPathEffect;", "WakelockPlusApiCompanion", "Lkotlin/Lazy;", "()Landroid/graphics/CornerPathEffect;", "Landroid/graphics/Paint;", "CoroutineDebuggingKt", "WakelockPlusApi", "()Landroid/graphics/Paint;", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessageCompanion", "ICustomTabsService", "Landroid/graphics/Path;", "ICustomTabsCallbackDefault", "Landroid/graphics/Path;", "ToggleMessage", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "_BOUNDARY", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "ICustomTabsCallbackStub", "_CREATION", "ICustomTabsCallback", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "ICustomTabsServiceDefault", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartScaleHelper;", "Landroid/graphics/RectF;", "ICustomTabsCallbackStubProxy", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$SomaBarChartLabelHelperFactory;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartLabelHelper$SomaBarChartLabelHelperFactory;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartBaseLineHelper;", "ICustomTabsCallback_Parcel", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper;", "Lbr/com/xpinc/soma/chart/barchart/helper/SomaBarChartDecoratorHelper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBarChartView extends View {
    private static final Companion Companion = new Companion(null);
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceStubProxy = 1;
    private static int IEngagementSignalsCallback = 1;
    private static int IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Path WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Path ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RectF ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaBarChartAdapter IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Path CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Path WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Path WakelockPlusApiCompanionExternalSyntheticLambda1;
    private float ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private SomaBarChartScaleHelper _CREATION;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaBarChartBaseLineHelper ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SomaBarChartDecoratorHelper ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Path ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Path WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private float ICustomTabsCallback;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final Path WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final Path _BOUNDARY;
    private SomaBarChartOrientation barChartOrientation;
    private SomaBarChartLabelStyle barLabelStyle;
    private int baseLineColor;
    private float baseLineMargin;
    private float baseLinePosition;
    private float baseLineWidth;
    private float borderLineWidth;
    private int decoratorColor;
    private int disableLineColor;
    private SomaBarChartLineCap disabledLineCap;
    private SomaBarChartLineStyle disabledLineStyle;
    private List<SomaBarChartLineVO> items;
    private int labelTextColor;
    private float labelTextSize;
    private SomaBarChartLineCap lineCap;
    private int lineColor;
    private SomaBarChartLineStyle lineStyle;
    private float lineWidth;
    private float minimalDisabledBarPercentageSize;
    private boolean useMaxDisabledBarSize;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i5)) | i2;
        int i9 = ~i5;
        int i10 = i7 | i2;
        int i11 = (~(i4 | i9 | i2)) | (~(i10 | i5));
        int i12 = (~i10) | (~(i9 | (~i2)));
        int i13 = i2 + i5 + i + (1353909401 * i3) + ((-1351514252) * i6);
        int i14 = i13 * i13;
        int i15 = (1883508457 * i2) + 799145984 + ((-1483212659) * i5) + (2050486552 * i8) + (i11 * 1122240372) + (1122240372 * i12) + ((-360972288) * i) + (337379328 * i3) + ((-1540358144) * i6) + (669122560 * i14);
        int i16 = ((i2 * 521834465) - 1171472169) + (i5 * 521833829) + (i8 * (-424)) + (i11 * 212) + (i12 * 212) + (i * 521834041) + (i3 * 1123214353) + (i6 * (-684621612)) + (i14 * 1028784128);
        int i17 = i15 + (i16 * i16 * 1635647488);
        if (i17 == 1) {
            return ColorUtils(objArr);
        }
        if (i17 != 2) {
            return i17 != 3 ? i17 != 4 ? i17 != 5 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
        }
        SomaBarChartView somaBarChartView = (SomaBarChartView) objArr[0];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartView, "");
        CornerPathEffect cornerPathEffect = new CornerPathEffect(somaBarChartView.lineWidth / 2.0f);
        int i19 = IEngagementSignalsCallback + 89;
        ICustomTabsCallback_Parcel = i19 % 128;
        int i20 = i19 % 2;
        return cornerPathEffect;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaBarChartView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ICustomTabsCallback_Parcel + 77;
            IEngagementSignalsCallback = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = IEngagementSignalsCallback + 9;
            ICustomTabsCallback_Parcel = i7 % 128;
            int i8 = i7 % 2;
            i = R.attr.FlutterError;
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.IsEnabledMessageCompanion;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaBarChartView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.lineCap = SomaBarChartLineCap.IsEnabledMessage;
        this.disabledLineCap = SomaBarChartLineCap.IsEnabledMessage;
        this.lineStyle = SomaBarChartLineStyle.IsEnabledMessage;
        this.disabledLineStyle = SomaBarChartLineStyle.IsEnabledMessage;
        this.barLabelStyle = SomaBarChartLabelStyle.IsEnabledMessage;
        this.barChartOrientation = SomaBarChartOrientation.IsEnabledMessage;
        this.useMaxDisabledBarSize = true;
        this.items = CollectionsKt.emptyList();
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.SomaBarChartView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 57;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                CornerPathEffect cornerPathEffectColorUtilsCompanion = SomaBarChartView.ColorUtilsCompanion(this.IsEnabledMessage);
                int i6 = ColorUtils + 11;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return cornerPathEffectColorUtilsCompanion;
            }
        });
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.SomaBarChartView$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 31;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Paint paintToggleMessageCompanion = SomaBarChartView.ToggleMessageCompanion(this.ColorUtils);
                int i6 = FlutterError + 45;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return paintToggleMessageCompanion;
                }
                throw null;
            }
        });
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.SomaBarChartView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 69;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return (Paint) SomaBarChartView.FlutterError(ObservableMap.ColorUtils(), 852950208, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -852950208, new Object[]{this.IsEnabledMessageCompanion}, ObservableMap.ColorUtils());
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.SomaBarChartView$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 23;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Paint paintIsEnabledMessageCompanion = SomaBarChartView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i6 = ColorUtils + 35;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return paintIsEnabledMessageCompanion;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.SomaBarChartView$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 59;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                SomaBarChartView somaBarChartView = this.ColorUtilsCompanion;
                if (i5 == 0) {
                    return SomaBarChartView.WakelockPlusApiCompanion(somaBarChartView);
                }
                SomaBarChartView.WakelockPlusApiCompanion(somaBarChartView);
                throw null;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.SomaBarChartView$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Paint paintIsEnabledMessage = SomaBarChartView.IsEnabledMessage(this.ColorUtils);
                int i6 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 21 / 0;
                }
                return paintIsEnabledMessage;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.chart.barchart.SomaBarChartView$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 11;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    SomaBarChartView.ColorUtils(this.ColorUtils);
                    throw null;
                }
                Paint paintColorUtils = SomaBarChartView.ColorUtils(this.ColorUtils);
                int i5 = FlutterError + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return paintColorUtils;
            }
        });
        this.WakelockPlusApiCompanion = new Path();
        this.ToggleMessage = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Path();
        this.WakelockPlusApiCompanioncodec2 = new Path();
        this.ArtificialStackFrames = new Path();
        this.WakelockPlusApiCodec = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Path();
        this._BOUNDARY = new Path();
        this.CoroutineDebuggingKt = new Path();
        this.ICustomTabsCallbackDefault = new RectF();
        this.ICustomTabsServiceDefault = new SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory();
        this.ICustomTabsCallback_Parcel = new SomaBarChartBaseLineHelper();
        this.ICustomTabsCallbackStub = new SomaBarChartDecoratorHelper();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IEngagementSignalsCallbackStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.labelTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ITrustedWebActivityServiceStub, this.labelTextColor);
        this.lineColor = typedArrayObtainStyledAttributes.getColor(R.styleable.INotificationSideChannelDefault, this.lineColor);
        this.disableLineColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ITrustedWebActivityServiceDefault, this.disableLineColor);
        this.decoratorColor = typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageServiceStub, this.decoratorColor);
        this.baseLineColor = typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageServiceDefault, this.baseLineColor);
        this.labelTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityServiceStubProxy, this.labelTextSize);
        this.lineWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.INotificationSideChannelStub, this.lineWidth);
        this.borderLineWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityCallbackDefault, this.borderLineWidth);
        this.baseLineWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.IPostMessageServiceStubProxy, this.baseLineWidth);
        this.baseLineMargin = typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityCallback, this.baseLineMargin);
        this.baseLinePosition = typedArrayObtainStyledAttributes.getFloat(R.styleable.IPostMessageService_Parcel, this.baseLinePosition);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.INotificationSideChannel, SomaBarChartLineCap.IsEnabledMessage.ColorUtils());
        SomaBarChartLineCap.Companion companion = SomaBarChartLineCap.INSTANCE;
        setLineCap(SomaBarChartLineCap.Companion.IsEnabledMessage(i3));
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.ITrustedWebActivityService, SomaBarChartLineCap.IsEnabledMessage.ColorUtils());
        SomaBarChartLineCap.Companion companion2 = SomaBarChartLineCap.INSTANCE;
        setDisabledLineCap(SomaBarChartLineCap.Companion.IsEnabledMessage(i4));
        int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.ITrustedWebActivityService_Parcel, SomaBarChartLineStyle.IsEnabledMessage.ColorUtils());
        SomaBarChartLineStyle.Companion companion3 = SomaBarChartLineStyle.INSTANCE;
        setLineStyle(SomaBarChartLineStyle.Companion.FlutterError(i5));
        int i6 = typedArrayObtainStyledAttributes.getInt(R.styleable.ITrustedWebActivityCallback_Parcel, SomaBarChartLineStyle.IsEnabledMessage.ColorUtils());
        SomaBarChartLineStyle.Companion companion4 = SomaBarChartLineStyle.INSTANCE;
        setDisabledLineStyle(SomaBarChartLineStyle.Companion.FlutterError(i6));
        int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.ITrustedWebActivityCallbackStub, SomaBarChartLabelStyle.IsEnabledMessage.ColorUtils());
        SomaBarChartLabelStyle.Companion companion5 = SomaBarChartLabelStyle.INSTANCE;
        this.barLabelStyle = SomaBarChartLabelStyle.Companion.ColorUtils(i7);
        int i8 = typedArrayObtainStyledAttributes.getInt(R.styleable.RemoteActionCompatParcelizer, SomaBarChartOrientation.IsEnabledMessage.IsEnabledMessageCompanion());
        SomaBarChartOrientation.Companion companion6 = SomaBarChartOrientation.INSTANCE;
        this.barChartOrientation = SomaBarChartOrientation.Companion.FlutterError(i8);
        this.useMaxDisabledBarSize = typedArrayObtainStyledAttributes.getBoolean(R.styleable.read, this.useMaxDisabledBarSize);
        this.minimalDisabledBarPercentageSize = typedArrayObtainStyledAttributes.getFloat(R.styleable.ITrustedWebActivityCallbackStubProxy, this.minimalDisabledBarPercentageSize);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setLineCap(SomaBarChartLineCap somaBarChartLineCap) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartLineCap, "");
        this.lineCap = somaBarChartLineCap;
        Paint paintWakelockPlusApi = WakelockPlusApi();
        paintWakelockPlusApi.setStrokeCap(ColorUtilsCompanion(somaBarChartLineCap));
        if (ColorUtilsCompanion(somaBarChartLineCap) == Paint.Cap.ROUND) {
            int i2 = IEngagementSignalsCallback + 115;
            ICustomTabsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            paintWakelockPlusApi.setStrokeJoin(Paint.Join.ROUND);
            paintWakelockPlusApi.setPathEffect((CornerPathEffect) FlutterError(ObservableMap.ColorUtils(), 2008052850, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -2008052845, new Object[]{this}, ObservableMap.ColorUtils()));
            return;
        }
        paintWakelockPlusApi.setStrokeJoin(Paint.Join.MITER);
        paintWakelockPlusApi.setPathEffect(null);
        int i4 = IEngagementSignalsCallback + 57;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0070, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0071, code lost:
    
        r1.setStrokeJoin(android.graphics.Paint.Join.MITER);
        r1.setPathEffect(null);
        r1 = br.com.xpinc.soma.chart.barchart.SomaBarChartView.IEngagementSignalsCallback + 49;
        br.com.xpinc.soma.chart.barchart.SomaBarChartView.ICustomTabsCallback_Parcel = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0083, code lost:
    
        if ((r1 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0085, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0086, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002a, code lost:
    
        if (ColorUtilsCompanion(r11) == android.graphics.Paint.Cap.ROUND) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0043, code lost:
    
        if (ColorUtilsCompanion(r11) == android.graphics.Paint.Cap.ROUND) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0045, code lost:
    
        r1.setStrokeJoin(android.graphics.Paint.Join.ROUND);
        r1.setPathEffect((android.graphics.CornerPathEffect) FlutterError(io.reactivex.internal.operators.observable.ObservableMap.ColorUtils(), 2008052850, io.reactivex.internal.operators.observable.ObservableMap.ColorUtils(), io.reactivex.internal.operators.observable.ObservableMap.ColorUtils(), -2008052845, new java.lang.Object[]{r10}, io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setDisabledLineCap(br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineCap r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.chart.barchart.SomaBarChartView.IEngagementSignalsCallback
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.SomaBarChartView.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L2d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            r10.disabledLineCap = r11
            android.graphics.Paint r1 = r10.IsEnabledMessageCompanion()
            android.graphics.Paint$Cap r3 = ColorUtilsCompanion(r11)
            r1.setStrokeCap(r3)
            android.graphics.Paint$Cap r11 = ColorUtilsCompanion(r11)
            android.graphics.Paint$Cap r3 = android.graphics.Paint.Cap.ROUND
            r4 = 56
            int r4 = r4 / r2
            if (r11 != r3) goto L71
            goto L45
        L2d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            r10.disabledLineCap = r11
            android.graphics.Paint r1 = r10.IsEnabledMessageCompanion()
            android.graphics.Paint$Cap r3 = ColorUtilsCompanion(r11)
            r1.setStrokeCap(r3)
            android.graphics.Paint$Cap r11 = ColorUtilsCompanion(r11)
            android.graphics.Paint$Cap r3 = android.graphics.Paint.Cap.ROUND
            if (r11 != r3) goto L71
        L45:
            android.graphics.Paint$Join r11 = android.graphics.Paint.Join.ROUND
            r1.setStrokeJoin(r11)
            r11 = 1
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r8[r2] = r10
            int r6 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r3 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r5 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r9 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            r4 = 2008052850(0x77b07472, float:7.1578597E33)
            r7 = -2008052845(0xffffffff884f8b93, float:-6.2455865E-34)
            java.lang.Object r11 = FlutterError(r3, r4, r5, r6, r7, r8, r9)
            android.graphics.CornerPathEffect r11 = (android.graphics.CornerPathEffect) r11
            android.graphics.PathEffect r11 = (android.graphics.PathEffect) r11
            r1.setPathEffect(r11)
            return
        L71:
            android.graphics.Paint$Join r11 = android.graphics.Paint.Join.MITER
            r1.setStrokeJoin(r11)
            r11 = 0
            r1.setPathEffect(r11)
            int r1 = br.com.xpinc.soma.chart.barchart.SomaBarChartView.IEngagementSignalsCallback
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.SomaBarChartView.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L86
            return
        L86:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.SomaBarChartView.setDisabledLineCap(br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineCap):void");
    }

    public final void setLineStyle(SomaBarChartLineStyle somaBarChartLineStyle) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 21;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaBarChartLineStyle, "");
            this.lineStyle = somaBarChartLineStyle;
            Paint paintWakelockPlusApi = WakelockPlusApi();
            paintWakelockPlusApi.setStyle((Paint.Style) FlutterError(ObservableMap.ColorUtils(), 1541536781, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1541536780, new Object[]{somaBarChartLineStyle}, ObservableMap.ColorUtils()));
            Paint.Style style = paintWakelockPlusApi.getStyle();
            Intrinsics.checkNotNullExpressionValue(style, "");
            paintWakelockPlusApi.setStrokeWidth(ColorUtils(style));
            return;
        }
        Intrinsics.checkNotNullParameter(somaBarChartLineStyle, "");
        this.lineStyle = somaBarChartLineStyle;
        Paint paintWakelockPlusApi2 = WakelockPlusApi();
        paintWakelockPlusApi2.setStyle((Paint.Style) FlutterError(ObservableMap.ColorUtils(), 1541536781, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1541536780, new Object[]{somaBarChartLineStyle}, ObservableMap.ColorUtils()));
        Paint.Style style2 = paintWakelockPlusApi2.getStyle();
        Intrinsics.checkNotNullExpressionValue(style2, "");
        paintWakelockPlusApi2.setStrokeWidth(ColorUtils(style2));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDisabledLineStyle(SomaBarChartLineStyle somaBarChartLineStyle) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 59;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaBarChartLineStyle, "");
            this.disabledLineStyle = somaBarChartLineStyle;
            Paint paintIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            paintIsEnabledMessageCompanion.setStyle((Paint.Style) FlutterError(ObservableMap.ColorUtils(), 1541536781, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1541536780, new Object[]{somaBarChartLineStyle}, ObservableMap.ColorUtils()));
            Paint.Style style = paintIsEnabledMessageCompanion.getStyle();
            Intrinsics.checkNotNullExpressionValue(style, "");
            paintIsEnabledMessageCompanion.setStrokeWidth(ColorUtils(style));
            return;
        }
        Intrinsics.checkNotNullParameter(somaBarChartLineStyle, "");
        this.disabledLineStyle = somaBarChartLineStyle;
        Paint paintIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
        paintIsEnabledMessageCompanion2.setStyle((Paint.Style) FlutterError(ObservableMap.ColorUtils(), 1541536781, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1541536780, new Object[]{somaBarChartLineStyle}, ObservableMap.ColorUtils()));
        Paint.Style style2 = paintIsEnabledMessageCompanion2.getStyle();
        Intrinsics.checkNotNullExpressionValue(style2, "");
        paintIsEnabledMessageCompanion2.setStrokeWidth(ColorUtils(style2));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x006b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x006c, code lost:
    
        ColorUtils();
        r11 = br.com.xpinc.soma.chart.barchart.SomaBarChartView.IEngagementSignalsCallback + 71;
        br.com.xpinc.soma.chart.barchart.SomaBarChartView.ICustomTabsCallback_Parcel = r11 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0078, code lost:
    
        if ((r11 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (r11.isEmpty() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if ((!r11.isEmpty()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        new br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory();
        r11 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.IsEnabledMessageCompanion(r10.barChartOrientation, r11, r10.minimalDisabledBarPercentageSize);
        br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.ColorUtils(com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion(), com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion(), com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion(), com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion(), -55275861, 55275862, new java.lang.Object[]{r11, java.lang.Float.valueOf(r10.baseLinePosition)});
        ColorUtilsCompanion(r11);
        IsEnabledMessageCompanion(r11);
        FlutterError(r11);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setItems(java.util.List<br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO> r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.chart.barchart.SomaBarChartView.IEngagementSignalsCallback
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.SomaBarChartView.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            r10.items = r11
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L6c
            goto L2f
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            r10.items = r11
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r2
            if (r1 == 0) goto L6c
        L2f:
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter$SomaBarChartAdapterFactory r1 = new br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter$SomaBarChartAdapterFactory
            r1.<init>()
            br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation r1 = r10.barChartOrientation
            float r3 = r10.minimalDisabledBarPercentageSize
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter r11 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.IsEnabledMessageCompanion(r1, r11, r3)
            float r1 = r10.baseLinePosition
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r0 = 0
            r9[r0] = r11
            r9[r2] = r1
            int r3 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r4 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r6 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r5 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            r8 = 55275862(0x34b7156, float:5.978644E-37)
            r7 = -55275861(0xfffffffffcb48eab, float:-7.5000567E36)
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
            r10.ColorUtilsCompanion(r11)
            r10.IsEnabledMessageCompanion(r11)
            r10.FlutterError(r11)
            return
        L6c:
            r10.ColorUtils()
            int r11 = br.com.xpinc.soma.chart.barchart.SomaBarChartView.IEngagementSignalsCallback
            int r11 = r11 + 71
            int r1 = r11 % 128
            br.com.xpinc.soma.chart.barchart.SomaBarChartView.ICustomTabsCallback_Parcel = r1
            int r11 = r11 % r0
            if (r11 != 0) goto L7b
            return
        L7b:
            r11 = 0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.SomaBarChartView.setItems(java.util.List):void");
    }

    private final void FlutterError(SomaBarChartAdapter somaBarChartAdapter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 19;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = somaBarChartAdapter;
        invalidate();
        int i4 = ICustomTabsCallback_Parcel + 29;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaBarChartView somaBarChartView = (SomaBarChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 125;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        CornerPathEffect cornerPathEffect = (CornerPathEffect) somaBarChartView.ColorUtils.getValue();
        int i4 = ICustomTabsCallback_Parcel + 7;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return cornerPathEffect;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Paint WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 79;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = (Paint) this.IsEnabledMessageCompanion.getValue();
        int i4 = IEngagementSignalsCallback + 49;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return paint;
    }

    private static final Paint ArtificialStackFrames(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartView, "");
        Paint paint = new Paint(1);
        paint.setStrokeCap(ColorUtilsCompanion(somaBarChartView.lineCap));
        paint.setStyle((Paint.Style) FlutterError(ObservableMap.ColorUtils(), 1541536781, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1541536780, new Object[]{somaBarChartView.lineStyle}, ObservableMap.ColorUtils()));
        paint.setColor(somaBarChartView.lineColor);
        Paint.Style style = paint.getStyle();
        Intrinsics.checkNotNullExpressionValue(style, "");
        paint.setStrokeWidth(somaBarChartView.ColorUtils(style));
        if (ColorUtilsCompanion(somaBarChartView.lineCap) == Paint.Cap.ROUND) {
            int i2 = ICustomTabsCallback_Parcel + 105;
            IEngagementSignalsCallback = i2 % 128;
            int i3 = i2 % 2;
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setPathEffect((CornerPathEffect) FlutterError(ObservableMap.ColorUtils(), 2008052850, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -2008052845, new Object[]{somaBarChartView}, ObservableMap.ColorUtils()));
        }
        int i4 = IEngagementSignalsCallback + 1;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return paint;
        }
        throw null;
    }

    private final Paint FlutterError() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 69;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return (Paint) this.FlutterError.getValue();
        }
        int i3 = 63 / 0;
        return (Paint) this.FlutterError.getValue();
    }

    private static final Paint ToggleMessage(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartView, "");
        Paint paint = new Paint(somaBarChartView.WakelockPlusApi());
        paint.setAntiAlias(true);
        int i2 = ICustomTabsCallback_Parcel + 109;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return paint;
        }
        throw null;
    }

    private final Paint IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 75;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return (Paint) this.ColorUtilsCompanion.getValue();
        }
        int i3 = 91 / 0;
        return (Paint) this.ColorUtilsCompanion.getValue();
    }

    private static final Paint WakelockPlusApiCompanioncodec2(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartView, "");
        Paint paint = new Paint(1);
        paint.setStrokeCap(ColorUtilsCompanion(somaBarChartView.disabledLineCap));
        paint.setStyle((Paint.Style) FlutterError(ObservableMap.ColorUtils(), 1541536781, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1541536780, new Object[]{somaBarChartView.disabledLineStyle}, ObservableMap.ColorUtils()));
        paint.setColor(somaBarChartView.disableLineColor);
        Paint.Style style = paint.getStyle();
        Intrinsics.checkNotNullExpressionValue(style, "");
        paint.setStrokeWidth(somaBarChartView.ColorUtils(style));
        if (ColorUtilsCompanion(somaBarChartView.disabledLineCap) == Paint.Cap.ROUND) {
            int i2 = IEngagementSignalsCallback + 7;
            ICustomTabsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setPathEffect((CornerPathEffect) FlutterError(ObservableMap.ColorUtils(), 2008052850, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -2008052845, new Object[]{somaBarChartView}, ObservableMap.ColorUtils()));
            int i4 = IEngagementSignalsCallback + 19;
            ICustomTabsCallback_Parcel = i4 % 128;
            int i5 = i4 % 2;
        }
        return paint;
    }

    private final Paint Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 85;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = (Paint) this.WakelockPlusApi.getValue();
        int i4 = ICustomTabsCallback_Parcel + 25;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        return paint;
    }

    private static final Paint WakelockPlusApiCodec(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartView, "");
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setColor(somaBarChartView.decoratorColor);
        int i2 = IEngagementSignalsCallback + 81;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return paint;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaBarChartView somaBarChartView = (SomaBarChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 83;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return (Paint) somaBarChartView.ToggleMessageCompanion.getValue();
        }
        int i3 = 61 / 0;
        return (Paint) somaBarChartView.ToggleMessageCompanion.getValue();
    }

    private static final Paint Messages_gKt(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartView, "");
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setColor(somaBarChartView.baseLineColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(somaBarChartView.baseLineWidth);
        int i2 = ICustomTabsCallback_Parcel + 3;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        return paint;
    }

    private final Paint WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 55;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = (Paint) this.Messages_gKt.getValue();
        int i4 = IEngagementSignalsCallback + 85;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
        return paint;
    }

    private static final Paint WakelockPlusApiCompanionExternalSyntheticLambda1(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartView, "");
        Paint paint = new Paint(1);
        paint.setColor(somaBarChartView.labelTextColor);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(somaBarChartView.labelTextSize);
        int i2 = ICustomTabsCallback_Parcel + 1;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return paint;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Iterator it;
        SomaBarChartScaleHelper somaBarChartScaleHelper;
        int i = 0;
        SomaBarChartView somaBarChartView = (SomaBarChartView) objArr[0];
        Canvas canvas = (Canvas) objArr[1];
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback + 31;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(canvas, "");
        super.onDraw(canvas);
        canvas.drawPath(somaBarChartView.WakelockPlusApiCompanionExternalSyntheticLambda1, somaBarChartView.WakelockPlusApi());
        canvas.drawPath(somaBarChartView.CoroutineDebuggingKt, somaBarChartView.IsEnabledMessageCompanion());
        canvas.drawPath(somaBarChartView._BOUNDARY, somaBarChartView.FlutterError());
        canvas.drawPath(somaBarChartView.ArtificialStackFrames, (Paint) FlutterError(ObservableMap.ColorUtils(), -374496768, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 374496772, new Object[]{somaBarChartView}, ObservableMap.ColorUtils()));
        canvas.drawPath(somaBarChartView.WakelockPlusApiCompanioncodec2, somaBarChartView.Messages_gKt());
        SomaBarChartAdapter somaBarChartAdapter = somaBarChartView.IsEnabledMessage;
        if (somaBarChartAdapter == null) {
            return null;
        }
        int i5 = IEngagementSignalsCallback + 31;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            it = somaBarChartAdapter.ColorUtils().iterator();
            i = 1;
        } else {
            it = somaBarChartAdapter.ColorUtils().iterator();
        }
        while (it.hasNext()) {
            Object next = it.next();
            if (i < 0) {
                int i6 = IEngagementSignalsCallback + 75;
                ICustomTabsCallback_Parcel = i6 % 128;
                int i7 = i6 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            SomaBarChartLineVO somaBarChartLineVO = (SomaBarChartLineVO) next;
            SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory somaBarChartLabelHelperFactory = somaBarChartView.ICustomTabsServiceDefault;
            SomaBarChartOrientation somaBarChartOrientation = somaBarChartView.barChartOrientation;
            SomaBarChartLabelStyle somaBarChartLabelStyle = somaBarChartView.barLabelStyle;
            float value = somaBarChartLineVO.getValue();
            Paint paintWakelockPlusApiCompanion = somaBarChartView.WakelockPlusApiCompanion();
            String label = somaBarChartLineVO.getLabel();
            float fColorUtilsCompanion = somaBarChartAdapter.ColorUtilsCompanion();
            float f = somaBarChartView.baseLineMargin;
            SomaBarChartScaleHelper somaBarChartScaleHelper2 = somaBarChartView._CREATION;
            if (somaBarChartScaleHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = ICustomTabsCallback_Parcel + 85;
                IEngagementSignalsCallback = i8 % 128;
                int i9 = i8 % 2;
                somaBarChartScaleHelper = null;
            } else {
                somaBarChartScaleHelper = somaBarChartScaleHelper2;
            }
            SomaBarChartLabelHelper.BarChartBounds barChartBoundsFlutterError = SomaBarChartLabelHelper.SomaBarChartLabelHelperFactory.IsEnabledMessageCompanion(somaBarChartOrientation, somaBarChartLabelStyle, i, value, paintWakelockPlusApiCompanion, label, fColorUtilsCompanion, f, somaBarChartScaleHelper).FlutterError();
            canvas.drawText(somaBarChartLineVO.getLabel(), barChartBoundsFlutterError.ColorUtils(), barChartBoundsFlutterError.FlutterError(), somaBarChartView.WakelockPlusApiCompanion());
            i++;
        }
        return null;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 87;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(p0, p1, p2, p3);
        this.ICustomTabsCallback = getPaddingStart();
        float paddingTop = getPaddingTop();
        this.ICustomTabsCallbackStubProxy = paddingTop;
        this.ICustomTabsCallbackDefault.set(this.ICustomTabsCallback, paddingTop, getWidth() - this.ICustomTabsCallback, getHeight() - this.ICustomTabsCallbackStubProxy);
        setItems(this.items);
        int i4 = ICustomTabsCallback_Parcel + 77;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(SomaBarChartAdapter p0) {
        int i = 2 % 2;
        int i2 = 0;
        if (getWidth() + getHeight() == 0) {
            int i3 = IEngagementSignalsCallback + 23;
            ICustomTabsCallback_Parcel = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 74 / 0;
                return;
            }
            return;
        }
        ColorUtils();
        SomaBarChartScaleHelper somaBarChartScaleHelper = this._CREATION;
        SomaBarChartScaleHelper somaBarChartScaleHelper2 = null;
        if (somaBarChartScaleHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaBarChartScaleHelper = null;
        }
        SomaBarChartScaleHelper.IsEnabledMessage(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1058137013, 1058137013, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{somaBarChartScaleHelper, this.ICustomTabsCallbackDefault}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
        for (Object obj : p0.ColorUtils()) {
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SomaBarChartLineVO somaBarChartLineVO = (SomaBarChartLineVO) obj;
            SomaBarChartScaleHelper somaBarChartScaleHelper3 = this._CREATION;
            if (somaBarChartScaleHelper3 == null) {
                int i5 = IEngagementSignalsCallback + 105;
                ICustomTabsCallback_Parcel = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaBarChartScaleHelper3 = null;
            }
            RectF rectFColorUtilsCompanion = somaBarChartScaleHelper3.ColorUtilsCompanion(i2);
            ColorUtilsCompanion(rectFColorUtilsCompanion, somaBarChartLineVO);
            if (somaBarChartLineVO.getState() == SomaBarChartLineState.ColorUtils && this.lineStyle == SomaBarChartLineStyle.IsEnabledMessage) {
                ColorUtils(rectFColorUtilsCompanion, somaBarChartLineVO.getValue());
            }
            i2++;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.addPath(this.WakelockPlusApiCompanion);
        this._BOUNDARY.addPath(this.ToggleMessage);
        this.CoroutineDebuggingKt.addPath(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        SomaBarChartOrientation somaBarChartOrientation = this.barChartOrientation;
        float width = getWidth();
        float height = getHeight();
        float fColorUtilsCompanion = p0.ColorUtilsCompanion();
        SomaBarChartScaleHelper somaBarChartScaleHelper4 = this._CREATION;
        if (somaBarChartScaleHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaBarChartScaleHelper2 = somaBarChartScaleHelper4;
        }
        SomaBarChartBaseLineHelper.BarChartBaseLineBounds barChartBaseLineBoundsIsEnabledMessage = SomaBarChartBaseLineHelper.IsEnabledMessage(somaBarChartOrientation, width, height, fColorUtilsCompanion, somaBarChartScaleHelper2);
        this.ArtificialStackFrames.moveTo(barChartBaseLineBoundsIsEnabledMessage.IsEnabledMessageCompanion(), barChartBaseLineBoundsIsEnabledMessage.ColorUtilsCompanion());
        this.ArtificialStackFrames.lineTo(barChartBaseLineBoundsIsEnabledMessage.IsEnabledMessage(), barChartBaseLineBoundsIsEnabledMessage.FlutterError());
    }

    private final void ColorUtilsCompanion(RectF p0, SomaBarChartLineVO p1) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 5;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        if (p1.getLineColor() != null) {
            FlutterError().setColor(p1.getLineColor().intValue());
            this.ToggleMessage.addRect(p0, Path.Direction.CW);
            return;
        }
        if (p1.getState() != SomaBarChartLineState.ColorUtils) {
            if (p1.getState() == SomaBarChartLineState.FlutterError) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.addRect(p0, Path.Direction.CW);
                return;
            }
            return;
        }
        int i4 = ICustomTabsCallback_Parcel + 61;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            this.WakelockPlusApiCompanion.addRect(p0, Path.Direction.CW);
            int i5 = 85 / 0;
        } else {
            this.WakelockPlusApiCompanion.addRect(p0, Path.Direction.CW);
        }
    }

    private final void ColorUtils(RectF p0, float p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 13;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            SomaBarChartDecoratorHelper.SomaBarChartDecoratorBounds somaBarChartDecoratorBoundsColorUtils = SomaBarChartDecoratorHelper.ColorUtils(this.barChartOrientation, this.lineWidth, p0, p1);
            this.WakelockPlusApiCompanioncodec2.addCircle(somaBarChartDecoratorBoundsColorUtils.ColorUtils(), somaBarChartDecoratorBoundsColorUtils.ColorUtilsCompanion(), somaBarChartDecoratorBoundsColorUtils.IsEnabledMessageCompanion(), somaBarChartDecoratorBoundsColorUtils.FlutterError());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaBarChartDecoratorHelper.SomaBarChartDecoratorBounds somaBarChartDecoratorBoundsColorUtils2 = SomaBarChartDecoratorHelper.ColorUtils(this.barChartOrientation, this.lineWidth, p0, p1);
        this.WakelockPlusApiCompanioncodec2.addCircle(somaBarChartDecoratorBoundsColorUtils2.ColorUtils(), somaBarChartDecoratorBoundsColorUtils2.ColorUtilsCompanion(), somaBarChartDecoratorBoundsColorUtils2.IsEnabledMessageCompanion(), somaBarChartDecoratorBoundsColorUtils2.FlutterError());
        int i3 = IEngagementSignalsCallback + 117;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static Paint.Cap ColorUtilsCompanion(SomaBarChartLineCap p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 69;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i4 == 1) {
            return Paint.Cap.BUTT;
        }
        if (i4 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i5 = ICustomTabsCallback_Parcel + 25;
        IEngagementSignalsCallback = i5 % 128;
        int i6 = i5 % 2;
        Paint.Cap cap = Paint.Cap.ROUND;
        int i7 = ICustomTabsCallback_Parcel + 49;
        IEngagementSignalsCallback = i7 % 128;
        int i8 = i7 % 2;
        return cap;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$1[((SomaBarChartLineStyle) objArr[0]).ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Paint.Style style = Paint.Style.STROKE;
            int i3 = ICustomTabsCallback_Parcel + 67;
            IEngagementSignalsCallback = i3 % 128;
            int i4 = i3 % 2;
            return style;
        }
        Paint.Style style2 = Paint.Style.FILL;
        int i5 = IEngagementSignalsCallback + 5;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return style2;
        }
        int i6 = 2 / 2;
        return style2;
    }

    private final float ColorUtils(Paint.Style p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 121;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != Paint.Style.FILL) {
            return this.borderLineWidth;
        }
        int i4 = IEngagementSignalsCallback + 17;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return this.lineWidth;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 51;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.ArtificialStackFrames.reset();
        this.WakelockPlusApiCompanion.reset();
        this.ToggleMessage.reset();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.reset();
        this.WakelockPlusApiCompanioncodec2.reset();
        this.WakelockPlusApiCodec.reset();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.reset();
        this._BOUNDARY.reset();
        this.CoroutineDebuggingKt.reset();
        int i4 = ICustomTabsCallback_Parcel + 63;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(SomaBarChartAdapter p0) {
        int i = 2 % 2;
        this._CREATION = new SomaBarChartScaleHelper.SomaBarChartScaleHelperFactory(p0, this.ICustomTabsCallback, this.ICustomTabsCallbackStubProxy, this.lineWidth, this.baseLineMargin, this.useMaxDisabledBarSize, WakelockPlusApiCompanion().measureText(p0.ToggleMessage()), this.barLabelStyle).IsEnabledMessage(this.barChartOrientation);
        int i2 = IEngagementSignalsCallback + 51;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/SomaBarChartView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaBarChartView somaBarChartView = (SomaBarChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 39;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Paint paintToggleMessage = ToggleMessage(somaBarChartView);
        int i4 = ICustomTabsCallback_Parcel + 33;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return paintToggleMessage;
    }

    public final void setUseMaxDisabledBarSize(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 105;
        int i3 = i2 % 128;
        IEngagementSignalsCallback = i3;
        int i4 = i2 % 2;
        this.useMaxDisabledBarSize = z;
        int i5 = i3 + 33;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinimalDisabledBarPercentageSize(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 9;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.minimalDisabledBarPercentageSize = f;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 73;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        this.lineWidth = f;
        int i5 = i3 + 63;
        IEngagementSignalsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback + 111;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.lineColor = i;
        if (i4 != 0) {
            throw null;
        }
    }

    public final void setLabelTextSize(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 49;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        this.labelTextSize = f;
        int i5 = i3 + 85;
        IEngagementSignalsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLabelTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback + 123;
        int i4 = i3 % 128;
        ICustomTabsCallback_Parcel = i4;
        int i5 = i3 % 2;
        this.labelTextColor = i;
        int i6 = i4 + 93;
        IEngagementSignalsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void setDisableLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel;
        int i4 = i3 + 123;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        this.disableLineColor = i;
        int i6 = i3 + 123;
        IEngagementSignalsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 15 / 0;
        }
    }

    public final void setDecoratorColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback + 83;
        int i4 = i3 % 128;
        ICustomTabsCallback_Parcel = i4;
        int i5 = i3 % 2;
        this.decoratorColor = i;
        int i6 = i4 + 57;
        IEngagementSignalsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 21 / 0;
        }
    }

    public final void setBorderLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 39;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.borderLineWidth = f;
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
    }

    public final void setBaseLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 51;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        this.baseLineWidth = f;
        int i5 = i3 + 123;
        IEngagementSignalsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
    }

    public final void setBaseLinePosition(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 115;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        this.baseLinePosition = f;
        int i5 = i3 + 119;
        IEngagementSignalsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setBaseLineMargin(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 83;
        int i3 = i2 % 128;
        IEngagementSignalsCallback = i3;
        int i4 = i2 % 2;
        this.baseLineMargin = f;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 111;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
    }

    public final void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel;
        int i4 = i3 + 77;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        this.baseLineColor = i;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i3 + 39;
        IEngagementSignalsCallback = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setBarLabelStyle(SomaBarChartLabelStyle somaBarChartLabelStyle) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 101;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartLabelStyle, "");
        this.barLabelStyle = somaBarChartLabelStyle;
        int i4 = IEngagementSignalsCallback + 63;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBarChartOrientation(SomaBarChartOrientation somaBarChartOrientation) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 17;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaBarChartOrientation, "");
        this.barChartOrientation = somaBarChartOrientation;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        int i5 = ICustomTabsCallback_Parcel + 57;
        IEngagementSignalsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        FlutterError(ObservableMap.ColorUtils(), -684348361, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 684348364, new Object[]{this, p0}, ObservableMap.ColorUtils());
    }

    public final boolean getUseMaxDisabledBarSize() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 63;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.useMaxDisabledBarSize;
        }
        throw null;
    }

    public final float getMinimalDisabledBarPercentageSize() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 15;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.minimalDisabledBarPercentageSize;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getLineWidth() {
        float f;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel;
        int i3 = i2 + 5;
        IEngagementSignalsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.lineWidth;
            int i4 = 2 / 0;
        } else {
            f = this.lineWidth;
        }
        int i5 = i2 + 97;
        IEngagementSignalsCallback = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final SomaBarChartLineStyle getLineStyle() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 25;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lineStyle;
        }
        throw null;
    }

    public final int getLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback;
        int i3 = i2 + 9;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.lineColor;
        int i6 = i2 + 13;
        ICustomTabsCallback_Parcel = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final SomaBarChartLineCap getLineCap() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 79;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        SomaBarChartLineCap somaBarChartLineCap = this.lineCap;
        int i5 = i3 + 91;
        IEngagementSignalsCallback = i5 % 128;
        int i6 = i5 % 2;
        return somaBarChartLineCap;
    }

    public final float getLabelTextSize() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 113;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.labelTextSize;
        }
        throw null;
    }

    public final int getLabelTextColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback;
        int i3 = i2 + 41;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.labelTextColor;
        int i6 = i2 + 115;
        ICustomTabsCallback_Parcel = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SomaBarChartLineVO> getItems() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 75;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.items;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaBarChartLineStyle getDisabledLineStyle() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 51;
        int i3 = i2 % 128;
        IEngagementSignalsCallback = i3;
        int i4 = i2 % 2;
        SomaBarChartLineStyle somaBarChartLineStyle = this.disabledLineStyle;
        int i5 = i3 + 109;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return somaBarChartLineStyle;
    }

    public final SomaBarChartLineCap getDisabledLineCap() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback;
        int i3 = i2 + 105;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        SomaBarChartLineCap somaBarChartLineCap = this.disabledLineCap;
        int i5 = i2 + 23;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return somaBarChartLineCap;
    }

    public final int getDisableLineColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel;
        int i4 = i3 + 119;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.disableLineColor;
            int i5 = 22 / 0;
        } else {
            i = this.disableLineColor;
        }
        int i6 = i3 + 71;
        IEngagementSignalsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 45 / 0;
        }
        return i;
    }

    public final int getDecoratorColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 3;
        int i3 = i2 % 128;
        IEngagementSignalsCallback = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.decoratorColor;
        int i5 = i3 + 43;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final float getBorderLineWidth() {
        float f;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel;
        int i3 = i2 + 77;
        IEngagementSignalsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.borderLineWidth;
            int i4 = 79 / 0;
        } else {
            f = this.borderLineWidth;
        }
        int i5 = i2 + 67;
        IEngagementSignalsCallback = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float getBaseLineWidth() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 79;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.baseLineWidth;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getBaseLinePosition() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 39;
        int i3 = i2 % 128;
        IEngagementSignalsCallback = i3;
        int i4 = i2 % 2;
        float f = this.baseLinePosition;
        int i5 = i3 + 75;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
        return f;
    }

    public final float getBaseLineMargin() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 107;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        float f = this.baseLineMargin;
        int i4 = i3 + 99;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final int getBaseLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 33;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        int i5 = this.baseLineColor;
        int i6 = i3 + 91;
        IEngagementSignalsCallback = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final SomaBarChartLabelStyle getBarLabelStyle() {
        SomaBarChartLabelStyle somaBarChartLabelStyle;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback;
        int i3 = i2 + 55;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            somaBarChartLabelStyle = this.barLabelStyle;
            int i4 = 96 / 0;
        } else {
            somaBarChartLabelStyle = this.barLabelStyle;
        }
        int i5 = i2 + 101;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return somaBarChartLabelStyle;
        }
        throw null;
    }

    public final SomaBarChartOrientation getBarChartOrientation() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 9;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.barChartOrientation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Paint.Style FlutterError(SomaBarChartLineStyle p0) {
        return (Paint.Style) FlutterError(ObservableMap.ColorUtils(), 1541536781, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1541536780, new Object[]{p0}, ObservableMap.ColorUtils());
    }

    private final CornerPathEffect ColorUtilsCompanion() {
        return (CornerPathEffect) FlutterError(ObservableMap.ColorUtils(), 2008052850, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -2008052845, new Object[]{this}, ObservableMap.ColorUtils());
    }

    private final Paint IsEnabledMessage() {
        return (Paint) FlutterError(ObservableMap.ColorUtils(), -374496768, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 374496772, new Object[]{this}, ObservableMap.ColorUtils());
    }

    private static final CornerPathEffect WakelockPlusApi(SomaBarChartView somaBarChartView) {
        return (CornerPathEffect) FlutterError(ObservableMap.ColorUtils(), 1901200591, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1901200589, new Object[]{somaBarChartView}, ObservableMap.ColorUtils());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBarChartView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBarChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBarChartView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ICustomTabsServiceStubProxy + 109;
        IEngagementSignalsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Paint ToggleMessageCompanion(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 125;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Paint paintArtificialStackFrames = ArtificialStackFrames(somaBarChartView);
        int i4 = ICustomTabsCallback_Parcel + 31;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return paintArtificialStackFrames;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Paint WakelockPlusApiCompanion(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 49;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Paint paintWakelockPlusApiCodec = WakelockPlusApiCodec(somaBarChartView);
        int i4 = IEngagementSignalsCallback + 109;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return paintWakelockPlusApiCodec;
    }

    public static /* synthetic */ Paint IsEnabledMessageCompanion(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 83;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Paint paintWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(somaBarChartView);
        int i4 = IEngagementSignalsCallback + 55;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return paintWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ Paint ColorUtils(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 61;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Paint paintWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(somaBarChartView);
        int i4 = IEngagementSignalsCallback + 7;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return paintWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Paint FlutterError(SomaBarChartView somaBarChartView) {
        return (Paint) FlutterError(ObservableMap.ColorUtils(), 852950208, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -852950208, new Object[]{somaBarChartView}, ObservableMap.ColorUtils());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[SomaBarChartLineCap.values().length];
            try {
                iArr[SomaBarChartLineCap.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaBarChartLineCap.IsEnabledMessage.ordinal()] = 2;
                int i = ColorUtils + 35;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SomaBarChartLineStyle.values().length];
            try {
                iArr2[SomaBarChartLineStyle.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SomaBarChartLineStyle.IsEnabledMessageCompanion.ordinal()] = 2;
                int i3 = ColorUtilsCompanion + 73;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ CornerPathEffect ColorUtilsCompanion(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 79;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        CornerPathEffect cornerPathEffect = (CornerPathEffect) FlutterError(ObservableMap.ColorUtils(), 1901200591, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1901200589, new Object[]{somaBarChartView}, ObservableMap.ColorUtils());
        int i4 = IEngagementSignalsCallback + 97;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return cornerPathEffect;
    }

    public static /* synthetic */ Paint IsEnabledMessage(SomaBarChartView somaBarChartView) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 55;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Paint paintMessages_gKt = Messages_gKt(somaBarChartView);
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return paintMessages_gKt;
    }
}
