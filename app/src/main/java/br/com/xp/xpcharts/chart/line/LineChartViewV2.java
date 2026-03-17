package br.com.xp.xpcharts.chart.line;

import android.animation.Animator;
import android.animation.ObjectAnimator;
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
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import br.com.xp.xpcharts.chart.R;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorV2;
import br.com.xp.xpcharts.chart.line.animation.LineChartAnimatorV2Imp;
import br.com.xp.xpcharts.chart.scale.ScaleHelper;
import br.com.xp.xpcharts.chart.scrub.OnScrubEndListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubIndexChangeListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubListener;
import br.com.xp.xpcharts.chart.scrub.OnScrubStartListener;
import br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector;
import br.com.xp.xpcharts.chart.scrub.ScrubMarkerChangeListener;
import br.com.xp.xpcharts.chart.util.ColorUtilKt;
import br.com.xp.xpcharts.chart.util.ContextExtKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.facetec.sdk.fp;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000  \u00022\u00020\u00012\u00020\u0002:\u0004 \u0002¡\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0004¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u0012\u0010\u001bJ/\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\u001bJ\u0017\u0010\u0019\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020#H\u0004¢\u0006\u0004\b\u0019\u0010*J/\u0010/\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u001dJ\u0017\u00100\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0018H\u0014¢\u0006\u0004\b0\u0010\u001aJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u0012\u0010\u001aJ\u000f\u00101\u001a\u00020\fH\u0004¢\u0006\u0004\b1\u0010\u000eJ\u0015\u00103\u001a\u00020\f2\u0006\u00102\u001a\u00020#¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\b\u0012\u0004\u0012\u00020#05¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020#05¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\fH\u0004¢\u0006\u0004\b9\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0004¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010\u000eJ\u000f\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020#052\u0006\u0010\u0006\u001a\u00020#H\u0004¢\u0006\u0004\b\u0012\u0010<J\u0015\u0010>\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\u001bJ\u0017\u0010&\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010?\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010\u001aJ\u001f\u0010?\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020#H\u0016¢\u0006\u0004\b?\u00104J\u000f\u0010$\u001a\u00020\fH\u0004¢\u0006\u0004\b$\u0010\u000eJ\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0004¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010?\u001a\u00020\fH\u0016¢\u0006\u0004\b?\u0010\u000eR\u0014\u0010\u0012\u001a\u00020#8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR*\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010\u001bR*\u0010I\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010G\"\u0004\bK\u0010\u001bR*\u0010L\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010E\u001a\u0004\bM\u0010G\"\u0004\bN\u0010\u001bR$\u0010P\u001a\u0004\u0018\u00010O8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010W\u001a\u0004\u0018\u00010V8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R*\u0010^\u001a\u00020]2\u0006\u0010C\u001a\u00020]8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR*\u0010e\u001a\u00020d2\u0006\u0010C\u001a\u00020d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR*\u0010k\u001a\u00020d2\u0006\u0010C\u001a\u00020d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010f\u001a\u0004\bl\u0010h\"\u0004\bm\u0010jR*\u0010n\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010B\"\u0004\bq\u00104R*\u0010r\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010o\u001a\u0004\bs\u0010B\"\u0004\bt\u00104R.\u0010v\u001a\u0004\u0018\u00010u2\b\u0010C\u001a\u0004\u0018\u00010u8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R*\u0010|\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010o\u001a\u0004\b}\u0010B\"\u0004\b~\u00104R,\u0010\u007f\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010o\u001a\u0005\b\u0080\u0001\u0010B\"\u0005\b\u0081\u0001\u00104R.\u0010\u0082\u0001\u001a\u00020d2\u0006\u0010C\u001a\u00020d8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010f\u001a\u0005\b\u0083\u0001\u0010h\"\u0005\b\u0084\u0001\u0010jR.\u0010\u0085\u0001\u001a\u00020d2\u0006\u0010C\u001a\u00020d8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010f\u001a\u0005\b\u0086\u0001\u0010h\"\u0005\b\u0087\u0001\u0010jR.\u0010\u0088\u0001\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010o\u001a\u0005\b\u0089\u0001\u0010B\"\u0005\b\u008a\u0001\u00104R.\u0010\u008b\u0001\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010o\u001a\u0005\b\u008c\u0001\u0010B\"\u0005\b\u008d\u0001\u00104R.\u0010\u008e\u0001\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010E\u001a\u0005\b\u008f\u0001\u0010G\"\u0005\b\u0090\u0001\u0010\u001bR.\u0010\u0091\u0001\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010E\u001a\u0005\b\u0092\u0001\u0010G\"\u0005\b\u0093\u0001\u0010\u001bR.\u0010\u0094\u0001\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010E\u001a\u0005\b\u0095\u0001\u0010G\"\u0005\b\u0096\u0001\u0010\u001bR.\u0010\u0097\u0001\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010E\u001a\u0005\b\u0098\u0001\u0010G\"\u0005\b\u0099\u0001\u0010\u001bR.\u0010\u009a\u0001\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010E\u001a\u0005\b\u009b\u0001\u0010G\"\u0005\b\u009c\u0001\u0010\u001bR.\u0010\u009d\u0001\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010E\u001a\u0005\b\u009e\u0001\u0010G\"\u0005\b\u009f\u0001\u0010\u001bR.\u0010 \u0001\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010o\u001a\u0005\b¡\u0001\u0010B\"\u0005\b¢\u0001\u00104R.\u0010£\u0001\u001a\u00020#2\u0006\u0010C\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010o\u001a\u0005\b¤\u0001\u0010B\"\u0005\b¥\u0001\u00104R7\u0010§\u0001\u001a\u0005\u0018\u00010¦\u00012\t\u0010C\u001a\u0005\u0018\u00010¦\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R5\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010C\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R.\u0010³\u0001\u001a\u00020d2\u0006\u0010C\u001a\u00020d8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b³\u0001\u0010f\u001a\u0005\b³\u0001\u0010h\"\u0005\b´\u0001\u0010jR\u0013\u0010?\u001a\u00020\u001f8G¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001R.\u0010·\u0001\u001a\u00020d2\u0006\u0010C\u001a\u00020d8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b·\u0001\u0010f\u001a\u0005\b¸\u0001\u0010h\"\u0005\b¹\u0001\u0010jR,\u0010»\u0001\u001a\u0005\u0018\u00010º\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R,\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R,\u0010É\u0001\u001a\u0005\u0018\u00010È\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R,\u0010Ð\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R,\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R&\u0010Ý\u0001\u001a\u00020d8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\bÝ\u0001\u0010f\u001a\u0005\bÞ\u0001\u0010h\"\u0005\bß\u0001\u0010jR/\u0010á\u0001\u001a\t\u0012\u0004\u0012\u00020#0à\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\bá\u0001\u0010â\u0001\u001a\u0005\bã\u0001\u00107\"\u0006\bä\u0001\u0010å\u0001R/\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020#0à\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\bæ\u0001\u0010â\u0001\u001a\u0005\bç\u0001\u00107\"\u0006\bè\u0001\u0010å\u0001R!\u0010\u0019\u001a\u00030é\u00018\u0005@DX\u0085\f¢\u0006\u0010\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001R \u0010&\u001a\u00030é\u00018\u0005@DX\u0085\f¢\u0006\u000f\n\u0005\b\r\u0010ë\u0001\u001a\u0006\bî\u0001\u0010í\u0001R!\u0010$\u001a\u00030é\u00018\u0005@DX\u0085\f¢\u0006\u0010\n\u0006\bï\u0001\u0010ë\u0001\u001a\u0006\bï\u0001\u0010í\u0001R\u0018\u0010\u0010\u001a\u00030é\u00018\u0004@DX\u0085\f¢\u0006\u0007\n\u0005\b?\u0010ë\u0001R1\u00109\u001a\u00030é\u00012\u0007\u0010\u0004\u001a\u00030é\u00018\u0005@EX\u0085\u000e¢\u0006\u0017\n\u0006\bµ\u0001\u0010ë\u0001\u001a\u0006\bð\u0001\u0010í\u0001\"\u0005\b\u0012\u0010ñ\u0001R \u0010\r\u001a\u00030é\u00018\u0005@DX\u0085\f¢\u0006\u000f\n\u0005\b6\u0010ë\u0001\u001a\u0006\bò\u0001\u0010í\u0001R!\u0010ó\u0001\u001a\u00030é\u00018\u0005@DX\u0085\f¢\u0006\u000f\n\u0005\b\u0019\u0010ë\u0001\u001a\u0006\bó\u0001\u0010í\u0001R\"\u0010ê\u0001\u001a\u00030é\u00018\u0005@DX\u0085\f¢\u0006\u0010\n\u0006\bô\u0001\u0010ë\u0001\u001a\u0006\bõ\u0001\u0010í\u0001R\u0019\u0010î\u0001\u001a\u00030é\u00018\u0004@DX\u0085\f¢\u0006\u0007\n\u0005\b&\u0010ë\u0001R&\u0010ö\u0001\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020#8\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\bö\u0001\u0010o\"\u0004\b$\u00104R,\u0010ì\u0001\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020#8\u0005@EX\u0085\u000e¢\u0006\u0013\n\u0004\b9\u0010o\u001a\u0005\b÷\u0001\u0010B\"\u0004\b&\u00104R&\u0010÷\u0001\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00078\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\bî\u0001\u0010E\"\u0004\b\u0019\u0010\u001bR\u0018\u0010A\u001a\u0004\u0018\u00010#8EX\u0084\u0004¢\u0006\b\u001a\u0006\bø\u0001\u0010ù\u0001R\u0016\u0010ø\u0001\u001a\u00020d8EX\u0084\u0004¢\u0006\u0007\u001a\u0005\bú\u0001\u0010hR-\u0010û\u0001\u001a\u00020d2\u0006\u0010\u0004\u001a\u00020d8\u0005@EX\u0085\u000e¢\u0006\u0014\n\u0005\bû\u0001\u0010f\u001a\u0005\bü\u0001\u0010h\"\u0004\b$\u0010jR\u0016\u0010þ\u0001\u001a\u00020\u001f8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b8\u0010ý\u0001R\u001f\u0010\u0081\u0002\u001a\u00020\u001f8\u0005X\u0085\u0004¢\u0006\u0010\n\u0006\bÿ\u0001\u0010ý\u0001\u001a\u0006\b\u0080\u0002\u0010¶\u0001R\u001e\u0010ÿ\u0001\u001a\u00020\u001f8\u0005X\u0085\u0004¢\u0006\u000f\n\u0005\b$\u0010ý\u0001\u001a\u0006\bê\u0001\u0010¶\u0001R\u001f\u0010\u0080\u0002\u001a\u00020\u001f8\u0005X\u0085\u0004¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010ý\u0001\u001a\u0006\b\u0082\u0002\u0010¶\u0001R\u0017\u0010\u0083\u0002\u001a\u00020\u001f8\u0004X\u0085\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ý\u0001R\u0016\u0010\u0082\u0002\u001a\u00020\u001f8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010ý\u0001R\u0017\u0010õ\u0001\u001a\u00020\u001f8\u0004X\u0085\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ý\u0001R+\u0010ô\u0001\u001a\u0005\u0018\u00010\u0084\u00028\u0005@\u0005X\u0085\u000e¢\u0006\u0017\n\u0006\b\u0082\u0002\u0010\u0085\u0002\u001a\u0006\bô\u0001\u0010\u0086\u0002\"\u0005\b\u0019\u0010\u0087\u0002R\u001f\u00106\u001a\u00030\u0088\u00028\u0005X\u0085\u0004¢\u0006\u0010\n\u0006\b÷\u0001\u0010\u0089\u0002\u001a\u0006\bþ\u0001\u0010\u008a\u0002R\u001f\u0010ð\u0001\u001a\u00020#8\u0005@\u0004X\u0085\f¢\u0006\u000e\n\u0005\bó\u0001\u0010o\u001a\u0005\bö\u0001\u0010BR\"\u0010ï\u0001\u001a\u00030\u0088\u00028\u0005@\u0004X\u0085\f¢\u0006\u0010\n\u0006\bì\u0001\u0010\u0089\u0002\u001a\u0006\b\u0081\u0002\u0010\u008a\u0002R\"\u0010ò\u0001\u001a\u00030\u0088\u00028\u0005@\u0004X\u0085\f¢\u0006\u0010\n\u0006\bò\u0001\u0010\u0089\u0002\u001a\u0006\b\u0083\u0002\u0010\u008a\u0002R*\u0010µ\u0001\u001a\u0004\u0018\u00010\u00078\u0005@\u0005X\u0085\u000e¢\u0006\u0017\n\u0006\bø\u0001\u0010®\u0001\u001a\u0006\bÿ\u0001\u0010°\u0001\"\u0005\b&\u0010²\u0001R\u0017\u00101\u001a\u00020d8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bþ\u0001\u0010fR\u0019\u0010\u008b\u0002\u001a\u00030é\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b1\u0010ë\u0001R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u008d\u0002R,\u0010\u008f\u0002\u001a\u0005\u0018\u00010\u008e\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u008f\u0002\u0010\u0090\u0002\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002\"\u0006\b\u0093\u0002\u0010\u0094\u0002R&\u0010\u0095\u0002\u001a\u00020#8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0095\u0002\u0010o\u001a\u0005\b\u0096\u0002\u0010B\"\u0005\b\u0097\u0002\u00104R$\u00108\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00078\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0012\u0010E\"\u0004\b$\u0010\u001bR\u0018\u0010ú\u0001\u001a\u00020d8E@DX\u0084\f¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010hR\u0019\u0010\u0015\u001a\u0005\u0018\u00010\u008c\u00028CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001b\u0010\u0014\u001a\u0005\u0018\u00010\u009a\u00028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u009b\u0002R\u0016\u0010\u0098\u0002\u001a\u00020#8AX\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0002\u0010BR\u001e\u0010\u0017\u001a\u00030\u009d\u00028\u0015X\u0095\u0004¢\u0006\u000f\n\u0005\bA\u0010\u009e\u0002\u001a\u0006\bû\u0001\u0010\u009f\u0002"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/LineChartViewV2;", "Landroid/widget/FrameLayout;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "WakelockPlusApi", "()V", "ITrustedWebActivityServiceDefault", "ToggleMessage", "Landroid/content/res/TypedArray;", "ColorUtilsCompanion", "(Landroid/content/res/TypedArray;)V", "IPostMessageServiceStub", "ITrustedWebActivityCallback", "IPostMessageService_Parcel", "IPostMessageServiceStubProxy", "Landroid/graphics/Canvas;", "IsEnabledMessageCompanion", "(Landroid/graphics/Canvas;)V", "(I)V", "onSizeChanged", "(IIII)V", "ITrustedWebActivityService", "Landroid/graphics/Path;", "animationPath", "setAnimationPath", "(Landroid/graphics/Path;)V", "", "ColorUtils", "(FI)V", "FlutterError", "(FF)V", "height", "setHeight", "(F)F", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "onDraw", "IEngagementSignalsCallbackStubProxy", "amount", "setClipAmountValue", "(F)V", "", "ICustomTabsServiceStub", "()Ljava/util/List;", "IEngagementSignalsCallback_Parcel", "ToggleMessageCompanion", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityCallback_Parcel", "(Ljava/util/List;F)I", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "IsEnabledMessage", "(I)F", "ArtificialStackFrames", "()F", "value", "lineColor", "I", "getLineColor", "()I", "setLineColor", "circleColor", "getCircleColor", "setCircleColor", "scrubMarkerLineColor", "getScrubMarkerLineColor", "setScrubMarkerLineColor", "Landroid/widget/ImageView;", "scrubMarkerImageView", "Landroid/widget/ImageView;", "getScrubMarkerImageView", "()Landroid/widget/ImageView;", "setScrubMarkerImageView", "(Landroid/widget/ImageView;)V", "Landroid/animation/ObjectAnimator;", "scrubMarkerAnimation", "Landroid/animation/ObjectAnimator;", "getScrubMarkerAnimation", "()Landroid/animation/ObjectAnimator;", "setScrubMarkerAnimation", "(Landroid/animation/ObjectAnimator;)V", "Lbr/com/xp/xpcharts/chart/line/LineChartViewV2$ScrubMarkerGravity;", "scrubMarkerGravity", "Lbr/com/xp/xpcharts/chart/line/LineChartViewV2$ScrubMarkerGravity;", "getScrubMarkerGravity", "()Lbr/com/xp/xpcharts/chart/line/LineChartViewV2$ScrubMarkerGravity;", "setScrubMarkerGravity", "(Lbr/com/xp/xpcharts/chart/line/LineChartViewV2$ScrubMarkerGravity;)V", "", "scrubMarkerEnabled", "Z", "getScrubMarkerEnabled", "()Z", "setScrubMarkerEnabled", "(Z)V", "scrubMarkerLineEnabled", "getScrubMarkerLineEnabled", "setScrubMarkerLineEnabled", "scrubMarkerSize", CoreConstants.Wrapper.Type.FLUTTER, "getScrubMarkerSize", "setScrubMarkerSize", "scrubMarkerMargin", "getScrubMarkerMargin", "setScrubMarkerMargin", "Landroid/graphics/drawable/Drawable;", "scrubMarkerImage", "Landroid/graphics/drawable/Drawable;", "getScrubMarkerImage", "()Landroid/graphics/drawable/Drawable;", "setScrubMarkerImage", "(Landroid/graphics/drawable/Drawable;)V", "circleSize", "getCircleSize", "setCircleSize", "scrubCircleSize", "getScrubCircleSize", "setScrubCircleSize", "scrubCircleEnabled", "getScrubCircleEnabled", "setScrubCircleEnabled", "circleEnabled", "getCircleEnabled", "setCircleEnabled", "lineWidth", "getLineWidth", "setLineWidth", "underLineWidth", "getUnderLineWidth", "setUnderLineWidth", "baseLineColor", "getBaseLineColor", "setBaseLineColor", "baseLineUnderColor", "getBaseLineUnderColor", "setBaseLineUnderColor", "scrubLineColor", "getScrubLineColor", "setScrubLineColor", "scrubCircleColor", "getScrubCircleColor", "setScrubCircleColor", "underLineColor", "getUnderLineColor", "setUnderLineColor", "fillColor", "getFillColor", "setFillColor", "scrubLineWidth", "getScrubLineWidth", "setScrubLineWidth", "scrubMarkerLineWidth", "getScrubMarkerLineWidth", "setScrubMarkerLineWidth", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "adapter", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "getAdapter", "()Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "setAdapter", "(Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;)V", "scrubLinePosition", "Ljava/lang/Integer;", "getScrubLinePosition", "()Ljava/lang/Integer;", "setScrubLinePosition", "(Ljava/lang/Integer;)V", "isScrubEnabled", "setScrubEnabled", "IEngagementSignalsCallbackDefault", "()Landroid/graphics/Path;", "animateChanges", "getAnimateChanges", "setAnimateChanges", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorV2;", "chartAnimator", "Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorV2;", "getChartAnimator", "()Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorV2;", "setChartAnimator", "(Lbr/com/xp/xpcharts/chart/line/animation/LineChartAnimatorV2;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "scrubListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "getScrubListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;", "setScrubListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;", "scrubIndexListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;", "getScrubIndexListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;", "setScrubIndexListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubIndexChangeListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "scrubEndListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "getScrubEndListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;", "setScrubEndListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubEndListener;)V", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "scrubStartListener", "Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "getScrubStartListener", "()Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;", "setScrubStartListener", "(Lbr/com/xp/xpcharts/chart/scrub/OnScrubStartListener;)V", "clipOnScrub", "getClipOnScrub", "setClipOnScrub", "", "yPoints", "Ljava/util/List;", "getYPoints", "setYPoints", "(Ljava/util/List;)V", "xPoints", "getXPoints", "setXPoints", "Landroid/graphics/Paint;", "WakelockPlusApiCompanion", "Landroid/graphics/Paint;", "WakelockPlusApiCompanioncodec2", "()Landroid/graphics/Paint;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsService_Parcel", "ICustomTabsServiceStubProxy", "(Landroid/graphics/Paint;)V", "IEngagementSignalsCallback", "Messages_gKt", "ICustomTabsCallbackStub", "ICustomTabsService", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "ICustomTabsCallback", "()Ljava/lang/Float;", "IEngagementSignalsCallbackStub", "CoroutineDebuggingKt", "IPostMessageService", "Landroid/graphics/Path;", "_CREATION", "ICustomTabsCallbackDefault", "ICustomTabsCallback_Parcel", "_BOUNDARY", "ICustomTabsServiceDefault", "ICustomTabsCallbackStubProxy", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "()Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;", "(Lbr/com/xp/xpcharts/chart/scale/ScaleHelper;)V", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "IPostMessageServiceDefault", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubMarkerChangeListener;", "scrubMarkerChangeListener", "Lbr/com/xp/xpcharts/chart/scrub/ScrubMarkerChangeListener;", "getScrubMarkerChangeListener", "()Lbr/com/xp/xpcharts/chart/scrub/ScrubMarkerChangeListener;", "setScrubMarkerChangeListener", "(Lbr/com/xp/xpcharts/chart/scrub/ScrubMarkerChangeListener;)V", "scrubX", "getScrubX", "setScrubX", "ITrustedWebActivityCallbackDefault", "()Landroid/animation/Animator;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "ITrustedWebActivityCallbackStubProxy", "Landroid/database/DataSetObserver;", "Landroid/database/DataSetObserver;", "()Landroid/database/DataSetObserver;", "Companion", "ScrubMarkerGravity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LineChartViewV2 extends FrameLayout implements ScrubGestureDetector.ScrubListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IEngagementSignalsCallbackStub = 1;
    private static int IPostMessageService = 0;
    private static int IPostMessageServiceDefault = 0;
    private static int IPostMessageServiceStubProxy = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final DataSetObserver IPostMessageServiceStubProxy;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Path ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IEngagementSignalsCallback_Parcel;
    private boolean CoroutineDebuggingKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    protected Paint WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private Integer IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Path _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private Paint WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private ScrubGestureDetector IPostMessageServiceStub;
    private final Path ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final Path ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private ScaleHelper ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private Paint WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final Path ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private Paint ColorUtils;
    private RectF IEngagementSignalsCallback;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private Paint ToggleMessageCompanion;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private Paint IPostMessageServiceDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private final Path _CREATION;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    protected Paint ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Paint Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private float ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Path ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Paint FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final RectF ICustomTabsServiceStub;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private RectF ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private Animator IPostMessageService;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private boolean IEngagementSignalsCallbackStubProxy;
    private ChartAdapter adapter;
    private boolean animateChanges;
    private int baseLineColor;
    private int baseLineUnderColor;
    private LineChartAnimatorV2 chartAnimator;
    private int circleColor;
    private boolean circleEnabled;
    private float circleSize;
    private boolean clipOnScrub;
    private int fillColor;
    private boolean isScrubEnabled;
    private int lineColor;
    private float lineWidth;
    private int scrubCircleColor;
    private boolean scrubCircleEnabled;
    private float scrubCircleSize;
    private OnScrubEndListener scrubEndListener;
    private OnScrubIndexChangeListener scrubIndexListener;
    private int scrubLineColor;
    private Integer scrubLinePosition;
    private float scrubLineWidth;
    private OnScrubListener scrubListener;
    private ObjectAnimator scrubMarkerAnimation;
    private ScrubMarkerChangeListener scrubMarkerChangeListener;
    private boolean scrubMarkerEnabled;
    private ScrubMarkerGravity scrubMarkerGravity;
    private Drawable scrubMarkerImage;
    private ImageView scrubMarkerImageView;
    private int scrubMarkerLineColor;
    private boolean scrubMarkerLineEnabled;
    private float scrubMarkerLineWidth;
    private float scrubMarkerMargin;
    private float scrubMarkerSize;
    private OnScrubStartListener scrubStartListener;
    private float scrubX;
    private int underLineColor;
    private float underLineWidth;
    private List<Float> xPoints;
    private List<Float> yPoints;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~i2;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i4 | i2);
        int i12 = (~(i2 | i4)) | (~(i7 | i9)) | i8;
        int i13 = i4 + i + i5 + ((-1422066268) * i6) + ((-2108786386) * i3);
        int i14 = i13 * i13;
        int i15 = ((-1583913924) * i4) + 967573504 + (322476998 * i) + (i10 * 1194288187) + (1194288187 * i11) + ((-1194288187) * i12) + (1516765184 * i5) + ((-1298137088) * i6) + (1722810368 * i3) + (518782976 * i14);
        int i16 = (i4 * 793895740) + 1353643607 + (i * 793896262) + (i10 * (-261)) + (i11 * (-261)) + (i12 * 261) + (i5 * 793896001) + (i6 * 692483748) + (i3 * (-1016611666)) + (i14 * 166461440);
        switch (i15 + (i16 * i16 * 1997799424)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
                int i17 = 2 % 2;
                lineChartViewV2.ColorUtils.setStyle(Paint.Style.STROKE);
                lineChartViewV2.ColorUtils.setColor(lineChartViewV2.lineColor);
                lineChartViewV2.ColorUtils.setStrokeWidth(lineChartViewV2.lineWidth);
                lineChartViewV2.ColorUtils.setStrokeMiter(2.0f);
                lineChartViewV2.ColorUtils.setStrokeCap(Paint.Cap.SQUARE);
                lineChartViewV2.ColorUtils.setPathEffect(new CornerPathEffect(0.0f));
                lineChartViewV2.ColorUtilsCompanion(new Paint(lineChartViewV2.ColorUtils));
                lineChartViewV2.ToggleMessageCompanion.setStrokeWidth(lineChartViewV2.underLineWidth);
                lineChartViewV2.ToggleMessageCompanion.setColor(lineChartViewV2.underLineColor);
                lineChartViewV2.ToggleMessageCompanion.setPathEffect(new CornerPathEffect(0.0f));
                lineChartViewV2.WakelockPlusApi.setColor(lineChartViewV2.fillColor);
                lineChartViewV2.WakelockPlusApi.setStyle(Paint.Style.FILL);
                lineChartViewV2.Messages_gKt.setStyle(Paint.Style.STROKE);
                lineChartViewV2.Messages_gKt.setColor(lineChartViewV2.baseLineColor);
                lineChartViewV2.Messages_gKt.setStrokeWidth(lineChartViewV2.WakelockPlusApiCompanioncodec2);
                lineChartViewV2.Messages_gKt.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
                lineChartViewV2.IPostMessageServiceDefault.setStyle(Paint.Style.STROKE);
                lineChartViewV2.IPostMessageServiceDefault.setColor(lineChartViewV2.baseLineUnderColor);
                lineChartViewV2.IPostMessageServiceDefault.setStrokeWidth(lineChartViewV2.WakelockPlusApiCompanioncodec2);
                lineChartViewV2.IPostMessageServiceDefault.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
                lineChartViewV2.WakelockPlusApiCompanion.setStyle(Paint.Style.STROKE);
                lineChartViewV2.WakelockPlusApiCompanion.setStrokeWidth(lineChartViewV2.scrubLineWidth);
                lineChartViewV2.WakelockPlusApiCompanion.setColor(lineChartViewV2.scrubLineColor);
                lineChartViewV2.WakelockPlusApiCompanion.setStrokeCap(Paint.Cap.ROUND);
                Paint paint = lineChartViewV2.ToggleMessage;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(lineChartViewV2.scrubMarkerLineWidth);
                paint.setColor(lineChartViewV2.scrubMarkerLineColor);
                paint.setStrokeCap(Paint.Cap.ROUND);
                lineChartViewV2.WakelockPlusApiCompanionExternalSyntheticLambda0.setStyle(Paint.Style.FILL);
                lineChartViewV2.WakelockPlusApiCompanionExternalSyntheticLambda0.setColor(lineChartViewV2.scrubCircleColor);
                lineChartViewV2.WakelockPlusApiCompanionExternalSyntheticLambda0.setStrokeCap(Paint.Cap.ROUND);
                lineChartViewV2.IsEnabledMessageCompanion.setColor(lineChartViewV2.circleColor);
                lineChartViewV2.FlutterError.setColor(lineChartViewV2.underLineColor);
                lineChartViewV2.FlutterError.setStyle(Paint.Style.STROKE);
                int i18 = IPostMessageService + 105;
                IPostMessageServiceStubProxy = i18 % 128;
                int i19 = i18 % 2;
                return null;
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                LineChartViewV2 lineChartViewV22 = (LineChartViewV2) objArr[0];
                int i20 = 2 % 2;
                int i21 = IPostMessageServiceStubProxy;
                int i22 = i21 + 7;
                IPostMessageService = i22 % 128;
                int i23 = i22 % 2;
                float f = lineChartViewV22.ICustomTabsServiceStubProxy;
                int i24 = i21 + 45;
                IPostMessageService = i24 % 128;
                int i25 = i24 % 2;
                return Float.valueOf(f);
            case 10:
                return ToggleMessageCompanion(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LineChartViewV2(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = IPostMessageServiceStubProxy + 53;
            IPostMessageService = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.CoroutineDebuggingKt : i;
        if ((i3 & 8) != 0) {
            int i6 = IPostMessageService + 27;
            IPostMessageServiceStubProxy = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = R.style.ColorUtilsCompanion;
                obj.hashCode();
                throw null;
            }
            i2 = R.style.ColorUtilsCompanion;
            int i8 = IPostMessageService + 59;
            IPostMessageServiceStubProxy = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    public static final /* synthetic */ void access$handleChartAnimator(LineChartViewV2 lineChartViewV2) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 47;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        lineChartViewV2.ITrustedWebActivityServiceDefault();
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
    }

    public static final /* synthetic */ void access$populatePath(LineChartViewV2 lineChartViewV2) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 65;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        lineChartViewV2.ITrustedWebActivityService();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IPostMessageServiceStubProxy + 63;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineChartViewV2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.scrubMarkerGravity = ScrubMarkerGravity.ColorUtils;
        this.scrubMarkerSize = context.getResources().getDimension(R.dimen.ICustomTabsCallbackStub);
        this.scrubMarkerMargin = context.getResources().getDimension(R.dimen.ICustomTabsServiceDefault);
        this.circleSize = context.getResources().getDimension(R.dimen.ToggleMessageCompanion);
        this.scrubCircleSize = context.getResources().getDimension(R.dimen.ICustomTabsCallback);
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.IsEnabledMessageCompanion = new Paint(1);
        this.FlutterError = new Paint(1);
        this.ColorUtils = new Paint(1);
        this.ToggleMessage = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.WakelockPlusApi = new Paint(0);
        this.Messages_gKt = new Paint(1);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Paint(1);
        this._CREATION = new Path();
        this._BOUNDARY = new Path();
        this.ICustomTabsCallbackDefault = new Path();
        this.ICustomTabsCallback_Parcel = new Path();
        this.ICustomTabsCallbackStubProxy = new Path();
        this.ICustomTabsServiceDefault = new Path();
        this.ICustomTabsService = new Path();
        this.ICustomTabsServiceStub = new RectF();
        this.ICustomTabsServiceStubProxy = 1.0f;
        this.ICustomTabsService_Parcel = new RectF();
        this.IEngagementSignalsCallback = new RectF();
        this.IEngagementSignalsCallbackDefault = -1;
        this.IPostMessageServiceDefault = new Paint(1);
        this.IPostMessageServiceStubProxy = new DataSetObserver() { // from class: br.com.xp.xpcharts.chart.line.LineChartViewV2$dataSetObserver$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 109;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    super.onChanged();
                    LineChartViewV2.access$populatePath(this.IsEnabledMessageCompanion);
                    LineChartViewV2.access$handleChartAnimator(this.IsEnabledMessageCompanion);
                } else {
                    super.onChanged();
                    LineChartViewV2.access$populatePath(this.IsEnabledMessageCompanion);
                    LineChartViewV2.access$handleChartAnimator(this.IsEnabledMessageCompanion);
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 45;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                super.onInvalidated();
                this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                int i6 = FlutterError + 15;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 60 / 0;
                }
            }
        };
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatSearchResultReceiver, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        ColorUtilsCompanion(typedArrayObtainStyledAttributes);
        IsEnabledMessageCompanion(1918693436, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1918693433, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        IPostMessageServiceStubProxy();
        ITrustedWebActivityCallback();
        ToggleMessage();
    }

    public final float ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 125;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return Math.max(this.circleSize, this.scrubCircleSize);
        }
        Math.max(this.circleSize, this.scrubCircleSize);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 21;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.lineColor = i;
        this.ColorUtils.setColor(i);
        invalidate();
        int i5 = IPostMessageService + 123;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCircleColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 97;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            this.circleColor = i;
            this.IsEnabledMessageCompanion.setColor(i);
            invalidate();
        } else {
            this.circleColor = i;
            this.IsEnabledMessageCompanion.setColor(i);
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setScrubMarkerLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 31;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            this.scrubMarkerLineColor = i;
            this.ToggleMessage.setColor(i);
            invalidate();
            int i4 = 23 / 0;
        } else {
            this.scrubMarkerLineColor = i;
            this.ToggleMessage.setColor(i);
            invalidate();
        }
        int i5 = IPostMessageServiceStubProxy + 3;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubMarkerGravity(ScrubMarkerGravity scrubMarkerGravity) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 103;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scrubMarkerGravity, "");
            this.scrubMarkerGravity = scrubMarkerGravity;
            invalidate();
        } else {
            Intrinsics.checkNotNullParameter(scrubMarkerGravity, "");
            this.scrubMarkerGravity = scrubMarkerGravity;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setScrubMarkerEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 95;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.scrubMarkerEnabled = z;
        invalidate();
        int i4 = IPostMessageService + 27;
        IPostMessageServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setScrubMarkerLineEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 97;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.scrubMarkerLineEnabled = z;
        invalidate();
        int i4 = IPostMessageServiceStubProxy + 35;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
    }

    public final void setScrubMarkerSize(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 105;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            this.scrubMarkerSize = f;
            invalidate();
        } else {
            this.scrubMarkerSize = f;
            invalidate();
            int i3 = 98 / 0;
        }
    }

    public final void setScrubMarkerMargin(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 75;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            this.scrubMarkerMargin = f;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.scrubMarkerMargin = f;
        invalidate();
        int i3 = IPostMessageService + 25;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setScrubMarkerImage(Drawable drawable) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 29;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            this.scrubMarkerImage = drawable;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.scrubMarkerImage = drawable;
        invalidate();
        int i3 = IPostMessageService + 59;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 76 / 0;
        }
    }

    public final void setCircleSize(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 113;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.circleSize = f;
        ITrustedWebActivityService();
        int i4 = IPostMessageServiceStubProxy + 25;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setScrubCircleSize(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 91;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.scrubCircleSize = f;
            ITrustedWebActivityService();
        } else {
            this.scrubCircleSize = f;
            ITrustedWebActivityService();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setScrubCircleEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 37;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.scrubCircleEnabled = z;
        ITrustedWebActivityService();
        int i4 = IPostMessageServiceStubProxy + 35;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCircleEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 95;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.circleEnabled = z;
            ITrustedWebActivityService();
        } else {
            this.circleEnabled = z;
            ITrustedWebActivityService();
            int i3 = 86 / 0;
        }
    }

    public final void setLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 111;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            this.lineWidth = f;
            this.ColorUtils.setStrokeWidth(f);
            invalidate();
            int i3 = 65 / 0;
        } else {
            this.lineWidth = f;
            this.ColorUtils.setStrokeWidth(f);
            invalidate();
        }
        int i4 = IPostMessageServiceStubProxy + 69;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setUnderLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 19;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.underLineWidth = f;
            this.ToggleMessageCompanion.setStrokeWidth(f);
            invalidate();
        } else {
            this.underLineWidth = f;
            this.ToggleMessageCompanion.setStrokeWidth(f);
            invalidate();
            throw null;
        }
    }

    public final void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 39;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            this.baseLineColor = i;
            this.Messages_gKt.setColor(i);
            invalidate();
        } else {
            this.baseLineColor = i;
            this.Messages_gKt.setColor(i);
            invalidate();
            int i4 = 47 / 0;
        }
    }

    public final void setBaseLineUnderColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 83;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            this.baseLineUnderColor = i;
            this.IPostMessageServiceDefault.setColor(i);
            invalidate();
            throw null;
        }
        this.baseLineUnderColor = i;
        this.IPostMessageServiceDefault.setColor(i);
        invalidate();
        int i4 = IPostMessageService + 85;
        IPostMessageServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setScrubLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 119;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            this.scrubLineColor = i;
            this.WakelockPlusApiCompanion.setColor(i);
            invalidate();
        } else {
            this.scrubLineColor = i;
            this.WakelockPlusApiCompanion.setColor(i);
            invalidate();
            int i4 = 35 / 0;
        }
    }

    public final void setScrubCircleColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 27;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            this.scrubCircleColor = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setColor(i);
            invalidate();
            int i4 = 98 / 0;
        } else {
            this.scrubCircleColor = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setColor(i);
            invalidate();
        }
        int i5 = IPostMessageService + 113;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUnderLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageServiceStubProxy + 17;
        IPostMessageService = i3 % 128;
        if (i3 % 2 == 0) {
            this.underLineColor = i;
            this.ToggleMessageCompanion.setColor(i);
            this.FlutterError.setColor(this.underLineColor);
            invalidate();
            return;
        }
        this.underLineColor = i;
        this.ToggleMessageCompanion.setColor(i);
        this.FlutterError.setColor(this.underLineColor);
        invalidate();
        int i4 = 87 / 0;
    }

    public final void setFillColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 75;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            this.fillColor = i;
            this.WakelockPlusApi.setColor(i);
            invalidate();
        } else {
            this.fillColor = i;
            this.WakelockPlusApi.setColor(i);
            invalidate();
            int i4 = 81 / 0;
        }
    }

    public final void setScrubLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 33;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            this.scrubLineWidth = f;
            this.WakelockPlusApiCompanion.setStrokeWidth(f);
            invalidate();
        } else {
            this.scrubLineWidth = f;
            this.WakelockPlusApiCompanion.setStrokeWidth(f);
            invalidate();
            throw null;
        }
    }

    public final void setScrubMarkerLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 5;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.scrubMarkerLineWidth = f;
        this.ToggleMessage.setStrokeWidth(f);
        invalidate();
        int i4 = IPostMessageServiceStubProxy + 73;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAdapter(ChartAdapter chartAdapter) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 101;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ChartAdapter chartAdapter2 = this.adapter;
        if (chartAdapter2 != null) {
            chartAdapter2.IsEnabledMessageCompanion(CoroutineDebuggingKt());
        }
        this.adapter = chartAdapter;
        if (chartAdapter != null) {
            int i3 = IPostMessageService + 33;
            IPostMessageServiceStubProxy = i3 % 128;
            if (i3 % 2 == 0) {
                chartAdapter.ColorUtils(CoroutineDebuggingKt());
                int i4 = 31 / 0;
            } else {
                chartAdapter.ColorUtils(CoroutineDebuggingKt());
            }
        }
        WakelockPlusApi();
        int i5 = IPostMessageService + 41;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 39 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r1
      0x002c: PHI (r1v7 kotlin.ranges.IntRange) = (r1v6 kotlin.ranges.IntRange), (r1v13 kotlin.ranges.IntRange) binds: [B:8:0x002a, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setScrubLinePosition(java.lang.Integer r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1e
            r3.scrubLinePosition = r4
            java.util.List<java.lang.Float> r1 = r3.xPoints
            int r1 = r1.size()
            kotlin.ranges.IntRange r1 = kotlin.ranges.RangesKt.until(r2, r1)
            if (r4 == 0) goto L39
            goto L2c
        L1e:
            r3.scrubLinePosition = r4
            java.util.List<java.lang.Float> r1 = r3.xPoints
            int r1 = r1.size()
            kotlin.ranges.IntRange r1 = kotlin.ranges.RangesKt.until(r2, r1)
            if (r4 == 0) goto L39
        L2c:
            int r2 = r4.intValue()
            boolean r1 = r1.contains(r2)
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L39
            goto L43
        L39:
            int r4 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy
            int r4 = r4 + 59
            int r1 = r4 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService = r1
            int r4 = r4 % r0
            r4 = 0
        L43:
            if (r4 == 0) goto L5a
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.util.List<java.lang.Float> r0 = r3.xPoints
            java.lang.Object r0 = r0.get(r4)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r3.ColorUtils(r0, r4)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartViewV2.setScrubLinePosition(java.lang.Integer):void");
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.IPostMessageServiceStub;
        Object obj = null;
        if (scrubGestureDetector != null) {
            int i2 = IPostMessageService + 47;
            IPostMessageServiceStubProxy = i2 % 128;
            if (i2 % 2 == 0) {
                scrubGestureDetector.IsEnabledMessage(z);
                obj.hashCode();
                throw null;
            }
            scrubGestureDetector.IsEnabledMessage(z);
        }
        this.ICustomTabsCallback_Parcel.reset();
        this.ICustomTabsCallbackStubProxy.reset();
        setClipAmountValue(1.0f);
        invalidate();
        int i3 = IPostMessageServiceStubProxy + 87;
        IPostMessageService = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final Path IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        Path path = new Path(this._CREATION);
        int i2 = IPostMessageService + 71;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
        return path;
    }

    public final void setAnimateChanges(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 73;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.animateChanges = z;
        IPostMessageService_Parcel();
        int i4 = IPostMessageService + 59;
        IPostMessageServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(Paint paint) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 37;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(paint, "");
        this.ToggleMessageCompanion = paint;
        invalidate();
        int i4 = IPostMessageServiceStubProxy + 31;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void ColorUtils(float r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r3.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            r1 = 1073741824(0x40000000, float:2.0)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2a
            goto L1e
        L17:
            r3.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            r1 = 0
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2a
        L1e:
            android.graphics.Paint r4 = r3.ColorUtils
            r0 = 0
            r4.setPathEffect(r0)
            android.graphics.Paint r4 = r3.WakelockPlusApi
            r4.setPathEffect(r0)
            goto L4f
        L2a:
            android.graphics.Paint r4 = r3.ColorUtils
            android.graphics.CornerPathEffect r1 = new android.graphics.CornerPathEffect
            float r2 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1
            r1.<init>(r2)
            android.graphics.PathEffect r1 = (android.graphics.PathEffect) r1
            r4.setPathEffect(r1)
            android.graphics.Paint r4 = r3.WakelockPlusApi
            android.graphics.CornerPathEffect r1 = new android.graphics.CornerPathEffect
            float r2 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1
            r1.<init>(r2)
            android.graphics.PathEffect r1 = (android.graphics.PathEffect) r1
            r4.setPathEffect(r1)
            int r4 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService
            int r4 = r4 + 55
            int r1 = r4 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy = r1
            int r4 = r4 % r0
        L4f:
            r3.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartViewV2.ColorUtils(float):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 59;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            lineChartViewV2.WakelockPlusApiCompanioncodec2 = fFloatValue;
            lineChartViewV2.Messages_gKt.setStrokeWidth(fFloatValue);
            lineChartViewV2.IPostMessageServiceDefault.setStrokeWidth(lineChartViewV2.WakelockPlusApiCompanioncodec2);
            lineChartViewV2.invalidate();
            int i3 = 85 / 0;
        } else {
            lineChartViewV2.WakelockPlusApiCompanioncodec2 = fFloatValue;
            lineChartViewV2.Messages_gKt.setStrokeWidth(fFloatValue);
            lineChartViewV2.IPostMessageServiceDefault.setStrokeWidth(lineChartViewV2.WakelockPlusApiCompanioncodec2);
            lineChartViewV2.invalidate();
        }
        int i4 = IPostMessageService + 91;
        IPostMessageServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    protected final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageServiceStubProxy + 125;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCodec = i;
        ITrustedWebActivityService();
        int i5 = IPostMessageService + 33;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    protected final Float ICustomTabsCallback() {
        Float fValueOf;
        int i;
        int i2 = 2 % 2;
        int i3 = this.WakelockPlusApiCodec;
        if (i3 == 0) {
            return null;
        }
        if (i3 == 1) {
            return Float.valueOf(this.ICustomTabsServiceStub.top + ITrustedWebActivityCallbackStubProxy() + ArtificialStackFrames());
        }
        int i4 = IPostMessageService + 91;
        int i5 = i4 % 128;
        IPostMessageServiceStubProxy = i5;
        int i6 = i4 % 2;
        if (i3 != 2) {
            int i7 = i5 + 77;
            IPostMessageService = i7 % 128;
            int i8 = i7 % 2;
            if (i3 != 3) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "Unknown fill-type: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.WakelockPlusApiCodec)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "");
                throw new IllegalStateException(str);
            }
            ScaleHelper scaleHelper = this.ICustomTabsCallbackStub;
            Intrinsics.checkNotNull(scaleHelper);
            fValueOf = Float.valueOf(RangesKt.coerceAtMost(scaleHelper.FlutterError(0.0f), (this.ICustomTabsServiceStub.bottom - getPaddingBottom()) - ArtificialStackFrames()));
            i = IPostMessageServiceStubProxy + 113;
            IPostMessageService = i % 128;
        } else {
            fValueOf = Float.valueOf(this.ICustomTabsServiceStub.bottom + getPaddingBottom() + ArtificialStackFrames() + 10.0f);
            i = IPostMessageService + 103;
            IPostMessageServiceStubProxy = i % 128;
        }
        int i9 = i % 2;
        return fValueOf;
    }

    protected final boolean IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 95;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        boolean zIPostMessageServiceDefault = IPostMessageServiceDefault();
        int i4 = IPostMessageServiceStubProxy + 31;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return zIPostMessageServiceDefault;
    }

    protected final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 111;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.CoroutineDebuggingKt = z;
        invalidate();
        int i4 = IPostMessageService + 67;
        IPostMessageServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 103;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.IEngagementSignalsCallback_Parcel = i;
        invalidate();
        int i5 = IPostMessageServiceStubProxy + 63;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
    }

    private final Animator ITrustedWebActivityCallbackDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 23;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        int i4 = i2 % 2;
        LineChartAnimatorV2 lineChartAnimatorV2 = this.chartAnimator;
        if (lineChartAnimatorV2 == null) {
            return null;
        }
        int i5 = i3 + 83;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        Animator animatorIsEnabledMessage = lineChartAnimatorV2.IsEnabledMessage(this);
        int i7 = IPostMessageService + 117;
        IPostMessageServiceStubProxy = i7 % 128;
        int i8 = i7 % 2;
        return animatorIsEnabledMessage;
    }

    private float ITrustedWebActivityCallbackStubProxy() {
        float dimension;
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 27;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        if (this.scrubMarkerEnabled) {
            int i5 = i2 + 75;
            IPostMessageService = i5 % 128;
            if (i5 % 2 != 0) {
                getResources().getDimension(R.dimen.ArtificialStackFrames);
                throw null;
            }
            dimension = getResources().getDimension(R.dimen.ArtificialStackFrames);
        } else {
            dimension = 0.0f;
        }
        int i6 = IPostMessageServiceStubProxy + 15;
        IPostMessageService = i6 % 128;
        if (i6 % 2 == 0) {
            return dimension;
        }
        obj.hashCode();
        throw null;
    }

    protected void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 117;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            ITrustedWebActivityService();
            ITrustedWebActivityServiceDefault();
            int i3 = 70 / 0;
        } else {
            ITrustedWebActivityService();
            ITrustedWebActivityServiceDefault();
        }
        int i4 = IPostMessageService + 53;
        IPostMessageServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ITrustedWebActivityServiceDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 3;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        if (this.chartAnimator != null) {
            int i5 = i2 + 85;
            IPostMessageService = i5 % 128;
            int i6 = i5 % 2;
            ToggleMessageCompanion();
            if (i6 != 0) {
                throw null;
            }
        }
        int i7 = IPostMessageService + 105;
        IPostMessageServiceStubProxy = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    protected final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 59;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        if (!this.scrubMarkerEnabled) {
            return;
        }
        int i5 = i2 + 37;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        if (this.scrubMarkerImageView == null) {
            ImageView imageView = new ImageView(getContext());
            int i7 = (int) this.scrubMarkerSize;
            imageView.setLayoutParams(new FrameLayout.LayoutParams(i7, i7));
            imageView.setImageDrawable(this.scrubMarkerImage);
            addView(imageView);
            this.scrubMarkerImageView = imageView;
            this.scrubMarkerAnimation = ObjectAnimator.ofFloat(imageView, View.ALPHA.getName(), 1.0f, 0.0f);
        }
    }

    private final void ITrustedWebActivityCallback() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 123;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (isInEditMode()) {
            setAdapter(new ChartAdapter() { // from class: br.com.xp.xpcharts.chart.line.LineChartViewV2$configureEditMode$1
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
                private final float[] ColorUtilsCompanion = {68.0f, 22.0f, 31.0f, 57.0f, 35.0f, 79.0f, 86.0f, 47.0f, 34.0f, 55.0f, 80.0f, 72.0f, 99.0f, 66.0f, 47.0f, 42.0f, 56.0f, 64.0f, 66.0f, 80.0f, 97.0f, 10.0f, 43.0f, 12.0f, 25.0f, 71.0f, 47.0f, 73.0f, 49.0f, 36.0f};

                @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
                public final int IsEnabledMessageCompanion() {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 75;
                    int i6 = i5 % 128;
                    ColorUtilsCompanion = i6;
                    int i7 = i5 % 2;
                    int length = this.ColorUtilsCompanion.length;
                    int i8 = i6 + 15;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 == 0) {
                        return length;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
                public final float ColorUtilsCompanion(int p0) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 97;
                    int i6 = i5 % 128;
                    ColorUtils = i6;
                    int i7 = i5 % 2;
                    float f = this.ColorUtilsCompanion[p0];
                    int i8 = i6 + 89;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return f;
                }
            });
            int i4 = IPostMessageService + 49;
            IPostMessageServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void IPostMessageService_Parcel() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 7;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (this.animateChanges) {
            this.chartAnimator = new LineChartAnimatorV2Imp();
            int i4 = IPostMessageServiceStubProxy + 41;
            IPostMessageService = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void IPostMessageServiceStubProxy() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop());
        this.IPostMessageServiceStub = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(this.isScrubEnabled);
        setOnTouchListener(this.IPostMessageServiceStub);
        int i2 = IPostMessageService + 21;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
    }

    protected void IsEnabledMessageCompanion(Canvas p0) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 89;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.CoroutineDebuggingKt) {
            ColorUtilsCompanion(this.fillColor);
        } else {
            int i4 = IPostMessageServiceStubProxy + 83;
            IPostMessageService = i4 % 128;
            if (i4 % 2 != 0) {
                this.WakelockPlusApi.setColor(this.fillColor);
                int i5 = 79 / 0;
            } else {
                this.WakelockPlusApi.setColor(this.fillColor);
            }
        }
        p0.drawPath(this._BOUNDARY, this.WakelockPlusApi);
    }

    protected final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        this.WakelockPlusApi.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), p0, 0, Shader.TileMode.MIRROR));
        int i2 = IPostMessageService + 3;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 11;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            ITrustedWebActivityCallbackStub();
            ITrustedWebActivityService();
        } else {
            super.onSizeChanged(p0, p1, p2, p3);
            ITrustedWebActivityCallbackStub();
            ITrustedWebActivityService();
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (r1.IsEnabledMessageCompanion() < 4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (r1.IsEnabledMessageCompanion() < 2) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        ColorUtilsCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        r1 = r9.adapter;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r9.ICustomTabsCallbackStub = new br.com.xp.xpcharts.chart.scale.ScaleHelper(r1, r9.ICustomTabsServiceStub, r9.lineWidth, IEngagementSignalsCallbackStub());
        r9.xPoints.clear();
        r9.yPoints.clear();
        r9._CREATION.reset();
        FlutterError(-1);
        r1 = r9.adapter;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r1 = r1.IsEnabledMessageCompanion();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        if (r3 >= r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0080, code lost:
    
        r4 = r9.ICustomTabsCallbackStub;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r9.adapter);
        r4 = r4.IsEnabledMessageCompanion(br.com.xp.xpcharts.chart.adapter.ChartAdapter.IsEnabledMessageCompanion(r3));
        r5 = IsEnabledMessage(r3);
        r9.xPoints.add(java.lang.Float.valueOf(r4));
        r9.yPoints.add(java.lang.Float.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a8, code lost:
    
        if (r3 != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00aa, code lost:
    
        r9._CREATION.moveTo(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b0, code lost:
    
        r9._CREATION.lineTo(r4, r5);
        r6 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy + 55;
        br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00be, code lost:
    
        r9.ICustomTabsServiceDefault.addCircle(r4, r5, r9.circleSize, android.graphics.Path.Direction.CW);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ca, code lost:
    
        r1 = ICustomTabsCallback();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ce, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d0, code lost:
    
        r1 = r1.floatValue();
        r3 = r9.ICustomTabsCallbackStub;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r3);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r9.adapter);
        r3 = r3.IsEnabledMessageCompanion(r4.IsEnabledMessageCompanion() - 1);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r9.adapter);
        r4 = IsEnabledMessage(r4.IsEnabledMessageCompanion() - 1);
        r9._CREATION.lineTo(r3, r4);
        r9._CREATION.lineTo((r9.ICustomTabsServiceStub.right + 100.0f) + ArtificialStackFrames(), r4);
        r9._CREATION.lineTo((r9.ICustomTabsServiceStub.right + 100.0f) + ArtificialStackFrames(), r1);
        r9._CREATION.lineTo(r9.ICustomTabsServiceStub.left, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0128, code lost:
    
        r9.ICustomTabsCallbackDefault.reset();
        r1 = r9.adapter;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0136, code lost:
    
        if (r1.IsEnabledMessage() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0138, code lost:
    
        r1 = r9.ICustomTabsCallbackStub;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r3 = r9.adapter;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r3);
        r1 = r1.FlutterError(r3.FlutterError());
        r9.ICustomTabsCallbackDefault.moveTo(0.0f, r1);
        r9.ICustomTabsCallbackDefault.lineTo(getWidth(), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x015a, code lost:
    
        r9._BOUNDARY.reset();
        r9._BOUNDARY.addPath(r9._CREATION);
        invalidate();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ITrustedWebActivityService() {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartViewV2.ITrustedWebActivityService():void");
    }

    public final void setAnimationPath(Path animationPath) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 85;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(animationPath, "");
            this._BOUNDARY.reset();
            this._BOUNDARY.addPath(animationPath);
            this._BOUNDARY.rLineTo(1.0f, 2.0f);
        } else {
            Intrinsics.checkNotNullParameter(animationPath, "");
            this._BOUNDARY.reset();
            this._BOUNDARY.addPath(animationPath);
            this._BOUNDARY.rLineTo(0.0f, 0.0f);
        }
        invalidate();
        int i3 = IPostMessageService + 105;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
    }

    protected void ColorUtils(float p0, int p1) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 35;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
        this.scrubX = fIsEnabledMessageCompanion;
        this.ICustomTabsCallback_Parcel.reset();
        this.ICustomTabsCallback_Parcel.moveTo(fIsEnabledMessageCompanion, getPaddingTop());
        this.ICustomTabsCallback_Parcel.lineTo(fIsEnabledMessageCompanion, getHeight() - getPaddingBottom());
        this.ICustomTabsCallbackStubProxy.reset();
        this.ICustomTabsCallbackStubProxy.addCircle(fIsEnabledMessageCompanion, IsEnabledMessage(p1), this.scrubCircleSize, Path.Direction.CW);
        invalidate();
        int i4 = IPostMessageServiceStubProxy + 5;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(float p0, float p1) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 55;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
        this.scrubX = fIsEnabledMessageCompanion;
        this.ICustomTabsCallback_Parcel.reset();
        this.ICustomTabsCallback_Parcel.moveTo(fIsEnabledMessageCompanion, getPaddingTop());
        this.ICustomTabsCallback_Parcel.lineTo(fIsEnabledMessageCompanion, getHeight() - getPaddingBottom());
        this.ICustomTabsCallbackStubProxy.reset();
        this.ICustomTabsCallbackStubProxy.addCircle(fIsEnabledMessageCompanion, p1, this.scrubCircleSize, Path.Direction.CW);
        int i4 = IPostMessageServiceStubProxy + 5;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHeight(int height) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 121;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = height;
        setLayoutParams(layoutParams);
        invalidate();
        int i4 = IPostMessageServiceStubProxy + 61;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    protected final float IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 79;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        float paddingStart = getPaddingStart() + (this.scrubLineWidth / 2.0f);
        if (p0 >= paddingStart) {
            float width = getWidth() - getPaddingEnd();
            return p0 > width ? width : p0;
        }
        int i4 = IPostMessageService + 61;
        IPostMessageServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return paddingStart;
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 53;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            super.setPadding(left, top, right, bottom);
            ITrustedWebActivityCallbackStub();
            ITrustedWebActivityService();
            int i3 = 8 / 0;
        } else {
            super.setPadding(left, top, right, bottom);
            ITrustedWebActivityCallbackStub();
            ITrustedWebActivityService();
        }
        int i4 = IPostMessageServiceStubProxy + 53;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartViewV2.onDraw(android.graphics.Canvas):void");
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        ImageView imageView;
        int width;
        LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
        Canvas canvas = (Canvas) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(canvas, "");
        lineChartViewV2.ICustomTabsService.reset();
        ScrubGestureDetector scrubGestureDetector = lineChartViewV2.IPostMessageServiceStub;
        if (scrubGestureDetector == null) {
            return null;
        }
        int i2 = IPostMessageService + 59;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (scrubGestureDetector.IsEnabledMessage() || !lineChartViewV2.scrubMarkerLineEnabled) {
            return null;
        }
        int i4 = IPostMessageService + 37;
        IPostMessageServiceStubProxy = i4 % 128;
        float x2 = (i4 % 2 != 0 ? (imageView = lineChartViewV2.scrubMarkerImageView) == null : (imageView = lineChartViewV2.scrubMarkerImageView) == null) ? 0.0f : imageView.getX();
        ImageView imageView2 = lineChartViewV2.scrubMarkerImageView;
        float y = imageView2 != null ? imageView2.getY() : 0.0f;
        ImageView imageView3 = lineChartViewV2.scrubMarkerImageView;
        if (imageView3 != null) {
            int i5 = IPostMessageService + 13;
            IPostMessageServiceStubProxy = i5 % 128;
            int i6 = i5 % 2;
            width = imageView3.getWidth();
        } else {
            width = 0;
        }
        float f = x2 + width;
        lineChartViewV2.ICustomTabsService.moveTo(f, y + ((lineChartViewV2.scrubMarkerImageView != null ? r6.getHeight() : 0) / 2));
        lineChartViewV2.ICustomTabsService.lineTo(f, lineChartViewV2.getHeight() - lineChartViewV2.getPaddingBottom());
        canvas.drawPath(lineChartViewV2.ICustomTabsService, lineChartViewV2.ToggleMessage);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[PHI: r2
      0x0020: PHI (r2v5 android.widget.ImageView) = (r2v4 android.widget.ImageView), (r2v6 android.widget.ImageView) binds: [B:8:0x001e, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r11) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartViewV2.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    public final void setClipAmountValue(float amount) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 101;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsServiceStubProxy = RangesKt.coerceAtLeast(0.0f, RangesKt.coerceAtMost(1.0f, amount));
        this.ICustomTabsService_Parcel.right = this.ICustomTabsServiceStub.right * this.ICustomTabsServiceStubProxy;
        this.ICustomTabsService_Parcel.top = 0.0f;
        this.ICustomTabsService_Parcel.left = 0.0f;
        this.ICustomTabsService_Parcel.bottom = getHeight();
        this.IEngagementSignalsCallback.right = this.ICustomTabsServiceStub.right;
        this.IEngagementSignalsCallback.top = 0.0f;
        this.IEngagementSignalsCallback.left = 0.0f;
        this.IEngagementSignalsCallback.bottom = getHeight();
        invalidate();
        int i4 = IPostMessageService + 105;
        IPostMessageServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
    }

    public final List<Float> ICustomTabsServiceStub() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(this.xPoints);
        int i2 = IPostMessageService + 95;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(((LineChartViewV2) objArr[0]).yPoints);
        int i2 = IPostMessageService + 19;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        Animator animator = this.IPostMessageService;
        if (animator != null) {
            int i2 = IPostMessageService + 15;
            IPostMessageServiceStubProxy = i2 % 128;
            if (i2 % 2 == 0) {
                animator.cancel();
                int i3 = 1 / 0;
            } else {
                animator.cancel();
            }
        }
        Animator animatorITrustedWebActivityCallbackDefault = ITrustedWebActivityCallbackDefault();
        this.IPostMessageService = animatorITrustedWebActivityCallbackDefault;
        if (animatorITrustedWebActivityCallbackDefault != null) {
            animatorITrustedWebActivityCallbackDefault.start();
            int i4 = IPostMessageServiceStubProxy + 83;
            IPostMessageService = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IPostMessageServiceStubProxy + 109;
        IPostMessageService = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 31;
        IPostMessageService = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ICustomTabsCallbackStub = null;
            this._BOUNDARY.reset();
            this._CREATION.reset();
            this.ICustomTabsCallbackDefault.reset();
            FlutterError(-1);
            invalidate();
            return;
        }
        this.ICustomTabsCallbackStub = null;
        this._BOUNDARY.reset();
        this._CREATION.reset();
        this.ICustomTabsCallbackDefault.reset();
        FlutterError(-1);
        invalidate();
        obj.hashCode();
        throw null;
    }

    private final void ITrustedWebActivityCallbackStub() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 13;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            ITrustedWebActivityCallback_Parcel();
            this.ICustomTabsService_Parcel.set(this.ICustomTabsServiceStub);
            this.IEngagementSignalsCallback.set(this.ICustomTabsServiceStub);
            setClipAmountValue(this.ICustomTabsServiceStubProxy);
            return;
        }
        ITrustedWebActivityCallback_Parcel();
        this.ICustomTabsService_Parcel.set(this.ICustomTabsServiceStub);
        this.IEngagementSignalsCallback.set(this.ICustomTabsServiceStub);
        setClipAmountValue(this.ICustomTabsServiceStubProxy);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ITrustedWebActivityCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 29;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsServiceStub.set(getPaddingStart() + ArtificialStackFrames(), getPaddingTop() + ITrustedWebActivityCallbackStubProxy() + ArtificialStackFrames(), (getWidth() - getPaddingEnd()) - ArtificialStackFrames(), (getHeight() - getPaddingBottom()) - ArtificialStackFrames());
        int i4 = IPostMessageServiceStubProxy + 23;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public static int ColorUtilsCompanion(List<Float> p0, float p1) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 61;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Collections.binarySearch(p0, Float.valueOf(p1));
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            return iBinarySearch;
        }
        int i3 = (-1) - iBinarySearch;
        if (i3 == 0) {
            return i3;
        }
        if (i3 != p0.size()) {
            int i4 = (-2) - iBinarySearch;
            return p0.get(i3).floatValue() - p1 > p1 - p0.get(i4).floatValue() ? i4 : i3;
        }
        int i5 = IPostMessageServiceStubProxy + 75;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return (-2) - iBinarySearch;
    }

    public final void setIndexSelected(int index) {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 73;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        if (index >= 0) {
            int i5 = i2 + 95;
            IPostMessageServiceStubProxy = i5 % 128;
            if (i5 % 2 != 0 ? (!this.xPoints.isEmpty()) : this.xPoints.isEmpty()) {
                Integer num = this.IEngagementSignalsCallbackDefault;
                if (num == null || index != num.intValue()) {
                    this.IEngagementSignalsCallbackDefault = Integer.valueOf(index);
                }
                ColorUtils(this.xPoints.get(index).floatValue(), index);
                if (this.clipOnScrub) {
                    setClipAmountValue(this.xPoints.get(index).floatValue() / this.ICustomTabsServiceStub.right);
                    return;
                }
            }
        } else {
            FlutterError();
        }
        int i6 = IPostMessageService + 19;
        IPostMessageServiceStubProxy = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            if (r5 < 0) goto L8d
            java.util.List<java.lang.Float> r1 = r4.xPoints
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L34
            r5 = -1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.IEngagementSignalsCallbackDefault = r5
            android.graphics.Path r5 = r4.ICustomTabsCallback_Parcel
            r5.reset()
            android.graphics.Path r5 = r4.ICustomTabsCallbackStubProxy
            r5.reset()
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.setClipAmountValue(r5)
            r4.invalidate()
            int r5 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy
            int r5 = r5 + 23
            int r1 = r5 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService = r1
            int r5 = r5 % r0
            goto L8d
        L34:
            br.com.xp.xpcharts.chart.scrub.OnScrubIndexChangeListener r1 = r4.scrubIndexListener
            if (r1 == 0) goto L5f
            java.lang.Integer r1 = r4.IEngagementSignalsCallbackDefault
            if (r1 == 0) goto L4b
            int r2 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy
            int r2 = r2 + 107
            int r3 = r2 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService = r3
            int r2 = r2 % r0
            int r1 = r1.intValue()
            if (r5 == r1) goto L5f
        L4b:
            br.com.xp.xpcharts.chart.scrub.OnScrubIndexChangeListener r1 = r4.scrubIndexListener
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r4.IEngagementSignalsCallbackDefault = r1
            int r1 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy = r2
            int r1 = r1 % r0
        L5f:
            java.util.List<java.lang.Float> r0 = r4.xPoints
            java.lang.Object r0 = r0.get(r5)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r4.ColorUtils(r0, r5)
            br.com.xp.xpcharts.chart.scrub.ScrubMarkerChangeListener r0 = r4.scrubMarkerChangeListener
            if (r0 == 0) goto L75
            r4.getX()
        L75:
            boolean r0 = r4.clipOnScrub
            if (r0 == 0) goto L8d
            java.util.List<java.lang.Float> r0 = r4.xPoints
            java.lang.Object r5 = r0.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            android.graphics.RectF r0 = r4.ICustomTabsServiceStub
            float r0 = r0.right
            float r5 = r5 / r0
            r4.setClipAmountValue(r5)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartViewV2.FlutterError(int):void");
    }

    private final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 53;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            ScaleHelper scaleHelper = this.ICustomTabsCallbackStub;
            Intrinsics.checkNotNull(scaleHelper);
            ChartAdapter chartAdapter = this.adapter;
            Intrinsics.checkNotNull(chartAdapter);
            return scaleHelper.FlutterError(chartAdapter.ColorUtilsCompanion(p0));
        }
        ScaleHelper scaleHelper2 = this.ICustomTabsCallbackStub;
        Intrinsics.checkNotNull(scaleHelper2);
        ChartAdapter chartAdapter2 = this.adapter;
        Intrinsics.checkNotNull(chartAdapter2);
        scaleHelper2.FlutterError(chartAdapter2.ColorUtilsCompanion(p0));
        throw null;
    }

    private final void ColorUtils(Canvas p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 55;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        if (this.circleEnabled) {
            p0.drawPath(this.ICustomTabsServiceDefault, this.FlutterError);
        }
        int i4 = IPostMessageServiceStubProxy + 19;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public void IsEnabledMessage(float f) {
        int i = 2 % 2;
        ChartAdapter chartAdapter = this.adapter;
        if (chartAdapter != null) {
            int i2 = IPostMessageServiceStubProxy + 13;
            IPostMessageService = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNull(chartAdapter);
                chartAdapter.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNull(chartAdapter);
            if (chartAdapter.IsEnabledMessageCompanion() != 0) {
                ColorUtils();
                getParent().requestDisallowInterceptTouchEvent(true);
                FlutterError(ColorUtilsCompanion(this.xPoints, f));
                int i3 = IPostMessageService + 111;
                IPostMessageServiceStubProxy = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            android.animation.ObjectAnimator r1 = r5.scrubMarkerAnimation
            r2 = 0
            if (r1 == 0) goto L21
            int r3 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy
            int r3 = r3 + 21
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L1a
            boolean r1 = r1.isRunning()
            if (r1 == 0) goto L51
            goto L21
        L1a:
            boolean r1 = r1.isRunning()
            r3 = 1
            if (r1 == r3) goto L51
        L21:
            android.widget.ImageView r1 = r5.scrubMarkerImageView
            if (r1 == 0) goto L2e
            float r1 = r1.getAlpha()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L2f
        L2e:
            r1 = r2
        L2f:
            r3 = 1065353216(0x3f800000, float:1.0)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L51
            android.animation.ObjectAnimator r1 = r5.scrubMarkerAnimation
            if (r1 == 0) goto L51
            int r3 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy
            int r3 = r3 + 125
            int r4 = r3 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L4e
            r1.start()
            r1 = 66
            int r1 = r1 / 0
            goto L51
        L4e:
            r1.start()
        L51:
            int r1 = br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageService
            int r1 = r1 + 117
            int r3 = r1 % 128
            br.com.xp.xpcharts.chart.line.LineChartViewV2.IPostMessageServiceStubProxy = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L5d
            return
        L5d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.line.LineChartViewV2.ColorUtils():void");
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public void FlutterError() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 1;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion();
        this.IEngagementSignalsCallbackDefault = -1;
        this.ICustomTabsCallback_Parcel.reset();
        this.ICustomTabsCallbackStubProxy.reset();
        setClipAmountValue(1.0f);
        invalidate();
        int i4 = IPostMessageServiceStubProxy + 59;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 81;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ObjectAnimator objectAnimator = this.scrubMarkerAnimation;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.scrubMarkerAnimation;
        if (objectAnimator2 != null) {
            int i4 = IPostMessageService + 91;
            IPostMessageServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
            objectAnimator2.reverse();
            if (i5 == 0) {
                int i6 = 65 / 0;
            }
        }
        int i7 = IPostMessageService + 7;
        IPostMessageServiceStubProxy = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector.ScrubListener
    public void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 89;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 105;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/LineChartViewV2$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/LineChartViewV2$ScrubMarkerGravity;", "", "<init>", "(Ljava/lang/String;I)V", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ToggleMessage", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "Messages_gKt", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ScrubMarkerGravity {
        private static final /* synthetic */ ScrubMarkerGravity[] ArtificialStackFrames;
        private static final /* synthetic */ EnumEntries WakelockPlusApi;
        private static int WakelockPlusApiCodec = 1;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        private static int WakelockPlusApiCompanioncodec2 = 1;
        public static final ScrubMarkerGravity WakelockPlusApiCompanion = new ScrubMarkerGravity("startTop", 0);
        public static final ScrubMarkerGravity ToggleMessageCompanion = new ScrubMarkerGravity("startBottom", 1);
        public static final ScrubMarkerGravity ToggleMessage = new ScrubMarkerGravity("startCenter", 2);
        public static final ScrubMarkerGravity IsEnabledMessageCompanion = new ScrubMarkerGravity("centerTop", 3);
        public static final ScrubMarkerGravity IsEnabledMessage = new ScrubMarkerGravity("centerBottom", 4);
        public static final ScrubMarkerGravity ColorUtilsCompanion = new ScrubMarkerGravity(TtmlNode.CENTER, 5);
        public static final ScrubMarkerGravity Messages_gKt = new ScrubMarkerGravity("endTop", 6);
        public static final ScrubMarkerGravity ColorUtils = new ScrubMarkerGravity("endBottom", 7);
        public static final ScrubMarkerGravity FlutterError = new ScrubMarkerGravity("endCenter", 8);

        private ScrubMarkerGravity(String str, int i) {
        }

        static {
            ScrubMarkerGravity[] scrubMarkerGravityArrColorUtilsCompanion = ColorUtilsCompanion();
            ArtificialStackFrames = scrubMarkerGravityArrColorUtilsCompanion;
            WakelockPlusApi = EnumEntriesKt.enumEntries(scrubMarkerGravityArrColorUtilsCompanion);
            int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
            WakelockPlusApiCompanioncodec2 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        public static ScrubMarkerGravity valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec + 15;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                return (ScrubMarkerGravity) Enum.valueOf(ScrubMarkerGravity.class, str);
            }
            int i3 = 25 / 0;
            return (ScrubMarkerGravity) Enum.valueOf(ScrubMarkerGravity.class, str);
        }

        public static ScrubMarkerGravity[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            ScrubMarkerGravity[] scrubMarkerGravityArr = (ScrubMarkerGravity[]) ArtificialStackFrames.clone();
            int i4 = WakelockPlusApiCodec + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            return scrubMarkerGravityArr;
        }

        private static final /* synthetic */ ScrubMarkerGravity[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i3 = i2 + 85;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            ScrubMarkerGravity[] scrubMarkerGravityArr = {WakelockPlusApiCompanion, ToggleMessageCompanion, ToggleMessage, IsEnabledMessageCompanion, IsEnabledMessage, ColorUtilsCompanion, Messages_gKt, ColorUtils, FlutterError};
            int i5 = i2 + 101;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 != 0) {
                return scrubMarkerGravityArr;
            }
            throw null;
        }
    }

    private final void ColorUtilsCompanion(TypedArray p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 89;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        int i5 = R.styleable.MediaMetadataCompat;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setLineColor(p0.getColor(i5, ContextExtKt.FlutterError$default(context, R.attr.ICustomTabsCallbackDefault, 0, 2, null)));
        setUnderLineColor(p0.getColor(R.styleable.IMediaSession_Parcel, ColorUtilKt.ColorUtilsCompanion(this.lineColor)));
        int i6 = R.styleable.MediaControllerCompatCallbackMessageHandler;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        setUnderLineWidth(p0.getDimension(i6, ContextExtKt.ColorUtilsCompanion$default(context2, R.attr.IEngagementSignalsCallbackStub, 0, 2, null)));
        int i7 = R.styleable.MediaMetadataCompat1;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        setFillColor(p0.getColor(i7, ContextExtKt.FlutterError$default(context3, R.attr._BOUNDARY, 0, 2, null)));
        int i8 = R.styleable.MediaDescriptionCompatApi23Impl;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "");
        setLineWidth(p0.getDimension(i8, ContextExtKt.ColorUtilsCompanion$default(context4, R.attr._CREATION, 0, 2, null)));
        int i9 = R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "");
        ColorUtils(p0.getDimension(i9, ContextExtKt.ColorUtilsCompanion$default(context5, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda0, 0, 2, null)));
        int i10 = R.styleable.MediaDescriptionCompatBuilder;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "");
        ColorUtils(p0.getBoolean(i10, ContextExtKt.ColorUtils(context6, R.attr.ICustomTabsCallback)));
        int i11 = R.styleable.MediaBrowserCompatServiceBinderWrapper;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "");
        setBaseLineColor(p0.getColor(i11, ContextExtKt.FlutterError$default(context7, R.attr.Messages_gKt, 0, 2, null)));
        int i12 = R.styleable.MediaBrowserCompatMediaItem1;
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "");
        setBaseLineUnderColor(p0.getColor(i12, ContextExtKt.FlutterError$default(context8, R.attr.ToggleMessageCompanion, 0, 2, null)));
        int i13 = R.styleable.MediaDescriptionCompat1;
        Context context9 = getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "");
        IsEnabledMessageCompanion(-1212620300, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1212620302, new Object[]{this, Float.valueOf(p0.getDimension(i13, ContextExtKt.ColorUtilsCompanion$default(context9, R.attr.WakelockPlusApi, 0, 2, null)))}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        int i14 = R.styleable.RatingCompatStarStyle;
        Context context10 = getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "");
        setScrubEnabled(p0.getBoolean(i14, ContextExtKt.ColorUtils(context10, R.attr.ICustomTabsCallbackStub)));
        int i15 = R.styleable.IMediaControllerCallbackStub;
        Context context11 = getContext();
        Intrinsics.checkNotNullExpressionValue(context11, "");
        setScrubLineColor(p0.getColor(i15, ContextExtKt.FlutterError$default(context11, R.attr.ICustomTabsService, 0, 2, null)));
        int i16 = R.styleable.MediaMetadataCompatBuilder;
        Context context12 = getContext();
        Intrinsics.checkNotNullExpressionValue(context12, "");
        setScrubCircleColor(p0.getColor(i16, ContextExtKt.FlutterError$default(context12, R.attr.ICustomTabsCallback_Parcel, 0, 2, null)));
        int i17 = R.styleable.IMediaControllerCallbackStubProxy;
        Context context13 = getContext();
        Intrinsics.checkNotNullExpressionValue(context13, "");
        setScrubLineWidth(p0.getDimension(i17, ContextExtKt.ColorUtilsCompanion$default(context13, R.attr.ICustomTabsServiceStubProxy, 0, 2, null)));
        ColorUtils(p0.getInt(R.styleable.MediaDescriptionCompatApi21Impl, 0));
        int i18 = R.styleable.MediaBrowserCompatSubscription;
        Context context14 = getContext();
        Intrinsics.checkNotNullExpressionValue(context14, "");
        setAnimateChanges(p0.getBoolean(i18, ContextExtKt.ColorUtils(context14, R.attr.IsEnabledMessageCompanion)));
        int i19 = R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26;
        Context context15 = getContext();
        Intrinsics.checkNotNullExpressionValue(context15, "");
        setCircleColor(p0.getColor(i19, ContextExtKt.FlutterError$default(context15, R.attr.ToggleMessage, 0, 2, null)));
        int i20 = R.styleable.MediaDescriptionCompat;
        Context context16 = getContext();
        Intrinsics.checkNotNullExpressionValue(context16, "");
        setCircleSize(p0.getDimension(i20, ContextExtKt.ColorUtilsCompanion$default(context16, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1, 0, 2, null)));
        int i21 = R.styleable.RatingCompatStyle;
        Context context17 = getContext();
        Intrinsics.checkNotNullExpressionValue(context17, "");
        setScrubCircleSize(p0.getDimension(i21, ContextExtKt.ColorUtilsCompanion$default(context17, R.attr.ICustomTabsServiceDefault, 0, 2, null)));
        int i22 = R.styleable.MediaBrowserCompatSubscriptionCallback;
        Context context18 = getContext();
        Intrinsics.checkNotNullExpressionValue(context18, "");
        setCircleEnabled(p0.getBoolean(i22, ContextExtKt.ColorUtils(context18, R.attr.WakelockPlusApiCompanion)));
        int i23 = R.styleable.RatingCompatApi19Impl;
        Context context19 = getContext();
        Intrinsics.checkNotNullExpressionValue(context19, "");
        setScrubCircleEnabled(p0.getBoolean(i23, ContextExtKt.ColorUtils(context19, R.attr.ICustomTabsCallbackStubProxy)));
        if (!p0.getBoolean(R.styleable.RatingCompat1, false)) {
            i = 0;
        } else {
            int i24 = IPostMessageService;
            int i25 = i24 + 3;
            IPostMessageServiceStubProxy = i25 % 128;
            int i26 = i25 % 2;
            int i27 = i24 + 1;
            IPostMessageServiceStubProxy = i27 % 128;
            int i28 = i27 % 2;
            i = 2;
        }
        IsEnabledMessageCompanion(p0.getInt(R.styleable.RatingCompat, i));
        int i29 = R.styleable.IMediaControllerCallbackDefault;
        Context context20 = getContext();
        Intrinsics.checkNotNullExpressionValue(context20, "");
        setScrubMarkerEnabled(p0.getBoolean(i29, ContextExtKt.ColorUtils(context20, R.attr.IEngagementSignalsCallback)));
        int i30 = R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21;
        Context context21 = getContext();
        Intrinsics.checkNotNullExpressionValue(context21, "");
        setScrubMarkerSize(p0.getDimension(i30, ContextExtKt.ColorUtilsCompanion$default(context21, R.attr.IEngagementSignalsCallbackStubProxy, 0, 2, null)));
        setScrubMarkerImage(p0.getDrawable(R.styleable.IMediaControllerCallback_Parcel));
        int i31 = R.styleable.IMediaSessionDefault;
        Context context22 = getContext();
        Intrinsics.checkNotNullExpressionValue(context22, "");
        setScrubMarkerMargin(p0.getDimension(i31, ContextExtKt.ColorUtilsCompanion$default(context22, R.attr.IPostMessageService, 0, 2, null)));
        setScrubMarkerGravity(ScrubMarkerGravity.values()[p0.getInt(R.styleable.IMediaControllerCallback, ScrubMarkerGravity.ColorUtils.ordinal())]);
        int i32 = R.styleable.IMediaSessionStub;
        Context context23 = getContext();
        Intrinsics.checkNotNullExpressionValue(context23, "");
        setScrubMarkerLineWidth(p0.getDimension(i32, ContextExtKt.ColorUtilsCompanion$default(context23, R.attr.ICustomTabsService_Parcel, 0, 2, null)));
        int i33 = R.styleable.IMediaSession;
        Context context24 = getContext();
        Intrinsics.checkNotNullExpressionValue(context24, "");
        setScrubMarkerLineColor(p0.getColor(i33, ContextExtKt.FlutterError$default(context24, R.attr.ICustomTabsServiceStub, 0, 2, null)));
        int i34 = R.styleable.IMediaSessionStubProxy;
        Context context25 = getContext();
        Intrinsics.checkNotNullExpressionValue(context25, "");
        setScrubMarkerLineEnabled(p0.getBoolean(i34, ContextExtKt.ColorUtils(context25, R.attr.IEngagementSignalsCallbackDefault)));
        Unit unit = Unit.INSTANCE;
        p0.recycle();
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 53;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        Paint paint = lineChartViewV2.IsEnabledMessageCompanion;
        int i5 = i3 + 101;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return paint;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 45;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        Integer num = lineChartViewV2.IEngagementSignalsCallbackDefault;
        int i5 = i2 + 85;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
        return num;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 91;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        lineChartViewV2.IEngagementSignalsCallbackDefault = num;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 49;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 115;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = lineChartViewV2.ColorUtils;
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return paint;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        LineChartViewV2 lineChartViewV2 = (LineChartViewV2) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService + 21;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        int i4 = i2 % 2;
        Object obj = null;
        Paint paint = lineChartViewV2.WakelockPlusApiCompanion;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 107;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return paint;
        }
        obj.hashCode();
        throw null;
    }

    public final void setYPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 33;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.yPoints = list;
        int i4 = IPostMessageServiceStubProxy + 91;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setXPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 49;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.xPoints = list;
        int i4 = IPostMessageServiceStubProxy + 43;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
    }

    public final void setScrubX(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 109;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        this.scrubX = f;
        if (i4 != 0) {
            int i5 = 71 / 0;
        }
        int i6 = i3 + 29;
        IPostMessageServiceStubProxy = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 35 / 0;
        }
    }

    public final void setScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 75;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.scrubStartListener = onScrubStartListener;
        int i5 = i2 + 73;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void IEngagementSignalsCallbackStubProxy() {
        IsEnabledMessageCompanion(610258406, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -610258396, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final void setScrubMarkerImageView(ImageView imageView) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 63;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        this.scrubMarkerImageView = imageView;
        int i5 = i3 + 43;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setScrubMarkerChangeListener(ScrubMarkerChangeListener scrubMarkerChangeListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 43;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        this.scrubMarkerChangeListener = scrubMarkerChangeListener;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 81;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubMarkerAnimation(ObjectAnimator objectAnimator) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 17;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        this.scrubMarkerAnimation = objectAnimator;
        if (i4 != 0) {
            int i5 = 2 / 0;
        }
        int i6 = i2 + 77;
        IPostMessageService = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 101;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        this.scrubListener = onScrubListener;
        int i5 = i3 + 7;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubIndexListener(OnScrubIndexChangeListener onScrubIndexChangeListener) {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 31;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        this.scrubIndexListener = onScrubIndexChangeListener;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 67;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 77;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        this.scrubEndListener = onScrubEndListener;
        int i5 = i3 + 45;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void IsEnabledMessageCompanion(ScaleHelper scaleHelper) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 43;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        int i4 = i2 % 2;
        this.ICustomTabsCallbackStub = scaleHelper;
        int i5 = i3 + 31;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void FlutterError(Integer num) {
        IsEnabledMessageCompanion(826689233, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -826689229, new Object[]{this, num}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final void setClipOnScrub(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 75;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.clipOnScrub = z;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setChartAnimator(LineChartAnimatorV2 lineChartAnimatorV2) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 43;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.chartAnimator = lineChartAnimatorV2;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
    }

    protected final void FlutterError(float f) {
        IsEnabledMessageCompanion(-1212620300, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 1212620302, new Object[]{this, Float.valueOf(f)}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final boolean isScrubEnabled() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 123;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.isScrubEnabled;
        int i4 = i3 + 39;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    protected final boolean IPostMessageService() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 65;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.CoroutineDebuggingKt;
        int i4 = i3 + 9;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    protected final boolean IPostMessageServiceDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 63;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        int i4 = i2 % 2;
        int i5 = this.WakelockPlusApiCodec;
        if (i5 == 1 || i5 == 2) {
            return true;
        }
        int i6 = i3 + 53;
        IPostMessageService = i6 % 128;
        if (i6 % 2 != 0) {
            if (i5 == 2) {
                return true;
            }
        } else if (i5 == 3) {
            return true;
        }
        int i7 = i3 + 109;
        IPostMessageService = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final List<Float> IEngagementSignalsCallback_Parcel() {
        return (List) IsEnabledMessageCompanion(-901628490, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 901628495, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final List<Float> getYPoints() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 53;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.yPoints;
        }
        throw null;
    }

    public final List<Float> getXPoints() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 107;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        int i4 = i2 % 2;
        List<Float> list = this.xPoints;
        int i5 = i3 + 33;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return list;
    }

    public final float getUnderLineWidth() {
        float f;
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 43;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.underLineWidth;
            int i4 = 84 / 0;
        } else {
            f = this.underLineWidth;
        }
        int i5 = i2 + 121;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getUnderLineColor() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 89;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.underLineColor;
        int i6 = i2 + 53;
        IPostMessageServiceStubProxy = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Paint ICustomTabsServiceStubProxy() {
        Paint paint;
        int i = 2 % 2;
        int i2 = IPostMessageService + 121;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            paint = this.ToggleMessageCompanion;
            int i4 = 57 / 0;
        } else {
            paint = this.ToggleMessageCompanion;
        }
        int i5 = i3 + 13;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return paint;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Paint ICustomTabsService_Parcel() {
        return (Paint) IsEnabledMessageCompanion(1571463794, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1571463793, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    protected final Paint IEngagementSignalsCallback() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 27;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Paint paint = this.WakelockPlusApi;
        int i5 = i2 + 11;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return paint;
    }

    public final float getScrubX() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 105;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        float f = this.scrubX;
        int i5 = i3 + 15;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return f;
    }

    public final OnScrubStartListener getScrubStartListener() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 103;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        OnScrubStartListener onScrubStartListener = this.scrubStartListener;
        int i5 = i3 + 9;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return onScrubStartListener;
    }

    protected final RectF ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 111;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IEngagementSignalsCallback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getScrubMarkerSize() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 27;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        int i4 = i2 % 2;
        float f = this.scrubMarkerSize;
        int i5 = i3 + 111;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float getScrubMarkerMargin() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 27;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        float f = this.scrubMarkerMargin;
        int i4 = i3 + 13;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return f;
        }
        obj.hashCode();
        throw null;
    }

    public final float getScrubMarkerLineWidth() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 115;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.scrubMarkerLineWidth;
        int i4 = i3 + 69;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final boolean getScrubMarkerLineEnabled() {
        boolean z;
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 81;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.scrubMarkerLineEnabled;
            int i4 = 61 / 0;
        } else {
            z = this.scrubMarkerLineEnabled;
        }
        int i5 = i2 + 29;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int getScrubMarkerLineColor() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 9;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.scrubMarkerLineColor;
        int i6 = i2 + 37;
        IPostMessageServiceStubProxy = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 74 / 0;
        }
        return i5;
    }

    public final ImageView getScrubMarkerImageView() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 17;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        ImageView imageView = this.scrubMarkerImageView;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return imageView;
    }

    public final Drawable getScrubMarkerImage() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 81;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.scrubMarkerImage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ScrubMarkerGravity getScrubMarkerGravity() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 41;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ScrubMarkerGravity scrubMarkerGravity = this.scrubMarkerGravity;
        int i4 = i2 + 65;
        IPostMessageServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return scrubMarkerGravity;
    }

    public final boolean getScrubMarkerEnabled() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 71;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        boolean z = this.scrubMarkerEnabled;
        int i5 = i3 + 11;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return z;
    }

    public final ScrubMarkerChangeListener getScrubMarkerChangeListener() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 23;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ScrubMarkerChangeListener scrubMarkerChangeListener = this.scrubMarkerChangeListener;
        int i4 = i3 + 115;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return scrubMarkerChangeListener;
    }

    public final ObjectAnimator getScrubMarkerAnimation() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 7;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        ObjectAnimator objectAnimator = this.scrubMarkerAnimation;
        int i5 = i2 + 121;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return objectAnimator;
    }

    public final OnScrubListener getScrubListener() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 75;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        OnScrubListener onScrubListener = this.scrubListener;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return onScrubListener;
    }

    public final float getScrubLineWidth() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 115;
        IPostMessageServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.scrubLineWidth;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getScrubLinePosition() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 87;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Integer num = this.scrubLinePosition;
        int i4 = i3 + 9;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Path ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 119;
        IPostMessageServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Path path = this.ICustomTabsCallback_Parcel;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return path;
    }

    protected final Paint ICustomTabsService() {
        return (Paint) IsEnabledMessageCompanion(-844311362, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 844311362, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final int getScrubLineColor() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 83;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.scrubLineColor;
        int i6 = i2 + 61;
        IPostMessageService = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final OnScrubIndexChangeListener getScrubIndexListener() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 13;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        OnScrubIndexChangeListener onScrubIndexChangeListener = this.scrubIndexListener;
        int i5 = i2 + 105;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
        return onScrubIndexChangeListener;
    }

    public final OnScrubEndListener getScrubEndListener() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 121;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        OnScrubEndListener onScrubEndListener = this.scrubEndListener;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return onScrubEndListener;
    }

    public final float getScrubCircleSize() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 45;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        float f = this.scrubCircleSize;
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return f;
    }

    public final boolean getScrubCircleEnabled() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 125;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.scrubCircleEnabled;
        int i4 = i3 + 81;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int getScrubCircleColor() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 79;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.scrubCircleColor;
        int i6 = i2 + 31;
        IPostMessageService = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    protected final ScaleHelper ICustomTabsCallbackStub() {
        ScaleHelper scaleHelper;
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 51;
        IPostMessageServiceStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            scaleHelper = this.ICustomTabsCallbackStub;
            int i4 = 36 / 0;
        } else {
            scaleHelper = this.ICustomTabsCallbackStub;
        }
        int i5 = i2 + 81;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return scaleHelper;
    }

    protected final Path ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 7;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        Path path = this._BOUNDARY;
        int i5 = i2 + 57;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return path;
    }

    public final float getLineWidth() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 27;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        float f = this.lineWidth;
        int i5 = i3 + 23;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getLineColor() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 49;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.lineColor;
        int i5 = i3 + 23;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return i4;
    }

    public final Integer ICustomTabsCallbackDefault() {
        return (Integer) IsEnabledMessageCompanion(371182485, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -371182479, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final int getFillColor() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 113;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.fillColor;
        if (i3 != 0) {
            int i5 = 79 / 0;
        }
        return i4;
    }

    protected DataSetObserver CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 49;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IPostMessageServiceStubProxy;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RectF _CREATION() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 91;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        RectF rectF = this.ICustomTabsServiceStub;
        int i5 = i2 + 107;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 84 / 0;
        }
        return rectF;
    }

    protected final RectF _BOUNDARY() {
        RectF rectF;
        int i = 2 % 2;
        int i2 = IPostMessageService + 55;
        int i3 = i2 % 128;
        IPostMessageServiceStubProxy = i3;
        if (i2 % 2 == 0) {
            rectF = this.ICustomTabsService_Parcel;
            int i4 = 67 / 0;
        } else {
            rectF = this.ICustomTabsService_Parcel;
        }
        int i5 = i3 + 95;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return rectF;
    }

    public final boolean getClipOnScrub() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 101;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.clipOnScrub;
        int i5 = i2 + 109;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    protected final float WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ((Float) IsEnabledMessageCompanion(633650851, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -633650842, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils())).floatValue();
    }

    protected final Paint WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 63;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Paint paint = this.FlutterError;
        int i5 = i2 + 21;
        IPostMessageServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return paint;
    }

    public final float getCircleSize() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 31;
        IPostMessageService = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        float f = this.circleSize;
        int i4 = i2 + 59;
        IPostMessageService = i4 % 128;
        if (i4 % 2 == 0) {
            return f;
        }
        throw null;
    }

    public final Paint WakelockPlusApiCompanioncodec2() {
        return (Paint) IsEnabledMessageCompanion(1934513449, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1934513441, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final boolean getCircleEnabled() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 19;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.circleEnabled;
        int i5 = i2 + 37;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int getCircleColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IPostMessageService;
        int i4 = i3 + 105;
        IPostMessageServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.circleColor;
            int i5 = 35 / 0;
        } else {
            i = this.circleColor;
        }
        int i6 = i3 + 59;
        IPostMessageServiceStubProxy = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final LineChartAnimatorV2 getChartAnimator() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 39;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        LineChartAnimatorV2 lineChartAnimatorV2 = this.chartAnimator;
        int i5 = i2 + 49;
        IPostMessageService = i5 % 128;
        int i6 = i5 % 2;
        return lineChartAnimatorV2;
    }

    protected final float WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 119;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        float f = this.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 79;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBaseLineUnderColor() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 3;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.baseLineUnderColor;
        }
        throw null;
    }

    protected final Path WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 21;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ICustomTabsCallbackDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final Paint Messages_gKt() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy;
        int i3 = i2 + 23;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        Paint paint = this.Messages_gKt;
        int i5 = i2 + 29;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return paint;
    }

    public final int getBaseLineColor() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 89;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.baseLineColor;
        if (i3 != 0) {
            int i5 = 90 / 0;
        }
        return i4;
    }

    public final boolean getAnimateChanges() {
        int i = 2 % 2;
        int i2 = IPostMessageService;
        int i3 = i2 + 115;
        IPostMessageServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.animateChanges;
        int i5 = i2 + 5;
        IPostMessageServiceStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ChartAdapter getAdapter() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStubProxy + 83;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ChartAdapter chartAdapter = this.adapter;
        int i4 = i3 + 41;
        IPostMessageServiceStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return chartAdapter;
    }

    protected final void ColorUtilsCompanion(Canvas p0) {
        IsEnabledMessageCompanion(517081113, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -517081106, new Object[]{this, p0}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private final void IPostMessageServiceStub() {
        IsEnabledMessageCompanion(1918693436, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -1918693433, new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LineChartViewV2(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LineChartViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[ScrubMarkerGravity.values().length];
            try {
                iArr[ScrubMarkerGravity.WakelockPlusApiCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScrubMarkerGravity.ToggleMessageCompanion.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 107;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScrubMarkerGravity.ToggleMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScrubMarkerGravity.IsEnabledMessageCompanion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScrubMarkerGravity.IsEnabledMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ScrubMarkerGravity.ColorUtilsCompanion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ScrubMarkerGravity.Messages_gKt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ScrubMarkerGravity.ColorUtils.ordinal()] = 8;
                int i4 = IsEnabledMessageCompanion + 117;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ScrubMarkerGravity.FlutterError.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LineChartViewV2(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IEngagementSignalsCallbackStub + 89;
        IPostMessageServiceDefault = i % 128;
        int i2 = i % 2;
    }
}
