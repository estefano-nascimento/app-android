package br.com.xp.components.chart.line;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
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
import br.com.xp.components.chart.adapter.MaxLengthChartAdapter;
import br.com.xp.components.chart.adapter.SimpleChartAdapter;
import br.com.xp.components.chart.animation.ChartAnimator;
import br.com.xp.components.chart.helper.ScaleHelper;
import br.com.xp.components.chart.helper.ScrubGestureDetector;
import br.com.xp.components.chart.listener.OnScrubEndListener;
import br.com.xp.components.chart.listener.OnScrubIndexChangeListener;
import br.com.xp.components.chart.listener.OnScrubListener;
import br.com.xp.components.chart.listener.OnScrubStartListener;
import br.com.xp.components.chart.listener.ScrubLineChangeListener;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import br.com.xpinc.finance.transference.ted.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 Ö\u00012\u00020\u00012\u00020\u0002:\u0002Ö\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J/\u0010\u0017\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0015\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001fH\u0004¢\u0006\u0004\b\u0012\u0010 J\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010 J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\n¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J/\u0010+\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0018J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020,H\u0014¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u001f¢\u0006\u0004\b0\u0010 J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f01¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\b\u0012\u0004\u0012\u00020\u001f01¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0011H\u0004¢\u0006\u0004\b5\u0010\u0015J\u000f\u00106\u001a\u00020\u0011H\u0004¢\u0006\u0004\b6\u0010\u0015J\u000f\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0011H\u0004¢\u0006\u0004\b:\u0010\u0015J%\u0010\u0012\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001f012\u0006\u0010\u000e\u001a\u00020\u001fH\u0004¢\u0006\u0004\b\u0012\u0010;J\u0015\u0010=\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\n¢\u0006\u0004\b=\u0010$J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010$J\u001f\u00105\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u001fH\u0016¢\u0006\u0004\b5\u0010 J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u0015J\u000f\u0010?\u001a\u00020\u0011H\u0014¢\u0006\u0004\b?\u0010\u0015R*\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u00108\"\u0004\bD\u0010$R*\u0010E\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010 R*\u0010J\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010B\u001a\u0004\bK\u00108\"\u0004\bL\u0010$R*\u0010M\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010B\u001a\u0004\bN\u00108\"\u0004\bO\u0010$R*\u0010P\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010B\u001a\u0004\bQ\u00108\"\u0004\bR\u0010$R*\u0010S\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010B\u001a\u0004\bT\u00108\"\u0004\bU\u0010$R*\u0010V\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010F\u001a\u0004\bW\u0010H\"\u0004\bX\u0010 R\u001c\u00105\u001a\u00020\u001f8\u0007@DX\u0087\f¢\u0006\f\n\u0004\bY\u0010F\u001a\u0004\bZ\u0010HR$\u0010]\u001a\u00020[2\u0006\u0010\\\u001a\u00020[8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R.\u0010b\u001a\u0004\u0018\u00010a2\b\u0010@\u001a\u0004\u0018\u00010a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR.\u0010h\u001a\u0004\u0018\u00010\n2\b\u0010@\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR*\u0010n\u001a\u00020[2\u0006\u0010@\u001a\u00020[8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bn\u0010^\"\u0004\bp\u0010`R*\u0010q\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010B\u001a\u0004\br\u00108\"\u0004\bs\u0010$R\u0011\u00106\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bt\u0010uR*\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0005@EX\u0085\u000e¢\u0006\u0012\n\u0004\bv\u0010B\u001a\u0004\bw\u00108\"\u0004\b\u0012\u0010$R\u001c\u0010>\u001a\u00020x8\u0005@DX\u0085\f¢\u0006\f\n\u0004\b2\u0010y\u001a\u0004\bz\u0010{R\"\u0010%\u001a\u00020x8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b|\u0010y\u001a\u0004\b}\u0010{\"\u0004\b6\u0010~R\u001c\u0010\u007f\u001a\u00020x8\u0005@DX\u0085\f¢\u0006\f\n\u0004\bt\u0010y\u001a\u0004\bY\u0010{R\u001e\u0010\u0080\u0001\u001a\u00020x8\u0005@DX\u0085\f¢\u0006\r\n\u0004\b%\u0010y\u001a\u0005\b\u0080\u0001\u0010{R\u0017\u0010\u0081\u0001\u001a\u00020x8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010yR\u001f\u0010\u0083\u0001\u001a\u00020x8\u0005@DX\u0085\f¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010y\u001a\u0005\b\u0082\u0001\u0010{R%\u0010!\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u001f8\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\b\u0084\u0001\u0010F\"\u0004\b6\u0010 R+\u0010w\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u001f8\u0005@EX\u0085\u000e¢\u0006\u0013\n\u0004\b!\u0010F\u001a\u0005\b\u0083\u0001\u0010H\"\u0004\b>\u0010 R-\u0010\u0086\u0001\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0005@EX\u0085\u000e¢\u0006\u0014\n\u0005\b\u0085\u0001\u0010B\u001a\u0005\b\u0086\u0001\u00108\"\u0004\b6\u0010$R\u0019\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001f8EX\u0084\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0087\u0001R\u0014\u0010v\u001a\u00020[8EX\u0084\u0004¢\u0006\u0006\u001a\u0004\b|\u0010^R&\u0010\u0085\u0001\u001a\u00020[2\u0006\u0010\r\u001a\u00020[8\u0004@EX\u0085\u000e¢\u0006\r\n\u0005\b\u0086\u0001\u0010o\"\u0004\b6\u0010`R\u001a\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008e\u0001\u001a\u00020\u001a8\u0005X\u0085\u0004¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b\u008c\u0001\u0010uR\u0016\u0010\u008f\u0001\u001a\u00020\u001a8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u008d\u0001R\u001c\u0010\u008c\u0001\u001a\u00020\u001a8\u0005X\u0085\u0004¢\u0006\r\n\u0005\b>\u0010\u008d\u0001\u001a\u0004\b!\u0010uR\u001d\u0010\u0082\u0001\u001a\u00020\u001a8\u0005X\u0085\u0004¢\u0006\u000e\n\u0005\b}\u0010\u008d\u0001\u001a\u0005\b\u008f\u0001\u0010uR\u0015\u0010Y\u001a\u00020\u001a8\u0004X\u0085\u0004¢\u0006\u0007\n\u0005\bZ\u0010\u008d\u0001R*\u0010Z\u001a\u0005\u0018\u00010\u0090\u00018\u0005@\u0005X\u0085\u000e¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0091\u0001\u001a\u0006\b\u008b\u0001\u0010\u0092\u0001\"\u0005\b%\u0010\u0093\u0001R\"\u0010z\u001a\u00020[8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b6\u0010o\u001a\u0004\b>\u0010^\"\u0004\b5\u0010`R\u001a\u0010t\u001a\u0005\u0018\u00010\u0088\u00018\u0004@\u0004X\u0085\f¢\u0006\u0007\n\u0005\b\u0012\u0010\u0094\u0001R\u001e\u0010}\u001a\u00030\u0095\u00018\u0005X\u0085\u0004¢\u0006\u000f\n\u0006\b\u0083\u0001\u0010\u0096\u0001\u001a\u0005\bv\u0010\u0097\u0001R\u001d\u00102\u001a\u00020\u001f8\u0005@\u0004X\u0085\f¢\u0006\r\n\u0005\b\u0080\u0001\u0010F\u001a\u0004\b\u007f\u0010HR \u0010\u0016\u001a\u00030\u0095\u00018\u0005@\u0004X\u0085\f¢\u0006\u000f\n\u0005\b\u007f\u0010\u0096\u0001\u001a\u0006\b\u0081\u0001\u0010\u0097\u0001R \u0010\u001e\u001a\u00030\u0095\u00018\u0005@\u0004X\u0085\f¢\u0006\u000f\n\u0005\bz\u0010\u0096\u0001\u001a\u0006\b\u008e\u0001\u0010\u0097\u0001R&\u00104\u001a\u0004\u0018\u00010\n8\u0005@\u0005X\u0085\u000e¢\u0006\u0014\n\u0005\b\u008e\u0001\u0010i\u001a\u0005\b\u0085\u0001\u0010k\"\u0004\b>\u0010mR&\u0010\u0098\u0001\u001a\u00020[8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010o\u001a\u0005\b\u0098\u0001\u0010^\"\u0005\b\u0099\u0001\u0010`R,\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R,\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R,\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R,\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R,\u0010·\u0001\u001a\u0005\u0018\u00010¶\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R,\u0010¾\u0001\u001a\u0005\u0018\u00010½\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R&\u0010Ä\u0001\u001a\u00020[8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\bÄ\u0001\u0010o\u001a\u0005\bÅ\u0001\u0010^\"\u0005\bÆ\u0001\u0010`R/\u0010È\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0Ç\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0005\bÊ\u0001\u00103\"\u0006\bË\u0001\u0010Ì\u0001R/\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0Ç\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\bÍ\u0001\u0010É\u0001\u001a\u0005\bÎ\u0001\u00103\"\u0006\bÏ\u0001\u0010Ì\u0001R\u001b\u0010|\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010Ñ\u0001R\u0017\u0010\u0014\u001a\u00030Ò\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010Ó\u0001R\u0017\u0010\u0089\u0001\u001a\u00030Ô\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bw\u0010Õ\u0001"}, d2 = {"Lbr/com/xp/components/chart/line/LineChartView;", "Landroid/view/View;", "Lbr/com/xp/components/chart/helper/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "IsEnabledMessage", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "IPostMessageServiceDefault", "()V", "ICustomTabsServiceStub", "onSizeChanged", "(IIII)V", "IEngagementSignalsCallbackStub", "Landroid/graphics/Path;", "animationPath", "setAnimationPath", "(Landroid/graphics/Path;)V", "ICustomTabsService_Parcel", "", "(F)V", "WakelockPlusApi", "height", "setHeight", "(I)V", "ColorUtils", "(F)F", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "amount", "setClipAmountValue", "", "IEngagementSignalsCallbackDefault", "()Ljava/util/List;", "ICustomTabsServiceStubProxy", "FlutterError", "ColorUtilsCompanion", "getPaddingStart", "()I", "getPaddingEnd", "IEngagementSignalsCallback_Parcel", "(Ljava/util/List;F)I", FirebaseAnalytics.Param.INDEX, "setIndexSelected", "IsEnabledMessageCompanion", "onDetachedFromWindow", "value", "lineColor", "I", "getLineColor", "setLineColor", "lineWidth", CoreConstants.Wrapper.Type.FLUTTER, "getLineWidth", "()F", "setLineWidth", "baseLineColor", "getBaseLineColor", "setBaseLineColor", "baseLineUnderColor", "getBaseLineUnderColor", "setBaseLineUnderColor", "scrubLineColor", "getScrubLineColor", "setScrubLineColor", "underLineColor", "getUnderLineColor", "setUnderLineColor", "scrubLineWidth", "getScrubLineWidth", "setScrubLineWidth", "ICustomTabsCallbackStubProxy", "ICustomTabsService", "", "fill", "isFill", "()Z", "setFill", "(Z)V", "Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;", "adapter", "Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;", "getAdapter", "()Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;", "setAdapter", "(Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;)V", "scrubLinePosition", "Ljava/lang/Integer;", "getScrubLinePosition", "()Ljava/lang/Integer;", "setScrubLinePosition", "(Ljava/lang/Integer;)V", "isScrubEnabled", "Z", "setScrubEnabled", "animationDelay", "getAnimationDelay", "setAnimationDelay", "ICustomTabsCallback_Parcel", "()Landroid/graphics/Path;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "ICustomTabsServiceDefault", "()Landroid/graphics/Paint;", "IEngagementSignalsCallback", "ICustomTabsCallbackStub", "(Landroid/graphics/Paint;)V", "ToggleMessage", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "_CREATION", "Messages_gKt", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "()Ljava/lang/Float;", "Landroid/animation/Animator;", "IEngagementSignalsCallbackStubProxy", "()Landroid/animation/Animator;", "ICustomTabsCallbackDefault", "CoroutineDebuggingKt", "Landroid/graphics/Path;", "_BOUNDARY", "ICustomTabsCallback", "Lbr/com/xp/components/chart/helper/ScaleHelper;", "Lbr/com/xp/components/chart/helper/ScaleHelper;", "()Lbr/com/xp/components/chart/helper/ScaleHelper;", "(Lbr/com/xp/components/chart/helper/ScaleHelper;)V", "Landroid/animation/Animator;", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "isScrubInverted", "setScrubInverted", "Lbr/com/xp/components/chart/animation/ChartAnimator;", "chartAnimator", "Lbr/com/xp/components/chart/animation/ChartAnimator;", "getChartAnimator", "()Lbr/com/xp/components/chart/animation/ChartAnimator;", "setChartAnimator", "(Lbr/com/xp/components/chart/animation/ChartAnimator;)V", "Lbr/com/xp/components/chart/listener/OnScrubListener;", "scrubListener", "Lbr/com/xp/components/chart/listener/OnScrubListener;", "getScrubListener", "()Lbr/com/xp/components/chart/listener/OnScrubListener;", "setScrubListener", "(Lbr/com/xp/components/chart/listener/OnScrubListener;)V", "Lbr/com/xp/components/chart/listener/ScrubLineChangeListener;", "scrubLineChangeListener", "Lbr/com/xp/components/chart/listener/ScrubLineChangeListener;", "getScrubLineChangeListener", "()Lbr/com/xp/components/chart/listener/ScrubLineChangeListener;", "setScrubLineChangeListener", "(Lbr/com/xp/components/chart/listener/ScrubLineChangeListener;)V", "Lbr/com/xp/components/chart/listener/OnScrubIndexChangeListener;", "scrubIndexListener", "Lbr/com/xp/components/chart/listener/OnScrubIndexChangeListener;", "getScrubIndexListener", "()Lbr/com/xp/components/chart/listener/OnScrubIndexChangeListener;", "setScrubIndexListener", "(Lbr/com/xp/components/chart/listener/OnScrubIndexChangeListener;)V", "Lbr/com/xp/components/chart/listener/OnScrubEndListener;", "scrubEndListener", "Lbr/com/xp/components/chart/listener/OnScrubEndListener;", "getScrubEndListener", "()Lbr/com/xp/components/chart/listener/OnScrubEndListener;", "setScrubEndListener", "(Lbr/com/xp/components/chart/listener/OnScrubEndListener;)V", "Lbr/com/xp/components/chart/listener/OnScrubStartListener;", "scrubStartListener", "Lbr/com/xp/components/chart/listener/OnScrubStartListener;", "getScrubStartListener", "()Lbr/com/xp/components/chart/listener/OnScrubStartListener;", "setScrubStartListener", "(Lbr/com/xp/components/chart/listener/OnScrubStartListener;)V", "clipOnScrub", "getClipOnScrub", "setClipOnScrub", "", "yPoints", "Ljava/util/List;", "getYPoints", "setYPoints", "(Ljava/util/List;)V", "xPoints", "getXPoints", "setXPoints", "Lbr/com/xp/components/chart/helper/ScrubGestureDetector;", "Lbr/com/xp/components/chart/helper/ScrubGestureDetector;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Lbr/com/xp/components/chart/line/LineChartView$dataSetObserver$1;", "Lbr/com/xp/components/chart/line/LineChartView$dataSetObserver$1;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LineChartView extends View implements ScrubGestureDetector.ScrubListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FlutterError = "Spark";
    private static int ICustomTabsServiceStubProxy = 0;
    private static int IEngagementSignalsCallbackStub = 0;
    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IPostMessageServiceDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Paint WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Path _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private ScaleHelper ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private ScrubGestureDetector IEngagementSignalsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Path _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy */
    private float FlutterError;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private Paint ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final Path ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private RectF ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final Path ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private Paint ToggleMessageCompanion;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private Paint ColorUtils;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    protected Animator ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Path CoroutineDebuggingKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RectF ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private RectF ICustomTabsServiceStub;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable IPostMessageServiceDefault;

    /* JADX INFO: renamed from: WakelockPlusApi */
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCodec */
    private float WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion */
    private float IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final LineChartView$dataSetObserver$1 IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private Integer ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private Paint Messages_gKt;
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

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i8 | i3));
        int i10 = ~i3;
        int i11 = i9 | (~(i10 | i2 | i4));
        int i12 = i2 | i4;
        int i13 = i10 | i12;
        int i14 = (~(i3 | i2)) | (~i12);
        int i15 = i2 + i4 + i6 + (1068639271 * i) + ((-1919980423) * i5);
        int i16 = i15 * i15;
        int i17 = (i2 * 982247175) + 1844138806 + (i4 * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (982246413 * i6) + (1533776379 * i) + (1016546853 * i5) + (i16 * (-1070530560));
        switch (((i2 * 1648758371) - 594280448) + (1648758371 * i4) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i6) + ((-1693188096) * i) + (611057664 * i5) + ((-810221568) * i16) + (i17 * i17 * 1708326912)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return IsEnabledMessageCompanion(objArr);
            case 6:
                LineChartView lineChartView = (LineChartView) objArr[0];
                int i18 = 2 % 2;
                int i19 = IEngagementSignalsCallbackStub + 11;
                int i20 = i19 % 128;
                IPostMessageServiceDefault = i20;
                int i21 = i19 % 2;
                Path path = lineChartView._BOUNDARY;
                int i22 = i20 + 13;
                IEngagementSignalsCallbackStub = i22 % 128;
                int i23 = i22 % 2;
                return path;
            case 7:
                return Messages_gKt(objArr);
            case 8:
                LineChartView lineChartView2 = (LineChartView) objArr[0];
                int i24 = 2 % 2;
                int i25 = IEngagementSignalsCallbackStub;
                int i26 = i25 + 35;
                IPostMessageServiceDefault = i26 % 128;
                int i27 = i26 % 2;
                float f = lineChartView2.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int i28 = i25 + 25;
                IPostMessageServiceDefault = i28 % 128;
                int i29 = i28 % 2;
                return Float.valueOf(f);
            default:
                LineChartView lineChartView3 = (LineChartView) objArr[0];
                Context context = (Context) objArr[1];
                AttributeSet attributeSet = (AttributeSet) objArr[2];
                int iIntValue = ((Number) objArr[3]).intValue();
                int iIntValue2 = ((Number) objArr[4]).intValue();
                int i30 = 2 % 2;
                int i31 = IPostMessageServiceDefault + 101;
                IEngagementSignalsCallbackStub = i31 % 128;
                int i32 = i31 % 2;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplBase, iIntValue, iIntValue2);
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
                lineChartView3.setLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaItem1, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
                lineChartView3.setScrubLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatSearchCallback, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
                lineChartView3.setUnderLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaDescriptionCompat, -7829368));
                lineChartView3.IsEnabledMessage(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
                lineChartView3.setLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatServiceBinderWrapper, 0.0f));
                lineChartView3.ColorUtilsCompanion(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1, 0.0f));
                lineChartView3.ColorUtilsCompanion(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection, !(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaBrowserServiceCallbackImpl, false) ^ true) ? 2 : 0));
                lineChartView3.ColorUtilsCompanion(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaItem, false));
                lineChartView3.setBaseLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplBase5, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
                lineChartView3.setBaseLineUnderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplBase3, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
                lineChartView3.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatMediaBrowserImplBase2, 0.0f));
                lineChartView3.setScrubEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatSubscription, true));
                lineChartView3.setScrubLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatSearchCallback, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
                lineChartView3.setScrubLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatSearchResultReceiver, lineChartView3.lineWidth));
                lineChartView3.setAnimationDelay(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatMediaBrowserImplBase4, 0));
                boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaBrowserImplBase6, false);
                typedArrayObtainStyledAttributes.recycle();
                lineChartView3.IsEnabledMessageCompanion.setStyle(Paint.Style.STROKE);
                lineChartView3.IsEnabledMessageCompanion.setColor(lineChartView3.lineColor);
                lineChartView3.IsEnabledMessageCompanion.setStrokeWidth(lineChartView3.lineWidth);
                lineChartView3.IsEnabledMessageCompanion.setStrokeMiter(2.0f);
                lineChartView3.IsEnabledMessageCompanion.setStrokeCap(Paint.Cap.SQUARE);
                Paint paint = new Paint(lineChartView3.IsEnabledMessageCompanion);
                lineChartView3.ColorUtils = paint;
                paint.setStrokeWidth(2.0f);
                lineChartView3.ColorUtils.setColor(lineChartView3.underLineColor);
                lineChartView3.IsEnabledMessageCompanion.setPathEffect(new CornerPathEffect(0.0f));
                lineChartView3.ColorUtils.setPathEffect(new CornerPathEffect(0.0f));
                lineChartView3.WakelockPlusApiCompanion.setStyle(Paint.Style.STROKE);
                lineChartView3.WakelockPlusApiCompanion.setColor(lineChartView3.baseLineColor);
                lineChartView3.WakelockPlusApiCompanion.setStrokeWidth(lineChartView3.WakelockPlusApiCompanionExternalSyntheticLambda1);
                lineChartView3.WakelockPlusApiCompanion.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
                lineChartView3.ToggleMessageCompanion.setStyle(Paint.Style.STROKE);
                lineChartView3.ToggleMessageCompanion.setColor(lineChartView3.baseLineUnderColor);
                lineChartView3.ToggleMessageCompanion.setStrokeWidth(lineChartView3.WakelockPlusApiCompanionExternalSyntheticLambda1);
                lineChartView3.ToggleMessageCompanion.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 8.0f));
                lineChartView3.Messages_gKt.setStyle(Paint.Style.STROKE);
                lineChartView3.Messages_gKt.setStrokeWidth(lineChartView3.scrubLineWidth);
                lineChartView3.Messages_gKt.setColor(lineChartView3.scrubLineColor);
                lineChartView3.Messages_gKt.setStrokeCap(Paint.Cap.ROUND);
                new Handler();
                ViewConfiguration.get(context).getScaledTouchSlop();
                lineChartView3.ICustomTabsServiceStub();
                lineChartView3.xPoints = new ArrayList();
                lineChartView3.yPoints = new ArrayList();
                if (lineChartView3.isInEditMode()) {
                    lineChartView3.setAdapter(new SimpleChartAdapter() { // from class: br.com.xp.components.chart.line.LineChartView$init$1
                        private static int FlutterError = 1;
                        private static int IsEnabledMessageCompanion;
                        private final float[] ColorUtilsCompanion = {68.0f, 22.0f, 31.0f, 57.0f, 35.0f, 79.0f, 86.0f, 47.0f, 34.0f, 55.0f, 80.0f, 72.0f, 99.0f, 66.0f, 47.0f, 42.0f, 56.0f, 64.0f, 66.0f, 80.0f, 97.0f, 10.0f, 43.0f, 12.0f, 25.0f, 71.0f, 47.0f, 73.0f, 49.0f, 36.0f};

                        @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
                        public final int ColorUtilsCompanion() {
                            int i33 = 2 % 2;
                            int i34 = IsEnabledMessageCompanion + 21;
                            int i35 = i34 % 128;
                            FlutterError = i35;
                            int i36 = i34 % 2;
                            int length = this.ColorUtilsCompanion.length;
                            int i37 = i35 + 61;
                            IsEnabledMessageCompanion = i37 % 128;
                            if (i37 % 2 == 0) {
                                return length;
                            }
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }

                        @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
                        public final float IsEnabledMessage(int p0) {
                            int i33 = 2 % 2;
                            int i34 = IsEnabledMessageCompanion + 15;
                            int i35 = i34 % 128;
                            FlutterError = i35;
                            int i36 = i34 % 2;
                            float f2 = this.ColorUtilsCompanion[p0];
                            int i37 = i35 + 27;
                            IsEnabledMessageCompanion = i37 % 128;
                            if (i37 % 2 == 0) {
                                return f2;
                            }
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    });
                }
                if (z) {
                    lineChartView3.chartAnimator = new LineChartAnimator();
                    int i33 = IPostMessageServiceDefault + 105;
                    IEngagementSignalsCallbackStub = i33 % 128;
                    int i34 = i33 % 2;
                }
                int i35 = IPostMessageServiceDefault + 29;
                IEngagementSignalsCallbackStub = i35 % 128;
                int i36 = i35 % 2;
                return null;
        }
    }

    public static final /* synthetic */ void access$populatePath(LineChartView lineChartView) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 81;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        lineChartView.IEngagementSignalsCallbackStub();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 85;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        this.lineColor = i;
        this.IsEnabledMessageCompanion.setColor(i);
        invalidate();
        int i5 = IEngagementSignalsCallbackStub + 39;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
    }

    public final void setLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 107;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.lineWidth = f;
        this.IsEnabledMessageCompanion.setStrokeWidth(f);
        invalidate();
        int i4 = IPostMessageServiceDefault + 75;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBaseLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 89;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        this.baseLineColor = i;
        this.WakelockPlusApiCompanion.setColor(i);
        invalidate();
        int i5 = IPostMessageServiceDefault + 89;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
    }

    public final void setBaseLineUnderColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 3;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            this.baseLineUnderColor = i;
            this.ToggleMessageCompanion.setColor(i);
            invalidate();
        } else {
            this.baseLineUnderColor = i;
            this.ToggleMessageCompanion.setColor(i);
            invalidate();
            int i4 = 77 / 0;
        }
    }

    public final void setScrubLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 125;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            this.scrubLineColor = i;
            this.Messages_gKt.setColor(i);
            invalidate();
            throw null;
        }
        this.scrubLineColor = i;
        this.Messages_gKt.setColor(i);
        invalidate();
        int i4 = IEngagementSignalsCallbackStub + 117;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setUnderLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageServiceDefault + 73;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            this.underLineColor = i;
            this.ColorUtils.setColor(i);
            invalidate();
        } else {
            this.underLineColor = i;
            this.ColorUtils.setColor(i);
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setScrubLineWidth(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 13;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.scrubLineWidth = f;
        this.Messages_gKt.setStrokeWidth(f);
        invalidate();
        int i4 = IEngagementSignalsCallbackStub + 3;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public final boolean isFill() {
        int i;
        int i2 = 2 % 2;
        int i3 = IPostMessageServiceDefault + 75;
        int i4 = i3 % 128;
        IEngagementSignalsCallbackStub = i4;
        if (i3 % 2 != 0) {
            i = this.WakelockPlusApiCompanioncodec2;
            if (i != 0) {
            }
            return true;
        }
        i = this.WakelockPlusApiCompanioncodec2;
        if (i == 0) {
            return false;
        }
        if (i != 1) {
            int i5 = i4 + 109;
            IPostMessageServiceDefault = i5 % 128;
            if (i5 % 2 != 0 ? i != 2 : i != 3) {
                if (i != 3) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(Locale.US, "Unknown fill-type: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.WakelockPlusApiCompanioncodec2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "");
                    throw new IllegalStateException(str);
                }
            }
        }
        return true;
    }

    @Deprecated(message = "")
    public final void setFill(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 91;
        IEngagementSignalsCallbackStub = i2 % 128;
        ColorUtilsCompanion((i2 % 2 == 0 ? !z : !z) ? 0 : 2);
        int i3 = IPostMessageServiceDefault + 93;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAdapter(SimpleChartAdapter simpleChartAdapter) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 33;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        SimpleChartAdapter simpleChartAdapter2 = this.adapter;
        if (simpleChartAdapter2 != null) {
            int i5 = i2 + 65;
            IEngagementSignalsCallbackStub = i5 % 128;
            if (i5 % 2 != 0) {
                simpleChartAdapter2.ColorUtils(this.IEngagementSignalsCallbackStubProxy);
                int i6 = 97 / 0;
            } else {
                simpleChartAdapter2.ColorUtils(this.IEngagementSignalsCallbackStubProxy);
            }
        }
        this.adapter = simpleChartAdapter;
        if (simpleChartAdapter != null) {
            int i7 = IEngagementSignalsCallbackStub + 71;
            IPostMessageServiceDefault = i7 % 128;
            int i8 = i7 % 2;
            simpleChartAdapter.FlutterError(this.IEngagementSignalsCallbackStubProxy);
        }
        IEngagementSignalsCallbackStub();
        if (this.chartAnimator != null) {
            FlutterError();
        }
    }

    public final void setScrubLinePosition(Integer num) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 31;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.scrubLinePosition = num;
            int i3 = 72 / 0;
            if (num == null) {
                return;
            }
        } else {
            this.scrubLinePosition = num;
            if (num == null) {
                return;
            }
        }
        int iIntValue = num.intValue();
        if (iIntValue < 0 || iIntValue >= this.xPoints.size()) {
            return;
        }
        int i4 = IEngagementSignalsCallbackStub + 105;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        IsEnabledMessage(this.xPoints.get(iIntValue).floatValue());
    }

    public final void setScrubEnabled(boolean z) {
        int i = 2 % 2;
        this.isScrubEnabled = z;
        ScrubGestureDetector scrubGestureDetector = this.IEngagementSignalsCallback;
        if (scrubGestureDetector != null) {
            int i2 = IPostMessageServiceDefault + 45;
            IEngagementSignalsCallbackStub = i2 % 128;
            if (i2 % 2 != 0) {
                scrubGestureDetector.ColorUtils(z);
                throw null;
            }
            scrubGestureDetector.ColorUtils(z);
            int i3 = IPostMessageServiceDefault + 41;
            IEngagementSignalsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
        }
        this._CREATION.reset();
        setClipAmountValue(1.0f);
        invalidate();
        int i5 = IEngagementSignalsCallbackStub + 85;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAnimationDelay(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 77;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        this.animationDelay = i;
        invalidate();
        int i5 = IPostMessageServiceDefault + 73;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final Path ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        Path path = new Path(this.ICustomTabsCallback);
        int i2 = IPostMessageServiceDefault + 65;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return path;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageServiceDefault + 1;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            this.IsEnabledMessage = i;
            invalidate();
            int i4 = 65 / 0;
        } else {
            this.IsEnabledMessage = i;
            invalidate();
        }
        int i5 = IEngagementSignalsCallbackStub + 21;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    protected final void ColorUtilsCompanion(float f) {
        int i = 2 % 2;
        this.WakelockPlusApi = f;
        if (f == 0.0f) {
            int i2 = IEngagementSignalsCallbackStub + 51;
            IPostMessageServiceDefault = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessageCompanion.setPathEffect(null);
        } else {
            this.IsEnabledMessageCompanion.setPathEffect(new CornerPathEffect(this.WakelockPlusApi));
        }
        invalidate();
        int i4 = IPostMessageServiceDefault + 65;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
    }

    protected final void IsEnabledMessageCompanion(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 53;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
            this.WakelockPlusApiCompanion.setStrokeWidth(f);
            this.ToggleMessageCompanion.setStrokeWidth(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            invalidate();
            int i3 = 79 / 0;
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
            this.WakelockPlusApiCompanion.setStrokeWidth(f);
            this.ToggleMessageCompanion.setStrokeWidth(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            invalidate();
        }
        int i4 = IPostMessageServiceDefault + 107;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 21;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            this.WakelockPlusApiCompanioncodec2 = i;
            IEngagementSignalsCallbackStub();
            int i4 = 39 / 0;
        } else {
            this.WakelockPlusApiCompanioncodec2 = i;
            IEngagementSignalsCallbackStub();
        }
        int i5 = IPostMessageServiceDefault + 47;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = lineChartView.WakelockPlusApiCompanioncodec2;
        if (i2 == 0) {
            return null;
        }
        if (i2 == 1) {
            Float fValueOf = Float.valueOf(lineChartView.getPaddingTop());
            int i3 = IEngagementSignalsCallbackStub + 21;
            IPostMessageServiceDefault = i3 % 128;
            int i4 = i3 % 2;
            return fValueOf;
        }
        int i5 = IEngagementSignalsCallbackStub;
        int i6 = i5 + 77;
        IPostMessageServiceDefault = i6 % 128;
        if (i6 % 2 != 0 ? i2 == 2 : i2 == 3) {
            return Float.valueOf(lineChartView.getHeight() - lineChartView.getPaddingBottom());
        }
        int i7 = i5 + 125;
        IPostMessageServiceDefault = i7 % 128;
        if (i7 % 2 != 0 ? i2 == 3 : i2 == 5) {
            ScaleHelper scaleHelper = lineChartView.ICustomTabsService;
            Intrinsics.checkNotNull(scaleHelper);
            return Float.valueOf(Math.min(scaleHelper.IsEnabledMessage(0.0f), lineChartView.getHeight() - lineChartView.getPaddingBottom()));
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "Unknown fill-type: %d", Arrays.copyOf(new Object[]{Integer.valueOf(lineChartView.WakelockPlusApiCompanioncodec2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        throw new IllegalStateException(str);
    }

    protected final boolean IEngagementSignalsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 23;
        IPostMessageServiceDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            isFill();
            obj.hashCode();
            throw null;
        }
        boolean zIsFill = isFill();
        int i3 = IPostMessageServiceDefault + 77;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            return zIsFill;
        }
        throw null;
    }

    private void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 59;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
        invalidate();
        int i4 = IEngagementSignalsCallbackStub + 43;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final Animator IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        ChartAnimator chartAnimator = this.chartAnimator;
        if (chartAnimator == null) {
            int i2 = IEngagementSignalsCallbackStub + 1;
            IPostMessageServiceDefault = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        int i4 = IEngagementSignalsCallbackStub + 87;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        Intrinsics.checkNotNull(chartAnimator);
        return chartAnimator.getAnimation(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [br.com.xp.components.chart.line.LineChartView$dataSetObserver$1] */
    public LineChartView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.ColorUtils = new Paint(1);
        this.ToggleMessage = new Paint(0);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.Messages_gKt = new Paint(1);
        this._BOUNDARY = new Path();
        this.ICustomTabsCallback = new Path();
        this.CoroutineDebuggingKt = new Path();
        this._CREATION = new Path();
        this.ICustomTabsCallbackStubProxy = new Path();
        this.ICustomTabsCallbackStub = new RectF();
        this.IEngagementSignalsCallbackDefault = 1.0f;
        this.ICustomTabsServiceStub = new RectF();
        this.ICustomTabsService_Parcel = new RectF();
        this.ICustomTabsServiceStubProxy = -1;
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.IPostMessageServiceDefault = new CompositeDisposable();
        this.IEngagementSignalsCallbackStubProxy = new DataSetObserver() { // from class: br.com.xp.components.chart.line.LineChartView$dataSetObserver$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = FlutterError + 71;
                IsEnabledMessageCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    LineChartView.access$populatePath(this.ColorUtils);
                    if (this.ColorUtils.getChartAnimator() != null) {
                        this.ColorUtils.FlutterError();
                    }
                    int i3 = FlutterError + 105;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
                super.onChanged();
                LineChartView.access$populatePath(this.ColorUtils);
                this.ColorUtils.getChartAnimator();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 15;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                this.ColorUtils.ColorUtilsCompanion();
                int i4 = FlutterError + 89;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        };
        ColorUtils(R.animator.FlutterError(), new Object[]{this, context, null, Integer.valueOf(br.com.xp.xpviewcomponents.R.attr.ColorUtilsCompanion), Integer.valueOf(br.com.xp.xpviewcomponents.R.style.IsEnabledMessageCompanion)}, -1368747208, R.animator.FlutterError(), 1368747208, R.animator.FlutterError(), R.animator.FlutterError());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [br.com.xp.components.chart.line.LineChartView$dataSetObserver$1] */
    public LineChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.ColorUtils = new Paint(1);
        this.ToggleMessage = new Paint(0);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.Messages_gKt = new Paint(1);
        this._BOUNDARY = new Path();
        this.ICustomTabsCallback = new Path();
        this.CoroutineDebuggingKt = new Path();
        this._CREATION = new Path();
        this.ICustomTabsCallbackStubProxy = new Path();
        this.ICustomTabsCallbackStub = new RectF();
        this.IEngagementSignalsCallbackDefault = 1.0f;
        this.ICustomTabsServiceStub = new RectF();
        this.ICustomTabsService_Parcel = new RectF();
        this.ICustomTabsServiceStubProxy = -1;
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.IPostMessageServiceDefault = new CompositeDisposable();
        this.IEngagementSignalsCallbackStubProxy = new DataSetObserver() { // from class: br.com.xp.components.chart.line.LineChartView$dataSetObserver$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = FlutterError + 71;
                IsEnabledMessageCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    super.onChanged();
                    LineChartView.access$populatePath(this.ColorUtils);
                    if (this.ColorUtils.getChartAnimator() != null) {
                        this.ColorUtils.FlutterError();
                    }
                    int i3 = FlutterError + 105;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
                super.onChanged();
                LineChartView.access$populatePath(this.ColorUtils);
                this.ColorUtils.getChartAnimator();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 15;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                this.ColorUtils.ColorUtilsCompanion();
                int i4 = FlutterError + 89;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        };
        ColorUtils(R.animator.FlutterError(), new Object[]{this, context, attributeSet, Integer.valueOf(br.com.xp.xpviewcomponents.R.attr.ColorUtilsCompanion), Integer.valueOf(br.com.xp.xpviewcomponents.R.style.IsEnabledMessageCompanion)}, -1368747208, R.animator.FlutterError(), 1368747208, R.animator.FlutterError(), R.animator.FlutterError());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [br.com.xp.components.chart.line.LineChartView$dataSetObserver$1] */
    public LineChartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessageCompanion = new Paint(1);
        this.ColorUtils = new Paint(1);
        this.ToggleMessage = new Paint(0);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.Messages_gKt = new Paint(1);
        this._BOUNDARY = new Path();
        this.ICustomTabsCallback = new Path();
        this.CoroutineDebuggingKt = new Path();
        this._CREATION = new Path();
        this.ICustomTabsCallbackStubProxy = new Path();
        this.ICustomTabsCallbackStub = new RectF();
        this.IEngagementSignalsCallbackDefault = 1.0f;
        this.ICustomTabsServiceStub = new RectF();
        this.ICustomTabsService_Parcel = new RectF();
        this.ICustomTabsServiceStubProxy = -1;
        this.clipOnScrub = true;
        this.yPoints = new ArrayList();
        this.xPoints = new ArrayList();
        this.IPostMessageServiceDefault = new CompositeDisposable();
        this.IEngagementSignalsCallbackStubProxy = new DataSetObserver() { // from class: br.com.xp.components.chart.line.LineChartView$dataSetObserver$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = FlutterError + 71;
                IsEnabledMessageCompanion = i22 % 128;
                Object obj = null;
                if (i22 % 2 != 0) {
                    super.onChanged();
                    LineChartView.access$populatePath(this.ColorUtils);
                    if (this.ColorUtils.getChartAnimator() != null) {
                        this.ColorUtils.FlutterError();
                    }
                    int i3 = FlutterError + 105;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
                super.onChanged();
                LineChartView.access$populatePath(this.ColorUtils);
                this.ColorUtils.getChartAnimator();
                throw null;
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 15;
                FlutterError = i22 % 128;
                int i3 = i22 % 2;
                super.onInvalidated();
                this.ColorUtils.ColorUtilsCompanion();
                int i4 = FlutterError + 89;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        };
        ColorUtils(R.animator.FlutterError(), new Object[]{this, context, attributeSet, Integer.valueOf(i), Integer.valueOf(br.com.xp.xpviewcomponents.R.style.IsEnabledMessageCompanion)}, -1368747208, R.animator.FlutterError(), 1368747208, R.animator.FlutterError(), R.animator.FlutterError());
    }

    private final void IPostMessageServiceDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 31;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            if (isFill()) {
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    this.ToggleMessage.setColor(this.IsEnabledMessage);
                    return;
                }
                float height = getHeight();
                int i3 = this.IsEnabledMessage;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                this.ToggleMessage.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, height, i3, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.ICustomTabsCallbackStubProxy)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue(), Shader.TileMode.MIRROR));
                return;
            }
            int i4 = IPostMessageServiceDefault + 85;
            IEngagementSignalsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        isFill();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsServiceStub() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop(), 0L, 8, null);
        this.IEngagementSignalsCallback = scrubGestureDetector;
        scrubGestureDetector.ColorUtils(this.isScrubEnabled);
        setOnTouchListener(this.IEngagementSignalsCallback);
        int i2 = IPostMessageServiceDefault + 51;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.view.View
    public void onSizeChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 71;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        super.onSizeChanged(p0, p1, p2, p3);
        IEngagementSignalsCallback_Parcel();
        IEngagementSignalsCallbackStub();
        int i4 = IEngagementSignalsCallbackStub + 27;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        if (this.adapter != null && getWidth() != 0 && getHeight() != 0) {
            int i2 = IPostMessageServiceDefault + 113;
            IEngagementSignalsCallbackStub = i2 % 128;
            int i3 = i2 % 2;
            SimpleChartAdapter simpleChartAdapter = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter);
            if (simpleChartAdapter.ColorUtilsCompanion() < 2) {
                int i4 = IEngagementSignalsCallbackStub + 7;
                IPostMessageServiceDefault = i4 % 128;
                if (i4 % 2 == 0) {
                    ColorUtilsCompanion();
                    throw null;
                }
                ColorUtilsCompanion();
                int i5 = IEngagementSignalsCallbackStub + 31;
                IPostMessageServiceDefault = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 42 / 0;
                    return;
                }
                return;
            }
            SimpleChartAdapter simpleChartAdapter2 = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter2);
            this.ICustomTabsService = new ScaleHelper(simpleChartAdapter2, this.ICustomTabsCallbackStub, this.lineWidth, IEngagementSignalsCallback());
            this.xPoints.clear();
            this.yPoints.clear();
            this.ICustomTabsCallback.reset();
            this.ICustomTabsCallbackStubProxy.reset();
            IsEnabledMessageCompanion(-1);
            SimpleChartAdapter simpleChartAdapter3 = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter3);
            int iColorUtilsCompanion = simpleChartAdapter3.ColorUtilsCompanion();
            int i7 = 0;
            while (i7 < iColorUtilsCompanion) {
                SimpleChartAdapter simpleChartAdapter4 = this.adapter;
                Intrinsics.checkNotNull(simpleChartAdapter4);
                if (i7 < simpleChartAdapter4.ColorUtilsCompanion()) {
                    int i8 = IPostMessageServiceDefault + 91;
                    IEngagementSignalsCallbackStub = i8 % 128;
                    int i9 = i8 % 2;
                    ScaleHelper scaleHelper = this.ICustomTabsService;
                    Intrinsics.checkNotNull(scaleHelper);
                    Intrinsics.checkNotNull(this.adapter);
                    float fIsEnabledMessageCompanion = scaleHelper.IsEnabledMessageCompanion(SimpleChartAdapter.ColorUtils(i7));
                    ScaleHelper scaleHelper2 = this.ICustomTabsService;
                    Intrinsics.checkNotNull(scaleHelper2);
                    SimpleChartAdapter simpleChartAdapter5 = this.adapter;
                    Intrinsics.checkNotNull(simpleChartAdapter5);
                    float fIsEnabledMessage = scaleHelper2.IsEnabledMessage(simpleChartAdapter5.IsEnabledMessage(i7));
                    this.xPoints.add(Float.valueOf(fIsEnabledMessageCompanion));
                    this.yPoints.add(Float.valueOf(fIsEnabledMessage));
                    if (i7 == 0) {
                        this.ICustomTabsCallback.moveTo(fIsEnabledMessageCompanion, fIsEnabledMessage);
                        if (isFill()) {
                            this.ICustomTabsCallbackStubProxy.moveTo(fIsEnabledMessageCompanion, fIsEnabledMessage);
                        }
                    } else {
                        this.ICustomTabsCallback.lineTo(fIsEnabledMessageCompanion, fIsEnabledMessage);
                        if (isFill()) {
                            this.ICustomTabsCallbackStubProxy.lineTo(fIsEnabledMessageCompanion, fIsEnabledMessage);
                        }
                    }
                }
                i7++;
                int i10 = IPostMessageServiceDefault + 85;
                IEngagementSignalsCallbackStub = i10 % 128;
                int i11 = i10 % 2;
            }
            Float f = (Float) ColorUtils(R.animator.FlutterError(), new Object[]{this}, -1929951966, R.animator.FlutterError(), 1929951973, R.animator.FlutterError(), R.animator.FlutterError());
            if (f != null) {
                int i12 = IPostMessageServiceDefault + 75;
                IEngagementSignalsCallbackStub = i12 % 128;
                if (i12 % 2 != 0) {
                    isFill();
                    throw null;
                }
                if (!isFill()) {
                    f = null;
                }
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    ScaleHelper scaleHelper3 = this.ICustomTabsService;
                    Intrinsics.checkNotNull(scaleHelper3);
                    Intrinsics.checkNotNull(this.adapter);
                    float fIsEnabledMessageCompanion2 = scaleHelper3.IsEnabledMessageCompanion(r5.ColorUtilsCompanion() - 1);
                    Path path = this.ICustomTabsCallbackStubProxy;
                    path.lineTo(fIsEnabledMessageCompanion2, fFloatValue);
                    path.lineTo(getPaddingStart(), fFloatValue);
                    path.close();
                }
            }
            this.CoroutineDebuggingKt.reset();
            SimpleChartAdapter simpleChartAdapter6 = this.adapter;
            Intrinsics.checkNotNull(simpleChartAdapter6);
            if (!(true ^ simpleChartAdapter6.FlutterError())) {
                ScaleHelper scaleHelper4 = this.ICustomTabsService;
                Intrinsics.checkNotNull(scaleHelper4);
                SimpleChartAdapter simpleChartAdapter7 = this.adapter;
                Intrinsics.checkNotNull(simpleChartAdapter7);
                float fIsEnabledMessage2 = scaleHelper4.IsEnabledMessage(simpleChartAdapter7.IsEnabledMessageCompanion());
                this.CoroutineDebuggingKt.moveTo(0.0f, fIsEnabledMessage2);
                this.CoroutineDebuggingKt.lineTo(getWidth(), fIsEnabledMessage2);
            }
            this._BOUNDARY.reset();
            this._BOUNDARY.addPath(this.ICustomTabsCallback);
            invalidate();
        }
        int i13 = IEngagementSignalsCallbackStub + 9;
        IPostMessageServiceDefault = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAnimationPath(android.graphics.Path r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.chart.line.LineChartView.IPostMessageServiceDefault
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xp.components.chart.line.LineChartView.IEngagementSignalsCallbackStub = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L2a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            android.graphics.Path r1 = r4._BOUNDARY
            r1.reset()
            r1.addPath(r5)
            r5 = 1073741824(0x40000000, float:2.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.rLineTo(r5, r2)
            boolean r5 = r4.isFill()
            if (r5 == 0) goto L52
            goto L41
        L2a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            android.graphics.Path r1 = r4._BOUNDARY
            r1.reset()
            r1.addPath(r5)
            r1.rLineTo(r3, r3)
            boolean r5 = r4.isFill()
            r5 = r5 ^ 1
            if (r5 == 0) goto L41
            goto L52
        L41:
            android.graphics.Path r5 = r4.ICustomTabsCallbackStubProxy
            r5.reset()
            r5.rLineTo(r3, r3)
            int r5 = br.com.xp.components.chart.line.LineChartView.IPostMessageServiceDefault
            int r5 = r5 + 73
            int r1 = r5 % 128
            br.com.xp.components.chart.line.LineChartView.IEngagementSignalsCallbackStub = r1
            int r5 = r5 % r0
        L52:
            r4.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.line.LineChartView.setAnimationPath(android.graphics.Path):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        lineChartView._BOUNDARY.reset();
        if (!lineChartView.isFill()) {
            return null;
        }
        int i2 = IPostMessageServiceDefault + 41;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        lineChartView.ICustomTabsCallbackStubProxy.reset();
        int i4 = IEngagementSignalsCallbackStub + 125;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void IsEnabledMessage(float p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 115;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        float fColorUtils = ColorUtils(p0);
        this.FlutterError = fColorUtils;
        this._CREATION.reset();
        this._CREATION.moveTo(fColorUtils, getPaddingTop());
        this._CREATION.lineTo(fColorUtils, getHeight() - getPaddingBottom());
        invalidate();
        int i4 = IPostMessageServiceDefault + 3;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
    }

    private final void WakelockPlusApi(float p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        IEngagementSignalsCallbackStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(p0);
            throw null;
        }
        float fColorUtils = ColorUtils(p0);
        ScrubLineChangeListener scrubLineChangeListener = this.scrubLineChangeListener;
        if (scrubLineChangeListener != null) {
            scrubLineChangeListener.onScrubLineChange(fColorUtils);
        }
        this.FlutterError = fColorUtils;
        this._CREATION.reset();
        this._CREATION.moveTo(fColorUtils, getPaddingTop());
        this._CREATION.lineTo(fColorUtils, getHeight() - getPaddingBottom());
        int i3 = IPostMessageServiceDefault + 93;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setHeight(int height) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 43;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = height;
        setLayoutParams(layoutParams);
        invalidate();
        int i4 = IPostMessageServiceDefault + 123;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private final float ColorUtils(float p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 31;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        float f = this.scrubLineWidth / 2.0f;
        float paddingStart = getPaddingStart() + f;
        if (p0 >= paddingStart) {
            float width = (getWidth() - getPaddingEnd()) - f;
            return p0 > width ? width : p0;
        }
        int i4 = IPostMessageServiceDefault + 35;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return paddingStart;
        }
        throw null;
    }

    @Override // android.view.View
    public void setPadding(int i, int top, int i2, int bottom) {
        int i3 = 2 % 2;
        int i4 = IPostMessageServiceDefault + 109;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            super.setPadding(i, top, i2, bottom);
            IEngagementSignalsCallback_Parcel();
            IEngagementSignalsCallbackStub();
            int i5 = 87 / 0;
            return;
        }
        super.setPadding(i, top, i2, bottom);
        IEngagementSignalsCallback_Parcel();
        IEngagementSignalsCallbackStub();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r5) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.chart.line.LineChartView.onDraw(android.graphics.Canvas):void");
    }

    public final void setClipAmountValue(float amount) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 97;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallbackDefault = Math.max(0.0f, Math.min(1.0f, amount));
        this.ICustomTabsServiceStub.right = this.ICustomTabsCallbackStub.right * this.IEngagementSignalsCallbackDefault;
        RectF rectF = this.ICustomTabsService_Parcel;
        rectF.left = rectF.right * this.IEngagementSignalsCallbackDefault;
        invalidate();
        int i4 = IEngagementSignalsCallbackStub + 91;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final List<Float> IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(this.xPoints);
        int i2 = IPostMessageServiceDefault + 31;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return arrayList;
    }

    public final List<Float> ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(this.yPoints);
        int i2 = IEngagementSignalsCallbackStub + 117;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 49;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        Animator animator = this.ICustomTabsCallback_Parcel;
        if (animator != null) {
            int i5 = i3 + 109;
            IPostMessageServiceDefault = i5 % 128;
            int i6 = i5 % 2;
            animator.cancel();
        }
        Animator animatorIEngagementSignalsCallbackStubProxy = IEngagementSignalsCallbackStubProxy();
        this.ICustomTabsCallback_Parcel = animatorIEngagementSignalsCallbackStubProxy;
        if (animatorIEngagementSignalsCallbackStubProxy != null) {
            int i7 = IEngagementSignalsCallbackStub + 123;
            IPostMessageServiceDefault = i7 % 128;
            int i8 = i7 % 2;
            animatorIEngagementSignalsCallbackStubProxy.start();
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 21;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsService = null;
        this._BOUNDARY.reset();
        this.ICustomTabsCallbackStubProxy.reset();
        this.ICustomTabsCallback.reset();
        this.CoroutineDebuggingKt.reset();
        IsEnabledMessageCompanion(-1);
        invalidate();
        int i4 = IPostMessageServiceDefault + 19;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.view.View
    public int getPaddingStart() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 49;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        int paddingStart = super.getPaddingStart();
        int i4 = IPostMessageServiceDefault + 119;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return paddingStart;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return super.getPaddingEnd();
        }
        super.getPaddingEnd();
        throw null;
    }

    private void IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 53;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallbackStub.set(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        this.ICustomTabsServiceStub.set(this.ICustomTabsCallbackStub);
        this.ICustomTabsService_Parcel.set(this.ICustomTabsCallbackStub);
        setClipAmountValue(this.IEngagementSignalsCallbackDefault);
        int i4 = IPostMessageServiceDefault + 81;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static int IsEnabledMessage(List<Float> p0, float p1) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 43;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            int i4 = IPostMessageServiceDefault + 43;
            IEngagementSignalsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            return iBinarySearch;
        }
        int i6 = (-1) - iBinarySearch;
        if (i6 == 0) {
            int i7 = IEngagementSignalsCallbackStub + 21;
            IPostMessageServiceDefault = i7 % 128;
            if (i7 % 2 != 0) {
                return i6;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (i6 == p0.size()) {
            int i8 = IEngagementSignalsCallbackStub + 109;
            IPostMessageServiceDefault = i8 % 128;
            return i8 % 2 == 0 ? 114 << iBinarySearch : (-2) - iBinarySearch;
        }
        int i9 = (-2) - iBinarySearch;
        if (p0.get(i6).floatValue() - p1 <= p1 - p0.get(i9).floatValue()) {
            return i6;
        }
        int i10 = IPostMessageServiceDefault + 75;
        IEngagementSignalsCallbackStub = i10 % 128;
        int i11 = i10 % 2;
        return i9;
    }

    public final void setIndexSelected(int i) {
        int i2 = 2 % 2;
        if (i < 0) {
            IsEnabledMessage();
            return;
        }
        int i3 = IPostMessageServiceDefault + 119;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            if (!(!this.xPoints.isEmpty())) {
                return;
            }
        } else if (!(!this.xPoints.isEmpty())) {
            return;
        }
        Integer num = this.ICustomTabsServiceStubProxy;
        if (num == null || i != num.intValue()) {
            this.ICustomTabsServiceStubProxy = Integer.valueOf(i);
            int i4 = IEngagementSignalsCallbackStub + 69;
            IPostMessageServiceDefault = i4 % 128;
            int i5 = i4 % 2;
        }
        IsEnabledMessage(this.xPoints.get(i).floatValue());
        if (this.clipOnScrub) {
            setClipAmountValue(this.xPoints.get(i).floatValue() / this.ICustomTabsCallbackStub.right);
        }
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 27;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        if (p0 < 0) {
            this.ICustomTabsServiceStubProxy = -1;
            this._CREATION.reset();
            setClipAmountValue(1.0f);
            invalidate();
            return;
        }
        if (!this.xPoints.isEmpty()) {
            int i4 = IPostMessageServiceDefault + 87;
            IEngagementSignalsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            OnScrubListener onScrubListener = this.scrubListener;
            if (onScrubListener != null) {
                onScrubListener.onScrubbed(p0);
            }
            Integer num = this.ICustomTabsServiceStubProxy;
            if (num == null || p0 != num.intValue()) {
                OnScrubIndexChangeListener onScrubIndexChangeListener = this.scrubIndexListener;
                if (onScrubIndexChangeListener != null) {
                    onScrubIndexChangeListener.onScrubIndexChange(Integer.valueOf(p0));
                }
                this.ICustomTabsServiceStubProxy = Integer.valueOf(p0);
            }
            IsEnabledMessage(this.xPoints.get(p0).floatValue());
            ScrubLineChangeListener scrubLineChangeListener = this.scrubLineChangeListener;
            if (scrubLineChangeListener != null) {
                scrubLineChangeListener.onScrubLineChange(getX());
            }
            if (this.clipOnScrub) {
                int i6 = IEngagementSignalsCallbackStub + 87;
                IPostMessageServiceDefault = i6 % 128;
                int i7 = i6 % 2;
                setClipAmountValue(this.xPoints.get(p0).floatValue() / this.ICustomTabsCallbackStub.right);
                int i8 = IPostMessageServiceDefault + 51;
                IEngagementSignalsCallbackStub = i8 % 128;
                int i9 = i8 % 2;
            }
        }
    }

    @Override // br.com.xp.components.chart.helper.ScrubGestureDetector.ScrubListener
    public void FlutterError(float f) {
        List<Float> list;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 91;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SimpleChartAdapter simpleChartAdapter = this.adapter;
        if (simpleChartAdapter != null) {
            Intrinsics.checkNotNull(simpleChartAdapter);
            if (simpleChartAdapter.ColorUtilsCompanion() != 0) {
                int i3 = IEngagementSignalsCallbackStub + 123;
                IPostMessageServiceDefault = i3 % 128;
                if (i3 % 2 == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    list = this.xPoints;
                } else {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    list = this.xPoints;
                }
                IsEnabledMessageCompanion(IsEnabledMessage(list, f));
                int i4 = IEngagementSignalsCallbackStub + 27;
                IPostMessageServiceDefault = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    @Override // br.com.xp.components.chart.helper.ScrubGestureDetector.ScrubListener
    public void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 93;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsServiceStubProxy = -1;
        this._CREATION.reset();
        setClipAmountValue(1.0f);
        OnScrubEndListener onScrubEndListener = this.scrubEndListener;
        Object obj = null;
        if (onScrubEndListener != null) {
            int i4 = IEngagementSignalsCallbackStub + 47;
            IPostMessageServiceDefault = i4 % 128;
            if (i4 % 2 == 0) {
                onScrubEndListener.onScrubEnd();
                obj.hashCode();
                throw null;
            }
            onScrubEndListener.onScrubEnd();
        }
        OnScrubListener onScrubListener = this.scrubListener;
        if (onScrubListener != null) {
            onScrubListener.onScrubbed(-1);
        }
        OnScrubIndexChangeListener onScrubIndexChangeListener = this.scrubIndexListener;
        if (onScrubIndexChangeListener != null) {
            int i5 = IPostMessageServiceDefault + 67;
            IEngagementSignalsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            onScrubIndexChangeListener.onScrubIndexChange(null);
        }
        invalidate();
    }

    @Override // br.com.xp.components.chart.helper.ScrubGestureDetector.ScrubListener
    public void ColorUtils() {
        int i = 2 % 2;
        OnScrubStartListener onScrubStartListener = this.scrubStartListener;
        if (onScrubStartListener != null) {
            int i2 = IPostMessageServiceDefault + 19;
            IEngagementSignalsCallbackStub = i2 % 128;
            int i3 = i2 % 2;
            onScrubStartListener.onScrubStart();
            int i4 = IPostMessageServiceDefault + 85;
            IEngagementSignalsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 101;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDetachedFromWindow();
            this.IPostMessageServiceDefault.ColorUtilsCompanion();
            int i3 = IEngagementSignalsCallbackStub + 55;
            IPostMessageServiceDefault = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 63 / 0;
                return;
            }
            return;
        }
        super.onDetachedFromWindow();
        this.IPostMessageServiceDefault.ColorUtilsCompanion();
        throw null;
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0014J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0010J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\t\u0010\u0017J!\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\u001b8\u0004X\u0084D¢\u0006\u0006\n\u0004\b\t\u0010\u001c"}, d2 = {"Lbr/com/xp/components/chart/line/LineChartView$Companion;", "", "<init>", "()V", "Lbr/com/xp/components/chart/line/LineChartView;", "p0", "", "p1", "", "FlutterError", "(Lbr/com/xp/components/chart/line/LineChartView;Z)V", "", "IsEnabledMessage", "(Lbr/com/xp/components/chart/line/LineChartView;[F)V", "", "ColorUtilsCompanion", "(Lbr/com/xp/components/chart/line/LineChartView;Ljava/lang/Integer;)V", "", "p2", "p3", "(Lbr/com/xp/components/chart/line/LineChartView;[FLjava/lang/Double;Ljava/lang/Integer;)V", "ColorUtils", "Lbr/com/xp/components/chart/listener/OnScrubListener;", "(Lbr/com/xp/components/chart/line/LineChartView;Lbr/com/xp/components/chart/listener/OnScrubListener;)V", "Lbr/com/xp/components/chart/listener/OnScrubEndListener;", "IsEnabledMessageCompanion", "(Lbr/com/xp/components/chart/line/LineChartView;Lbr/com/xp/components/chart/listener/OnScrubEndListener;)V", "", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @BindingAdapter({"lineChartColor"})
        @JvmStatic
        public static void FlutterError(LineChartView p0, boolean p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1) {
                Context context = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                p0.setLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                Context context2 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                p0.setScrubLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.Messages_gKt)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                Context context3 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "");
                p0.setBaseLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context3, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                Context context4 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "");
                p0.setBaseLineUnderColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context4, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.Messages_gKt)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                Context context5 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "");
                p0.setUnderLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context5, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.Messages_gKt)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                int i2 = ColorUtilsCompanion + 73;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return;
            }
            Context context6 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "");
            p0.setLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context6, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanioncodec2)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            Context context7 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "");
            p0.setScrubLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context7, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanionExternalSyntheticLambda0)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            Context context8 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "");
            p0.setBaseLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context8, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanioncodec2)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            Context context9 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "");
            p0.setBaseLineUnderColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context9, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanionExternalSyntheticLambda0)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            Context context10 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "");
            p0.setUnderLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context10, Integer.valueOf(br.com.xp.xpviewcomponents.R.color.WakelockPlusApiCompanionExternalSyntheticLambda0)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            int i4 = ColorUtilsCompanion + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"lineChartAdapterData"})
        @JvmStatic
        public static void IsEnabledMessage(LineChartView p0, float[] p1) {
            LineChartAdapter lineChartAdapter;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = ColorUtils + 109;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                SimpleChartAdapter adapter = p0.getAdapter();
                if (adapter instanceof LineChartAdapter) {
                    int i6 = ColorUtilsCompanion + 33;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    lineChartAdapter = (LineChartAdapter) adapter;
                } else {
                    lineChartAdapter = null;
                }
                if (lineChartAdapter != null) {
                    lineChartAdapter.IsEnabledMessage(p1);
                }
            }
        }

        @BindingAdapter({"maxLengthAdapterMaxLength"})
        @JvmStatic
        public static void ColorUtilsCompanion(LineChartView p0, Integer p1) {
            MaxLengthChartAdapter maxLengthChartAdapter;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 101;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                int i3 = 96 / 0;
                if (p1 == null) {
                    return;
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                if (p1 == null) {
                    return;
                }
            }
            int iIntValue = p1.intValue();
            SimpleChartAdapter adapter = p0.getAdapter();
            Object obj = null;
            if (!(adapter instanceof MaxLengthChartAdapter)) {
                maxLengthChartAdapter = null;
            } else {
                int i4 = ColorUtils + 97;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                maxLengthChartAdapter = (MaxLengthChartAdapter) adapter;
            }
            if (maxLengthChartAdapter != null) {
                int i6 = ColorUtils + 117;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                maxLengthChartAdapter.FlutterError(Integer.valueOf(iIntValue));
                if (i7 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        }

        @BindingAdapter(requireAll = false, value = {"maxLengthAdapterData", "maxLengthAdapterBaseLine", "indexSelected"})
        @JvmStatic
        public static void ColorUtilsCompanion(LineChartView p0, float[] p1, Double p2, Integer p3) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = ColorUtils + 27;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                if (p2 != null) {
                    SimpleChartAdapter adapter = p0.getAdapter();
                    Intrinsics.checkNotNull(adapter, "");
                    ((MaxLengthChartAdapter) adapter).IsEnabledMessage(p1);
                    SimpleChartAdapter adapter2 = p0.getAdapter();
                    Intrinsics.checkNotNull(adapter2, "");
                    ((MaxLengthChartAdapter) adapter2).IsEnabledMessage(Float.valueOf((float) p2.doubleValue()));
                    if (p3 != null) {
                        p0.setIndexSelected(p3.intValue());
                        return;
                    }
                    return;
                }
            }
            SimpleChartAdapter adapter3 = p0.getAdapter();
            LineChartAdapter lineChartAdapter = null;
            if (adapter3 instanceof LineChartAdapter) {
                int i4 = ColorUtils + 109;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    lineChartAdapter.hashCode();
                    throw null;
                }
                lineChartAdapter = (LineChartAdapter) adapter3;
            }
            if (lineChartAdapter != null) {
                lineChartAdapter.Messages_gKt();
            }
        }

        @BindingAdapter({"indexSelectedUnique"})
        @JvmStatic
        public static void ColorUtils(LineChartView p0, Integer p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setIndexSelected(p1.intValue());
            }
            int i3 = ColorUtilsCompanion + 39;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 49 / 0;
            }
        }

        @BindingAdapter({"onScrubed"})
        @JvmStatic
        public static void FlutterError(LineChartView p0, OnScrubListener p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = ColorUtils + 119;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                p0.setScrubListener(p1);
                if (i5 == 0) {
                    throw null;
                }
            }
            int i6 = ColorUtilsCompanion + 53;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 84 / 0;
            }
        }

        @BindingAdapter({"onScrubEnd"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(LineChartView p0, OnScrubEndListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = ColorUtils + 103;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                p0.setScrubEndListener(p1);
                int i4 = ColorUtils + 5;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            int i6 = ColorUtilsCompanion + 23;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 81;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        boolean z = lineChartView.ICustomTabsServiceDefault;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return Boolean.valueOf(z);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        ScaleHelper scaleHelper = (ScaleHelper) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 33;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        lineChartView.ICustomTabsService = scaleHelper;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 45;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 13;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        int i5 = lineChartView.IsEnabledMessage;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 117;
        IEngagementSignalsCallbackStub = i6 % 128;
        int i7 = i6 % 2;
        return Integer.valueOf(i5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        LineChartView lineChartView = (LineChartView) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 57;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        RectF rectF = lineChartView.ICustomTabsCallbackStub;
        int i5 = i3 + 59;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return rectF;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setYPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 61;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.yPoints = list;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setXPoints(List<Float> list) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 71;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.xPoints = list;
        int i4 = IEngagementSignalsCallbackStub + 89;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    protected final void ColorUtilsCompanion(Paint paint) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 39;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(paint, "");
        this.ColorUtils = paint;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
    }

    public final void setScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 85;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.scrubStartListener = onScrubStartListener;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setScrubListener(OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 47;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.scrubListener = onScrubListener;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setScrubLineChangeListener(ScrubLineChangeListener scrubLineChangeListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 115;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.scrubLineChangeListener = scrubLineChangeListener;
        int i5 = i2 + 89;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubInverted(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 25;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        this.isScrubInverted = z;
        int i5 = i3 + 45;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setScrubIndexListener(OnScrubIndexChangeListener onScrubIndexChangeListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 3;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.scrubIndexListener = onScrubIndexChangeListener;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
    }

    public final void setScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 55;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.scrubEndListener = onScrubEndListener;
        int i5 = i2 + 31;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    protected final void ColorUtils(ScaleHelper scaleHelper) {
        ColorUtils(R.animator.FlutterError(), new Object[]{this, scaleHelper}, -42527657, R.animator.FlutterError(), 42527660, R.animator.FlutterError(), R.animator.FlutterError());
    }

    public final void IsEnabledMessageCompanion(Integer num) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 115;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsServiceStubProxy = num;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setClipOnScrub(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 115;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.clipOnScrub = z;
        int i5 = i2 + 107;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setChartAnimator(ChartAnimator chartAnimator) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 63;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        this.chartAnimator = chartAnimator;
        int i5 = i2 + 41;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void FlutterError(boolean z) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 37;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsServiceDefault = z;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void ICustomTabsService_Parcel() {
        ColorUtils(R.animator.FlutterError(), new Object[]{this}, -666602198, R.animator.FlutterError(), 666602202, R.animator.FlutterError(), R.animator.FlutterError());
    }

    public final boolean isScrubInverted() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 21;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isScrubInverted;
        int i5 = i2 + 47;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean isScrubEnabled() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 79;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isScrubEnabled;
        int i5 = i2 + 91;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Float> getYPoints() {
        List<Float> list;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 107;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        if (i2 % 2 == 0) {
            list = this.yPoints;
            int i4 = 52 / 0;
        } else {
            list = this.yPoints;
        }
        int i5 = i3 + 37;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<Float> getXPoints() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 39;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<Float> list = this.xPoints;
        int i4 = i3 + 1;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return list;
    }

    public final int getUnderLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 39;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.underLineColor;
        int i5 = i2 + 53;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return i4;
    }

    protected final Paint ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 85;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        Paint paint = this.ColorUtils;
        int i5 = i2 + 21;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        return paint;
    }

    public final Paint ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 111;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        Paint paint = this.IsEnabledMessageCompanion;
        int i5 = i3 + 99;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return paint;
    }

    public final Paint ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 35;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float ICustomTabsService() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 57;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final OnScrubStartListener getScrubStartListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 121;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.scrubStartListener;
        }
        throw null;
    }

    protected final RectF _BOUNDARY() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 65;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        RectF rectF = this.ICustomTabsService_Parcel;
        int i5 = i3 + 119;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return rectF;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OnScrubListener getScrubListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 81;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        OnScrubListener onScrubListener = this.scrubListener;
        int i5 = i3 + 123;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return onScrubListener;
    }

    public final float getScrubLineWidth() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 53;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.scrubLineWidth;
        int i4 = i3 + 43;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final Integer getScrubLinePosition() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 73;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.scrubLinePosition;
        }
        throw null;
    }

    protected final Path ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 91;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        Path path = this._CREATION;
        int i5 = i2 + 73;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        return path;
    }

    protected final Paint _CREATION() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 31;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Paint paint = this.Messages_gKt;
        int i4 = i3 + 51;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return paint;
    }

    public final int getScrubLineColor() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        int i5 = this.scrubLineColor;
        int i6 = i3 + 39;
        IPostMessageServiceDefault = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final ScrubLineChangeListener getScrubLineChangeListener() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 7;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        ScrubLineChangeListener scrubLineChangeListener = this.scrubLineChangeListener;
        int i5 = i3 + 27;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return scrubLineChangeListener;
    }

    public final OnScrubIndexChangeListener getScrubIndexListener() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 51;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        OnScrubIndexChangeListener onScrubIndexChangeListener = this.scrubIndexListener;
        int i5 = i3 + 95;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return onScrubIndexChangeListener;
        }
        throw null;
    }

    public final OnScrubEndListener getScrubEndListener() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 13;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scrubEndListener;
        }
        throw null;
    }

    protected final ScaleHelper ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 19;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        ScaleHelper scaleHelper = this.ICustomTabsService;
        int i5 = i2 + 87;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return scaleHelper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final Path CoroutineDebuggingKt() {
        return (Path) ColorUtils(R.animator.FlutterError(), new Object[]{this}, -1320847224, R.animator.FlutterError(), 1320847230, R.animator.FlutterError(), R.animator.FlutterError());
    }

    public final float getLineWidth() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 117;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.lineWidth;
        int i4 = i2 + 11;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final int getLineColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub;
        int i4 = i3 + 47;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.lineColor;
            int i5 = 76 / 0;
        } else {
            i = this.lineColor;
        }
        int i6 = i3 + 33;
        IPostMessageServiceDefault = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 43;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ICustomTabsServiceStubProxy;
        }
        throw null;
    }

    protected final int WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 33;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 41;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    protected final Float WakelockPlusApiCodec() {
        return (Float) ColorUtils(R.animator.FlutterError(), new Object[]{this}, -1929951966, R.animator.FlutterError(), 1929951973, R.animator.FlutterError(), R.animator.FlutterError());
    }

    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ((Integer) ColorUtils(R.animator.FlutterError(), new Object[]{this}, 797872060, R.animator.FlutterError(), -797872058, R.animator.FlutterError(), R.animator.FlutterError())).intValue();
    }

    public final RectF ArtificialStackFrames() {
        return (RectF) ColorUtils(R.animator.FlutterError(), new Object[]{this}, -826119297, R.animator.FlutterError(), 826119298, R.animator.FlutterError(), R.animator.FlutterError());
    }

    protected final RectF ToggleMessageCompanion() {
        RectF rectF;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 29;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            rectF = this.ICustomTabsServiceStub;
            int i4 = 68 / 0;
        } else {
            rectF = this.ICustomTabsServiceStub;
        }
        int i5 = i2 + 53;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return rectF;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getClipOnScrub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 121;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.clipOnScrub;
        int i5 = i2 + 21;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 91 / 0;
        }
        return z;
    }

    protected final float ToggleMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 123;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        float f = this.IEngagementSignalsCallbackDefault;
        int i5 = i2 + 93;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final ChartAnimator getChartAnimator() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 33;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        ChartAnimator chartAnimator = this.chartAnimator;
        int i5 = i3 + 47;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        return chartAnimator;
    }

    protected final float Messages_gKt() {
        return ((Float) ColorUtils(R.animator.FlutterError(), new Object[]{this}, 896830002, R.animator.FlutterError(), -896829994, R.animator.FlutterError(), R.animator.FlutterError())).floatValue();
    }

    public final int getBaseLineUnderColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 55;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.baseLineUnderColor;
        int i6 = i2 + 119;
        IPostMessageServiceDefault = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    protected final Path WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 103;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        Path path = this.CoroutineDebuggingKt;
        int i5 = i3 + 73;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return path;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final Paint WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 79;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        int i4 = i2 % 2;
        Paint paint = this.WakelockPlusApiCompanion;
        int i5 = i3 + 81;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return paint;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBaseLineColor() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 17;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.baseLineColor;
        }
        throw null;
    }

    public final int getAnimationDelay() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 57;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.animationDelay;
        }
        throw null;
    }

    protected final boolean IsEnabledMessageCompanion() {
        return ((Boolean) ColorUtils(R.animator.FlutterError(), new Object[]{this}, 1546155756, R.animator.FlutterError(), -1546155751, R.animator.FlutterError(), R.animator.FlutterError())).booleanValue();
    }

    public final SimpleChartAdapter getAdapter() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        SimpleChartAdapter simpleChartAdapter = this.adapter;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return simpleChartAdapter;
    }

    @BindingAdapter({"onScrubed"})
    @JvmStatic
    public static final void setOnScrubed(LineChartView lineChartView, OnScrubListener onScrubListener) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 75;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(lineChartView, onScrubListener);
        int i4 = IPostMessageServiceDefault + 25;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"onScrubEnd"})
    @JvmStatic
    public static final void setOnScrubEnd(LineChartView lineChartView, OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 27;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(lineChartView, onScrubEndListener);
        int i4 = IPostMessageServiceDefault + 71;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
    }

    @BindingAdapter({"lineChartAdapterData"})
    @JvmStatic
    public static final void setMaxlengthAdapterMaxLength(LineChartView lineChartView, float[] fArr) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 53;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(lineChartView, fArr);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
    }

    @BindingAdapter({"maxLengthAdapterMaxLength"})
    @JvmStatic
    public static final void setMaxlengthAdapterMaxLength(LineChartView lineChartView, Integer num) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 105;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(lineChartView, num);
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
        int i5 = IPostMessageServiceDefault + 103;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter(requireAll = false, value = {"maxLengthAdapterData", "maxLengthAdapterBaseLine", "indexSelected"})
    @JvmStatic
    public static final void setMaxlengthAdapterData(LineChartView lineChartView, float[] fArr, Double d, Integer num) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 73;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(lineChartView, fArr, d, num);
        int i4 = IEngagementSignalsCallbackStub + 101;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"lineChartColor"})
    @JvmStatic
    public static final void setLineChartColor(LineChartView lineChartView, boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 67;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(lineChartView, z);
        int i4 = IPostMessageServiceDefault + 43;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"indexSelectedUnique"})
    @JvmStatic
    public static final void setIndexSelected(LineChartView lineChartView, Integer num) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 61;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(lineChartView, num);
        int i4 = IEngagementSignalsCallbackStub + 35;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(Context p0, AttributeSet p1, int p2, int p3) {
        ColorUtils(R.animator.FlutterError(), new Object[]{this, p0, p1, Integer.valueOf(p2), Integer.valueOf(p3)}, -1368747208, R.animator.FlutterError(), 1368747208, R.animator.FlutterError(), R.animator.FlutterError());
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 39;
        IPostMessageServiceDefault = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = FlutterError;
        int i4 = i2 + 57;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = IEngagementSignalsCallbackStubProxy + 47;
        ICustomTabsServiceStubProxy = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
