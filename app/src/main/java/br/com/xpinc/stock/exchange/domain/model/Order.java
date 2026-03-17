package br.com.xpinc.stock.exchange.domain.model;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.OrderStatus;
import rico.com.br.library.bull.socketsdk.data.model.OrderTicket;
import rico.com.br.library.bull.socketsdk.data.model.TypeStop;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\bR\n\u0002\u0010\b\n\u0003\b\u008a\u0001\b\u0086\b\u0018\u00002\u00020\u0001B£\u0005\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010,\u001a\u00020+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010IJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bM\u0010IJ\u0012\u0010N\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bP\u0010OJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0012\u0010S\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bU\u0010TJ\u0012\u0010V\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bV\u0010TJ\u0012\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bW\u0010TJ\u0012\u0010X\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bX\u0010TJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bY\u0010ZJ\u0012\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b[\u0010LJ\u0012\u0010\\\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b\\\u0010]J\u0012\u0010^\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u0010IJ\u0012\u0010_\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b_\u0010OJ\u0012\u0010`\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b`\u0010OJ\u0012\u0010a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\ba\u0010OJ\u0012\u0010b\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bb\u0010TJ\u0012\u0010c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bc\u0010TJ\u0012\u0010d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bd\u0010OJ\u0012\u0010e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\be\u0010OJ\u0012\u0010f\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bf\u0010gJ\u0012\u0010h\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bh\u0010OJ\u0012\u0010i\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bi\u0010TJ\u0012\u0010j\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bj\u0010TJ\u0012\u0010k\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bk\u0010TJ\u0012\u0010l\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bl\u0010TJ\u0012\u0010m\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bm\u0010TJ\u0012\u0010n\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bn\u0010TJ\u0012\u0010o\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bo\u0010TJ\u0012\u0010p\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bp\u0010OJ\u0010\u0010q\u001a\u00020+HÆ\u0003¢\u0006\u0004\bq\u0010rJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bs\u0010IJ\u0012\u0010t\u001a\u0004\u0018\u00010.HÆ\u0003¢\u0006\u0004\bt\u0010uJ\u0012\u0010v\u001a\u0004\u0018\u000100HÆ\u0003¢\u0006\u0004\bv\u0010wJ\u0012\u0010x\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bx\u0010OJ\u0012\u0010y\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\by\u0010TJ\u0012\u0010z\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bz\u0010OJ\u0012\u0010{\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b{\u0010OJ\u0012\u0010|\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b|\u0010OJ\u0012\u0010}\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b}\u0010OJ\u0012\u0010~\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b~\u0010IJ\u0012\u0010\u007f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u007f\u0010IJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010IJ\u0014\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010IJ\u0014\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0082\u0001\u0010IJ\u0014\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010IJ\u0015\u0010\u0084\u0001\u001a\u0004\u0018\u00010>HÆ\u0003¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0015\u0010\u0086\u0001\u001a\u0004\u0018\u00010>HÆ\u0003¢\u0006\u0006\b\u0086\u0001\u0010\u0085\u0001J\u0014\u0010\u0087\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0005\b\u0087\u0001\u0010OJ\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010TJ\u0014\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0005\b\u0089\u0001\u0010LJ\u0014\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0005\b\u008a\u0001\u0010LJ\u0014\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0005\b\u008b\u0001\u0010LJ±\u0005\u0010\u008c\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010,\u001a\u00020+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001e\u0010\u008f\u0001\u001a\u00020>2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0014\u0010\u0092\u0001\u001a\u00030\u0091\u0001HÖ\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0012\u0010\u0094\u0001\u001a\u00020\bHÖ\u0001¢\u0006\u0005\b\u0094\u0001\u0010OR(\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0003\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010I\"\u0006\b\u0097\u0001\u0010\u0098\u0001R(\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0004\u0010\u0095\u0001\u001a\u0005\b\u0099\u0001\u0010I\"\u0006\b\u009a\u0001\u0010\u0098\u0001R(\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0006\u0010\u009b\u0001\u001a\u0005\b\u009c\u0001\u0010L\"\u0006\b\u009d\u0001\u0010\u009e\u0001R(\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u0095\u0001\u001a\u0005\b\u009f\u0001\u0010I\"\u0006\b \u0001\u0010\u0098\u0001R(\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\t\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010O\"\u0006\b£\u0001\u0010¤\u0001R(\u0010\n\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\n\u0010¡\u0001\u001a\u0005\b¥\u0001\u0010O\"\u0006\b¦\u0001\u0010¤\u0001R(\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\f\u0010§\u0001\u001a\u0005\b¨\u0001\u0010R\"\u0006\b©\u0001\u0010ª\u0001R(\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010«\u0001\u001a\u0005\b¬\u0001\u0010T\"\u0006\b\u00ad\u0001\u0010®\u0001R(\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010«\u0001\u001a\u0005\b¯\u0001\u0010T\"\u0006\b°\u0001\u0010®\u0001R(\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010«\u0001\u001a\u0005\b±\u0001\u0010T\"\u0006\b²\u0001\u0010®\u0001R(\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010«\u0001\u001a\u0005\b³\u0001\u0010T\"\u0006\b´\u0001\u0010®\u0001R(\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010«\u0001\u001a\u0005\bµ\u0001\u0010T\"\u0006\b¶\u0001\u0010®\u0001R(\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010·\u0001\u001a\u0005\b¸\u0001\u0010Z\"\u0006\b¹\u0001\u0010º\u0001R(\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010\u009b\u0001\u001a\u0005\b»\u0001\u0010L\"\u0006\b¼\u0001\u0010\u009e\u0001R(\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010½\u0001\u001a\u0005\b¾\u0001\u0010]\"\u0006\b¿\u0001\u0010À\u0001R(\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010\u0095\u0001\u001a\u0005\bÁ\u0001\u0010I\"\u0006\bÂ\u0001\u0010\u0098\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010¡\u0001\u001a\u0005\bÃ\u0001\u0010O\"\u0006\bÄ\u0001\u0010¤\u0001R(\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010¡\u0001\u001a\u0005\bÅ\u0001\u0010O\"\u0006\bÆ\u0001\u0010¤\u0001R(\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010¡\u0001\u001a\u0005\bÇ\u0001\u0010O\"\u0006\bÈ\u0001\u0010¤\u0001R(\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010«\u0001\u001a\u0005\bÉ\u0001\u0010T\"\u0006\bÊ\u0001\u0010®\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010«\u0001\u001a\u0005\bË\u0001\u0010T\"\u0006\bÌ\u0001\u0010®\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010¡\u0001\u001a\u0005\bÍ\u0001\u0010O\"\u0006\bÎ\u0001\u0010¤\u0001R(\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010¡\u0001\u001a\u0005\bÏ\u0001\u0010O\"\u0006\bÐ\u0001\u0010¤\u0001R(\u0010!\u001a\u0004\u0018\u00010 8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b!\u0010Ñ\u0001\u001a\u0005\bÒ\u0001\u0010g\"\u0006\bÓ\u0001\u0010Ô\u0001R(\u0010\"\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\"\u0010¡\u0001\u001a\u0005\bÕ\u0001\u0010O\"\u0006\bÖ\u0001\u0010¤\u0001R(\u0010#\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b#\u0010«\u0001\u001a\u0005\b×\u0001\u0010T\"\u0006\bØ\u0001\u0010®\u0001R(\u0010$\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b$\u0010«\u0001\u001a\u0005\bÙ\u0001\u0010T\"\u0006\bÚ\u0001\u0010®\u0001R(\u0010%\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b%\u0010«\u0001\u001a\u0005\bÛ\u0001\u0010T\"\u0006\bÜ\u0001\u0010®\u0001R(\u0010&\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b&\u0010«\u0001\u001a\u0005\bÝ\u0001\u0010T\"\u0006\bÞ\u0001\u0010®\u0001R(\u0010'\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b'\u0010«\u0001\u001a\u0005\bß\u0001\u0010T\"\u0006\bà\u0001\u0010®\u0001R(\u0010(\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b(\u0010«\u0001\u001a\u0005\bá\u0001\u0010T\"\u0006\bâ\u0001\u0010®\u0001R(\u0010)\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b)\u0010«\u0001\u001a\u0005\bã\u0001\u0010T\"\u0006\bä\u0001\u0010®\u0001R(\u0010*\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b*\u0010¡\u0001\u001a\u0005\bå\u0001\u0010O\"\u0006\bæ\u0001\u0010¤\u0001R&\u0010,\u001a\u00020+8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b,\u0010ç\u0001\u001a\u0005\bè\u0001\u0010r\"\u0006\bé\u0001\u0010ê\u0001R(\u0010-\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b-\u0010\u0095\u0001\u001a\u0005\bë\u0001\u0010I\"\u0006\bì\u0001\u0010\u0098\u0001R(\u0010/\u001a\u0004\u0018\u00010.8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b/\u0010í\u0001\u001a\u0005\bî\u0001\u0010u\"\u0006\bï\u0001\u0010ð\u0001R(\u00101\u001a\u0004\u0018\u0001008\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b1\u0010ñ\u0001\u001a\u0005\bò\u0001\u0010w\"\u0006\bó\u0001\u0010ô\u0001R(\u00102\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b2\u0010¡\u0001\u001a\u0005\bõ\u0001\u0010O\"\u0006\bö\u0001\u0010¤\u0001R(\u00103\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b3\u0010«\u0001\u001a\u0005\b÷\u0001\u0010T\"\u0006\bø\u0001\u0010®\u0001R(\u00104\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b4\u0010¡\u0001\u001a\u0005\bù\u0001\u0010O\"\u0006\bú\u0001\u0010¤\u0001R(\u00105\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b5\u0010¡\u0001\u001a\u0005\bû\u0001\u0010O\"\u0006\bü\u0001\u0010¤\u0001R(\u00106\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b6\u0010¡\u0001\u001a\u0005\bý\u0001\u0010O\"\u0006\bþ\u0001\u0010¤\u0001R(\u00107\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b7\u0010¡\u0001\u001a\u0005\bÿ\u0001\u0010O\"\u0006\b\u0080\u0002\u0010¤\u0001R(\u00108\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b8\u0010\u0095\u0001\u001a\u0005\b\u0081\u0002\u0010I\"\u0006\b\u0082\u0002\u0010\u0098\u0001R(\u00109\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b9\u0010\u0095\u0001\u001a\u0005\b\u0083\u0002\u0010I\"\u0006\b\u0084\u0002\u0010\u0098\u0001R(\u0010:\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b:\u0010\u0095\u0001\u001a\u0005\b\u0085\u0002\u0010I\"\u0006\b\u0086\u0002\u0010\u0098\u0001R(\u0010;\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b;\u0010\u0095\u0001\u001a\u0005\b\u0087\u0002\u0010I\"\u0006\b\u0088\u0002\u0010\u0098\u0001R(\u0010<\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b<\u0010\u0095\u0001\u001a\u0005\b\u0089\u0002\u0010I\"\u0006\b\u008a\u0002\u0010\u0098\u0001R(\u0010=\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b=\u0010\u0095\u0001\u001a\u0005\b\u008b\u0002\u0010I\"\u0006\b\u008c\u0002\u0010\u0098\u0001R)\u0010?\u001a\u0004\u0018\u00010>8\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0005\b?\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u0085\u0001\"\u0006\b\u008f\u0002\u0010\u0090\u0002R)\u0010@\u001a\u0004\u0018\u00010>8\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0005\b@\u0010\u008d\u0002\u001a\u0006\b\u0091\u0002\u0010\u0085\u0001\"\u0006\b\u0092\u0002\u0010\u0090\u0002R(\u0010A\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bA\u0010¡\u0001\u001a\u0005\b\u0093\u0002\u0010O\"\u0006\b\u0094\u0002\u0010¤\u0001R(\u0010B\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bB\u0010«\u0001\u001a\u0005\b\u0095\u0002\u0010T\"\u0006\b\u0096\u0002\u0010®\u0001R(\u0010C\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bC\u0010\u009b\u0001\u001a\u0005\b\u0097\u0002\u0010L\"\u0006\b\u0098\u0002\u0010\u009e\u0001R(\u0010D\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\bD\u0010\u009b\u0001\u001a\u0005\b\u0099\u0002\u0010L\"\u0006\b\u009a\u0002\u0010\u009e\u0001R\u001e\u0010E\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\bE\u0010\u009b\u0001\u001a\u0005\b\u009b\u0002\u0010L"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Order;", "", "", "updatedFields", "brand", "Ljava/util/Date;", "sendTime", "clientCode", "", "clientName", "stock", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "side", "", FirebaseAnalytics.Param.QUANTITY, "availableQuantity", "cancelQuantity", "filledQuantity", "entryLimitPrice", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "timeInForce", "validityDate", "Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "status", "executions", "clOrderID", "orderId", "comment", "averagePrice", "maxFloor", "uniqueID", "callBackMessage", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "module", "origClOrderID", "entryTriggerPrice", "reductionLimitPrice", "reductionTriggerPrice", "objectiveLimitPrice", "objectiveTriggerPrice", "stopLimitPrice", "stopTriggerPrice", "advisor", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "typeStop", "opportunityId", "Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "executionType", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "orderTicket", "responsible", "reductionQuantity", "senderModule", "tool", "platform", "componentId", "executionTime", "statusExec", "clientVerifyCode", "sendTimeUnix", "validityDateUnix", "executionTimeUnix", "", "canCancel", "canModify", "confirmationID", "adjustPrice", "sendTimeUnixDate", "validityDateUnixDate", "validityDateTimeUnixDate", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Date;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;Ljava/lang/Long;Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;)V", "component1", "()Ljava/lang/Long;", "component2", "component3", "()Ljava/util/Date;", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "()Lbr/com/xpinc/stock/exchange/domain/model/Side;", "component8", "()Ljava/lang/Double;", "component9", "component10", "component11", "component12", "component13", "()Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "component14", "component15", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "component35", "component36", "()Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "component37", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "()Ljava/lang/Boolean;", "component51", "component52", "component53", "component54", "component55", "component56", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Date;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;Ljava/lang/Long;Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;)Lbr/com/xpinc/stock/exchange/domain/model/Order;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Long;", "getUpdatedFields", "setUpdatedFields", "(Ljava/lang/Long;)V", "getBrand", "setBrand", "Ljava/util/Date;", "getSendTime", "setSendTime", "(Ljava/util/Date;)V", "getClientCode", "setClientCode", "Ljava/lang/String;", "getClientName", "setClientName", "(Ljava/lang/String;)V", "getStock", "setStock", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "getSide", "setSide", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)V", "Ljava/lang/Double;", "getQuantity", "setQuantity", "(Ljava/lang/Double;)V", "getAvailableQuantity", "setAvailableQuantity", "getCancelQuantity", "setCancelQuantity", "getFilledQuantity", "setFilledQuantity", "getEntryLimitPrice", "setEntryLimitPrice", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "getTimeInForce", "setTimeInForce", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)V", "getValidityDate", "setValidityDate", "Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;", "getStatus", "setStatus", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderStatus;)V", "getExecutions", "setExecutions", "getClOrderID", "setClOrderID", "getOrderId", "setOrderId", "getComment", "setComment", "getAveragePrice", "setAveragePrice", "getMaxFloor", "setMaxFloor", "getUniqueID", "setUniqueID", "getCallBackMessage", "setCallBackMessage", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "getModule", "setModule", "(Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;)V", "getOrigClOrderID", "setOrigClOrderID", "getEntryTriggerPrice", "setEntryTriggerPrice", "getReductionLimitPrice", "setReductionLimitPrice", "getReductionTriggerPrice", "setReductionTriggerPrice", "getObjectiveLimitPrice", "setObjectiveLimitPrice", "getObjectiveTriggerPrice", "setObjectiveTriggerPrice", "getStopLimitPrice", "setStopLimitPrice", "getStopTriggerPrice", "setStopTriggerPrice", "getAdvisor", "setAdvisor", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "getTypeStop", "setTypeStop", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;)V", "getOpportunityId", "setOpportunityId", "Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "getExecutionType", "setExecutionType", "(Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;)V", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "getOrderTicket", "setOrderTicket", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;)V", "getResponsible", "setResponsible", "getReductionQuantity", "setReductionQuantity", "getSenderModule", "setSenderModule", "getTool", "setTool", "getPlatform", "setPlatform", "getComponentId", "setComponentId", "getExecutionTime", "setExecutionTime", "getStatusExec", "setStatusExec", "getClientVerifyCode", "setClientVerifyCode", "getSendTimeUnix", "setSendTimeUnix", "getValidityDateUnix", "setValidityDateUnix", "getExecutionTimeUnix", "setExecutionTimeUnix", "Ljava/lang/Boolean;", "getCanCancel", "setCanCancel", "(Ljava/lang/Boolean;)V", "getCanModify", "setCanModify", "getConfirmationID", "setConfirmationID", "getAdjustPrice", "setAdjustPrice", "getSendTimeUnixDate", "setSendTimeUnixDate", "getValidityDateUnixDate", "setValidityDateUnixDate", "getValidityDateTimeUnixDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Order {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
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
    private rico.com.br.library.bull.socketsdk.data.model.StrategyExecution executionType;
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
    private final Date validityDateTimeUnixDate;
    private Long validityDateUnix;
    private Date validityDateUnixDate;

    public Order(Long l, Long l2, Date date, Long l3, String str, String str2, Side side, Double d, Double d2, Double d3, Double d4, Double d5, OrderTimeInForce orderTimeInForce, Date date2, OrderStatus orderStatus, Long l4, String str3, String str4, String str5, Double d6, Double d7, String str6, String str7, TradeModule tradeModule, String str8, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, String str9, TypeStop typeStop, Long l5, rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution, OrderTicket orderTicket, String str10, Double d15, String str11, String str12, String str13, String str14, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Boolean bool, Boolean bool2, String str15, Double d16, Date date3, Date date4, Date date5) {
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
        this.validityDateTimeUnixDate = date5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r48v0 */
    /* JADX WARN: Type inference failed for: r48v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r48v2 */
    /* JADX WARN: Type inference failed for: r49v0 */
    /* JADX WARN: Type inference failed for: r49v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r49v2 */
    /* JADX WARN: Type inference failed for: r50v0 */
    /* JADX WARN: Type inference failed for: r50v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r50v2 */
    /* JADX WARN: Type inference failed for: r51v0 */
    /* JADX WARN: Type inference failed for: r51v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r51v2 */
    /* JADX WARN: Type inference failed for: r52v0 */
    /* JADX WARN: Type inference failed for: r52v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r52v2 */
    /* JADX WARN: Type inference failed for: r53v0 */
    /* JADX WARN: Type inference failed for: r53v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r53v2 */
    /* JADX WARN: Type inference failed for: r54v0 */
    /* JADX WARN: Type inference failed for: r54v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r54v2 */
    /* JADX WARN: Type inference failed for: r55v0 */
    /* JADX WARN: Type inference failed for: r55v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r55v2 */
    /* JADX WARN: Type inference failed for: r57v0 */
    /* JADX WARN: Type inference failed for: r57v1, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r57v2 */
    /* JADX WARN: Type inference failed for: r58v0 */
    /* JADX WARN: Type inference failed for: r58v1, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r58v2 */
    /* JADX WARN: Type inference failed for: r59v0 */
    /* JADX WARN: Type inference failed for: r59v1, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r59v2 */
    /* JADX WARN: Type inference failed for: r60v0 */
    /* JADX WARN: Type inference failed for: r60v1, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r60v2 */
    public /* synthetic */ Order(Long l, Long l2, Date date, Long l3, String str, String str2, Side side, Double d, Double d2, Double d3, Double d4, Double d5, OrderTimeInForce orderTimeInForce, Date date2, OrderStatus orderStatus, Long l4, String str3, String str4, String str5, Double d6, Double d7, String str6, String str7, TradeModule tradeModule, String str8, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, String str9, TypeStop typeStop, Long l5, rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution, OrderTicket orderTicket, String str10, Double d15, String str11, String str12, String str13, String str14, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Boolean bool, Boolean bool2, String str15, Double d16, Date date3, Date date4, Date date5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Long l12;
        Side side2;
        OrderStatus orderStatus2;
        Double d17;
        Double d18;
        String str16;
        String str17;
        String str18;
        Double d19;
        String str19;
        Double d20;
        Long l13;
        String str20;
        Double d21;
        String str21;
        String str22;
        String str23;
        ?? r59;
        Long l14 = (i & 1) != 0 ? null : l;
        Long l15 = (i & 2) != 0 ? null : l2;
        Date date6 = (i & 4) != 0 ? null : date;
        if ((i & 8) != 0) {
            int i3 = 2 % 2;
            l12 = null;
        } else {
            l12 = l3;
        }
        String str24 = (i & 16) != 0 ? null : str;
        String str25 = (i & 32) != 0 ? null : str2;
        if ((i & 64) != 0) {
            int i4 = ColorUtils + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            side2 = null;
        } else {
            side2 = side;
        }
        Double d22 = (i & 128) != 0 ? null : d;
        Double d23 = (i & 256) != 0 ? null : d2;
        Double d24 = (i & 512) != 0 ? null : d3;
        Double d25 = (i & 1024) != 0 ? null : d4;
        Double d26 = (i & 2048) != 0 ? null : d5;
        OrderTimeInForce orderTimeInForce2 = (i & 4096) != 0 ? null : orderTimeInForce;
        Date date7 = (i & 8192) != 0 ? null : date2;
        if ((i & 16384) != 0) {
            int i6 = 2 % 2;
            orderStatus2 = null;
        } else {
            orderStatus2 = orderStatus;
        }
        Long l16 = (i & 32768) != 0 ? null : l4;
        String str26 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str3;
        String str27 = (i & 131072) != 0 ? null : str4;
        String str28 = (i & 262144) != 0 ? null : str5;
        if ((i & 524288) != 0) {
            int i7 = ColorUtils + 35;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            d17 = null;
        } else {
            d17 = d6;
        }
        Double d27 = (1048576 & i) != 0 ? null : d7;
        if ((i & 2097152) != 0) {
            int i9 = IsEnabledMessageCompanion + 71;
            d18 = d27;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            str16 = null;
        } else {
            d18 = d27;
            str16 = str6;
        }
        if ((4194304 & i) != 0) {
            int i12 = ColorUtils + 85;
            str17 = str16;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 63 / 0;
            }
            str18 = null;
        } else {
            str17 = str16;
            str18 = str7;
        }
        TradeModule tradeModule2 = (8388608 & i) != 0 ? null : tradeModule;
        String str29 = (16777216 & i) != 0 ? null : str8;
        Double d28 = (33554432 & i) != 0 ? null : d8;
        Double d29 = (67108864 & i) != 0 ? null : d9;
        Double d30 = (134217728 & i) != 0 ? null : d10;
        if ((268435456 & i) != 0) {
            int i14 = 2 % 2;
            d19 = null;
        } else {
            d19 = d11;
        }
        Double d31 = (536870912 & i) != 0 ? null : d12;
        if ((1073741824 & i) != 0) {
            int i15 = IsEnabledMessageCompanion + 63;
            str19 = str18;
            ColorUtils = i15 % 128;
            if (i15 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            d20 = null;
        } else {
            str19 = str18;
            d20 = d13;
        }
        Double d32 = (i & Integer.MIN_VALUE) != 0 ? null : d14;
        String str30 = (i2 & 1) != 0 ? null : str9;
        if ((i2 & 4) != 0) {
            int i16 = ColorUtils + 47;
            IsEnabledMessageCompanion = i16 % 128;
            if (i16 % 2 == 0) {
                int i17 = 38 / 0;
            }
            l13 = null;
        } else {
            l13 = l5;
        }
        rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution2 = (i2 & 8) != 0 ? null : strategyExecution;
        OrderTicket orderTicket2 = (i2 & 16) != 0 ? null : orderTicket;
        String str31 = (i2 & 32) != 0 ? null : str10;
        if ((i2 & 64) != 0) {
            int i18 = IsEnabledMessageCompanion + 53;
            ColorUtils = i18 % 128;
            if (i18 % 2 != 0) {
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str20 = null;
            d21 = null;
        } else {
            str20 = null;
            d21 = d15;
        }
        if ((i2 & 128) != 0) {
            int i19 = ColorUtils + 23;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            str21 = str20;
        } else {
            str21 = str11;
        }
        if ((i2 & 256) != 0) {
            int i21 = IsEnabledMessageCompanion + 53;
            ColorUtils = i21 % 128;
            int i22 = i21 % 2;
            str22 = str20;
        } else {
            str22 = str12;
        }
        String str32 = (i2 & 512) != 0 ? str20 : str13;
        String str33 = (i2 & 1024) != 0 ? str20 : str14;
        ?? r48 = (i2 & 2048) != 0 ? str20 : l6;
        ?? r49 = (i2 & 4096) != 0 ? str20 : l7;
        ?? r50 = (i2 & 8192) != 0 ? str20 : l8;
        ?? r51 = (i2 & 16384) != 0 ? str20 : l9;
        ?? r52 = (32768 & i2) != 0 ? str20 : l10;
        ?? r53 = (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? str20 : l11;
        ?? r54 = (i2 & 131072) != 0 ? str20 : bool;
        ?? r55 = (i2 & 262144) != 0 ? str20 : bool2;
        if ((i2 & 524288) != 0) {
            int i23 = IsEnabledMessageCompanion + 57;
            ColorUtils = i23 % 128;
            int i24 = i23 % 2;
            str23 = str20;
        } else {
            str23 = str15;
        }
        ?? r57 = (1048576 & i2) != 0 ? str20 : d16;
        ?? r58 = (2097152 & i2) != 0 ? str20 : date3;
        if ((4194304 & i2) != 0) {
            int i25 = 2 % 2;
            r59 = str20;
        } else {
            r59 = date4;
        }
        this(l14, l15, date6, l12, str24, str25, side2, d22, d23, d24, d25, d26, orderTimeInForce2, date7, orderStatus2, l16, str26, str27, str28, d17, d18, str17, str19, tradeModule2, str29, d28, d29, d30, d19, d31, d20, d32, str30, typeStop, l13, strategyExecution2, orderTicket2, str31, d21, str21, str22, str32, str33, r48, r49, r50, r51, r52, r53, r54, r55, str23, r57, r58, r59, (i2 & 8388608) != 0 ? str20 : date5);
    }

    public final String toString() {
        int i = 2 % 2;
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
        rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution = this.executionType;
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
        Date date5 = this.validityDateTimeUnixDate;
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
        sb.append(", validityDateTimeUnixDate=");
        sb.append(date5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setValidityDateUnixDate(Date date) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.validityDateUnixDate = date;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setValidityDateUnix(Long l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.validityDateUnix = l;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setValidityDate(Date date) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.validityDate = date;
        if (i4 == 0) {
            int i5 = 2 / 0;
        }
        int i6 = i2 + 73;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setUpdatedFields(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.updatedFields = l;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUniqueID(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.uniqueID = str;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTypeStop(TypeStop typeStop) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(typeStop, "");
        this.typeStop = typeStop;
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTool(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.tool = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTimeInForce(OrderTimeInForce orderTimeInForce) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.timeInForce = orderTimeInForce;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setStopTriggerPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.stopTriggerPrice = d;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 8 / 0;
        }
    }

    public final void setStopLimitPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.stopLimitPrice = d;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setStock(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.stock = str;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setStatusExec(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.statusExec = l;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setStatus(OrderStatus orderStatus) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.status = orderStatus;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSide(Side side) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.side = side;
        if (i4 == 0) {
            int i5 = 87 / 0;
        }
        int i6 = i2 + 85;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSenderModule(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.senderModule = str;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSendTimeUnixDate(Date date) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.sendTimeUnixDate = date;
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
    }

    public final void setSendTimeUnix(Long l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.sendTimeUnix = l;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
    }

    public final void setSendTime(Date date) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.sendTime = date;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
    }

    public final void setResponsible(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.responsible = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setReductionTriggerPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.reductionTriggerPrice = d;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setReductionQuantity(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.reductionQuantity = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setReductionLimitPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.reductionLimitPrice = d;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.quantity = d;
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
    }

    public final void setPlatform(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.platform = str;
        if (i4 == 0) {
            int i5 = 87 / 0;
        }
        int i6 = i2 + 115;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOrigClOrderID(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.origClOrderID = str;
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
    }

    public final void setOrderTicket(OrderTicket orderTicket) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.orderTicket = orderTicket;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOrderId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.orderId = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOpportunityId(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.opportunityId = l;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setObjectiveTriggerPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.objectiveTriggerPrice = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setObjectiveLimitPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.objectiveLimitPrice = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setModule(TradeModule tradeModule) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.module = tradeModule;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setMaxFloor(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.maxFloor = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFilledQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.filledQuantity = d;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setExecutions(Long l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.executions = l;
        if (i4 != 0) {
            int i5 = 8 / 0;
        }
        int i6 = i3 + 45;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setExecutionType(rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.executionType = strategyExecution;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
    }

    public final void setExecutionTimeUnix(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.executionTimeUnix = l;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setExecutionTime(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.executionTime = l;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
    }

    public final void setEntryTriggerPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.entryTriggerPrice = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setEntryLimitPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.entryLimitPrice = d;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setConfirmationID(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.confirmationID = str;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 5 / 0;
        }
    }

    public final void setComponentId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.componentId = str;
        if (i4 == 0) {
            int i5 = 0 / 0;
        }
        int i6 = i2 + 83;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void setComment(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.comment = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setClientVerifyCode(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.clientVerifyCode = l;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setClientName(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.clientName = str;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setClientCode(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.clientCode = l;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setClOrderID(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.clOrderID = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCancelQuantity(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.cancelQuantity = d;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCanModify(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.canModify = bool;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCanCancel(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.canCancel = bool;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCallBackMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.callBackMessage = str;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 55 / 0;
        }
    }

    public final void setBrand(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.brand = l;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setAveragePrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.averagePrice = d;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAvailableQuantity(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.availableQuantity = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 22 / 0;
        }
    }

    public final void setAdvisor(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.advisor = str;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setAdjustPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.adjustPrice = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int i2;
        int iHashCode5;
        int i3;
        int iHashCode6;
        int i4;
        int iHashCode7;
        int i5;
        int iHashCode8;
        int i6 = 2 % 2;
        int i7 = ColorUtils;
        int i8 = i7 + 31;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        Long l = this.updatedFields;
        if (l == null) {
            int i10 = i7 + 123;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            iHashCode = 0;
        } else {
            iHashCode = l.hashCode();
        }
        Long l2 = this.brand;
        int iHashCode9 = l2 == null ? 0 : l2.hashCode();
        Date date = this.sendTime;
        int iHashCode10 = date == null ? 0 : date.hashCode();
        Long l3 = this.clientCode;
        int iHashCode11 = l3 == null ? 0 : l3.hashCode();
        String str = this.clientName;
        if (str == null) {
            int i12 = ColorUtils + 3;
            IsEnabledMessageCompanion = i12 % 128;
            iHashCode2 = i12 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        String str2 = this.stock;
        int iHashCode12 = str2 == null ? 0 : str2.hashCode();
        Side side = this.side;
        int iHashCode13 = side == null ? 0 : side.hashCode();
        Double d = this.quantity;
        int iHashCode14 = d == null ? 0 : d.hashCode();
        Double d2 = this.availableQuantity;
        int iHashCode15 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.cancelQuantity;
        int iHashCode16 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.filledQuantity;
        if (d4 == null) {
            int i13 = IsEnabledMessageCompanion + 61;
            ColorUtils = i13 % 128;
            iHashCode3 = i13 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode3 = d4.hashCode();
        }
        Double d5 = this.entryLimitPrice;
        int iHashCode17 = d5 == null ? 0 : d5.hashCode();
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int iHashCode18 = orderTimeInForce == null ? 0 : orderTimeInForce.hashCode();
        Date date2 = this.validityDate;
        int iHashCode19 = date2 == null ? 0 : date2.hashCode();
        OrderStatus orderStatus = this.status;
        int iHashCode20 = orderStatus == null ? 0 : orderStatus.hashCode();
        Long l4 = this.executions;
        int iHashCode21 = l4 == null ? 0 : l4.hashCode();
        String str3 = this.clOrderID;
        int iHashCode22 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.orderId;
        int iHashCode23 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.comment;
        int iHashCode24 = str5 == null ? 0 : str5.hashCode();
        Double d6 = this.averagePrice;
        if (d6 == null) {
            int i14 = ColorUtils + 51;
            i = iHashCode19;
            int i15 = i14 % 128;
            IsEnabledMessageCompanion = i15;
            int i16 = i14 % 2;
            int i17 = i15 + 13;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
            iHashCode4 = 0;
        } else {
            i = iHashCode19;
            iHashCode4 = d6.hashCode();
        }
        Double d7 = this.maxFloor;
        int iHashCode25 = d7 == null ? 0 : d7.hashCode();
        String str6 = this.uniqueID;
        int iHashCode26 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.callBackMessage;
        if (str7 == null) {
            int i19 = ColorUtils + 93;
            i2 = iHashCode4;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            iHashCode5 = 0;
        } else {
            i2 = iHashCode4;
            iHashCode5 = str7.hashCode();
        }
        TradeModule tradeModule = this.module;
        int iHashCode27 = tradeModule == null ? 0 : tradeModule.hashCode();
        String str8 = this.origClOrderID;
        int iHashCode28 = str8 == null ? 0 : str8.hashCode();
        Double d8 = this.entryTriggerPrice;
        int iHashCode29 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.reductionLimitPrice;
        int iHashCode30 = d9 == null ? 0 : d9.hashCode();
        Double d10 = this.reductionTriggerPrice;
        int iHashCode31 = d10 == null ? 0 : d10.hashCode();
        Double d11 = this.objectiveLimitPrice;
        int iHashCode32 = d11 == null ? 0 : d11.hashCode();
        Double d12 = this.objectiveTriggerPrice;
        if (d12 == null) {
            int i21 = ColorUtils + 1;
            i3 = iHashCode5;
            IsEnabledMessageCompanion = i21 % 128;
            int i22 = i21 % 2;
            iHashCode6 = 0;
        } else {
            i3 = iHashCode5;
            iHashCode6 = d12.hashCode();
        }
        Double d13 = this.stopLimitPrice;
        int iHashCode33 = d13 == null ? 0 : d13.hashCode();
        Double d14 = this.stopTriggerPrice;
        int iHashCode34 = d14 == null ? 0 : d14.hashCode();
        String str9 = this.advisor;
        if (str9 == null) {
            int i23 = ColorUtils + 1;
            i4 = iHashCode6;
            IsEnabledMessageCompanion = i23 % 128;
            int i24 = i23 % 2;
            iHashCode7 = 0;
        } else {
            i4 = iHashCode6;
            iHashCode7 = str9.hashCode();
        }
        int iHashCode35 = this.typeStop.hashCode();
        Long l5 = this.opportunityId;
        int iHashCode36 = l5 == null ? 0 : l5.hashCode();
        rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution = this.executionType;
        int iHashCode37 = strategyExecution == null ? 0 : strategyExecution.hashCode();
        OrderTicket orderTicket = this.orderTicket;
        int iHashCode38 = orderTicket == null ? 0 : orderTicket.hashCode();
        String str10 = this.responsible;
        int iHashCode39 = str10 == null ? 0 : str10.hashCode();
        Double d15 = this.reductionQuantity;
        int iHashCode40 = d15 == null ? 0 : d15.hashCode();
        String str11 = this.senderModule;
        int iHashCode41 = str11 == null ? 0 : str11.hashCode();
        String str12 = this.tool;
        int iHashCode42 = str12 == null ? 0 : str12.hashCode();
        String str13 = this.platform;
        int iHashCode43 = str13 == null ? 0 : str13.hashCode();
        String str14 = this.componentId;
        int iHashCode44 = str14 == null ? 0 : str14.hashCode();
        Long l6 = this.executionTime;
        int iHashCode45 = l6 == null ? 0 : l6.hashCode();
        Long l7 = this.statusExec;
        int iHashCode46 = l7 == null ? 0 : l7.hashCode();
        Long l8 = this.clientVerifyCode;
        int iHashCode47 = l8 == null ? 0 : l8.hashCode();
        Long l9 = this.sendTimeUnix;
        int iHashCode48 = l9 == null ? 0 : l9.hashCode();
        Long l10 = this.validityDateUnix;
        int iHashCode49 = l10 == null ? 0 : l10.hashCode();
        Long l11 = this.executionTimeUnix;
        int iHashCode50 = l11 == null ? 0 : l11.hashCode();
        Boolean bool = this.canCancel;
        int iHashCode51 = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.canModify;
        int iHashCode52 = bool2 == null ? 0 : bool2.hashCode();
        String str15 = this.confirmationID;
        if (str15 == null) {
            int i25 = IsEnabledMessageCompanion + 29;
            i5 = iHashCode7;
            ColorUtils = i25 % 128;
            int i26 = i25 % 2;
            iHashCode8 = 0;
        } else {
            i5 = iHashCode7;
            iHashCode8 = str15.hashCode();
        }
        Double d16 = this.adjustPrice;
        int iHashCode53 = d16 == null ? 0 : d16.hashCode();
        Date date3 = this.sendTimeUnixDate;
        int iHashCode54 = date3 == null ? 0 : date3.hashCode();
        Date date4 = this.validityDateUnixDate;
        int iHashCode55 = date4 == null ? 0 : date4.hashCode();
        Date date5 = this.validityDateTimeUnixDate;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode2) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode3) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + i) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + i2) * 31) + iHashCode25) * 31) + iHashCode26) * 31) + i3) * 31) + iHashCode27) * 31) + iHashCode28) * 31) + iHashCode29) * 31) + iHashCode30) * 31) + iHashCode31) * 31) + iHashCode32) * 31) + i4) * 31) + iHashCode33) * 31) + iHashCode34) * 31) + i5) * 31) + iHashCode35) * 31) + iHashCode36) * 31) + iHashCode37) * 31) + iHashCode38) * 31) + iHashCode39) * 31) + iHashCode40) * 31) + iHashCode41) * 31) + iHashCode42) * 31) + iHashCode43) * 31) + iHashCode44) * 31) + iHashCode45) * 31) + iHashCode46) * 31) + iHashCode47) * 31) + iHashCode48) * 31) + iHashCode49) * 31) + iHashCode50) * 31) + iHashCode51) * 31) + iHashCode52) * 31) + iHashCode8) * 31) + iHashCode53) * 31) + iHashCode54) * 31) + iHashCode55) * 31) + (date5 != null ? date5.hashCode() : 0);
    }

    public final Date getValidityDateUnixDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.validityDateUnixDate;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return date;
        }
        throw null;
    }

    public final Long getValidityDateUnix() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Long l = this.validityDateUnix;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return l;
    }

    public final Date getValidityDateTimeUnixDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Date date = this.validityDateTimeUnixDate;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return date;
    }

    public final Date getValidityDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.validityDate;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    public final Long getUpdatedFields() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.updatedFields;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final String getUniqueID() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.uniqueID;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TypeStop getTypeStop() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        TypeStop typeStop = this.typeStop;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return typeStop;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTool() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.tool;
        int i4 = i2 + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final OrderTimeInForce getTimeInForce() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return orderTimeInForce;
    }

    public final Double getStopTriggerPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.stopTriggerPrice;
        }
        throw null;
    }

    public final Double getStopLimitPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.stopLimitPrice;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String getStock() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.stock;
            int i4 = 67 / 0;
        } else {
            str = this.stock;
        }
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Long getStatusExec() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.statusExec;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return l;
        }
        throw null;
    }

    public final OrderStatus getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OrderStatus orderStatus = this.status;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return orderStatus;
        }
        throw null;
    }

    public final Side getSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Side side = this.side;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return side;
    }

    public final String getSenderModule() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.senderModule;
        int i4 = i3 + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Date getSendTimeUnixDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.sendTimeUnixDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getSendTimeUnix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Long l = this.sendTimeUnix;
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        return l;
    }

    public final Date getSendTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Date date = this.sendTime;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return date;
        }
        throw null;
    }

    public final String getResponsible() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.responsible;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return str;
    }

    public final Double getReductionTriggerPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.reductionTriggerPrice;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getReductionQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.reductionQuantity;
        int i4 = i2 + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getReductionLimitPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.reductionLimitPrice;
        int i4 = i2 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.quantity;
        int i5 = i2 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return d;
    }

    public final String getPlatform() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.platform;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOrigClOrderID() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.origClOrderID;
        int i4 = i3 + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final OrderTicket getOrderTicket() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OrderTicket orderTicket = this.orderTicket;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return orderTicket;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getOpportunityId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.opportunityId;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return l;
    }

    public final Double getObjectiveTriggerPrice() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.objectiveTriggerPrice;
            int i4 = 80 / 0;
        } else {
            d = this.objectiveTriggerPrice;
        }
        int i5 = i2 + 109;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getObjectiveLimitPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.objectiveLimitPrice;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final TradeModule getModule() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        TradeModule tradeModule = this.module;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return tradeModule;
    }

    public final Double getMaxFloor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxFloor;
        }
        throw null;
    }

    public final Double getFilledQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.filledQuantity;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Long getExecutions() {
        Long l;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            l = this.executions;
            int i4 = 54 / 0;
        } else {
            l = this.executions;
        }
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 33 / 0;
        }
        return l;
    }

    public final rico.com.br.library.bull.socketsdk.data.model.StrategyExecution getExecutionType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution = this.executionType;
        int i4 = i2 + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strategyExecution;
        }
        obj.hashCode();
        throw null;
    }

    public final Long getExecutionTimeUnix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Long l = this.executionTimeUnix;
        int i4 = i2 + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return l;
    }

    public final Long getExecutionTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Long l = this.executionTime;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return l;
    }

    public final Double getEntryTriggerPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.entryTriggerPrice;
        }
        throw null;
    }

    public final Double getEntryLimitPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.entryLimitPrice;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return d;
    }

    public final String getConfirmationID() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.confirmationID;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getComponentId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.componentId;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getComment() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.comment;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Long getClientVerifyCode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Long l = this.clientVerifyCode;
        int i4 = i2 + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return l;
        }
        throw null;
    }

    public final String getClientName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.clientName;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Long getClientCode() {
        Long l;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            l = this.clientCode;
            int i4 = 76 / 0;
        } else {
            l = this.clientCode;
        }
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final String getClOrderID() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.clOrderID;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double getCancelQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.cancelQuantity;
        int i4 = i2 + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Boolean getCanModify() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.canModify;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Boolean getCanCancel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.canCancel;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final String getCallBackMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.callBackMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getBrand() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.brand;
        }
        throw null;
    }

    public final Double getAveragePrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.averagePrice;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getAvailableQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.availableQuantity;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return d;
    }

    public final String getAdvisor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.advisor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getAdjustPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.adjustPrice;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Order)) {
            return false;
        }
        Order order = (Order) other;
        if (!Intrinsics.areEqual(this.updatedFields, order.updatedFields) || !Intrinsics.areEqual(this.brand, order.brand) || !Intrinsics.areEqual(this.sendTime, order.sendTime) || !Intrinsics.areEqual(this.clientCode, order.clientCode) || !Intrinsics.areEqual(this.clientName, order.clientName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.stock, order.stock)) {
            int i4 = ColorUtils + 123;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (this.side != order.side || !Intrinsics.areEqual((Object) this.quantity, (Object) order.quantity)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.availableQuantity, (Object) order.availableQuantity)) {
            int i5 = IsEnabledMessageCompanion + 25;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.cancelQuantity, (Object) order.cancelQuantity)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.filledQuantity, (Object) order.filledQuantity)) {
            int i7 = ColorUtils + 25;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.entryLimitPrice, (Object) order.entryLimitPrice) || this.timeInForce != order.timeInForce || !Intrinsics.areEqual(this.validityDate, order.validityDate) || this.status != order.status || !Intrinsics.areEqual(this.executions, order.executions)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.clOrderID, order.clOrderID)) {
            int i9 = IsEnabledMessageCompanion + 21;
            ColorUtils = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.orderId, order.orderId)) {
            int i10 = ColorUtils + 17;
            int i11 = i10 % 128;
            IsEnabledMessageCompanion = i11;
            int i12 = i10 % 2;
            int i13 = i11 + 111;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.comment, order.comment) || !Intrinsics.areEqual((Object) this.averagePrice, (Object) order.averagePrice) || !Intrinsics.areEqual((Object) this.maxFloor, (Object) order.maxFloor) || !Intrinsics.areEqual(this.uniqueID, order.uniqueID) || !Intrinsics.areEqual(this.callBackMessage, order.callBackMessage) || this.module != order.module || !Intrinsics.areEqual(this.origClOrderID, order.origClOrderID) || !Intrinsics.areEqual((Object) this.entryTriggerPrice, (Object) order.entryTriggerPrice) || !Intrinsics.areEqual((Object) this.reductionLimitPrice, (Object) order.reductionLimitPrice) || !Intrinsics.areEqual((Object) this.reductionTriggerPrice, (Object) order.reductionTriggerPrice) || !Intrinsics.areEqual((Object) this.objectiveLimitPrice, (Object) order.objectiveLimitPrice) || !Intrinsics.areEqual((Object) this.objectiveTriggerPrice, (Object) order.objectiveTriggerPrice) || !Intrinsics.areEqual((Object) this.stopLimitPrice, (Object) order.stopLimitPrice) || !Intrinsics.areEqual((Object) this.stopTriggerPrice, (Object) order.stopTriggerPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.advisor, order.advisor)) {
            int i15 = ColorUtils + 85;
            IsEnabledMessageCompanion = i15 % 128;
            return i15 % 2 == 0;
        }
        if (this.typeStop != order.typeStop || !Intrinsics.areEqual(this.opportunityId, order.opportunityId) || this.executionType != order.executionType || this.orderTicket != order.orderTicket || !Intrinsics.areEqual(this.responsible, order.responsible) || !Intrinsics.areEqual((Object) this.reductionQuantity, (Object) order.reductionQuantity) || !Intrinsics.areEqual(this.senderModule, order.senderModule) || !Intrinsics.areEqual(this.tool, order.tool) || !Intrinsics.areEqual(this.platform, order.platform) || !Intrinsics.areEqual(this.componentId, order.componentId) || !Intrinsics.areEqual(this.executionTime, order.executionTime) || !Intrinsics.areEqual(this.statusExec, order.statusExec) || !Intrinsics.areEqual(this.clientVerifyCode, order.clientVerifyCode) || !Intrinsics.areEqual(this.sendTimeUnix, order.sendTimeUnix) || !Intrinsics.areEqual(this.validityDateUnix, order.validityDateUnix) || !Intrinsics.areEqual(this.executionTimeUnix, order.executionTimeUnix) || !Intrinsics.areEqual(this.canCancel, order.canCancel) || !Intrinsics.areEqual(this.canModify, order.canModify)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.confirmationID, order.confirmationID)) {
            int i16 = IsEnabledMessageCompanion + 3;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            return false;
        }
        if (Intrinsics.areEqual((Object) this.adjustPrice, (Object) order.adjustPrice)) {
            return Intrinsics.areEqual(this.sendTimeUnixDate, order.sendTimeUnixDate) && Intrinsics.areEqual(this.validityDateUnixDate, order.validityDateUnixDate) && Intrinsics.areEqual(this.validityDateTimeUnixDate, order.validityDateTimeUnixDate);
        }
        int i18 = IsEnabledMessageCompanion + 47;
        ColorUtils = i18 % 128;
        int i19 = i18 % 2;
        return false;
    }

    public final Order copy(Long updatedFields, Long brand, Date sendTime, Long clientCode, String clientName, String stock, Side side, Double quantity, Double availableQuantity, Double cancelQuantity, Double filledQuantity, Double entryLimitPrice, OrderTimeInForce timeInForce, Date validityDate, OrderStatus status, Long executions, String clOrderID, String orderId, String comment, Double averagePrice, Double maxFloor, String uniqueID, String callBackMessage, TradeModule module, String origClOrderID, Double entryTriggerPrice, Double reductionLimitPrice, Double reductionTriggerPrice, Double objectiveLimitPrice, Double objectiveTriggerPrice, Double stopLimitPrice, Double stopTriggerPrice, String advisor, TypeStop typeStop, Long opportunityId, rico.com.br.library.bull.socketsdk.data.model.StrategyExecution executionType, OrderTicket orderTicket, String responsible, Double reductionQuantity, String senderModule, String tool, String platform, String componentId, Long executionTime, Long statusExec, Long clientVerifyCode, Long sendTimeUnix, Long validityDateUnix, Long executionTimeUnix, Boolean canCancel, Boolean canModify, String confirmationID, Double adjustPrice, Date sendTimeUnixDate, Date validityDateUnixDate, Date validityDateTimeUnixDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(typeStop, "");
        Order order = new Order(updatedFields, brand, sendTime, clientCode, clientName, stock, side, quantity, availableQuantity, cancelQuantity, filledQuantity, entryLimitPrice, timeInForce, validityDate, status, executions, clOrderID, orderId, comment, averagePrice, maxFloor, uniqueID, callBackMessage, module, origClOrderID, entryTriggerPrice, reductionLimitPrice, reductionTriggerPrice, objectiveLimitPrice, objectiveTriggerPrice, stopLimitPrice, stopTriggerPrice, advisor, typeStop, opportunityId, executionType, orderTicket, responsible, reductionQuantity, senderModule, tool, platform, componentId, executionTime, statusExec, clientVerifyCode, sendTimeUnix, validityDateUnix, executionTimeUnix, canCancel, canModify, confirmationID, adjustPrice, sendTimeUnixDate, validityDateUnixDate, validityDateTimeUnixDate);
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return order;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.availableQuantity;
        int i4 = i3 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return d;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.quantity;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Side component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Side side = this.side;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return side;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Date component56() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Date date = this.validityDateTimeUnixDate;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return date;
    }

    public final Date component55() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.validityDateUnixDate;
        int i5 = i2 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    public final Date component54() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.sendTimeUnixDate;
        }
        throw null;
    }

    public final Double component53() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.adjustPrice;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String component52() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.confirmationID;
        int i4 = i3 + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Boolean component51() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.canModify;
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return bool;
    }

    public final Boolean component50() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            bool = this.canCancel;
            int i4 = 43 / 0;
        } else {
            bool = this.canCancel;
        }
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.clientName;
        }
        int i3 = 2 / 0;
        return this.clientName;
    }

    public final Long component49() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.executionTimeUnix;
        }
        throw null;
    }

    public final Long component48() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Long l = this.validityDateUnix;
        int i4 = i3 + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return l;
    }

    public final Long component47() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.sendTimeUnix;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        throw null;
    }

    public final Long component46() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.clientVerifyCode;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final Long component45() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.statusExec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long component44() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Long l = this.executionTime;
        int i4 = i3 + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return l;
    }

    public final String component43() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.componentId;
        int i4 = i3 + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component42() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.platform;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component41() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tool;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return str;
    }

    public final String component40() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.senderModule;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Long l = this.clientCode;
        int i4 = i2 + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return l;
    }

    public final Double component39() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.reductionQuantity;
        int i4 = i2 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component38() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.responsible;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final OrderTicket component37() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OrderTicket orderTicket = this.orderTicket;
        int i5 = i3 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return orderTicket;
        }
        throw null;
    }

    public final rico.com.br.library.bull.socketsdk.data.model.StrategyExecution component36() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution = this.executionType;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return strategyExecution;
        }
        throw null;
    }

    public final Long component35() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Long l = this.opportunityId;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return l;
    }

    public final TypeStop component34() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        TypeStop typeStop = this.typeStop;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return typeStop;
    }

    public final String component33() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.advisor;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component32() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.stopTriggerPrice;
        int i4 = i2 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double component31() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.stopLimitPrice;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component30() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.objectiveTriggerPrice;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return d;
    }

    public final Date component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Date date = this.sendTime;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return date;
    }

    public final Double component29() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.objectiveLimitPrice;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component28() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Double d = this.reductionTriggerPrice;
        int i4 = i3 + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component27() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.reductionLimitPrice;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return d;
    }

    public final Double component26() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.entryTriggerPrice;
            int i4 = 95 / 0;
        } else {
            d = this.entryTriggerPrice;
        }
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component25() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.origClOrderID;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return str;
    }

    public final TradeModule component24() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        TradeModule tradeModule = this.module;
        int i4 = i3 + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tradeModule;
    }

    public final String component23() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.callBackMessage;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component22() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.uniqueID;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double component21() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.maxFloor;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component20() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.averagePrice;
        int i4 = i3 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Long component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Long l = this.brand;
        int i4 = i3 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return l;
    }

    public final String component19() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.comment;
        }
        throw null;
    }

    public final String component18() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component17() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.clOrderID;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Long component16() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.executions;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return l;
    }

    public final OrderStatus component15() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        OrderStatus orderStatus = this.status;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return orderStatus;
    }

    public final Date component14() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.validityDate;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OrderTimeInForce component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return orderTimeInForce;
        }
        throw null;
    }

    public final Double component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.entryLimitPrice;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.filledQuantity;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.cancelQuantity;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
        return d;
    }

    public final Long component1() {
        Long l;
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            l = this.updatedFields;
            int i4 = 50 / 0;
        } else {
            l = this.updatedFields;
        }
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return l;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Order copy$default(Order order, Long l, Long l2, Date date, Long l3, String str, String str2, Side side, Double d, Double d2, Double d3, Double d4, Double d5, OrderTimeInForce orderTimeInForce, Date date2, OrderStatus orderStatus, Long l4, String str3, String str4, String str5, Double d6, Double d7, String str6, String str7, TradeModule tradeModule, String str8, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, String str9, TypeStop typeStop, Long l5, rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution, OrderTicket orderTicket, String str10, Double d15, String str11, String str12, String str13, String str14, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Boolean bool, Boolean bool2, String str15, Double d16, Date date3, Date date4, Date date5, int i, int i2, Object obj) {
        Date date6;
        String str16;
        Double d17;
        OrderStatus orderStatus2;
        Double d18;
        Long l12;
        Long l13;
        String str17;
        Double d19;
        Double d20;
        Double d21;
        Double d22;
        String str18;
        Double d23;
        Double d24;
        Double d25;
        Double d26;
        Double d27;
        Double d28;
        Long l14;
        Long l15;
        int i3 = 2 % 2;
        Long l16 = (i & 1) != 0 ? order.updatedFields : l;
        Long l17 = (i & 2) != 0 ? order.brand : l2;
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 73;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            date6 = order.sendTime;
        } else {
            date6 = date;
        }
        Long l18 = (i & 8) != 0 ? order.clientCode : l3;
        if ((i & 16) != 0) {
            str16 = order.clientName;
            int i6 = ColorUtils + 9;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str16 = str;
        }
        String str19 = (i & 32) != 0 ? order.stock : str2;
        Side side2 = (i & 64) != 0 ? order.side : side;
        Double d29 = (i & 128) != 0 ? order.quantity : d;
        Double d30 = (i & 256) != 0 ? order.availableQuantity : d2;
        Double d31 = (i & 512) != 0 ? order.cancelQuantity : d3;
        if ((i & 1024) != 0) {
            int i8 = ColorUtils + 97;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            d17 = order.filledQuantity;
        } else {
            d17 = d4;
        }
        Double d32 = (i & 2048) != 0 ? order.entryLimitPrice : d5;
        OrderTimeInForce orderTimeInForce2 = (i & 4096) != 0 ? order.timeInForce : orderTimeInForce;
        Date date7 = (i & 8192) != 0 ? order.validityDate : date2;
        OrderStatus orderStatus3 = (i & 16384) != 0 ? order.status : orderStatus;
        Object obj2 = null;
        if ((i & 32768) != 0) {
            orderStatus2 = orderStatus3;
            int i10 = ColorUtils + 101;
            d18 = d32;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                Long l19 = order.executions;
                throw null;
            }
            l12 = order.executions;
        } else {
            orderStatus2 = orderStatus3;
            d18 = d32;
            l12 = l4;
        }
        String str20 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? order.clOrderID : str3;
        String str21 = (i & 131072) != 0 ? order.orderId : str4;
        String str22 = (i & 262144) != 0 ? order.comment : str5;
        if ((i & 524288) != 0) {
            str17 = str22;
            int i11 = IsEnabledMessageCompanion + 123;
            l13 = l12;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            d19 = order.averagePrice;
            if (i12 != 0) {
                int i13 = 1 / 0;
            }
        } else {
            l13 = l12;
            str17 = str22;
            d19 = d6;
        }
        if ((1048576 & i) != 0) {
            Double d33 = order.maxFloor;
            int i14 = IsEnabledMessageCompanion + 71;
            d20 = d19;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            d21 = d33;
        } else {
            d20 = d19;
            d21 = d7;
        }
        String str23 = (2097152 & i) != 0 ? order.uniqueID : str6;
        String str24 = (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? order.callBackMessage : str7;
        TradeModule tradeModule2 = (i & 8388608) != 0 ? order.module : tradeModule;
        String str25 = (i & 16777216) != 0 ? order.origClOrderID : str8;
        if ((i & 33554432) != 0) {
            str18 = str25;
            int i16 = ColorUtils + 87;
            d22 = d21;
            IsEnabledMessageCompanion = i16 % 128;
            if (i16 % 2 == 0) {
                Double d34 = order.entryTriggerPrice;
                obj2.hashCode();
                throw null;
            }
            d23 = order.entryTriggerPrice;
        } else {
            d22 = d21;
            str18 = str25;
            d23 = d8;
        }
        Double d35 = (67108864 & i) != 0 ? order.reductionLimitPrice : d9;
        Double d36 = (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? order.reductionTriggerPrice : d10;
        Double d37 = (i & 268435456) != 0 ? order.objectiveLimitPrice : d11;
        Double d38 = (i & 536870912) != 0 ? order.objectiveTriggerPrice : d12;
        if ((i & 1073741824) != 0) {
            d25 = d38;
            int i17 = ColorUtils + 53;
            d24 = d23;
            IsEnabledMessageCompanion = i17 % 128;
            int i18 = i17 % 2;
            d26 = order.stopLimitPrice;
            if (i18 == 0) {
                int i19 = 32 / 0;
            }
        } else {
            d24 = d23;
            d25 = d38;
            d26 = d13;
        }
        if ((i & Integer.MIN_VALUE) != 0) {
            int i20 = IsEnabledMessageCompanion + 97;
            ColorUtils = i20 % 128;
            if (i20 % 2 != 0) {
                Double d39 = order.stopTriggerPrice;
                obj2.hashCode();
                throw null;
            }
            d27 = order.stopTriggerPrice;
        } else {
            d27 = d14;
        }
        String str26 = (i2 & 1) != 0 ? order.advisor : str9;
        TypeStop typeStop2 = (i2 & 2) != 0 ? order.typeStop : typeStop;
        Long l20 = (i2 & 4) != 0 ? order.opportunityId : l5;
        rico.com.br.library.bull.socketsdk.data.model.StrategyExecution strategyExecution2 = (i2 & 8) != 0 ? order.executionType : strategyExecution;
        OrderTicket orderTicket2 = (i2 & 16) != 0 ? order.orderTicket : orderTicket;
        String str27 = (i2 & 32) != 0 ? order.responsible : str10;
        Double d40 = (i2 & 64) != 0 ? order.reductionQuantity : d15;
        String str28 = (i2 & 128) != 0 ? order.senderModule : str11;
        String str29 = (i2 & 256) != 0 ? order.tool : str12;
        String str30 = (i2 & 512) != 0 ? order.platform : str13;
        String str31 = (i2 & 1024) != 0 ? order.componentId : str14;
        Long l21 = (i2 & 2048) != 0 ? order.executionTime : l6;
        Long l22 = (i2 & 4096) != 0 ? order.statusExec : l7;
        Long l23 = (i2 & 8192) != 0 ? order.clientVerifyCode : l8;
        Long l24 = (i2 & 16384) != 0 ? order.sendTimeUnix : l9;
        if ((i2 & 32768) != 0) {
            l14 = l24;
            int i21 = IsEnabledMessageCompanion + 9;
            d28 = d27;
            ColorUtils = i21 % 128;
            if (i21 % 2 != 0) {
                Long l25 = order.validityDateUnix;
                obj2.hashCode();
                throw null;
            }
            l15 = order.validityDateUnix;
        } else {
            d28 = d27;
            l14 = l24;
            l15 = l10;
        }
        return order.copy(l16, l17, date6, l18, str16, str19, side2, d29, d30, d31, d17, d18, orderTimeInForce2, date7, orderStatus2, l13, str20, str21, str17, d20, d22, str23, str24, tradeModule2, str18, d24, d35, d36, d37, d25, d26, d28, str26, typeStop2, l20, strategyExecution2, orderTicket2, str27, d40, str28, str29, str30, str31, l21, l22, l23, l14, l15, (65536 & i2) != 0 ? order.executionTimeUnix : l11, (i2 & 131072) != 0 ? order.canCancel : bool, (i2 & 262144) != 0 ? order.canModify : bool2, (i2 & 524288) != 0 ? order.confirmationID : str15, (i2 & 1048576) != 0 ? order.adjustPrice : d16, (i2 & 2097152) != 0 ? order.sendTimeUnixDate : date3, (i2 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? order.validityDateUnixDate : date4, (i2 & 8388608) != 0 ? order.validityDateTimeUnixDate : date5);
    }
}
