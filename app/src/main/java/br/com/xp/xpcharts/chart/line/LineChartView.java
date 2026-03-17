package br.com.xp.xpcharts.chart.line;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import br.com.xp.xpcharts.chart.line.animation.LineChartAnimator;
import br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorImp;
import br.com.xp.xpcharts.chart.scale.ScaleHelper;
import br.com.xp.xpcharts.chart.scrub.OnScrubEndListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubIndexChangeListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubStartListener;
import br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector;
import br.com.xp.xpcharts.chart.scrub.ScrubLineChangeListener;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use LineChartViewV2")
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 Ø\u00012\u00020\u00012\u00020\u0002:\u0002Ø\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u001fH\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0017J\u0017\u0010%\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J/\u0010+\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0019J\u0017\u0010-\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020,H\u0014¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u001f¢\u0006\u0004\b0\u0010!J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f01¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\b\u0012\u0004\u0012\u00020\u001f01¢\u0006\u0004\b4\u00103J\u000f\u0010\u0016\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u00105\u001a\u00020\rH\u0004¢\u0006\u0004\b5\u0010\u0011J\u000f\u00106\u001a\u00020\rH\u0002¢\u0006\u0004\b6\u0010\u0011J%\u0010 \u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u001f012\u0006\u0010\u0006\u001a\u00020\u001fH\u0004¢\u0006\u0004\b \u00107J\u0015\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\u0007¢\u0006\u0004\b9\u0010\u0017J\u0017\u00105\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u0010\u0017J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020,H\u0002¢\u0006\u0004\b\u0016\u0010.J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u000e\u0010!J\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u0011J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0011R*\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010\u0017R*\u0010@\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010<\u001a\u0004\bA\u0010>\"\u0004\bB\u0010\u0017R*\u0010C\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010!R*\u0010I\u001a\u00020H2\u0006\u0010:\u001a\u00020H8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR*\u0010O\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010D\u001a\u0004\bP\u0010F\"\u0004\bQ\u0010!R*\u0010R\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010<\u001a\u0004\bS\u0010>\"\u0004\bT\u0010\u0017R*\u0010U\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010<\u001a\u0004\bV\u0010>\"\u0004\bW\u0010\u0017R*\u0010X\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010<\u001a\u0004\bY\u0010>\"\u0004\bZ\u0010\u0017R*\u0010[\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010<\u001a\u0004\b\\\u0010>\"\u0004\b]\u0010\u0017R*\u0010^\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010<\u001a\u0004\b_\u0010>\"\u0004\b`\u0010\u0017R*\u0010a\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010D\u001a\u0004\bb\u0010F\"\u0004\bc\u0010!R.\u0010e\u001a\u0004\u0018\u00010d2\b\u0010:\u001a\u0004\u0018\u00010d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR.\u0010k\u001a\u0004\u0018\u00010\u00072\b\u0010:\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR*\u0010q\u001a\u00020H2\u0006\u0010:\u001a\u00020H8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010J\u001a\u0004\bq\u0010L\"\u0004\br\u0010NR\u0011\u0010\u0016\u001a\u00020\u001b8G¢\u0006\u0006\u001a\u0004\bs\u0010tR*\u0010u\u001a\u00020H2\u0006\u0010:\u001a\u00020H8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010J\u001a\u0004\bv\u0010L\"\u0004\bw\u0010NR$\u0010y\u001a\u0004\u0018\u00010x8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R+\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R,\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R&\u0010\u009b\u0001\u001a\u00020H8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010J\u001a\u0005\b\u009c\u0001\u0010L\"\u0005\b\u009d\u0001\u0010NR/\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u009e\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0005\b¡\u0001\u00103\"\u0006\b¢\u0001\u0010£\u0001R/\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u009e\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\b¤\u0001\u0010 \u0001\u001a\u0005\b¥\u0001\u00103\"\u0006\b¦\u0001\u0010£\u0001R!\u0010 \u001a\u00030§\u00018\u0005@DX\u0085\f¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u0018\u0010\u000e\u001a\u00030§\u00018\u0004@DX\u0085\f¢\u0006\u0007\n\u0005\b\u000e\u0010©\u0001R!\u0010%\u001a\u00030§\u00018\u0005@DX\u0085\f¢\u0006\u0010\n\u0006\b¬\u0001\u0010©\u0001\u001a\u0006\b\u00ad\u0001\u0010«\u0001R0\u00105\u001a\u00030§\u00012\u0007\u0010\u0004\u001a\u00030§\u00018\u0005@EX\u0085\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010©\u0001\u001a\u0006\b¬\u0001\u0010«\u0001\"\u0005\b%\u0010®\u0001R!\u0010°\u0001\u001a\u00030§\u00018\u0005@DX\u0085\f¢\u0006\u000f\n\u0005\bs\u0010©\u0001\u001a\u0006\b¯\u0001\u0010«\u0001R \u0010¨\u0001\u001a\u00030§\u00018\u0005@DX\u0085\f¢\u0006\u000e\n\u0005\b5\u0010©\u0001\u001a\u0005\b%\u0010«\u0001R!\u0010\"\u001a\u00030§\u00018\u0005@DX\u0085\f¢\u0006\u0010\n\u0006\b±\u0001\u0010©\u0001\u001a\u0006\b²\u0001\u0010«\u0001R&\u0010ª\u0001\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u001f8\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\b³\u0001\u0010D\"\u0004\b5\u0010!R+\u0010´\u0001\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u001f8\u0005@EX\u0085\u000e¢\u0006\u0012\n\u0004\b \u0010D\u001a\u0004\b\"\u0010F\"\u0004\b\u0016\u0010!R&\u0010³\u0001\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00078\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\bµ\u0001\u0010<\"\u0004\b \u0010\u0017R\u0019\u0010·\u0001\u001a\u0004\u0018\u00010\u001f8EX\u0084\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010¶\u0001R\u0016\u0010µ\u0001\u001a\u00020H8EX\u0084\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010LR&\u0010º\u0001\u001a\u00020H2\u0006\u0010\u0004\u001a\u00020H8\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\b¹\u0001\u0010J\"\u0004\b\u0016\u0010NR\u0016\u0010¹\u0001\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010»\u0001R\u001e\u0010¼\u0001\u001a\u00020\u001b8\u0005X\u0085\u0004¢\u0006\u000f\n\u0006\b²\u0001\u0010»\u0001\u001a\u0005\b·\u0001\u0010tR\u001d\u0010\u00ad\u0001\u001a\u00020\u001b8\u0005X\u0085\u0004¢\u0006\u000e\n\u0005\b\u0016\u0010»\u0001\u001a\u0005\b¨\u0001\u0010tR\u001d\u0010¯\u0001\u001a\u00020\u001b8\u0005X\u0085\u0004¢\u0006\u000e\n\u0005\b2\u0010»\u0001\u001a\u0005\b½\u0001\u0010tR\u0017\u0010½\u0001\u001a\u00020\u001b8\u0004X\u0085\u0004¢\u0006\b\n\u0006\b´\u0001\u0010»\u0001R+\u0010²\u0001\u001a\u0005\u0018\u00010¾\u00018\u0005@\u0005X\u0085\u000e¢\u0006\u0017\n\u0006\b¼\u0001\u0010¿\u0001\u001a\u0006\bº\u0001\u0010À\u0001\"\u0005\b%\u0010Á\u0001R\u001f\u0010¬\u0001\u001a\u00030Â\u00018\u0005X\u0085\u0004¢\u0006\u000f\n\u0005\b\"\u0010Ã\u0001\u001a\u0006\b¹\u0001\u0010Ä\u0001R\u001e\u00102\u001a\u00020\u001f8\u0005@\u0004X\u0085\f¢\u0006\u000e\n\u0005\bª\u0001\u0010D\u001a\u0005\b´\u0001\u0010FR!\u00104\u001a\u00030Â\u00018\u0005@\u0004X\u0085\f¢\u0006\u0010\n\u0006\b°\u0001\u0010Ã\u0001\u001a\u0006\b°\u0001\u0010Ä\u0001R \u0010s\u001a\u00030Â\u00018\u0005@\u0004X\u0085\f¢\u0006\u000f\n\u0005\b4\u0010Ã\u0001\u001a\u0006\b¼\u0001\u0010Ä\u0001R'\u0010±\u0001\u001a\u0004\u0018\u00010\u00078\u0005@\u0005X\u0085\u000e¢\u0006\u0014\n\u0005\b½\u0001\u0010l\u001a\u0005\bµ\u0001\u0010n\"\u0004\b5\u0010pR\u0017\u0010\u0013\u001a\u00020H8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bº\u0001\u0010JR\u0019\u0010\u0010\u001a\u00030§\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010©\u0001R\u001b\u0010\u0012\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010Æ\u0001R,\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R&\u0010Î\u0001\u001a\u00020\u001f8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\bÎ\u0001\u0010D\u001a\u0005\bÏ\u0001\u0010F\"\u0005\bÐ\u0001\u0010!R%\u0010¸\u0001\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00078\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b%\u0010<\"\u0004\b%\u0010\u0017R\u0017\u0010\u0014\u001a\u00020H8E@DX\u0084\f¢\u0006\u0007\u001a\u0005\b±\u0001\u0010LR\u0019\u00106\u001a\u0005\u0018\u00010Å\u00018CX\u0082\u0004¢\u0006\b\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010Ô\u0001R\u0018\u0010×\u0001\u001a\u00030Õ\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b·\u0001\u0010Ö\u0001"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/LineChartView;", "Landroid/view/View;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "", "IsEnabledMessage", "(Landroid/content/res/TypedArray;)V", "ICustomTabsService_Parcel", "()V", "ICustomTabsServiceStub", "IEngagementSignalsCallbackDefault", "IEngagementSignalsCallback", "IPostMessageServiceDefault", "ColorUtils", "(I)V", "onSizeChanged", "(IIII)V", "IPostMessageService", "Landroid/graphics/Path;", "animationPath", "setAnimationPath", "(Landroid/graphics/Path;)V", "", "FlutterError", "(F)V", "ToggleMessageCompanion", "height", "setHeight", "IsEnabledMessageCompanion", "(F)F", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "amount", "setClipAmountValue", "", "ICustomTabsCallbackStub", "()Ljava/util/List;", "ICustomTabsServiceDefault", "ColorUtilsCompanion", "IEngagementSignalsCallbackStubProxy", "(Ljava/util/List;F)I", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "value", "lineColor", "I", "getLineColor", "()I", "setLineColor", "circleColor", "getCircleColor", "setCircleColor", "circleSize", CoreConstants.Wrapper.Type.FLUTTER, "getCircleSize", "()F", "setCircleSize", "", "circleEnabled", "Z", "getCircleEnabled", "()Z", "setCircleEnabled", "(Z)V", "lineWidth", "getLineWidth", "setLineWidth", "baseLineColor", "getBaseLineColor", "setBaseLineColor", "baseLineUnderColor", "getBaseLineUnderColor", "setBaseLineUnderColor", "scrubLineColor", "getScrubLineColor", "setScrubLineColor", "underLineColor", "getUnderLineColor", "setUnderLineColor", "fillColor", "getFillColor", "setFillColor", "scrubLineWidth", "getScrubLineWidth", "setScrubLineWidth", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "adapter", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "getAdapter", "()Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "setAdapter", "(Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;)V", "scrubLinePosition", "Ljava/lang/Integer;", "getScrubLinePosition", "()Ljava/lang/Integer;", "setScrubLinePosition", "(Ljava/lang/Integer;)V", "isScrubEnabled", "setScrubEnabled", "ICustomTabsCallbackStubProxy", "()Landroid/graphics/Path;", "animateChanges", "getAnimateChanges", "setAnimateChanges", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimator;", "chartAnimator", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimator;", "getChartAnimator", "()Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimator;", "setChartAnimator", "(Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimator;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "scrubListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "getScrubListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "setScrubListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;", "scrubIndexListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;", "getScrubIndexListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;", "setScrubIndexListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "scrubEndListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "getScrubEndListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "setScrubEndListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "scrubStartListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "getScrubStartListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "setScrubStartListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;)V", "clipOnScrub", "getClipOnScrub", "setClipOnScrub", "", "yPoints", "Ljava/util/List;", "getYPoints", "setYPoints", "(Ljava/util/List;)V", "xPoints", "getXPoints", "setXPoints", "Landroid/graphics/Paint;", "Messages_gKt", "Landroid/graphics/Paint;", "WakelockPlusApiCompanion", "()Landroid/graphics/Paint;", "ICustomTabsCallback_Parcel", "_CREATION", "(Landroid/graphics/Paint;)V", "_BOUNDARY", "WakelockPlusApi", "ICustomTabsService", "ICustomTabsCallbackDefault", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessage", "ArtificialStackFrames", "()Ljava/lang/Float;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsServiceStubProxy", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "Landroid/graphics/Path;", "CoroutineDebuggingKt", "ICustomTabsCallback", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "()Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "(Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;)V", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubLineChangeListener;", "scrubLineChangeListener", "Lbr/com/xp/xpcharts/chart/scrub/ScrubLineChangeListener;", "getScrubLineChangeListener", "()Lbr/com/xp/xpcharts/chart/scrub/ScrubLineChangeListener;", "setScrubLineChangeListener", "(Lbr/com/xp/xpcharts/chart/scrub/ScrubLineChangeListener;)V", "scrubX", "getScrubX", "setScrubX", "IEngagementSignalsCallbackStub", "()Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "Lbr/com/xp/xpcharts/chart/line/LineChartView$dataSetObserver$1;", "Lbr/com/xp/xpcharts/chart/line/LineChartView$dataSetObserver$1;", "IEngagementSignalsCallback_Parcel", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LineChartView extends View implements ScrubGestureDetector.ScrubListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IEngagementSignalsCallback = 1;
    private static int IEngagementSignalsCallbackDefault = 0;
    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IPostMessageService;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Path _CREATION;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Paint Messages_gKt;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private ScaleHelper ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private Integer ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Path CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Path _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private Paint WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private Paint ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private RectF ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private Paint ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private Paint ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private final Path WakelockPlusApiCodec;
    protected Paint IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Paint FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Path ICustomTabsCallback;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final RectF ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private RectF ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private float ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final LineChartView$dataSetObserver$1 IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private boolean IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private ScrubGestureDetector IEngagementSignalsCallbackStub;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private Animator ICustomTabsServiceStub;
    private ChartAdapter adapter;
    private boolean animateChanges;
    private int baseLineColor;
    private int baseLineUnderColor;
    private LineChartAnimator chartAnimator;
    private int circleColor;
    private boolean circleEnabled;
    private float circleSize;
    private boolean clipOnScrub;
    private int fillColor;
    private boolean isScrubEnabled;
    private int lineColor;
    private float lineWidth;
    private OnScrubEndListener scrubEndListener;
    private OnScrubIndexChangeListener scrubIndexListener;
    private ScrubLineChangeListener scrubLineChangeListener;
    private int scrubLineColor;
    private Integer scrubLinePosition;
    private float scrubLineWidth;
    private OnScrubListener scrubListener;
    private OnScrubStartListener scrubStartListener;
    private float scrubX;
    private int underLineColor;
    private List<Float> xPoints;
    private List<Float> yPoints;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i2 | i4));
        int i11 = ~(i7 | i9);
        int i12 = (~i4) | i9;
        int i13 = i11 | (~i12);
        int i14 = ~(i12 | i2);
        int i15 = i2 + i6 + i + ((-1261570137) * i5) + (2040842291 * i3);
        int i16 = i15 * i15;
        int i17 = ((i2 * (-750812765)) - 1471086592) + ((-750812765) * i6) + (1493335646 * i10) + ((-1308296004) * i13) + ((-1493335646) * i14) + (742522880 * i) + ((-1928462336) * i5) + (1629880320 * i3) + (2096168960 * i16);
        int i18 = ((i2 * 1408203179) - 1033136887) + (i6 * 1408203179) + (i10 * (-338)) + (i13 * (-676)) + (i14 * 338) + (i * 1408202841) + (i5 * (-1046847217)) + (i3 * (-121732677)) + (i16 * 1741225984);
        switch (i17 + (i18 * i18 * 838795264)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                LineChartView lineChartView = (LineChartView) objArr[0];
                int i19 = 2 % 2;
                Path path = new Path(lineChartView.WakelockPlusApiCodec);
                int i20 = IPostMessageService + 61;
                IEngagementSignalsCallbackStubProxy = i20 % 128;
                int i21 = i20 % 2;
                return path;
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                LineChartView lineChartView2 = (LineChartView) objArr[0];
                int i22 = 2 % 2;
                lineChartView2.IsEnabledMessageCompanion.setStyle(Paint.Style.STROKE);
                lineChartView2.IsEnabledMessageCompanion.setColor(lineChartView2.lineColor);
                lineChartView2.IsEnabledMessageCompanion.setStrokeWidth(lineChartView2.lineWidth);
                lineChartView2.IsEnabledMessageCompanion.setStrokeMiter(2.0f);
                lineChartView2.IsEnabledMessageCompanion.setStrokeCap(Paint.Cap.SQUARE);
                lineChartView2.IsEnabledMessageCompanion(new Paint(lineChartView2.IsEnabledMessageCompanion));
                lineChartView2.ColorUtilsCompanion.setStrokeWidth(2.0f);
                lineChartView2.ColorUtilsCompanion.setColor(lineChartView2.underLineColor);
                lineChartView2.IsEnabledMessageCompanion.setPathEffect(new CornerPathEffect(0.0f));
                lineChartView2.ColorUtilsCompanion.setPathEffect(new CornerPathEffect(0.0f));
                lineChartView2.WakelockPlusApi.setColor(lineChartView2.fillColor);
                lineChartView2.WakelockPlusApi.setStyle(Paint.Style.FILL);
                lineChartView2.Messages_gKt.setStyle(Paint.Style.STROKE);
                lineChartView2.Messages_gKt.setColor(lineChartView2.baseLineColor);
                lineChartView2.Messages_gKt.setStrokeWidth(lineChartView2.ToggleMessage);
                lineChartView2.Messages_gKt.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
                lineChartView2.ICustomTabsService_Parcel.setStyle(Paint.Style.STROKE);
                lineChartView2.ICustomTabsService_Parcel.setColor(lineChartView2.baseLineUnderColor);
                lineChartView2.ICustomTabsService_Parcel.setStrokeWidth(lineChartView2.ToggleMessage);
                lineChartView2.ICustomTabsService_Parcel.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
                lineChartView2.ToggleMessageCompanion.setStyle(Paint.Style.STROKE);
                lineChartView2.ToggleMessageCompanion.setStrokeWidth(lineChartView2.scrubLineWidth);
                lineChartView2.ToggleMessageCompanion.setColor(lineChartView2.scrubLineColor);
                lineChartView2.ToggleMessageCompanion.setStrokeCap(Paint.Cap.ROUND);
                lineChartView2.FlutterError.setColor(lineChartView2.circleColor);
                lineChartView2.IsEnabledMessage.setColor(lineChartView2.underLineColor);
                int i23 = IPostMessageService + 113;
                IEngagementSignalsCallbackStubProxy = i23 % 128;
                int i24 = i23 % 2;
                return null;
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public static final /* synthetic */ void access$populatePath(LineChartView lineChartView) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 55;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        lineChartView.IPostMessageService();
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        int i5 = IPostMessageService + 49;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LineChartView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IEngagementSignalsCallbackStubProxy + 115;
            IPostMessageService = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.IsEnabledMessage;
            int i7 = IEngagementSignalsCallbackStubProxy + 125;
            IPostMessageService = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v23, types: [br.com.xp.xpcharts.chart.line.LineChartView$dataSetObserver$1] */
    public LineChartView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.FlutterError = new Paint(1);
        this.IsEnabledMessage = new Paint(1);
        this.IsEnabledMessageCompanion = new Paint(1);
        this.ColorUtilsCompanion = new Paint(1);
        this.WakelockPlusApi = new Paint(0);
        this.Messages_gKt = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.WakelockPlusApiCodec = new Path();
        this.CoroutineDebuggingKt = new Path();
        this._CREATION = new Path();
        this._BOUNDARY = new Path();
        this.ICustomTabsCallback = new Path();
        this.ICustomTabsCallback_Parcel = new RectF();
        this.ICustomTabsCallbackStub = 1.0f;
        this.ICustomTabsServiceDefault = new RectF();
        this.ICustomTabsCallbackStubProxy = new RectF();
        this.ICustomTabsService = -1;
        this.ICustomTabsService_Parcel = new Paint(1);
        this.IEngagementSignalsCallback_Parcel = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.line.LineChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 37;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                super.onChanged();
                LineChartView.access$populatePath(this.FlutterError);
                if (this.FlutterError.getChartAnimator() != null) {
                    int i6 = IsEnabledMessage + 67;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 == 0) {
                        this.FlutterError.ColorUtils();
                    } else {
                        this.FlutterError.ColorUtils();
                        throw null;
                    }
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 35;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                super.onInvalidated();
                this.FlutterError.ColorUtilsCompanion();
                int i6 = IsEnabledMessage + 41;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatSearchCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        IsEnabledMessage(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 764521225, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -764521219);
        IEngagementSignalsCallback();
        int iColorUtilsCompanion2 = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 1385338660, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion2, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1385338653);
    }

    public final void setLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 67;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.lineColor = i;
        this.IsEnabledMessageCompanion.setColor(i);
        invalidate();
        int i5 = IPostMessageService + 71;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCircleColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 83;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.circleColor = i;
        this.FlutterError.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStubProxy + 117;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCircleSize(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 3;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.circleSize = f;
        IPostMessageService();
        int i4 = IPostMessageService + 103;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setCircleEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 35;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            this.circleEnabled = z;
            IPostMessageService();
        } else {
            this.circleEnabled = z;
            IPostMessageService();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 125;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            this.lineWidth = f;
            this.IsEnabledMessageCompanion.setStrokeWidth(f);
            invalidate();
        } else {
            this.lineWidth = f;
            this.IsEnabledMessageCompanion.setStrokeWidth(f);
            invalidate();
            int i3 = 64 / 0;
        }
    }

    public final void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 15;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.baseLineColor = i;
        this.Messages_gKt.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStubProxy + 51;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBaseLineUnderColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 23;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.baseLineUnderColor = i;
        this.ICustomTabsService_Parcel.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStubProxy + 5;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setScrubLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 47;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.scrubLineColor = i;
        this.ToggleMessageCompanion.setColor(i);
        invalidate();
        int i5 = IPostMessageService + 59;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
    }

    public final void setUnderLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 81;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.underLineColor = i;
        this.ColorUtilsCompanion.setColor(i);
        this.IsEnabledMessage.setColor(this.underLineColor);
        invalidate();
        int i5 = IPostMessageService + 23;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setFillColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 49;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            this.fillColor = i;
            this.WakelockPlusApi.setColor(i);
            invalidate();
        } else {
            this.fillColor = i;
            this.WakelockPlusApi.setColor(i);
            invalidate();
            int i4 = 88 / 0;
        }
    }

    public final void setScrubLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 11;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.scrubLineWidth = f;
            this.ToggleMessageCompanion.setStrokeWidth(f);
            invalidate();
        } else {
            this.scrubLineWidth = f;
            this.ToggleMessageCompanion.setStrokeWidth(f);
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setAdapter(ChartAdapter chartAdapter) {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 47;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        ChartAdapter chartAdapter2 = this.adapter;
        if (chartAdapter2 != null) {
            int i5 = i2 + 119;
            IEngagementSignalsCallbackStubProxy = i5 % 128;
            int i6 = i5 % 2;
            chartAdapter2.IsEnabledMessageCompanion(this.IEngagementSignalsCallback_Parcel);
        }
        this.adapter = chartAdapter;
        if (chartAdapter != null) {
            int i7 = IPostMessageService + 115;
            IEngagementSignalsCallbackStubProxy = i7 % 128;
            if (i7 % 2 == 0) {
                chartAdapter.ColorUtils(this.IEngagementSignalsCallback_Parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            chartAdapter.ColorUtils(this.IEngagementSignalsCallback_Parcel);
        }
        IPostMessageService();
        if (this.chartAnimator != null) {
            int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 1480422862, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1480422862);
            int i8 = IPostMessageService + 57;
            IEngagementSignalsCallbackStubProxy = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    public final void setScrubLinePosition(Integer num) {
        int iIntValue;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 57;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        if (i2 % 2 != 0) {
            this.scrubLinePosition = num;
            int i4 = 60 / 0;
            if (num == null) {
                return;
            }
        } else {
            this.scrubLinePosition = num;
            if (num == null) {
                return;
            }
        }
        int i5 = i3 + 43;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            iIntValue = num.intValue();
            int i6 = 43 / 0;
            if (iIntValue < 0) {
                return;
            }
        } else {
            iIntValue = num.intValue();
            if (iIntValue < 0) {
                return;
            }
        }
        if (iIntValue < this.xPoints.size()) {
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, Float.valueOf(this.xPoints.get(iIntValue).floatValue())}, 423922700, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -423922695);
        }
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.IEngagementSignalsCallbackStub;
        Object obj = null;
        if (scrubGestureDetector != null) {
            int i2 = IPostMessageService + 91;
            IEngagementSignalsCallbackStubProxy = i2 % 128;
            if (i2 % 2 == 0) {
                scrubGestureDetector.IsEnabledMessage(z);
                obj.hashCode();
                throw null;
            }
            scrubGestureDetector.IsEnabledMessage(z);
        }
        this._BOUNDARY.reset();
        setClipAmountValue(1.0f);
        invalidate();
        int i3 = IPostMessageService + 47;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void setAnimateChanges(boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 89;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.animateChanges = z;
        IEngagementSignalsCallbackDefault();
        int i4 = IEngagementSignalsCallbackStubProxy + 107;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(Paint paint) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 7;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(paint, "");
            this.ColorUtilsCompanion = paint;
            invalidate();
            throw null;
        }
        Intrinsics.checkNotNullParameter(paint, "");
        this.ColorUtilsCompanion = paint;
        invalidate();
        int i3 = IEngagementSignalsCallbackStubProxy + 59;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
    }

    protected final void ColorUtilsCompanion(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 107;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCompanion = f;
        if (f == 0.0f) {
            int i5 = i3 + 75;
            IPostMessageService = i5 % 128;
            if (i5 % 2 != 0) {
                this.IsEnabledMessageCompanion.setPathEffect(null);
                this.WakelockPlusApi.setPathEffect(null);
                int i6 = 27 / 0;
            } else {
                this.IsEnabledMessageCompanion.setPathEffect(null);
                this.WakelockPlusApi.setPathEffect(null);
            }
        } else {
            this.IsEnabledMessageCompanion.setPathEffect(new CornerPathEffect(this.WakelockPlusApiCompanion));
            this.WakelockPlusApi.setPathEffect(new CornerPathEffect(this.WakelockPlusApiCompanion));
        }
        invalidate();
    }

    protected final void ColorUtils(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 107;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessage = f;
            this.Messages_gKt.setStrokeWidth(f);
            this.ICustomTabsService_Parcel.setStrokeWidth(this.ToggleMessage);
            invalidate();
            return;
        }
        this.ToggleMessage = f;
        this.Messages_gKt.setStrokeWidth(f);
        this.ICustomTabsService_Parcel.setStrokeWidth(this.ToggleMessage);
        invalidate();
        throw null;
    }

    protected final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 15;
        IPostMessageService = i3 % 128;
        if (i3 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            IPostMessageService();
            throw null;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
        IPostMessageService();
        int i4 = IEngagementSignalsCallbackStubProxy + 41;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    protected final Float WakelockPlusApiCompanionExternalSyntheticLambda1() {
        ScaleHelper scaleHelper;
        float f;
        int i = 2 % 2;
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i2 == 0) {
            return null;
        }
        int i3 = IPostMessageService;
        int i4 = i3 + 73;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        if (i2 == 1) {
            return Float.valueOf(this.ICustomTabsCallback_Parcel.top);
        }
        if (i2 == 2) {
            Float fValueOf = Float.valueOf(this.ICustomTabsCallback_Parcel.bottom + 10.0f);
            int i6 = IPostMessageService + 63;
            IEngagementSignalsCallbackStubProxy = i6 % 128;
            int i7 = i6 % 2;
            return fValueOf;
        }
        if (i2 != 3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "Unknown fill-type: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            throw new IllegalStateException(str);
        }
        int i8 = i3 + 63;
        IEngagementSignalsCallbackStubProxy = i8 % 128;
        if (i8 % 2 == 0) {
            scaleHelper = this.ICustomTabsCallbackDefault;
            Intrinsics.checkNotNull(scaleHelper);
            f = 1.0f;
        } else {
            scaleHelper = this.ICustomTabsCallbackDefault;
            Intrinsics.checkNotNull(scaleHelper);
            f = 0.0f;
        }
        return Float.valueOf(RangesKt.coerceAtMost(scaleHelper.FlutterError(f), this.ICustomTabsCallback_Parcel.bottom));
    }

    protected final boolean ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 85;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsService = ICustomTabsService();
        int i4 = IEngagementSignalsCallbackStubProxy + 121;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return zICustomTabsService;
    }

    protected final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 69;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanioncodec2 = z;
            invalidate();
        } else {
            this.WakelockPlusApiCompanioncodec2 = z;
            invalidate();
            int i3 = 26 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 93;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.ICustomTabsServiceStubProxy = i;
        invalidate();
        int i5 = IPostMessageService + 5;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private final Animator IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 51;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        LineChartAnimator lineChartAnimator = this.chartAnimator;
        if (lineChartAnimator == null) {
            return null;
        }
        Animator animatorIsEnabledMessage = lineChartAnimator.IsEnabledMessage(this);
        int i3 = IPostMessageService + 93;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return animatorIsEnabledMessage;
    }

    private final void IsEnabledMessage(TypedArray p0) {
        int i = 2;
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 87;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        setLineColor(p0.getColor(R.styleable.MediaControllerCompatTransportControlsBase, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setUnderLineColor(p0.getColor(R.styleable.MediaSessionCompat1, -7829368));
        setFillColor(p0.getColor(R.styleable.MediaControllerCompatTransportControls, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setLineWidth(p0.getDimension(R.styleable.MediaControllerCompatTransportControlsApi29, 0.0f));
        ColorUtilsCompanion(p0.getDimension(R.styleable.MediaControllerCompatPlaybackInfo, 0.0f));
        ColorUtils(p0.getBoolean(R.styleable.MediaControllerCompatTransportControlsApi21, false));
        setBaseLineColor(p0.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setBaseLineUnderColor(p0.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        ColorUtils(p0.getDimension(R.styleable.MediaControllerCompatCallbackStubCompat, 0.0f));
        setScrubEnabled(p0.getBoolean(R.styleable.MediaSessionCompat, true));
        setScrubLineColor(p0.getColor(R.styleable.MediaControllerCompatTransportControlsApi24, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setScrubLineWidth(p0.getDimension(R.styleable.MediaControllerCompatTransportControlsApi23, this.lineWidth));
        IsEnabledMessageCompanion(p0.getInt(R.styleable.MediaControllerCompatCallback, 0));
        setAnimateChanges(p0.getBoolean(R.styleable.MediaControllerCompat, false));
        setCircleColor(p0.getColor(R.styleable.MediaControllerCompatMediaControllerImpl, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion)));
        setCircleSize(p0.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 6.0f));
        setCircleEnabled(p0.getBoolean(R.styleable.MediaControllerCompatMediaControllerImplApi21, false));
        if (p0.getBoolean(R.styleable.MediaControllerCompatMediaControllerImplApi29, false)) {
            int i5 = IEngagementSignalsCallbackStubProxy + 11;
            IPostMessageService = i5 % 128;
            if (i5 % 2 != 0) {
                i = 4;
            }
        } else {
            i = 0;
        }
        FlutterError(p0.getInt(R.styleable.MediaControllerCompatMediaControllerImplBase, i));
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        if (lineChartView.isInEditMode()) {
            lineChartView.setAdapter(new ChartAdapter() { // from class: br.com.xp.xpcharts.chart.line.LineChartView$configureEditMode$1
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
                private final float[] ColorUtils = {68.0f, 22.0f, 31.0f, 57.0f, 35.0f, 79.0f, 86.0f, 47.0f, 34.0f, 55.0f, 80.0f, 72.0f, 99.0f, 66.0f, 47.0f, 42.0f, 56.0f, 64.0f, 66.0f, 80.0f, 97.0f, 10.0f, 43.0f, 12.0f, 25.0f, 71.0f, 47.0f, 73.0f, 49.0f, 36.0f};

                @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
                public final int IsEnabledMessageCompanion() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 27;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return this.ColorUtils.length;
                    }
                    int i4 = 53 / 0;
                    return this.ColorUtils.length;
                }

                @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
                public final float ColorUtilsCompanion(int p0) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion;
                    int i4 = i3 + 23;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    float f = this.ColorUtils[p0];
                    int i6 = i3 + 59;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return f;
                }
            });
            int i2 = IEngagementSignalsCallbackStubProxy + 79;
            IPostMessageService = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 91;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 7;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        if (this.animateChanges) {
            this.chartAnimator = new LineChartAnimatorImp();
        }
        int i4 = IPostMessageService + 33;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
    }

    private final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop());
        this.IEngagementSignalsCallbackStub = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(this.isScrubEnabled);
        setOnTouchListener(this.IEngagementSignalsCallbackStub);
        int i2 = IPostMessageService + 27;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 89;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            boolean z = lineChartView.WakelockPlusApiCompanioncodec2;
            obj.hashCode();
            throw null;
        }
        if (lineChartView.WakelockPlusApiCompanioncodec2) {
            lineChartView.ColorUtils(lineChartView.fillColor);
            return null;
        }
        int i4 = i3 + 105;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        lineChartView.WakelockPlusApi.setColor(lineChartView.fillColor);
        return null;
    }

    protected final void ColorUtils(int p0) {
        int i = 2 % 2;
        this.WakelockPlusApi.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.ICustomTabsCallback_Parcel.top, p0, 0, Shader.TileMode.MIRROR));
        int i2 = IPostMessageService + 19;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    public void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 11;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(p0, p1, p2, p3);
        IEngagementSignalsCallbackStubProxy();
        IPostMessageService();
        int i4 = IEngagementSignalsCallbackStubProxy + 35;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
    }

    private final void IPostMessageService() {
        int i = 2 % 2;
        if (this.adapter != null) {
            int i2 = IPostMessageService + 97;
            IEngagementSignalsCallbackStubProxy = i2 % 128;
            int i3 = i2 % 2;
            if (getWidth() != 0) {
                int i4 = IEngagementSignalsCallbackStubProxy + 47;
                IPostMessageService = i4 % 128;
                if (i4 % 2 != 0) {
                    getHeight();
                    throw null;
                }
                if (getHeight() != 0) {
                    ChartAdapter chartAdapter = this.adapter;
                    Intrinsics.checkNotNull(chartAdapter);
                    if (chartAdapter.IsEnabledMessageCompanion() < 2) {
                        int i5 = IEngagementSignalsCallbackStubProxy + 7;
                        IPostMessageService = i5 % 128;
                        int i6 = i5 % 2;
                        ColorUtilsCompanion();
                        int i7 = IPostMessageService + 19;
                        IEngagementSignalsCallbackStubProxy = i7 % 128;
                        if (i7 % 2 == 0) {
                            throw null;
                        }
                        return;
                    }
                    ChartAdapter chartAdapter2 = this.adapter;
                    Intrinsics.checkNotNull(chartAdapter2);
                    this.ICustomTabsCallbackDefault = new ScaleHelper(chartAdapter2, this.ICustomTabsCallback_Parcel, this.lineWidth, ICustomTabsServiceStubProxy());
                    this.xPoints.clear();
                    this.yPoints.clear();
                    this.WakelockPlusApiCodec.reset();
                    ColorUtilsCompanion(-1);
                    ChartAdapter chartAdapter3 = this.adapter;
                    Intrinsics.checkNotNull(chartAdapter3);
                    int iIsEnabledMessageCompanion = chartAdapter3.IsEnabledMessageCompanion();
                    for (int i8 = 0; i8 < iIsEnabledMessageCompanion; i8++) {
                        ChartAdapter chartAdapter4 = this.adapter;
                        Intrinsics.checkNotNull(chartAdapter4);
                        if (i8 < chartAdapter4.IsEnabledMessageCompanion()) {
                            ScaleHelper scaleHelper = this.ICustomTabsCallbackDefault;
                            Intrinsics.checkNotNull(scaleHelper);
                            Intrinsics.checkNotNull(this.adapter);
                            float fIsEnabledMessageCompanion = scaleHelper.IsEnabledMessageCompanion(ChartAdapter.IsEnabledMessageCompanion(i8));
                            ScaleHelper scaleHelper2 = this.ICustomTabsCallbackDefault;
                            Intrinsics.checkNotNull(scaleHelper2);
                            ChartAdapter chartAdapter5 = this.adapter;
                            Intrinsics.checkNotNull(chartAdapter5);
                            float fFlutterError = scaleHelper2.FlutterError(chartAdapter5.ColorUtilsCompanion(i8));
                            this.xPoints.add(Float.valueOf(fIsEnabledMessageCompanion));
                            this.yPoints.add(Float.valueOf(fFlutterError));
                            if (i8 == 0) {
                                this.WakelockPlusApiCodec.moveTo(fIsEnabledMessageCompanion, fFlutterError);
                            } else {
                                this.WakelockPlusApiCodec.lineTo(fIsEnabledMessageCompanion, fFlutterError);
                            }
                            this.ICustomTabsCallback.addCircle(fIsEnabledMessageCompanion, fFlutterError, this.circleSize, Path.Direction.CW);
                        }
                    }
                    Float fWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
                    if (fWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                        float fFloatValue = fWakelockPlusApiCompanionExternalSyntheticLambda1.floatValue();
                        ScaleHelper scaleHelper3 = this.ICustomTabsCallbackDefault;
                        Intrinsics.checkNotNull(scaleHelper3);
                        Intrinsics.checkNotNull(this.adapter);
                        this.WakelockPlusApiCodec.lineTo(scaleHelper3.IsEnabledMessageCompanion(r3.IsEnabledMessageCompanion() - 1), fFloatValue);
                        this.WakelockPlusApiCodec.lineTo(this.ICustomTabsCallback_Parcel.right + 100.0f, fFloatValue);
                    }
                    this._CREATION.reset();
                    ChartAdapter chartAdapter6 = this.adapter;
                    Intrinsics.checkNotNull(chartAdapter6);
                    if (chartAdapter6.IsEnabledMessage()) {
                        int i9 = IPostMessageService + 87;
                        IEngagementSignalsCallbackStubProxy = i9 % 128;
                        int i10 = i9 % 2;
                        ScaleHelper scaleHelper4 = this.ICustomTabsCallbackDefault;
                        Intrinsics.checkNotNull(scaleHelper4);
                        ChartAdapter chartAdapter7 = this.adapter;
                        Intrinsics.checkNotNull(chartAdapter7);
                        float fFlutterError2 = scaleHelper4.FlutterError(chartAdapter7.FlutterError());
                        this._CREATION.moveTo(0.0f, fFlutterError2);
                        this._CREATION.lineTo(getWidth(), fFlutterError2);
                    }
                    this.CoroutineDebuggingKt.reset();
                    this.CoroutineDebuggingKt.addPath(this.WakelockPlusApiCodec);
                    invalidate();
                }
            }
        }
    }

    public final void setAnimationPath(Path animationPath) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 15;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(animationPath, "");
            this.CoroutineDebuggingKt.reset();
            this.CoroutineDebuggingKt.addPath(animationPath);
            this.CoroutineDebuggingKt.rLineTo(0.0f, 1.0f);
        } else {
            Intrinsics.checkNotNullParameter(animationPath, "");
            this.CoroutineDebuggingKt.reset();
            this.CoroutineDebuggingKt.addPath(animationPath);
            this.CoroutineDebuggingKt.rLineTo(0.0f, 0.0f);
        }
        invalidate();
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = IPostMessageService + 39;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = lineChartView.IsEnabledMessageCompanion(fFloatValue);
        lineChartView.scrubX = fIsEnabledMessageCompanion;
        lineChartView._BOUNDARY.reset();
        lineChartView._BOUNDARY.moveTo(fIsEnabledMessageCompanion, lineChartView.getPaddingTop());
        lineChartView._BOUNDARY.lineTo(fIsEnabledMessageCompanion, lineChartView.getHeight() - lineChartView.getPaddingBottom());
        lineChartView.invalidate();
        int i4 = IPostMessageService + 125;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void ToggleMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 63;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
        this.scrubX = fIsEnabledMessageCompanion;
        this._BOUNDARY.reset();
        this._BOUNDARY.moveTo(fIsEnabledMessageCompanion, getPaddingTop());
        this._BOUNDARY.lineTo(fIsEnabledMessageCompanion, getHeight() - getPaddingBottom());
        int i4 = IEngagementSignalsCallbackStubProxy + 99;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
    }

    public final void setHeight(int height) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 95;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = height;
            setLayoutParams(layoutParams);
            invalidate();
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        layoutParams2.height = height;
        setLayoutParams(layoutParams2);
        invalidate();
        throw null;
    }

    private final float IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        float f = this.scrubLineWidth / 2.0f;
        float paddingStart = getPaddingStart() + f;
        if (p0 < paddingStart) {
            int i2 = IPostMessageService + 93;
            IEngagementSignalsCallbackStubProxy = i2 % 128;
            int i3 = i2 % 2;
            return paddingStart;
        }
        float width = (getWidth() - getPaddingEnd()) - f;
        if (p0 <= width) {
            return p0;
        }
        int i4 = IPostMessageService + 33;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return width;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 73;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        super.setPadding(left, top, right, bottom);
        IEngagementSignalsCallbackStubProxy();
        IPostMessageService();
        int i4 = IEngagementSignalsCallbackStubProxy + 109;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartView.onDraw(android.graphics.Canvas):void");
    }

    public final void setClipAmountValue(float amount) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 59;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallbackStub = RangesKt.coerceAtLeast(0.0f, RangesKt.coerceAtMost(1.0f, amount));
        this.ICustomTabsServiceDefault.right = this.ICustomTabsCallback_Parcel.right * this.ICustomTabsCallbackStub;
        RectF rectF = this.ICustomTabsCallbackStubProxy;
        rectF.left = rectF.right * this.ICustomTabsCallbackStub;
        invalidate();
        int i4 = IPostMessageService + 41;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public final List<Float> ICustomTabsCallbackStub() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(this.xPoints);
        int i2 = IPostMessageService + 17;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 69 / 0;
        }
        return arrayList;
    }

    public final List<Float> ICustomTabsServiceDefault() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(this.yPoints);
        int i2 = IPostMessageService + 15;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
        return arrayList;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 51;
        IPostMessageService = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Animator animator = lineChartView.ICustomTabsServiceStub;
            obj.hashCode();
            throw null;
        }
        Animator animator2 = lineChartView.ICustomTabsServiceStub;
        if (animator2 != null) {
            animator2.cancel();
            int i3 = IEngagementSignalsCallbackStubProxy + 115;
            IPostMessageService = i3 % 128;
            int i4 = i3 % 2;
        }
        Animator animatorIEngagementSignalsCallbackStub = lineChartView.IEngagementSignalsCallbackStub();
        lineChartView.ICustomTabsServiceStub = animatorIEngagementSignalsCallbackStub;
        if (animatorIEngagementSignalsCallbackStub != null) {
            animatorIEngagementSignalsCallbackStub.start();
        }
        return null;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 25;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallbackDefault = null;
        this.CoroutineDebuggingKt.reset();
        this.WakelockPlusApiCodec.reset();
        this._CREATION.reset();
        ColorUtilsCompanion(-1);
        invalidate();
        int i4 = IPostMessageService + 65;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 113;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallback_Parcel.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        this.ICustomTabsServiceDefault.set(this.ICustomTabsCallback_Parcel);
        this.ICustomTabsCallbackStubProxy.set(this.ICustomTabsCallback_Parcel);
        setClipAmountValue(this.ICustomTabsCallbackStub);
        int i4 = IPostMessageService + 99;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    protected static int FlutterError(List<Float> p0, float p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            int i2 = IEngagementSignalsCallbackStubProxy + 91;
            IPostMessageService = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 99 / 0;
            }
            return iBinarySearch;
        }
        int i4 = (-1) - iBinarySearch;
        if (i4 == 0) {
            return i4;
        }
        if (i4 == p0.size()) {
            return (-2) - iBinarySearch;
        }
        int i5 = (-2) - iBinarySearch;
        if (p0.get(i4).floatValue() - p1 <= p1 - p0.get(i5).floatValue()) {
            return i4;
        }
        int i6 = IEngagementSignalsCallbackStubProxy + 43;
        int i7 = i6 % 128;
        IPostMessageService = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 45;
        IEngagementSignalsCallbackStubProxy = i9 % 128;
        int i10 = i9 % 2;
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setIndexSelected(int r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.line.LineChartView.IPostMessageService
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.line.LineChartView.IEngagementSignalsCallbackStubProxy = r2
            int r1 = r1 % r0
            if (r12 < 0) goto L9a
            int r2 = r2 + 51
            int r1 = r2 % 128
            br.com.xp.xpcharts.chart.line.LineChartView.IPostMessageService = r1
            int r2 = r2 % r0
            java.util.List<java.lang.Float> r1 = r11.xPoints
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L23
            goto L9d
        L23:
            java.lang.Integer r1 = r11.ICustomTabsService
            r3 = 0
            if (r1 == 0) goto L43
            int r4 = br.com.xp.xpcharts.chart.line.LineChartView.IEngagementSignalsCallbackStubProxy
            int r4 = r4 + 51
            int r5 = r4 % 128
            br.com.xp.xpcharts.chart.line.LineChartView.IPostMessageService = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L3d
            int r1 = r1.intValue()
            r4 = 97
            int r4 = r4 / r3
            if (r12 == r1) goto L52
            goto L43
        L3d:
            int r1 = r1.intValue()
            if (r12 == r1) goto L52
        L43:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            r11.ICustomTabsService = r1
            int r1 = br.com.xp.xpcharts.chart.line.LineChartView.IPostMessageService
            int r1 = r1 + 121
            int r4 = r1 % 128
            br.com.xp.xpcharts.chart.line.LineChartView.IEngagementSignalsCallbackStubProxy = r4
            int r1 = r1 % r0
        L52:
            java.util.List<java.lang.Float> r1 = r11.xPoints
            java.lang.Object r1 = r1.get(r12)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object[] r5 = new java.lang.Object[r0]
            r5[r3] = r11
            r5[r2] = r1
            int r8 = br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion()
            int r4 = br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion()
            int r9 = br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion()
            int r7 = br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion()
            r6 = 423922700(0x19448c0c, float:1.0161245E-23)
            r10 = -423922695(0xffffffffe6bb73f9, float:-4.4261093E23)
            ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r11.clipOnScrub
            if (r0 == 0) goto L9d
            java.util.List<java.lang.Float> r0 = r11.xPoints
            java.lang.Object r12 = r0.get(r12)
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            android.graphics.RectF r0 = r11.ICustomTabsCallback_Parcel
            float r0 = r0.right
            float r12 = r12 / r0
            r11.setClipAmountValue(r12)
            return
        L9a:
            r11.FlutterError()
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartView.setIndexSelected(int):void");
    }

    private final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        if (p0 >= 0) {
            int i2 = IEngagementSignalsCallbackStubProxy + 75;
            IPostMessageService = i2 % 128;
            if (i2 % 2 == 0 ? !(!this.xPoints.isEmpty()) : !(!this.xPoints.isEmpty())) {
                this.ICustomTabsService = -1;
                this._BOUNDARY.reset();
                setClipAmountValue(1.0f);
                invalidate();
                return;
            }
            if (this.scrubIndexListener != null) {
                int i3 = IEngagementSignalsCallbackStubProxy + 23;
                IPostMessageService = i3 % 128;
                int i4 = i3 % 2;
                Integer num = this.ICustomTabsService;
                if (num == null || p0 != num.intValue()) {
                    Intrinsics.checkNotNull(this.scrubIndexListener);
                    this.ICustomTabsService = Integer.valueOf(p0);
                }
            }
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, Float.valueOf(this.xPoints.get(p0).floatValue())}, 423922700, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -423922695);
            if (this.scrubLineChangeListener != null) {
                int i5 = IPostMessageService + 103;
                IEngagementSignalsCallbackStubProxy = i5 % 128;
                int i6 = i5 % 2;
                getX();
            }
            if (this.clipOnScrub) {
                int i7 = IPostMessageService + 97;
                IEngagementSignalsCallbackStubProxy = i7 % 128;
                setClipAmountValue(i7 % 2 == 0 ? this.xPoints.get(p0).floatValue() * this.ICustomTabsCallback_Parcel.right : this.xPoints.get(p0).floatValue() / this.ICustomTabsCallback_Parcel.right);
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        Canvas canvas = (Canvas) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService + 111;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            boolean z = lineChartView.circleEnabled;
            throw null;
        }
        if (lineChartView.circleEnabled) {
            canvas.drawPath(lineChartView.ICustomTabsCallback, lineChartView.IsEnabledMessage);
        }
        int i3 = IPostMessageService + 53;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 77;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ChartAdapter chartAdapter = this.adapter;
        if (chartAdapter != null) {
            Intrinsics.checkNotNull(chartAdapter);
            if (chartAdapter.IsEnabledMessageCompanion() != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                ColorUtilsCompanion(FlutterError(this.xPoints, f));
                int i4 = IEngagementSignalsCallbackStubProxy + 77;
                IPostMessageService = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public void FlutterError() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 21;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsService = -1;
        this._BOUNDARY.reset();
        setClipAmountValue(1.0f);
        invalidate();
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 5;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 81;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/LineChartView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 13;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Path path = lineChartView._CREATION;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 21;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 74 / 0;
        }
        return path;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 59;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        lineChartView.ICustomTabsService = num;
        int i5 = i2 + 5;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private void IPostMessageServiceDefault() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 2128324480, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -2128324479);
    }

    public final void setYPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 1;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.yPoints = list;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setXPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 105;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.xPoints = list;
        int i4 = IPostMessageService + 55;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }

    public final void setScrubX(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 105;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        this.scrubX = f;
        int i5 = i3 + 99;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
    }

    public final void setScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 87;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.scrubStartListener = onScrubStartListener;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 69;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 109;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.scrubListener = onScrubListener;
        int i5 = i2 + 55;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setScrubLineChangeListener(ScrubLineChangeListener scrubLineChangeListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 75;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        this.scrubLineChangeListener = scrubLineChangeListener;
        int i5 = i3 + 15;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    protected final void FlutterError(float p0) {
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, Float.valueOf(p0)}, 423922700, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -423922695);
    }

    public final void setScrubIndexListener(OnScrubIndexChangeListener onScrubIndexChangeListener) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 75;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        this.scrubIndexListener = onScrubIndexChangeListener;
        int i5 = i3 + 85;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 33;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.scrubEndListener = onScrubEndListener;
        if (i4 == 0) {
            int i5 = 82 / 0;
        }
        int i6 = i2 + 53;
        IEngagementSignalsCallbackStubProxy = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    protected final void IsEnabledMessageCompanion(ScaleHelper scaleHelper) {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 79;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.ICustomTabsCallbackDefault = scaleHelper;
        int i5 = i2 + 73;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    protected final void ColorUtilsCompanion(Integer num) {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, num}, 2079623510, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -2079623508);
    }

    public final void setClipOnScrub(boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 81;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.clipOnScrub = z;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setChartAnimator(LineChartAnimator lineChartAnimator) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 93;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.chartAnimator = lineChartAnimator;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 31;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
    }

    public final boolean isScrubEnabled() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 39;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isScrubEnabled;
        int i4 = i3 + 95;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return z;
    }

    protected final boolean ICustomTabsService() {
        int i = 2 % 2;
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i2 == 1 || i2 == 2) {
            return true;
        }
        int i3 = IEngagementSignalsCallbackStubProxy + 109;
        int i4 = i3 % 128;
        IPostMessageService = i4;
        if (i3 % 2 != 0) {
            if (i2 == 4) {
                return true;
            }
        } else if (i2 == 3) {
            return true;
        }
        int i5 = i4 + 85;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final List<Float> getYPoints() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 89;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        List<Float> list = this.yPoints;
        int i5 = i3 + 107;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final List<Float> getXPoints() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 49;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        List<Float> list = this.xPoints;
        int i5 = i3 + 17;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final int getUnderLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 115;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.underLineColor;
        int i6 = i2 + 91;
        IPostMessageService = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Paint ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 69;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return paint;
    }

    public final Path ICustomTabsCallbackStubProxy() {
        return (Path) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, -752434579, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 752434583);
    }

    public final Paint _CREATION() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 15;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        Paint paint = this.IsEnabledMessageCompanion;
        int i5 = i3 + 43;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return paint;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Paint _BOUNDARY() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 33;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getScrubX() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 7;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scrubX;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OnScrubStartListener getScrubStartListener() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 99;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        OnScrubStartListener onScrubStartListener = this.scrubStartListener;
        int i5 = i3 + 5;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return onScrubStartListener;
    }

    protected final RectF CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 111;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        RectF rectF = this.ICustomTabsCallbackStubProxy;
        int i5 = i2 + 109;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return rectF;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OnScrubListener getScrubListener() {
        OnScrubListener onScrubListener;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 55;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        if (i2 % 2 != 0) {
            onScrubListener = this.scrubListener;
            int i4 = 30 / 0;
        } else {
            onScrubListener = this.scrubListener;
        }
        int i5 = i3 + 13;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return onScrubListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getScrubLineWidth() {
        float f;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 51;
        IPostMessageService = i3 % 128;
        if (i3 % 2 != 0) {
            f = this.scrubLineWidth;
            int i4 = 99 / 0;
        } else {
            f = this.scrubLineWidth;
        }
        int i5 = i2 + 87;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        throw null;
    }

    public final Integer getScrubLinePosition() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 117;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        Integer num = this.scrubLinePosition;
        int i5 = i3 + 79;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return num;
    }

    protected final Path ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 111;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this._BOUNDARY;
        }
        throw null;
    }

    protected final Paint ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 69;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        Paint paint = this.ToggleMessageCompanion;
        int i5 = i3 + 23;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return paint;
    }

    public final int getScrubLineColor() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 113;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.scrubLineColor;
        int i6 = i2 + 95;
        IEngagementSignalsCallbackStubProxy = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ScrubLineChangeListener getScrubLineChangeListener() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 77;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        ScrubLineChangeListener scrubLineChangeListener = this.scrubLineChangeListener;
        int i5 = i3 + 75;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return scrubLineChangeListener;
    }

    public final OnScrubIndexChangeListener getScrubIndexListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 117;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OnScrubIndexChangeListener onScrubIndexChangeListener = this.scrubIndexListener;
        int i4 = i3 + 89;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return onScrubIndexChangeListener;
    }

    public final OnScrubEndListener getScrubEndListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 41;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        OnScrubEndListener onScrubEndListener = this.scrubEndListener;
        int i5 = i2 + 97;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return onScrubEndListener;
    }

    protected final ScaleHelper WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 37;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        ScaleHelper scaleHelper = this.ICustomTabsCallbackDefault;
        int i5 = i2 + 25;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return scaleHelper;
        }
        throw null;
    }

    protected final Path WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 15;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Path path = this.CoroutineDebuggingKt;
        int i5 = i2 + 113;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return path;
    }

    public final float getLineWidth() {
        float f;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 35;
        IPostMessageService = i3 % 128;
        if (i3 % 2 != 0) {
            f = this.lineWidth;
            int i4 = 46 / 0;
        } else {
            f = this.lineWidth;
        }
        int i5 = i2 + 121;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getLineColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 37;
        int i4 = i3 % 128;
        IPostMessageService = i4;
        if (i3 % 2 != 0) {
            i = this.lineColor;
            int i5 = 37 / 0;
        } else {
            i = this.lineColor;
        }
        int i6 = i4 + 53;
        IEngagementSignalsCallbackStubProxy = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    protected final Integer ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 73;
        IPostMessageService = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.ICustomTabsService;
        int i4 = i2 + 75;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final int getFillColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 93;
        IPostMessageService = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.fillColor;
        int i5 = i2 + 85;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return i4;
    }

    protected final RectF WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 29;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        RectF rectF = this.ICustomTabsCallback_Parcel;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return rectF;
    }

    protected final RectF WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 27;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        RectF rectF = this.ICustomTabsServiceDefault;
        int i5 = i3 + 121;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return rectF;
    }

    public final boolean getClipOnScrub() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 1;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        boolean z = this.clipOnScrub;
        int i5 = i3 + 97;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    protected final float ToggleMessage() {
        float f;
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 85;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.ICustomTabsCallbackStub;
            int i4 = 16 / 0;
        } else {
            f = this.ICustomTabsCallbackStub;
        }
        int i5 = i2 + 83;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public final float getCircleSize() {
        float f;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 113;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        if (i2 % 2 != 0) {
            f = this.circleSize;
            int i4 = 21 / 0;
        } else {
            f = this.circleSize;
        }
        int i5 = i3 + 107;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return f;
    }

    protected final Paint WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 41;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final boolean getCircleEnabled() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 117;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.circleEnabled;
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        return z;
    }

    public final int getCircleColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStubProxy + 103;
        int i4 = i3 % 128;
        IPostMessageService = i4;
        if (i3 % 2 != 0) {
            i = this.circleColor;
            int i5 = 41 / 0;
        } else {
            i = this.circleColor;
        }
        int i6 = i4 + 11;
        IEngagementSignalsCallbackStubProxy = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LineChartAnimator getChartAnimator() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 65;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        LineChartAnimator lineChartAnimator = this.chartAnimator;
        int i5 = i3 + 101;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return lineChartAnimator;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final float ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 83;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        throw null;
    }

    public final int getBaseLineUnderColor() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 21;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.baseLineUnderColor;
        if (i3 == 0) {
            int i5 = 35 / 0;
        }
        return i4;
    }

    protected final Path Messages_gKt() {
        return (Path) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, -749832828, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 749832836);
    }

    protected final Paint IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 63;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = this.Messages_gKt;
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return paint;
    }

    public final int getBaseLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 35;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.baseLineColor;
        int i6 = i2 + 17;
        IPostMessageService = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean getAnimateChanges() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 31;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.animateChanges;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ChartAdapter getAdapter() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 125;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        ChartAdapter chartAdapter = this.adapter;
        int i5 = i2 + 75;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return chartAdapter;
    }

    public final void ColorUtils() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 1480422862, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1480422862);
    }

    private final void ColorUtils(Canvas p0) {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, p0}, -1128811861, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1128811864);
    }

    private final void ICustomTabsService_Parcel() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 764521225, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -764521219);
    }

    private final void ICustomTabsServiceStub() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 1385338660, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1385338653);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LineChartView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LineChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LineChartView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IEngagementSignalsCallback + 101;
        IEngagementSignalsCallbackDefault = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
