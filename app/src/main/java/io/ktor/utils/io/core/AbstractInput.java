package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import io.ktor.utils.io.core.internal.MalformedUTF8InputException;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import io.ktor.utils.io.core.internal.UTF8Kt;
import io.ktor.utils.io.core.internal.UnsafeKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 Å\u00012\u00020\u0001:\u0002Å\u0001B-\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH$¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010!J \u0010#\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0082\u0010¢\u0006\u0004\b#\u0010$J \u0010#\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0082\u0010¢\u0006\u0004\b#\u0010%J\u0015\u0010&\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010\u00072\u0006\u0010,\u001a\u00020\u0007H\u0000¢\u0006\u0004\b-\u0010.J\"\u0010-\u001a\u0004\u0018\u00010\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007H\u0082\u0010¢\u0006\u0004\b-\u00100J\u0019\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u0010,\u001a\u00020\u0007H\u0007¢\u0006\u0004\b1\u0010.J\u0011\u00102\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b2\u0010)J*\u00102\u001a\u00020\u00132\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u0013H$ø\u0001\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0007H\u0007¢\u0006\u0004\b9\u0010\u000eJ\u0017\u0010:\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u000eJ'\u0010=\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u0013H\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\fH\u0004¢\u0006\u0004\bA\u0010\u001cJ\u001f\u0010C\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u0013H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u0013H\u0002¢\u0006\u0004\bF\u0010\u0017J\u0017\u0010G\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\bG\u0010\u0017J8\u0010K\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\u0006\u0010H\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u0002H\u0007¢\u0006\u0004\bK\u0010MJ\u0017\u0010N\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0004H\u0000¢\u0006\u0004\bN\u0010+J\u001f\u0010P\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0013H\u0002¢\u0006\u0004\bP\u0010DJ\u0019\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010E\u001a\u00020\u0013H\u0000¢\u0006\u0004\bQ\u0010RJ!\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010E\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0007H\u0000¢\u0006\u0004\bQ\u0010SJ\u0019\u0010T\u001a\u0004\u0018\u00010\u00072\u0006\u0010E\u001a\u00020\u0013H\u0007¢\u0006\u0004\bT\u0010RJ\"\u0010U\u001a\u0004\u0018\u00010\u00072\u0006\u0010E\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0007H\u0082\u0010¢\u0006\u0004\bU\u0010SJ'\u0010Y\u001a\u00020\f2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\f0VH\u0081\bø\u0001\u0001¢\u0006\u0004\bY\u0010ZJ/\u0010Y\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00132\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\f0VH\u0081\bø\u0001\u0001¢\u0006\u0004\bY\u0010[J+\u0010_\u001a\u00020\u00132\n\u0010^\u001a\u00060\\j\u0002`]2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u0013H\u0002¢\u0006\u0004\b_\u0010`J0\u0010c\u001a\u00020\u00132\u0006\u0010b\u001a\u00020a2\u0006\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0013H\u0082\u0010¢\u0006\u0004\bc\u0010dJ'\u0010h\u001a\u00020\u00132\u0006\u00104\u001a\u00020e2\u0006\u0010f\u001a\u00020\u00132\u0006\u0010g\u001a\u00020\u0013H\u0000¢\u0006\u0004\bh\u0010iJ\r\u0010k\u001a\u00020j¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020jH\u0002¢\u0006\u0004\bm\u0010lJ\u000f\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\br\u0010sJ'\u0010u\u001a\u00020\f2\u0006\u0010t\u001a\u00020a2\u0006\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u0013H\u0007¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\u0013H\u0007¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0004H\u0007¢\u0006\u0004\by\u0010zJ\u000f\u0010|\u001a\u00020{H\u0007¢\u0006\u0004\b|\u0010}J\"\u0010\u007f\u001a\u00020~2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010B\u001a\u00020\u0013¢\u0006\u0005\b\u007f\u0010\u0080\u0001J-\u0010\u007f\u001a\u00020\u00132\n\u0010^\u001a\u00060\\j\u0002`]2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010B\u001a\u00020\u0013¢\u0006\u0004\b\u007f\u0010`J\u0019\u0010\u0082\u0001\u001a\u00020~2\u0007\u0010\u0081\u0001\u001a\u00020\u0013¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J%\u0010\u0082\u0001\u001a\u00020\f2\n\u0010^\u001a\u00060\\j\u0002`]2\u0007\u0010\u0081\u0001\u001a\u00020\u0013¢\u0006\u0006\b\u0082\u0001\u0010\u0084\u0001J-\u0010\u0085\u0001\u001a\u00020\u00132\n\u0010^\u001a\u00060\\j\u0002`]2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0085\u0001\u0010`J\u000f\u0010\u0086\u0001\u001a\u00020\f¢\u0006\u0005\b\u0086\u0001\u0010\u001cJ\u0019\u0010\u0087\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0000¢\u0006\u0005\b\u0087\u0001\u0010.J\u0013\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0005\b\u0088\u0001\u0010)J\u0013\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0005\b\u0089\u0001\u0010)J\u000f\u0010\u008a\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u008a\u0001\u0010xJ\u001a\u0010\u008b\u0001\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0019\u0010\u008d\u0001\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0013H\u0007¢\u0006\u0005\b\u008d\u0001\u0010'R(\u0010\u0091\u0001\u001a\u00020\u00072\u0007\u0010\u008e\u0001\u001a\u00020\u00078C@CX\u0082\u000e¢\u0006\u000e\u001a\u0005\b\u008f\u0001\u0010)\"\u0005\b\u0090\u0001\u0010\u000eR3\u0010\u0099\u0001\u001a\u00030\u0092\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u00018G@GX\u0087\u000e¢\u0006\u0017\u0012\u0005\b\u0098\u0001\u0010\u001c\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0013\u0010\u009b\u0001\u001a\u00020\u00188G¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u001aR.\u0010\u0003\u001a\u00020\u00072\u0007\u0010\u008e\u0001\u001a\u00020\u00078A@AX\u0080\u000e¢\u0006\u0015\u0012\u0005\b\u009e\u0001\u0010\u001c\u001a\u0005\b\u009c\u0001\u0010)\"\u0005\b\u009d\u0001\u0010\u000eR/\u0010£\u0001\u001a\u00020\u00132\u0007\u0010\u009f\u0001\u001a\u00020\u00138A@AX\u0080\u000e¢\u0006\u0015\u0012\u0005\b¢\u0001\u0010\u001c\u001a\u0005\b \u0001\u0010x\"\u0005\b¡\u0001\u0010'R4\u0010©\u0001\u001a\u0002032\u0007\u0010\u009f\u0001\u001a\u0002038A@AX\u0080\u000eø\u0001\u0002¢\u0006\u0017\u0012\u0005\b¨\u0001\u0010\u001c\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R/\u0010\u00ad\u0001\u001a\u00020\u00132\u0007\u0010\u009f\u0001\u001a\u00020\u00138A@AX\u0080\u000e¢\u0006\u0015\u0012\u0005\b¬\u0001\u0010\u001c\u001a\u0005\bª\u0001\u0010x\"\u0005\b«\u0001\u0010'R0\u0010²\u0001\u001a\u00020\u00132\u0007\u0010®\u0001\u001a\u00020\u00138Á\u0002@AX\u0080\u000e¢\u0006\u0015\u0012\u0005\b±\u0001\u0010\u001c\u001a\u0005\b¯\u0001\u0010x\"\u0005\b°\u0001\u0010'R\u001d\u0010³\u0001\u001a\u00020\u00188GX\u0087\u0004¢\u0006\u000e\u0012\u0005\b´\u0001\u0010\u001c\u001a\u0005\b³\u0001\u0010\u001aR\u001d\u0010µ\u0001\u001a\u00020\u00188GX\u0087\u0004¢\u0006\u000e\u0012\u0005\b¶\u0001\u0010\u001c\u001a\u0005\bµ\u0001\u0010\u001aR\u0019\u0010·\u0001\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\u000f\n\u0005\b\b\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R\u0012\u0010\u0005\u001a\u00020\u00048G¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010zR\u0018\u0010¾\u0001\u001a\u00030½\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R)\u0010Ä\u0001\u001a\u00020\u00042\u0007\u0010À\u0001\u001a\u00020\u00048C@CX\u0082\u000e¢\u0006\u000f\u001a\u0005\bÁ\u0001\u0010z\"\u0006\bÂ\u0001\u0010Ã\u0001\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u009920\u0001\n\u0002\b!"}, d2 = {"Lio/ktor/utils/io/core/AbstractInput;", "Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/core/IoBuffer;", TtmlNode.TAG_HEAD, "", "remaining", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/core/IoBuffer;JLio/ktor/utils/io/pool/ObjectPool;)V", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;JLio/ktor/utils/io/pool/ObjectPool;)V", "", "afterRead", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "chain", "append$ktor_io", "chunk", "appendView", "", "min", "", "atLeastMinCharactersRequire", "(I)Ljava/lang/Void;", "", "canRead", "()Z", "close", "()V", "closeSource", "n", "discard", "(I)I", "(J)J", "skipped", "discardAsMuchAsPossible", "(II)I", "(JJ)J", "discardExact", "(I)V", "doFill", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "doPrefetch", "(J)Z", "current", "ensureNext", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "empty", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "ensureNextHead", "fill", "Lio/ktor/utils/io/bits/Memory;", FirebaseAnalytics.Param.DESTINATION, "offset", "length", "fill-5Mw_xsg", "(Ljava/nio/ByteBuffer;II)I", "fixGapAfterRead", "fixGapAfterReadFallback", ContentDisposition.Parameters.Size, "overrun", "fixGapAfterReadFallbackUnreserved", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;II)V", "hasBytes", "(I)Z", "markNoMoreChunksAvailable", "max", "minShouldBeLess", "(II)Ljava/lang/Void;", "minSize", "minSizeIsTooBig", "notEnoughBytesAvailable", "destinationOffset", "peekTo-1dgeIsk", "(Ljava/nio/ByteBuffer;JJJJ)J", "peekTo", "buffer", "(Lio/ktor/utils/io/core/IoBuffer;)I", "prefetch$ktor_io", "copied", "prematureEndOfStreamChars", "prepareRead", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "(ILio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "prepareReadHead", "prepareReadLoop", "Lkotlin/Function1;", "Lio/ktor/utils/io/core/Buffer;", "block", "read", "(Lkotlin/jvm/functions/Function1;)V", "(ILkotlin/jvm/functions/Function1;)V", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "out", "readASCII", "(Ljava/lang/Appendable;II)I", "", "array", "readAsMuchAsPossible", "([BIII)I", "", "off", "len", "readAvailableCharacters$ktor_io", "([CII)I", "", "readByte", "()B", "readByteSlow", "", "readDouble", "()D", "", "readFloat", "()F", "dst", "readFully", "([BII)V", "readInt", "()I", "readLong", "()J", "", "readShort", "()S", "", "readText", "(II)Ljava/lang/String;", "exactCharacters", "readTextExact", "(I)Ljava/lang/String;", "(Ljava/lang/Appendable;I)V", "readUtf8", "release", "releaseHead$ktor_io", "steal$ktor_io", "stealAll$ktor_io", "tryPeek", "tryWriteAppend$ktor_io", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Z", "updateHeadRemaining", "newHead", "get_head", "set_head", "_head", "Lio/ktor/utils/io/core/ByteOrder;", "newOrder", "getByteOrder", "()Lio/ktor/utils/io/core/ByteOrder;", "setByteOrder", "(Lio/ktor/utils/io/core/ByteOrder;)V", "getByteOrder$annotations", "byteOrder", "getEndOfInput", "endOfInput", "getHead", "setHead", "getHead$annotations", "value", "getHeadEndExclusive", "setHeadEndExclusive", "getHeadEndExclusive$annotations", "headEndExclusive", "getHeadMemory-SK3TCg8", "()Ljava/nio/ByteBuffer;", "setHeadMemory-3GNKZMM", "(Ljava/nio/ByteBuffer;)V", "getHeadMemory-SK3TCg8$annotations", "headMemory", "getHeadPosition", "setHeadPosition", "getHeadPosition$annotations", "headPosition", "newRemaining", "getHeadRemaining", "setHeadRemaining", "getHeadRemaining$annotations", "headRemaining", "isEmpty", "isEmpty$annotations", "isNotEmpty", "isNotEmpty$annotations", "noMoreChunksAvailable", "Z", "Lio/ktor/utils/io/pool/ObjectPool;", "getPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "getRemaining", "Lio/ktor/utils/io/core/AbstractInputSharedState;", "state", "Lio/ktor/utils/io/core/AbstractInputSharedState;", "newValue", "getTailRemaining", "setTailRemaining", "(J)V", "tailRemaining", "Companion"}, k = 1, mv = {1, 4, 1})
public abstract class AbstractInput implements Input {
    private boolean noMoreChunksAvailable;
    private final ObjectPool<ChunkBuffer> pool;
    private final AbstractInputSharedState state;

    @Deprecated(level = DeprecationLevel.ERROR, message = "Not supported anymore. All operations are big endian by default.")
    public static /* synthetic */ void getByteOrder$annotations() {
    }

    public static /* synthetic */ void getHead$annotations() {
    }

    public static /* synthetic */ void getHeadEndExclusive$annotations() {
    }

    /* JADX INFO: renamed from: getHeadMemory-SK3TCg8$annotations, reason: not valid java name */
    public static /* synthetic */ void m1737getHeadMemorySK3TCg8$annotations() {
    }

    public static /* synthetic */ void getHeadPosition$annotations() {
    }

    public static /* synthetic */ void getHeadRemaining$annotations() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static /* synthetic */ void isEmpty$annotations() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static /* synthetic */ void isNotEmpty$annotations() {
    }

    protected abstract void closeSource();

    /* JADX INFO: renamed from: fill-5Mw_xsg, reason: not valid java name */
    protected abstract int mo1738fill5Mw_xsg(ByteBuffer destination, int offset, int length);

    public AbstractInput(ChunkBuffer chunkBuffer, long j, ObjectPool<ChunkBuffer> objectPool) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
        this.pool = objectPool;
        this.state = new AbstractInputSharedState(chunkBuffer, j);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(IoBuffer ioBuffer, int i) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return Input.DefaultImpls.readAvailable(this, ioBuffer, i);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return Input.DefaultImpls.readAvailable(this, byteBuffer, i);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "");
        return Input.DefaultImpls.readAvailable((Input) this, bArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(dArr, "");
        return Input.DefaultImpls.readAvailable(this, dArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(fArr, "");
        return Input.DefaultImpls.readAvailable((Input) this, fArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(iArr, "");
        return Input.DefaultImpls.readAvailable((Input) this, iArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(jArr, "");
        return Input.DefaultImpls.readAvailable((Input) this, jArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ int readAvailable(short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(sArr, "");
        return Input.DefaultImpls.readAvailable((Input) this, sArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void readFully(IoBuffer ioBuffer, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Input.DefaultImpls.readFully(this, ioBuffer, i);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void readFully(ByteBuffer byteBuffer, int i) throws EOFException {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Input.DefaultImpls.readFully(this, byteBuffer, i);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void readFully(double[] dArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(dArr, "");
        Input.DefaultImpls.readFully(this, dArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void readFully(float[] fArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(fArr, "");
        Input.DefaultImpls.readFully((Input) this, fArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void readFully(int[] iArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(iArr, "");
        Input.DefaultImpls.readFully((Input) this, iArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void readFully(long[] jArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(jArr, "");
        Input.DefaultImpls.readFully((Input) this, jArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void readFully(short[] sArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(sArr, "");
        Input.DefaultImpls.readFully((Input) this, sArr, i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractInput(ChunkBuffer chunkBuffer, long j, ObjectPool objectPool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        chunkBuffer = (i & 1) != 0 ? ChunkBuffer.INSTANCE.getEmpty() : chunkBuffer;
        this(chunkBuffer, (i & 2) != 0 ? BuffersKt.remainingAll(chunkBuffer) : j, (ObjectPool<ChunkBuffer>) ((i & 4) != 0 ? ChunkBuffer.INSTANCE.getPool() : objectPool));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractInput(IoBuffer ioBuffer, long j, ObjectPool objectPool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ioBuffer = (i & 1) != 0 ? IoBuffer.INSTANCE.getEmpty() : ioBuffer;
        this(ioBuffer, (i & 2) != 0 ? BuffersKt.remainingAll((ChunkBuffer) ioBuffer) : j, (ObjectPool<ChunkBuffer>) ((i & 4) != 0 ? ChunkBuffer.INSTANCE.getPool() : objectPool));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ AbstractInput(IoBuffer ioBuffer, long j, ObjectPool<ChunkBuffer> objectPool) {
        this((ChunkBuffer) ioBuffer, j, objectPool);
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
    }

    private final ChunkBuffer get_head() {
        return this.state.getHead();
    }

    private final void set_head(ChunkBuffer chunkBuffer) {
        this.state.setHead(chunkBuffer);
        this.state.m1743setHeadMemory3GNKZMM(chunkBuffer.getMemory());
        this.state.setHeadPosition(chunkBuffer.getReadPosition());
        this.state.setHeadEndExclusive(chunkBuffer.getWritePosition());
    }

    public final ChunkBuffer getHead() {
        ChunkBuffer chunkBuffer = get_head();
        chunkBuffer.discardUntilIndex$ktor_io(getHeadPosition());
        return chunkBuffer;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Binary compatibility.")
    public final void setHead(ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        set_head(chunkBuffer);
    }

    /* JADX INFO: renamed from: getHeadMemory-SK3TCg8, reason: not valid java name */
    public final ByteBuffer m1739getHeadMemorySK3TCg8() {
        return this.state.getHeadMemory();
    }

    /* JADX INFO: renamed from: setHeadMemory-3GNKZMM, reason: not valid java name */
    public final void m1741setHeadMemory3GNKZMM(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        this.state.m1743setHeadMemory3GNKZMM(byteBuffer);
    }

    public final int getHeadPosition() {
        return this.state.getHeadPosition();
    }

    public final void setHeadPosition(int i) {
        this.state.setHeadPosition(i);
    }

    public final int getHeadEndExclusive() {
        return this.state.getHeadEndExclusive();
    }

    public final void setHeadEndExclusive(int i) {
        this.state.setHeadEndExclusive(i);
    }

    public final int getHeadRemaining() {
        return getHeadEndExclusive() - getHeadPosition();
    }

    private final long getTailRemaining() {
        return this.state.getTailRemaining();
    }

    private final void setTailRemaining(final long j) {
        if (j >= 0) {
            this.state.setTailRemaining(j);
        } else {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.AbstractInput$tailRemaining$$inlined$require$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("tailRemaining shouldn't be negative: ");
                    sb.append(j);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
    }

    @Override // io.ktor.utils.io.core.Input
    public final ByteOrder getByteOrder() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // io.ktor.utils.io.core.Input
    public final void setByteOrder(ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (byteOrder != ByteOrder.BIG_ENDIAN) {
            throw new IllegalArgumentException("Only BIG_ENDIAN is supported.");
        }
    }

    @Override // io.ktor.utils.io.core.Input
    /* JADX INFO: renamed from: peekTo-1dgeIsk, reason: not valid java name */
    public final long mo1740peekTo1dgeIsk(ByteBuffer destination, long destinationOffset, long offset, long min, long max) {
        Intrinsics.checkNotNullParameter(destination, "");
        prefetch$ktor_io(min + offset);
        ChunkBuffer head = getHead();
        long jMin = Math.min(max, ((long) destination.limit()) - destinationOffset);
        long j = destinationOffset;
        ChunkBuffer next = head;
        long j2 = 0;
        long j3 = offset;
        while (j2 < min && j2 < jMin) {
            ChunkBuffer chunkBuffer = next;
            long writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
            if (writePosition > j3) {
                long jMin2 = Math.min(writePosition - j3, jMin - j2);
                Memory.m1595copyToiAfECsU(next.getMemory(), destination, ((long) next.getReadPosition()) + j3, jMin2, j);
                j2 += jMin2;
                j += jMin2;
                j3 = 0;
            } else {
                j3 -= writePosition;
            }
            next = next.getNext();
            if (next == null) {
                break;
            }
        }
        return j2;
    }

    private final boolean doPrefetch(long min) {
        ChunkBuffer chunkBufferFindTail = BuffersKt.findTail(get_head());
        long headEndExclusive = ((long) (getHeadEndExclusive() - getHeadPosition())) + getTailRemaining();
        do {
            ChunkBuffer chunkBufferFill = fill();
            if (chunkBufferFill == null) {
                this.noMoreChunksAvailable = true;
                return false;
            }
            ChunkBuffer chunkBuffer = chunkBufferFill;
            int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
            if (chunkBufferFindTail == ChunkBuffer.INSTANCE.getEmpty()) {
                set_head(chunkBufferFill);
                chunkBufferFindTail = chunkBufferFill;
            } else {
                chunkBufferFindTail.setNext(chunkBufferFill);
                setTailRemaining(getTailRemaining() + ((long) writePosition));
            }
            headEndExclusive += (long) writePosition;
        } while (headEndExclusive < min);
        return true;
    }

    public final boolean canRead() {
        return (getHeadPosition() == getHeadEndExclusive() && getTailRemaining() == 0) ? false : true;
    }

    public final /* synthetic */ boolean isNotEmpty() {
        return PacketKt.isNotEmpty(this);
    }

    public final void release() {
        ChunkBuffer head = getHead();
        ChunkBuffer empty = ChunkBuffer.INSTANCE.getEmpty();
        if (head != empty) {
            set_head(empty);
            setTailRemaining(0L);
            BuffersKt.releaseAll(head, this.pool);
        }
    }

    @Override // io.ktor.utils.io.core.Input, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        release();
        if (!this.noMoreChunksAvailable) {
            this.noMoreChunksAvailable = true;
        }
        closeSource();
    }

    public final ChunkBuffer stealAll$ktor_io() {
        ChunkBuffer head = getHead();
        ChunkBuffer empty = ChunkBuffer.INSTANCE.getEmpty();
        if (head == empty) {
            return null;
        }
        set_head(empty);
        setTailRemaining(0L);
        return head;
    }

    public final ChunkBuffer steal$ktor_io() {
        ChunkBuffer head = getHead();
        ChunkBuffer next = head.getNext();
        ChunkBuffer empty = ChunkBuffer.INSTANCE.getEmpty();
        if (head == empty) {
            return null;
        }
        if (next == null) {
            set_head(empty);
            setTailRemaining(0L);
        } else {
            set_head(next);
            ChunkBuffer chunkBuffer = next;
            setTailRemaining(getTailRemaining() - ((long) (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition())));
        }
        head.setNext(null);
        return head;
    }

    public final void append$ktor_io(ChunkBuffer chain) {
        Intrinsics.checkNotNullParameter(chain, "");
        if (chain == ChunkBuffer.INSTANCE.getEmpty()) {
            return;
        }
        long jRemainingAll = BuffersKt.remainingAll(chain);
        if (get_head() == ChunkBuffer.INSTANCE.getEmpty()) {
            set_head(chain);
            setTailRemaining(jRemainingAll - ((long) (getHeadEndExclusive() - getHeadPosition())));
        } else {
            BuffersKt.findTail(get_head()).setNext(chain);
            setTailRemaining(getTailRemaining() + jRemainingAll);
        }
    }

    public final boolean tryWriteAppend$ktor_io(ChunkBuffer chain) {
        Intrinsics.checkNotNullParameter(chain, "");
        ChunkBuffer chunkBufferFindTail = BuffersKt.findTail(getHead());
        ChunkBuffer chunkBuffer = chain;
        int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
        if (writePosition == 0) {
            return false;
        }
        ChunkBuffer chunkBuffer2 = chunkBufferFindTail;
        if (chunkBuffer2.getLimit() - chunkBuffer2.getWritePosition() < writePosition) {
            return false;
        }
        BufferAppendKt.writeBufferAppend(chunkBuffer2, chunkBuffer, writePosition);
        if (getHead() == chunkBufferFindTail) {
            setHeadEndExclusive(chunkBufferFindTail.getWritePosition());
            return true;
        }
        setTailRemaining(getTailRemaining() + ((long) writePosition));
        return true;
    }

    @Override // io.ktor.utils.io.core.Input
    public final byte readByte() {
        int headPosition = getHeadPosition();
        int i = headPosition + 1;
        if (i < getHeadEndExclusive()) {
            setHeadPosition(i);
            return m1739getHeadMemorySK3TCg8().get(headPosition);
        }
        return readByteSlow();
    }

    private final byte readByteSlow() throws EOFException {
        int headPosition = getHeadPosition();
        if (headPosition >= getHeadEndExclusive()) {
            ChunkBuffer chunkBufferPrepareRead = prepareRead(1);
            if (chunkBufferPrepareRead == null) {
                StringsKt.prematureEndOfStream(1);
                throw new KotlinNothingValueException();
            }
            byte b = chunkBufferPrepareRead.readByte();
            UnsafeKt.completeReadHead(this, chunkBufferPrepareRead);
            return b;
        }
        byte b2 = m1739getHeadMemorySK3TCg8().get(headPosition);
        setHeadPosition(headPosition);
        ChunkBuffer chunkBuffer = get_head();
        chunkBuffer.discardUntilIndex$ktor_io(headPosition);
        ensureNext(chunkBuffer);
        return b2;
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ short readShort() {
        return InputPrimitivesKt.readShort(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ float readFloat() {
        return InputPrimitivesKt.readFloat(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ double readDouble() {
        return InputPrimitivesKt.readDouble(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ int readInt() {
        return InputPrimitivesKt.readInt(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ long readLong() {
        return InputPrimitivesKt.readLong(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void readFully(byte[] dst, int offset, int length) throws EOFException {
        Intrinsics.checkNotNullParameter(dst, "");
        int available = InputArraysKt.readAvailable((Input) this, dst, offset, length);
        if (available == length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Not enough data in packet to fill buffer: ");
        sb.append(length - available);
        sb.append(" more bytes required");
        throw new EOFException(sb.toString());
    }

    public final int discard(final int n) {
        if (n >= 0) {
            return discardAsMuchAsPossible(n, 0);
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.AbstractInput$discard$$inlined$require$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("Negative discard is not allowed: ");
                sb.append(n);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public final void discardExact(int n) throws EOFException {
        if (discard(n) == n) {
            return;
        }
        StringBuilder sb = new StringBuilder("Unable to discard ");
        sb.append(n);
        sb.append(" bytes due to end of packet");
        throw new EOFException(sb.toString());
    }

    @Override // io.ktor.utils.io.core.Input
    public final int tryPeek() {
        ChunkBuffer chunkBufferPrepareReadLoop;
        ChunkBuffer head = getHead();
        if (getHeadEndExclusive() - getHeadPosition() > 0) {
            return head.tryPeekByte();
        }
        if ((getTailRemaining() == 0 && this.noMoreChunksAvailable) || (chunkBufferPrepareReadLoop = prepareReadLoop(1, head)) == null) {
            return -1;
        }
        return chunkBufferPrepareReadLoop.tryPeekByte();
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ int peekTo(IoBuffer buffer) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        ChunkBuffer chunkBufferPrepareReadHead = prepareReadHead(1);
        if (chunkBufferPrepareReadHead == null) {
            return -1;
        }
        IoBuffer ioBuffer = buffer;
        ChunkBuffer chunkBuffer = chunkBufferPrepareReadHead;
        int iMin = Math.min(ioBuffer.getLimit() - ioBuffer.getWritePosition(), chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
        BufferPrimitivesKt.writeFully(ioBuffer, chunkBuffer, iMin);
        return iMin;
    }

    @Override // io.ktor.utils.io.core.Input
    public final long discard(long n) {
        if (n <= 0) {
            return 0L;
        }
        return discardAsMuchAsPossible(n, 0L);
    }

    public final int readAvailableCharacters$ktor_io(final char[] destination, final int off, int len) {
        Intrinsics.checkNotNullParameter(destination, "");
        if (isEmpty()) {
            return -1;
        }
        return readText(new Appendable(destination, off) { // from class: io.ktor.utils.io.core.AbstractInput$readAvailableCharacters$out$1
            final /* synthetic */ char[] $destination;
            final /* synthetic */ int $off;
            private int idx;

            {
                this.$off = off;
                this.idx = off;
            }

            @Override // java.lang.Appendable
            public final Appendable append(char c) {
                char[] cArr = this.$destination;
                int i = this.idx;
                this.idx = i + 1;
                cArr[i] = c;
                return this;
            }

            @Override // java.lang.Appendable
            public final Appendable append(CharSequence csq) {
                if (csq instanceof String) {
                    StringsJVMKt.getCharsInternal((String) csq, this.$destination, this.idx);
                    this.idx += csq.length();
                } else if (csq != null) {
                    int length = csq.length();
                    for (int i = 0; i < length; i++) {
                        char[] cArr = this.$destination;
                        int i2 = this.idx;
                        this.idx = i2 + 1;
                        cArr[i2] = csq.charAt(i);
                    }
                }
                return this;
            }

            @Override // java.lang.Appendable
            public final Appendable append(CharSequence csq, int start, int end) {
                throw new UnsupportedOperationException();
            }
        }, 0, len);
    }

    public static /* synthetic */ int readText$default(AbstractInput abstractInput, Appendable appendable, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readText");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return abstractInput.readText(appendable, i, i2);
    }

    public final int readText(Appendable out, int min, int max) throws IOException {
        Intrinsics.checkNotNullParameter(out, "");
        if (max >= getRemaining()) {
            String textExactBytes$default = StringsKt.readTextExactBytes$default(this, (int) getRemaining(), (Charset) null, 2, (Object) null);
            out.append(textExactBytes$default);
            return textExactBytes$default.length();
        }
        return readASCII(out, min, max);
    }

    public final void readTextExact(Appendable out, int exactCharacters) throws IOException {
        Intrinsics.checkNotNullParameter(out, "");
        readText(out, exactCharacters, exactCharacters);
    }

    public static /* synthetic */ String readText$default(AbstractInput abstractInput, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readText");
        }
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return abstractInput.readText(i, i2);
    }

    public final String readText(int min, int max) throws Throwable {
        if (min == 0 && (max == 0 || isEmpty())) {
            return "";
        }
        long remaining = getRemaining();
        if (remaining > 0 && max >= remaining) {
            return StringsKt.readTextExactBytes$default(this, (int) remaining, (Charset) null, 2, (Object) null);
        }
        StringBuilder sb = new StringBuilder(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(min, 16), max));
        readASCII(sb, min, max);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public final String readTextExact(int exactCharacters) {
        return readText(exactCharacters, exactCharacters);
    }

    private final int readASCII(Appendable out, int min, int max) throws Throwable {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (max == 0 && min == 0) {
            return 0;
        }
        if (isEmpty()) {
            if (min == 0) {
                return 0;
            }
            atLeastMinCharactersRequire(min);
            throw new KotlinNothingValueException();
        }
        if (max < min) {
            minShouldBeLess(min, max);
            throw new KotlinNothingValueException();
        }
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead((Input) this, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            i = 0;
            boolean z6 = false;
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    ByteBuffer memory = chunkBuffer.getMemory();
                    int readPosition = chunkBuffer.getReadPosition();
                    int writePosition = chunkBuffer.getWritePosition();
                    for (int i2 = readPosition; i2 < writePosition; i2++) {
                        byte b = memory.get(i2);
                        if ((b & 128) != 128) {
                            char c = (char) (b & 255);
                            if (i == max) {
                                z5 = false;
                            } else {
                                out.append(c);
                                i++;
                                z5 = true;
                            }
                            if (z5) {
                            }
                        }
                        chunkBuffer.discardExact(i2 - readPosition);
                        z3 = false;
                        break;
                    }
                    chunkBuffer.discardExact(writePosition - readPosition);
                    z3 = true;
                    if (z3) {
                        z4 = true;
                    } else {
                        if (i != max) {
                            z6 = true;
                        }
                        z4 = false;
                    }
                    if (z4) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(this, chunkBufferM1863prepareReadFirstHead);
                            if (chunkBufferM1863prepareReadFirstHead == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z2 = false;
                            if (z2) {
                                UnsafeKt.completeReadHead(this, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(this, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = true;
                }
            }
            z = z6;
        } else {
            z = false;
            i = 0;
        }
        if (z) {
            return i + readUtf8(out, min - i, max - i);
        }
        if (i >= min) {
            return i;
        }
        prematureEndOfStreamChars(min, i);
        throw new KotlinNothingValueException();
    }

    private final Void atLeastMinCharactersRequire(int min) throws EOFException {
        StringBuilder sb = new StringBuilder("at least ");
        sb.append(min);
        sb.append(" characters required but no bytes available");
        throw new EOFException(sb.toString());
    }

    private final Void minShouldBeLess(int min, int max) {
        StringBuilder sb = new StringBuilder("min should be less or equal to max but min = ");
        sb.append(min);
        sb.append(", max = ");
        sb.append(max);
        throw new IllegalArgumentException(sb.toString());
    }

    private final Void prematureEndOfStreamChars(int min, int copied) throws MalformedUTF8InputException {
        StringBuilder sb = new StringBuilder("Premature end of stream: expected at least ");
        sb.append(min);
        sb.append(" chars but had only ");
        sb.append(copied);
        throw new MalformedUTF8InputException(sb.toString());
    }

    private final long discardAsMuchAsPossible(long n, long skipped) {
        ChunkBuffer chunkBufferPrepareRead;
        while (n != 0 && (chunkBufferPrepareRead = prepareRead(1)) != null) {
            ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
            int iMin = (int) Math.min(chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition(), n);
            chunkBufferPrepareRead.discardExact(iMin);
            setHeadPosition(getHeadPosition() + iMin);
            afterRead(chunkBufferPrepareRead);
            long j = iMin;
            n -= j;
            skipped += j;
        }
        return skipped;
    }

    private final int discardAsMuchAsPossible(int n, int skipped) {
        while (n != 0) {
            ChunkBuffer chunkBufferPrepareRead = prepareRead(1);
            if (chunkBufferPrepareRead == null) {
                return skipped;
            }
            ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
            int iMin = Math.min(chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition(), n);
            chunkBufferPrepareRead.discardExact(iMin);
            setHeadPosition(getHeadPosition() + iMin);
            afterRead(chunkBufferPrepareRead);
            n -= iMin;
            skipped += iMin;
        }
        return skipped;
    }

    private final int readAsMuchAsPossible(byte[] array, int offset, int length, int copied) {
        while (length != 0) {
            ChunkBuffer chunkBufferPrepareRead = prepareRead(1);
            if (chunkBufferPrepareRead == null) {
                return copied;
            }
            ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
            int iMin = Math.min(length, chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
            BufferPrimitivesKt.readFully((Buffer) chunkBuffer, array, offset, iMin);
            setHeadPosition(chunkBufferPrepareRead.getReadPosition());
            if (iMin == length && chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition() != 0) {
                return copied + iMin;
            }
            afterRead(chunkBufferPrepareRead);
            offset += iMin;
            length -= iMin;
            copied += iMin;
        }
        return copied;
    }

    private final Void notEnoughBytesAvailable(int n) throws EOFException {
        StringBuilder sb = new StringBuilder("Not enough data in packet (");
        sb.append(getRemaining());
        sb.append(") to read ");
        sb.append(n);
        sb.append(" byte(s)");
        throw new EOFException(sb.toString());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Not supported anymore.")
    /* JADX INFO: renamed from: updateHeadRemaining, reason: merged with bridge method [inline-methods] */
    public final void setHeadRemaining(int remaining) {
        int headEndExclusive = getHeadEndExclusive() - remaining;
        if (headEndExclusive < 0) {
            throw new IllegalArgumentException("Unable to update position to negative. newRemaining is too big.");
        }
        setHeadPosition(headEndExclusive);
    }

    @DangerousInternalIoApi
    public final ChunkBuffer prepareReadHead(int minSize) {
        return prepareReadLoop(minSize, getHead());
    }

    @DangerousInternalIoApi
    public final ChunkBuffer ensureNextHead(ChunkBuffer current) {
        Intrinsics.checkNotNullParameter(current, "");
        return ensureNext(current);
    }

    public final ChunkBuffer ensureNext(ChunkBuffer current) {
        Intrinsics.checkNotNullParameter(current, "");
        return ensureNext(current, ChunkBuffer.INSTANCE.getEmpty());
    }

    @DangerousInternalIoApi
    public final void fixGapAfterRead(ChunkBuffer current) {
        Intrinsics.checkNotNullParameter(current, "");
        ChunkBuffer next = current.getNext();
        if (next == null) {
            fixGapAfterReadFallback(current);
            return;
        }
        ChunkBuffer chunkBuffer = current;
        int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
        int iMin = Math.min(writePosition, 8 - (chunkBuffer.getCapacity() - chunkBuffer.getLimit()));
        if (next.getStartGap() < iMin) {
            fixGapAfterReadFallback(current);
            return;
        }
        ChunkBuffer chunkBuffer2 = next;
        BufferKt.restoreStartGap(chunkBuffer2, iMin);
        if (writePosition > iMin) {
            current.releaseEndGap$ktor_io();
            setHeadEndExclusive(current.getWritePosition());
            setTailRemaining(getTailRemaining() + ((long) iMin));
        } else {
            set_head(next);
            setTailRemaining(getTailRemaining() - ((long) ((chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()) - iMin)));
            current.cleanNext();
            current.release(this.pool);
        }
    }

    private final void fixGapAfterReadFallback(ChunkBuffer current) {
        if (this.noMoreChunksAvailable && current.getNext() == null) {
            setHeadPosition(current.getReadPosition());
            setHeadEndExclusive(current.getWritePosition());
            setTailRemaining(0L);
            return;
        }
        ChunkBuffer chunkBuffer = current;
        int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
        int iMin = Math.min(writePosition, 8 - (chunkBuffer.getCapacity() - chunkBuffer.getLimit()));
        if (writePosition > iMin) {
            fixGapAfterReadFallbackUnreserved(current, writePosition, iMin);
        } else {
            ChunkBuffer chunkBufferBorrow = this.pool.borrow();
            chunkBufferBorrow.reserveEndGap(8);
            chunkBufferBorrow.setNext(current.cleanNext());
            BufferAppendKt.writeBufferAppend(chunkBufferBorrow, chunkBuffer, writePosition);
            set_head(chunkBufferBorrow);
        }
        current.release(this.pool);
    }

    private final void fixGapAfterReadFallbackUnreserved(ChunkBuffer current, int size, int overrun) {
        ChunkBuffer chunkBufferBorrow = this.pool.borrow();
        ChunkBuffer chunkBufferBorrow2 = this.pool.borrow();
        chunkBufferBorrow.reserveEndGap(8);
        chunkBufferBorrow2.reserveEndGap(8);
        chunkBufferBorrow.setNext(chunkBufferBorrow2);
        chunkBufferBorrow2.setNext(current.cleanNext());
        ChunkBuffer chunkBuffer = current;
        BufferAppendKt.writeBufferAppend(chunkBufferBorrow, chunkBuffer, size - overrun);
        BufferAppendKt.writeBufferAppend(chunkBufferBorrow2, chunkBuffer, overrun);
        set_head(chunkBufferBorrow);
        setTailRemaining(BuffersKt.remainingAll(chunkBufferBorrow2));
    }

    private final ChunkBuffer ensureNext(ChunkBuffer current, ChunkBuffer empty) {
        while (current != empty) {
            ChunkBuffer chunkBufferCleanNext = current.cleanNext();
            current.release(this.pool);
            if (chunkBufferCleanNext == null) {
                set_head(empty);
                setTailRemaining(0L);
                current = empty;
            } else {
                ChunkBuffer chunkBuffer = chunkBufferCleanNext;
                if (chunkBuffer.getWritePosition() > chunkBuffer.getReadPosition()) {
                    set_head(chunkBufferCleanNext);
                    setTailRemaining(getTailRemaining() - ((long) (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition())));
                    return chunkBufferCleanNext;
                }
                current = chunkBufferCleanNext;
            }
        }
        return doFill();
    }

    protected ChunkBuffer fill() {
        ChunkBuffer chunkBufferBorrow = this.pool.borrow();
        try {
            chunkBufferBorrow.reserveEndGap(8);
            ChunkBuffer chunkBuffer = chunkBufferBorrow;
            int iMo1738fill5Mw_xsg = mo1738fill5Mw_xsg(chunkBufferBorrow.getMemory(), chunkBufferBorrow.getWritePosition(), chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
            if (iMo1738fill5Mw_xsg == 0) {
                this.noMoreChunksAvailable = true;
                ChunkBuffer chunkBuffer2 = chunkBufferBorrow;
                if (chunkBuffer2.getWritePosition() <= chunkBuffer2.getReadPosition()) {
                    chunkBufferBorrow.release(this.pool);
                    return null;
                }
            }
            chunkBufferBorrow.commitWritten(iMo1738fill5Mw_xsg);
            return chunkBufferBorrow;
        } catch (Throwable th) {
            chunkBufferBorrow.release(this.pool);
            throw th;
        }
    }

    private final ChunkBuffer doFill() {
        if (this.noMoreChunksAvailable) {
            return null;
        }
        ChunkBuffer chunkBufferFill = fill();
        if (chunkBufferFill == null) {
            this.noMoreChunksAvailable = true;
            return null;
        }
        appendView(chunkBufferFill);
        return chunkBufferFill;
    }

    private final void appendView(ChunkBuffer chunk) {
        ChunkBuffer chunkBufferFindTail = BuffersKt.findTail(get_head());
        if (chunkBufferFindTail == ChunkBuffer.INSTANCE.getEmpty()) {
            set_head(chunk);
            if (getTailRemaining() == 0) {
                ChunkBuffer next = chunk.getNext();
                setTailRemaining(next != null ? BuffersKt.remainingAll(next) : 0L);
                return;
            } else {
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.AbstractInput$appendView$$inlined$require$1
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        throw new IllegalStateException("It should be no tail remaining bytes if current tail is EmptyBuffer");
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
        }
        chunkBufferFindTail.setNext(chunk);
        setTailRemaining(getTailRemaining() + BuffersKt.remainingAll(chunk));
    }

    public final ChunkBuffer prepareRead(int minSize) {
        ChunkBuffer head = getHead();
        return getHeadEndExclusive() - getHeadPosition() >= minSize ? head : prepareReadLoop(minSize, head);
    }

    public final ChunkBuffer prepareRead(int minSize, ChunkBuffer head) {
        Intrinsics.checkNotNullParameter(head, "");
        return getHeadEndExclusive() - getHeadPosition() >= minSize ? head : prepareReadLoop(minSize, head);
    }

    private final Void minSizeIsTooBig(int minSize) {
        StringBuilder sb = new StringBuilder("minSize of ");
        sb.append(minSize);
        sb.append(" is too big (should be less than 8)");
        throw new IllegalStateException(sb.toString());
    }

    private final void afterRead(ChunkBuffer head) {
        ChunkBuffer chunkBuffer = head;
        if (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition() == 0) {
            releaseHead$ktor_io(head);
        }
    }

    public final ChunkBuffer releaseHead$ktor_io(ChunkBuffer head) {
        Intrinsics.checkNotNullParameter(head, "");
        ChunkBuffer chunkBufferCleanNext = head.cleanNext();
        if (chunkBufferCleanNext == null) {
            chunkBufferCleanNext = ChunkBuffer.INSTANCE.getEmpty();
        }
        set_head(chunkBufferCleanNext);
        ChunkBuffer chunkBuffer = chunkBufferCleanNext;
        setTailRemaining(getTailRemaining() - ((long) (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition())));
        head.release(this.pool);
        return chunkBufferCleanNext;
    }

    public final boolean prefetch$ktor_io(long min) {
        if (min <= 0) {
            return true;
        }
        long headEndExclusive = getHeadEndExclusive() - getHeadPosition();
        if (headEndExclusive >= min || headEndExclusive + getTailRemaining() >= min) {
            return true;
        }
        return doPrefetch(min);
    }

    public final long getRemaining() {
        return ((long) (getHeadEndExclusive() - getHeadPosition())) + getTailRemaining();
    }

    public final boolean hasBytes(int n) {
        return ((long) (getHeadEndExclusive() - getHeadPosition())) + getTailRemaining() >= ((long) n);
    }

    @Override // io.ktor.utils.io.core.Input
    /* JADX INFO: renamed from: getEndOfInput, reason: merged with bridge method [inline-methods] */
    public final boolean isEmpty() {
        return getHeadEndExclusive() - getHeadPosition() == 0 && getTailRemaining() == 0 && (this.noMoreChunksAvailable || doFill() == null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void read(Function1<? super Buffer, Unit> block) throws EOFException {
        Intrinsics.checkNotNullParameter(block, "");
        ChunkBuffer chunkBufferPrepareRead = prepareRead(1);
        if (chunkBufferPrepareRead == null) {
            StringsKt.prematureEndOfStream(1);
            throw new KotlinNothingValueException();
        }
        int readPosition = chunkBufferPrepareRead.getReadPosition();
        try {
            block.invoke(chunkBufferPrepareRead);
            InlineMarker.finallyStart(1);
            int readPosition2 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition2 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition2 == chunkBufferPrepareRead.getWritePosition()) {
                ensureNext(chunkBufferPrepareRead);
            } else {
                setHeadPosition(readPosition2);
            }
            InlineMarker.finallyEnd(1);
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            int readPosition3 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition3 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                ensureNext(chunkBufferPrepareRead);
            } else {
                setHeadPosition(readPosition3);
            }
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void read(int n, Function1<? super Buffer, Unit> block) throws EOFException {
        Intrinsics.checkNotNullParameter(block, "");
        ChunkBuffer chunkBufferPrepareRead = prepareRead(n);
        if (chunkBufferPrepareRead == null) {
            StringsKt.prematureEndOfStream(n);
            throw new KotlinNothingValueException();
        }
        int readPosition = chunkBufferPrepareRead.getReadPosition();
        try {
            block.invoke(chunkBufferPrepareRead);
            InlineMarker.finallyStart(1);
            int readPosition2 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition2 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition2 == chunkBufferPrepareRead.getWritePosition()) {
                ensureNext(chunkBufferPrepareRead);
            } else {
                setHeadPosition(readPosition2);
            }
            InlineMarker.finallyEnd(1);
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            int readPosition3 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition3 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                ensureNext(chunkBufferPrepareRead);
            } else {
                setHeadPosition(readPosition3);
            }
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }

    private final int readUtf8(Appendable out, int min, int max) throws Throwable {
        int i;
        ChunkBuffer chunkBuffer;
        ByteBuffer memory;
        int readPosition;
        int writePosition;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ChunkBuffer chunkBufferPrepareReadNextHead;
        int i7 = 1;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead((Input) this, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            int i8 = 1;
            int i9 = 0;
            while (true) {
                try {
                    ChunkBuffer chunkBuffer2 = chunkBufferM1863prepareReadFirstHead;
                    int writePosition2 = chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition();
                    if (writePosition2 >= i8) {
                        try {
                            chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                            memory = chunkBuffer.getMemory();
                            readPosition = chunkBuffer.getReadPosition();
                            writePosition = chunkBuffer.getWritePosition();
                            i2 = readPosition;
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                        } catch (Throwable th) {
                            th = th;
                        }
                        while (i2 < writePosition) {
                            byte b = memory.get(i2);
                            int i10 = b & 255;
                            ByteBuffer byteBuffer = memory;
                            i6 = -1;
                            if ((b & 128) == 0) {
                                if (i3 != 0) {
                                    UTF8Kt.malformedByteCount(i3);
                                    throw new KotlinNothingValueException();
                                }
                                char c = (char) i10;
                                if (i9 == max) {
                                    z4 = false;
                                } else {
                                    out.append(c);
                                    i9++;
                                    z4 = true;
                                }
                                if (!z4) {
                                    try {
                                        chunkBuffer.discardExact(i2 - readPosition);
                                        i7 = 1;
                                        break;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i7 = 1;
                                        ChunkBuffer chunkBuffer3 = chunkBufferM1863prepareReadFirstHead;
                                        chunkBuffer3.getWritePosition();
                                        chunkBuffer3.getReadPosition();
                                        throw th;
                                    }
                                }
                                i7 = 1;
                                i2++;
                                memory = byteBuffer;
                                th = th2;
                                i7 = 1;
                                ChunkBuffer chunkBuffer32 = chunkBufferM1863prepareReadFirstHead;
                                chunkBuffer32.getWritePosition();
                                chunkBuffer32.getReadPosition();
                                throw th;
                            }
                            if (i3 == 0) {
                                int i11 = 128;
                                i4 = i10;
                                for (int i12 = 1; i12 <= 6 && (i4 & i11) != 0; i12++) {
                                    i4 &= ~i11;
                                    i11 >>= 1;
                                    i3++;
                                }
                                if (i3 > writePosition - i2) {
                                    chunkBuffer.discardExact(i2 - readPosition);
                                    i6 = i3;
                                    i7 = 1;
                                    break;
                                }
                                i5 = i3;
                                i3--;
                                i7 = 1;
                                i2++;
                                memory = byteBuffer;
                            } else {
                                i4 = (i4 << 6) | (b & 127);
                                i3--;
                                if (i3 == 0) {
                                    if (!UTF8Kt.isBmpCodePoint(i4)) {
                                        if (!UTF8Kt.isValidCodePoint(i4)) {
                                            i7 = 1;
                                            UTF8Kt.malformedCodePoint(i4);
                                            throw new KotlinNothingValueException();
                                        }
                                        char cHighSurrogate = (char) UTF8Kt.highSurrogate(i4);
                                        if (i9 == max) {
                                            z = false;
                                        } else {
                                            out.append(cHighSurrogate);
                                            i9++;
                                            z = true;
                                        }
                                        if (z) {
                                            char cLowSurrogate = (char) UTF8Kt.lowSurrogate(i4);
                                            if (i9 == max) {
                                                z2 = false;
                                            } else {
                                                out.append(cLowSurrogate);
                                                i9++;
                                                z2 = true;
                                            }
                                            if (!z2) {
                                            }
                                        }
                                        i7 = 1;
                                        chunkBuffer.discardExact(((i2 - readPosition) - i5) + 1);
                                        break;
                                        ChunkBuffer chunkBuffer322 = chunkBufferM1863prepareReadFirstHead;
                                        chunkBuffer322.getWritePosition();
                                        chunkBuffer322.getReadPosition();
                                        throw th;
                                    }
                                    char c2 = (char) i4;
                                    if (i9 == max) {
                                        z3 = false;
                                    } else {
                                        out.append(c2);
                                        i9++;
                                        z3 = true;
                                    }
                                    if (!z3) {
                                        chunkBuffer.discardExact(((i2 - readPosition) - i5) + 1);
                                        i7 = 1;
                                        break;
                                    }
                                    i7 = 1;
                                    i4 = 0;
                                } else {
                                    i7 = 1;
                                }
                                i2++;
                                memory = byteBuffer;
                            }
                        }
                        chunkBuffer.discardExact(writePosition - readPosition);
                        i6 = 0;
                        i8 = i6 == 0 ? i7 : i6 > 0 ? i6 : 0;
                        ChunkBuffer chunkBuffer4 = chunkBufferM1863prepareReadFirstHead;
                        writePosition2 = chunkBuffer4.getWritePosition() - chunkBuffer4.getReadPosition();
                    }
                    if (writePosition2 == 0) {
                        try {
                            chunkBufferPrepareReadNextHead = UnsafeKt.prepareReadNextHead(this, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th3) {
                            th = th3;
                            i7 = 0;
                            if (i7 != 0) {
                                UnsafeKt.completeReadHead(this, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else if (writePosition2 >= i8) {
                        ChunkBuffer chunkBuffer5 = chunkBufferM1863prepareReadFirstHead;
                        if (chunkBuffer5.getCapacity() - chunkBuffer5.getLimit() < 8) {
                            UnsafeKt.completeReadHead(this, chunkBufferM1863prepareReadFirstHead);
                            chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead((Input) this, i8);
                        } else {
                            chunkBufferPrepareReadNextHead = chunkBufferM1863prepareReadFirstHead;
                        }
                    } else {
                        UnsafeKt.completeReadHead(this, chunkBufferM1863prepareReadFirstHead);
                        chunkBufferPrepareReadNextHead = UnsafeKt.m1863prepareReadFirstHead((Input) this, i8);
                    }
                    if (chunkBufferPrepareReadNextHead == null) {
                        i7 = 0;
                        break;
                    }
                    chunkBufferM1863prepareReadFirstHead = chunkBufferPrepareReadNextHead;
                    if (i8 <= 0) {
                        break;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            if (i7 != 0) {
                UnsafeKt.completeReadHead(this, chunkBufferM1863prepareReadFirstHead);
            }
            i = i9;
        } else {
            i = 0;
        }
        if (i >= min) {
            return i;
        }
        prematureEndOfStreamChars(min, i);
        throw new KotlinNothingValueException();
    }

    private final ChunkBuffer prepareReadLoop(int minSize, ChunkBuffer head) {
        while (true) {
            int headEndExclusive = getHeadEndExclusive() - getHeadPosition();
            if (headEndExclusive >= minSize) {
                return head;
            }
            ChunkBuffer next = head.getNext();
            if (next == null) {
                next = doFill();
            }
            if (next == null) {
                return null;
            }
            if (headEndExclusive == 0) {
                if (head != ChunkBuffer.INSTANCE.getEmpty()) {
                    releaseHead$ktor_io(head);
                }
                head = next;
            } else {
                ChunkBuffer chunkBuffer = head;
                ChunkBuffer chunkBuffer2 = next;
                int iWriteBufferAppend = BufferAppendKt.writeBufferAppend(chunkBuffer, chunkBuffer2, minSize - headEndExclusive);
                setHeadEndExclusive(head.getWritePosition());
                setTailRemaining(getTailRemaining() - ((long) iWriteBufferAppend));
                if (chunkBuffer2.getWritePosition() <= chunkBuffer2.getReadPosition()) {
                    head.setNext(null);
                    head.setNext(next.cleanNext());
                    next.release(this.pool);
                } else {
                    next.reserveStartGap(iWriteBufferAppend);
                }
                if (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition() >= minSize) {
                    return head;
                }
                if (minSize > 8) {
                    minSizeIsTooBig(minSize);
                    throw new KotlinNothingValueException();
                }
            }
        }
    }

    protected final void markNoMoreChunksAvailable() {
        if (this.noMoreChunksAvailable) {
            return;
        }
        this.noMoreChunksAvailable = true;
    }

    public final ObjectPool<ChunkBuffer> getPool() {
        return this.pool;
    }

    public AbstractInput() {
        this((ChunkBuffer) null, 0L, (ObjectPool) null, 7, (DefaultConstructorMarker) null);
    }
}
