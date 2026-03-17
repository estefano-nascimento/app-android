package br.com.xpinc.stock.exchange.model;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\bD\n\u0002\u0010\u000b\n\u0002\bO\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010,J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010,J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010,J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010*J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020\nHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b5\u00104J\u0012\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b6\u00104J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010,J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010,J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010,J\u0012\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b:\u0010,J\u0012\u0010;\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b;\u00104J\u0012\u0010<\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b<\u00104J\u0012\u0010=\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b=\u00104J\u0012\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b>\u00104J\u0012\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b?\u00104J\u0012\u0010@\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b@\u00104J\u0012\u0010A\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bA\u00104J\u0012\u0010B\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bB\u00104J\u0012\u0010C\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bC\u00104J\u0012\u0010D\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bD\u00104J\u0012\u0010E\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bE\u00104J\u0012\u0010F\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bF\u00104J\u0012\u0010G\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bG\u00104J\u0012\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bH\u00104J\u0012\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bI\u00104J\u0012\u0010J\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bJ\u0010,J\u0012\u0010K\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bK\u00104J\u0012\u0010L\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bL\u0010,J\u0012\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bM\u0010,J \u0003\u0010N\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\bN\u0010OJ\u001a\u0010R\u001a\u00020Q2\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bT\u0010UJ\u0010\u0010V\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bV\u0010,R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010W\u001a\u0004\bX\u0010*\"\u0004\bY\u0010ZR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010[\u001a\u0004\b\\\u0010,\"\u0004\b]\u0010^R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010[\u001a\u0004\b_\u0010,\"\u0004\b`\u0010^R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010[\u001a\u0004\ba\u0010,\"\u0004\bb\u0010^R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010[\u001a\u0004\bc\u0010,\"\u0004\bd\u0010^R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010W\u001a\u0004\be\u0010*\"\u0004\bf\u0010ZR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010g\u001a\u0004\bh\u00102\"\u0004\bi\u0010jR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010k\u001a\u0004\bl\u00104\"\u0004\bm\u0010nR$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010k\u001a\u0004\bo\u00104\"\u0004\bp\u0010nR$\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010k\u001a\u0004\bq\u00104\"\u0004\br\u0010nR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010[\u001a\u0004\bs\u0010,\"\u0004\bt\u0010^R$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010[\u001a\u0004\bu\u0010,\"\u0004\bv\u0010^R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010[\u001a\u0004\bw\u0010,\"\u0004\bx\u0010^R$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010[\u001a\u0004\by\u0010,\"\u0004\bz\u0010^R$\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010k\u001a\u0004\b{\u00104\"\u0004\b|\u0010nR$\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010k\u001a\u0004\b}\u00104\"\u0004\b~\u0010nR%\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0013\n\u0004\b\u0016\u0010k\u001a\u0004\b\u007f\u00104\"\u0005\b\u0080\u0001\u0010nR&\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0017\u0010k\u001a\u0005\b\u0081\u0001\u00104\"\u0005\b\u0082\u0001\u0010nR&\u0010\u0018\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010k\u001a\u0005\b\u0083\u0001\u00104\"\u0005\b\u0084\u0001\u0010nR&\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0019\u0010k\u001a\u0005\b\u0085\u0001\u00104\"\u0005\b\u0086\u0001\u0010nR&\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010k\u001a\u0005\b\u0087\u0001\u00104\"\u0005\b\u0088\u0001\u0010nR&\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010k\u001a\u0005\b\u0089\u0001\u00104\"\u0005\b\u008a\u0001\u0010nR&\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010k\u001a\u0005\b\u008b\u0001\u00104\"\u0005\b\u008c\u0001\u0010nR&\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001d\u0010k\u001a\u0005\b\u008d\u0001\u00104\"\u0005\b\u008e\u0001\u0010nR&\u0010\u001e\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001e\u0010k\u001a\u0005\b\u008f\u0001\u00104\"\u0005\b\u0090\u0001\u0010nR&\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010k\u001a\u0005\b\u0091\u0001\u00104\"\u0005\b\u0092\u0001\u0010nR&\u0010 \u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b \u0010k\u001a\u0005\b\u0093\u0001\u00104\"\u0005\b\u0094\u0001\u0010nR&\u0010!\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b!\u0010k\u001a\u0005\b\u0095\u0001\u00104\"\u0005\b\u0096\u0001\u0010nR&\u0010\"\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\"\u0010k\u001a\u0005\b\u0097\u0001\u00104\"\u0005\b\u0098\u0001\u0010nR&\u0010#\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b#\u0010[\u001a\u0005\b\u0099\u0001\u0010,\"\u0005\b\u009a\u0001\u0010^R&\u0010$\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b$\u0010k\u001a\u0005\b\u009b\u0001\u00104\"\u0005\b\u009c\u0001\u0010nR&\u0010%\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b%\u0010[\u001a\u0005\b\u009d\u0001\u0010,\"\u0005\b\u009e\u0001\u0010^R&\u0010&\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b&\u0010[\u001a\u0005\b\u009f\u0001\u0010,\"\u0005\b \u0001\u0010^"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/QuoteResponse;", "", "", "msgSeqNum", "", "sendingTime", "symbol", "securityExchange", "securityId", "securityIdSource", "", "rptSeqs", "", "lastPrice", "lastQty", "netChange", "tickDirection", "tradeDate", "tradeTime", "status", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "high", "low", "close", "bestBuyPrice", "bestBuyQty", "bestSellPrice", "bestSellQty", "vwap", "tradeVolume", "financialVolume", "trades", "theoreticalOpeningPrice", "theoreticalOpeningQty", "previousClosingPrice", "previousClosingDate", "imbalanceQty", "tradeCondition", "openingTradingTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "()Ljava/lang/Double;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/model/QuoteResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getMsgSeqNum", "setMsgSeqNum", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "getSendingTime", "setSendingTime", "(Ljava/lang/String;)V", "getSymbol", "setSymbol", "getSecurityExchange", "setSecurityExchange", "getSecurityId", "setSecurityId", "getSecurityIdSource", "setSecurityIdSource", "Ljava/util/List;", "getRptSeqs", "setRptSeqs", "(Ljava/util/List;)V", "Ljava/lang/Double;", "getLastPrice", "setLastPrice", "(Ljava/lang/Double;)V", "getLastQty", "setLastQty", "getNetChange", "setNetChange", "getTickDirection", "setTickDirection", "getTradeDate", "setTradeDate", "getTradeTime", "setTradeTime", "getStatus", "setStatus", "getOpen", "setOpen", "getHigh", "setHigh", "getLow", "setLow", "getClose", "setClose", "getBestBuyPrice", "setBestBuyPrice", "getBestBuyQty", "setBestBuyQty", "getBestSellPrice", "setBestSellPrice", "getBestSellQty", "setBestSellQty", "getVwap", "setVwap", "getTradeVolume", "setTradeVolume", "getFinancialVolume", "setFinancialVolume", "getTrades", "setTrades", "getTheoreticalOpeningPrice", "setTheoreticalOpeningPrice", "getTheoreticalOpeningQty", "setTheoreticalOpeningQty", "getPreviousClosingPrice", "setPreviousClosingPrice", "getPreviousClosingDate", "setPreviousClosingDate", "getImbalanceQty", "setImbalanceQty", "getTradeCondition", "setTradeCondition", "getOpeningTradingTime", "setOpeningTradingTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuoteResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private Double bestBuyPrice;
    private Double bestBuyQty;
    private Double bestSellPrice;
    private Double bestSellQty;
    private Double close;
    private Double financialVolume;
    private Double high;
    private Double imbalanceQty;
    private Double lastPrice;
    private Double lastQty;
    private Double low;
    private Integer msgSeqNum;
    private Double netChange;
    private Double open;
    private String openingTradingTime;
    private String previousClosingDate;
    private Double previousClosingPrice;
    private List<Integer> rptSeqs;
    private String securityExchange;
    private String securityId;
    private Integer securityIdSource;
    private String sendingTime;
    private String status;
    private String symbol;
    private Double theoreticalOpeningPrice;
    private Double theoreticalOpeningQty;
    private String tickDirection;
    private String tradeCondition;
    private String tradeDate;
    private String tradeTime;
    private Double tradeVolume;
    private Double trades;
    private Double vwap;

    public QuoteResponse(Integer num, String str, String str2, String str3, String str4, Integer num2, List<Integer> list, Double d, Double d2, Double d3, String str5, String str6, String str7, String str8, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, Double d18, String str9, Double d19, String str10, String str11) {
        Intrinsics.checkNotNullParameter(list, "");
        this.msgSeqNum = num;
        this.sendingTime = str;
        this.symbol = str2;
        this.securityExchange = str3;
        this.securityId = str4;
        this.securityIdSource = num2;
        this.rptSeqs = list;
        this.lastPrice = d;
        this.lastQty = d2;
        this.netChange = d3;
        this.tickDirection = str5;
        this.tradeDate = str6;
        this.tradeTime = str7;
        this.status = str8;
        this.open = d4;
        this.high = d5;
        this.low = d6;
        this.close = d7;
        this.bestBuyPrice = d8;
        this.bestBuyQty = d9;
        this.bestSellPrice = d10;
        this.bestSellQty = d11;
        this.vwap = d12;
        this.tradeVolume = d13;
        this.financialVolume = d14;
        this.trades = d15;
        this.theoreticalOpeningPrice = d16;
        this.theoreticalOpeningQty = d17;
        this.previousClosingPrice = d18;
        this.previousClosingDate = str9;
        this.imbalanceQty = d19;
        this.tradeCondition = str10;
        this.openingTradingTime = str11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuoteResponse(Integer num, String str, String str2, String str3, String str4, Integer num2, List list, Double d, Double d2, Double d3, String str5, String str6, String str7, String str8, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, Double d18, String str9, Double d19, String str10, String str11, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Double d20;
        String str17;
        Double d21;
        Double d22;
        Double d23;
        Double d24;
        Double d25;
        Double d26;
        Double d27;
        Double d28;
        Double d29;
        Double d30;
        Double d31;
        Double d32;
        Double d33;
        Double d34;
        Double d35;
        Double d36;
        Double d37;
        String str18;
        Object obj = null;
        Integer num3 = (i & 1) != 0 ? null : num;
        String str19 = (i & 2) != 0 ? null : str;
        String str20 = (i & 4) != 0 ? null : str2;
        if ((i & 8) != 0) {
            int i3 = ColorUtilsCompanion + 43;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str12 = null;
        } else {
            str12 = str3;
        }
        if ((i & 16) != 0) {
            int i4 = 2 % 2;
            str13 = null;
        } else {
            str13 = str4;
        }
        Integer num4 = (i & 32) != 0 ? null : num2;
        List listEmptyList = (i & 64) != 0 ? CollectionsKt.emptyList() : list;
        Double d38 = (i & 128) != 0 ? null : d;
        Double d39 = (i & 256) != 0 ? null : d2;
        Double d40 = (i & 512) != 0 ? null : d3;
        if ((i & 1024) != 0) {
            int i5 = ColorUtilsCompanion + 123;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str14 = null;
        } else {
            str14 = str5;
        }
        if ((i & 2048) != 0) {
            int i7 = FlutterError + 105;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str15 = null;
        } else {
            str15 = str6;
        }
        String str21 = (i & 4096) != 0 ? null : str7;
        if ((i & 8192) != 0) {
            int i9 = 2 % 2;
            str16 = null;
        } else {
            str16 = str8;
        }
        Double d41 = (i & 16384) != 0 ? null : d4;
        if ((i & 32768) != 0) {
            int i10 = 2 % 2;
            d20 = null;
        } else {
            d20 = d5;
        }
        Double d42 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : d6;
        if ((i & 131072) != 0) {
            d21 = d41;
            int i11 = FlutterError + 85;
            str17 = str16;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
            d22 = null;
        } else {
            str17 = str16;
            d21 = d41;
            d22 = d7;
        }
        Double d43 = (262144 & i) != 0 ? null : d8;
        if ((i & 524288) != 0) {
            d24 = d43;
            int i14 = ColorUtilsCompanion + 49;
            d23 = d22;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            d25 = null;
        } else {
            d23 = d22;
            d24 = d43;
            d25 = d9;
        }
        Double d44 = (1048576 & i) != 0 ? null : d10;
        if ((i & 2097152) != 0) {
            d27 = d44;
            int i16 = ColorUtilsCompanion + 49;
            d26 = d25;
            FlutterError = i16 % 128;
            int i17 = i16 % 2;
            int i18 = 2 % 2;
            d28 = null;
        } else {
            d26 = d25;
            d27 = d44;
            d28 = d11;
        }
        if ((4194304 & i) != 0) {
            int i19 = ColorUtilsCompanion + 115;
            d29 = d28;
            FlutterError = i19 % 128;
            int i20 = i19 % 2;
            d30 = null;
        } else {
            d29 = d28;
            d30 = d12;
        }
        Double d45 = (8388608 & i) != 0 ? null : d13;
        Double d46 = (i & 16777216) != 0 ? null : d14;
        if ((i & 33554432) != 0) {
            d32 = d45;
            int i21 = FlutterError + 73;
            d31 = d30;
            ColorUtilsCompanion = i21 % 128;
            if (i21 % 2 == 0) {
                int i22 = 21 / 0;
            }
            d33 = null;
        } else {
            d31 = d30;
            d32 = d45;
            d33 = d15;
        }
        Double d47 = (67108864 & i) != 0 ? null : d16;
        if ((i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0) {
            d35 = d47;
            int i23 = FlutterError + 7;
            d34 = d33;
            ColorUtilsCompanion = i23 % 128;
            int i24 = i23 % 2;
            d36 = null;
        } else {
            d34 = d33;
            d35 = d47;
            d36 = d17;
        }
        Double d48 = (268435456 & i) != 0 ? null : d18;
        String str22 = (i & 536870912) != 0 ? null : str9;
        Double d49 = (i & 1073741824) != 0 ? null : d19;
        if ((i & Integer.MIN_VALUE) != 0) {
            int i25 = ColorUtilsCompanion + 55;
            d37 = d48;
            FlutterError = i25 % 128;
            if (i25 % 2 != 0) {
                int i26 = 48 / 0;
            }
            str18 = null;
        } else {
            d37 = d48;
            str18 = str10;
        }
        this(num3, str19, str20, str12, str13, num4, listEmptyList, d38, d39, d40, str14, str15, str21, str17, d21, d20, d42, d23, d24, d26, d27, d29, d31, d32, d46, d34, d35, d36, d37, str22, d49, str18, (i2 & 1) != 0 ? null : str11);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.msgSeqNum;
        String str = this.sendingTime;
        String str2 = this.symbol;
        String str3 = this.securityExchange;
        String str4 = this.securityId;
        Integer num2 = this.securityIdSource;
        List<Integer> list = this.rptSeqs;
        Double d = this.lastPrice;
        Double d2 = this.lastQty;
        Double d3 = this.netChange;
        String str5 = this.tickDirection;
        String str6 = this.tradeDate;
        String str7 = this.tradeTime;
        String str8 = this.status;
        Double d4 = this.open;
        Double d5 = this.high;
        Double d6 = this.low;
        Double d7 = this.close;
        Double d8 = this.bestBuyPrice;
        Double d9 = this.bestBuyQty;
        Double d10 = this.bestSellPrice;
        Double d11 = this.bestSellQty;
        Double d12 = this.vwap;
        Double d13 = this.tradeVolume;
        Double d14 = this.financialVolume;
        Double d15 = this.trades;
        Double d16 = this.theoreticalOpeningPrice;
        Double d17 = this.theoreticalOpeningQty;
        Double d18 = this.previousClosingPrice;
        String str9 = this.previousClosingDate;
        Double d19 = this.imbalanceQty;
        String str10 = this.tradeCondition;
        String str11 = this.openingTradingTime;
        StringBuilder sb = new StringBuilder("QuoteResponse(msgSeqNum=");
        sb.append(num);
        sb.append(", sendingTime=");
        sb.append(str);
        sb.append(", symbol=");
        sb.append(str2);
        sb.append(", securityExchange=");
        sb.append(str3);
        sb.append(", securityId=");
        sb.append(str4);
        sb.append(", securityIdSource=");
        sb.append(num2);
        sb.append(", rptSeqs=");
        sb.append(list);
        sb.append(", lastPrice=");
        sb.append(d);
        sb.append(", lastQty=");
        sb.append(d2);
        sb.append(", netChange=");
        sb.append(d3);
        sb.append(", tickDirection=");
        sb.append(str5);
        sb.append(", tradeDate=");
        sb.append(str6);
        sb.append(", tradeTime=");
        sb.append(str7);
        sb.append(", status=");
        sb.append(str8);
        sb.append(", open=");
        sb.append(d4);
        sb.append(", high=");
        sb.append(d5);
        sb.append(", low=");
        sb.append(d6);
        sb.append(", close=");
        sb.append(d7);
        sb.append(", bestBuyPrice=");
        sb.append(d8);
        sb.append(", bestBuyQty=");
        sb.append(d9);
        sb.append(", bestSellPrice=");
        sb.append(d10);
        sb.append(", bestSellQty=");
        sb.append(d11);
        sb.append(", vwap=");
        sb.append(d12);
        sb.append(", tradeVolume=");
        sb.append(d13);
        sb.append(", financialVolume=");
        sb.append(d14);
        sb.append(", trades=");
        sb.append(d15);
        sb.append(", theoreticalOpeningPrice=");
        sb.append(d16);
        sb.append(", theoreticalOpeningQty=");
        sb.append(d17);
        sb.append(", previousClosingPrice=");
        sb.append(d18);
        sb.append(", previousClosingDate=");
        sb.append(str9);
        sb.append(", imbalanceQty=");
        sb.append(d19);
        sb.append(", tradeCondition=");
        sb.append(str10);
        sb.append(", openingTradingTime=");
        sb.append(str11);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setVwap(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.vwap = d;
        int i5 = i3 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTrades(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.trades = d;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTradeVolume(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.tradeVolume = d;
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTradeTime(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.tradeTime = str;
        if (i4 != 0) {
            int i5 = 28 / 0;
        }
        int i6 = i3 + 107;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setTradeDate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.tradeDate = str;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setTradeCondition(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.tradeCondition = str;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setTickDirection(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.tickDirection = str;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTheoreticalOpeningQty(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.theoreticalOpeningQty = d;
        if (i4 != 0) {
            int i5 = 26 / 0;
        }
        int i6 = i2 + 37;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setTheoreticalOpeningPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.theoreticalOpeningPrice = d;
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setSymbol(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.symbol = str;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setStatus(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.status = str;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setSendingTime(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.sendingTime = str;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSecurityIdSource(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.securityIdSource = num;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSecurityId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.securityId = str;
        if (i4 == 0) {
            int i5 = 4 / 0;
        }
        int i6 = i3 + 63;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setSecurityExchange(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.securityExchange = str;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setRptSeqs(List<Integer> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.rptSeqs = list;
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        int i5 = ColorUtilsCompanion + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPreviousClosingPrice(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.previousClosingPrice = d;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPreviousClosingDate(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.previousClosingDate = str;
        if (i4 == 0) {
            int i5 = 6 / 0;
        }
        int i6 = i2 + 43;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOpeningTradingTime(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.openingTradingTime = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setOpen(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.open = d;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setNetChange(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.netChange = d;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setMsgSeqNum(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.msgSeqNum = num;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLow(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.low = d;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLastQty(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.lastQty = d;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLastPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.lastPrice = d;
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
    }

    public final void setImbalanceQty(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.imbalanceQty = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setHigh(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.high = d;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFinancialVolume(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.financialVolume = d;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setClose(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.close = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setBestSellQty(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.bestSellQty = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setBestSellPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.bestSellPrice = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBestBuyQty(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.bestBuyQty = d;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setBestBuyPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.bestBuyPrice = d;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        int i2;
        int iHashCode4;
        int i3;
        int iHashCode5;
        int i4;
        int iHashCode6;
        int i5;
        int iHashCode7;
        int i6;
        int iHashCode8;
        int i7;
        int iHashCode9;
        int i8 = 2 % 2;
        Integer num = this.msgSeqNum;
        int iHashCode10 = num == null ? 0 : num.hashCode();
        String str = this.sendingTime;
        int iHashCode11 = str == null ? 0 : str.hashCode();
        String str2 = this.symbol;
        int iHashCode12 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.securityExchange;
        int iHashCode13 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.securityId;
        int iHashCode14 = str4 == null ? 0 : str4.hashCode();
        Integer num2 = this.securityIdSource;
        int iHashCode15 = num2 == null ? 0 : num2.hashCode();
        int iHashCode16 = this.rptSeqs.hashCode();
        Double d = this.lastPrice;
        int iHashCode17 = d == null ? 0 : d.hashCode();
        Double d2 = this.lastQty;
        int iHashCode18 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.netChange;
        int iHashCode19 = d3 == null ? 0 : d3.hashCode();
        String str5 = this.tickDirection;
        int iHashCode20 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.tradeDate;
        if (str6 == null) {
            int i9 = FlutterError + 13;
            ColorUtilsCompanion = i9 % 128;
            iHashCode = i9 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str6.hashCode();
        }
        String str7 = this.tradeTime;
        if (str7 == null) {
            int i10 = FlutterError + 19;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str7.hashCode();
        }
        String str8 = this.status;
        if (str8 == null) {
            int i12 = FlutterError + 81;
            i = iHashCode2;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            iHashCode3 = 0;
        } else {
            i = iHashCode2;
            iHashCode3 = str8.hashCode();
        }
        Double d4 = this.open;
        if (d4 == null) {
            int i14 = ColorUtilsCompanion + 77;
            i2 = iHashCode3;
            FlutterError = i14 % 128;
            iHashCode4 = i14 % 2 != 0 ? 1 : 0;
        } else {
            i2 = iHashCode3;
            iHashCode4 = d4.hashCode();
        }
        Double d5 = this.high;
        int iHashCode21 = d5 == null ? 0 : d5.hashCode();
        Double d6 = this.low;
        int iHashCode22 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.close;
        int iHashCode23 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.bestBuyPrice;
        if (d8 == null) {
            int i15 = ColorUtilsCompanion + 31;
            i3 = iHashCode21;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            iHashCode5 = 0;
        } else {
            i3 = iHashCode21;
            iHashCode5 = d8.hashCode();
        }
        Double d9 = this.bestBuyQty;
        if (d9 == null) {
            int i17 = ColorUtilsCompanion + 103;
            i4 = iHashCode5;
            FlutterError = i17 % 128;
            iHashCode6 = i17 % 2 != 0 ? 1 : 0;
        } else {
            i4 = iHashCode5;
            iHashCode6 = d9.hashCode();
        }
        Double d10 = this.bestSellPrice;
        if (d10 == null) {
            int i18 = ColorUtilsCompanion + 121;
            i5 = iHashCode6;
            FlutterError = i18 % 128;
            iHashCode7 = i18 % 2 != 0 ? 1 : 0;
        } else {
            i5 = iHashCode6;
            iHashCode7 = d10.hashCode();
        }
        Double d11 = this.bestSellQty;
        int iHashCode24 = d11 == null ? 0 : d11.hashCode();
        Double d12 = this.vwap;
        int iHashCode25 = d12 == null ? 0 : d12.hashCode();
        Double d13 = this.tradeVolume;
        int iHashCode26 = d13 == null ? 0 : d13.hashCode();
        Double d14 = this.financialVolume;
        int iHashCode27 = d14 == null ? 0 : d14.hashCode();
        Double d15 = this.trades;
        int iHashCode28 = d15 == null ? 0 : d15.hashCode();
        Double d16 = this.theoreticalOpeningPrice;
        int iHashCode29 = d16 == null ? 0 : d16.hashCode();
        Double d17 = this.theoreticalOpeningQty;
        if (d17 == null) {
            int i19 = ColorUtilsCompanion + 99;
            i6 = iHashCode7;
            FlutterError = i19 % 128;
            int i20 = i19 % 2;
            iHashCode8 = 0;
        } else {
            i6 = iHashCode7;
            iHashCode8 = d17.hashCode();
        }
        Double d18 = this.previousClosingPrice;
        int iHashCode30 = d18 == null ? 0 : d18.hashCode();
        String str9 = this.previousClosingDate;
        int iHashCode31 = str9 == null ? 0 : str9.hashCode();
        Double d19 = this.imbalanceQty;
        int iHashCode32 = d19 == null ? 0 : d19.hashCode();
        String str10 = this.tradeCondition;
        int iHashCode33 = str10 == null ? 0 : str10.hashCode();
        String str11 = this.openingTradingTime;
        if (str11 != null) {
            int i21 = FlutterError + 13;
            i7 = iHashCode8;
            ColorUtilsCompanion = i21 % 128;
            if (i21 % 2 == 0) {
                str11.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode9 = str11.hashCode();
        } else {
            i7 = iHashCode8;
            iHashCode9 = 0;
        }
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode10 * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + iHashCode) * 31) + i) * 31) + i2) * 31) + iHashCode4) * 31) + i3) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + iHashCode26) * 31) + iHashCode27) * 31) + iHashCode28) * 31) + iHashCode29) * 31) + i7) * 31) + iHashCode30) * 31) + iHashCode31) * 31) + iHashCode32) * 31) + iHashCode33) * 31) + iHashCode9;
    }

    public final Double getVwap() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.vwap;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getTrades() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.trades;
        int i4 = i2 + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getTradeVolume() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.tradeVolume;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getTradeTime() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradeTime;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTradeDate() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.tradeDate;
            int i4 = 84 / 0;
        } else {
            str = this.tradeDate;
        }
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTradeCondition() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tradeCondition;
        }
        throw null;
    }

    public final String getTickDirection() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.tickDirection;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getTheoreticalOpeningQty() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.theoreticalOpeningQty;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getTheoreticalOpeningPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.theoreticalOpeningPrice;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.status;
        int i4 = i2 + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getSendingTime() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sendingTime;
        }
        throw null;
    }

    public final Integer getSecurityIdSource() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.securityIdSource;
        int i4 = i2 + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final String getSecurityId() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.securityId;
        int i4 = i3 + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return str;
    }

    public final String getSecurityExchange() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.securityExchange;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Integer> getRptSeqs() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Integer> list = this.rptSeqs;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final Double getPreviousClosingPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosingPrice;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getPreviousClosingDate() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.previousClosingDate;
            int i4 = 0 / 0;
        } else {
            str = this.previousClosingDate;
        }
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOpeningTradingTime() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.openingTradingTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getOpen() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.open;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getNetChange() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.netChange;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 45 / 0;
        }
        return d;
    }

    public final Integer getMsgSeqNum() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.msgSeqNum;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double getLow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.low;
        int i4 = i2 + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getLastQty() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.lastQty;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getLastPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.lastPrice;
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getImbalanceQty() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imbalanceQty;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getHigh() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.high;
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getFinancialVolume() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.financialVolume;
        int i5 = i2 + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getClose() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.close;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getBestSellQty() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.bestSellQty;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return d;
    }

    public final Double getBestSellPrice() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.bestSellPrice;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getBestBuyQty() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.bestBuyQty;
        int i4 = i2 + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getBestBuyPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bestBuyPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof QuoteResponse)) {
            return false;
        }
        QuoteResponse quoteResponse = (QuoteResponse) other;
        if (!Intrinsics.areEqual(this.msgSeqNum, quoteResponse.msgSeqNum)) {
            int i4 = ColorUtilsCompanion + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.sendingTime, quoteResponse.sendingTime) || !Intrinsics.areEqual(this.symbol, quoteResponse.symbol) || !Intrinsics.areEqual(this.securityExchange, quoteResponse.securityExchange) || !Intrinsics.areEqual(this.securityId, quoteResponse.securityId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.securityIdSource, quoteResponse.securityIdSource)) {
            int i6 = FlutterError + 35;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.rptSeqs, quoteResponse.rptSeqs) || !Intrinsics.areEqual((Object) this.lastPrice, (Object) quoteResponse.lastPrice) || !Intrinsics.areEqual((Object) this.lastQty, (Object) quoteResponse.lastQty) || (!Intrinsics.areEqual((Object) this.netChange, (Object) quoteResponse.netChange)) || !Intrinsics.areEqual(this.tickDirection, quoteResponse.tickDirection) || !Intrinsics.areEqual(this.tradeDate, quoteResponse.tradeDate) || !Intrinsics.areEqual(this.tradeTime, quoteResponse.tradeTime) || !Intrinsics.areEqual(this.status, quoteResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.open, (Object) quoteResponse.open)) {
            int i8 = FlutterError + 39;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.high, (Object) quoteResponse.high)) {
            int i10 = FlutterError + 97;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.low, (Object) quoteResponse.low)) {
            int i12 = ColorUtilsCompanion + 91;
            FlutterError = i12 % 128;
            return i12 % 2 != 0;
        }
        if (!Intrinsics.areEqual((Object) this.close, (Object) quoteResponse.close) || !Intrinsics.areEqual((Object) this.bestBuyPrice, (Object) quoteResponse.bestBuyPrice) || !Intrinsics.areEqual((Object) this.bestBuyQty, (Object) quoteResponse.bestBuyQty) || !Intrinsics.areEqual((Object) this.bestSellPrice, (Object) quoteResponse.bestSellPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.bestSellQty, (Object) quoteResponse.bestSellQty)) {
            int i13 = FlutterError + 113;
            ColorUtilsCompanion = i13 % 128;
            return i13 % 2 == 0;
        }
        if (!Intrinsics.areEqual((Object) this.vwap, (Object) quoteResponse.vwap)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.tradeVolume, (Object) quoteResponse.tradeVolume)) {
            int i14 = FlutterError + 39;
            ColorUtilsCompanion = i14 % 128;
            if (i14 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual((Object) this.financialVolume, (Object) quoteResponse.financialVolume) || !Intrinsics.areEqual((Object) this.trades, (Object) quoteResponse.trades) || !Intrinsics.areEqual((Object) this.theoreticalOpeningPrice, (Object) quoteResponse.theoreticalOpeningPrice) || !Intrinsics.areEqual((Object) this.theoreticalOpeningQty, (Object) quoteResponse.theoreticalOpeningQty) || !Intrinsics.areEqual((Object) this.previousClosingPrice, (Object) quoteResponse.previousClosingPrice) || !Intrinsics.areEqual(this.previousClosingDate, quoteResponse.previousClosingDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.imbalanceQty, (Object) quoteResponse.imbalanceQty)) {
            int i15 = ColorUtilsCompanion + 75;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.tradeCondition, quoteResponse.tradeCondition)) {
            return false;
        }
        if (Intrinsics.areEqual(this.openingTradingTime, quoteResponse.openingTradingTime)) {
            return true;
        }
        int i17 = ColorUtilsCompanion + 77;
        FlutterError = i17 % 128;
        int i18 = i17 % 2;
        return false;
    }

    public final QuoteResponse copy(Integer msgSeqNum, String sendingTime, String symbol, String securityExchange, String securityId, Integer securityIdSource, List<Integer> rptSeqs, Double lastPrice, Double lastQty, Double netChange, String tickDirection, String tradeDate, String tradeTime, String status, Double open, Double high, Double low, Double close, Double bestBuyPrice, Double bestBuyQty, Double bestSellPrice, Double bestSellQty, Double vwap, Double tradeVolume, Double financialVolume, Double trades, Double theoreticalOpeningPrice, Double theoreticalOpeningQty, Double previousClosingPrice, String previousClosingDate, Double imbalanceQty, String tradeCondition, String openingTradingTime) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rptSeqs, "");
        QuoteResponse quoteResponse = new QuoteResponse(msgSeqNum, sendingTime, symbol, securityExchange, securityId, securityIdSource, rptSeqs, lastPrice, lastQty, netChange, tickDirection, tradeDate, tradeTime, status, open, high, low, close, bestBuyPrice, bestBuyQty, bestSellPrice, bestSellQty, vwap, tradeVolume, financialVolume, trades, theoreticalOpeningPrice, theoreticalOpeningQty, previousClosingPrice, previousClosingDate, imbalanceQty, tradeCondition, openingTradingTime);
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quoteResponse;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.lastQty;
        int i4 = i2 + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lastPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Integer> component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<Integer> list = this.rptSeqs;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.securityIdSource;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.securityId;
        int i4 = i2 + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.securityExchange;
        int i4 = i2 + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component33() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.openingTradingTime;
        int i4 = i2 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component32() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.tradeCondition;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double component31() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.imbalanceQty;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component30() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.previousClosingDate;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.symbol;
        }
        throw null;
    }

    public final Double component29() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosingPrice;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component28() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.theoreticalOpeningQty;
        int i4 = i3 + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component27() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.theoreticalOpeningPrice;
        int i5 = i3 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component26() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.trades;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component25() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.financialVolume;
        }
        throw null;
    }

    public final Double component24() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.tradeVolume;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return d;
    }

    public final Double component23() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.vwap;
        int i4 = i2 + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component22() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bestSellQty;
        }
        throw null;
    }

    public final Double component21() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            d = this.bestSellPrice;
            int i4 = 37 / 0;
        } else {
            d = this.bestSellPrice;
        }
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return d;
    }

    public final Double component20() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            d = this.bestBuyQty;
            int i4 = 16 / 0;
        } else {
            d = this.bestBuyQty;
        }
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 25 / 0;
        }
        return d;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.sendingTime;
            int i4 = 22 / 0;
        } else {
            str = this.sendingTime;
        }
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component19() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bestBuyPrice;
        }
        throw null;
    }

    public final Double component18() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.close;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.low;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.high;
        }
        throw null;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.open;
        int i4 = i3 + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.status;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradeTime;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tradeDate;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.tickDirection;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.netChange;
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        return d;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.msgSeqNum;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuoteResponse copy$default(QuoteResponse quoteResponse, Integer num, String str, String str2, String str3, String str4, Integer num2, List list, Double d, Double d2, Double d3, String str5, String str6, String str7, String str8, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, Double d18, String str9, Double d19, String str10, String str11, int i, int i2, Object obj) {
        String str12;
        String str13;
        Double d20;
        String str14;
        Double d21;
        String str15;
        Double d22;
        Double d23;
        Double d24;
        Double d25;
        Double d26;
        Double d27;
        Double d28;
        Double d29;
        Double d30;
        String str16;
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 81;
        int i5 = i4 % 128;
        FlutterError = i5;
        Integer num3 = (i4 % 2 == 0 && (i & 1) != 0) ? quoteResponse.msgSeqNum : num;
        String str17 = (i & 2) != 0 ? quoteResponse.sendingTime : str;
        if ((i & 4) != 0) {
            int i6 = i5 + 71;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str12 = quoteResponse.symbol;
        } else {
            str12 = str2;
        }
        String str18 = (i & 8) != 0 ? quoteResponse.securityExchange : str3;
        if ((i & 16) != 0) {
            int i8 = ColorUtilsCompanion + 107;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str13 = quoteResponse.securityId;
        } else {
            str13 = str4;
        }
        Integer num4 = (i & 32) != 0 ? quoteResponse.securityIdSource : num2;
        List list2 = (i & 64) != 0 ? quoteResponse.rptSeqs : list;
        if ((i & 128) != 0) {
            int i10 = FlutterError + 49;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            d20 = quoteResponse.lastPrice;
        } else {
            d20 = d;
        }
        Double d31 = (i & 256) != 0 ? quoteResponse.lastQty : d2;
        Double d32 = (i & 512) != 0 ? quoteResponse.netChange : d3;
        if ((i & 1024) != 0) {
            int i12 = ColorUtilsCompanion + 5;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            str14 = quoteResponse.tickDirection;
        } else {
            str14 = str5;
        }
        String str19 = (i & 2048) != 0 ? quoteResponse.tradeDate : str6;
        String str20 = (i & 4096) != 0 ? quoteResponse.tradeTime : str7;
        String str21 = (i & 8192) != 0 ? quoteResponse.status : str8;
        Double d33 = (i & 16384) != 0 ? quoteResponse.open : d4;
        if ((i & 32768) != 0) {
            d21 = d33;
            int i14 = FlutterError + 93;
            str15 = str20;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
            d22 = quoteResponse.high;
        } else {
            d21 = d33;
            str15 = str20;
            d22 = d5;
        }
        Double d34 = (65536 & i) != 0 ? quoteResponse.low : d6;
        Double d35 = (i & 131072) != 0 ? quoteResponse.close : d7;
        Double d36 = (i & 262144) != 0 ? quoteResponse.bestBuyPrice : d8;
        if ((i & 524288) != 0) {
            int i16 = ColorUtilsCompanion;
            d24 = d36;
            int i17 = i16 + 123;
            d23 = d22;
            FlutterError = i17 % 128;
            int i18 = i17 % 2;
            Double d37 = quoteResponse.bestBuyQty;
            if (i18 != 0) {
                int i19 = 5 / 0;
            }
            int i20 = i16 + 47;
            FlutterError = i20 % 128;
            if (i20 % 2 != 0) {
                int i21 = 3 / 3;
            }
            d25 = d37;
        } else {
            d23 = d22;
            d24 = d36;
            d25 = d9;
        }
        Double d38 = (1048576 & i) != 0 ? quoteResponse.bestSellPrice : d10;
        Double d39 = (i & 2097152) != 0 ? quoteResponse.bestSellQty : d11;
        Double d40 = (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? quoteResponse.vwap : d12;
        Object obj2 = null;
        if ((i & 8388608) != 0) {
            d27 = d40;
            int i22 = ColorUtilsCompanion + 25;
            d26 = d25;
            FlutterError = i22 % 128;
            if (i22 % 2 != 0) {
                Double d41 = quoteResponse.tradeVolume;
                throw null;
            }
            d28 = quoteResponse.tradeVolume;
        } else {
            d26 = d25;
            d27 = d40;
            d28 = d13;
        }
        Double d42 = (16777216 & i) != 0 ? quoteResponse.financialVolume : d14;
        Double d43 = (i & 33554432) != 0 ? quoteResponse.trades : d15;
        Double d44 = (i & 67108864) != 0 ? quoteResponse.theoreticalOpeningPrice : d16;
        Double d45 = (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? quoteResponse.theoreticalOpeningQty : d17;
        Double d46 = (i & 268435456) != 0 ? quoteResponse.previousClosingPrice : d18;
        if ((i & 536870912) != 0) {
            d30 = d46;
            int i23 = FlutterError + 51;
            d29 = d28;
            ColorUtilsCompanion = i23 % 128;
            if (i23 % 2 == 0) {
                String str22 = quoteResponse.previousClosingDate;
                obj2.hashCode();
                throw null;
            }
            str16 = quoteResponse.previousClosingDate;
        } else {
            d29 = d28;
            d30 = d46;
            str16 = str9;
        }
        return quoteResponse.copy(num3, str17, str12, str18, str13, num4, list2, d20, d31, d32, str14, str19, str15, str21, d21, d23, d34, d35, d24, d26, d38, d39, d27, d29, d42, d43, d44, d45, d30, str16, (1073741824 & i) != 0 ? quoteResponse.imbalanceQty : d19, (i & Integer.MIN_VALUE) != 0 ? quoteResponse.tradeCondition : str10, (i2 & 1) != 0 ? quoteResponse.openingTradingTime : str11);
    }

    public QuoteResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 1, null);
    }
}
