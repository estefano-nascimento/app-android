package kotlinx.coroutines.channels;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.common.primitives.Longs;
import com.google.common.util.concurrent.Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.selects.TrySelectDetailedResult;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\"\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0004Þ\u0001ß\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\"\b\u0002\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b¢\u0006\u0002\u0010\tJ\u0010\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u0010H\u0002J\u0006\u0010R\u001a\u00020\u0007J\u0010\u0010R\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016J\u0016\u0010R\u001a\u00020\u00072\u000e\u0010S\u001a\n\u0018\u00010Tj\u0004\u0018\u0001`UJ\u0017\u0010V\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016H\u0010¢\u0006\u0002\bWJ\u001e\u0010X\u001a\u00020\u00072\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010K\u001a\u00020\u0010H\u0002J\u0006\u0010Z\u001a\u00020\u0007J\u0012\u0010[\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\u001a\u0010]\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u00162\u0006\u0010R\u001a\u00020\u001cH\u0014J\u0010\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u0010H\u0002J\u0016\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010_\u001a\u00020\u0010H\u0002J\b\u0010a\u001a\u00020\u0007H\u0002J\u0010\u0010b\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u0010H\u0004J\b\u0010d\u001a\u00020\u0007H\u0002J.\u0010e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010h\u001a\u00020\u0010H\u0002J&\u0010i\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J&\u0010j\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\r\u0010k\u001a\u00020\u001cH\u0000¢\u0006\u0002\blJ\u0012\u0010m\u001a\u00020\u00072\b\b\u0002\u0010n\u001a\u00020\u0010H\u0002J\b\u0010o\u001a\u00020\u0007H\u0002J-\u0010p\u001a\u00020\u00072#\u0010q\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J&\u0010r\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0006\u0010u\u001a\u00020\u0010H\u0002J\u0018\u0010v\u001a\u00020\u001c2\u0006\u0010w\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00000yH\u0096\u0002J\u0016\u0010z\u001a\u00020\u00102\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\b\u0010{\u001a\u00020\u0007H\u0002J\b\u0010|\u001a\u00020\u0007H\u0002J\b\u0010}\u001a\u00020\u0007H\u0002J\u001e\u0010~\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\b\u0010\u007f\u001a\u00020\u0007H\u0014J\"\u0010\u0080\u0001\u001a\u00020\u00072\u0014\u0010\u0081\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0\u0082\u0001H\u0002ø\u0001\u0000J\u0019\u0010\u0083\u0001\u001a\u00020\u00072\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0002J\u0015\u0010\u0084\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u000309H\u0002J$\u0010\u0085\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u00002\n\u0010<\u001a\u0006\u0012\u0002\b\u000309H\u0002¢\u0006\u0003\u0010\u0087\u0001J\u001c\u0010\u0088\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010\u0089\u0001J(\u0010\u008a\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0082\u0001H\u0002¢\u0006\u0003\u0010\u008b\u0001J\t\u0010\u008c\u0001\u001a\u00020\u0007H\u0014J\t\u0010\u008d\u0001\u001a\u00020\u0007H\u0014J!\u0010\u008e\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0091\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0092\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0093\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J\u0013\u0010\u0094\u0001\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0003\u0010\u0095\u0001J%\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0096@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0095\u0001JD\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u0010H\u0082@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u008c\u0002\u0010\u009c\u0001\u001a\u0003H\u009d\u0001\"\u0005\b\u0001\u0010\u009d\u00012\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2$\u0010\u009f\u0001\u001a\u001f\u0012\u0014\u0012\u00128\u0000¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0005\u0012\u0003H\u009d\u00010\u00062V\u0010 \u0001\u001aQ\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0014\u0012\u00120\u0010¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0099\u0001\u0012\u0005\u0012\u0003H\u009d\u0001082\u000f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010¤\u00012X\b\u0002\u0010¥\u0001\u001aQ\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0014\u0012\u00120\u0010¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0099\u0001\u0012\u0005\u0012\u0003H\u009d\u000108H\u0082\b¢\u0006\u0003\u0010¦\u0001Jh\u0010§\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\b\u0010\u009e\u0001\u001a\u00030¨\u00012#\u0010\u009f\u0001\u001a\u001e\u0012\u0014\u0012\u00128\u0000¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¤\u0001H\u0082\bJ2\u0010©\u0001\u001a\u00028\u00002\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010\u009b\u0001J \u0010ª\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u0003092\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\fH\u0002J \u0010«\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u0003092\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\fH\u0014J\u0017\u0010¬\u0001\u001a\u00020\u00072\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\u001c\u0010\u00ad\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0003\u0010\u0089\u0001J\u001f\u0010®\u0001\u001a\u00020\u001c2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0090@ø\u0001\u0000¢\u0006\u0006\b¯\u0001\u0010\u0089\u0001J\u0082\u0002\u0010°\u0001\u001a\u0003H\u009d\u0001\"\u0005\b\u0001\u0010\u009d\u00012\u0007\u0010\u0086\u0001\u001a\u00028\u00002\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u000f\u0010±\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010¤\u00012A\u0010 \u0001\u001a<\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0005\u0012\u0003H\u009d\u00010²\u00012\u000f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010¤\u00012o\b\u0002\u0010¥\u0001\u001ah\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0014\u0012\u00128\u0000¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0014\u0012\u00120\u0010¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(´\u0001\u0012\u0005\u0012\u0003H\u009d\u00010³\u0001H\u0084\b¢\u0006\u0003\u0010µ\u0001Jb\u0010¶\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u00102\b\u0010\u009e\u0001\u001a\u00030¨\u00012\u000e\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¤\u00012\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¤\u0001H\u0082\b¢\u0006\u0003\u0010·\u0001J;\u0010¸\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010¹\u0001J\u000f\u0010º\u0001\u001a\u00020\u001cH\u0010¢\u0006\u0003\b»\u0001J\u0012\u0010º\u0001\u001a\u00020\u001c2\u0007\u0010¼\u0001\u001a\u00020\u0010H\u0003J\n\u0010½\u0001\u001a\u00030¾\u0001H\u0016J\u0010\u0010¿\u0001\u001a\u00030¾\u0001H\u0000¢\u0006\u0003\bÀ\u0001J!\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J*\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070,2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J(\u0010Ç\u0001\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010È\u0001\u001a\u00020\u0010H\u0002J(\u0010É\u0001\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010È\u0001\u001a\u00020\u0010H\u0002J5\u0010Ê\u0001\u001a\u0004\u0018\u00010\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\fH\u0002J5\u0010Ë\u0001\u001a\u0004\u0018\u00010\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\fH\u0002JK\u0010Ì\u0001\u001a\u00020\u00042\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010Í\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0003\u0010Î\u0001JK\u0010Ï\u0001\u001a\u00020\u00042\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010Í\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0003\u0010Î\u0001J\u0012\u0010Ð\u0001\u001a\u00020\u00072\u0007\u0010Ñ\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010Ò\u0001\u001a\u00020\u00072\u0007\u0010Ñ\u0001\u001a\u00020\u0010H\u0002J\u0017\u0010Ó\u0001\u001a\u00020\u00072\u0006\u0010u\u001a\u00020\u0010H\u0000¢\u0006\u0003\bÔ\u0001J$\u0010Õ\u0001\u001a\u00020\u0007*\u00030¨\u00012\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002J$\u0010Ö\u0001\u001a\u00020\u0007*\u00030¨\u00012\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002J\u000e\u0010×\u0001\u001a\u00020\u0007*\u00030¨\u0001H\u0002J\u000e\u0010Ø\u0001\u001a\u00020\u0007*\u00030¨\u0001H\u0002J\u0017\u0010Ù\u0001\u001a\u00020\u0007*\u00030¨\u00012\u0007\u0010Ú\u0001\u001a\u00020\u001cH\u0002J\u001c\u0010Û\u0001\u001a\u00020\u001c*\u00020\f2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0002¢\u0006\u0003\u0010Ü\u0001J#\u0010Ý\u0001\u001a\u00020\u001c*\u00020\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002R\u0011\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004R\t\u0010\r\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004R\t\u0010\u001a\u001a\u00020\u000eX\u0082\u0004R\u001a\u0010\u001b\u001a\u00020\u001c8VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u001a\u0010 \u001a\u00020\u001c8VX\u0097\u0004¢\u0006\f\u0012\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001c8VX\u0097\u0004¢\u0006\f\u0012\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001fR\u0014\u0010%\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001fR \u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000'8VX\u0096\u0004¢\u0006\f\u0012\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R)\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0'8VX\u0096\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010*R\"\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000'8VX\u0096\u0004¢\u0006\f\u0012\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010*R,\u00102\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000038VX\u0096\u0004¢\u0006\f\u0012\u0004\b4\u0010\u001e\u001a\u0004\b5\u00106R*\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000Ru\u00107\u001ac\u0012\u0017\u0012\u0015\u0012\u0002\b\u000309¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(<\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(=\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u000108j\u0004\u0018\u0001`?X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b@\u0010\u001eR\u0014\u0010A\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0018R\u0015\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\t\u0010D\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010E\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0012R\u0014\u0010G\u001a\u00020\u00168DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0018R\u0015\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\t\u0010J\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010K\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0012R\u0018\u0010M\u001a\u00020\u001c*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0018\u0010O\u001a\u00020\u001c*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010N\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006à\u0001"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel;", "E", "Lkotlinx/coroutines/channels/Channel;", "capacity", "", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(ILkotlin/jvm/functions/Function1;)V", "_closeCause", "Lkotlinx/atomicfu/AtomicRef;", "", "bufferEnd", "Lkotlinx/atomicfu/AtomicLong;", "bufferEndCounter", "", "getBufferEndCounter", "()J", "bufferEndSegment", "Lkotlinx/coroutines/channels/ChannelSegment;", "closeCause", "", "getCloseCause", "()Ljava/lang/Throwable;", "closeHandler", "completedExpandBuffersAndPauseFlag", "isClosedForReceive", "", "isClosedForReceive$annotations", "()V", "()Z", "isClosedForSend", "isClosedForSend$annotations", "isConflatedDropOldest", "isEmpty", "isEmpty$annotations", "isRendezvousOrUnlimited", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive$annotations", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveCatching", "Lkotlinx/coroutines/channels/ChannelResult;", "getOnReceiveCatching$annotations", "getOnReceiveCatching", "onReceiveOrNull", "getOnReceiveOrNull$annotations", "getOnReceiveOrNull", "onSend", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onUndeliveredElementReceiveCancellationConstructor", "Lkotlin/Function3;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/ParameterName;", "name", "select", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "receiveException", "getReceiveException", "receiveSegment", "receivers", "receiversCounter", "getReceiversCounter$kotlinx_coroutines_core", "sendException", "getSendException", "sendSegment", "sendersAndCloseStatus", "sendersCounter", "getSendersCounter$kotlinx_coroutines_core", "isClosedForReceive0", "(J)Z", "isClosedForSend0", "bufferOrRendezvousSend", "curSenders", "cancel", "cause", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelImpl", "cancelImpl$kotlinx_coroutines_core", "cancelSuspendedReceiveRequests", "lastSegment", "checkSegmentStructureInvariants", "close", "closeLinkedList", "closeOrCancelImpl", "completeCancel", "sendersCur", "completeClose", "completeCloseOrCancel", "dropFirstElementUntilTheSpecifiedCellIsInTheBuffer", "globalCellIndex", "expandBuffer", "findSegmentBufferEnd", "id", "startFrom", "currentBufferEndCounter", "findSegmentReceive", "findSegmentSend", "hasElements", "hasElements$kotlinx_coroutines_core", "incCompletedExpandBufferAttempts", "nAttempts", "invokeCloseHandler", "invokeOnClose", "handler", "isCellNonEmpty", "segment", FirebaseAnalytics.Param.INDEX, "globalIndex", "isClosed", "sendersAndCloseStatusCur", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "markAllEmptyCellsAsClosed", "markCancellationStarted", "markCancelled", "markClosed", "moveSegmentBufferEndToSpecifiedOrLast", "onClosedIdempotent", "onClosedReceiveCatchingOnNoWaiterSuspend", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "onClosedReceiveOnNoWaiterSuspend", "onClosedSelectOnReceive", "onClosedSelectOnSend", "element", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)V", "onClosedSend", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClosedSendOnNoWaiterSuspend", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "onReceiveDequeued", "onReceiveEnqueued", "processResultSelectReceive", "ignoredParam", "selectResult", "processResultSelectReceiveCatching", "processResultSelectReceiveOrNull", "processResultSelectSend", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveCatching", "receiveCatching-JP2dKIU", "receiveCatchingOnNoWaiterSuspend", "r", "receiveCatchingOnNoWaiterSuspend-GKJJFZk", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveImpl", CoreConstants.Wrapper.Type.REACT_NATIVE, "waiter", "onElementRetrieved", "onSuspend", "segm", "i", "onClosed", "Lkotlin/Function0;", "onNoWaiterSuspend", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "receiveImplOnNoWaiter", "Lkotlinx/coroutines/Waiter;", "receiveOnNoWaiterSuspend", "registerSelectForReceive", "registerSelectForSend", "removeUnprocessedElements", "send", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "sendImpl", "onRendezvousOrBuffered", "Lkotlin/Function2;", "Lkotlin/Function4;", "s", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "sendImplOnNoWaiter", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlinx/coroutines/Waiter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "sendOnNoWaiterSuspend", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldSendSuspend", "shouldSendSuspend$kotlinx_coroutines_core", "curSendersAndCloseStatus", "toString", "", "toStringDebug", "toStringDebug$kotlinx_coroutines_core", "tryReceive", "tryReceive-PtdJZtk", "()Ljava/lang/Object;", "trySend", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "updateCellExpandBuffer", "b", "updateCellExpandBufferSlow", "updateCellReceive", "updateCellReceiveSlow", "updateCellSend", "closed", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLjava/lang/Object;Z)I", "updateCellSendSlow", "updateReceiversCounterIfLower", "value", "updateSendersCounterIfLower", "waitExpandBufferCompletion", "waitExpandBufferCompletion$kotlinx_coroutines_core", "prepareReceiverForSuspension", "prepareSenderForSuspension", "resumeReceiverOnClosedChannel", "resumeSenderOnCancelledChannel", "resumeWaiterOnClosedChannel", "receiver", "tryResumeReceiver", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "tryResumeSender", "BufferedChannelIterator", "SendBroadcast", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class BufferedChannel<E> implements Channel<E> {
    private final Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> ArtificialStackFrames;
    public final Function1<E, Unit> Messages_gKt;
    private final int WakelockPlusApiCompanioncodec2;

    @Volatile
    private volatile Object _closeCause;

    @Volatile
    private volatile long bufferEnd;

    @Volatile
    private volatile Object bufferEndSegment;

    @Volatile
    private volatile Object closeHandler;

    @Volatile
    private volatile long completedExpandBuffersAndPauseFlag;

    @Volatile
    private volatile Object receiveSegment;

    @Volatile
    private volatile long receivers;

    @Volatile
    private volatile Object sendSegment;

    @Volatile
    private volatile long sendersAndCloseStatus;
    static final AtomicLongFieldUpdater IsEnabledMessageCompanion = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");
    private static final AtomicLongFieldUpdater ToggleMessage = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");
    private static final AtomicLongFieldUpdater ColorUtils = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");
    private static final AtomicLongFieldUpdater WakelockPlusApi = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");
    private static final AtomicReferenceFieldUpdater WakelockPlusApiCompanion = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");
    private static final AtomicReferenceFieldUpdater ToggleMessageCompanion = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");
    private static final AtomicReferenceFieldUpdater ColorUtilsCompanion = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");
    static final AtomicReferenceFieldUpdater FlutterError = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");
    private static final AtomicReferenceFieldUpdater IsEnabledMessage = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");

    protected void CoroutineDebuggingKt() {
    }

    protected void WakelockPlusApiCompanionExternalSyntheticLambda0() {
    }

    protected boolean WakelockPlusApiCompanioncodec2() {
        return false;
    }

    protected void _BOUNDARY() {
    }

    public /* synthetic */ BufferedChannel(int i) {
        this(i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BufferedChannel(int i, Function1<? super E, Unit> function1) {
        this.WakelockPlusApiCompanioncodec2 = i;
        this.Messages_gKt = function1;
        if (i < 0) {
            StringBuilder sb = new StringBuilder("Invalid channel capacity: ");
            sb.append(i);
            sb.append(", should be >=0");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        this.bufferEnd = BufferedChannelKt.IsEnabledMessageCompanion(i);
        AtomicLongFieldUpdater atomicLongFieldUpdater = ColorUtils;
        this.completedExpandBuffersAndPauseFlag = atomicLongFieldUpdater.get(this);
        ChannelSegment channelSegment = new ChannelSegment(0L, null, this, 3);
        this.sendSegment = channelSegment;
        this.receiveSegment = channelSegment;
        long j = atomicLongFieldUpdater.get(this);
        if (j == 0 || j == Long.MAX_VALUE) {
            channelSegment = BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(channelSegment, "");
        }
        this.bufferEndSegment = channelSegment;
        this.ArtificialStackFrames = function1 != 0 ? (Function3) new Function3<SelectInstance<?>, Object, Object, Function1<? super Throwable, ? extends Unit>>(this) { // from class: kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1
            final /* synthetic */ BufferedChannel<E> ColorUtils;

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Function1<Throwable, Unit> invoke(final SelectInstance<?> selectInstance, Object obj, final Object obj2) {
                final BufferedChannel<E> bufferedChannel = this.ColorUtils;
                return new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1.1
                    public final void ColorUtils(Throwable th) {
                        if (obj2 != BufferedChannelKt._BOUNDARY()) {
                            OnUndeliveredElementKt.FlutterError(bufferedChannel.Messages_gKt, obj2, selectInstance.getIsEnabledMessage());
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Throwable th) {
                        ColorUtils(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
                this.ColorUtils = this;
            }
        } : null;
        this._closeCause = BufferedChannelKt.ArtificialStackFrames;
    }

    public static final /* synthetic */ ChannelSegment ColorUtilsCompanion(BufferedChannel bufferedChannel, long j, ChannelSegment channelSegment) {
        Object objColorUtils;
        long j2;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WakelockPlusApiCompanion;
        Function2 function2 = (Function2) BufferedChannelKt.ICustomTabsCallback();
        loop0: while (true) {
            objColorUtils = ConcurrentLinkedListKt.ColorUtils(channelSegment, j, function2);
            if (SegmentOrClosed.ColorUtilsCompanion(objColorUtils)) {
                break;
            }
            Segment segmentIsEnabledMessageCompanion = SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
            while (true) {
                Segment segment = (Segment) atomicReferenceFieldUpdater.get(bufferedChannel);
                if (segment.Messages_gKt >= segmentIsEnabledMessageCompanion.Messages_gKt) {
                    break loop0;
                }
                if (segmentIsEnabledMessageCompanion.ColorUtilsCompanion()) {
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, bufferedChannel, segment, segmentIsEnabledMessageCompanion)) {
                        if (Segment.ColorUtils.addAndGet(segment, -65536) == segment.IsEnabledMessage() && !segment.IsEnabledMessageCompanion()) {
                            segment.FlutterError();
                        }
                    } else if (Segment.ColorUtils.addAndGet(segmentIsEnabledMessageCompanion, -65536) == segmentIsEnabledMessageCompanion.IsEnabledMessage() && !segmentIsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
                        segmentIsEnabledMessageCompanion.FlutterError();
                    }
                }
            }
        }
        if (!SegmentOrClosed.ColorUtilsCompanion(objColorUtils)) {
            ChannelSegment channelSegment2 = (ChannelSegment) SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
            if (channelSegment2.Messages_gKt > j) {
                long j4 = channelSegment2.Messages_gKt * ((long) BufferedChannelKt.ColorUtils);
                AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
                do {
                    j2 = atomicLongFieldUpdater.get(bufferedChannel);
                    j3 = 1152921504606846975L & j2;
                    if (j3 >= j4) {
                        break;
                    }
                } while (!IsEnabledMessageCompanion.compareAndSet(bufferedChannel, j2, BufferedChannelKt.FlutterError(j3, (int) (j2 >> 60))));
                if (channelSegment2.Messages_gKt * ((long) BufferedChannelKt.ColorUtils) >= ToggleMessage.get(bufferedChannel)) {
                    return null;
                }
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment2, null);
                return null;
            }
            if (!DebugKt.IsEnabledMessage() || channelSegment2.Messages_gKt == j) {
                return channelSegment2;
            }
            throw new AssertionError();
        }
        bufferedChannel.W_();
        if (channelSegment.Messages_gKt * ((long) BufferedChannelKt.ColorUtils) >= ToggleMessage.get(bufferedChannel)) {
            return null;
        }
        ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
        return null;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    public final Object ColorUtils(Continuation<? super E> continuation) {
        return Channel.DefaultImpls.IsEnabledMessage(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
    public final E ICustomTabsCallbackDefault() {
        return (E) Channel.DefaultImpls.FlutterError(this);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public final boolean IsEnabledMessage(E e) {
        return Channel.DefaultImpls.FlutterError(this, e);
    }

    public final long WakelockPlusApi() {
        return ToggleMessage.get(this);
    }

    private final boolean ICustomTabsCallbackStub() {
        long j = ColorUtils.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d5, code lost:
    
        r0 = kotlinx.coroutines.channels.ChannelResult.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dd, code lost:
    
        return kotlinx.coroutines.channels.ChannelResult.Companion.ColorUtils(kotlin.Unit.INSTANCE);
     */
    @Override // kotlinx.coroutines.channels.SendChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ColorUtilsCompanion(E r18) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.ColorUtilsCompanion(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u000b\u001a\u00020\n2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$SendBroadcast;", "Lkotlinx/coroutines/Waiter;", "Lkotlinx/coroutines/CancellableContinuation;", "", "p0", "<init>", "(Lkotlinx/coroutines/CancellableContinuation;)V", "Lkotlinx/coroutines/internal/Segment;", "", "p1", "", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/internal/Segment;I)V", "ColorUtils", "Lkotlinx/coroutines/CancellableContinuation;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SendBroadcast implements Waiter {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final CancellableContinuation<Boolean> ColorUtilsCompanion;
        private final /* synthetic */ CancellableContinuationImpl<Boolean> IsEnabledMessageCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        public SendBroadcast(CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.ColorUtilsCompanion = cancellableContinuation;
            Intrinsics.checkNotNull(cancellableContinuation, "");
            this.IsEnabledMessageCompanion = (CancellableContinuationImpl) cancellableContinuation;
        }

        @Override // kotlinx.coroutines.Waiter
        public final void IsEnabledMessageCompanion(Segment<?> p0, int p1) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0, p1);
        }
    }

    private final boolean ColorUtilsCompanion(long j) {
        return j < ColorUtils.get(this) || j < ToggleMessage.get(this) + ((long) this.WakelockPlusApiCompanioncodec2);
    }

    public boolean _CREATION() {
        if (IsEnabledMessage(IsEnabledMessageCompanion.get(this), false)) {
            return false;
        }
        return !ColorUtilsCompanion(r0 & 1152921504606846975L);
    }

    private final boolean ColorUtilsCompanion(Object obj, E e) {
        if (obj instanceof SelectInstance) {
            return ((SelectInstance) obj).ColorUtilsCompanion(this, e);
        }
        if (obj instanceof ReceiveCatching) {
            Intrinsics.checkNotNull(obj, "");
            ReceiveCatching receiveCatching = (ReceiveCatching) obj;
            CancellableContinuationImpl<ChannelResult<? extends E>> cancellableContinuationImpl = receiveCatching.IsEnabledMessage;
            ChannelResult.Companion companion = ChannelResult.INSTANCE;
            ChannelResult channelResultIsEnabledMessage = ChannelResult.IsEnabledMessage(ChannelResult.Companion.ColorUtils(e));
            Function1<E, Unit> function1 = this.Messages_gKt;
            return BufferedChannelKt.ColorUtilsCompanion(cancellableContinuationImpl, channelResultIsEnabledMessage, function1 != null ? OnUndeliveredElementKt.ColorUtilsCompanion(function1, e, receiveCatching.IsEnabledMessage.getColorUtilsCompanion()) : null);
        }
        if (obj instanceof BufferedChannelIterator) {
            Intrinsics.checkNotNull(obj, "");
            return ((BufferedChannelIterator) obj).IsEnabledMessage(e);
        }
        if (obj instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(obj, "");
            CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
            Function1<E, Unit> function12 = this.Messages_gKt;
            return BufferedChannelKt.ColorUtilsCompanion(cancellableContinuation, e, function12 != null ? OnUndeliveredElementKt.ColorUtilsCompanion(function12, e, cancellableContinuation.getColorUtilsCompanion()) : null);
        }
        StringBuilder sb = new StringBuilder("Unexpected receiver type: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ <E> java.lang.Object ColorUtils(kotlinx.coroutines.channels.BufferedChannel<E> r13, kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.ChannelResult<? extends E>> r14) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.ColorUtils(kotlinx.coroutines.channels.BufferedChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlinx.coroutines.channels.ChannelSegment<E> r21, int r22, long r23, kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.ChannelResult<? extends E>> r25) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.IsEnabledMessageCompanion(kotlinx.coroutines.channels.ChannelSegment, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object ICustomTabsCallback() {
        long j = ToggleMessage.get(this);
        long j2 = IsEnabledMessageCompanion.get(this);
        if (IsEnabledMessage(j2, true)) {
            ChannelResult.Companion companion = ChannelResult.INSTANCE;
            return ChannelResult.Companion.ColorUtils((Throwable) FlutterError.get(this));
        }
        if (j >= (j2 & 1152921504606846975L)) {
            ChannelResult.Companion companion2 = ChannelResult.INSTANCE;
            return ChannelResult.Companion.ColorUtilsCompanion();
        }
        Symbol symbol = BufferedChannelKt.WakelockPlusApi;
        ChannelSegment<E> channelSegment = (ChannelSegment) ToggleMessageCompanion.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
            if (IsEnabledMessage(atomicLongFieldUpdater.get(this), true)) {
                ChannelResult.Companion companion3 = ChannelResult.INSTANCE;
                return ChannelResult.Companion.ColorUtils((Throwable) FlutterError.get(this));
            }
            long andIncrement = ToggleMessage.getAndIncrement(this);
            long j3 = andIncrement / ((long) BufferedChannelKt.ColorUtils);
            int i = (int) (andIncrement % ((long) BufferedChannelKt.ColorUtils));
            if (channelSegment.Messages_gKt != j3) {
                ChannelSegment<E> channelSegmentIsEnabledMessage = IsEnabledMessage(j3, channelSegment);
                if (channelSegmentIsEnabledMessage != null) {
                    channelSegment = channelSegmentIsEnabledMessage;
                } else {
                    continue;
                }
            }
            Object objColorUtilsCompanion = ColorUtilsCompanion(channelSegment, i, andIncrement, symbol);
            if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                IsEnabledMessageCompanion(andIncrement);
                if (Segment.ColorUtils.incrementAndGet(channelSegment) == channelSegment.IsEnabledMessage()) {
                    channelSegment.FlutterError();
                }
                ChannelResult.Companion companion4 = ChannelResult.INSTANCE;
                return ChannelResult.Companion.ColorUtilsCompanion();
            }
            if (objColorUtilsCompanion != BufferedChannelKt.WakelockPlusApiCompanion) {
                if (objColorUtilsCompanion == BufferedChannelKt._CREATION) {
                    throw new IllegalStateException("unexpected".toString());
                }
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                ChannelResult.Companion companion5 = ChannelResult.INSTANCE;
                return ChannelResult.Companion.ColorUtils(objColorUtilsCompanion);
            }
            if (andIncrement < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
            }
        }
    }

    protected final void ColorUtils(long j) {
        UndeliveredElementException undeliveredElementExceptionIsEnabledMessageCompanion;
        if (DebugKt.IsEnabledMessage() && !WakelockPlusApiCompanioncodec2()) {
            throw new AssertionError();
        }
        ChannelSegment<E> channelSegment = (ChannelSegment) ToggleMessageCompanion.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ToggleMessage;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.WakelockPlusApiCompanioncodec2) + j2, ColorUtils.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, j2 + 1)) {
                long j3 = j2 / ((long) BufferedChannelKt.ColorUtils);
                int i = (int) (j2 % ((long) BufferedChannelKt.ColorUtils));
                if (channelSegment.Messages_gKt != j3) {
                    ChannelSegment<E> channelSegmentIsEnabledMessage = IsEnabledMessage(j3, channelSegment);
                    if (channelSegmentIsEnabledMessage != null) {
                        channelSegment = channelSegmentIsEnabledMessage;
                    } else {
                        continue;
                    }
                }
                Object objColorUtilsCompanion = ColorUtilsCompanion(channelSegment, i, j2, null);
                if (objColorUtilsCompanion != BufferedChannelKt.WakelockPlusApiCompanion) {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                    Function1<E, Unit> function1 = this.Messages_gKt;
                    if (function1 != null && (undeliveredElementExceptionIsEnabledMessageCompanion = OnUndeliveredElementKt.IsEnabledMessageCompanion(function1, objColorUtilsCompanion, null)) != null) {
                        throw undeliveredElementExceptionIsEnabledMessageCompanion;
                    }
                } else if (j2 < (IsEnabledMessageCompanion.get(this) & 1152921504606846975L)) {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ColorUtilsCompanion(ChannelSegment<E> channelSegment, int i, long j, Object obj) {
        int i2 = i * 2;
        int i3 = i2 + 1;
        Object obj2 = channelSegment.FlutterError.get(i3);
        if (obj2 == null) {
            if (j >= (IsEnabledMessageCompanion.get(this) & 1152921504606846975L)) {
                if (obj != null) {
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, obj2, obj)) {
                        IsEnabledMessageCompanion();
                        return BufferedChannelKt.ICustomTabsCallback;
                    }
                } else {
                    return BufferedChannelKt._CREATION;
                }
            }
        } else if (obj2 == BufferedChannelKt.IsEnabledMessageCompanion) {
            if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, obj2, BufferedChannelKt.ToggleMessageCompanion)) {
                IsEnabledMessageCompanion();
                Object obj3 = channelSegment.FlutterError.get(i2);
                channelSegment.FlutterError.lazySet(i2, null);
                return obj3;
            }
        }
        return IsEnabledMessageCompanion(channelSegment, i, j, obj);
    }

    private final Object IsEnabledMessageCompanion(ChannelSegment<E> channelSegment, int i, long j, Object obj) {
        while (true) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            Object obj2 = channelSegment.FlutterError.get(i3);
            if (obj2 == null || obj2 == BufferedChannelKt.WakelockPlusApiCodec) {
                if (j < (IsEnabledMessageCompanion.get(this) & 1152921504606846975L)) {
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, obj2, BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
                        IsEnabledMessageCompanion();
                        return BufferedChannelKt.WakelockPlusApiCompanion;
                    }
                } else if (obj != null) {
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, obj2, obj)) {
                        IsEnabledMessageCompanion();
                        return BufferedChannelKt.ICustomTabsCallback;
                    }
                } else {
                    return BufferedChannelKt._CREATION;
                }
            } else {
                if (obj2 != BufferedChannelKt.IsEnabledMessageCompanion) {
                    if (obj2 != BufferedChannelKt.Messages_gKt && obj2 != BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                        if (obj2 == BufferedChannelKt._BOUNDARY()) {
                            IsEnabledMessageCompanion();
                            return BufferedChannelKt.WakelockPlusApiCompanion;
                        }
                        if (obj2 != BufferedChannelKt._BOUNDARY) {
                            if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, obj2, BufferedChannelKt.CoroutineDebuggingKt)) {
                                boolean z = obj2 instanceof WaiterEB;
                                if (z) {
                                    obj2 = ((WaiterEB) obj2).ColorUtils;
                                }
                                if (!FlutterError(obj2, channelSegment, i)) {
                                    channelSegment.FlutterError.set(i3, BufferedChannelKt.Messages_gKt);
                                    if (Segment.ColorUtils.incrementAndGet(channelSegment) == channelSegment.IsEnabledMessage()) {
                                        channelSegment.FlutterError();
                                    }
                                    if (z) {
                                        IsEnabledMessageCompanion();
                                    }
                                    return BufferedChannelKt.WakelockPlusApiCompanion;
                                }
                                channelSegment.FlutterError.set(i3, BufferedChannelKt.ToggleMessageCompanion);
                                IsEnabledMessageCompanion();
                                Object obj3 = channelSegment.FlutterError.get(i2);
                                channelSegment.FlutterError.lazySet(i2, null);
                                return obj3;
                            }
                        } else {
                            continue;
                        }
                    }
                    return BufferedChannelKt.WakelockPlusApiCompanion;
                }
                if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, obj2, BufferedChannelKt.ToggleMessageCompanion)) {
                    IsEnabledMessageCompanion();
                    Object obj4 = channelSegment.FlutterError.get(i2);
                    channelSegment.FlutterError.lazySet(i2, null);
                    return obj4;
                }
            }
        }
    }

    private final boolean FlutterError(Object obj, ChannelSegment<E> channelSegment, int i) {
        if (obj instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(obj, "");
            return BufferedChannelKt.IsEnabledMessage((CancellableContinuation) obj, Unit.INSTANCE);
        }
        if (obj instanceof SelectInstance) {
            Intrinsics.checkNotNull(obj, "");
            TrySelectDetailedResult trySelectDetailedResultIsEnabledMessageCompanion = SelectKt.IsEnabledMessageCompanion(((SelectImplementation) obj).FlutterError(this, Unit.INSTANCE));
            if (trySelectDetailedResultIsEnabledMessageCompanion == TrySelectDetailedResult.REREGISTER) {
                channelSegment.FlutterError.lazySet(i * 2, null);
            }
            return trySelectDetailedResultIsEnabledMessageCompanion == TrySelectDetailedResult.SUCCESSFUL;
        }
        if (obj instanceof SendBroadcast) {
            return BufferedChannelKt.IsEnabledMessage(((SendBroadcast) obj).ColorUtilsCompanion, Boolean.TRUE);
        }
        StringBuilder sb = new StringBuilder("Unexpected waiter: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    private final void IsEnabledMessage(long j) {
        if ((WakelockPlusApi.addAndGet(this, j) & Longs.MAX_POWER_OF_TWO) != 0) {
            while ((WakelockPlusApi.get(this) & Longs.MAX_POWER_OF_TWO) != 0) {
            }
        }
    }

    public final void IsEnabledMessageCompanion(long j) {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        if (ICustomTabsCallbackStub()) {
            return;
        }
        while (ColorUtils.get(this) <= j) {
        }
        int i = BufferedChannelKt.ToggleMessage;
        for (int i2 = 0; i2 < i; i2++) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = ColorUtils;
            long j4 = atomicLongFieldUpdater2.get(this);
            if (j4 == (DurationKt.MAX_MILLIS & WakelockPlusApi.get(this)) && j4 == atomicLongFieldUpdater2.get(this)) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater3 = WakelockPlusApi;
        do {
            j2 = atomicLongFieldUpdater3.get(this);
        } while (!atomicLongFieldUpdater3.compareAndSet(this, j2, BufferedChannelKt.ColorUtilsCompanion(j2 & DurationKt.MAX_MILLIS, true)));
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater4 = ColorUtils;
            long j5 = atomicLongFieldUpdater4.get(this);
            atomicLongFieldUpdater = WakelockPlusApi;
            long j6 = atomicLongFieldUpdater.get(this);
            long j7 = j6 & DurationKt.MAX_MILLIS;
            boolean z = (Longs.MAX_POWER_OF_TWO & j6) != 0;
            if (j5 == j7 && j5 == atomicLongFieldUpdater4.get(this)) {
                break;
            } else if (!z) {
                atomicLongFieldUpdater.compareAndSet(this, j6, BufferedChannelKt.ColorUtilsCompanion(j7, true));
            }
        }
        do {
            j3 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, BufferedChannelKt.ColorUtilsCompanion(j3 & DurationKt.MAX_MILLIS, false)));
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final SelectClause2<E, BufferedChannel<E>> IsEnabledMessage() {
        BufferedChannel$onSend$1 bufferedChannel$onSend$1 = BufferedChannel$onSend$1.ColorUtilsCompanion;
        Intrinsics.checkNotNull(bufferedChannel$onSend$1, "");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onSend$1, 3);
        BufferedChannel$onSend$2 bufferedChannel$onSend$2 = BufferedChannel$onSend$2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bufferedChannel$onSend$2, "");
        return new SelectClause2Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onSend$2, 3), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1<E> ToggleMessage() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.IsEnabledMessage;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$1, "");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$1, 3);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$2, "");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$2, 3), this.ArtificialStackFrames);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1<ChannelResult<E>> WakelockPlusApiCompanion() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.ColorUtilsCompanion;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$1, "");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.ColorUtils;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$2, "");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$2, 3), this.ArtificialStackFrames);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final ChannelIterator<E> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return new BufferedChannelIterator();
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0005H\u0096Bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000e\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u0014J\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;", "Lkotlinx/coroutines/channels/ChannelIterator;", "Lkotlinx/coroutines/Waiter;", "<init>", "(Lkotlinx/coroutines/channels/BufferedChannel;)V", "", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ChannelSegment;", "p0", "", "p1", "", "p2", "IsEnabledMessage", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Segment;", "", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/internal/Segment;I)V", "()Ljava/lang/Object;", "(Ljava/lang/Object;)Z", "FlutterError", "()V", "Lkotlinx/coroutines/CancellableContinuationImpl;", "Lkotlinx/coroutines/CancellableContinuationImpl;", "", "Ljava/lang/Object;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class BufferedChannelIterator implements ChannelIterator<E>, Waiter {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private CancellableContinuationImpl<? super Boolean> FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private Object ColorUtilsCompanion = BufferedChannelKt.WakelockPlusApiCompanioncodec2;

        public BufferedChannelIterator() {
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        public final /* synthetic */ Object IsEnabledMessageCompanion(Continuation continuation) {
            return ChannelIterator.DefaultImpls.IsEnabledMessageCompanion(this, continuation);
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public final Object ColorUtils(Continuation<? super Boolean> continuation) throws Throwable {
            ChannelSegment<E> channelSegment;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            ChannelSegment<E> channelSegment2 = (ChannelSegment) BufferedChannel.ToggleMessageCompanion.get(bufferedChannel);
            while (!bufferedChannel.ArtificialStackFrames()) {
                long andIncrement = BufferedChannel.ToggleMessage.getAndIncrement(bufferedChannel);
                long j = andIncrement / ((long) BufferedChannelKt.ColorUtils);
                int i = (int) (andIncrement % ((long) BufferedChannelKt.ColorUtils));
                if (channelSegment2.Messages_gKt != j) {
                    ChannelSegment<E> channelSegmentIsEnabledMessage = bufferedChannel.IsEnabledMessage(j, channelSegment2);
                    if (channelSegmentIsEnabledMessage != null) {
                        channelSegment = channelSegmentIsEnabledMessage;
                    } else {
                        continue;
                    }
                } else {
                    channelSegment = channelSegment2;
                }
                Object objColorUtilsCompanion = bufferedChannel.ColorUtilsCompanion(channelSegment, i, andIncrement, null);
                if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                    throw new IllegalStateException("unreachable".toString());
                }
                if (objColorUtilsCompanion != BufferedChannelKt.WakelockPlusApiCompanion) {
                    if (objColorUtilsCompanion == BufferedChannelKt._CREATION) {
                        return IsEnabledMessage(channelSegment, i, andIncrement, continuation);
                    }
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                    this.ColorUtilsCompanion = objColorUtilsCompanion;
                    return Boxing.boxBoolean(true);
                }
                if (andIncrement < (BufferedChannel.IsEnabledMessageCompanion.get(bufferedChannel) & 1152921504606846975L)) {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                }
                channelSegment2 = channelSegment;
            }
            this.ColorUtilsCompanion = BufferedChannelKt._BOUNDARY();
            Throwable th = (Throwable) BufferedChannel.FlutterError.get(BufferedChannel.this);
            if (th == null) {
                return Boxing.boxBoolean(false);
            }
            throw StackTraceRecoveryKt.IsEnabledMessageCompanion(th);
        }

        @Override // kotlinx.coroutines.Waiter
        public final void IsEnabledMessageCompanion(Segment<?> p0, int p1) {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.FlutterError;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.IsEnabledMessageCompanion(p0, p1);
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public final E IsEnabledMessage() throws Throwable {
            E e = (E) this.ColorUtilsCompanion;
            if (e == BufferedChannelKt.WakelockPlusApiCompanioncodec2) {
                throw new IllegalStateException("`hasNext()` has not been invoked".toString());
            }
            this.ColorUtilsCompanion = BufferedChannelKt.WakelockPlusApiCompanioncodec2;
            if (e != BufferedChannelKt._BOUNDARY()) {
                return e;
            }
            throw StackTraceRecoveryKt.IsEnabledMessageCompanion(BufferedChannel.IsEnabledMessage((BufferedChannel) BufferedChannel.this));
        }

        public final boolean IsEnabledMessage(E p0) {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.FlutterError;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.FlutterError = null;
            this.ColorUtilsCompanion = p0;
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl2 = cancellableContinuationImpl;
            Function1<E, Unit> function1 = BufferedChannel.this.Messages_gKt;
            return BufferedChannelKt.ColorUtilsCompanion(cancellableContinuationImpl2, Boolean.TRUE, function1 != null ? OnUndeliveredElementKt.ColorUtilsCompanion(function1, p0, cancellableContinuationImpl.getColorUtilsCompanion()) : null);
        }

        public final void FlutterError() {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.FlutterError;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.FlutterError = null;
            this.ColorUtilsCompanion = BufferedChannelKt._BOUNDARY();
            Throwable thColorUtilsCompanion = (Throwable) BufferedChannel.FlutterError.get(BufferedChannel.this);
            if (thColorUtilsCompanion == null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m1872constructorimpl(Boolean.FALSE));
                return;
            }
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl2 = cancellableContinuationImpl;
            if (DebugKt.ColorUtilsCompanion() && (cancellableContinuationImpl2 instanceof CoroutineStackFrame)) {
                thColorUtilsCompanion = StackTraceRecoveryKt.ColorUtilsCompanion(thColorUtilsCompanion, cancellableContinuationImpl2);
            }
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(thColorUtilsCompanion)));
        }

        private final Object IsEnabledMessage(ChannelSegment<E> channelSegment, int i, long j, Continuation<? super Boolean> continuation) {
            Boolean boolBoxBoolean;
            Function1<E, Unit> function1;
            CoroutineContext colorUtilsCompanion;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImplColorUtils = CancellableContinuationKt.ColorUtils(IntrinsicsKt.intercepted(continuation));
            try {
                this.FlutterError = cancellableContinuationImplColorUtils;
                Object objColorUtilsCompanion = bufferedChannel.ColorUtilsCompanion(channelSegment, i, j, this);
                if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                    BufferedChannel.ColorUtils(bufferedChannel, this, channelSegment, i);
                } else {
                    Function1<Throwable, Unit> function1ColorUtilsCompanion = null;
                    if (objColorUtilsCompanion == BufferedChannelKt.WakelockPlusApiCompanion) {
                        if (j < (BufferedChannel.IsEnabledMessageCompanion.get(bufferedChannel) & 1152921504606846975L)) {
                            ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                        }
                        ChannelSegment channelSegment2 = (ChannelSegment) BufferedChannel.ToggleMessageCompanion.get(bufferedChannel);
                        while (true) {
                            if (!bufferedChannel.ArtificialStackFrames()) {
                                long andIncrement = BufferedChannel.ToggleMessage.getAndIncrement(bufferedChannel);
                                long j2 = andIncrement / ((long) BufferedChannelKt.ColorUtils);
                                int i2 = (int) (andIncrement % ((long) BufferedChannelKt.ColorUtils));
                                if (channelSegment2.Messages_gKt != j2) {
                                    ChannelSegment channelSegmentIsEnabledMessage = bufferedChannel.IsEnabledMessage(j2, channelSegment2);
                                    if (channelSegmentIsEnabledMessage != null) {
                                        channelSegment2 = channelSegmentIsEnabledMessage;
                                    } else {
                                        continue;
                                    }
                                }
                                objColorUtilsCompanion = bufferedChannel.ColorUtilsCompanion(channelSegment2, i2, andIncrement, this);
                                if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                                    BufferedChannelIterator bufferedChannelIterator = this;
                                    BufferedChannel.ColorUtils(bufferedChannel, this, channelSegment2, i2);
                                    break;
                                }
                                if (objColorUtilsCompanion == BufferedChannelKt.WakelockPlusApiCompanion) {
                                    if (andIncrement < (BufferedChannel.IsEnabledMessageCompanion.get(bufferedChannel) & 1152921504606846975L)) {
                                        ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment2, null);
                                    }
                                } else {
                                    if (objColorUtilsCompanion == BufferedChannelKt._CREATION) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment2, null);
                                    this.ColorUtilsCompanion = objColorUtilsCompanion;
                                    this.FlutterError = null;
                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                    function1 = bufferedChannel.Messages_gKt;
                                    if (function1 != null) {
                                        colorUtilsCompanion = cancellableContinuationImplColorUtils.getColorUtilsCompanion();
                                    }
                                }
                            } else {
                                CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.FlutterError;
                                Intrinsics.checkNotNull(cancellableContinuationImpl);
                                this.FlutterError = null;
                                this.ColorUtilsCompanion = BufferedChannelKt._BOUNDARY();
                                Throwable thColorUtilsCompanion = (Throwable) BufferedChannel.FlutterError.get(BufferedChannel.this);
                                if (thColorUtilsCompanion == null) {
                                    Result.Companion companion = Result.INSTANCE;
                                    cancellableContinuationImpl.resumeWith(Result.m1872constructorimpl(Boolean.FALSE));
                                } else {
                                    CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl2 = cancellableContinuationImpl;
                                    if (DebugKt.ColorUtilsCompanion() && (cancellableContinuationImpl2 instanceof CoroutineStackFrame)) {
                                        thColorUtilsCompanion = StackTraceRecoveryKt.ColorUtilsCompanion(thColorUtilsCompanion, cancellableContinuationImpl2);
                                    }
                                    Result.Companion companion2 = Result.INSTANCE;
                                    cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(thColorUtilsCompanion)));
                                }
                            }
                        }
                    } else {
                        ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                        this.ColorUtilsCompanion = objColorUtilsCompanion;
                        this.FlutterError = null;
                        boolBoxBoolean = Boxing.boxBoolean(true);
                        function1 = bufferedChannel.Messages_gKt;
                        if (function1 != null) {
                            colorUtilsCompanion = cancellableContinuationImplColorUtils.getColorUtilsCompanion();
                            function1ColorUtilsCompanion = OnUndeliveredElementKt.ColorUtilsCompanion(function1, objColorUtilsCompanion, colorUtilsCompanion);
                        }
                        cancellableContinuationImplColorUtils.IsEnabledMessageCompanion(boolBoxBoolean, cancellableContinuationImplColorUtils.IsEnabledMessageCompanion, function1ColorUtilsCompanion);
                    }
                }
                Object objToggleMessageCompanion = cancellableContinuationImplColorUtils.ToggleMessageCompanion();
                if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objToggleMessageCompanion;
            } catch (Throwable th) {
                cancellableContinuationImplColorUtils.ToggleMessage();
                throw th;
            }
        }
    }

    protected final Throwable Messages_gKt() {
        Throwable th = (Throwable) FlutterError.get(this);
        return th == null ? new ClosedSendChannelException("Channel was closed") : th;
    }

    private final Throwable ICustomTabsCallbackStubProxy() {
        Throwable th = (Throwable) FlutterError.get(this);
        return th == null ? new ClosedReceiveChannelException("Channel was closed") : th;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean ColorUtilsCompanion(Throwable th) {
        return ColorUtils(th, false);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(CancellationException cause) {
        ColorUtils(cause);
    }

    public boolean ColorUtils(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return ColorUtils(th, true);
    }

    private boolean ColorUtils(Throwable th, boolean z) {
        long j;
        if (z) {
            ICustomTabsServiceDefault();
        }
        boolean zIsEnabledMessage = AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(FlutterError, this, BufferedChannelKt.ArtificialStackFrames, th);
        if (z) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
            do {
                j = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j, BufferedChannelKt.FlutterError(1152921504606846975L & j, 3)));
        } else {
            ICustomTabsCallback_Parcel();
        }
        W_();
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        if (zIsEnabledMessage) {
            ICustomTabsService();
        }
        return zIsEnabledMessage;
    }

    private final void ICustomTabsService() {
        Object obj;
        Symbol symbol;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                symbol = BufferedChannelKt.IsEnabledMessage;
            } else {
                symbol = BufferedChannelKt.ColorUtilsCompanion;
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, obj, symbol));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke((Throwable) FlutterError.get(this));
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final void ColorUtilsCompanion(Function1<? super Throwable, Unit> function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
        if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, null, function1)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.ColorUtilsCompanion) {
                if (obj == BufferedChannelKt.IsEnabledMessage) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                StringBuilder sb = new StringBuilder("Another handler is already registered: ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(IsEnabledMessage, this, BufferedChannelKt.ColorUtilsCompanion, BufferedChannelKt.IsEnabledMessage));
        function1.invoke((Throwable) FlutterError.get(this));
    }

    private final void ICustomTabsCallback_Parcel() {
        long j;
        long jFlutterError;
        AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
        do {
            j = atomicLongFieldUpdater.get(this);
            int i = (int) (j >> 60);
            if (i == 0) {
                jFlutterError = BufferedChannelKt.FlutterError(j & 1152921504606846975L, 2);
            } else if (i != 1) {
                return;
            } else {
                jFlutterError = BufferedChannelKt.FlutterError(j & 1152921504606846975L, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, jFlutterError));
    }

    private final void ICustomTabsServiceDefault() {
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
        do {
            j = atomicLongFieldUpdater.get(this);
            if (((int) (j >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, BufferedChannelKt.FlutterError(1152921504606846975L & j, 1)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        r1 = (kotlinx.coroutines.channels.ChannelSegment) ((kotlinx.coroutines.internal.ConcurrentLinkedListNode) kotlinx.coroutines.internal.ConcurrentLinkedListNode.IsEnabledMessage.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final kotlinx.coroutines.channels.ChannelSegment<E> FlutterError(long r14) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.FlutterError(long):kotlinx.coroutines.channels.ChannelSegment");
    }

    private final void IsEnabledMessageCompanion(Waiter waiter, boolean z) {
        ClosedSendChannelException closedSendChannelException;
        if (!(waiter instanceof SendBroadcast)) {
            if (waiter instanceof CancellableContinuation) {
                Continuation continuation = (Continuation) waiter;
                Result.Companion companion = Result.INSTANCE;
                if (z) {
                    closedSendChannelException = ICustomTabsCallbackStubProxy();
                } else {
                    closedSendChannelException = (Throwable) FlutterError.get(this);
                    if (closedSendChannelException == null) {
                        closedSendChannelException = new ClosedSendChannelException("Channel was closed");
                    }
                }
                continuation.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(closedSendChannelException)));
                return;
            }
            if (waiter instanceof ReceiveCatching) {
                CancellableContinuationImpl<ChannelResult<? extends E>> cancellableContinuationImpl = ((ReceiveCatching) waiter).IsEnabledMessage;
                Result.Companion companion2 = Result.INSTANCE;
                ChannelResult.Companion companion3 = ChannelResult.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m1872constructorimpl(ChannelResult.IsEnabledMessage(ChannelResult.Companion.ColorUtils((Throwable) FlutterError.get(this)))));
                return;
            }
            if (waiter instanceof BufferedChannelIterator) {
                ((BufferedChannelIterator) waiter).FlutterError();
                return;
            } else if (waiter instanceof SelectInstance) {
                ((SelectInstance) waiter).ColorUtilsCompanion(this, BufferedChannelKt._BOUNDARY());
                return;
            } else {
                StringBuilder sb = new StringBuilder("Unexpected waiter: ");
                sb.append(waiter);
                throw new IllegalStateException(sb.toString().toString());
            }
        }
        CancellableContinuation<Boolean> cancellableContinuation = ((SendBroadcast) waiter).ColorUtilsCompanion;
        Result.Companion companion4 = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m1872constructorimpl(Boolean.FALSE));
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean W_() {
        return IsEnabledMessage(IsEnabledMessageCompanion.get(this), false);
    }

    public final boolean ArtificialStackFrames() {
        return IsEnabledMessage(IsEnabledMessageCompanion.get(this), true);
    }

    public final boolean WakelockPlusApiCodec() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ToggleMessageCompanion;
            ChannelSegment<E> channelSegmentIsEnabledMessage = (ChannelSegment) atomicReferenceFieldUpdater.get(this);
            AtomicLongFieldUpdater atomicLongFieldUpdater = ToggleMessage;
            long j = atomicLongFieldUpdater.get(this);
            if ((IsEnabledMessageCompanion.get(this) & 1152921504606846975L) <= j) {
                return false;
            }
            long j2 = j / ((long) BufferedChannelKt.ColorUtils);
            if (channelSegmentIsEnabledMessage.Messages_gKt == j2 || (channelSegmentIsEnabledMessage = IsEnabledMessage(j2, channelSegmentIsEnabledMessage)) != null) {
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegmentIsEnabledMessage, null);
                if (IsEnabledMessageCompanion(channelSegmentIsEnabledMessage, (int) (j % ((long) BufferedChannelKt.ColorUtils)), j)) {
                    return true;
                }
                atomicLongFieldUpdater.compareAndSet(this, j, j + 1);
            } else if (((ChannelSegment) atomicReferenceFieldUpdater.get(this)).Messages_gKt < j2) {
                return false;
            }
        }
    }

    private final boolean IsEnabledMessageCompanion(ChannelSegment<E> channelSegment, int i, long j) {
        int i2;
        Object obj;
        do {
            i2 = (i * 2) + 1;
            obj = channelSegment.FlutterError.get(i2);
            if (obj != null && obj != BufferedChannelKt.WakelockPlusApiCodec) {
                if (obj == BufferedChannelKt.IsEnabledMessageCompanion) {
                    return true;
                }
                if (obj == BufferedChannelKt.Messages_gKt || obj == BufferedChannelKt._BOUNDARY() || obj == BufferedChannelKt.ToggleMessageCompanion || obj == BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    return false;
                }
                if (obj == BufferedChannelKt._BOUNDARY) {
                    return true;
                }
                return obj != BufferedChannelKt.CoroutineDebuggingKt && j == ToggleMessage.get(this);
            }
        } while (!Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i2, obj, BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda1));
        IsEnabledMessageCompanion();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChannelSegment<E> IsEnabledMessage(long j, ChannelSegment<E> channelSegment) {
        Object objColorUtils;
        long j2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ToggleMessageCompanion;
        Function2 function2 = (Function2) BufferedChannelKt.ICustomTabsCallback();
        loop0: while (true) {
            objColorUtils = ConcurrentLinkedListKt.ColorUtils(channelSegment, j, function2);
            if (SegmentOrClosed.ColorUtilsCompanion(objColorUtils)) {
                break;
            }
            Segment segmentIsEnabledMessageCompanion = SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
            while (true) {
                Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                if (segment.Messages_gKt >= segmentIsEnabledMessageCompanion.Messages_gKt) {
                    break loop0;
                }
                if (segmentIsEnabledMessageCompanion.ColorUtilsCompanion()) {
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, segment, segmentIsEnabledMessageCompanion)) {
                        if (Segment.ColorUtils.addAndGet(segment, -65536) == segment.IsEnabledMessage() && !segment.IsEnabledMessageCompanion()) {
                            segment.FlutterError();
                        }
                    } else if (Segment.ColorUtils.addAndGet(segmentIsEnabledMessageCompanion, -65536) == segmentIsEnabledMessageCompanion.IsEnabledMessage() && !segmentIsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
                        segmentIsEnabledMessageCompanion.FlutterError();
                    }
                }
            }
        }
        if (!SegmentOrClosed.ColorUtilsCompanion(objColorUtils)) {
            ChannelSegment<E> channelSegment2 = (ChannelSegment) SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
            AtomicLongFieldUpdater atomicLongFieldUpdater = ColorUtils;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j3 != 0 && j3 != Long.MAX_VALUE && j <= atomicLongFieldUpdater.get(this) / ((long) BufferedChannelKt.ColorUtils)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = ColorUtilsCompanion;
                while (true) {
                    Segment segment2 = (Segment) atomicReferenceFieldUpdater2.get(this);
                    ChannelSegment<E> channelSegment3 = channelSegment2;
                    if (segment2.Messages_gKt >= channelSegment3.Messages_gKt || !channelSegment3.ColorUtilsCompanion()) {
                        break;
                    }
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater2, this, segment2, channelSegment3)) {
                        if (Segment.ColorUtils.addAndGet(segment2, -65536) == segment2.IsEnabledMessage() && !segment2.IsEnabledMessageCompanion()) {
                            segment2.FlutterError();
                        }
                    } else if (Segment.ColorUtils.addAndGet(channelSegment3, -65536) == channelSegment3.IsEnabledMessage() && !channelSegment3.IsEnabledMessageCompanion()) {
                        channelSegment3.FlutterError();
                    }
                }
            }
            if (channelSegment2.Messages_gKt > j) {
                long j4 = channelSegment2.Messages_gKt * ((long) BufferedChannelKt.ColorUtils);
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = ToggleMessage;
                do {
                    j2 = atomicLongFieldUpdater2.get(this);
                    if (j2 >= j4) {
                        break;
                    }
                } while (!ToggleMessage.compareAndSet(this, j2, j4));
                if (channelSegment2.Messages_gKt * ((long) BufferedChannelKt.ColorUtils) >= (IsEnabledMessageCompanion.get(this) & 1152921504606846975L)) {
                    return null;
                }
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment2, null);
                return null;
            }
            if (!DebugKt.IsEnabledMessage() || channelSegment2.Messages_gKt == j) {
                return channelSegment2;
            }
            throw new AssertionError();
        }
        W_();
        if (channelSegment.Messages_gKt * ((long) BufferedChannelKt.ColorUtils) >= (IsEnabledMessageCompanion.get(this) & 1152921504606846975L)) {
            return null;
        }
        ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x001c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(long r7, kotlinx.coroutines.channels.ChannelSegment<E> r9) {
        /*
            r6 = this;
        L0:
            long r0 = r9.Messages_gKt
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            r1 = 0
            if (r0 >= 0) goto L1c
            java.lang.Object r0 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.ColorUtils(r9)
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.IsEnabledMessage()
            if (r0 != r2) goto L13
            r0 = r1
            goto L15
        L13:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r0
        L15:
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            if (r0 != 0) goto L1a
            goto L1c
        L1a:
            r9 = r0
            goto L0
        L1c:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = kotlinx.coroutines.internal.Segment.ColorUtils
            int r7 = r7.get(r9)
            int r8 = r9.IsEnabledMessage()
            if (r7 != r8) goto L4d
            java.lang.Object r7 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.ColorUtils(r9)
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.IsEnabledMessage()
            if (r7 != r8) goto L34
            r7 = r1
            goto L36
        L34:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r7 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r7
        L36:
            if (r7 != 0) goto L39
            goto L4d
        L39:
            java.lang.Object r7 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.ColorUtils(r9)
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.IsEnabledMessage()
            if (r7 != r8) goto L45
            r7 = r1
            goto L47
        L45:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r7 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r7
        L47:
            kotlinx.coroutines.channels.ChannelSegment r7 = (kotlinx.coroutines.channels.ChannelSegment) r7
            if (r7 == 0) goto L4d
            r9 = r7
            goto L1c
        L4d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = kotlinx.coroutines.channels.BufferedChannel.ColorUtilsCompanion
        L4f:
            java.lang.Object r8 = r7.get(r6)
            kotlinx.coroutines.internal.Segment r8 = (kotlinx.coroutines.internal.Segment) r8
            long r2 = r8.Messages_gKt
            r0 = r9
            kotlinx.coroutines.internal.Segment r0 = (kotlinx.coroutines.internal.Segment) r0
            long r4 = r0.Messages_gKt
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L9a
            boolean r2 = r0.ColorUtilsCompanion()
            if (r2 == 0) goto L1c
            boolean r2 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r7, r6, r8, r0)
            r3 = -65536(0xffffffffffff0000, float:NaN)
            if (r2 == 0) goto L84
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = kotlinx.coroutines.internal.Segment.ColorUtils
            int r7 = r7.addAndGet(r8, r3)
            int r9 = r8.IsEnabledMessage()
            if (r7 != r9) goto L9a
            boolean r7 = r8.IsEnabledMessageCompanion()
            if (r7 != 0) goto L9a
            r8.FlutterError()
            goto L9a
        L84:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = kotlinx.coroutines.internal.Segment.ColorUtils
            int r8 = r8.addAndGet(r0, r3)
            int r2 = r0.IsEnabledMessage()
            if (r8 != r2) goto L4f
            boolean r8 = r0.IsEnabledMessageCompanion()
            if (r8 != 0) goto L4f
            r0.FlutterError()
            goto L4f
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.FlutterError(long, kotlinx.coroutines.channels.ChannelSegment):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x01dc, code lost:
    
        r2 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.ColorUtils(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e4, code lost:
    
        if (r2 != kotlinx.coroutines.internal.ConcurrentLinkedListKt.IsEnabledMessageCompanion) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e6, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e8, code lost:
    
        r2 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ea, code lost:
    
        r3 = (kotlinx.coroutines.channels.ChannelSegment) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ed, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.toString():java.lang.String");
    }

    private final Object IsEnabledMessageCompanion(E e, Continuation<? super Unit> continuation) {
        UndeliveredElementException undeliveredElementExceptionIsEnabledMessageCompanion;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        Function1<E, Unit> function1 = this.Messages_gKt;
        if (function1 != null && (undeliveredElementExceptionIsEnabledMessageCompanion = OnUndeliveredElementKt.IsEnabledMessageCompanion(function1, e, null)) != null) {
            UndeliveredElementException undeliveredElementExceptionColorUtilsCompanion = undeliveredElementExceptionIsEnabledMessageCompanion;
            ClosedSendChannelException closedSendChannelException = (Throwable) FlutterError.get(this);
            if (closedSendChannelException == null) {
                closedSendChannelException = new ClosedSendChannelException("Channel was closed");
            }
            ExceptionsKt.addSuppressed(undeliveredElementExceptionColorUtilsCompanion, closedSendChannelException);
            CancellableContinuationImpl cancellableContinuationImpl3 = cancellableContinuationImpl2;
            Result.Companion companion = Result.INSTANCE;
            if (DebugKt.ColorUtilsCompanion()) {
                undeliveredElementExceptionColorUtilsCompanion = StackTraceRecoveryKt.ColorUtilsCompanion(undeliveredElementExceptionColorUtilsCompanion, cancellableContinuationImpl3);
            }
            cancellableContinuationImpl3.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(undeliveredElementExceptionColorUtilsCompanion)));
        } else {
            CancellableContinuationImpl cancellableContinuationImpl4 = cancellableContinuationImpl2;
            ClosedSendChannelException closedSendChannelExceptionColorUtilsCompanion = (Throwable) FlutterError.get(this);
            if (closedSendChannelExceptionColorUtilsCompanion == null) {
                closedSendChannelExceptionColorUtilsCompanion = new ClosedSendChannelException("Channel was closed");
            }
            Result.Companion companion2 = Result.INSTANCE;
            if (DebugKt.ColorUtilsCompanion()) {
                closedSendChannelExceptionColorUtilsCompanion = StackTraceRecoveryKt.ColorUtilsCompanion(closedSendChannelExceptionColorUtilsCompanion, cancellableContinuationImpl4);
            }
            cancellableContinuationImpl4.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(closedSendChannelExceptionColorUtilsCompanion)));
        }
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object ColorUtils(kotlinx.coroutines.channels.ChannelSegment<E> r22, int r23, E r24, long r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.ColorUtils(kotlinx.coroutines.channels.ChannelSegment, int, java.lang.Object, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Object IsEnabledMessage(ChannelSegment<E> channelSegment, int i, long j, Continuation<? super E> continuation) {
        Function1<E, Unit> function1;
        CoroutineContext colorUtilsCompanion;
        CancellableContinuationImpl cancellableContinuationImplColorUtils = CancellableContinuationKt.ColorUtils(IntrinsicsKt.intercepted(continuation));
        try {
            Object objColorUtilsCompanion = ColorUtilsCompanion(channelSegment, i, j, cancellableContinuationImplColorUtils);
            if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                CoroutineDebuggingKt();
                cancellableContinuationImplColorUtils.IsEnabledMessageCompanion(channelSegment, i);
            } else {
                Function1<Throwable, Unit> function1ColorUtilsCompanion = null;
                function1ColorUtilsCompanion = null;
                if (objColorUtilsCompanion == BufferedChannelKt.WakelockPlusApiCompanion) {
                    if (j < (IsEnabledMessageCompanion.get(this) & 1152921504606846975L)) {
                        ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                    }
                    ChannelSegment<E> channelSegment2 = (ChannelSegment) ToggleMessageCompanion.get(this);
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
                        if (!IsEnabledMessage(atomicLongFieldUpdater.get(this), true)) {
                            long andIncrement = ToggleMessage.getAndIncrement(this);
                            long j2 = andIncrement / ((long) BufferedChannelKt.ColorUtils);
                            int i2 = (int) (andIncrement % ((long) BufferedChannelKt.ColorUtils));
                            if (channelSegment2.Messages_gKt != j2) {
                                ChannelSegment<E> channelSegmentIsEnabledMessage = IsEnabledMessage(j2, channelSegment2);
                                if (channelSegmentIsEnabledMessage != null) {
                                    channelSegment2 = channelSegmentIsEnabledMessage;
                                } else {
                                    continue;
                                }
                            }
                            objColorUtilsCompanion = ColorUtilsCompanion(channelSegment2, i2, andIncrement, cancellableContinuationImplColorUtils);
                            if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                                CancellableContinuationImpl cancellableContinuationImpl = cancellableContinuationImplColorUtils instanceof Waiter ? cancellableContinuationImplColorUtils : null;
                                if (cancellableContinuationImpl != null) {
                                    CoroutineDebuggingKt();
                                    cancellableContinuationImpl.IsEnabledMessageCompanion(channelSegment2, i2);
                                }
                            } else if (objColorUtilsCompanion == BufferedChannelKt.WakelockPlusApiCompanion) {
                                if (andIncrement < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment2, null);
                                }
                            } else {
                                if (objColorUtilsCompanion == BufferedChannelKt._CREATION) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment2, null);
                                function1 = this.Messages_gKt;
                                if (function1 != null) {
                                    colorUtilsCompanion = cancellableContinuationImplColorUtils.getColorUtilsCompanion();
                                }
                            }
                        } else {
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuationImplColorUtils.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(ICustomTabsCallbackStubProxy())));
                            break;
                        }
                    }
                    cancellableContinuationImplColorUtils.IsEnabledMessageCompanion(objColorUtilsCompanion, cancellableContinuationImplColorUtils.IsEnabledMessageCompanion, function1ColorUtilsCompanion);
                } else {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                    function1 = this.Messages_gKt;
                    if (function1 != null) {
                        colorUtilsCompanion = cancellableContinuationImplColorUtils.getColorUtilsCompanion();
                        function1ColorUtilsCompanion = OnUndeliveredElementKt.ColorUtilsCompanion(function1, objColorUtilsCompanion, colorUtilsCompanion);
                    }
                    cancellableContinuationImplColorUtils.IsEnabledMessageCompanion(objColorUtilsCompanion, cancellableContinuationImplColorUtils.IsEnabledMessageCompanion, function1ColorUtilsCompanion);
                }
            }
            Object objToggleMessageCompanion = cancellableContinuationImplColorUtils.ToggleMessageCompanion();
            if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objToggleMessageCompanion;
        } catch (Throwable th) {
            cancellableContinuationImplColorUtils.ToggleMessage();
            throw th;
        }
    }

    public static final /* synthetic */ Throwable IsEnabledMessage(BufferedChannel bufferedChannel) {
        Throwable th = (Throwable) FlutterError.get(bufferedChannel);
        return th == null ? new ClosedReceiveChannelException("Channel was closed") : th;
    }

    public static final /* synthetic */ void ColorUtils(BufferedChannel bufferedChannel, Waiter waiter, ChannelSegment channelSegment, int i) {
        bufferedChannel.CoroutineDebuggingKt();
        waiter.IsEnabledMessageCompanion(channelSegment, i);
    }

    public static final /* synthetic */ Object IsEnabledMessageCompanion(BufferedChannel bufferedChannel, Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt._BOUNDARY()) {
            return obj2;
        }
        Throwable th = (Throwable) FlutterError.get(bufferedChannel);
        if (th == null) {
            throw new ClosedReceiveChannelException("Channel was closed");
        }
        throw th;
    }

    public static final /* synthetic */ Object ColorUtilsCompanion(BufferedChannel bufferedChannel, Object obj, Object obj2) {
        Object objColorUtils;
        if (obj2 == BufferedChannelKt._BOUNDARY()) {
            ChannelResult.Companion companion = ChannelResult.INSTANCE;
            objColorUtils = ChannelResult.Companion.ColorUtils((Throwable) FlutterError.get(bufferedChannel));
        } else {
            ChannelResult.Companion companion2 = ChannelResult.INSTANCE;
            objColorUtils = ChannelResult.Companion.ColorUtils(obj2);
        }
        return ChannelResult.IsEnabledMessage(objColorUtils);
    }

    public static final /* synthetic */ Object IsEnabledMessage(BufferedChannel bufferedChannel, Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt._BOUNDARY()) {
            return obj2;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = FlutterError;
        if (((Throwable) atomicReferenceFieldUpdater.get(bufferedChannel)) == null) {
            return null;
        }
        Throwable th = (Throwable) atomicReferenceFieldUpdater.get(bufferedChannel);
        if (th == null) {
            throw new ClosedReceiveChannelException("Channel was closed");
        }
        throw th;
    }

    public static final /* synthetic */ Object FlutterError(BufferedChannel bufferedChannel, Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt._BOUNDARY()) {
            return bufferedChannel;
        }
        Throwable th = (Throwable) FlutterError.get(bufferedChannel);
        if (th == null) {
            throw new ClosedSendChannelException("Channel was closed");
        }
        throw th;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(BufferedChannel bufferedChannel, SelectInstance selectInstance, Object obj) {
        ChannelSegment<E> channelSegment = (ChannelSegment) ToggleMessageCompanion.get(bufferedChannel);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
            if (!bufferedChannel.IsEnabledMessage(atomicLongFieldUpdater.get(bufferedChannel), true)) {
                long andIncrement = ToggleMessage.getAndIncrement(bufferedChannel);
                long j = andIncrement / ((long) BufferedChannelKt.ColorUtils);
                int i = (int) (andIncrement % ((long) BufferedChannelKt.ColorUtils));
                if (channelSegment.Messages_gKt != j) {
                    ChannelSegment<E> channelSegmentIsEnabledMessage = bufferedChannel.IsEnabledMessage(j, channelSegment);
                    if (channelSegmentIsEnabledMessage != null) {
                        channelSegment = channelSegmentIsEnabledMessage;
                    } else {
                        continue;
                    }
                }
                Object objColorUtilsCompanion = bufferedChannel.ColorUtilsCompanion(channelSegment, i, andIncrement, selectInstance);
                if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                    Waiter waiter = selectInstance instanceof Waiter ? (Waiter) selectInstance : null;
                    if (waiter != null) {
                        bufferedChannel.CoroutineDebuggingKt();
                        waiter.IsEnabledMessageCompanion(channelSegment, i);
                        return;
                    }
                    return;
                }
                if (objColorUtilsCompanion != BufferedChannelKt.WakelockPlusApiCompanion) {
                    if (objColorUtilsCompanion == BufferedChannelKt._CREATION) {
                        throw new IllegalStateException("unexpected".toString());
                    }
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                    selectInstance.IsEnabledMessage(objColorUtilsCompanion);
                    return;
                }
                if (andIncrement < (atomicLongFieldUpdater.get(bufferedChannel) & 1152921504606846975L)) {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                }
            } else {
                selectInstance.IsEnabledMessage(BufferedChannelKt._BOUNDARY());
                return;
            }
        }
    }

    public static final /* synthetic */ int ColorUtils(BufferedChannel bufferedChannel, ChannelSegment channelSegment, int i, Object obj, long j, Object obj2, boolean z) {
        int i2 = i * 2;
        channelSegment.FlutterError.lazySet(i2, obj);
        if (!z) {
            int i3 = i2 + 1;
            Object obj3 = channelSegment.FlutterError.get(i3);
            if (obj3 == null) {
                if (bufferedChannel.ColorUtilsCompanion(j)) {
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, null, BufferedChannelKt.IsEnabledMessageCompanion)) {
                        return 1;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i3, null, obj2)) {
                        return 2;
                    }
                }
            } else if (obj3 instanceof Waiter) {
                channelSegment.FlutterError.lazySet(i2, null);
                if (!bufferedChannel.ColorUtilsCompanion(obj3, obj)) {
                    if (channelSegment.FlutterError.getAndSet(i3, BufferedChannelKt.WakelockPlusApi) != BufferedChannelKt.WakelockPlusApi) {
                        BufferedChannel<E> bufferedChannel2 = channelSegment.IsEnabledMessageCompanion;
                        Intrinsics.checkNotNull(bufferedChannel2);
                        bufferedChannel2.IsEnabledMessageCompanion((channelSegment.Messages_gKt * ((long) BufferedChannelKt.ColorUtils)) + ((long) i));
                        if (Segment.ColorUtils.incrementAndGet(channelSegment) == channelSegment.IsEnabledMessage()) {
                            channelSegment.FlutterError();
                        }
                    }
                    return 5;
                }
                channelSegment.FlutterError.set(i3, BufferedChannelKt.ToggleMessageCompanion);
                bufferedChannel._BOUNDARY();
                return 0;
            }
        }
        while (true) {
            int i4 = i2 + 1;
            Object obj4 = channelSegment.FlutterError.get(i4);
            if (obj4 == null) {
                if (bufferedChannel.ColorUtilsCompanion(j) && !z) {
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i4, null, BufferedChannelKt.IsEnabledMessageCompanion)) {
                        return 1;
                    }
                } else if (z) {
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i4, null, BufferedChannelKt.Messages_gKt)) {
                        if (Segment.ColorUtils.incrementAndGet(channelSegment) == channelSegment.IsEnabledMessage()) {
                            channelSegment.FlutterError();
                        }
                        return 4;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i4, null, obj2)) {
                        return 2;
                    }
                }
            } else if (obj4 == BufferedChannelKt.WakelockPlusApiCodec) {
                if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(channelSegment.FlutterError, i4, obj4, BufferedChannelKt.IsEnabledMessageCompanion)) {
                    return 1;
                }
            } else {
                if (obj4 == BufferedChannelKt.WakelockPlusApi) {
                    channelSegment.FlutterError.lazySet(i2, null);
                    return 5;
                }
                if (obj4 != BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    if (obj4 != BufferedChannelKt._BOUNDARY()) {
                        if (DebugKt.IsEnabledMessage() && !(obj4 instanceof Waiter) && !(obj4 instanceof WaiterEB)) {
                            throw new AssertionError();
                        }
                        channelSegment.FlutterError.lazySet(i2, null);
                        if (obj4 instanceof WaiterEB) {
                            obj4 = ((WaiterEB) obj4).ColorUtils;
                        }
                        if (!bufferedChannel.ColorUtilsCompanion(obj4, obj)) {
                            if (channelSegment.FlutterError.getAndSet(i4, BufferedChannelKt.WakelockPlusApi) != BufferedChannelKt.WakelockPlusApi) {
                                BufferedChannel<E> bufferedChannel3 = channelSegment.IsEnabledMessageCompanion;
                                Intrinsics.checkNotNull(bufferedChannel3);
                                bufferedChannel3.IsEnabledMessageCompanion((channelSegment.Messages_gKt * ((long) BufferedChannelKt.ColorUtils)) + ((long) i));
                                if (Segment.ColorUtils.incrementAndGet(channelSegment) == channelSegment.IsEnabledMessage()) {
                                    channelSegment.FlutterError();
                                }
                            }
                            return 5;
                        }
                        channelSegment.FlutterError.set(i4, BufferedChannelKt.ToggleMessageCompanion);
                        bufferedChannel._BOUNDARY();
                        return 0;
                    }
                    channelSegment.FlutterError.lazySet(i2, null);
                    bufferedChannel.W_();
                    return 4;
                }
                channelSegment.FlutterError.lazySet(i2, null);
                return 5;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0228, code lost:
    
        IsEnabledMessage(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022d, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion() {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.IsEnabledMessageCompanion():void");
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object FlutterError(Continuation<? super E> continuation) throws Throwable {
        ChannelSegment<E> channelSegment = (ChannelSegment) ToggleMessageCompanion.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessageCompanion;
            if (IsEnabledMessage(atomicLongFieldUpdater.get(this), true)) {
                throw StackTraceRecoveryKt.IsEnabledMessageCompanion(ICustomTabsCallbackStubProxy());
            }
            long andIncrement = ToggleMessage.getAndIncrement(this);
            long j = andIncrement / ((long) BufferedChannelKt.ColorUtils);
            int i = (int) (andIncrement % ((long) BufferedChannelKt.ColorUtils));
            if (channelSegment.Messages_gKt != j) {
                ChannelSegment<E> channelSegmentIsEnabledMessage = IsEnabledMessage(j, channelSegment);
                if (channelSegmentIsEnabledMessage != null) {
                    channelSegment = channelSegmentIsEnabledMessage;
                } else {
                    continue;
                }
            }
            Object objColorUtilsCompanion = ColorUtilsCompanion(channelSegment, i, andIncrement, null);
            if (objColorUtilsCompanion == BufferedChannelKt.ICustomTabsCallback) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (objColorUtilsCompanion != BufferedChannelKt.WakelockPlusApiCompanion) {
                if (objColorUtilsCompanion != BufferedChannelKt._CREATION) {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                    return objColorUtilsCompanion;
                }
                return IsEnabledMessage(channelSegment, i, andIncrement, continuation);
            }
            if (andIncrement < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
    
        r14.IsEnabledMessage(kotlin.Unit.INSTANCE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b4, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void FlutterError(kotlinx.coroutines.selects.SelectInstance<?> r14, java.lang.Object r15) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.WakelockPlusApiCompanion
            java.lang.Object r0 = r0.get(r13)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        L8:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.IsEnabledMessageCompanion
            long r1 = r1.getAndIncrement(r13)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r3 = r3 & r1
            r5 = 0
            boolean r1 = r13.IsEnabledMessage(r1, r5)
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.ColorUtils
            long r5 = (long) r2
            long r5 = r3 / r5
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.ColorUtils
            long r7 = (long) r2
            long r7 = r3 % r7
            int r2 = (int) r7
            long r7 = r0.Messages_gKt
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L34
            kotlinx.coroutines.channels.ChannelSegment r5 = ColorUtilsCompanion(r13, r5, r0)
            if (r5 != 0) goto L33
            if (r1 == 0) goto L8
            goto L85
        L33:
            r0 = r5
        L34:
            r5 = r13
            r6 = r0
            r7 = r2
            r8 = r15
            r9 = r3
            r11 = r14
            r12 = r1
            int r5 = ColorUtils(r5, r6, r7, r8, r9, r11, r12)
            r6 = 0
            if (r5 == 0) goto Laa
            r7 = 1
            if (r5 == r7) goto Laf
            r7 = 2
            if (r5 == r7) goto L74
            r1 = 3
            if (r5 == r1) goto L68
            r1 = 4
            if (r5 == r1) goto L58
            r1 = 5
            if (r5 == r1) goto L52
            goto L8
        L52:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.IsEnabledMessage
            r1.lazySet(r0, r6)
            goto L8
        L58:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.ToggleMessage
            long r1 = r1.get(r13)
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L85
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.IsEnabledMessage
            r1.lazySet(r0, r6)
            goto L85
        L68:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "unexpected"
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L74:
            if (r1 == 0) goto L98
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.internal.Segment.ColorUtils
            int r1 = r1.incrementAndGet(r0)
            int r2 = r0.IsEnabledMessage()
            if (r1 != r2) goto L85
            r0.FlutterError()
        L85:
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r13.Messages_gKt
            if (r0 == 0) goto L90
            kotlin.coroutines.CoroutineContext r1 = r14.getIsEnabledMessage()
            kotlinx.coroutines.internal.OnUndeliveredElementKt.FlutterError(r0, r15, r1)
        L90:
            kotlinx.coroutines.internal.Symbol r15 = kotlinx.coroutines.channels.BufferedChannelKt._BOUNDARY()
            r14.IsEnabledMessage(r15)
            return
        L98:
            boolean r15 = r14 instanceof kotlinx.coroutines.Waiter
            if (r15 == 0) goto L9f
            r6 = r14
            kotlinx.coroutines.Waiter r6 = (kotlinx.coroutines.Waiter) r6
        L9f:
            if (r6 == 0) goto Lb4
            kotlinx.coroutines.internal.Segment r0 = (kotlinx.coroutines.internal.Segment) r0
            int r14 = kotlinx.coroutines.channels.BufferedChannelKt.ColorUtils
            int r2 = r2 + r14
            r6.IsEnabledMessageCompanion(r0, r2)
            return
        Laa:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r15 = kotlinx.coroutines.internal.ConcurrentLinkedListNode.IsEnabledMessage
            r15.lazySet(r0, r6)
        Laf:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            r14.IsEnabledMessage(r15)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.FlutterError(kotlinx.coroutines.selects.SelectInstance, java.lang.Object):void");
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public Object IsEnabledMessage(E e, Continuation<? super Unit> continuation) {
        ChannelSegment<E> channelSegment = (ChannelSegment) WakelockPlusApiCompanion.get(this);
        while (true) {
            long andIncrement = IsEnabledMessageCompanion.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zIsEnabledMessage = IsEnabledMessage(andIncrement, false);
            long j2 = j / ((long) BufferedChannelKt.ColorUtils);
            int i = (int) (j % ((long) BufferedChannelKt.ColorUtils));
            if (channelSegment.Messages_gKt != j2) {
                ChannelSegment<E> channelSegmentColorUtilsCompanion = ColorUtilsCompanion(this, j2, channelSegment);
                if (channelSegmentColorUtilsCompanion != null) {
                    channelSegment = channelSegmentColorUtilsCompanion;
                } else if (zIsEnabledMessage) {
                    Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(e, continuation);
                    if (objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objIsEnabledMessageCompanion;
                    }
                }
            }
            int iColorUtils = ColorUtils(this, channelSegment, i, e, j, null, zIsEnabledMessage);
            if (iColorUtils == 0) {
                ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                break;
            }
            if (iColorUtils == 1) {
                break;
            }
            if (iColorUtils != 2) {
                if (iColorUtils == 3) {
                    Object objColorUtils = ColorUtils(channelSegment, i, e, j, continuation);
                    if (objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objColorUtils;
                    }
                } else if (iColorUtils == 4) {
                    if (j < ToggleMessage.get(this)) {
                        ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                    }
                    Object objIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(e, continuation);
                    if (objIsEnabledMessageCompanion2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objIsEnabledMessageCompanion2;
                    }
                } else if (iColorUtils == 5) {
                    ConcurrentLinkedListNode.IsEnabledMessage.lazySet(channelSegment, null);
                }
            } else if (!zIsEnabledMessage) {
                if (DebugKt.IsEnabledMessage()) {
                    throw new AssertionError();
                }
            } else {
                if (Segment.ColorUtils.incrementAndGet(channelSegment) == channelSegment.IsEnabledMessage()) {
                    channelSegment.FlutterError();
                }
                Object objIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(e, continuation);
                if (objIsEnabledMessageCompanion3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objIsEnabledMessageCompanion3;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010d, code lost:
    
        r1 = (kotlinx.coroutines.channels.ChannelSegment) ((kotlinx.coroutines.internal.ConcurrentLinkedListNode) kotlinx.coroutines.internal.ConcurrentLinkedListNode.IsEnabledMessage.get(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0117, code lost:
    
        if (r1 != null) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage(long r17, boolean r19) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.IsEnabledMessage(long, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        r0 = kotlin.Result.INSTANCE;
        r11.resumeWith(kotlin.Result.m1872constructorimpl(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ColorUtilsCompanion(E r19, kotlin.coroutines.Continuation<? super java.lang.Boolean> r20) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.ColorUtilsCompanion(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object IsEnabledMessageCompanion(Continuation<? super ChannelResult<? extends E>> continuation) {
        return ColorUtils(this, continuation);
    }
}
