package rico.com.br.library.bull.socketsdk.data.model;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0003\bÙ\u0001\b\u0086\b\u0018\u0000  \u00022\u00020\u0001:\u0002 \u0002B\u0097\u0005\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010,\u001a\u00020+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bE\u0010FJ\r\u0010H\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020G¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u0004\u0018\u00010G¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u0004\u0018\u00010G¢\u0006\u0004\bM\u0010LJ\r\u0010N\u001a\u00020\b¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u0004\u0018\u00010G¢\u0006\u0004\bP\u0010LJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bS\u0010RJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u0010RJ\u0012\u0010W\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bW\u0010OJ\u0012\u0010X\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bX\u0010OJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bY\u0010ZJ\u0012\u0010[\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0012\u0010]\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b]\u0010\\J\u0012\u0010^\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b^\u0010\\J\u0012\u0010_\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b_\u0010\\J\u0012\u0010`\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b`\u0010\\J\u0012\u0010a\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\ba\u0010bJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bc\u0010UJ\u0012\u0010d\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bd\u0010eJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bf\u0010RJ\u0012\u0010g\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bg\u0010OJ\u0012\u0010h\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bh\u0010OJ\u0012\u0010i\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bi\u0010OJ\u0012\u0010j\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bj\u0010\\J\u0012\u0010k\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bk\u0010\\J\u0012\u0010l\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bl\u0010OJ\u0012\u0010m\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bm\u0010OJ\u0012\u0010n\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bn\u0010oJ\u0012\u0010p\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bp\u0010OJ\u0012\u0010q\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bq\u0010\\J\u0012\u0010r\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\br\u0010\\J\u0012\u0010s\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bs\u0010\\J\u0012\u0010t\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bt\u0010\\J\u0012\u0010u\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bu\u0010\\J\u0012\u0010v\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bv\u0010\\J\u0012\u0010w\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bw\u0010\\J\u0012\u0010x\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bx\u0010OJ\u0010\u0010y\u001a\u00020+HÆ\u0003¢\u0006\u0004\by\u0010zJ\u0012\u0010{\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b{\u0010RJ\u0012\u0010|\u001a\u0004\u0018\u00010.HÆ\u0003¢\u0006\u0004\b|\u0010}J\u0012\u0010~\u001a\u0004\u0018\u000100HÆ\u0003¢\u0006\u0004\b~\u0010\u007fJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010OJ\u0014\u0010\u0081\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010\\J\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0005\b\u0082\u0001\u0010OJ\u0014\u0010\u0083\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010OJ\u0014\u0010\u0084\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0005\b\u0084\u0001\u0010OJ\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010OJ\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010RJ\u0014\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0087\u0001\u0010RJ\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010RJ\u0014\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0089\u0001\u0010RJ\u0014\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008a\u0001\u0010RJ\u0014\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u008b\u0001\u0010RJ\u0015\u0010\u008c\u0001\u001a\u0004\u0018\u00010>HÆ\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0015\u0010\u008e\u0001\u001a\u0004\u0018\u00010>HÆ\u0003¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001J\u0014\u0010\u008f\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0005\b\u008f\u0001\u0010OJ\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0005\b\u0090\u0001\u0010\\J\u0014\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0005\b\u0091\u0001\u0010UJ\u0014\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0005\b\u0092\u0001\u0010UJ¥\u0005\u0010\u0093\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010,\u001a\u00020+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001e\u0010\u0096\u0001\u001a\u00020>2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0012\u0010\u0098\u0001\u001a\u00020GHÖ\u0001¢\u0006\u0005\b\u0098\u0001\u0010IJ\u0012\u0010\u0099\u0001\u001a\u00020\bHÖ\u0001¢\u0006\u0005\b\u0099\u0001\u0010OR(\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0003\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010R\"\u0006\b\u009c\u0001\u0010\u009d\u0001R(\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0004\u0010\u009a\u0001\u001a\u0005\b\u009e\u0001\u0010R\"\u0006\b\u009f\u0001\u0010\u009d\u0001R(\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0006\u0010 \u0001\u001a\u0005\b¡\u0001\u0010U\"\u0006\b¢\u0001\u0010£\u0001R(\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u009a\u0001\u001a\u0005\b¤\u0001\u0010R\"\u0006\b¥\u0001\u0010\u009d\u0001R(\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\t\u0010¦\u0001\u001a\u0005\b§\u0001\u0010O\"\u0006\b¨\u0001\u0010©\u0001R(\u0010\n\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\n\u0010¦\u0001\u001a\u0005\bª\u0001\u0010O\"\u0006\b«\u0001\u0010©\u0001R(\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\f\u0010¬\u0001\u001a\u0005\b\u00ad\u0001\u0010Z\"\u0006\b®\u0001\u0010¯\u0001R(\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010°\u0001\u001a\u0005\b±\u0001\u0010\\\"\u0006\b²\u0001\u0010³\u0001R(\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010°\u0001\u001a\u0005\b´\u0001\u0010\\\"\u0006\bµ\u0001\u0010³\u0001R(\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010°\u0001\u001a\u0005\b¶\u0001\u0010\\\"\u0006\b·\u0001\u0010³\u0001R(\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010°\u0001\u001a\u0005\b¸\u0001\u0010\\\"\u0006\b¹\u0001\u0010³\u0001R(\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010°\u0001\u001a\u0005\bº\u0001\u0010\\\"\u0006\b»\u0001\u0010³\u0001R(\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010¼\u0001\u001a\u0005\b½\u0001\u0010b\"\u0006\b¾\u0001\u0010¿\u0001R(\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010 \u0001\u001a\u0005\bÀ\u0001\u0010U\"\u0006\bÁ\u0001\u0010£\u0001R(\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010Â\u0001\u001a\u0005\bÃ\u0001\u0010e\"\u0006\bÄ\u0001\u0010Å\u0001R(\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010\u009a\u0001\u001a\u0005\bÆ\u0001\u0010R\"\u0006\bÇ\u0001\u0010\u009d\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010¦\u0001\u001a\u0005\bÈ\u0001\u0010O\"\u0006\bÉ\u0001\u0010©\u0001R(\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010¦\u0001\u001a\u0005\bÊ\u0001\u0010O\"\u0006\bË\u0001\u0010©\u0001R(\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010¦\u0001\u001a\u0005\bÌ\u0001\u0010O\"\u0006\bÍ\u0001\u0010©\u0001R(\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010°\u0001\u001a\u0005\bÎ\u0001\u0010\\\"\u0006\bÏ\u0001\u0010³\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010°\u0001\u001a\u0005\bÐ\u0001\u0010\\\"\u0006\bÑ\u0001\u0010³\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010¦\u0001\u001a\u0005\bÒ\u0001\u0010O\"\u0006\bÓ\u0001\u0010©\u0001R(\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010¦\u0001\u001a\u0005\bÔ\u0001\u0010O\"\u0006\bÕ\u0001\u0010©\u0001R(\u0010!\u001a\u0004\u0018\u00010 8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b!\u0010Ö\u0001\u001a\u0005\b×\u0001\u0010o\"\u0006\bØ\u0001\u0010Ù\u0001R(\u0010\"\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\"\u0010¦\u0001\u001a\u0005\bÚ\u0001\u0010O\"\u0006\bÛ\u0001\u0010©\u0001R(\u0010#\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b#\u0010°\u0001\u001a\u0005\bÜ\u0001\u0010\\\"\u0006\bÝ\u0001\u0010³\u0001R(\u0010$\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b$\u0010°\u0001\u001a\u0005\bÞ\u0001\u0010\\\"\u0006\bß\u0001\u0010³\u0001R(\u0010%\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b%\u0010°\u0001\u001a\u0005\bà\u0001\u0010\\\"\u0006\bá\u0001\u0010³\u0001R(\u0010&\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b&\u0010°\u0001\u001a\u0005\bâ\u0001\u0010\\\"\u0006\bã\u0001\u0010³\u0001R(\u0010'\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b'\u0010°\u0001\u001a\u0005\bä\u0001\u0010\\\"\u0006\bå\u0001\u0010³\u0001R(\u0010(\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b(\u0010°\u0001\u001a\u0005\bæ\u0001\u0010\\\"\u0006\bç\u0001\u0010³\u0001R(\u0010)\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b)\u0010°\u0001\u001a\u0005\bè\u0001\u0010\\\"\u0006\bé\u0001\u0010³\u0001R(\u0010*\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b*\u0010¦\u0001\u001a\u0005\bê\u0001\u0010O\"\u0006\bë\u0001\u0010©\u0001R&\u0010,\u001a\u00020+8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b,\u0010ì\u0001\u001a\u0005\bí\u0001\u0010z\"\u0006\bî\u0001\u0010ï\u0001R(\u0010-\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b-\u0010\u009a\u0001\u001a\u0005\bð\u0001\u0010R\"\u0006\bñ\u0001\u0010\u009d\u0001R(\u0010/\u001a\u0004\u0018\u00010.8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b/\u0010ò\u0001\u001a\u0005\bó\u0001\u0010}\"\u0006\bô\u0001\u0010õ\u0001R(\u00101\u001a\u0004\u0018\u0001008\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b1\u0010ö\u0001\u001a\u0005\b÷\u0001\u0010\u007f\"\u0006\bø\u0001\u0010ù\u0001R(\u00102\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b2\u0010¦\u0001\u001a\u0005\bú\u0001\u0010O\"\u0006\bû\u0001\u0010©\u0001R(\u00103\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b3\u0010°\u0001\u001a\u0005\bü\u0001\u0010\\\"\u0006\bý\u0001\u0010³\u0001R(\u00104\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b4\u0010¦\u0001\u001a\u0005\bþ\u0001\u0010O\"\u0006\bÿ\u0001\u0010©\u0001R(\u00105\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b5\u0010¦\u0001\u001a\u0005\b\u0080\u0002\u0010O\"\u0006\b\u0081\u0002\u0010©\u0001R(\u00106\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b6\u0010¦\u0001\u001a\u0005\b\u0082\u0002\u0010O\"\u0006\b\u0083\u0002\u0010©\u0001R(\u00107\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b7\u0010¦\u0001\u001a\u0005\b\u0084\u0002\u0010O\"\u0006\b\u0085\u0002\u0010©\u0001R(\u00108\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b8\u0010\u009a\u0001\u001a\u0005\b\u0086\u0002\u0010R\"\u0006\b\u0087\u0002\u0010\u009d\u0001R(\u00109\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b9\u0010\u009a\u0001\u001a\u0005\b\u0088\u0002\u0010R\"\u0006\b\u0089\u0002\u0010\u009d\u0001R(\u0010:\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b:\u0010\u009a\u0001\u001a\u0005\b\u008a\u0002\u0010R\"\u0006\b\u008b\u0002\u0010\u009d\u0001R(\u0010;\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b;\u0010\u009a\u0001\u001a\u0005\b\u008c\u0002\u0010R\"\u0006\b\u008d\u0002\u0010\u009d\u0001R(\u0010<\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b<\u0010\u009a\u0001\u001a\u0005\b\u008e\u0002\u0010R\"\u0006\b\u008f\u0002\u0010\u009d\u0001R(\u0010=\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b=\u0010\u009a\u0001\u001a\u0005\b\u0090\u0002\u0010R\"\u0006\b\u0091\u0002\u0010\u009d\u0001R)\u0010?\u001a\u0004\u0018\u00010>8\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0005\b?\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u008d\u0001\"\u0006\b\u0094\u0002\u0010\u0095\u0002R)\u0010@\u001a\u0004\u0018\u00010>8\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0005\b@\u0010\u0092\u0002\u001a\u0006\b\u0096\u0002\u0010\u008d\u0001\"\u0006\b\u0097\u0002\u0010\u0095\u0002R(\u0010A\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bA\u0010¦\u0001\u001a\u0005\b\u0098\u0002\u0010O\"\u0006\b\u0099\u0002\u0010©\u0001R(\u0010B\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bB\u0010°\u0001\u001a\u0005\b\u009a\u0002\u0010\\\"\u0006\b\u009b\u0002\u0010³\u0001R(\u0010C\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bC\u0010 \u0001\u001a\u0005\b\u009c\u0002\u0010U\"\u0006\b\u009d\u0002\u0010£\u0001R(\u0010D\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bD\u0010 \u0001\u001a\u0005\b\u009e\u0002\u0010U\"\u0006\b\u009f\u0002\u0010£\u0001"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Order;", "", "", "updatedFields", "brand", "Ljava/util/Date;", "sendTime", "clientCode", "", "clientName", "stock", "Lrico/com/br/library/bull/socketsdk/data/model/Side;", "side", "", FirebaseAnalytics.Param.QUANTITY, "availableQuantity", "cancelQuantity", "filledQuantity", "entryLimitPrice", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "timeInForce", "validityDate", "Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "status", "executions", "clOrderID", "orderId", "comment", "averagePrice", "maxFloor", "uniqueID", "callBackMessage", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "module", "origClOrderID", "entryTriggerPrice", "reductionLimitPrice", "reductionTriggerPrice", "objectiveLimitPrice", "objectiveTriggerPrice", "stopLimitPrice", "stopTriggerPrice", "advisor", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "typeStop", "opportunityId", "Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "executionType", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "orderTicket", "responsible", "reductionQuantity", "senderModule", "tool", "platform", "componentId", "executionTime", "statusExec", "clientVerifyCode", "sendTimeUnix", "validityDateUnix", "executionTimeUnix", "", "canCancel", "canModify", "confirmationID", "adjustPrice", "sendTimeUnixDate", "validityDateUnixDate", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Date;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/Side;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;Ljava/util/Date;Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;Ljava/lang/Long;Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Date;Ljava/util/Date;)V", "", "getSideCode", "()I", "getOrderTicketCode", "getModuleCode", "()Ljava/lang/Integer;", "getStatusCode", "getStatusMessage", "()Ljava/lang/String;", "getTimeInForceCode", "component1", "()Ljava/lang/Long;", "component2", "component3", "()Ljava/util/Date;", "component4", "component5", "component6", "component7", "()Lrico/com/br/library/bull/socketsdk/data/model/Side;", "component8", "()Ljava/lang/Double;", "component9", "component10", "component11", "component12", "component13", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "component14", "component15", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "component35", "component36", "()Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "component37", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "()Ljava/lang/Boolean;", "component51", "component52", "component53", "component54", "component55", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Date;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/Side;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;Ljava/util/Date;Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;Ljava/lang/Long;Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Date;Ljava/util/Date;)Lrico/com/br/library/bull/socketsdk/data/model/Order;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/Long;", "getUpdatedFields", "setUpdatedFields", "(Ljava/lang/Long;)V", "getBrand", "setBrand", "Ljava/util/Date;", "getSendTime", "setSendTime", "(Ljava/util/Date;)V", "getClientCode", "setClientCode", "Ljava/lang/String;", "getClientName", "setClientName", "(Ljava/lang/String;)V", "getStock", "setStock", "Lrico/com/br/library/bull/socketsdk/data/model/Side;", "getSide", "setSide", "(Lrico/com/br/library/bull/socketsdk/data/model/Side;)V", "Ljava/lang/Double;", "getQuantity", "setQuantity", "(Ljava/lang/Double;)V", "getAvailableQuantity", "setAvailableQuantity", "getCancelQuantity", "setCancelQuantity", "getFilledQuantity", "setFilledQuantity", "getEntryLimitPrice", "setEntryLimitPrice", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "getTimeInForce", "setTimeInForce", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;)V", "getValidityDate", "setValidityDate", "Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "getStatus", "setStatus", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;)V", "getExecutions", "setExecutions", "getClOrderID", "setClOrderID", "getOrderId", "setOrderId", "getComment", "setComment", "getAveragePrice", "setAveragePrice", "getMaxFloor", "setMaxFloor", "getUniqueID", "setUniqueID", "getCallBackMessage", "setCallBackMessage", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "getModule", "setModule", "(Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;)V", "getOrigClOrderID", "setOrigClOrderID", "getEntryTriggerPrice", "setEntryTriggerPrice", "getReductionLimitPrice", "setReductionLimitPrice", "getReductionTriggerPrice", "setReductionTriggerPrice", "getObjectiveLimitPrice", "setObjectiveLimitPrice", "getObjectiveTriggerPrice", "setObjectiveTriggerPrice", "getStopLimitPrice", "setStopLimitPrice", "getStopTriggerPrice", "setStopTriggerPrice", "getAdvisor", "setAdvisor", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "getTypeStop", "setTypeStop", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;)V", "getOpportunityId", "setOpportunityId", "Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "getExecutionType", "setExecutionType", "(Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;)V", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "getOrderTicket", "setOrderTicket", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;)V", "getResponsible", "setResponsible", "getReductionQuantity", "setReductionQuantity", "getSenderModule", "setSenderModule", "getTool", "setTool", "getPlatform", "setPlatform", "getComponentId", "setComponentId", "getExecutionTime", "setExecutionTime", "getStatusExec", "setStatusExec", "getClientVerifyCode", "setClientVerifyCode", "getSendTimeUnix", "setSendTimeUnix", "getValidityDateUnix", "setValidityDateUnix", "getExecutionTimeUnix", "setExecutionTimeUnix", "Ljava/lang/Boolean;", "getCanCancel", "setCanCancel", "(Ljava/lang/Boolean;)V", "getCanModify", "setCanModify", "getConfirmationID", "setConfirmationID", "getAdjustPrice", "setAdjustPrice", "getSendTimeUnixDate", "setSendTimeUnixDate", "getValidityDateUnixDate", "setValidityDateUnixDate", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Order {
    private static final String ACCEPTED_FOR_BIDDING = "Registrada na Bolsa";
    private static final String ANNULLED = "Anulada";
    private static final String CANCELED = "Cancelada";
    private static final String CANCEL_SCHEDULE = "Cancelamento Agendado";
    private static final String CONFIRMATION = "Aguardando Aprovação";
    private static final String CONFIRMATION_RECEIVED = "Confirmação recebida";
    private static final String EXECUTE_CANCELED = "Exec/Canc";
    private static final String EXPIRED = "Expirada";
    private static final String MODIFIED_SCHEDULE = "Modificação Agendada";
    private static final String NONE = "Sem Status";
    private static final String PARTIALLY_FILLED = "Parcial";
    private static final String PENDENT = "Pendente";
    private static final String PENDING_CANCEL = "Cancelamento Pendente";
    private static final String PERFORME_CANCEL = "Cancelamento de Negócio";
    private static final String PERFORM_INTEGRED = "Fechada na Íntegra";
    private static final String REJECTED = "Rejeitada";
    private static final String SCHEDULE = "Agendada";
    private static final String SOPPED = "OrdemStop";
    private static final String STRATEGIC = "Ordem Simultanea";
    private static final String SUSPENDED = "Congelada";
    private static final String TRAILING_STOP_CASE = "Stop Case";
    private static final String WAITING = "Aguardando Resposta";
    private Double adjustPrice;
    private String advisor;
    private Double availableQuantity;
    private Double averagePrice;
    private Long brand;
    private String callBackMessage;
    private Boolean canCancel;
    private Boolean canModify;
    private Double cancelQuantity;
    private String clOrderID;
    private Long clientCode;
    private String clientName;
    private Long clientVerifyCode;
    private String comment;
    private String componentId;
    private String confirmationID;
    private Double entryLimitPrice;
    private Double entryTriggerPrice;
    private Long executionTime;
    private Long executionTimeUnix;
    private StrategyExecution executionType;
    private Long executions;
    private Double filledQuantity;
    private Double maxFloor;
    private TradeModule module;
    private Double objectiveLimitPrice;
    private Double objectiveTriggerPrice;
    private Long opportunityId;
    private String orderId;
    private OrderTicket orderTicket;
    private String origClOrderID;
    private String platform;
    private Double quantity;
    private Double reductionLimitPrice;
    private Double reductionQuantity;
    private Double reductionTriggerPrice;
    private String responsible;
    private Date sendTime;
    private Long sendTimeUnix;
    private Date sendTimeUnixDate;
    private String senderModule;
    private Side side;
    private OrderStatus status;
    private Long statusExec;
    private String stock;
    private Double stopLimitPrice;
    private Double stopTriggerPrice;
    private OrderTimeInForce timeInForce;
    private String tool;
    private TypeStop typeStop;
    private String uniqueID;
    private Long updatedFields;
    private Date validityDate;
    private Long validityDateUnix;
    private Date validityDateUnixDate;

    public Order(Long l, Long l2, Date date, Long l3, String str, String str2, Side side, Double d, Double d2, Double d3, Double d4, Double d5, OrderTimeInForce orderTimeInForce, Date date2, OrderStatus orderStatus, Long l4, String str3, String str4, String str5, Double d6, Double d7, String str6, String str7, TradeModule tradeModule, String str8, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, String str9, TypeStop typeStop, Long l5, StrategyExecution strategyExecution, OrderTicket orderTicket, String str10, Double d15, String str11, String str12, String str13, String str14, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Boolean bool, Boolean bool2, String str15, Double d16, Date date3, Date date4) {
        Intrinsics.checkNotNullParameter(typeStop, "");
        this.updatedFields = l;
        this.brand = l2;
        this.sendTime = date;
        this.clientCode = l3;
        this.clientName = str;
        this.stock = str2;
        this.side = side;
        this.quantity = d;
        this.availableQuantity = d2;
        this.cancelQuantity = d3;
        this.filledQuantity = d4;
        this.entryLimitPrice = d5;
        this.timeInForce = orderTimeInForce;
        this.validityDate = date2;
        this.status = orderStatus;
        this.executions = l4;
        this.clOrderID = str3;
        this.orderId = str4;
        this.comment = str5;
        this.averagePrice = d6;
        this.maxFloor = d7;
        this.uniqueID = str6;
        this.callBackMessage = str7;
        this.module = tradeModule;
        this.origClOrderID = str8;
        this.entryTriggerPrice = d8;
        this.reductionLimitPrice = d9;
        this.reductionTriggerPrice = d10;
        this.objectiveLimitPrice = d11;
        this.objectiveTriggerPrice = d12;
        this.stopLimitPrice = d13;
        this.stopTriggerPrice = d14;
        this.advisor = str9;
        this.typeStop = typeStop;
        this.opportunityId = l5;
        this.executionType = strategyExecution;
        this.orderTicket = orderTicket;
        this.responsible = str10;
        this.reductionQuantity = d15;
        this.senderModule = str11;
        this.tool = str12;
        this.platform = str13;
        this.componentId = str14;
        this.executionTime = l6;
        this.statusExec = l7;
        this.clientVerifyCode = l8;
        this.sendTimeUnix = l9;
        this.validityDateUnix = l10;
        this.executionTimeUnix = l11;
        this.canCancel = bool;
        this.canModify = bool2;
        this.confirmationID = str15;
        this.adjustPrice = d16;
        this.sendTimeUnixDate = date3;
        this.validityDateUnixDate = date4;
    }

    public /* synthetic */ Order(Long l, Long l2, Date date, Long l3, String str, String str2, Side side, Double d, Double d2, Double d3, Double d4, Double d5, OrderTimeInForce orderTimeInForce, Date date2, OrderStatus orderStatus, Long l4, String str3, String str4, String str5, Double d6, Double d7, String str6, String str7, TradeModule tradeModule, String str8, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, String str9, TypeStop typeStop, Long l5, StrategyExecution strategyExecution, OrderTicket orderTicket, String str10, Double d15, String str11, String str12, String str13, String str14, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Boolean bool, Boolean bool2, String str15, Double d16, Date date3, Date date4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : date, (i & 8) != 0 ? null : l3, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : side, (i & 128) != 0 ? null : d, (i & 256) != 0 ? null : d2, (i & 512) != 0 ? null : d3, (i & 1024) != 0 ? null : d4, (i & 2048) != 0 ? null : d5, (i & 4096) != 0 ? null : orderTimeInForce, (i & 8192) != 0 ? null : date2, (i & 16384) != 0 ? null : orderStatus, (i & 32768) != 0 ? null : l4, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str3, (i & 131072) != 0 ? null : str4, (i & 262144) != 0 ? null : str5, (i & 524288) != 0 ? null : d6, (i & 1048576) != 0 ? null : d7, (i & 2097152) != 0 ? null : str6, (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? null : str7, (i & 8388608) != 0 ? null : tradeModule, (i & 16777216) != 0 ? null : str8, (i & 33554432) != 0 ? null : d8, (i & 67108864) != 0 ? null : d9, (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : d10, (i & 268435456) != 0 ? null : d11, (i & 536870912) != 0 ? null : d12, (i & 1073741824) != 0 ? null : d13, (i & Integer.MIN_VALUE) != 0 ? null : d14, (i2 & 1) != 0 ? null : str9, typeStop, (i2 & 4) != 0 ? null : l5, (i2 & 8) != 0 ? null : strategyExecution, (i2 & 16) != 0 ? null : orderTicket, (i2 & 32) != 0 ? null : str10, (i2 & 64) != 0 ? null : d15, (i2 & 128) != 0 ? null : str11, (i2 & 256) != 0 ? null : str12, (i2 & 512) != 0 ? null : str13, (i2 & 1024) != 0 ? null : str14, (i2 & 2048) != 0 ? null : l6, (i2 & 4096) != 0 ? null : l7, (i2 & 8192) != 0 ? null : l8, (i2 & 16384) != 0 ? null : l9, (32768 & i2) != 0 ? null : l10, (65536 & i2) != 0 ? null : l11, (i2 & 131072) != 0 ? null : bool, (i2 & 262144) != 0 ? null : bool2, (i2 & 524288) != 0 ? null : str15, (i2 & 1048576) != 0 ? null : d16, (i2 & 2097152) != 0 ? null : date3, (i2 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? null : date4);
    }

    public final int getSideCode() {
        Side side = this.side;
        if (side == null) {
            side = Side.BUY;
        }
        return side.getCode();
    }

    public final int getOrderTicketCode() {
        OrderTicket orderTicket = this.orderTicket;
        if (orderTicket == null) {
            orderTicket = OrderTicket.UNKNOWN;
        }
        return orderTicket.getCode();
    }

    public final Integer getModuleCode() {
        TradeModule tradeModule = this.module;
        if (tradeModule != null) {
            return Integer.valueOf(tradeModule.getCode());
        }
        return null;
    }

    public final Integer getStatusCode() {
        OrderStatus orderStatus = this.status;
        if (orderStatus != null) {
            return Integer.valueOf(orderStatus.getCode());
        }
        return null;
    }

    public final String getStatusMessage() {
        OrderStatus orderStatus = this.status;
        switch (orderStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[orderStatus.ordinal()]) {
            case 1:
                return NONE;
            case 2:
                return PERFORM_INTEGRED;
            case 3:
                return CANCELED;
            case 4:
                return PARTIALLY_FILLED;
            case 5:
            case 6:
            case 7:
                return PENDENT;
            case 8:
                return REJECTED;
            case 9:
                return PERFORME_CANCEL;
            case 10:
                return PENDING_CANCEL;
            case 11:
            case 12:
            case 13:
                return WAITING;
            case 14:
                return SCHEDULE;
            case 15:
                return ACCEPTED_FOR_BIDDING;
            case 16:
                return ANNULLED;
            case 17:
                return SUSPENDED;
            case 18:
                return EXPIRED;
            case 19:
                return SOPPED;
            case 20:
                return MODIFIED_SCHEDULE;
            case 21:
                return CANCEL_SCHEDULE;
            case 22:
                return STRATEGIC;
            case 23:
                return CONFIRMATION;
            case 24:
                return CONFIRMATION_RECEIVED;
            case 25:
                return EXECUTE_CANCELED;
            case 26:
                return TRAILING_STOP_CASE;
            default:
                return Global.HYPHEN;
        }
    }

    public final Integer getTimeInForceCode() {
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        if (orderTimeInForce != null) {
            return Integer.valueOf(orderTimeInForce.getCode());
        }
        return null;
    }

    public final String toString() {
        Long l = this.updatedFields;
        Long l2 = this.brand;
        Date date = this.sendTime;
        Long l3 = this.clientCode;
        String str = this.clientName;
        String str2 = this.stock;
        Side side = this.side;
        Double d = this.quantity;
        Double d2 = this.availableQuantity;
        Double d3 = this.cancelQuantity;
        Double d4 = this.filledQuantity;
        Double d5 = this.entryLimitPrice;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        Date date2 = this.validityDate;
        OrderStatus orderStatus = this.status;
        Long l4 = this.executions;
        String str3 = this.clOrderID;
        String str4 = this.orderId;
        String str5 = this.comment;
        Double d6 = this.averagePrice;
        Double d7 = this.maxFloor;
        String str6 = this.uniqueID;
        String str7 = this.callBackMessage;
        TradeModule tradeModule = this.module;
        String str8 = this.origClOrderID;
        Double d8 = this.entryTriggerPrice;
        Double d9 = this.reductionLimitPrice;
        Double d10 = this.reductionTriggerPrice;
        Double d11 = this.objectiveLimitPrice;
        Double d12 = this.objectiveTriggerPrice;
        Double d13 = this.stopLimitPrice;
        Double d14 = this.stopTriggerPrice;
        String str9 = this.advisor;
        TypeStop typeStop = this.typeStop;
        Long l5 = this.opportunityId;
        StrategyExecution strategyExecution = this.executionType;
        OrderTicket orderTicket = this.orderTicket;
        String str10 = this.responsible;
        Double d15 = this.reductionQuantity;
        String str11 = this.senderModule;
        String str12 = this.tool;
        String str13 = this.platform;
        String str14 = this.componentId;
        Long l6 = this.executionTime;
        Long l7 = this.statusExec;
        Long l8 = this.clientVerifyCode;
        Long l9 = this.sendTimeUnix;
        Long l10 = this.validityDateUnix;
        Long l11 = this.executionTimeUnix;
        Boolean bool = this.canCancel;
        Boolean bool2 = this.canModify;
        String str15 = this.confirmationID;
        Double d16 = this.adjustPrice;
        Date date3 = this.sendTimeUnixDate;
        Date date4 = this.validityDateUnixDate;
        StringBuilder sb = new StringBuilder("Order(updatedFields=");
        sb.append(l);
        sb.append(", brand=");
        sb.append(l2);
        sb.append(", sendTime=");
        sb.append(date);
        sb.append(", clientCode=");
        sb.append(l3);
        sb.append(", clientName=");
        sb.append(str);
        sb.append(", stock=");
        sb.append(str2);
        sb.append(", side=");
        sb.append(side);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", availableQuantity=");
        sb.append(d2);
        sb.append(", cancelQuantity=");
        sb.append(d3);
        sb.append(", filledQuantity=");
        sb.append(d4);
        sb.append(", entryLimitPrice=");
        sb.append(d5);
        sb.append(", timeInForce=");
        sb.append(orderTimeInForce);
        sb.append(", validityDate=");
        sb.append(date2);
        sb.append(", status=");
        sb.append(orderStatus);
        sb.append(", executions=");
        sb.append(l4);
        sb.append(", clOrderID=");
        sb.append(str3);
        sb.append(", orderId=");
        sb.append(str4);
        sb.append(", comment=");
        sb.append(str5);
        sb.append(", averagePrice=");
        sb.append(d6);
        sb.append(", maxFloor=");
        sb.append(d7);
        sb.append(", uniqueID=");
        sb.append(str6);
        sb.append(", callBackMessage=");
        sb.append(str7);
        sb.append(", module=");
        sb.append(tradeModule);
        sb.append(", origClOrderID=");
        sb.append(str8);
        sb.append(", entryTriggerPrice=");
        sb.append(d8);
        sb.append(", reductionLimitPrice=");
        sb.append(d9);
        sb.append(", reductionTriggerPrice=");
        sb.append(d10);
        sb.append(", objectiveLimitPrice=");
        sb.append(d11);
        sb.append(", objectiveTriggerPrice=");
        sb.append(d12);
        sb.append(", stopLimitPrice=");
        sb.append(d13);
        sb.append(", stopTriggerPrice=");
        sb.append(d14);
        sb.append(", advisor=");
        sb.append(str9);
        sb.append(", typeStop=");
        sb.append(typeStop);
        sb.append(", opportunityId=");
        sb.append(l5);
        sb.append(", executionType=");
        sb.append(strategyExecution);
        sb.append(", orderTicket=");
        sb.append(orderTicket);
        sb.append(", responsible=");
        sb.append(str10);
        sb.append(", reductionQuantity=");
        sb.append(d15);
        sb.append(", senderModule=");
        sb.append(str11);
        sb.append(", tool=");
        sb.append(str12);
        sb.append(", platform=");
        sb.append(str13);
        sb.append(", componentId=");
        sb.append(str14);
        sb.append(", executionTime=");
        sb.append(l6);
        sb.append(", statusExec=");
        sb.append(l7);
        sb.append(", clientVerifyCode=");
        sb.append(l8);
        sb.append(", sendTimeUnix=");
        sb.append(l9);
        sb.append(", validityDateUnix=");
        sb.append(l10);
        sb.append(", executionTimeUnix=");
        sb.append(l11);
        sb.append(", canCancel=");
        sb.append(bool);
        sb.append(", canModify=");
        sb.append(bool2);
        sb.append(", confirmationID=");
        sb.append(str15);
        sb.append(", adjustPrice=");
        sb.append(d16);
        sb.append(", sendTimeUnixDate=");
        sb.append(date3);
        sb.append(", validityDateUnixDate=");
        sb.append(date4);
        sb.append(")");
        return sb.toString();
    }

    public final void setValidityDateUnixDate(Date date) {
        this.validityDateUnixDate = date;
    }

    public final void setValidityDateUnix(Long l) {
        this.validityDateUnix = l;
    }

    public final void setValidityDate(Date date) {
        this.validityDate = date;
    }

    public final void setUpdatedFields(Long l) {
        this.updatedFields = l;
    }

    public final void setUniqueID(String str) {
        this.uniqueID = str;
    }

    public final void setTypeStop(TypeStop typeStop) {
        Intrinsics.checkNotNullParameter(typeStop, "");
        this.typeStop = typeStop;
    }

    public final void setTool(String str) {
        this.tool = str;
    }

    public final void setTimeInForce(OrderTimeInForce orderTimeInForce) {
        this.timeInForce = orderTimeInForce;
    }

    public final void setStopTriggerPrice(Double d) {
        this.stopTriggerPrice = d;
    }

    public final void setStopLimitPrice(Double d) {
        this.stopLimitPrice = d;
    }

    public final void setStock(String str) {
        this.stock = str;
    }

    public final void setStatusExec(Long l) {
        this.statusExec = l;
    }

    public final void setStatus(OrderStatus orderStatus) {
        this.status = orderStatus;
    }

    public final void setSide(Side side) {
        this.side = side;
    }

    public final void setSenderModule(String str) {
        this.senderModule = str;
    }

    public final void setSendTimeUnixDate(Date date) {
        this.sendTimeUnixDate = date;
    }

    public final void setSendTimeUnix(Long l) {
        this.sendTimeUnix = l;
    }

    public final void setSendTime(Date date) {
        this.sendTime = date;
    }

    public final void setResponsible(String str) {
        this.responsible = str;
    }

    public final void setReductionTriggerPrice(Double d) {
        this.reductionTriggerPrice = d;
    }

    public final void setReductionQuantity(Double d) {
        this.reductionQuantity = d;
    }

    public final void setReductionLimitPrice(Double d) {
        this.reductionLimitPrice = d;
    }

    public final void setQuantity(Double d) {
        this.quantity = d;
    }

    public final void setPlatform(String str) {
        this.platform = str;
    }

    public final void setOrigClOrderID(String str) {
        this.origClOrderID = str;
    }

    public final void setOrderTicket(OrderTicket orderTicket) {
        this.orderTicket = orderTicket;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setOpportunityId(Long l) {
        this.opportunityId = l;
    }

    public final void setObjectiveTriggerPrice(Double d) {
        this.objectiveTriggerPrice = d;
    }

    public final void setObjectiveLimitPrice(Double d) {
        this.objectiveLimitPrice = d;
    }

    public final void setModule(TradeModule tradeModule) {
        this.module = tradeModule;
    }

    public final void setMaxFloor(Double d) {
        this.maxFloor = d;
    }

    public final void setFilledQuantity(Double d) {
        this.filledQuantity = d;
    }

    public final void setExecutions(Long l) {
        this.executions = l;
    }

    public final void setExecutionType(StrategyExecution strategyExecution) {
        this.executionType = strategyExecution;
    }

    public final void setExecutionTimeUnix(Long l) {
        this.executionTimeUnix = l;
    }

    public final void setExecutionTime(Long l) {
        this.executionTime = l;
    }

    public final void setEntryTriggerPrice(Double d) {
        this.entryTriggerPrice = d;
    }

    public final void setEntryLimitPrice(Double d) {
        this.entryLimitPrice = d;
    }

    public final void setConfirmationID(String str) {
        this.confirmationID = str;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setClientVerifyCode(Long l) {
        this.clientVerifyCode = l;
    }

    public final void setClientName(String str) {
        this.clientName = str;
    }

    public final void setClientCode(Long l) {
        this.clientCode = l;
    }

    public final void setClOrderID(String str) {
        this.clOrderID = str;
    }

    public final void setCancelQuantity(Double d) {
        this.cancelQuantity = d;
    }

    public final void setCanModify(Boolean bool) {
        this.canModify = bool;
    }

    public final void setCanCancel(Boolean bool) {
        this.canCancel = bool;
    }

    public final void setCallBackMessage(String str) {
        this.callBackMessage = str;
    }

    public final void setBrand(Long l) {
        this.brand = l;
    }

    public final void setAveragePrice(Double d) {
        this.averagePrice = d;
    }

    public final void setAvailableQuantity(Double d) {
        this.availableQuantity = d;
    }

    public final void setAdvisor(String str) {
        this.advisor = str;
    }

    public final void setAdjustPrice(Double d) {
        this.adjustPrice = d;
    }

    public final int hashCode() {
        Long l = this.updatedFields;
        int iHashCode = l == null ? 0 : l.hashCode();
        Long l2 = this.brand;
        int iHashCode2 = l2 == null ? 0 : l2.hashCode();
        Date date = this.sendTime;
        int iHashCode3 = date == null ? 0 : date.hashCode();
        Long l3 = this.clientCode;
        int iHashCode4 = l3 == null ? 0 : l3.hashCode();
        String str = this.clientName;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.stock;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        Side side = this.side;
        int iHashCode7 = side == null ? 0 : side.hashCode();
        Double d = this.quantity;
        int iHashCode8 = d == null ? 0 : d.hashCode();
        Double d2 = this.availableQuantity;
        int iHashCode9 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.cancelQuantity;
        int iHashCode10 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.filledQuantity;
        int iHashCode11 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.entryLimitPrice;
        int iHashCode12 = d5 == null ? 0 : d5.hashCode();
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int iHashCode13 = orderTimeInForce == null ? 0 : orderTimeInForce.hashCode();
        Date date2 = this.validityDate;
        int iHashCode14 = date2 == null ? 0 : date2.hashCode();
        OrderStatus orderStatus = this.status;
        int iHashCode15 = orderStatus == null ? 0 : orderStatus.hashCode();
        Long l4 = this.executions;
        int iHashCode16 = l4 == null ? 0 : l4.hashCode();
        String str3 = this.clOrderID;
        int iHashCode17 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.orderId;
        int iHashCode18 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.comment;
        int iHashCode19 = str5 == null ? 0 : str5.hashCode();
        Double d6 = this.averagePrice;
        int iHashCode20 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.maxFloor;
        int iHashCode21 = d7 == null ? 0 : d7.hashCode();
        String str6 = this.uniqueID;
        int iHashCode22 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.callBackMessage;
        int iHashCode23 = str7 == null ? 0 : str7.hashCode();
        TradeModule tradeModule = this.module;
        int iHashCode24 = tradeModule == null ? 0 : tradeModule.hashCode();
        String str8 = this.origClOrderID;
        int iHashCode25 = str8 == null ? 0 : str8.hashCode();
        Double d8 = this.entryTriggerPrice;
        int iHashCode26 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.reductionLimitPrice;
        int iHashCode27 = d9 == null ? 0 : d9.hashCode();
        Double d10 = this.reductionTriggerPrice;
        int iHashCode28 = d10 == null ? 0 : d10.hashCode();
        Double d11 = this.objectiveLimitPrice;
        int iHashCode29 = d11 == null ? 0 : d11.hashCode();
        Double d12 = this.objectiveTriggerPrice;
        int iHashCode30 = d12 == null ? 0 : d12.hashCode();
        Double d13 = this.stopLimitPrice;
        int iHashCode31 = d13 == null ? 0 : d13.hashCode();
        Double d14 = this.stopTriggerPrice;
        int iHashCode32 = d14 == null ? 0 : d14.hashCode();
        String str9 = this.advisor;
        int iHashCode33 = str9 == null ? 0 : str9.hashCode();
        int iHashCode34 = this.typeStop.hashCode();
        Long l5 = this.opportunityId;
        int iHashCode35 = l5 == null ? 0 : l5.hashCode();
        StrategyExecution strategyExecution = this.executionType;
        int iHashCode36 = strategyExecution == null ? 0 : strategyExecution.hashCode();
        OrderTicket orderTicket = this.orderTicket;
        int iHashCode37 = orderTicket == null ? 0 : orderTicket.hashCode();
        String str10 = this.responsible;
        int iHashCode38 = str10 == null ? 0 : str10.hashCode();
        Double d15 = this.reductionQuantity;
        int iHashCode39 = d15 == null ? 0 : d15.hashCode();
        String str11 = this.senderModule;
        int iHashCode40 = str11 == null ? 0 : str11.hashCode();
        String str12 = this.tool;
        int iHashCode41 = str12 == null ? 0 : str12.hashCode();
        String str13 = this.platform;
        int iHashCode42 = str13 == null ? 0 : str13.hashCode();
        String str14 = this.componentId;
        int iHashCode43 = str14 == null ? 0 : str14.hashCode();
        Long l6 = this.executionTime;
        int iHashCode44 = l6 == null ? 0 : l6.hashCode();
        Long l7 = this.statusExec;
        int iHashCode45 = l7 == null ? 0 : l7.hashCode();
        Long l8 = this.clientVerifyCode;
        int iHashCode46 = l8 == null ? 0 : l8.hashCode();
        Long l9 = this.sendTimeUnix;
        int iHashCode47 = l9 == null ? 0 : l9.hashCode();
        Long l10 = this.validityDateUnix;
        int iHashCode48 = l10 == null ? 0 : l10.hashCode();
        Long l11 = this.executionTimeUnix;
        int iHashCode49 = l11 == null ? 0 : l11.hashCode();
        Boolean bool = this.canCancel;
        int iHashCode50 = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.canModify;
        int iHashCode51 = bool2 == null ? 0 : bool2.hashCode();
        String str15 = this.confirmationID;
        int iHashCode52 = str15 == null ? 0 : str15.hashCode();
        Double d16 = this.adjustPrice;
        int iHashCode53 = d16 == null ? 0 : d16.hashCode();
        Date date3 = this.sendTimeUnixDate;
        int iHashCode54 = date3 == null ? 0 : date3.hashCode();
        Date date4 = this.validityDateUnixDate;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + iHashCode26) * 31) + iHashCode27) * 31) + iHashCode28) * 31) + iHashCode29) * 31) + iHashCode30) * 31) + iHashCode31) * 31) + iHashCode32) * 31) + iHashCode33) * 31) + iHashCode34) * 31) + iHashCode35) * 31) + iHashCode36) * 31) + iHashCode37) * 31) + iHashCode38) * 31) + iHashCode39) * 31) + iHashCode40) * 31) + iHashCode41) * 31) + iHashCode42) * 31) + iHashCode43) * 31) + iHashCode44) * 31) + iHashCode45) * 31) + iHashCode46) * 31) + iHashCode47) * 31) + iHashCode48) * 31) + iHashCode49) * 31) + iHashCode50) * 31) + iHashCode51) * 31) + iHashCode52) * 31) + iHashCode53) * 31) + iHashCode54) * 31) + (date4 != null ? date4.hashCode() : 0);
    }

    public final Date getValidityDateUnixDate() {
        return this.validityDateUnixDate;
    }

    public final Long getValidityDateUnix() {
        return this.validityDateUnix;
    }

    public final Date getValidityDate() {
        return this.validityDate;
    }

    public final Long getUpdatedFields() {
        return this.updatedFields;
    }

    public final String getUniqueID() {
        return this.uniqueID;
    }

    public final TypeStop getTypeStop() {
        return this.typeStop;
    }

    public final String getTool() {
        return this.tool;
    }

    public final OrderTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final Double getStopTriggerPrice() {
        return this.stopTriggerPrice;
    }

    public final Double getStopLimitPrice() {
        return this.stopLimitPrice;
    }

    public final String getStock() {
        return this.stock;
    }

    public final Long getStatusExec() {
        return this.statusExec;
    }

    public final OrderStatus getStatus() {
        return this.status;
    }

    public final Side getSide() {
        return this.side;
    }

    public final String getSenderModule() {
        return this.senderModule;
    }

    public final Date getSendTimeUnixDate() {
        return this.sendTimeUnixDate;
    }

    public final Long getSendTimeUnix() {
        return this.sendTimeUnix;
    }

    public final Date getSendTime() {
        return this.sendTime;
    }

    public final String getResponsible() {
        return this.responsible;
    }

    public final Double getReductionTriggerPrice() {
        return this.reductionTriggerPrice;
    }

    public final Double getReductionQuantity() {
        return this.reductionQuantity;
    }

    public final Double getReductionLimitPrice() {
        return this.reductionLimitPrice;
    }

    public final Double getQuantity() {
        return this.quantity;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getOrigClOrderID() {
        return this.origClOrderID;
    }

    public final OrderTicket getOrderTicket() {
        return this.orderTicket;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final Long getOpportunityId() {
        return this.opportunityId;
    }

    public final Double getObjectiveTriggerPrice() {
        return this.objectiveTriggerPrice;
    }

    public final Double getObjectiveLimitPrice() {
        return this.objectiveLimitPrice;
    }

    public final TradeModule getModule() {
        return this.module;
    }

    public final Double getMaxFloor() {
        return this.maxFloor;
    }

    public final Double getFilledQuantity() {
        return this.filledQuantity;
    }

    public final Long getExecutions() {
        return this.executions;
    }

    public final StrategyExecution getExecutionType() {
        return this.executionType;
    }

    public final Long getExecutionTimeUnix() {
        return this.executionTimeUnix;
    }

    public final Long getExecutionTime() {
        return this.executionTime;
    }

    public final Double getEntryTriggerPrice() {
        return this.entryTriggerPrice;
    }

    public final Double getEntryLimitPrice() {
        return this.entryLimitPrice;
    }

    public final String getConfirmationID() {
        return this.confirmationID;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getComment() {
        return this.comment;
    }

    public final Long getClientVerifyCode() {
        return this.clientVerifyCode;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final Long getClientCode() {
        return this.clientCode;
    }

    public final String getClOrderID() {
        return this.clOrderID;
    }

    public final Double getCancelQuantity() {
        return this.cancelQuantity;
    }

    public final Boolean getCanModify() {
        return this.canModify;
    }

    public final Boolean getCanCancel() {
        return this.canCancel;
    }

    public final String getCallBackMessage() {
        return this.callBackMessage;
    }

    public final Long getBrand() {
        return this.brand;
    }

    public final Double getAveragePrice() {
        return this.averagePrice;
    }

    public final Double getAvailableQuantity() {
        return this.availableQuantity;
    }

    public final String getAdvisor() {
        return this.advisor;
    }

    public final Double getAdjustPrice() {
        return this.adjustPrice;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Order)) {
            return false;
        }
        Order order = (Order) other;
        return Intrinsics.areEqual(this.updatedFields, order.updatedFields) && Intrinsics.areEqual(this.brand, order.brand) && Intrinsics.areEqual(this.sendTime, order.sendTime) && Intrinsics.areEqual(this.clientCode, order.clientCode) && Intrinsics.areEqual(this.clientName, order.clientName) && Intrinsics.areEqual(this.stock, order.stock) && this.side == order.side && Intrinsics.areEqual((Object) this.quantity, (Object) order.quantity) && Intrinsics.areEqual((Object) this.availableQuantity, (Object) order.availableQuantity) && Intrinsics.areEqual((Object) this.cancelQuantity, (Object) order.cancelQuantity) && Intrinsics.areEqual((Object) this.filledQuantity, (Object) order.filledQuantity) && Intrinsics.areEqual((Object) this.entryLimitPrice, (Object) order.entryLimitPrice) && this.timeInForce == order.timeInForce && Intrinsics.areEqual(this.validityDate, order.validityDate) && this.status == order.status && Intrinsics.areEqual(this.executions, order.executions) && Intrinsics.areEqual(this.clOrderID, order.clOrderID) && Intrinsics.areEqual(this.orderId, order.orderId) && Intrinsics.areEqual(this.comment, order.comment) && Intrinsics.areEqual((Object) this.averagePrice, (Object) order.averagePrice) && Intrinsics.areEqual((Object) this.maxFloor, (Object) order.maxFloor) && Intrinsics.areEqual(this.uniqueID, order.uniqueID) && Intrinsics.areEqual(this.callBackMessage, order.callBackMessage) && this.module == order.module && Intrinsics.areEqual(this.origClOrderID, order.origClOrderID) && Intrinsics.areEqual((Object) this.entryTriggerPrice, (Object) order.entryTriggerPrice) && Intrinsics.areEqual((Object) this.reductionLimitPrice, (Object) order.reductionLimitPrice) && Intrinsics.areEqual((Object) this.reductionTriggerPrice, (Object) order.reductionTriggerPrice) && Intrinsics.areEqual((Object) this.objectiveLimitPrice, (Object) order.objectiveLimitPrice) && Intrinsics.areEqual((Object) this.objectiveTriggerPrice, (Object) order.objectiveTriggerPrice) && Intrinsics.areEqual((Object) this.stopLimitPrice, (Object) order.stopLimitPrice) && Intrinsics.areEqual((Object) this.stopTriggerPrice, (Object) order.stopTriggerPrice) && Intrinsics.areEqual(this.advisor, order.advisor) && this.typeStop == order.typeStop && Intrinsics.areEqual(this.opportunityId, order.opportunityId) && this.executionType == order.executionType && this.orderTicket == order.orderTicket && Intrinsics.areEqual(this.responsible, order.responsible) && Intrinsics.areEqual((Object) this.reductionQuantity, (Object) order.reductionQuantity) && Intrinsics.areEqual(this.senderModule, order.senderModule) && Intrinsics.areEqual(this.tool, order.tool) && Intrinsics.areEqual(this.platform, order.platform) && Intrinsics.areEqual(this.componentId, order.componentId) && Intrinsics.areEqual(this.executionTime, order.executionTime) && Intrinsics.areEqual(this.statusExec, order.statusExec) && Intrinsics.areEqual(this.clientVerifyCode, order.clientVerifyCode) && Intrinsics.areEqual(this.sendTimeUnix, order.sendTimeUnix) && Intrinsics.areEqual(this.validityDateUnix, order.validityDateUnix) && Intrinsics.areEqual(this.executionTimeUnix, order.executionTimeUnix) && Intrinsics.areEqual(this.canCancel, order.canCancel) && Intrinsics.areEqual(this.canModify, order.canModify) && Intrinsics.areEqual(this.confirmationID, order.confirmationID) && Intrinsics.areEqual((Object) this.adjustPrice, (Object) order.adjustPrice) && Intrinsics.areEqual(this.sendTimeUnixDate, order.sendTimeUnixDate) && Intrinsics.areEqual(this.validityDateUnixDate, order.validityDateUnixDate);
    }

    public final Order copy(Long updatedFields, Long brand, Date sendTime, Long clientCode, String clientName, String stock, Side side, Double quantity, Double availableQuantity, Double cancelQuantity, Double filledQuantity, Double entryLimitPrice, OrderTimeInForce timeInForce, Date validityDate, OrderStatus status, Long executions, String clOrderID, String orderId, String comment, Double averagePrice, Double maxFloor, String uniqueID, String callBackMessage, TradeModule module, String origClOrderID, Double entryTriggerPrice, Double reductionLimitPrice, Double reductionTriggerPrice, Double objectiveLimitPrice, Double objectiveTriggerPrice, Double stopLimitPrice, Double stopTriggerPrice, String advisor, TypeStop typeStop, Long opportunityId, StrategyExecution executionType, OrderTicket orderTicket, String responsible, Double reductionQuantity, String senderModule, String tool, String platform, String componentId, Long executionTime, Long statusExec, Long clientVerifyCode, Long sendTimeUnix, Long validityDateUnix, Long executionTimeUnix, Boolean canCancel, Boolean canModify, String confirmationID, Double adjustPrice, Date sendTimeUnixDate, Date validityDateUnixDate) {
        Intrinsics.checkNotNullParameter(typeStop, "");
        return new Order(updatedFields, brand, sendTime, clientCode, clientName, stock, side, quantity, availableQuantity, cancelQuantity, filledQuantity, entryLimitPrice, timeInForce, validityDate, status, executions, clOrderID, orderId, comment, averagePrice, maxFloor, uniqueID, callBackMessage, module, origClOrderID, entryTriggerPrice, reductionLimitPrice, reductionTriggerPrice, objectiveLimitPrice, objectiveTriggerPrice, stopLimitPrice, stopTriggerPrice, advisor, typeStop, opportunityId, executionType, orderTicket, responsible, reductionQuantity, senderModule, tool, platform, componentId, executionTime, statusExec, clientVerifyCode, sendTimeUnix, validityDateUnix, executionTimeUnix, canCancel, canModify, confirmationID, adjustPrice, sendTimeUnixDate, validityDateUnixDate);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getAvailableQuantity() {
        return this.availableQuantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Side getSide() {
        return this.side;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStock() {
        return this.stock;
    }

    /* JADX INFO: renamed from: component55, reason: from getter */
    public final Date getValidityDateUnixDate() {
        return this.validityDateUnixDate;
    }

    /* JADX INFO: renamed from: component54, reason: from getter */
    public final Date getSendTimeUnixDate() {
        return this.sendTimeUnixDate;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final Double getAdjustPrice() {
        return this.adjustPrice;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getConfirmationID() {
        return this.confirmationID;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final Boolean getCanModify() {
        return this.canModify;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final Boolean getCanCancel() {
        return this.canCancel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientName() {
        return this.clientName;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final Long getExecutionTimeUnix() {
        return this.executionTimeUnix;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final Long getValidityDateUnix() {
        return this.validityDateUnix;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final Long getSendTimeUnix() {
        return this.sendTimeUnix;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final Long getClientVerifyCode() {
        return this.clientVerifyCode;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final Long getStatusExec() {
        return this.statusExec;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final Long getExecutionTime() {
        return this.executionTime;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getSenderModule() {
        return this.senderModule;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getClientCode() {
        return this.clientCode;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Double getReductionQuantity() {
        return this.reductionQuantity;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getResponsible() {
        return this.responsible;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final OrderTicket getOrderTicket() {
        return this.orderTicket;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final StrategyExecution getExecutionType() {
        return this.executionType;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Long getOpportunityId() {
        return this.opportunityId;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final TypeStop getTypeStop() {
        return this.typeStop;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getAdvisor() {
        return this.advisor;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Double getStopTriggerPrice() {
        return this.stopTriggerPrice;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Double getStopLimitPrice() {
        return this.stopLimitPrice;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Double getObjectiveTriggerPrice() {
        return this.objectiveTriggerPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getSendTime() {
        return this.sendTime;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Double getObjectiveLimitPrice() {
        return this.objectiveLimitPrice;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Double getReductionTriggerPrice() {
        return this.reductionTriggerPrice;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Double getReductionLimitPrice() {
        return this.reductionLimitPrice;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Double getEntryTriggerPrice() {
        return this.entryTriggerPrice;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getOrigClOrderID() {
        return this.origClOrderID;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final TradeModule getModule() {
        return this.module;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getCallBackMessage() {
        return this.callBackMessage;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getUniqueID() {
        return this.uniqueID;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Double getMaxFloor() {
        return this.maxFloor;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getAveragePrice() {
        return this.averagePrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getClOrderID() {
        return this.clOrderID;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getExecutions() {
        return this.executions;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final OrderStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Date getValidityDate() {
        return this.validityDate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrderTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getEntryLimitPrice() {
        return this.entryLimitPrice;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getFilledQuantity() {
        return this.filledQuantity;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getCancelQuantity() {
        return this.cancelQuantity;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getUpdatedFields() {
        return this.updatedFields;
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrderStatus.values().length];
            try {
                iArr[OrderStatus.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderStatus.PERFORM_INTEGRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderStatus.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderStatus.PARTIALLY_FILLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrderStatus.PENDENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OrderStatus.PENDING_REPLACE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OrderStatus.PENDING_NEW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OrderStatus.REJECTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OrderStatus.PERFORM_CANCEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OrderStatus.PENDING_CANCEL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OrderStatus.WAITING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[OrderStatus.WAITING_OMS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[OrderStatus.WAITING_AUTORIZATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[OrderStatus.SCHEDULE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[OrderStatus.ACCEPTED_FOR_BIDDING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[OrderStatus.ANNULLED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[OrderStatus.SUSPENDED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[OrderStatus.EXPIRED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[OrderStatus.STOPPED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[OrderStatus.MODIFIED_SCHEDULE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[OrderStatus.CANCEL_SCHEDULE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[OrderStatus.STRATEGIC.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[OrderStatus.CONFIRMATION.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[OrderStatus.CONFIRMATION_RECEIVED.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[OrderStatus.EXECUTE_CANCELED.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[OrderStatus.TRAILING_STOP_CASE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
