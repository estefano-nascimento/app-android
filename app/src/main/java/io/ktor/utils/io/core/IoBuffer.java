package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.blur.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.ByteOrder;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.ChunkBufferKt;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import io.ktor.utils.io.internal.jvm.ErrorsKt;
import io.ktor.utils.io.pool.DefaultPool;
import io.ktor.utils.io.pool.NoPoolImpl;
import io.ktor.utils.io.pool.ObjectPool;
import io.ktor.utils.io.utils.AtomicKt;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use Buffer instead.", replaceWith = @ReplaceWith(expression = "Buffer", imports = {"io.ktor.utils.io.core.Buffer"}))
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0017\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 ¡\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¡\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001c\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0080\b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0013\u0010\u001aJ\u001d\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u0013\u0010\u001cJ-\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0013\u0010\u001dJ'\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001e\u0010 J\u000f\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010&\u001a\u00020\u0000H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u000eJ\u0011\u0010/\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b/\u0010'J\u000f\u00100\u001a\u00020!H\u0007¢\u0006\u0004\b0\u0010#J\u000f\u00101\u001a\u00020\u0000H\u0007¢\u0006\u0004\b1\u0010'J8\u00109\u001a\u00020(2\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020(ø\u0001\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u0000H\u0007¢\u0006\u0004\b9\u0010;J\u0017\u0010<\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0017H\u0007¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\f2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u0017H\u0007¢\u0006\u0004\b@\u0010AJ'\u0010@\u001a\u00020\f2\u0006\u0010>\u001a\u00020B2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b@\u0010DJ\u001f\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010FJ\u001f\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010GJ'\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020B2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010HJ'\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020I2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010JJ'\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020K2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010LJ'\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020M2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010NJ'\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020O2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010PJ'\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020Q2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010RJ'\u0010U\u001a\u00020\u00172\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0SH\u0086\bø\u0001\u0001¢\u0006\u0004\bU\u0010VJ\u000f\u0010X\u001a\u00020WH\u0007¢\u0006\u0004\bX\u0010YJ\u000f\u0010[\u001a\u00020ZH\u0007¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010^J\u001f\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010AJ'\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020B2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010DJ'\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020I2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010_J'\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020K2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010`J'\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020M2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010aJ'\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020O2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010bJ'\u0010]\u001a\u00020\f2\u0006\u0010>\u001a\u00020Q2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b]\u0010cJ\u000f\u0010d\u001a\u00020\u0017H\u0007¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020(H\u0007¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u00020hH\u0007¢\u0006\u0004\bi\u0010jJ5\u0010o\u001a\u00020\u00172\u0006\u0010l\u001a\u00020k2\n\u0010m\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010n\u001a\u00020!2\b\b\u0002\u00106\u001a\u00020\u0017H\u0007¢\u0006\u0004\bo\u0010pJ\u001b\u0010s\u001a\u00020\f2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00000q¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\f2\u0006\u0010u\u001a\u00020\u0004H\u0007¢\u0006\u0004\bv\u0010\u0007J\u0019\u0010x\u001a\u00020\f2\b\u0010w\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\bx\u0010yJ\u000f\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020\u0017¢\u0006\u0004\b}\u0010eJ\u0017\u0010\u007f\u001a\u00020\f2\u0006\u0010~\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u007f\u0010\u0007J'\u0010\u007f\u001a\u00020\f2\u0006\u0010~\u001a\u00020B2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u007f\u0010DJ!\u0010\u0080\u0001\u001a\u00020\u00172\u0006\u0010~\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0080\u0001\u0010FJ2\u0010\u0081\u0001\u001a\u00020\u00172\u0006\u0010?\u001a\u00020\u00172\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0SH\u0086\bø\u0001\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001a\u0010\u0083\u0001\u001a\u00020\f2\u0006\u0010+\u001a\u00020WH\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\f2\u0006\u0010+\u001a\u00020ZH\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J!\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0087\u0001\u0010^J\u001a\u0010\u0087\u0001\u001a\u00020\f2\u0007\u0010\u0088\u0001\u001a\u00020\u0004H\u0017¢\u0006\u0005\b\u0087\u0001\u0010\u0007J)\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020B2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0087\u0001\u0010DJ)\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020I2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0087\u0001\u0010_J)\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020K2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0087\u0001\u0010`J)\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020M2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0087\u0001\u0010aJ)\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020O2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0087\u0001\u0010bJ)\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010~\u001a\u00020Q2\u0006\u00104\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0087\u0001\u0010cJ\u0019\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0017H\u0007¢\u0006\u0005\b\u0089\u0001\u0010=J\u001a\u0010\u008a\u0001\u001a\u00020\f2\u0006\u0010+\u001a\u00020(H\u0007¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001a\u0010\u008c\u0001\u001a\u00020\f2\u0006\u0010+\u001a\u00020hH\u0007¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R3\u0010\u0095\u0001\u001a\u00030\u008e\u00012\b\u0010\u008f\u0001\u001a\u00030\u008e\u00018G@GX\u0087\u000e¢\u0006\u0017\u0012\u0005\b\u0094\u0001\u0010\u000e\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0097\u0001\u001a\u00020!8WX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010#R0\u0010\u009d\u0001\u001a\u00020\u00042\u0007\u0010\u0098\u0001\u001a\u00020\u00048A@AX\u0081\u000e¢\u0006\u0016\u0012\u0005\b\u009c\u0001\u0010\u000e\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0005\b\u009b\u0001\u0010\u0007R0\u0010\u0080\u0001\u001a\u00020\u00042\u0007\u0010\u0098\u0001\u001a\u00020\u00048A@AX\u0081\u000e¢\u0006\u0016\u0012\u0005\b \u0001\u0010\u000e\u001a\u0006\b\u009e\u0001\u0010\u009a\u0001\"\u0005\b\u009f\u0001\u0010\u0007\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/IoBuffer;", "Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Ljava/nio/ByteBuffer;", "external", "<init>", "(Ljava/nio/ByteBuffer;)V", "Lio/ktor/utils/io/bits/Memory;", "memory", "origin", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "afterWrite", "()V", "", c.c, "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "append", "(C)Ljava/lang/Appendable;", "", "csq", "", "start", TtmlNode.END, "([CII)Ljava/lang/Appendable;", "", "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "appendChars", "([CII)I", "(Ljava/lang/CharSequence;II)I", "", "canRead", "()Z", "canWrite", "close", "duplicate", "()Lio/ktor/utils/io/core/IoBuffer;", "", "n", "", "v", "fill", "(JB)V", "flush", "getNext", "isExclusivelyOwned", "makeView", FirebaseAnalytics.Param.DESTINATION, "destinationOffset", "offset", "min", "max", "peekTo-1dgeIsk", "(Ljava/nio/ByteBuffer;JJJJ)J", "peekTo", "buffer", "(Lio/ktor/utils/io/core/IoBuffer;)I", "pushBack", "(I)V", "dst", ContentDisposition.Parameters.Size, "read", "(Ljava/nio/ByteBuffer;I)V", "", "length", "([BII)V", "readAvailable", "(Lio/ktor/utils/io/core/IoBuffer;I)I", "(Ljava/nio/ByteBuffer;I)I", "([BII)I", "", "([DII)I", "", "([FII)I", "", "([III)I", "", "([JII)I", "", "([SII)I", "Lkotlin/Function1;", "block", "readDirect", "(Lkotlin/jvm/functions/Function1;)I", "", "readDouble", "()D", "", "readFloat", "()F", "readFully", "(Lio/ktor/utils/io/core/IoBuffer;I)V", "([DII)V", "([FII)V", "([III)V", "([JII)V", "([SII)V", "readInt", "()I", "readLong", "()J", "", "readShort", "()S", "Ljava/nio/charset/CharsetDecoder;", "decoder", "out", "lastBuffer", "readText", "(Ljava/nio/charset/CharsetDecoder;Ljava/lang/Appendable;ZI)I", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "release", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "child", "resetFromContentToWrite", "newNext", "setNext", "(Lio/ktor/utils/io/core/IoBuffer;)V", "", "toString", "()Ljava/lang/String;", "tryPeek", "src", "write", "writeBuffer", "writeDirect", "(ILkotlin/jvm/functions/Function1;)I", "writeDouble", "(D)V", "writeFloat", "(F)V", "writeFully", "bb", "writeInt", "writeLong", "(J)V", "writeShort", "(S)V", "Lio/ktor/utils/io/core/ByteOrder;", "value", "getByteOrder", "()Lio/ktor/utils/io/core/ByteOrder;", "setByteOrder", "(Lio/ktor/utils/io/core/ByteOrder;)V", "getByteOrder$annotations", "byteOrder", "getEndOfInput", "endOfInput", "<anonymous parameter 0>", "getReadBuffer", "()Ljava/nio/ByteBuffer;", "setReadBuffer", "getReadBuffer$annotations", "readBuffer", "getWriteBuffer", "setWriteBuffer", "getWriteBuffer$annotations", "Companion"}, k = 1, mv = {1, 4, 1})
public final class IoBuffer extends ChunkBuffer implements Input, Output {
    private static final int DEFAULT_BUFFER_POOL_DIRECT;
    private static final int DEFAULT_BUFFER_POOL_SIZE;
    private static final IoBuffer Empty;
    private static final ObjectPool<IoBuffer> EmptyPool;
    private static final ObjectPool<IoBuffer> NoPool;
    private static final ObjectPool<IoBuffer> Pool;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_BUFFER_SIZE = AtomicKt.getIOIntProperty("buffer.size", 4096);

    @Deprecated(level = DeprecationLevel.ERROR, message = "All read operations are big endian by default except functions with LittleEndian suffix. Read/write with readXXXLittleEndian/writeXXXLittleEndian or do readXXX/writeXXX with X.reverseByteOrder() instead.")
    public static /* synthetic */ void getByteOrder$annotations() {
    }

    @Deprecated(message = "")
    public static /* synthetic */ void getReadBuffer$annotations() {
    }

    @Deprecated(message = "")
    public static /* synthetic */ void getWriteBuffer$annotations() {
    }

    public final void afterWrite() {
    }

    @Override // io.ktor.utils.io.core.Output
    public final void flush() {
    }

    public /* synthetic */ IoBuffer(ByteBuffer byteBuffer, ChunkBuffer chunkBuffer, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer, chunkBuffer);
    }

    private IoBuffer(ByteBuffer byteBuffer, ChunkBuffer chunkBuffer) {
        super(byteBuffer, chunkBuffer, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IoBuffer(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Memory.Companion companion = Memory.INSTANCE;
        ByteBuffer byteBufferOrder = byteBuffer.slice().order(java.nio.ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "");
        this(Memory.m1593constructorimpl(byteBufferOrder), null, null);
    }

    public final ByteBuffer getReadBuffer() {
        IoBuffer ioBuffer = this;
        return MemoryJvmKt.sliceSafe(getMemory(), getReadPosition(), ioBuffer.getWritePosition() - ioBuffer.getReadPosition());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "")
    public final void setReadBuffer(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        throw new NotImplementedError(null, 1, null);
    }

    public final ByteBuffer getWriteBuffer() {
        IoBuffer ioBuffer = this;
        return MemoryJvmKt.sliceSafe(getMemory(), getWritePosition(), ioBuffer.getLimit() - ioBuffer.getWritePosition());
    }

    public final void setWriteBuffer(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        throw new NotImplementedError(null, 1, null);
    }

    @Override // io.ktor.utils.io.core.internal.ChunkBuffer
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ IoBuffer getNext() {
        return (IoBuffer) getNext();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void setNext(IoBuffer newNext) {
        setNext((ChunkBuffer) newNext);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void read(ByteBuffer dst, int i) {
        Intrinsics.checkNotNullParameter(dst, "");
        IoBufferJVMKt.readFully(this, dst, i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void read(byte[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully((Buffer) this, dst, offset, length);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void write(ByteBuffer src) {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesJvmKt.writeFully(this, src);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void write(byte[] src, int offset, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully((Buffer) this, src, offset, length);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ int writeBuffer(IoBuffer src, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully(this, src, length);
        return length;
    }

    @Override // io.ktor.utils.io.core.Input
    public final ByteOrder getByteOrder() {
        ByteOrder.Companion companion = ByteOrder.INSTANCE;
        java.nio.ByteOrder byteOrderOrder = getReadBuffer().order();
        Intrinsics.checkNotNullExpressionValue(byteOrderOrder, "");
        return companion.of(byteOrderOrder);
    }

    @Override // io.ktor.utils.io.core.Input
    public final void setByteOrder(ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (byteOrder != ByteOrder.BIG_ENDIAN) {
            throw new UnsupportedOperationException("Only BIG_ENDIAN is supported");
        }
    }

    @Override // io.ktor.utils.io.core.Input
    /* JADX INFO: renamed from: peekTo-1dgeIsk */
    public final long mo1740peekTo1dgeIsk(ByteBuffer byteBuffer, long destinationOffset, long offset, long min, long max) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return BuffersKt.m1783peekToxGVKfY(this, byteBuffer, destinationOffset, offset, min, max);
    }

    @Override // io.ktor.utils.io.core.Input
    public final int tryPeek() {
        return tryPeekByte();
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeShort(short v) throws InsufficientSpaceException {
        BufferPrimitivesKt.writeShort((Buffer) this, v);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeInt(int v) throws InsufficientSpaceException {
        BufferPrimitivesKt.writeInt((Buffer) this, v);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeLong(long v) throws InsufficientSpaceException {
        BufferPrimitivesKt.writeLong((Buffer) this, v);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFloat(float v) throws InsufficientSpaceException {
        BufferPrimitivesKt.writeFloat((Buffer) this, v);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeDouble(double v) throws InsufficientSpaceException {
        BufferPrimitivesKt.writeDouble((Buffer) this, v);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(byte[] src, int offset, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully((Buffer) this, src, offset, length);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(short[] src, int offset, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully((Buffer) this, src, offset, length);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(int[] src, int offset, int length) {
        Intrinsics.checkNotNullParameter(src, "");
        ByteBuffer writeBuffer = getWriteBuffer();
        for (int i = offset; i < length + offset; i++) {
            writeBuffer.putInt(src[i]);
        }
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(long[] src, int offset, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully((Buffer) this, src, offset, length);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(float[] src, int offset, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully((Buffer) this, src, offset, length);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(double[] src, int offset, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully(this, src, offset, length);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(IoBuffer src, int length) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(src, "");
        BufferPrimitivesKt.writeFully(this, src, length);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void writeFully(ByteBuffer bb) {
        Intrinsics.checkNotNullParameter(bb, "");
        BufferPrimitivesJvmKt.writeFully(this, bb);
    }

    @Override // java.lang.Appendable
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ Appendable append(CharSequence csq, int start, int i) {
        BufferCompatibilityKt.append(this, csq, start, i);
        return this;
    }

    @Override // java.lang.Appendable
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ Appendable append(CharSequence csq) {
        BufferCompatibilityKt.append(this, csq);
        return this;
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ Appendable append(char[] csq, int start, int i) {
        Intrinsics.checkNotNullParameter(csq, "");
        if (BufferCompatibilityKt.appendChars(this, csq, start, i) != i) {
            throw new IllegalStateException("Not enough free space to append char sequence");
        }
        return this;
    }

    @Override // java.lang.Appendable
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ Appendable append(char c) {
        BufferCompatibilityKt.append(this, c);
        return this;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int appendChars(char[] csq, int start, int i) {
        Intrinsics.checkNotNullParameter(csq, "");
        return BufferCompatibilityKt.appendChars(this, csq, start, i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int appendChars(CharSequence csq, int start, int i) {
        Intrinsics.checkNotNullParameter(csq, "");
        return BufferCompatibilityKt.appendChars(this, csq, start, i);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void fill(long n, byte v) {
        BufferCompatibilityKt.fill(this, n, v);
    }

    public final int readDirect(Function1<? super ByteBuffer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "");
        int readPosition = getReadPosition();
        int writePosition = getWritePosition();
        ByteBuffer byteBufferDuplicate = getMemory().duplicate();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        byteBufferDuplicate.limit(writePosition);
        byteBufferDuplicate.position(readPosition);
        block.invoke(byteBufferDuplicate);
        int iPosition = byteBufferDuplicate.position() - readPosition;
        if (iPosition < 0) {
            ErrorsKt.negativeShiftError(iPosition);
            throw new KotlinNothingValueException();
        }
        if (byteBufferDuplicate.limit() != writePosition) {
            ErrorsKt.limitChangeError();
            throw new KotlinNothingValueException();
        }
        discard(iPosition);
        return iPosition;
    }

    public final int writeDirect(final int i, Function1<? super ByteBuffer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "");
        IoBuffer ioBuffer = this;
        final int limit = ioBuffer.getLimit() - ioBuffer.getWritePosition();
        if (i <= limit) {
            ByteBuffer byteBufferDuplicate = getMemory().duplicate();
            Intrinsics.checkNotNull(byteBufferDuplicate);
            int writePosition = getWritePosition();
            byteBufferDuplicate.limit(getLimit());
            byteBufferDuplicate.position(writePosition);
            block.invoke(byteBufferDuplicate);
            int iPosition = byteBufferDuplicate.position() - writePosition;
            if (iPosition < 0 || iPosition > limit) {
                ErrorsKt.wrongBufferPositionChangeError(iPosition, i);
                throw new KotlinNothingValueException();
            }
            commitWritten(iPosition);
            return iPosition;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.IoBuffer$writeDirect$$inlined$require$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("size ");
                sb.append(i);
                sb.append(" is greater than buffer's remaining capacity ");
                sb.append(limit);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ short readShort() {
        return InputPrimitivesKt.readShort(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readInt() {
        return InputPrimitivesKt.readInt(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ long readLong() {
        return InputPrimitivesKt.readLong(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ float readFloat() {
        return InputPrimitivesKt.readFloat(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ double readDouble() {
        return InputPrimitivesKt.readDouble(this);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(byte[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(byte[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return BufferPrimitivesKt.readAvailable((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(IoBuffer dst, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully(this, dst, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(IoBuffer dst, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return BufferPrimitivesKt.readAvailable(this, dst, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(short[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(int[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(long[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(double[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully(this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(float[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        BufferPrimitivesKt.readFully((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(short[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return BufferPrimitivesKt.readAvailable((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(int[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return BufferPrimitivesKt.readAvailable((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(long[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return BufferPrimitivesKt.readAvailable((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(float[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return BufferPrimitivesKt.readAvailable((Buffer) this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(double[] dst, int offset, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return BufferPrimitivesKt.readAvailable(this, dst, offset, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readAvailable(ByteBuffer dst, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        return IoBufferJVMKt.readAvailable(this, dst, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void readFully(ByteBuffer dst, int length) {
        Intrinsics.checkNotNullParameter(dst, "");
        IoBufferJVMKt.readFully(this, dst, length);
    }

    @Override // io.ktor.utils.io.core.Input
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int peekTo(IoBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return InputPeekKt.peekTo$default((Input) this, (Buffer) buffer, 0, 0, 0, 14, (Object) null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ void pushBack(int n) {
        rewind(n);
    }

    @DangerousInternalIoApi
    public final void resetFromContentToWrite(ByteBuffer child) {
        Intrinsics.checkNotNullParameter(child, "");
        resetForWrite(child.limit());
        commitWrittenUntilIndex(child.position());
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ boolean isExclusivelyOwned() {
        return ChunkBufferKt.isExclusivelyOwned(this);
    }

    @Override // io.ktor.utils.io.core.internal.ChunkBuffer, io.ktor.utils.io.core.Buffer
    /* JADX INFO: renamed from: duplicate */
    public final IoBuffer makeView() {
        IoBuffer origin = getOrigin();
        if (origin == null) {
            origin = this;
        }
        origin.acquire$ktor_io();
        IoBuffer ioBuffer = new IoBuffer(getMemory(), origin, null);
        duplicateTo(ioBuffer);
        return ioBuffer;
    }

    @Override // io.ktor.utils.io.core.Input, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("close for buffer view is not supported");
    }

    public static /* synthetic */ int readText$default(IoBuffer ioBuffer, CharsetDecoder charsetDecoder, Appendable appendable, boolean z, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = Integer.MAX_VALUE;
        }
        return ioBuffer.readText(charsetDecoder, appendable, z, i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ int readText(CharsetDecoder decoder, Appendable out, boolean lastBuffer, int max) {
        Intrinsics.checkNotNullParameter(decoder, "");
        Intrinsics.checkNotNullParameter(out, "");
        return BufferCompatibilityKt.readText(this, decoder, out, lastBuffer, max);
    }

    @Override // io.ktor.utils.io.core.internal.ChunkBuffer
    public final void release(ObjectPool<IoBuffer> pool) {
        Intrinsics.checkNotNullParameter(pool, "");
        BuffersKt.releaseImpl(this, pool);
    }

    @Override // io.ktor.utils.io.core.Buffer
    public final String toString() {
        StringBuilder sb = new StringBuilder("Buffer[readable = ");
        IoBuffer ioBuffer = this;
        sb.append(ioBuffer.getWritePosition() - ioBuffer.getReadPosition());
        sb.append(", writable = ");
        sb.append(ioBuffer.getLimit() - ioBuffer.getWritePosition());
        sb.append(", startGap = ");
        sb.append(getStartGap());
        sb.append(", endGap = ");
        sb.append(ioBuffer.getCapacity() - ioBuffer.getLimit());
        sb.append(']');
        return sb.toString();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\u001a\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Lio/ktor/utils/io/core/IoBuffer$Companion;", "", "<init>", "()V", "", "DEFAULT_BUFFER_POOL_DIRECT", "I", "DEFAULT_BUFFER_POOL_SIZE", "DEFAULT_BUFFER_SIZE", "Lio/ktor/utils/io/core/IoBuffer;", "Empty", "Lio/ktor/utils/io/core/IoBuffer;", "getEmpty", "()Lio/ktor/utils/io/core/IoBuffer;", "Lio/ktor/utils/io/pool/ObjectPool;", "EmptyPool", "Lio/ktor/utils/io/pool/ObjectPool;", "getEmptyPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "NoPool", "getNoPool", "Pool", "getPool", "getReservedSize", "()I", "getReservedSize$annotations", "ReservedSize"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        @DangerousInternalIoApi
        public static /* synthetic */ void getReservedSize$annotations() {
        }

        public final int getReservedSize() {
            return 8;
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IoBuffer getEmpty() {
            return IoBuffer.Empty;
        }

        public final ObjectPool<IoBuffer> getPool() {
            return IoBuffer.Pool;
        }

        public final ObjectPool<IoBuffer> getNoPool() {
            return IoBuffer.NoPool;
        }

        public final ObjectPool<IoBuffer> getEmptyPool() {
            return IoBuffer.EmptyPool;
        }
    }

    static {
        final int iOIntProperty = AtomicKt.getIOIntProperty("buffer.pool.size", 100);
        DEFAULT_BUFFER_POOL_SIZE = iOIntProperty;
        DEFAULT_BUFFER_POOL_DIRECT = AtomicKt.getIOIntProperty("buffer.pool.direct", 0);
        Empty = new IoBuffer(Memory.INSTANCE.m1609getEmptySK3TCg8(), null, null);
        Pool = new DefaultPool<IoBuffer>(iOIntProperty) { // from class: io.ktor.utils.io.core.IoBuffer$Companion$Pool$1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.ktor.utils.io.pool.DefaultPool
            public final IoBuffer produceInstance() {
                ByteBuffer byteBufferAllocateDirect = IoBuffer.DEFAULT_BUFFER_POOL_DIRECT != 0 ? ByteBuffer.allocateDirect(IoBuffer.DEFAULT_BUFFER_SIZE) : ByteBuffer.allocate(IoBuffer.DEFAULT_BUFFER_SIZE);
                Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "");
                return new IoBuffer(byteBufferAllocateDirect);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.io.pool.DefaultPool
            public final void disposeInstance(IoBuffer instance) {
                Intrinsics.checkNotNullParameter(instance, "");
                instance.unlink$ktor_io();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.io.pool.DefaultPool
            public final IoBuffer clearInstance(IoBuffer instance) {
                Intrinsics.checkNotNullParameter(instance, "");
                instance.unpark$ktor_io();
                instance.reset();
                return instance;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.io.pool.DefaultPool
            public final void validateInstance(IoBuffer instance) {
                Intrinsics.checkNotNullParameter(instance, "");
                if (instance.getRefCount() == 0) {
                    if (instance.getOrigin() == null) {
                        return;
                    }
                    new RequireFailureCapture() { // from class: io.ktor.utils.io.core.IoBuffer$Companion$Pool$1$validateInstance$$inlined$require$2
                        @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                        public final Void doFail() {
                            throw new IllegalArgumentException("Unable to recycle buffer view, only origin buffers are applicable");
                        }
                    }.doFail();
                    throw new KotlinNothingValueException();
                }
                new RequireFailureCapture() { // from class: io.ktor.utils.io.core.IoBuffer$Companion$Pool$1$validateInstance$$inlined$require$1
                    @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                    public final Void doFail() {
                        throw new IllegalArgumentException("Buffer is not yet released but tried to recycle");
                    }
                }.doFail();
                throw new KotlinNothingValueException();
            }
        };
        NoPool = new NoPoolImpl<IoBuffer>() { // from class: io.ktor.utils.io.core.IoBuffer$Companion$NoPool$1
            @Override // io.ktor.utils.io.pool.ObjectPool
            public final IoBuffer borrow() {
                ByteBuffer byteBufferAllocateDirect = IoBuffer.DEFAULT_BUFFER_POOL_DIRECT != 0 ? ByteBuffer.allocateDirect(IoBuffer.DEFAULT_BUFFER_SIZE) : ByteBuffer.allocate(IoBuffer.DEFAULT_BUFFER_SIZE);
                Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "");
                return new IoBuffer(byteBufferAllocateDirect);
            }
        };
        EmptyPool = EmptyBufferPoolImpl.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ boolean canRead() {
        return getWritePosition() > getReadPosition();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public final /* synthetic */ boolean canWrite() {
        return getLimit() > getWritePosition();
    }

    @Override // io.ktor.utils.io.core.Input
    /* JADX INFO: renamed from: getEndOfInput */
    public final boolean isEmpty() {
        return !(getWritePosition() > getReadPosition());
    }
}
