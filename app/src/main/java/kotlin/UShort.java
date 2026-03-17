package kotlin;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\n\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087@\u0018\u0000 w2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001wB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0005J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\u0019\u0010\rJ\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u001b\u0010\u0011J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u001e\u0010\u0016J\u001a\u0010#\u001a\u00020 2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010%\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\nH\u0086\b¢\u0006\u0004\b$\u0010\rJ\u0018\u0010%\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b&\u0010\u0011J\u0018\u0010%\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b'\u0010\u001dJ\u0018\u0010%\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010+\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b)\u0010*J\u0013\u0010-\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b,\u0010\u0005J\u0013\u0010/\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010\u0005J\u0018\u00101\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b0\u0010\rJ\u0018\u00101\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b2\u0010\u0011J\u0018\u00101\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b3\u0010\u001dJ\u0018\u00101\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b4\u0010\u0016J\u0018\u00107\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0086\b¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b8\u0010\u0011J\u0018\u00107\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b9\u0010\u001dJ\u0018\u00107\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b:\u0010\bJ\u0018\u0010<\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b;\u0010\bJ\u0018\u0010>\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b=\u0010\rJ\u0018\u0010>\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b?\u0010\u0011J\u0018\u0010>\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b@\u0010\u001dJ\u0018\u0010>\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bA\u0010\u0016J\u0018\u0010E\u001a\u00020B2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bC\u0010DJ\u0018\u0010G\u001a\u00020B2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bF\u0010DJ\u0018\u0010I\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\bH\u0010\rJ\u0018\u0010I\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\bJ\u0010\u0011J\u0018\u0010I\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\bK\u0010\u001dJ\u0018\u0010I\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bL\u0010\u0016J\u0018\u0010N\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\bM\u0010\rJ\u0018\u0010N\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\bO\u0010\u0011J\u0018\u0010N\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\bP\u0010\u001dJ\u0018\u0010N\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bQ\u0010\u0016J\u0010\u0010U\u001a\u00020RH\u0086\b¢\u0006\u0004\bS\u0010TJ\u0010\u0010Y\u001a\u00020VH\u0086\b¢\u0006\u0004\bW\u0010XJ\u0010\u0010]\u001a\u00020ZH\u0086\b¢\u0006\u0004\b[\u0010\\J\u0010\u0010_\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\b^\u0010*J\u0010\u0010c\u001a\u00020`H\u0086\b¢\u0006\u0004\ba\u0010bJ\u0010\u0010e\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\bd\u0010\u0005J\u000f\u0010i\u001a\u00020fH\u0016¢\u0006\u0004\bg\u0010hJ\u0013\u0010k\u001a\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bj\u0010TJ\u0013\u0010m\u001a\u00020\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\bl\u0010*J\u0013\u0010o\u001a\u00020\u0012H\u0086\bø\u0001\u0000¢\u0006\u0004\bn\u0010bJ\u0013\u0010q\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\bp\u0010\u0005J\u0018\u0010s\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\br\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010t\u0012\u0004\bu\u0010v\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/UShort;", "", "", "data", "constructor-impl", "(S)S", "other", "and-xj2QHRw", "(SS)S", "and", "Lkotlin/UByte;", "", "compareTo-7apg3OU", "(SB)I", "compareTo", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(SI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(SJ)I", "compareTo-xj2QHRw", "(SS)I", "dec-Mh2AYeg", "dec", "div-7apg3OU", TtmlNode.TAG_DIV, "div-WZ4Q5Ns", "div-VKZWuLQ", "(SJ)J", "div-xj2QHRw", "", "", "equals-impl", "(SLjava/lang/Object;)Z", "equals", "floorDiv-7apg3OU", "floorDiv", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "floorDiv-xj2QHRw", "hashCode-impl", "(S)I", "hashCode", "inc-Mh2AYeg", "inc", "inv-Mh2AYeg", "inv", "minus-7apg3OU", "minus", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "minus-xj2QHRw", "mod-7apg3OU", "(SB)B", "mod", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "mod-xj2QHRw", "or-xj2QHRw", "or", "plus-7apg3OU", "plus", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "plus-xj2QHRw", "Lkotlin/ranges/UIntRange;", "rangeTo-xj2QHRw", "(SS)Lkotlin/ranges/UIntRange;", "rangeTo", "rangeUntil-xj2QHRw", "rangeUntil", "rem-7apg3OU", "rem", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "rem-xj2QHRw", "times-7apg3OU", "times", "times-WZ4Q5Ns", "times-VKZWuLQ", "times-xj2QHRw", "", "toByte-impl", "(S)B", "toByte", "", "toDouble-impl", "(S)D", "toDouble", "", "toFloat-impl", "(S)F", "toFloat", "toInt-impl", "toInt", "", "toLong-impl", "(S)J", "toLong", "toShort-impl", "toShort", "", "toString-impl", "(S)Ljava/lang/String;", "toString", "toUByte-w2LRezQ", "toUByte", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "toUShort-Mh2AYeg", "toUShort", "xor-xj2QHRw", "xor", "S", "getData$annotations", "()V", "Companion"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
public final class UShort implements Comparable<UShort> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final short MAX_VALUE = -1;
    public static final short MIN_VALUE = 0;
    public static final int SIZE_BITS = 16;
    public static final int SIZE_BYTES = 2;
    private final short data;

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m2157constructorimpl(short s) {
        return s;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2164equalsimpl0(short s, short s2) {
        return s == s2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2169hashCodeimpl(short s) {
        return s;
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m2195toByteimpl(short s) {
        return (byte) s;
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m2198toIntimpl(short s) {
        return s & MAX_VALUE;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m2199toLongimpl(short s) {
        return ((long) s) & 65535;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m2200toShortimpl(short s) {
        return s;
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m2205toUShortMh2AYeg(short s) {
        return s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(UShort uShort) {
        return Intrinsics.compare(getData() & MAX_VALUE, uShort.getData() & MAX_VALUE);
    }

    private /* synthetic */ UShort(short s) {
        this.data = s;
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000b\u0010\n\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/UShort$Companion;", "", "<init>", "()V", "Lkotlin/UShort;", "MAX_VALUE", "S", "MIN_VALUE", "", "SIZE_BITS", "I", "SIZE_BYTES"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m2152compareTo7apg3OU(short s, byte b) {
        return Intrinsics.compare(s & MAX_VALUE, b & 255);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private int m2155compareToxj2QHRw(short s) {
        return Intrinsics.compare(getData() & MAX_VALUE, s & MAX_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static int m2156compareToxj2QHRw(short s, short s2) {
        return Intrinsics.compare(s & MAX_VALUE, s2 & MAX_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m2154compareToWZ4Q5Ns(short s, int i) {
        return Integer.compare(UInt.m1971constructorimpl(s & MAX_VALUE) ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m2153compareToVKZWuLQ(short s, long j) {
        return Long.compare(ULong.m2050constructorimpl(((long) s) & 65535) ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m2181plus7apg3OU(short s, byte b) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) + UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m2184plusxj2QHRw(short s, short s2) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) + UInt.m1971constructorimpl(s2 & MAX_VALUE));
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m2183plusWZ4Q5Ns(short s, int i) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) + i);
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m2182plusVKZWuLQ(short s, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) s) & 65535) + j);
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m2172minus7apg3OU(short s, byte b) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) - UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m2175minusxj2QHRw(short s, short s2) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) - UInt.m1971constructorimpl(s2 & MAX_VALUE));
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m2174minusWZ4Q5Ns(short s, int i) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) - i);
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m2173minusVKZWuLQ(short s, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) s) & 65535) - j);
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m2191times7apg3OU(short s, byte b) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) * UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m2194timesxj2QHRw(short s, short s2) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) * UInt.m1971constructorimpl(s2 & MAX_VALUE));
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m2193timesWZ4Q5Ns(short s, int i) {
        return UInt.m1971constructorimpl(UInt.m1971constructorimpl(s & MAX_VALUE) * i);
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m2192timesVKZWuLQ(short s, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) s) & 65535) * j);
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m2159div7apg3OU(short s, byte b) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m2162divxj2QHRw(short s, short s2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(s2 & MAX_VALUE));
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m2161divWZ4Q5Ns(short s, int i) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(s & MAX_VALUE), i);
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m2160divVKZWuLQ(short s, long j) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m2050constructorimpl(((long) s) & 65535), j);
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m2187rem7apg3OU(short s, byte b) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m2190remxj2QHRw(short s, short s2) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(s2 & MAX_VALUE));
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m2189remWZ4Q5Ns(short s, int i) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(s & MAX_VALUE), i);
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m2188remVKZWuLQ(short s, long j) {
        return UByte$$ExternalSyntheticBackport0.m1941m(ULong.m2050constructorimpl(((long) s) & 65535), j);
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m2165floorDiv7apg3OU(short s, byte b) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m2168floorDivxj2QHRw(short s, short s2) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(s2 & MAX_VALUE));
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m2167floorDivWZ4Q5Ns(short s, int i) {
        return UByte$$ExternalSyntheticBackport0.m$1(UInt.m1971constructorimpl(s & MAX_VALUE), i);
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m2166floorDivVKZWuLQ(short s, long j) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m2050constructorimpl(((long) s) & 65535), j);
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m2176mod7apg3OU(short s, byte b) {
        return UByte.m1890constructorimpl((byte) UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(b & 255)));
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m2179modxj2QHRw(short s, short s2) {
        return m2157constructorimpl((short) UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(s2 & MAX_VALUE)));
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m2178modWZ4Q5Ns(short s, int i) {
        return UByte$$ExternalSyntheticBackport0.m(UInt.m1971constructorimpl(s & MAX_VALUE), i);
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m2177modVKZWuLQ(short s, long j) {
        return UByte$$ExternalSyntheticBackport0.m1941m(ULong.m2050constructorimpl(((long) s) & 65535), j);
    }

    /* JADX INFO: renamed from: inc-Mh2AYeg, reason: not valid java name */
    private static final short m2170incMh2AYeg(short s) {
        return m2157constructorimpl((short) (s + 1));
    }

    /* JADX INFO: renamed from: dec-Mh2AYeg, reason: not valid java name */
    private static final short m2158decMh2AYeg(short s) {
        return m2157constructorimpl((short) (s - 1));
    }

    /* JADX INFO: renamed from: rangeTo-xj2QHRw, reason: not valid java name */
    private static final UIntRange m2185rangeToxj2QHRw(short s, short s2) {
        return new UIntRange(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(s2 & MAX_VALUE), null);
    }

    /* JADX INFO: renamed from: rangeUntil-xj2QHRw, reason: not valid java name */
    private static final UIntRange m2186rangeUntilxj2QHRw(short s, short s2) {
        return URangesKt.m3145untilJ1ME1BU(UInt.m1971constructorimpl(s & MAX_VALUE), UInt.m1971constructorimpl(s2 & MAX_VALUE));
    }

    /* JADX INFO: renamed from: and-xj2QHRw, reason: not valid java name */
    private static final short m2150andxj2QHRw(short s, short s2) {
        return m2157constructorimpl((short) (s & s2));
    }

    /* JADX INFO: renamed from: or-xj2QHRw, reason: not valid java name */
    private static final short m2180orxj2QHRw(short s, short s2) {
        return m2157constructorimpl((short) (s | s2));
    }

    /* JADX INFO: renamed from: xor-xj2QHRw, reason: not valid java name */
    private static final short m2206xorxj2QHRw(short s, short s2) {
        return m2157constructorimpl((short) (s ^ s2));
    }

    /* JADX INFO: renamed from: inv-Mh2AYeg, reason: not valid java name */
    private static final short m2171invMh2AYeg(short s) {
        return m2157constructorimpl((short) (~s));
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m2202toUBytew2LRezQ(short s) {
        return UByte.m1890constructorimpl((byte) s);
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m2203toUIntpVg5ArA(short s) {
        return UInt.m1971constructorimpl(s & MAX_VALUE);
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m2204toULongsVKNKU(short s) {
        return ULong.m2050constructorimpl(((long) s) & 65535);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m2197toFloatimpl(short s) {
        return (float) UnsignedKt.uintToDouble(s & MAX_VALUE);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m2196toDoubleimpl(short s) {
        return UnsignedKt.uintToDouble(s & MAX_VALUE);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2201toStringimpl(short s) {
        return String.valueOf(s & MAX_VALUE);
    }

    public final String toString() {
        return m2201toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ short getData() {
        return this.data;
    }

    public final int hashCode() {
        return m2169hashCodeimpl(this.data);
    }

    public final boolean equals(Object obj) {
        return m2163equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2163equalsimpl(short s, Object obj) {
        return (obj instanceof UShort) && s == ((UShort) obj).getData();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UShort m2151boximpl(short s) {
        return new UShort(s);
    }
}
