package br.com.xpinc.stock.widget.xpviewcomponents.chart.line;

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
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubIndexChangeListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.ScrubLineChangeListener;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 Ö\u00012\u00020\u00012\u00020\u0002:\u0002Ö\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J/\u0010\u0017\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0015\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001eH\u0004¢\u0006\u0004\b\u0012\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J/\u0010*\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0018J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020+H\u0014¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u001e¢\u0006\u0004\b/\u0010\u001fJ\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e00¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020\u001e00¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0011H\u0004¢\u0006\u0004\b4\u0010\u0015J\u000f\u0010 \u001a\u00020\u0011H\u0004¢\u0006\u0004\b \u0010\u0015J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020\u0011H\u0004¢\u0006\u0004\b8\u0010\u0015J%\u0010\u0012\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001e002\u0006\u0010\u000e\u001a\u00020\u001eH\u0004¢\u0006\u0004\b\u0012\u00109J\u0015\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\n¢\u0006\u0004\b;\u0010#J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0012\u0010<J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0015J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010=\u001a\u00020\u0011H\u0014¢\u0006\u0004\b=\u0010\u0015R*\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u00106\"\u0004\bB\u0010#R*\u0010C\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\u001fR*\u0010H\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010@\u001a\u0004\bI\u00106\"\u0004\bJ\u0010#R*\u0010K\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010@\u001a\u0004\bL\u00106\"\u0004\bM\u0010#R*\u0010N\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010@\u001a\u0004\bO\u00106\"\u0004\bP\u0010#R*\u0010Q\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010@\u001a\u0004\bR\u00106\"\u0004\bS\u0010#R*\u0010T\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010D\u001a\u0004\bU\u0010F\"\u0004\bV\u0010\u001fR\u0016\u0010\u0012\u001a\u00020\u001e8\u0006@DX\u0087\f¢\u0006\u0006\n\u0004\b4\u0010DR$\u0010Y\u001a\u00020W2\u0006\u0010X\u001a\u00020W8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R.\u0010^\u001a\u0004\u0018\u00010]2\b\u0010>\u001a\u0004\u0018\u00010]8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR.\u0010d\u001a\u0004\u0018\u00010\n2\b\u0010>\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR*\u0010j\u001a\u00020W2\u0006\u0010>\u001a\u00020W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bj\u0010Z\"\u0004\bl\u0010\\R*\u0010m\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010@\u001a\u0004\bn\u00106\"\u0004\bo\u0010#R\u0011\u0010 \u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bp\u0010qR*\u00104\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0005@EX\u0085\u000e¢\u0006\u0012\n\u0004\br\u0010@\u001a\u0004\br\u00106\"\u0004\b4\u0010#R\u001c\u0010x\u001a\u00020s8\u0005@DX\u0085\f¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\"\u0010$\u001a\u00020s8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b3\u0010u\u001a\u0004\by\u0010w\"\u0004\b\u0012\u0010zR\u001c\u0010|\u001a\u00020s8\u0005@DX\u0085\f¢\u0006\f\n\u0004\bp\u0010u\u001a\u0004\b{\u0010wR\u001c\u0010~\u001a\u00020s8\u0005@DX\u0085\f¢\u0006\f\n\u0004\b \u0010u\u001a\u0004\b}\u0010wR\u0017\u0010\u0080\u0001\u001a\u00020s8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010uR\u001d\u0010}\u001a\u00020s8\u0005@DX\u0085\f¢\u0006\r\n\u0004\by\u0010u\u001a\u0005\b\u0081\u0001\u0010wR&\u0010\u0083\u0001\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u001e8\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\b\u0082\u0001\u0010D\"\u0004\bx\u0010\u001fR-\u0010\u0084\u0001\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u001e8\u0005@EX\u0085\u000e¢\u0006\u0014\n\u0005\b\u0083\u0001\u0010D\u001a\u0005\b\u0083\u0001\u0010F\"\u0004\b4\u0010\u001fR-\u0010\u0085\u0001\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0005@EX\u0085\u000e¢\u0006\u0014\n\u0005\b\u0085\u0001\u0010@\u001a\u0005\b\u0082\u0001\u00106\"\u0004\b\u0012\u0010#R\u0019\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u001e8EX\u0084\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0015\u0010\u0082\u0001\u001a\u00020W8EX\u0084\u0004¢\u0006\u0006\u001a\u0004\bt\u0010ZR%\u0010r\u001a\u00020W2\u0006\u0010\r\u001a\u00020W8\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\b\u0088\u0001\u0010k\"\u0004\bx\u0010\\R\u0019\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0089\u00018CX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u008a\u0001R\u001e\u0010\u008e\u0001\u001a\u00020\u001a8\u0005X\u0085\u0004¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010qR\u0016\u0010\u008d\u0001\u001a\u00020\u001a8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u008c\u0001R\u001c\u0010\u0088\u0001\u001a\u00020\u001a8\u0005X\u0085\u0004¢\u0006\r\n\u0005\b}\u0010\u008c\u0001\u001a\u0004\b~\u0010qR\u001d\u0010\u0081\u0001\u001a\u00020\u001a8\u0005X\u0085\u0004¢\u0006\u000e\n\u0005\bv\u0010\u008c\u0001\u001a\u0005\b\u008b\u0001\u0010qR\u0015\u0010y\u001a\u00020\u001a8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\b1\u0010\u008c\u0001R*\u0010v\u001a\u0005\u0018\u00010\u008f\u00018\u0005@\u0005X\u0085\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u0090\u0001\u001a\u0006\b\u008e\u0001\u0010\u0091\u0001\"\u0005\b$\u0010\u0092\u0001R\"\u0010{\u001a\u00020W8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\bx\u0010k\u001a\u0004\bx\u0010Z\"\u0004\b4\u0010\\R\u001a\u00101\u001a\u0005\u0018\u00010\u0089\u00018\u0004@\u0004X\u0085\f¢\u0006\u0007\n\u0005\b\u0012\u0010\u0093\u0001R\u001f\u0010p\u001a\u00030\u0094\u00018\u0005X\u0085\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0095\u0001\u001a\u0006\b\u0085\u0001\u0010\u0096\u0001R\u001c\u0010\u0019\u001a\u00020\u001e8\u0005@\u0004X\u0085\f¢\u0006\f\n\u0004\b|\u0010D\u001a\u0004\b|\u0010FR \u0010\u007f\u001a\u00030\u0094\u00018\u0005@\u0004X\u0085\f¢\u0006\u000f\n\u0005\b~\u0010\u0095\u0001\u001a\u0006\b\u0080\u0001\u0010\u0096\u0001R \u0010t\u001a\u00030\u0094\u00018\u0005@\u0004X\u0085\f¢\u0006\u000f\n\u0005\b{\u0010\u0095\u0001\u001a\u0006\b\u0088\u0001\u0010\u0096\u0001R&\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0005@\u0005X\u0085\u000e¢\u0006\u0014\n\u0005\b\u008d\u0001\u0010e\u001a\u0005\b\u0084\u0001\u0010g\"\u0004\b\u0012\u0010iR&\u0010\u0097\u0001\u001a\u00020W8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010k\u001a\u0005\b\u0097\u0001\u0010Z\"\u0005\b\u0098\u0001\u0010\\R,\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R,\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R,\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R,\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R,\u0010¶\u0001\u001a\u0005\u0018\u00010µ\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R,\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R&\u0010Ã\u0001\u001a\u00020W8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010k\u001a\u0005\bÄ\u0001\u0010Z\"\u0005\bÅ\u0001\u0010\\R/\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0Æ\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0005\bÉ\u0001\u00102\"\u0006\bÊ\u0001\u0010Ë\u0001R/\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0Æ\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\bÌ\u0001\u0010È\u0001\u001a\u0005\bÍ\u0001\u00102\"\u0006\bÎ\u0001\u0010Ë\u0001R\u001b\u00103\u001a\u0005\u0018\u00010Ï\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010Ð\u0001R\u0018\u0010Ó\u0001\u001a\u00030Ñ\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010Ò\u0001R\u0017\u00108\u001a\u00030Ô\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010Õ\u0001"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;", "Landroid/view/View;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "FlutterError", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "IPostMessageService", "()V", "ICustomTabsServiceStubProxy", "onSizeChanged", "(IIII)V", "IEngagementSignalsCallbackDefault", "Landroid/graphics/Path;", "animationPath", "setAnimationPath", "(Landroid/graphics/Path;)V", "", "(F)V", "ColorUtils", "height", "setHeight", "(I)V", "ColorUtilsCompanion", "(F)F", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "amount", "setClipAmountValue", "", "ICustomTabsCallbackStubProxy", "()Ljava/util/List;", "ICustomTabsService_Parcel", "IsEnabledMessage", "getPaddingStart", "()I", "getPaddingEnd", "IEngagementSignalsCallbackStub", "(Ljava/util/List;F)I", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "(FF)V", "onDetachedFromWindow", "value", "lineColor", "I", "getLineColor", "setLineColor", "lineWidth", CoreConstants.Wrapper.Type.FLUTTER, "getLineWidth", "()F", "setLineWidth", "baseLineColor", "getBaseLineColor", "setBaseLineColor", "baseLineUnderColor", "getBaseLineUnderColor", "setBaseLineUnderColor", "scrubLineColor", "getScrubLineColor", "setScrubLineColor", "underLineColor", "getUnderLineColor", "setUnderLineColor", "scrubLineWidth", "getScrubLineWidth", "setScrubLineWidth", "", "fill", "isFill", "()Z", "setFill", "(Z)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "adapter", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "getAdapter", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "setAdapter", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;)V", "scrubLinePosition", "Ljava/lang/Integer;", "getScrubLinePosition", "()Ljava/lang/Integer;", "setScrubLinePosition", "(Ljava/lang/Integer;)V", "isScrubEnabled", "Z", "setScrubEnabled", "animationDelay", "getAnimationDelay", "setAnimationDelay", "ICustomTabsService", "()Landroid/graphics/Path;", "WakelockPlusApiCodec", "Landroid/graphics/Paint;", "ICustomTabsServiceStub", "Landroid/graphics/Paint;", "ICustomTabsServiceDefault", "()Landroid/graphics/Paint;", "IsEnabledMessageCompanion", "ICustomTabsCallback_Parcel", "(Landroid/graphics/Paint;)V", "ICustomTabsCallbackStub", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "IEngagementSignalsCallback", "Messages_gKt", "CoroutineDebuggingKt", "ArtificialStackFrames", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "()Ljava/lang/Float;", "_CREATION", "Landroid/animation/Animator;", "()Landroid/animation/Animator;", "_BOUNDARY", "Landroid/graphics/Path;", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;)V", "Landroid/animation/Animator;", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "isScrubInverted", "setScrubInverted", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/animation/ChartAnimator;", "chartAnimator", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/animation/ChartAnimator;", "getChartAnimator", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/animation/ChartAnimator;", "setChartAnimator", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/animation/ChartAnimator;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "scrubListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "getScrubListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "setScrubListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/ScrubLineChangeListener;", "scrubLineChangeListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/ScrubLineChangeListener;", "getScrubLineChangeListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/ScrubLineChangeListener;", "setScrubLineChangeListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/ScrubLineChangeListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubIndexChangeListener;", "scrubIndexListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubIndexChangeListener;", "getScrubIndexListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubIndexChangeListener;", "setScrubIndexListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubIndexChangeListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "scrubEndListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "getScrubEndListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "setScrubEndListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "scrubStartListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "getScrubStartListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "setScrubStartListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;)V", "clipOnScrub", "getClipOnScrub", "setClipOnScrub", "", "yPoints", "Ljava/util/List;", "getYPoints", "setYPoints", "(Ljava/util/List;)V", "xPoints", "getXPoints", "setXPoints", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "IEngagementSignalsCallbackStubProxy", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView$dataSetObserver$1;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView$dataSetObserver$1;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LineChartView extends View implements ScrubGestureDetector.ScrubListener {
    private static int ICustomTabsServiceStubProxy = 0;
    private static int IEngagementSignalsCallbackStub = 1;
    private static int IEngagementSignalsCallback_Parcel = 0;
    private static int IPostMessageService = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames */
    private float ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Paint WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private ScrubGestureDetector ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    protected Animator ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private Integer ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private ScaleHelper ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private RectF ICustomTabsServiceStub;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final Path ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private Paint WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private Paint ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final Path CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private Paint ColorUtilsCompanion;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private Paint Messages_gKt;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private final Path ICustomTabsCallback;

    /* JADX INFO: renamed from: IsEnabledMessage */
    public float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CompositeDisposable IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: ToggleMessage */
    private float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion */
    private float IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Path _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private RectF IEngagementSignalsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final LineChartView$dataSetObserver$1 IEngagementSignalsCallbackStub;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final RectF ICustomTabsService;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final Path ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private boolean WakelockPlusApiCodec;
    private SimpleChartAdapter adapter;
    private int animationDelay;
    private int baseLineColor;
    private int baseLineUnderColor;
    private ChartAnimator chartAnimator;
    private boolean clipOnScrub;
    private boolean isScrubEnabled;
    private boolean isScrubInverted;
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
    private int underLineColor;
    private List<Float> xPoints;
    private List<Float> yPoints;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ColorUtilsCompanion = "Spark";

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = (~(i7 | i)) | (~(i7 | i2));
        int i9 = (~i) | i5;
        int i10 = ~(i9 | i2);
        int i11 = (~(i | (~i2))) | (~i9);
        int i12 = i5 + i2 + i6 + (243328196 * i3) + (549715570 * i4);
        int i13 = i12 * i12;
        int i14 = ((-90835549) * i5) + 1264254976 + ((-1099560353) * i2) + (i8 * 1643121246) + (1643121246 * i10) + ((-1643121246) * i11) + (1552285696 * i6) + (781713408 * i3) + (665583616 * i4) + (1005256704 * i13);
        int i15 = (i5 * 1467389705) + 421362043 + (i2 * 1467387837) + (i8 * (-934)) + (i10 * (-934)) + (i11 * 934) + (i6 * 1467388771) + (i3 * (-1383267380)) + (i4 * 1030937622) + (i13 * 484507648);
        switch (i14 + (i15 * i15 * 1164771328)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                LineChartView lineChartView = (LineChartView) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                int i16 = 2 % 2;
                int i17 = IEngagementSignalsCallback_Parcel + 5;
                IEngagementSignalsCallbackStub = i17 % 128;
                int i18 = i17 % 2;
                lineChartView.WakelockPlusApiCodec = zBooleanValue;
                lineChartView.invalidate();
                int i19 = IEngagementSignalsCallback_Parcel + 109;
                IEngagementSignalsCallbackStub = i19 % 128;
                int i20 = i19 % 2;
                return null;
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return Messages_gKt(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 17;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        lineChartView.IEngagementSignalsCallbackDefault();
        if (i3 != 0) {
            throw null;
        }
        int i4 = IEngagementSignalsCallback_Parcel + 43;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void setLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 7;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.lineColor = i;
        this.IsEnabledMessageCompanion.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStub + 79;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 59 / 0;
        }
    }

    public final void setLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 7;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            this.lineWidth = f;
            this.IsEnabledMessageCompanion.setStrokeWidth(f);
            invalidate();
        } else {
            this.lineWidth = f;
            this.IsEnabledMessageCompanion.setStrokeWidth(f);
            invalidate();
            throw null;
        }
    }

    public final void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 93;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            this.baseLineColor = i;
            this.WakelockPlusApiCompanion.setColor(i);
            invalidate();
        } else {
            this.baseLineColor = i;
            this.WakelockPlusApiCompanion.setColor(i);
            invalidate();
            int i4 = 93 / 0;
        }
    }

    public final void setBaseLineUnderColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 15;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            this.baseLineUnderColor = i;
            this.Messages_gKt.setColor(i);
            invalidate();
        } else {
            this.baseLineUnderColor = i;
            this.Messages_gKt.setColor(i);
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setScrubLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback_Parcel + 97;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.scrubLineColor = i;
        this.WakelockPlusApi.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStub + 117;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setUnderLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback_Parcel + 31;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.underLineColor = i;
        this.ColorUtilsCompanion.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStub + 69;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 29;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            this.scrubLineWidth = f;
            this.WakelockPlusApi.setStrokeWidth(f);
            invalidate();
            int i3 = 6 / 0;
        } else {
            this.scrubLineWidth = f;
            this.WakelockPlusApi.setStrokeWidth(f);
            invalidate();
        }
        int i4 = IEngagementSignalsCallbackStub + 87;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final boolean isFill() {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub;
        int i4 = i3 + 3;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i != 0) {
            }
            return true;
        }
        i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i == 0) {
            return false;
        }
        if (i != 1) {
            int i5 = i3 + 9;
            IEngagementSignalsCallback_Parcel = i5 % 128;
            int i6 = i5 % 2;
            if (i != 2 && i != 3) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "Unknown fill-type: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "");
                throw new IllegalStateException(str);
            }
        }
        int i7 = i3 + 79;
        IEngagementSignalsCallback_Parcel = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Deprecated(message = "")
    public final void setFill(boolean z) {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 77;
        int i4 = i3 % 128;
        IEngagementSignalsCallback_Parcel = i4;
        if (i3 % 2 == 0 ? !z : !z) {
            i = 0;
        } else {
            int i5 = i4 + 63;
            IEngagementSignalsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            i = 2;
        }
        FlutterError(i);
        int i7 = IEngagementSignalsCallback_Parcel + 61;
        IEngagementSignalsCallbackStub = i7 % 128;
        int i8 = i7 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001b A[PHI: r2
      0x001b: PHI (r2v3 br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter) = 
      (r2v2 br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter)
      (r2v5 br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter)
     binds: [B:33:0x0019, B:30:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAdapter(br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallback_Parcel
            int r2 = r1 + 39
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallbackStub = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L17
            br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r2 = r11.adapter
            r4 = 52
            int r4 = r4 / r3
            if (r2 == 0) goto L36
            goto L1b
        L17:
            br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r2 = r11.adapter
            if (r2 == 0) goto L36
        L1b:
            int r1 = r1 + 47
            int r4 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallbackStub = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L2f
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1 r1 = r11.IEngagementSignalsCallbackStub
            android.database.DataSetObserver r1 = (android.database.DataSetObserver) r1
            r2.IsEnabledMessageCompanion(r1)
            r1 = 77
            int r1 = r1 / r3
            goto L36
        L2f:
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1 r1 = r11.IEngagementSignalsCallbackStub
            android.database.DataSetObserver r1 = (android.database.DataSetObserver) r1
            r2.IsEnabledMessageCompanion(r1)
        L36:
            r11.adapter = r12
            if (r12 == 0) goto L54
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallbackStub
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallback_Parcel = r2
            int r1 = r1 % r0
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1 r0 = r11.IEngagementSignalsCallbackStub
            if (r1 != 0) goto L4d
            android.database.DataSetObserver r0 = (android.database.DataSetObserver) r0
            r12.ColorUtils(r0)
            goto L54
        L4d:
            android.database.DataSetObserver r0 = (android.database.DataSetObserver) r0
            r12.ColorUtils(r0)
            r12 = 0
            throw r12
        L54:
            r11.IEngagementSignalsCallbackDefault()
            br.com.xpinc.stock.widget.xpviewcomponents.chart.animation.ChartAnimator r12 = r11.chartAnimator
            if (r12 == 0) goto L79
            r12 = 1
            java.lang.Object[] r10 = new java.lang.Object[r12]
            r10[r3] = r11
            int r4 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r9 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r6 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r7 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            r8 = 689781670(0x291d3ba6, float:3.491274E-14)
            r5 = -689781662(0xffffffffd6e2c462, float:-1.2466654E14)
            FlutterError(r4, r5, r6, r7, r8, r9, r10)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.setAdapter(br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter):void");
    }

    public final void setScrubLinePosition(Integer num) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel;
        int i3 = i2 + 69;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            this.scrubLinePosition = num;
            int i4 = 65 / 0;
            if (num == null) {
                return;
            }
        } else {
            this.scrubLinePosition = num;
            if (num == null) {
                return;
            }
        }
        int i5 = i2 + 33;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        int iIntValue = num.intValue();
        if (iIntValue >= 0) {
            int i7 = IEngagementSignalsCallbackStub + 25;
            IEngagementSignalsCallback_Parcel = i7 % 128;
            int i8 = i7 % 2;
            if (iIntValue < this.xPoints.size()) {
                FlutterError(this.xPoints.get(iIntValue).floatValue());
                int i9 = IEngagementSignalsCallbackStub + 15;
                IEngagementSignalsCallback_Parcel = i9 % 128;
                int i10 = i9 % 2;
            }
        }
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.ICustomTabsService_Parcel;
        if (scrubGestureDetector != null) {
            int i2 = IEngagementSignalsCallbackStub + 105;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            scrubGestureDetector.IsEnabledMessage(z);
        }
        this.CoroutineDebuggingKt.reset();
        setClipAmountValue(1.0f);
        invalidate();
        int i4 = IEngagementSignalsCallbackStub + 119;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnimationDelay(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback_Parcel + 117;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            this.animationDelay = i;
            invalidate();
        } else {
            this.animationDelay = i;
            invalidate();
            throw null;
        }
    }

    public final Path ICustomTabsService() {
        int i = 2 % 2;
        Path path = new Path(this.ICustomTabsCallback);
        int i2 = IEngagementSignalsCallback_Parcel + 85;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        return path;
    }

    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 49;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            this.IsEnabledMessage = i;
            invalidate();
        } else {
            this.IsEnabledMessage = i;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        lineChartView.ToggleMessage = fFloatValue;
        if (fFloatValue == 0.0f) {
            int i2 = IEngagementSignalsCallbackStub + 91;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            lineChartView.IsEnabledMessageCompanion.setPathEffect(null);
        } else {
            lineChartView.IsEnabledMessageCompanion.setPathEffect(new CornerPathEffect(lineChartView.ToggleMessage));
        }
        lineChartView.invalidate();
        int i4 = IEngagementSignalsCallbackStub + 19;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return null;
    }

    public final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 7;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f;
        this.WakelockPlusApiCompanion.setStrokeWidth(f);
        this.Messages_gKt.setStrokeWidth(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        invalidate();
        int i4 = IEngagementSignalsCallback_Parcel + 47;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 89;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            IEngagementSignalsCallbackDefault();
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            IEngagementSignalsCallbackDefault();
            throw null;
        }
    }

    protected final Float WakelockPlusApiCompanioncodec2() {
        float fIsEnabledMessageCompanion;
        float height;
        int i = 2 % 2;
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i2 == 0) {
            int i3 = IEngagementSignalsCallback_Parcel + 5;
            IEngagementSignalsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        int i5 = IEngagementSignalsCallback_Parcel;
        int i6 = i5 + 105;
        IEngagementSignalsCallbackStub = i6 % 128;
        if (i6 % 2 != 0 ? i2 == 1 : i2 == 0) {
            return Float.valueOf(getPaddingTop());
        }
        if (i2 == 2) {
            return Float.valueOf(getHeight() - getPaddingBottom());
        }
        int i7 = i5 + 47;
        int i8 = i7 % 128;
        IEngagementSignalsCallbackStub = i8;
        if (i7 % 2 != 0 ? i2 != 3 : i2 != 2) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "Unknown fill-type: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            throw new IllegalStateException(str);
        }
        int i9 = i8 + 45;
        IEngagementSignalsCallback_Parcel = i9 % 128;
        if (i9 % 2 != 0) {
            ScaleHelper scaleHelper = this.ICustomTabsServiceDefault;
            Intrinsics.checkNotNull(scaleHelper);
            fIsEnabledMessageCompanion = scaleHelper.IsEnabledMessageCompanion(1.0f);
            height = getHeight() / getPaddingBottom();
        } else {
            ScaleHelper scaleHelper2 = this.ICustomTabsServiceDefault;
            Intrinsics.checkNotNull(scaleHelper2);
            fIsEnabledMessageCompanion = scaleHelper2.IsEnabledMessageCompanion(0.0f);
            height = getHeight() - getPaddingBottom();
        }
        return Float.valueOf(Math.min(fIsEnabledMessageCompanion, height));
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 87;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsFill = lineChartView.isFill();
        int i4 = IEngagementSignalsCallback_Parcel + 97;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zIsFill);
        }
        throw null;
    }

    private final Animator IEngagementSignalsCallback() {
        int i = 2 % 2;
        ChartAnimator chartAnimator = this.chartAnimator;
        Animator animatorFlutterError = null;
        if (chartAnimator != null) {
            int i2 = IEngagementSignalsCallbackStub + 67;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNull(chartAnimator);
            if (i3 != 0) {
                chartAnimator.FlutterError(this);
                throw null;
            }
            animatorFlutterError = chartAnimator.FlutterError(this);
        }
        int i4 = IEngagementSignalsCallbackStub + 9;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
        return animatorFlutterError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1] */
    public LineChartView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.ColorUtilsCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(0);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.Messages_gKt = new Paint(1);
        this.WakelockPlusApi = new Paint(1);
        this.ICustomTabsCallbackDefault = new Path();
        this.ICustomTabsCallback = new Path();
        this._CREATION = new Path();
        this.CoroutineDebuggingKt = new Path();
        this.ICustomTabsCallback_Parcel = new Path();
        this.ICustomTabsService = new RectF();
        this.IEngagementSignalsCallbackDefault = 1.0f;
        this.IEngagementSignalsCallback = new RectF();
        this.ICustomTabsServiceStub = new RectF();
        this.ICustomTabsServiceStubProxy = -1;
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.IEngagementSignalsCallbackStubProxy = new CompositeDisposable();
        this.IEngagementSignalsCallbackStub = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    LineChartView.FlutterError(WebSocketReader.ColorUtils(), -979318686, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 979318693, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                    if (this.IsEnabledMessage.getChartAnimator() != null) {
                        LineChartView.FlutterError(WebSocketReader.ColorUtils(), -689781662, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 689781670, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                        int i3 = ColorUtils + 75;
                        ColorUtilsCompanion = i3 % 128;
                        if (i3 % 2 == 0) {
                            int i4 = 2 / 4;
                            return;
                        }
                        return;
                    }
                    return;
                }
                super.onChanged();
                LineChartView.FlutterError(WebSocketReader.ColorUtils(), -979318686, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 979318693, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                this.IsEnabledMessage.getChartAnimator();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 35;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    super.onInvalidated();
                    this.IsEnabledMessage.ColorUtils();
                    int i3 = 36 / 0;
                } else {
                    super.onInvalidated();
                    this.IsEnabledMessage.ColorUtils();
                }
            }
        };
        FlutterError(context, null, R.attr.FlutterError, R.style.FlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1] */
    public LineChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.ColorUtilsCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(0);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.Messages_gKt = new Paint(1);
        this.WakelockPlusApi = new Paint(1);
        this.ICustomTabsCallbackDefault = new Path();
        this.ICustomTabsCallback = new Path();
        this._CREATION = new Path();
        this.CoroutineDebuggingKt = new Path();
        this.ICustomTabsCallback_Parcel = new Path();
        this.ICustomTabsService = new RectF();
        this.IEngagementSignalsCallbackDefault = 1.0f;
        this.IEngagementSignalsCallback = new RectF();
        this.ICustomTabsServiceStub = new RectF();
        this.ICustomTabsServiceStubProxy = -1;
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.IEngagementSignalsCallbackStubProxy = new CompositeDisposable();
        this.IEngagementSignalsCallbackStub = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    LineChartView.FlutterError(WebSocketReader.ColorUtils(), -979318686, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 979318693, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                    if (this.IsEnabledMessage.getChartAnimator() != null) {
                        LineChartView.FlutterError(WebSocketReader.ColorUtils(), -689781662, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 689781670, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                        int i3 = ColorUtils + 75;
                        ColorUtilsCompanion = i3 % 128;
                        if (i3 % 2 == 0) {
                            int i4 = 2 / 4;
                            return;
                        }
                        return;
                    }
                    return;
                }
                super.onChanged();
                LineChartView.FlutterError(WebSocketReader.ColorUtils(), -979318686, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 979318693, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                this.IsEnabledMessage.getChartAnimator();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = ColorUtils + 35;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    super.onInvalidated();
                    this.IsEnabledMessage.ColorUtils();
                    int i3 = 36 / 0;
                } else {
                    super.onInvalidated();
                    this.IsEnabledMessage.ColorUtils();
                }
            }
        };
        FlutterError(context, attributeSet, R.attr.FlutterError, R.style.FlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1] */
    public LineChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.ColorUtilsCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(0);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.Messages_gKt = new Paint(1);
        this.WakelockPlusApi = new Paint(1);
        this.ICustomTabsCallbackDefault = new Path();
        this.ICustomTabsCallback = new Path();
        this._CREATION = new Path();
        this.CoroutineDebuggingKt = new Path();
        this.ICustomTabsCallback_Parcel = new Path();
        this.ICustomTabsService = new RectF();
        this.IEngagementSignalsCallbackDefault = 1.0f;
        this.IEngagementSignalsCallback = new RectF();
        this.ICustomTabsServiceStub = new RectF();
        this.ICustomTabsServiceStubProxy = -1;
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.IEngagementSignalsCallbackStubProxy = new CompositeDisposable();
        this.IEngagementSignalsCallbackStub = new DataSetObserver() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$dataSetObserver$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 119;
                ColorUtilsCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    super.onChanged();
                    LineChartView.FlutterError(WebSocketReader.ColorUtils(), -979318686, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 979318693, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                    if (this.IsEnabledMessage.getChartAnimator() != null) {
                        LineChartView.FlutterError(WebSocketReader.ColorUtils(), -689781662, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 689781670, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                        int i3 = ColorUtils + 75;
                        ColorUtilsCompanion = i3 % 128;
                        if (i3 % 2 == 0) {
                            int i4 = 2 / 4;
                            return;
                        }
                        return;
                    }
                    return;
                }
                super.onChanged();
                LineChartView.FlutterError(WebSocketReader.ColorUtils(), -979318686, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 979318693, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage});
                this.IsEnabledMessage.getChartAnimator();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 35;
                ColorUtilsCompanion = i22 % 128;
                if (i22 % 2 == 0) {
                    super.onInvalidated();
                    this.IsEnabledMessage.ColorUtils();
                    int i3 = 36 / 0;
                } else {
                    super.onInvalidated();
                    this.IsEnabledMessage.ColorUtils();
                }
            }
        };
        FlutterError(context, attributeSet, i, R.style.FlutterError);
    }

    private final void FlutterError(Context p0, AttributeSet p1, int p2, int p3) {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback_Parcel + 93;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, p2, p3);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi24, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        setScrubLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallback, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        setUnderLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompat1, -7829368));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControls, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        setLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompat, 0.0f));
        FlutterError(WebSocketReader.ColorUtils(), -465035200, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 465035206, WebSocketReader.ColorUtils(), new Object[]{this, Float.valueOf(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0.0f))});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatTransportControlsApi21, false);
        int i5 = R.styleable.MediaControllerCompatTransportControlsApi29;
        if (z) {
            int i6 = IEngagementSignalsCallbackStub + 57;
            IEngagementSignalsCallback_Parcel = i6 % 128;
            i = i6 % 2 != 0 ? 3 : 2;
        } else {
            i = 0;
        }
        FlutterError(typedArrayObtainStyledAttributes.getInt(i5, i));
        FlutterError(WebSocketReader.ColorUtils(), 1774040388, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1774040384, WebSocketReader.ColorUtils(), new Object[]{this, Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatTransportControlsBase, false))});
        setBaseLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        setBaseLineUnderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatPlaybackInfo, 0.0f));
        setScrubEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatTransportControlsApi23, true));
        setScrubLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallback, ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.WakelockPlusApiCompanion)));
        setScrubLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, this.lineWidth));
        setAnimationDelay(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatMediaControllerImplApi21, false);
        typedArrayObtainStyledAttributes.recycle();
        this.IsEnabledMessageCompanion.setStyle(Paint.Style.STROKE);
        this.IsEnabledMessageCompanion.setColor(this.lineColor);
        this.IsEnabledMessageCompanion.setStrokeWidth(this.lineWidth);
        this.IsEnabledMessageCompanion.setStrokeMiter(2.0f);
        this.IsEnabledMessageCompanion.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint = new Paint(this.IsEnabledMessageCompanion);
        this.ColorUtilsCompanion = paint;
        paint.setStrokeWidth(2.0f);
        this.ColorUtilsCompanion.setColor(this.underLineColor);
        this.IsEnabledMessageCompanion.setPathEffect(new CornerPathEffect(0.0f));
        this.ColorUtilsCompanion.setPathEffect(new CornerPathEffect(0.0f));
        this.WakelockPlusApiCompanion.setStyle(Paint.Style.STROKE);
        this.WakelockPlusApiCompanion.setColor(this.baseLineColor);
        this.WakelockPlusApiCompanion.setStrokeWidth(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.WakelockPlusApiCompanion.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
        this.Messages_gKt.setStyle(Paint.Style.STROKE);
        this.Messages_gKt.setColor(this.baseLineUnderColor);
        this.Messages_gKt.setStrokeWidth(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.Messages_gKt.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
        this.WakelockPlusApi.setStyle(Paint.Style.STROKE);
        this.WakelockPlusApi.setStrokeWidth(this.scrubLineWidth);
        this.WakelockPlusApi.setColor(this.scrubLineColor);
        this.WakelockPlusApi.setStrokeCap(Paint.Cap.ROUND);
        new Handler();
        ViewConfiguration.get(p0).getScaledTouchSlop();
        ICustomTabsServiceStubProxy();
        this.xPoints = new ArrayList();
        this.yPoints = new ArrayList();
        if (isInEditMode()) {
            setAdapter(new SimpleChartAdapter() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView$init$1
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
                private final float[] FlutterError = {68.0f, 22.0f, 31.0f, 57.0f, 35.0f, 79.0f, 86.0f, 47.0f, 34.0f, 55.0f, 80.0f, 72.0f, 99.0f, 66.0f, 47.0f, 42.0f, 56.0f, 64.0f, 66.0f, 80.0f, 97.0f, 10.0f, 43.0f, 12.0f, 25.0f, 71.0f, 47.0f, 73.0f, 49.0f, 36.0f};

                @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
                public final int IsEnabledMessageCompanion() {
                    int i7 = 2 % 2;
                    int i8 = ColorUtilsCompanion;
                    int i9 = i8 + 5;
                    IsEnabledMessage = i9 % 128;
                    int i10 = i9 % 2;
                    int length = this.FlutterError.length;
                    int i11 = i8 + 63;
                    IsEnabledMessage = i11 % 128;
                    int i12 = i11 % 2;
                    return length;
                }

                @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
                public final float IsEnabledMessage(int p02) {
                    int i7 = 2 % 2;
                    int i8 = ColorUtilsCompanion;
                    int i9 = i8 + 65;
                    IsEnabledMessage = i9 % 128;
                    int i10 = i9 % 2;
                    float f = this.FlutterError[p02];
                    int i11 = i8 + 111;
                    IsEnabledMessage = i11 % 128;
                    int i12 = i11 % 2;
                    return f;
                }
            });
        }
        if (z2) {
            this.chartAnimator = new LineChartAnimator();
        }
    }

    private final void IPostMessageService() {
        int i = 2 % 2;
        Object obj = null;
        if (!isFill()) {
            int i2 = IEngagementSignalsCallback_Parcel + 11;
            IEngagementSignalsCallbackStub = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        if (!this.WakelockPlusApiCodec) {
            int i3 = IEngagementSignalsCallback_Parcel + 5;
            IEngagementSignalsCallbackStub = i3 % 128;
            if (i3 % 2 != 0) {
                this.ToggleMessageCompanion.setColor(this.IsEnabledMessage);
                return;
            } else {
                this.ToggleMessageCompanion.setColor(this.IsEnabledMessage);
                int i4 = 61 / 0;
                return;
            }
        }
        float height = getHeight();
        int i5 = this.IsEnabledMessage;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        this.ToggleMessageCompanion.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, height, i5, br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context, R.color.WakelockPlusApiCompanionExternalSyntheticLambda0), Shader.TileMode.MIRROR));
        int i6 = IEngagementSignalsCallbackStub + 81;
        IEngagementSignalsCallback_Parcel = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop(), 0L, 8, null);
        this.ICustomTabsService_Parcel = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(this.isScrubEnabled);
        setOnTouchListener(this.ICustomTabsService_Parcel);
        int i2 = IEngagementSignalsCallbackStub + 57;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.view.View
    public void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 43;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            super.onSizeChanged(p0, p1, p2, p3);
            IEngagementSignalsCallbackStub();
            IEngagementSignalsCallbackDefault();
            int i3 = IEngagementSignalsCallbackStub + 115;
            IEngagementSignalsCallback_Parcel = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onSizeChanged(p0, p1, p2, p3);
        IEngagementSignalsCallbackStub();
        IEngagementSignalsCallbackDefault();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        if (this.adapter == null || getWidth() == 0) {
            return;
        }
        int i2 = IEngagementSignalsCallbackStub + 81;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        if (getHeight() != 0) {
            SimpleChartAdapter simpleChartAdapter = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter);
            if (simpleChartAdapter.IsEnabledMessageCompanion() < 2) {
                ColorUtils();
                return;
            }
            SimpleChartAdapter simpleChartAdapter2 = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter2);
            int i4 = 0;
            this.ICustomTabsServiceDefault = new ScaleHelper(simpleChartAdapter2, this.ICustomTabsService, this.lineWidth, ((Boolean) FlutterError(WebSocketReader.ColorUtils(), -1956533706, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1956533708, WebSocketReader.ColorUtils(), new Object[]{this})).booleanValue());
            this.xPoints.clear();
            this.yPoints.clear();
            this.ICustomTabsCallback.reset();
            this.ICustomTabsCallback_Parcel.reset();
            SimpleChartAdapter simpleChartAdapter3 = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter3);
            int iIsEnabledMessageCompanion = simpleChartAdapter3.IsEnabledMessageCompanion();
            while (i4 < iIsEnabledMessageCompanion) {
                SimpleChartAdapter simpleChartAdapter4 = this.adapter;
                Intrinsics.checkNotNull(simpleChartAdapter4);
                if (i4 < simpleChartAdapter4.IsEnabledMessageCompanion()) {
                    ScaleHelper scaleHelper = this.ICustomTabsServiceDefault;
                    Intrinsics.checkNotNull(scaleHelper);
                    Intrinsics.checkNotNull(this.adapter);
                    float fFlutterError = scaleHelper.FlutterError(SimpleChartAdapter.ColorUtils(i4));
                    ScaleHelper scaleHelper2 = this.ICustomTabsServiceDefault;
                    Intrinsics.checkNotNull(scaleHelper2);
                    SimpleChartAdapter simpleChartAdapter5 = this.adapter;
                    Intrinsics.checkNotNull(simpleChartAdapter5);
                    float fIsEnabledMessageCompanion = scaleHelper2.IsEnabledMessageCompanion(simpleChartAdapter5.IsEnabledMessage(i4));
                    this.xPoints.add(Float.valueOf(fFlutterError));
                    this.yPoints.add(Float.valueOf(fIsEnabledMessageCompanion));
                    if (i4 == 0) {
                        this.ICustomTabsCallback.moveTo(fFlutterError, fIsEnabledMessageCompanion);
                        if (isFill()) {
                            this.ICustomTabsCallback_Parcel.moveTo(fFlutterError, fIsEnabledMessageCompanion);
                        }
                    } else {
                        this.ICustomTabsCallback.lineTo(fFlutterError, fIsEnabledMessageCompanion);
                        if (!(!isFill())) {
                            this.ICustomTabsCallback_Parcel.lineTo(fFlutterError, fIsEnabledMessageCompanion);
                        }
                    }
                }
                i4++;
                int i5 = IEngagementSignalsCallbackStub + 91;
                IEngagementSignalsCallback_Parcel = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 / 4;
                }
            }
            Float fWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
            if (fWakelockPlusApiCompanioncodec2 != null) {
                int i7 = IEngagementSignalsCallback_Parcel + 69;
                IEngagementSignalsCallbackStub = i7 % 128;
                int i8 = i7 % 2;
                if (!isFill()) {
                    fWakelockPlusApiCompanioncodec2 = null;
                }
                if (fWakelockPlusApiCompanioncodec2 != null) {
                    int i9 = IEngagementSignalsCallbackStub + 45;
                    IEngagementSignalsCallback_Parcel = i9 % 128;
                    int i10 = i9 % 2;
                    float fFloatValue = fWakelockPlusApiCompanioncodec2.floatValue();
                    ScaleHelper scaleHelper3 = this.ICustomTabsServiceDefault;
                    Intrinsics.checkNotNull(scaleHelper3);
                    Intrinsics.checkNotNull(this.adapter);
                    float fFlutterError2 = scaleHelper3.FlutterError(r2.IsEnabledMessageCompanion() - 1);
                    Path path = this.ICustomTabsCallback_Parcel;
                    path.lineTo(fFlutterError2, fFloatValue);
                    path.lineTo(getPaddingStart(), fFloatValue);
                    path.close();
                }
            }
            this._CREATION.reset();
            SimpleChartAdapter simpleChartAdapter6 = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter6);
            if (simpleChartAdapter6.I_()) {
                ScaleHelper scaleHelper4 = this.ICustomTabsServiceDefault;
                Intrinsics.checkNotNull(scaleHelper4);
                SimpleChartAdapter simpleChartAdapter7 = this.adapter;
                Intrinsics.checkNotNull(simpleChartAdapter7);
                float fIsEnabledMessageCompanion2 = scaleHelper4.IsEnabledMessageCompanion(simpleChartAdapter7.H_());
                this._CREATION.moveTo(0.0f, fIsEnabledMessageCompanion2);
                this._CREATION.lineTo(getWidth(), fIsEnabledMessageCompanion2);
            }
            this.ICustomTabsCallbackDefault.reset();
            this.ICustomTabsCallbackDefault.addPath(this.ICustomTabsCallback);
            invalidate();
        }
    }

    public final void setAnimationPath(Path animationPath) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(animationPath, "");
        Path path = this.ICustomTabsCallbackDefault;
        path.reset();
        path.addPath(animationPath);
        path.rLineTo(0.0f, 0.0f);
        if (!(!isFill())) {
            int i2 = IEngagementSignalsCallbackStub + 83;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            Path path2 = this.ICustomTabsCallback_Parcel;
            path2.reset();
            path2.rLineTo(0.0f, 0.0f);
            int i4 = IEngagementSignalsCallback_Parcel + 41;
            IEngagementSignalsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
        }
        invalidate();
    }

    public final void FlutterError(float p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 31;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        float fColorUtilsCompanion = ColorUtilsCompanion(p0);
        this.FlutterError = fColorUtilsCompanion;
        this.CoroutineDebuggingKt.reset();
        this.CoroutineDebuggingKt.moveTo(fColorUtilsCompanion, getPaddingTop());
        this.CoroutineDebuggingKt.lineTo(fColorUtilsCompanion, getHeight() - getPaddingBottom());
        invalidate();
        int i4 = IEngagementSignalsCallback_Parcel + 77;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(float p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 111;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        float fColorUtilsCompanion = ColorUtilsCompanion(p0);
        this.FlutterError = fColorUtilsCompanion;
        this.CoroutineDebuggingKt.reset();
        this.CoroutineDebuggingKt.moveTo(fColorUtilsCompanion, getPaddingTop());
        this.CoroutineDebuggingKt.lineTo(fColorUtilsCompanion, getHeight() - getPaddingBottom());
        int i4 = IEngagementSignalsCallbackStub + 1;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHeight(int height) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 47;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = height;
            setLayoutParams(layoutParams);
            invalidate();
            int i3 = IEngagementSignalsCallback_Parcel + 89;
            IEngagementSignalsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        layoutParams2.height = height;
        setLayoutParams(layoutParams2);
        invalidate();
        throw null;
    }

    private final float ColorUtilsCompanion(float p0) {
        int i = 2 % 2;
        float f = this.scrubLineWidth / 2.0f;
        float paddingStart = getPaddingStart() + f;
        if (p0 < paddingStart) {
            int i2 = IEngagementSignalsCallbackStub + 125;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            return paddingStart;
        }
        float width = (getWidth() - getPaddingEnd()) - f;
        if (p0 <= width) {
            return p0;
        }
        int i4 = IEngagementSignalsCallbackStub + 63;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return width;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    public void setPadding(int i, int top, int i2, int bottom) {
        int i3 = 2 % 2;
        int i4 = IEngagementSignalsCallback_Parcel + 15;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            super.setPadding(i, top, i2, bottom);
            IEngagementSignalsCallbackStub();
            IEngagementSignalsCallbackDefault();
            int i5 = 1 / 0;
        } else {
            super.setPadding(i, top, i2, bottom);
            IEngagementSignalsCallbackStub();
            IEngagementSignalsCallbackDefault();
        }
        int i6 = IEngagementSignalsCallbackStub + 103;
        IEngagementSignalsCallback_Parcel = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 67;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        if (isFill()) {
            IPostMessageService();
            p0.drawPath(this.ICustomTabsCallback_Parcel, this.ToggleMessageCompanion);
        }
        if (this.IEngagementSignalsCallbackDefault < 1.0f) {
            if (this.isScrubInverted) {
                int i4 = IEngagementSignalsCallback_Parcel + 57;
                IEngagementSignalsCallbackStub = i4 % 128;
                int i5 = i4 % 2;
                p0.save();
                p0.clipRect(this.IEngagementSignalsCallback);
                p0.drawPath(this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion);
                p0.drawPath(this._CREATION, this.Messages_gKt);
                p0.restore();
                p0.clipRect(this.ICustomTabsServiceStub);
            } else {
                p0.save();
                p0.clipRect(this.ICustomTabsServiceStub);
                p0.drawPath(this.ICustomTabsCallbackDefault, this.ColorUtilsCompanion);
                p0.drawPath(this._CREATION, this.Messages_gKt);
                p0.restore();
                p0.clipRect(this.IEngagementSignalsCallback);
            }
        }
        Integer num = this.scrubLinePosition;
        if (num != null) {
            int i6 = IEngagementSignalsCallbackStub + 107;
            IEngagementSignalsCallback_Parcel = i6 % 128;
            if (i6 % 2 != 0) {
                num.intValue();
                throw null;
            }
            int iIntValue = num.intValue();
            if (iIntValue < 0 || iIntValue >= this.xPoints.size() || this.isScrubEnabled) {
                num = null;
            }
            if (num != null) {
                ColorUtils(this.xPoints.get(num.intValue()).floatValue());
                int i7 = IEngagementSignalsCallbackStub + 21;
                IEngagementSignalsCallback_Parcel = i7 % 128;
                int i8 = i7 % 2;
            }
        }
        p0.drawPath(this.ICustomTabsCallbackDefault, this.IsEnabledMessageCompanion);
        p0.drawPath(this._CREATION, this.WakelockPlusApiCompanion);
        p0.drawPath(this.CoroutineDebuggingKt, this.WakelockPlusApi);
    }

    public final void setClipAmountValue(float amount) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 61;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallbackDefault = Math.max(0.0f, Math.min(1.0f, amount));
        this.IEngagementSignalsCallback.right = this.ICustomTabsService.right * this.IEngagementSignalsCallbackDefault;
        RectF rectF = this.ICustomTabsServiceStub;
        rectF.left = rectF.right * this.IEngagementSignalsCallbackDefault;
        invalidate();
        int i4 = IEngagementSignalsCallback_Parcel + 97;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(((LineChartView) objArr[0]).xPoints);
        int i2 = IEngagementSignalsCallback_Parcel + 69;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    public final List<Float> ICustomTabsService_Parcel() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(this.yPoints);
        int i2 = IEngagementSignalsCallbackStub + 37;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 105;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        Animator animator = lineChartView.ICustomTabsCallbackStubProxy;
        if (animator != null) {
            int i5 = i3 + 53;
            IEngagementSignalsCallbackStub = i5 % 128;
            if (i5 % 2 == 0) {
                animator.cancel();
                int i6 = 75 / 0;
            } else {
                animator.cancel();
            }
            int i7 = IEngagementSignalsCallbackStub + 115;
            IEngagementSignalsCallback_Parcel = i7 % 128;
            int i8 = i7 % 2;
        }
        Animator animatorIEngagementSignalsCallback = lineChartView.IEngagementSignalsCallback();
        lineChartView.ICustomTabsCallbackStubProxy = animatorIEngagementSignalsCallback;
        if (animatorIEngagementSignalsCallback != null) {
            int i9 = IEngagementSignalsCallback_Parcel + 19;
            IEngagementSignalsCallbackStub = i9 % 128;
            if (i9 % 2 == 0) {
                animatorIEngagementSignalsCallback.start();
                throw null;
            }
            animatorIEngagementSignalsCallback.start();
        }
        int i10 = IEngagementSignalsCallback_Parcel + 21;
        IEngagementSignalsCallbackStub = i10 % 128;
        int i11 = i10 % 2;
        return null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 117;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsServiceDefault = null;
        this.ICustomTabsCallbackDefault.reset();
        this.ICustomTabsCallback_Parcel.reset();
        this.ICustomTabsCallback.reset();
        this._CREATION.reset();
        invalidate();
        int i4 = IEngagementSignalsCallback_Parcel + 59;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public int getPaddingStart() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 35;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int paddingStart = super.getPaddingStart();
        int i4 = IEngagementSignalsCallback_Parcel + 7;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return paddingStart;
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 109;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int paddingEnd = super.getPaddingEnd();
        int i4 = IEngagementSignalsCallbackStub + 11;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return paddingEnd;
    }

    private void IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 1;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsService.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        this.IEngagementSignalsCallback.set(this.ICustomTabsService);
        this.ICustomTabsServiceStub.set(this.ICustomTabsService);
        setClipAmountValue(this.IEngagementSignalsCallbackDefault);
        int i4 = IEngagementSignalsCallbackStub + 93;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static int FlutterError(List<Float> p0, float p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            return iBinarySearch;
        }
        int i2 = (-1) - iBinarySearch;
        if (i2 == 0) {
            int i3 = IEngagementSignalsCallbackStub + 59;
            IEngagementSignalsCallback_Parcel = i3 % 128;
            int i4 = i3 % 2;
            return i2;
        }
        if (i2 != p0.size()) {
            int i5 = (-2) - iBinarySearch;
            if (p0.get(i2).floatValue() - p1 <= p1 - p0.get(i5).floatValue()) {
                return i2;
            }
            int i6 = IEngagementSignalsCallback_Parcel + 117;
            IEngagementSignalsCallbackStub = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }
        int i8 = IEngagementSignalsCallback_Parcel + 111;
        int i9 = i8 % 128;
        IEngagementSignalsCallbackStub = i9;
        int i10 = i8 % 2;
        int i11 = (-2) - iBinarySearch;
        int i12 = i9 + 85;
        IEngagementSignalsCallback_Parcel = i12 % 128;
        int i13 = i12 % 2;
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setIndexSelected(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallback_Parcel
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallbackStub = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 40
            int r1 = r1 / 0
            if (r5 < 0) goto L6f
            goto L17
        L15:
            if (r5 < 0) goto L6f
        L17:
            java.util.List<java.lang.Float> r1 = r4.xPoints
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L72
            java.lang.Integer r1 = r4.ICustomTabsServiceStubProxy
            if (r1 == 0) goto L41
            int r2 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallback_Parcel
            int r2 = r2 + 89
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallbackStub = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L39
            int r1 = r1.intValue()
            if (r5 == r1) goto L47
            goto L41
        L39:
            r1.intValue()
            r5 = 0
            r5.hashCode()
            throw r5
        L41:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r4.ICustomTabsServiceStubProxy = r1
        L47:
            java.util.List<java.lang.Float> r1 = r4.xPoints
            java.lang.Object r1 = r1.get(r5)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r4.FlutterError(r1)
            boolean r1 = r4.clipOnScrub
            if (r1 == 0) goto L72
            java.util.List<java.lang.Float> r0 = r4.xPoints
            java.lang.Object r5 = r0.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            android.graphics.RectF r0 = r4.ICustomTabsService
            float r0 = r0.right
            float r5 = r5 / r0
            r4.setClipAmountValue(r5)
            return
        L6f:
            r4.ColorUtilsCompanion()
        L72:
            int r5 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallback_Parcel
            int r5 = r5 + 119
            int r1 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.IEngagementSignalsCallbackStub = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.setIndexSelected(int):void");
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public void FlutterError(float p0, float p1) {
        int i = 2 % 2;
        SimpleChartAdapter simpleChartAdapter = this.adapter;
        if (simpleChartAdapter != null) {
            Intrinsics.checkNotNull(simpleChartAdapter);
            if (simpleChartAdapter.IsEnabledMessageCompanion() != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                int iFlutterError = FlutterError(this.xPoints, p0);
                if (!this.xPoints.isEmpty()) {
                    int i2 = IEngagementSignalsCallbackStub + 27;
                    IEngagementSignalsCallback_Parcel = i2 % 128;
                    int i3 = i2 % 2;
                    OnScrubListener onScrubListener = this.scrubListener;
                    if (onScrubListener != null) {
                        onScrubListener.ColorUtilsCompanion(iFlutterError);
                    }
                    Integer num = this.ICustomTabsServiceStubProxy;
                    if (num == null || iFlutterError != num.intValue()) {
                        this.ICustomTabsServiceStubProxy = Integer.valueOf(iFlutterError);
                    }
                    FlutterError(this.xPoints.get(iFlutterError).floatValue());
                    if (this.clipOnScrub) {
                        int i4 = IEngagementSignalsCallback_Parcel + 105;
                        IEngagementSignalsCallbackStub = i4 % 128;
                        setClipAmountValue(i4 % 2 == 0 ? this.xPoints.get(iFlutterError).floatValue() + this.ICustomTabsService.right : this.xPoints.get(iFlutterError).floatValue() / this.ICustomTabsService.right);
                        int i5 = IEngagementSignalsCallbackStub + 39;
                        IEngagementSignalsCallback_Parcel = i5 % 128;
                        int i6 = i5 % 2;
                    }
                }
            }
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.ICustomTabsServiceStubProxy = -1;
        this.CoroutineDebuggingKt.reset();
        setClipAmountValue(1.0f);
        OnScrubEndListener onScrubEndListener = this.scrubEndListener;
        if (onScrubEndListener != null) {
            onScrubEndListener.ColorUtils();
            int i2 = IEngagementSignalsCallbackStub + 51;
            IEngagementSignalsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
        }
        OnScrubListener onScrubListener = this.scrubListener;
        if (onScrubListener != null) {
            onScrubListener.ColorUtilsCompanion(-1);
            int i4 = IEngagementSignalsCallbackStub + 95;
            IEngagementSignalsCallback_Parcel = i4 % 128;
            int i5 = i4 % 2;
        }
        invalidate();
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public void FlutterError() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 123;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        OnScrubStartListener onScrubStartListener = this.scrubStartListener;
        if (onScrubStartListener != null) {
            int i5 = i3 + 125;
            IEngagementSignalsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            onScrubStartListener.IsEnabledMessageCompanion();
            int i7 = IEngagementSignalsCallback_Parcel + 115;
            IEngagementSignalsCallbackStub = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 95;
        IEngagementSignalsCallbackStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onDetachedFromWindow();
            this.IEngagementSignalsCallbackStubProxy.ColorUtilsCompanion();
            int i3 = IEngagementSignalsCallback_Parcel + 103;
            IEngagementSignalsCallbackStub = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        super.onDetachedFromWindow();
        this.IEngagementSignalsCallbackStubProxy.ColorUtilsCompanion();
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0014J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0010J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u0017\u0010\u001aR\u0014\u0010\f\u001a\u00020\u001b8\u0004X\u0084D¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;", "p0", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;Z)V", "", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;[F)V", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;Ljava/lang/Integer;)V", "", "p2", "p3", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;[FLjava/lang/Double;Ljava/lang/Integer;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartView;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V", "", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @BindingAdapter({"lineChartColor"})
        @JvmStatic
        public static void ColorUtils(LineChartView p0, boolean p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 61;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (!p1) {
                Context context = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                p0.setLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context, R.color.ToggleMessageCompanion));
                Context context2 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                p0.setScrubLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context2, R.color.WakelockPlusApiCompanion));
                Context context3 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "");
                p0.setBaseLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context3, R.color.ToggleMessageCompanion));
                Context context4 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "");
                p0.setBaseLineUnderColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context4, R.color.WakelockPlusApiCompanion));
                Context context5 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "");
                p0.setUnderLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context5, R.color.WakelockPlusApiCompanion));
                return;
            }
            Context context6 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "");
            p0.setLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context6, R.color.ColorUtils));
            Context context7 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "");
            p0.setScrubLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context7, R.color.WakelockPlusApi));
            Context context8 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "");
            p0.setBaseLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context8, R.color.ColorUtils));
            Context context9 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "");
            p0.setBaseLineUnderColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context9, R.color.WakelockPlusApi));
            Context context10 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "");
            p0.setUnderLineColor(br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(context10, R.color.WakelockPlusApi));
            int i4 = IsEnabledMessageCompanion + 57;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 80 / 0;
            }
        }

        @BindingAdapter({"lineChartAdapterData"})
        @JvmStatic
        public static void FlutterError(LineChartView p0, float[] p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                SimpleChartAdapter adapter = p0.getAdapter();
                LineChartAdapter lineChartAdapter = null;
                if (!(!(adapter instanceof LineChartAdapter))) {
                    int i4 = IsEnabledMessageCompanion + 65;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        lineChartAdapter.hashCode();
                        throw null;
                    }
                    lineChartAdapter = (LineChartAdapter) adapter;
                }
                if (lineChartAdapter != null) {
                    lineChartAdapter.ColorUtils(p1);
                    int i5 = IsEnabledMessageCompanion + 55;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0036 A[PHI: r3 r4
          0x0036: PHI (r3v2 br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter) = 
          (r3v1 br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter)
          (r3v6 br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter)
         binds: [B:30:0x0034, B:27:0x0025] A[DONT_GENERATE, DONT_INLINE]
          0x0036: PHI (r4v3 int) = (r4v2 int), (r4v8 int) binds: [B:30:0x0034, B:27:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0048 A[PHI: r4
          0x0048: PHI (r4v6 int) = (r4v2 int), (r4v8 int) binds: [B:30:0x0034, B:27:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        @androidx.databinding.BindingAdapter({"maxLengthAdapterMaxLength"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void IsEnabledMessageCompanion(br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView r3, java.lang.Integer r4) {
            /*
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                if (r4 == 0) goto L5b
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.FlutterError
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L28
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r3 = r3.getAdapter()
                boolean r1 = r3 instanceof br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter
                r2 = 76
                int r2 = r2 / 0
                if (r1 == 0) goto L48
                goto L36
            L28:
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r3 = r3.getAdapter()
                boolean r1 = r3 instanceof br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter
                if (r1 == 0) goto L48
            L36:
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.FlutterError
                int r1 = r1 + 111
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter r3 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter) r3
                if (r1 != 0) goto L49
                r1 = 9
                int r1 = r1 / 0
                goto L49
            L48:
                r3 = 0
            L49:
                if (r3 == 0) goto L5b
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 55
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.FlutterError = r2
                int r1 = r1 % r0
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r3.ColorUtilsCompanion(r4)
            L5b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion(br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, java.lang.Integer):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0020  */
        @androidx.databinding.BindingAdapter(requireAll = false, value = {"maxLengthAdapterData", "maxLengthAdapterBaseLine", "indexSelected"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void IsEnabledMessageCompanion(br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView r5, float[] r6, java.lang.Double r7, java.lang.Integer r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.FlutterError
                int r1 = r1 + 57
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 0
                java.lang.String r3 = ""
                if (r1 != 0) goto L1b
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                r1 = 26
                int r1 = r1 / 0
                if (r6 == 0) goto L88
                goto L20
            L1b:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                if (r6 == 0) goto L88
            L20:
                if (r7 == 0) goto L88
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.FlutterError
                int r1 = r1 + 3
                int r4 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion = r4
                int r1 = r1 % r0
                if (r1 == 0) goto L63
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r1 = r5.getAdapter()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter r1 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter) r1
                r1.ColorUtils(r6)
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r6 = r5.getAdapter()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r3)
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter r6 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter) r6
                double r1 = r7.doubleValue()
                float r7 = (float) r1
                java.lang.Float r7 = java.lang.Float.valueOf(r7)
                r6.ColorUtilsCompanion(r7)
                if (r8 == 0) goto L98
                int r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion
                int r6 = r6 + 37
                int r7 = r6 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.FlutterError = r7
                int r6 = r6 % r0
                java.lang.Number r8 = (java.lang.Number) r8
                int r6 = r8.intValue()
                r5.setIndexSelected(r6)
                return
            L63:
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r8 = r5.getAdapter()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r3)
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter r8 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter) r8
                r8.ColorUtils(r6)
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r5 = r5.getAdapter()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r3)
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter r5 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter) r5
                double r6 = r7.doubleValue()
                float r6 = (float) r6
                java.lang.Float r6 = java.lang.Float.valueOf(r6)
                r5.ColorUtilsCompanion(r6)
                r2.hashCode()
                throw r2
            L88:
                br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter r5 = r5.getAdapter()
                boolean r6 = r5 instanceof br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter
                if (r6 == 0) goto L93
                r2 = r5
                br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter r2 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter) r2
            L93:
                if (r2 == 0) goto L98
                r2.WakelockPlusApi()
            L98:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView.Companion.IsEnabledMessageCompanion(br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView, float[], java.lang.Double, java.lang.Integer):void");
        }

        @BindingAdapter({"indexSelectedUnique"})
        @JvmStatic
        public static void ColorUtilsCompanion(LineChartView p0, Integer p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setIndexSelected(p1.intValue());
                int i3 = FlutterError + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        @BindingAdapter({"onScrubed"})
        @JvmStatic
        public static void IsEnabledMessage(LineChartView p0, OnScrubListener p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i3 = FlutterError + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                p0.setScrubListener(p1);
                int i5 = FlutterError + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }

        @BindingAdapter({"onScrubEnd"})
        @JvmStatic
        public static void IsEnabledMessage(LineChartView p0, OnScrubEndListener p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i3 = FlutterError + 43;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                p0.setScrubEndListener(p1);
                if (i4 == 0) {
                    throw null;
                }
            }
            int i5 = FlutterError + 115;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 41;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int i4 = lineChartView.IsEnabledMessage;
        if (i3 == 0) {
            return Integer.valueOf(i4);
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 83;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Integer num = lineChartView.ICustomTabsServiceStubProxy;
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        return num;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 101;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        lineChartView.ICustomTabsServiceStubProxy = num;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 63;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public final void setYPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 41;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.yPoints = list;
        int i4 = IEngagementSignalsCallbackStub + 1;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setXPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 21;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.xPoints = list;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(Paint paint) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 49;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(paint, "");
        this.ColorUtilsCompanion = paint;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
    }

    public final void setScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel;
        int i3 = i2 + 37;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.scrubStartListener = onScrubStartListener;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 21;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 59;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        this.scrubListener = onScrubListener;
        int i5 = i3 + 7;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
    }

    public final void setScrubLineChangeListener(ScrubLineChangeListener scrubLineChangeListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 87;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        this.scrubLineChangeListener = scrubLineChangeListener;
        int i5 = i3 + 87;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setScrubInverted(boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 81;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.isScrubInverted = z;
        int i5 = i2 + 123;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubIndexListener(OnScrubIndexChangeListener onScrubIndexChangeListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 49;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        this.scrubIndexListener = onScrubIndexChangeListener;
        int i5 = i3 + 11;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 69;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.scrubEndListener = onScrubEndListener;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 67;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    protected final void ColorUtilsCompanion(ScaleHelper scaleHelper) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 69;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        this.ICustomTabsServiceDefault = scaleHelper;
        int i5 = i3 + 87;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void FlutterError(Integer num) {
        FlutterError(WebSocketReader.ColorUtils(), 628605505, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -628605505, WebSocketReader.ColorUtils(), new Object[]{this, num});
    }

    private void IsEnabledMessageCompanion(boolean z) {
        FlutterError(WebSocketReader.ColorUtils(), 1774040388, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1774040384, WebSocketReader.ColorUtils(), new Object[]{this, Boolean.valueOf(z)});
    }

    public final void IsEnabledMessageCompanion(float f) {
        FlutterError(WebSocketReader.ColorUtils(), -465035200, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 465035206, WebSocketReader.ColorUtils(), new Object[]{this, Float.valueOf(f)});
    }

    public final void setClipOnScrub(boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 95;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        this.clipOnScrub = z;
        int i5 = i3 + 61;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setChartAnimator(ChartAnimator chartAnimator) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 121;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.chartAnimator = chartAnimator;
        int i5 = i2 + 95;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 89;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallbackStub = z;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
    }

    public final boolean isScrubInverted() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 59;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        boolean z = this.isScrubInverted;
        int i5 = i3 + 95;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean isScrubEnabled() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 125;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        boolean z = this.isScrubEnabled;
        int i5 = i3 + 19;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    protected final boolean ICustomTabsServiceStub() {
        return ((Boolean) FlutterError(WebSocketReader.ColorUtils(), -1956533706, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1956533708, WebSocketReader.ColorUtils(), new Object[]{this})).booleanValue();
    }

    public final List<Float> getYPoints() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 27;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.yPoints;
        }
        throw null;
    }

    public final List<Float> ICustomTabsCallbackStubProxy() {
        return (List) FlutterError(WebSocketReader.ColorUtils(), -2092646845, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 2092646848, WebSocketReader.ColorUtils(), new Object[]{this});
    }

    public final List<Float> getXPoints() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 99;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        List<Float> list = this.xPoints;
        int i5 = i3 + 17;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getUnderLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 31;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.underLineColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Paint ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 3;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Paint ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 63;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Paint paint = this.IsEnabledMessageCompanion;
        int i4 = i3 + 123;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return paint;
        }
        obj.hashCode();
        throw null;
    }

    protected final Paint ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 69;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = this.ToggleMessageCompanion;
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        return paint;
    }

    public final OnScrubStartListener getScrubStartListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 85;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        OnScrubStartListener onScrubStartListener = this.scrubStartListener;
        int i5 = i3 + 99;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return onScrubStartListener;
    }

    protected final RectF _CREATION() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 33;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ICustomTabsServiceStub;
        }
        throw null;
    }

    public final OnScrubListener getScrubListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 73;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        OnScrubListener onScrubListener = this.scrubListener;
        int i5 = i2 + 43;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return onScrubListener;
        }
        throw null;
    }

    public final float getScrubLineWidth() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel;
        int i3 = i2 + 11;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        float f = this.scrubLineWidth;
        int i5 = i2 + 89;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public final Integer getScrubLinePosition() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 15;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        Integer num = this.scrubLinePosition;
        int i5 = i3 + 107;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    protected final Path _BOUNDARY() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 101;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.CoroutineDebuggingKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final Paint CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 65;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Paint paint = this.WakelockPlusApi;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return paint;
    }

    public final int getScrubLineColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback_Parcel + 81;
        int i4 = i3 % 128;
        IEngagementSignalsCallbackStub = i4;
        if (i3 % 2 == 0) {
            i = this.scrubLineColor;
            int i5 = 67 / 0;
        } else {
            i = this.scrubLineColor;
        }
        int i6 = i4 + 77;
        IEngagementSignalsCallback_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final ScrubLineChangeListener getScrubLineChangeListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 107;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.scrubLineChangeListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OnScrubIndexChangeListener getScrubIndexListener() {
        OnScrubIndexChangeListener onScrubIndexChangeListener;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 9;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            onScrubIndexChangeListener = this.scrubIndexListener;
            int i4 = 30 / 0;
        } else {
            onScrubIndexChangeListener = this.scrubIndexListener;
        }
        int i5 = i2 + 81;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return onScrubIndexChangeListener;
    }

    public final OnScrubEndListener getScrubEndListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel;
        int i3 = i2 + 37;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        OnScrubEndListener onScrubEndListener = this.scrubEndListener;
        int i5 = i2 + 45;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return onScrubEndListener;
    }

    protected final ScaleHelper ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 77;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        ScaleHelper scaleHelper = this.ICustomTabsServiceDefault;
        int i5 = i3 + 95;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return scaleHelper;
    }

    protected final Path ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 63;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        Path path = this.ICustomTabsCallbackDefault;
        int i5 = i3 + 37;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return path;
    }

    public final float getLineWidth() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 43;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        float f = this.lineWidth;
        int i5 = i3 + 13;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 75;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        int i5 = this.lineColor;
        int i6 = i3 + 59;
        IEngagementSignalsCallback_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Integer WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return (Integer) FlutterError(WebSocketReader.ColorUtils(), 44406307, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -44406306, WebSocketReader.ColorUtils(), new Object[]{this});
    }

    protected final int ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 65;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i3 != 0) {
            int i5 = 99 / 0;
        }
        return i4;
    }

    protected final int WakelockPlusApiCodec() {
        return ((Integer) FlutterError(WebSocketReader.ColorUtils(), 1722086104, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1722086099, WebSocketReader.ColorUtils(), new Object[]{this})).intValue();
    }

    public final RectF WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel;
        int i3 = i2 + 61;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        RectF rectF = this.ICustomTabsService;
        int i5 = i2 + 93;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return rectF;
    }

    protected final RectF Messages_gKt() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 71;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IEngagementSignalsCallback;
        }
        throw null;
    }

    public final boolean getClipOnScrub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 9;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.clipOnScrub;
        int i4 = i3 + 15;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    protected final float ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 9;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IEngagementSignalsCallbackDefault;
        }
        throw null;
    }

    public final ChartAnimator getChartAnimator() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 99;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        ChartAnimator chartAnimator = this.chartAnimator;
        int i5 = i3 + 125;
        IEngagementSignalsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
        return chartAnimator;
    }

    protected final float ToggleMessage() {
        float f;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel;
        int i3 = i2 + 7;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i4 = 74 / 0;
        } else {
            f = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        int i5 = i2 + 61;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getBaseLineUnderColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 41;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.baseLineUnderColor;
        if (i3 == 0) {
            int i5 = 21 / 0;
        }
        return i4;
    }

    protected final Path WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 85;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Path path = this._CREATION;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return path;
    }

    protected final Paint WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 23;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Paint paint = this.WakelockPlusApiCompanion;
        int i4 = i2 + 49;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return paint;
    }

    public final int getBaseLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 71;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        int i4 = i2 % 2;
        int i5 = this.baseLineColor;
        int i6 = i3 + 41;
        IEngagementSignalsCallbackStub = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getAnimationDelay() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 47;
        int i3 = i2 % 128;
        IEngagementSignalsCallback_Parcel = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.animationDelay;
        int i5 = i3 + 107;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    protected final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 43;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.ICustomTabsCallbackStub;
        int i4 = i2 + 51;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final SimpleChartAdapter getAdapter() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 49;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SimpleChartAdapter simpleChartAdapter = this.adapter;
        int i4 = i2 + 39;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return simpleChartAdapter;
    }

    public final void IsEnabledMessage() {
        FlutterError(WebSocketReader.ColorUtils(), -689781662, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 689781670, WebSocketReader.ColorUtils(), new Object[]{this});
    }

    @BindingAdapter({"onScrubed"})
    @JvmStatic
    public static final void setOnScrubed(LineChartView lineChartView, OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 33;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(lineChartView, onScrubListener);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IEngagementSignalsCallback_Parcel + 15;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"onScrubEnd"})
    @JvmStatic
    public static final void setOnScrubEnd(LineChartView lineChartView, OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 125;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(lineChartView, onScrubEndListener);
        int i4 = IEngagementSignalsCallback_Parcel + 45;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"lineChartAdapterData"})
    @JvmStatic
    public static final void setMaxlengthAdapterMaxLength(LineChartView lineChartView, float[] fArr) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 113;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(lineChartView, fArr);
        int i4 = IEngagementSignalsCallbackStub + 123;
        IEngagementSignalsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"maxLengthAdapterMaxLength"})
    @JvmStatic
    public static final void setMaxlengthAdapterMaxLength(LineChartView lineChartView, Integer num) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 37;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(lineChartView, num);
        if (i3 != 0) {
            throw null;
        }
    }

    @BindingAdapter(requireAll = false, value = {"maxLengthAdapterData", "maxLengthAdapterBaseLine", "indexSelected"})
    @JvmStatic
    public static final void setMaxlengthAdapterData(LineChartView lineChartView, float[] fArr, Double d, Integer num) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 55;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(lineChartView, fArr, d, num);
        int i4 = IEngagementSignalsCallback_Parcel + 31;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
    }

    @BindingAdapter({"lineChartColor"})
    @JvmStatic
    public static final void setLineChartColor(LineChartView lineChartView, boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 63;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(lineChartView, z);
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
    }

    @BindingAdapter({"indexSelectedUnique"})
    @JvmStatic
    public static final void setIndexSelected(LineChartView lineChartView, Integer num) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 121;
        IEngagementSignalsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(lineChartView, num);
        int i4 = IEngagementSignalsCallback_Parcel + 67;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = ICustomTabsServiceStubProxy + 115;
        IPostMessageService = i % 128;
        if (i % 2 == 0) {
            int i2 = 61 / 0;
        }
    }
}
