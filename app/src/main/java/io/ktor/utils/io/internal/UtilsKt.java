package io.ktor.utils.io.internal;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\bH\u0080\b¢\u0006\u0004\b\u000b\u0010\f\u001a6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\bH\u0080\b¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u0006\"\u0006\b\u0001\u0010\u0011\u0018\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0002*\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u0018H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a%\u0010#\u001a\u00020\u0002*\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u0002H\u0000¢\u0006\u0004\b#\u0010$\u001a%\u0010&\u001a\u00020\u0002*\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u0002H\u0000¢\u0006\u0004\b&\u0010$\u001a%\u0010)\u001a\u00020\u001e*\u00020\u00182\u0006\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u0002H\u0000¢\u0006\u0004\b)\u0010*"}, d2 = {"", "name", "", "default", "getIOIntProperty", "(Ljava/lang/String;I)I", "", "Owner", "Lkotlin/reflect/KProperty1;", TtmlNode.TAG_P, "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "intUpdater", "(Lkotlin/reflect/KProperty1;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "", "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "longUpdater", "(Lkotlin/reflect/KProperty1;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "T", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "updater", "(Lkotlin/reflect/KProperty1;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "", "offset", "length", "Ljava/nio/ByteBuffer;", "asByteBuffer", "([BII)Ljava/nio/ByteBuffer;", "sub", "indexOfPartial", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I", "", "isEmpty", "(Ljava/nio/ByteBuffer;)Z", "src", "n", "putAtMost", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I", "limit", "putLimited", "prefix", "prefixSkip", "startsWith", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)Z"}, k = 2, mv = {1, 4, 1})
public final class UtilsKt {
    public static final boolean isEmpty(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return !byteBuffer.hasRemaining();
    }

    public static final /* synthetic */ <Owner> AtomicLongFieldUpdater<Owner> longUpdater(KProperty1<Owner, Long> kProperty1) {
        Intrinsics.checkNotNullParameter(kProperty1, "");
        Intrinsics.reifiedOperationMarker(4, "Owner");
        AtomicLongFieldUpdater<Owner> atomicLongFieldUpdaterNewUpdater = AtomicLongFieldUpdater.newUpdater(Object.class, kProperty1.getName());
        Intrinsics.checkNotNullExpressionValue(atomicLongFieldUpdaterNewUpdater, "");
        return atomicLongFieldUpdaterNewUpdater;
    }

    public static final /* synthetic */ <Owner> AtomicIntegerFieldUpdater<Owner> intUpdater(KProperty1<Owner, Integer> kProperty1) {
        Intrinsics.checkNotNullParameter(kProperty1, "");
        Intrinsics.reifiedOperationMarker(4, "Owner");
        AtomicIntegerFieldUpdater<Owner> atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(Object.class, kProperty1.getName());
        Intrinsics.checkNotNullExpressionValue(atomicIntegerFieldUpdaterNewUpdater, "");
        return atomicIntegerFieldUpdaterNewUpdater;
    }

    public static final /* synthetic */ <Owner, T> AtomicReferenceFieldUpdater<Owner, T> updater(KProperty1<Owner, ? extends T> kProperty1) {
        Intrinsics.checkNotNullParameter(kProperty1, "");
        Intrinsics.reifiedOperationMarker(4, "Owner");
        Intrinsics.reifiedOperationMarker(4, "T");
        AtomicReferenceFieldUpdater<Owner, T> atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(Object.class, Object.class, kProperty1.getName());
        Intrinsics.checkNotNullExpressionValue(atomicReferenceFieldUpdaterNewUpdater, "");
        return atomicReferenceFieldUpdaterNewUpdater;
    }

    public static final int getIOIntProperty(String str, int i) {
        String property;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(str, "");
        try {
            StringBuilder sb = new StringBuilder("io.ktor.utils.io.");
            sb.append(str);
            property = System.getProperty(sb.toString());
        } catch (SecurityException unused) {
            property = null;
        }
        return (property == null || (intOrNull = kotlin.text.StringsKt.toIntOrNull(property)) == null) ? i : intOrNull.intValue();
    }

    public static final int indexOfPartial(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int i;
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer2, "");
        int iPosition = byteBuffer2.position();
        int iRemaining = byteBuffer2.remaining();
        byte b = byteBuffer2.get(iPosition);
        int iLimit = byteBuffer.limit();
        loop0: for (int iPosition2 = byteBuffer.position(); iPosition2 < iLimit; iPosition2++) {
            if (byteBuffer.get(iPosition2) == b) {
                while (i < iRemaining) {
                    int i2 = iPosition2 + i;
                    if (i2 == iLimit) {
                        break loop0;
                    }
                    i = byteBuffer.get(i2) == byteBuffer2.get(iPosition + i) ? i + 1 : 1;
                }
                return iPosition2 - byteBuffer.position();
            }
        }
        return -1;
    }

    public static /* synthetic */ boolean startsWith$default(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return startsWith(byteBuffer, byteBuffer2, i);
    }

    public static final boolean startsWith(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer2, "");
        int iMin = Math.min(byteBuffer.remaining(), byteBuffer2.remaining() - i);
        if (iMin <= 0) {
            return false;
        }
        int iPosition = byteBuffer.position();
        int iPosition2 = byteBuffer2.position();
        for (int i2 = 0; i2 < iMin; i2++) {
            if (byteBuffer.get(iPosition + i2) != byteBuffer2.get(iPosition2 + i + i2)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int putAtMost$default(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = byteBuffer2.remaining();
        }
        return putAtMost(byteBuffer, byteBuffer2, i);
    }

    public static final int putAtMost(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer2, "");
        int iRemaining = byteBuffer.remaining();
        int iRemaining2 = byteBuffer2.remaining();
        if (iRemaining2 <= iRemaining && iRemaining2 <= i) {
            byteBuffer.put(byteBuffer2);
        } else {
            iRemaining2 = Math.min(iRemaining, Math.min(iRemaining2, i));
            if (iRemaining2 > 0) {
                int i2 = 1;
                while (true) {
                    byteBuffer.put(byteBuffer2.get());
                    if (i2 == iRemaining2) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return iRemaining2;
    }

    public static /* synthetic */ int putLimited$default(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = byteBuffer.limit();
        }
        return putLimited(byteBuffer, byteBuffer2, i);
    }

    public static final int putLimited(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer2, "");
        return putAtMost(byteBuffer, byteBuffer2, i - byteBuffer2.position());
    }

    public static final ByteBuffer asByteBuffer(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "");
        return byteBufferWrap;
    }

    public static /* synthetic */ ByteBuffer asByteBuffer$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        return asByteBuffer(bArr, i, i2);
    }
}
