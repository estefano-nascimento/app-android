package kotlin;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087@\u0018\u0000 w2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001wB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0005J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0019\u0010\fJ\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\b\u001b\u0010\u0010J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\b\u001e\u0010\u0016J\u001a\u0010#\u001a\u00020 2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b$\u0010\fJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b&\u0010\u0010J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\b¢\u0006\u0004\b'\u0010\u001dJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\b¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010+\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b)\u0010*J\u0013\u0010-\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b,\u0010\u0005J\u0013\u0010/\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010\u0005J\u0018\u00101\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b0\u0010\fJ\u0018\u00101\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\b2\u0010\u0010J\u0018\u00101\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\n¢\u0006\u0004\b3\u0010\u001dJ\u0018\u00101\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\b4\u0010\u0016J\u0018\u00106\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b5\u0010\bJ\u0018\u00106\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b7\u0010\u0010J\u0018\u00106\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\b¢\u0006\u0004\b8\u0010\u001dJ\u0018\u00106\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\b¢\u0006\u0004\b9\u0010:J\u0018\u0010<\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b;\u0010\bJ\u0018\u0010>\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b=\u0010\fJ\u0018\u0010>\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\b?\u0010\u0010J\u0018\u0010>\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\n¢\u0006\u0004\b@\u0010\u001dJ\u0018\u0010>\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\bA\u0010\u0016J\u0018\u0010E\u001a\u00020B2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bC\u0010DJ\u0018\u0010G\u001a\u00020B2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bF\u0010DJ\u0018\u0010I\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bH\u0010\fJ\u0018\u0010I\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\bJ\u0010\u0010J\u0018\u0010I\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\n¢\u0006\u0004\bK\u0010\u001dJ\u0018\u0010I\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\bL\u0010\u0016J\u0018\u0010N\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bM\u0010\fJ\u0018\u0010N\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\bO\u0010\u0010J\u0018\u0010N\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0086\n¢\u0006\u0004\bP\u0010\u001dJ\u0018\u0010N\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\bQ\u0010\u0016J\u0010\u0010S\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\bR\u0010\u0005J\u0010\u0010W\u001a\u00020TH\u0086\b¢\u0006\u0004\bU\u0010VJ\u0010\u0010[\u001a\u00020XH\u0086\b¢\u0006\u0004\bY\u0010ZJ\u0010\u0010]\u001a\u00020\nH\u0086\b¢\u0006\u0004\b\\\u0010*J\u0010\u0010a\u001a\u00020^H\u0086\b¢\u0006\u0004\b_\u0010`J\u0010\u0010e\u001a\u00020bH\u0086\b¢\u0006\u0004\bc\u0010dJ\u000f\u0010i\u001a\u00020fH\u0016¢\u0006\u0004\bg\u0010hJ\u0013\u0010k\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\bj\u0010\u0005J\u0013\u0010m\u001a\u00020\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\bl\u0010*J\u0013\u0010o\u001a\u00020\u0011H\u0086\bø\u0001\u0000¢\u0006\u0004\bn\u0010`J\u0013\u0010q\u001a\u00020\u0014H\u0086\bø\u0001\u0000¢\u0006\u0004\bp\u0010dJ\u0018\u0010s\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\br\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010t\u0012\u0004\bu\u0010v\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/UByte;", "", "", "data", "constructor-impl", "(B)B", "other", "and-7apg3OU", "(BB)B", "and", "", "compareTo-7apg3OU", "(BB)I", "compareTo", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(BI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(BJ)I", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(BS)I", "dec-w2LRezQ", "dec", "div-7apg3OU", TtmlNode.TAG_DIV, "div-WZ4Q5Ns", "div-VKZWuLQ", "(BJ)J", "div-xj2QHRw", "", "", "equals-impl", "(BLjava/lang/Object;)Z", "equals", "floorDiv-7apg3OU", "floorDiv", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "floorDiv-xj2QHRw", "hashCode-impl", "(B)I", "hashCode", "inc-w2LRezQ", "inc", "inv-w2LRezQ", "inv", "minus-7apg3OU", "minus", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "minus-xj2QHRw", "mod-7apg3OU", "mod", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "mod-xj2QHRw", "(BS)S", "or-7apg3OU", "or", "plus-7apg3OU", "plus", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "plus-xj2QHRw", "Lkotlin/ranges/UIntRange;", "rangeTo-7apg3OU", "(BB)Lkotlin/ranges/UIntRange;", "rangeTo", "rangeUntil-7apg3OU", "rangeUntil", "rem-7apg3OU", "rem", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "rem-xj2QHRw", "times-7apg3OU", "times", "times-WZ4Q5Ns", "times-VKZWuLQ", "times-xj2QHRw", "toByte-impl", "toByte", "", "toDouble-impl", "(B)D", "toDouble", "", "toFloat-impl", "(B)F", "toFloat", "toInt-impl", "toInt", "", "toLong-impl", "(B)J", "toLong", "", "toShort-impl", "(B)S", "toShort", "", "toString-impl", "(B)Ljava/lang/String;", "toString", "toUByte-w2LRezQ", "toUByte", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "toUShort-Mh2AYeg", "toUShort", "xor-7apg3OU", "xor", "B", "getData$annotations", "()V", "Companion"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
public final class UByte implements Comparable<UByte> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final byte MAX_VALUE = -1;
    public static final byte MIN_VALUE = 0;
    public static final int SIZE_BITS = 8;
    public static final int SIZE_BYTES = 1;
    private final byte data;

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m1890constructorimpl(byte b) {
        return b;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1897equalsimpl0(byte b, byte b2) {
        return b == b2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1902hashCodeimpl(byte b) {
        return b;
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m1928toByteimpl(byte b) {
        return b;
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m1931toIntimpl(byte b) {
        return b & 255;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m1932toLongimpl(byte b) {
        return ((long) b) & 255;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m1933toShortimpl(byte b) {
        return (short) (b & 255);
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m1935toUBytew2LRezQ(byte b) {
        return b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.compare(getData() & 255, uByte.getData() & 255);
    }

    private /* synthetic */ UByte(byte b) {
        this.data = b;
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000b\u0010\n\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/UByte$Companion;", "", "<init>", "()V", "Lkotlin/UByte;", "MAX_VALUE", "B", "MIN_VALUE", "", "SIZE_BITS", "I", "SIZE_BYTES"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private int m1885compareTo7apg3OU(byte b) {
        return Intrinsics.compare(getData() & 255, b & 255);
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static int m1886compareTo7apg3OU(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m1889compareToxj2QHRw(byte b, short s) {
        return Intrinsics.compare(b & 255, s & UShort.MAX_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m1888compareToWZ4Q5Ns(byte b, int i) {
        return Integer.compare(UInt.m1971constructorimpl(b & 255) ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m1887compareToVKZWuLQ(byte b, long j) {
        return Long.compare(ULong.m2050constructorimpl(((long) b) & 255) ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m1914plus7apg3OU(byte b, byte b2) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) + UInt.m1971constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m1917plusxj2QHRw(byte b, short s) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) + UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m1916plusWZ4Q5Ns(byte b, int i) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) + i);
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m1915plusVKZWuLQ(byte b, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) b) & 255) + j);
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m1905minus7apg3OU(byte b, byte b2) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) - UInt.m1971constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m1908minusxj2QHRw(byte b, short s) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) - UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m1907minusWZ4Q5Ns(byte b, int i) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) - i);
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m1906minusVKZWuLQ(byte b, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) b) & 255) - j);
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m1924times7apg3OU(byte b, byte b2) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) * UInt.m1971constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m1927timesxj2QHRw(byte b, short s) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) * UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m1926timesWZ4Q5Ns(byte b, int i) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(b & 255) * i);
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m1925timesVKZWuLQ(byte b, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) b) & 255) * j);
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m1892div7apg3OU(byte b, byte b2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m1895divxj2QHRw(byte b, short s) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m1894divWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(b & 255), i);
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m1893divVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m2050constructorimpl(((long) b) & 255), j);
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m1920rem7apg3OU(byte b, byte b2) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m1923remxj2QHRw(byte b, short s) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m1922remWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(b & 255), i);
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m1921remVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackport0.m1941m(ULong.m2050constructorimpl(((long) b) & 255), j);
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m1898floorDiv7apg3OU(byte b, byte b2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m1901floorDivxj2QHRw(byte b, short s) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m1900floorDivWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(b & 255), i);
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m1899floorDivVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m2050constructorimpl(((long) b) & 255), j);
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m1909mod7apg3OU(byte b, byte b2) {
        return m1890constructorimpl((byte) UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(b2 & 255)));
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m1912modxj2QHRw(byte b, short s) {
        return UShort.m2157constructorimpl((short) UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(s & UShort.MAX_VALUE)));
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m1911modWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(b & 255), i);
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m1910modVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackport0.m1941m(ULong.m2050constructorimpl(((long) b) & 255), j);
    }

    /* JADX INFO: renamed from: inc-w2LRezQ, reason: not valid java name */
    private static final byte m1903incw2LRezQ(byte b) {
        return m1890constructorimpl((byte) (b + 1));
    }

    /* JADX INFO: renamed from: dec-w2LRezQ, reason: not valid java name */
    private static final byte m1891decw2LRezQ(byte b) {
        return m1890constructorimpl((byte) (b - 1));
    }

    /* JADX INFO: renamed from: rangeTo-7apg3OU, reason: not valid java name */
    private static final UIntRange m1918rangeTo7apg3OU(byte b, byte b2) {
        return new UIntRange(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(b2 & 255), null);
    }

    /* JADX INFO: renamed from: rangeUntil-7apg3OU, reason: not valid java name */
    private static final UIntRange m1919rangeUntil7apg3OU(byte b, byte b2) {
        return URangesKt.m3145untilJ1ME1BU(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(b2 & 255));
    }

    /* JADX INFO: renamed from: and-7apg3OU, reason: not valid java name */
    private static final byte m1883and7apg3OU(byte b, byte b2) {
        return m1890constructorimpl((byte) (b & b2));
    }

    /* JADX INFO: renamed from: or-7apg3OU, reason: not valid java name */
    private static final byte m1913or7apg3OU(byte b, byte b2) {
        return m1890constructorimpl((byte) (b | b2));
    }

    /* JADX INFO: renamed from: xor-7apg3OU, reason: not valid java name */
    private static final byte m1939xor7apg3OU(byte b, byte b2) {
        return m1890constructorimpl((byte) (b ^ b2));
    }

    /* JADX INFO: renamed from: inv-w2LRezQ, reason: not valid java name */
    private static final byte m1904invw2LRezQ(byte b) {
        return m1890constructorimpl((byte) (~b));
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m1938toUShortMh2AYeg(byte b) {
        return UShort.m2157constructorimpl((short) (b & 255));
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m1936toUIntpVg5ArA(byte b) {
        return UInt.m1971constructorimpl(b & 255);
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m1937toULongsVKNKU(byte b) {
        return ULong.m2050constructorimpl(((long) b) & 255);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m1930toFloatimpl(byte b) {
        return (float) UnsignedKt.uintToDouble(b & 255);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m1929toDoubleimpl(byte b) {
        return UnsignedKt.uintToDouble(b & 255);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1934toStringimpl(byte b) {
        return String.valueOf(b & 255);
    }

    public final String toString() {
        return m1934toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ byte getData() {
        return this.data;
    }

    public final int hashCode() {
        return m1902hashCodeimpl(this.data);
    }

    public final boolean equals(Object obj) {
        return m1896equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1896equalsimpl(byte b, Object obj) {
        return (obj instanceof UByte) && b == ((UByte) obj).getData();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UByte m1884boximpl(byte b) {
        return new UByte(b);
    }
}
