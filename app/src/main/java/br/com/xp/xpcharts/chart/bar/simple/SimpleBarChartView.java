package br.com.xp.xpcharts.chart.bar.simple;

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
import androidx.core.content.ContextCompat;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.adapter.MaxLengthChartAdapter;
import br.com.xp.xpcharts.chart.scale.ScaleHelper;
import br.com.xp.xpcharts.chart.scrub.OnScrubEndListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubStartListener;
import br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.webviewflutter.ResultCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u001a\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J%\u0010\u001e\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u000e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\n¢\u0006\u0004\b!\u0010\u0019J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J/\u0010%\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b%\u0010&J/\u0010+\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010&J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\u0015R*\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0019R*\u00104\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00100\u001a\u0004\b5\u00102\"\u0004\b6\u0010\u0019R*\u00107\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010-R*\u0010<\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00108\u001a\u0004\b=\u0010:\"\u0004\b>\u0010-R*\u0010?\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u00108\u001a\u0004\b@\u0010:\"\u0004\bA\u0010-R.\u0010C\u001a\u0004\u0018\u00010B2\b\u0010.\u001a\u0004\u0018\u00010B8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR*\u0010J\u001a\u00020I2\u0006\u0010.\u001a\u00020I8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bJ\u0010L\"\u0004\bM\u0010NR$\u0010P\u001a\u0004\u0018\u00010O8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010W\u001a\u0004\u0018\u00010V8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010^\u001a\u0004\u0018\u00010]8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0014\u0010\u0018\u001a\u00020d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010eR\u0014\u0010\u001a\u001a\u00020f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010gR\u0014\u0010,\u001a\u00020f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010gR\u0014\u0010\u0012\u001a\u00020h8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010iR\u0016\u0010\u001e\u001a\u00020h8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\bj\u0010iR\u0016\u0010\u0016\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bk\u00108R\u0018\u0010j\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010\u001b\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bo\u00108R\u0016\u0010\u0017\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u00108R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bp\u00100R\u0016\u0010o\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0016\u0010m\u001a\u00020I8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010KR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001d0q8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bu\u0010vR$\u0010x\u001a\u0004\u0018\u00010w8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0018\u0010k\u001a\u0004\u0018\u00010~8\u0004@\u0004X\u0085\f¢\u0006\u0006\n\u0004\b,\u0010\u007fR\u0017\u0010r\u001a\u0004\u0018\u00010~8CX\u0082\u0004¢\u0006\u0007\u001a\u0005\bj\u0010\u0080\u0001R\u0017\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0082\u0001"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartView;", "Landroid/view/View;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "ColorUtilsCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ToggleMessageCompanion", "()V", "WakelockPlusApiCompanion", "Messages_gKt", "IsEnabledMessageCompanion", "(I)V", "ColorUtils", "ToggleMessage", "", "", "FlutterError", "(Ljava/util/List;F)I", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "IsEnabledMessage", "(F)V", "value", "barColor", "I", "getBarColor", "()I", "setBarColor", "disabledBarColor", "getDisabledBarColor", "setDisabledBarColor", "minSpacing", CoreConstants.Wrapper.Type.FLUTTER, "getMinSpacing", "()F", "setMinSpacing", "maxSpacing", "getMaxSpacing", "setMaxSpacing", "maxBarSize", "getMaxBarSize", "setMaxBarSize", "Lbr/com/xp/xpcharts/chart/adapter/MaxLengthChartAdapter;", "barAdapter", "Lbr/com/xp/xpcharts/chart/adapter/MaxLengthChartAdapter;", "getBarAdapter", "()Lbr/com/xp/xpcharts/chart/adapter/MaxLengthChartAdapter;", "setBarAdapter", "(Lbr/com/xp/xpcharts/chart/adapter/MaxLengthChartAdapter;)V", "", "isScrubEnabled", "Z", "()Z", "setScrubEnabled", "(Z)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "onScrubListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "getOnScrubListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "setOnScrubListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "onScrubEndListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "getOnScrubEndListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "setOnScrubEndListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "onScrubStartListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "getOnScrubStartListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "setOnScrubStartListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;)V", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "WakelockPlusApi", "WakelockPlusApiCodec", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "", "_BOUNDARY", "Ljava/util/List;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartAnimator;", "simpleBarChartAnimator", "Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartAnimator;", "getSimpleBarChartAnimator", "()Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartAnimator;", "setSimpleBarChartAnimator", "(Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartAnimator;)V", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "()Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartView$dataSetObserver$1;", "Lbr/com/xp/xpcharts/chart/bar/simple/SimpleBarChartView$dataSetObserver$1;", "CoroutineDebuggingKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleBarChartView extends View implements ScrubGestureDetector.ScrubListener {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Path ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    protected Animator WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Paint ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RectF IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Path IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Paint FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SimpleBarChartView$dataSetObserver$1 CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private ScaleHelper WakelockPlusApi;
    private ScrubGestureDetector WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private float ToggleMessage;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final List<Float> ArtificialStackFrames;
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

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i7 | i6;
        int i9 = (~i8) | (~(i7 | i));
        int i10 = (~((~i) | i7 | (~i6))) | (~(i4 | i6));
        int i11 = i4 + i6 + i3 + ((-540997959) * i2) + (162607451 * i5);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i4) + 1723858944 + (1667710703 * i6) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i3) + ((-672137216) * i2) + (483393536 * i5) + (377683968 * i12);
        int i14 = (i4 * 228155117) + 240245784 + (i6 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i3 * 228155391) + (i2 * (-329950905)) + (i5 * (-2026639707)) + (i12 * 159186944);
        int i15 = i13 + (i14 * i14 * (-1451425792));
        return i15 != 1 ? i15 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public static final /* synthetic */ void access$populateBarPath(SimpleBarChartView simpleBarChartView) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 5;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        simpleBarChartView.WakelockPlusApiCompanion();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBarColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 37;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        this.barColor = i;
        invalidate();
        int i5 = CoroutineDebuggingKt + 99;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDisabledBarColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 43;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        this.disabledBarColor = i;
        invalidate();
        int i5 = CoroutineDebuggingKt + 123;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinSpacing(float f) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 61;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.minSpacing = f;
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -761126025, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), 761126025);
        int i4 = CoroutineDebuggingKt + 9;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setMaxSpacing(float f) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.maxSpacing = f;
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -761126025, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), 761126025);
        int i4 = ICustomTabsCallback + 87;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMaxBarSize(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 19;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this.maxBarSize = f;
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -761126025, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), 761126025);
        int i4 = ICustomTabsCallback + 61;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setBarAdapter(MaxLengthChartAdapter maxLengthChartAdapter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 113;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.barAdapter = maxLengthChartAdapter;
            throw null;
        }
        this.barAdapter = maxLengthChartAdapter;
        if (maxLengthChartAdapter != null) {
            maxLengthChartAdapter.ColorUtils(this.CoroutineDebuggingKt);
            int i3 = ICustomTabsCallback + 81;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        int i4 = i2 % 2;
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (scrubGestureDetector != null) {
            int i5 = i3 + 21;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            scrubGestureDetector.IsEnabledMessage(z);
            if (i6 == 0) {
                int i7 = 69 / 0;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.animation.Animator WakelockPlusApi() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView.CoroutineDebuggingKt
            int r2 = r1 + 57
            int r3 = r2 % 128
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView.ICustomTabsCallback = r3
            int r2 = r2 % r0
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartAnimator r2 = r4.simpleBarChartAnimator
            if (r2 == 0) goto L2c
            int r1 = r1 + 39
            int r3 = r1 % 128
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView.ICustomTabsCallback = r3
            int r1 = r1 % r0
            br.com.xp.xpcharts.chart.adapter.MaxLengthChartAdapter r1 = r4.barAdapter
            if (r1 == 0) goto L2c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            br.com.xp.xpcharts.chart.adapter.MaxLengthChartAdapter r1 = r4.barAdapter
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r1 = r1.IsEnabledMessageCompanion()
            android.animation.Animator r1 = r2.ColorUtilsCompanion(r4, r1)
            goto L2d
        L2c:
            r1 = 0
        L2d:
            int r2 = br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView.ICustomTabsCallback
            int r2 = r2 + 125
            int r3 = r2 % 128
            br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView.CoroutineDebuggingKt = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView.WakelockPlusApi():android.animation.Animator");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView$dataSetObserver$1] */
    public SimpleBarChartView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new RectF();
        this.ColorUtils = new Path();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Paint(1);
        this.WakelockPlusApiCompanion = this.maxSpacing;
        this.ToggleMessageCompanion = -1;
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.ArtificialStackFrames = new ArrayList();
        this.CoroutineDebuggingKt = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 29;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    SimpleBarChartView.access$populateBarPath(this.FlutterError);
                    this.FlutterError.ColorUtils();
                } else {
                    super.onChanged();
                    SimpleBarChartView.access$populateBarPath(this.FlutterError);
                    this.FlutterError.ColorUtils();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 103;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    super.onInvalidated();
                    this.FlutterError.IsEnabledMessageCompanion();
                    int i3 = ColorUtils + 27;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
                super.onInvalidated();
                this.FlutterError.IsEnabledMessageCompanion();
                throw null;
            }
        };
        ColorUtilsCompanion(context, null, R.attr.ColorUtils, R.style.ColorUtils);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView$dataSetObserver$1] */
    public SimpleBarChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new RectF();
        this.ColorUtils = new Path();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Paint(1);
        this.WakelockPlusApiCompanion = this.maxSpacing;
        this.ToggleMessageCompanion = -1;
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.ArtificialStackFrames = new ArrayList();
        this.CoroutineDebuggingKt = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 29;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    SimpleBarChartView.access$populateBarPath(this.FlutterError);
                    this.FlutterError.ColorUtils();
                } else {
                    super.onChanged();
                    SimpleBarChartView.access$populateBarPath(this.FlutterError);
                    this.FlutterError.ColorUtils();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 103;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    super.onInvalidated();
                    this.FlutterError.IsEnabledMessageCompanion();
                    int i3 = ColorUtils + 27;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
                super.onInvalidated();
                this.FlutterError.IsEnabledMessageCompanion();
                throw null;
            }
        };
        ColorUtilsCompanion(context, attributeSet, R.attr.ColorUtils, R.style.ColorUtils);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView$dataSetObserver$1] */
    public SimpleBarChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new RectF();
        this.ColorUtils = new Path();
        this.IsEnabledMessage = new Path();
        this.ColorUtilsCompanion = new Paint(1);
        this.WakelockPlusApiCompanion = this.maxSpacing;
        this.ToggleMessageCompanion = -1;
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.ArtificialStackFrames = new ArrayList();
        this.CoroutineDebuggingKt = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 29;
                ColorUtilsCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    super.onChanged();
                    SimpleBarChartView.access$populateBarPath(this.FlutterError);
                    this.FlutterError.ColorUtils();
                } else {
                    super.onChanged();
                    SimpleBarChartView.access$populateBarPath(this.FlutterError);
                    this.FlutterError.ColorUtils();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = ColorUtilsCompanion + 103;
                ColorUtils = i22 % 128;
                Object obj = null;
                if (i22 % 2 == 0) {
                    super.onInvalidated();
                    this.FlutterError.IsEnabledMessageCompanion();
                    int i3 = ColorUtils + 27;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
                super.onInvalidated();
                this.FlutterError.IsEnabledMessageCompanion();
                throw null;
            }
        };
        ColorUtilsCompanion(context, attributeSet, i, R.style.ColorUtils);
    }

    private final void ColorUtilsCompanion(Context p0, AttributeSet p1, int p2, int p3) {
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, R.styleable.addContentView, p2, p3);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBarColor(typedArrayObtainStyledAttributes.getColor(R.styleable.menuHostHelperlambda0, ContextCompat.getColor(p0, R.color.ToggleMessageCompanion)));
        setDisabledBarColor(typedArrayObtainStyledAttributes.getColor(R.styleable.addOnContextAvailableListener, ContextCompat.getColor(p0, R.color.IsEnabledMessage)));
        setMinSpacing(typedArrayObtainStyledAttributes.getDimension(R.styleable.addOnPictureInPictureModeChangedListener, getResources().getDimension(R.dimen._CREATION)));
        setMaxSpacing(typedArrayObtainStyledAttributes.getDimension(R.styleable.addOnConfigurationChangedListener, getResources().getDimension(R.dimen.WakelockPlusApiCompanioncodec2)));
        setMaxBarSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.addOnMultiWindowModeChangedListener, getResources().getDimension(R.dimen.WakelockPlusApiCompanionExternalSyntheticLambda1)));
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.addMenuProvider, false);
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtilsCompanion.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ColorUtilsCompanion.setColor(this.barColor);
        this.ColorUtilsCompanion.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint = new Paint(this.ColorUtilsCompanion);
        this.FlutterError = paint;
        paint.setColor(this.disabledBarColor);
        ToggleMessageCompanion();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            this.simpleBarChartAnimator = new SimpleBarChartAnimator();
            int i2 = CoroutineDebuggingKt + 117;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ICustomTabsCallback + 83;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop());
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(this.isScrubEnabled);
        setOnTouchListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int i2 = CoroutineDebuggingKt + 57;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 5 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApiCompanion() {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.bar.simple.SimpleBarChartView.WakelockPlusApiCompanion():void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SimpleBarChartView simpleBarChartView = (SimpleBarChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 87;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        int i4 = i2 % 2;
        MaxLengthChartAdapter maxLengthChartAdapter = simpleBarChartView.barAdapter;
        if (maxLengthChartAdapter != null) {
            int i5 = i3 + 71;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            float fIntValue = simpleBarChartView.IsEnabledMessageCompanion.right / (maxLengthChartAdapter.WakelockPlusApiCompanion() != null ? r4.intValue() : maxLengthChartAdapter.IsEnabledMessageCompanion());
            Float fValueOf = Float.valueOf(fIntValue);
            float fFloatValue = fValueOf.floatValue();
            float f = simpleBarChartView.maxBarSize;
            if (fFloatValue <= f) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                fIntValue = f;
            }
            float f2 = fIntValue * 0.3f;
            simpleBarChartView.WakelockPlusApiCompanion = f2;
            float f3 = simpleBarChartView.minSpacing;
            if (f2 < f3) {
                simpleBarChartView.WakelockPlusApiCompanion = f3;
                return null;
            }
            float f4 = simpleBarChartView.maxSpacing;
            if (f2 > f4) {
                int i7 = ICustomTabsCallback + 71;
                CoroutineDebuggingKt = i7 % 128;
                int i8 = i7 % 2;
                simpleBarChartView.WakelockPlusApiCompanion = f4;
            }
        }
        int i9 = ICustomTabsCallback + 67;
        CoroutineDebuggingKt = i9 % 128;
        int i10 = i9 % 2;
        return null;
    }

    public final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 59;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanioncodec2 = p0;
            WakelockPlusApiCompanion();
        } else {
            this.WakelockPlusApiCompanioncodec2 = p0;
            WakelockPlusApiCompanion();
            int i3 = 27 / 0;
        }
    }

    protected final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 1;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Animator animator = this.WakelockPlusApiCodec;
        if (animator != null) {
            animator.cancel();
        }
        Animator animatorWakelockPlusApi = WakelockPlusApi();
        this.WakelockPlusApiCodec = animatorWakelockPlusApi;
        if (animatorWakelockPlusApi != null) {
            animatorWakelockPlusApi.start();
        }
        int i4 = CoroutineDebuggingKt + 89;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 29;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.reset();
        this.ColorUtils.reset();
        invalidate();
        int i4 = CoroutineDebuggingKt + 9;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 105;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        int i4 = ICustomTabsCallback + 73;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static int FlutterError(List<Float> p0, float p1) {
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
            int i3 = ICustomTabsCallback + 13;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            return (-2) - iBinarySearch;
        }
        int i5 = (-2) - iBinarySearch;
        if (p0.get(i2).floatValue() - p1 > p1 - p0.get(i5).floatValue()) {
            i2 = i5;
        }
        int i6 = ICustomTabsCallback + 27;
        CoroutineDebuggingKt = i6 % 128;
        if (i6 % 2 == 0) {
            return i2;
        }
        throw null;
    }

    public final void setIndexSelected(int index) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 5;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion = index;
            WakelockPlusApiCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ToggleMessageCompanion = index;
        WakelockPlusApiCompanion();
        int i3 = ICustomTabsCallback + 39;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        p0.drawPath(this.ColorUtils, this.ColorUtilsCompanion);
        Path path = this.IsEnabledMessage;
        Paint paint = this.FlutterError;
        if (paint == null) {
            int i2 = ICustomTabsCallback + 53;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ICustomTabsCallback + 93;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            paint = null;
        }
        p0.drawPath(path, paint);
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 79;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(p0, p1, p2, p3);
        ToggleMessage();
        WakelockPlusApiCompanion();
        int i4 = ICustomTabsCallback + 61;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.view.View
    public final void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 109;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            super.setPadding(left, top, right, bottom);
            ToggleMessage();
            WakelockPlusApiCompanion();
            int i3 = ICustomTabsCallback + 99;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.setPadding(left, top, right, bottom);
        ToggleMessage();
        WakelockPlusApiCompanion();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 71;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion = FlutterError(this.ArtificialStackFrames, f);
            WakelockPlusApiCompanion();
            throw null;
        }
        this.ToggleMessageCompanion = FlutterError(this.ArtificialStackFrames, f);
        WakelockPlusApiCompanion();
        int i3 = CoroutineDebuggingKt + 109;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SimpleBarChartView simpleBarChartView = (SimpleBarChartView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 101;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            OnScrubEndListener onScrubEndListener = simpleBarChartView.onScrubEndListener;
            simpleBarChartView.ToggleMessageCompanion = -1;
            simpleBarChartView.WakelockPlusApiCompanion();
            throw null;
        }
        OnScrubEndListener onScrubEndListener2 = simpleBarChartView.onScrubEndListener;
        simpleBarChartView.ToggleMessageCompanion = -1;
        simpleBarChartView.WakelockPlusApiCompanion();
        int i3 = CoroutineDebuggingKt + 105;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SimpleBarChartView simpleBarChartView = (SimpleBarChartView) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 105;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            OnScrubStartListener onScrubStartListener = simpleBarChartView.onScrubStartListener;
            obj.hashCode();
            throw null;
        }
        OnScrubStartListener onScrubStartListener2 = simpleBarChartView.onScrubStartListener;
        int i4 = i3 + 115;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return null;
    }

    public final void setSimpleBarChartAnimator(SimpleBarChartAnimator simpleBarChartAnimator) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 79;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.simpleBarChartAnimator = simpleBarChartAnimator;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 41;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        this.onScrubStartListener = onScrubStartListener;
        if (i4 == 0) {
            int i5 = 57 / 0;
        }
        int i6 = i3 + 37;
        CoroutineDebuggingKt = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOnScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 41;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.onScrubListener = onScrubListener;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setOnScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 53;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this.onScrubEndListener = onScrubEndListener;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 105;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanioncodec2 = -1;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void IsEnabledMessage() {
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1064065604, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), -1064065603);
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 995244424, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), -995244422);
    }

    public final boolean isScrubEnabled() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 105;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isScrubEnabled;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return z;
    }

    public final SimpleBarChartAnimator getSimpleBarChartAnimator() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 119;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.simpleBarChartAnimator;
        }
        throw null;
    }

    public final OnScrubStartListener getOnScrubStartListener() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 85;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        OnScrubStartListener onScrubStartListener = this.onScrubStartListener;
        int i5 = i3 + 115;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 == 0) {
            return onScrubStartListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OnScrubListener getOnScrubListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        OnScrubListener onScrubListener = this.onScrubListener;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return onScrubListener;
    }

    public final OnScrubEndListener getOnScrubEndListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 55;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        OnScrubEndListener onScrubEndListener = this.onScrubEndListener;
        int i5 = i2 + 75;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return onScrubEndListener;
    }

    public final float getMinSpacing() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 39;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        float f = this.minSpacing;
        int i5 = i3 + 53;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getMaxSpacing() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 43;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        float f = this.maxSpacing;
        int i5 = i3 + 41;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float getMaxBarSize() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 47;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        float f = this.maxBarSize;
        int i5 = i3 + 57;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getDisabledBarColor() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 31;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        int i5 = this.disabledBarColor;
        int i6 = i3 + 15;
        CoroutineDebuggingKt = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getBarColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 117;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        int i4 = i2 % 2;
        int i5 = this.barColor;
        int i6 = i3 + 71;
        ICustomTabsCallback = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final MaxLengthChartAdapter getBarAdapter() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 9;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        MaxLengthChartAdapter maxLengthChartAdapter = this.barAdapter;
        int i5 = i2 + 27;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 == 0) {
            return maxLengthChartAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void Messages_gKt() {
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -761126025, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), 761126025);
    }
}
