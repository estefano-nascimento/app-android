package kotlin;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.ULongRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087@\u0018\u0000 \u007f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u007fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0005J\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u001e\u0010\bJ\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010%\u001a\u00020\"2\b\u0010\u0006\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\b¢\u0006\u0004\b&\u0010\u001aJ\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b(\u0010\u001dJ\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b)\u0010\bJ\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\b¢\u0006\u0004\b*\u0010 J\u0010\u0010-\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b+\u0010,J\u0013\u0010/\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b.\u0010\u0005J\u0013\u00101\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b0\u0010\u0005J\u0018\u00103\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b2\u0010\u001aJ\u0018\u00103\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b4\u0010\u001dJ\u0018\u00103\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b5\u0010\bJ\u0018\u00103\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\b6\u0010 J\u0018\u00109\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0086\b¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b:\u0010\u0011J\u0018\u00109\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b;\u0010\bJ\u0018\u00109\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\b¢\u0006\u0004\b<\u0010=J\u0018\u0010?\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b>\u0010\bJ\u0018\u0010A\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b@\u0010\u001aJ\u0018\u0010A\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\bB\u0010\u001dJ\u0018\u0010A\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bC\u0010\bJ\u0018\u0010A\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\bD\u0010 J\u0018\u0010H\u001a\u00020E2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bF\u0010GJ\u0018\u0010J\u001a\u00020E2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bI\u0010GJ\u0018\u0010L\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\bK\u0010\u001aJ\u0018\u0010L\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\bM\u0010\u001dJ\u0018\u0010L\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bN\u0010\bJ\u0018\u0010L\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\bO\u0010 J\u001b\u0010R\u001a\u00020\u00002\u0006\u0010P\u001a\u00020\u000bH\u0086\fø\u0001\u0000¢\u0006\u0004\bQ\u0010\u001dJ\u001b\u0010T\u001a\u00020\u00002\u0006\u0010P\u001a\u00020\u000bH\u0086\fø\u0001\u0000¢\u0006\u0004\bS\u0010\u001dJ\u0018\u0010V\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\bU\u0010\u001aJ\u0018\u0010V\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\bW\u0010\u001dJ\u0018\u0010V\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bX\u0010\bJ\u0018\u0010V\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014H\u0086\n¢\u0006\u0004\bY\u0010 J\u0010\u0010]\u001a\u00020ZH\u0086\b¢\u0006\u0004\b[\u0010\\J\u0010\u0010a\u001a\u00020^H\u0086\b¢\u0006\u0004\b_\u0010`J\u0010\u0010e\u001a\u00020bH\u0086\b¢\u0006\u0004\bc\u0010dJ\u0010\u0010g\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\bf\u0010,J\u0010\u0010i\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\bh\u0010\u0005J\u0010\u0010m\u001a\u00020jH\u0086\b¢\u0006\u0004\bk\u0010lJ\u000f\u0010q\u001a\u00020nH\u0016¢\u0006\u0004\bo\u0010pJ\u0013\u0010s\u001a\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\br\u0010\\J\u0013\u0010u\u001a\u00020\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\bt\u0010,J\u0013\u0010w\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\bv\u0010\u0005J\u0013\u0010y\u001a\u00020\u0014H\u0086\bø\u0001\u0000¢\u0006\u0004\bx\u0010lJ\u0018\u0010{\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\bz\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010|\u0012\u0004\b}\u0010~\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/ULong;", "", "", "data", "constructor-impl", "(J)J", "other", "and-VKZWuLQ", "(JJ)J", "and", "Lkotlin/UByte;", "", "compareTo-7apg3OU", "(JB)I", "compareTo", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(JI)I", "compareTo-VKZWuLQ", "(JJ)I", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(JS)I", "dec-s-VKNKU", "dec", "div-7apg3OU", "(JB)J", TtmlNode.TAG_DIV, "div-WZ4Q5Ns", "(JI)J", "div-VKZWuLQ", "div-xj2QHRw", "(JS)J", "", "", "equals-impl", "(JLjava/lang/Object;)Z", "equals", "floorDiv-7apg3OU", "floorDiv", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "floorDiv-xj2QHRw", "hashCode-impl", "(J)I", "hashCode", "inc-s-VKNKU", "inc", "inv-s-VKNKU", "inv", "minus-7apg3OU", "minus", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "minus-xj2QHRw", "mod-7apg3OU", "(JB)B", "mod", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "mod-xj2QHRw", "(JS)S", "or-VKZWuLQ", "or", "plus-7apg3OU", "plus", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "plus-xj2QHRw", "Lkotlin/ranges/ULongRange;", "rangeTo-VKZWuLQ", "(JJ)Lkotlin/ranges/ULongRange;", "rangeTo", "rangeUntil-VKZWuLQ", "rangeUntil", "rem-7apg3OU", "rem", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "rem-xj2QHRw", "bitCount", "shl-s-VKNKU", "shl", "shr-s-VKNKU", "shr", "times-7apg3OU", "times", "times-WZ4Q5Ns", "times-VKZWuLQ", "times-xj2QHRw", "", "toByte-impl", "(J)B", "toByte", "", "toDouble-impl", "(J)D", "toDouble", "", "toFloat-impl", "(J)F", "toFloat", "toInt-impl", "toInt", "toLong-impl", "toLong", "", "toShort-impl", "(J)S", "toShort", "", "toString-impl", "(J)Ljava/lang/String;", "toString", "toUByte-w2LRezQ", "toUByte", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "toUShort-Mh2AYeg", "toUShort", "xor-VKZWuLQ", "xor", "J", "getData$annotations", "()V", "Companion"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
public final class ULong implements Comparable<ULong> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long MAX_VALUE = -1;
    public static final long MIN_VALUE = 0;
    public static final int SIZE_BITS = 64;
    public static final int SIZE_BYTES = 8;
    private final long data;

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2050constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2057equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m2090toByteimpl(long j) {
        return (byte) j;
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m2093toIntimpl(long j) {
        return (int) j;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m2094toLongimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m2095toShortimpl(long j) {
        return (short) j;
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m2099toULongsVKNKU(long j) {
        return j;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedKt.ulongCompare(getData(), uLong.getData());
    }

    private /* synthetic */ ULong(long j) {
        this.data = j;
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000b\u0010\n\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/ULong$Companion;", "", "<init>", "()V", "Lkotlin/ULong;", "MAX_VALUE", "J", "MIN_VALUE", "", "SIZE_BITS", "I", "SIZE_BYTES"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m2045compareTo7apg3OU(long j, byte b) {
        return Long.compare(j ^ Long.MIN_VALUE, m2050constructorimpl(((long) b) & 255) ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m2049compareToxj2QHRw(long j, short s) {
        return Long.compare(j ^ Long.MIN_VALUE, m2050constructorimpl(((long) s) & 65535) ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m2048compareToWZ4Q5Ns(long j, int i) {
        return Long.compare(j ^ Long.MIN_VALUE, m2050constructorimpl(((long) i) & KeyboardMap.kValueMask) ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private int m2046compareToVKZWuLQ(long j) {
        return UnsignedKt.ulongCompare(getData(), j);
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static int m2047compareToVKZWuLQ(long j, long j2) {
        return UnsignedKt.ulongCompare(j, j2);
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final long m2074plus7apg3OU(long j, byte b) {
        return m2050constructorimpl(j + m2050constructorimpl(((long) b) & 255));
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final long m2077plusxj2QHRw(long j, short s) {
        return m2050constructorimpl(j + m2050constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final long m2076plusWZ4Q5Ns(long j, int i) {
        return m2050constructorimpl(j + m2050constructorimpl(((long) i) & KeyboardMap.kValueMask));
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m2075plusVKZWuLQ(long j, long j2) {
        return m2050constructorimpl(j + j2);
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final long m2065minus7apg3OU(long j, byte b) {
        return m2050constructorimpl(j - m2050constructorimpl(((long) b) & 255));
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final long m2068minusxj2QHRw(long j, short s) {
        return m2050constructorimpl(j - m2050constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final long m2067minusWZ4Q5Ns(long j, int i) {
        return m2050constructorimpl(j - m2050constructorimpl(((long) i) & KeyboardMap.kValueMask));
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m2066minusVKZWuLQ(long j, long j2) {
        return m2050constructorimpl(j - j2);
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final long m2086times7apg3OU(long j, byte b) {
        return m2050constructorimpl(j * m2050constructorimpl(((long) b) & 255));
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final long m2089timesxj2QHRw(long j, short s) {
        return m2050constructorimpl(j * m2050constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final long m2088timesWZ4Q5Ns(long j, int i) {
        return m2050constructorimpl(j * m2050constructorimpl(((long) i) & KeyboardMap.kValueMask));
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m2087timesVKZWuLQ(long j, long j2) {
        return m2050constructorimpl(j * j2);
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final long m2052div7apg3OU(long j, byte b) {
        return UByte$$ExternalSyntheticBackport0.m$1(j, m2050constructorimpl(((long) b) & 255));
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final long m2055divxj2QHRw(long j, short s) {
        return UByte$$ExternalSyntheticBackport0.m$1(j, m2050constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final long m2054divWZ4Q5Ns(long j, int i) {
        return UByte$$ExternalSyntheticBackport0.m$1(j, m2050constructorimpl(((long) i) & KeyboardMap.kValueMask));
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m2053divVKZWuLQ(long j, long j2) {
        return UnsignedKt.m2229ulongDivideeb3DHEI(j, j2);
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final long m2080rem7apg3OU(long j, byte b) {
        return UByte$$ExternalSyntheticBackport0.m1941m(j, m2050constructorimpl(((long) b) & 255));
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final long m2083remxj2QHRw(long j, short s) {
        return UByte$$ExternalSyntheticBackport0.m1941m(j, m2050constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final long m2082remWZ4Q5Ns(long j, int i) {
        return UByte$$ExternalSyntheticBackport0.m1941m(j, m2050constructorimpl(((long) i) & KeyboardMap.kValueMask));
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m2081remVKZWuLQ(long j, long j2) {
        return UnsignedKt.m2230ulongRemaindereb3DHEI(j, j2);
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final long m2058floorDiv7apg3OU(long j, byte b) {
        return UByte$$ExternalSyntheticBackport0.m$1(j, m2050constructorimpl(((long) b) & 255));
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final long m2061floorDivxj2QHRw(long j, short s) {
        return UByte$$ExternalSyntheticBackport0.m$1(j, m2050constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final long m2060floorDivWZ4Q5Ns(long j, int i) {
        return UByte$$ExternalSyntheticBackport0.m$1(j, m2050constructorimpl(((long) i) & KeyboardMap.kValueMask));
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m2059floorDivVKZWuLQ(long j, long j2) {
        return UByte$$ExternalSyntheticBackport0.m$1(j, j2);
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m2069mod7apg3OU(long j, byte b) {
        return UByte.m1890constructorimpl((byte) UByte$$ExternalSyntheticBackport0.m1941m(j, m2050constructorimpl(((long) b) & 255)));
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m2072modxj2QHRw(long j, short s) {
        return UShort.m2157constructorimpl((short) UByte$$ExternalSyntheticBackport0.m1941m(j, m2050constructorimpl(((long) s) & 65535)));
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m2071modWZ4Q5Ns(long j, int i) {
        return UInt.m1971constructorimpl((int) UByte$$ExternalSyntheticBackport0.m1941m(j, m2050constructorimpl(((long) i) & KeyboardMap.kValueMask)));
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m2070modVKZWuLQ(long j, long j2) {
        return UByte$$ExternalSyntheticBackport0.m1941m(j, j2);
    }

    /* JADX INFO: renamed from: inc-s-VKNKU, reason: not valid java name */
    private static final long m2063incsVKNKU(long j) {
        return m2050constructorimpl(j + 1);
    }

    /* JADX INFO: renamed from: dec-s-VKNKU, reason: not valid java name */
    private static final long m2051decsVKNKU(long j) {
        return m2050constructorimpl(j - 1);
    }

    /* JADX INFO: renamed from: rangeTo-VKZWuLQ, reason: not valid java name */
    private static final ULongRange m2078rangeToVKZWuLQ(long j, long j2) {
        return new ULongRange(j, j2, null);
    }

    /* JADX INFO: renamed from: rangeUntil-VKZWuLQ, reason: not valid java name */
    private static final ULongRange m2079rangeUntilVKZWuLQ(long j, long j2) {
        return URangesKt.m3147untileb3DHEI(j, j2);
    }

    /* JADX INFO: renamed from: shl-s-VKNKU, reason: not valid java name */
    private static final long m2084shlsVKNKU(long j, int i) {
        return m2050constructorimpl(j << i);
    }

    /* JADX INFO: renamed from: shr-s-VKNKU, reason: not valid java name */
    private static final long m2085shrsVKNKU(long j, int i) {
        return m2050constructorimpl(j >>> i);
    }

    /* JADX INFO: renamed from: and-VKZWuLQ, reason: not valid java name */
    private static final long m2043andVKZWuLQ(long j, long j2) {
        return m2050constructorimpl(j & j2);
    }

    /* JADX INFO: renamed from: or-VKZWuLQ, reason: not valid java name */
    private static final long m2073orVKZWuLQ(long j, long j2) {
        return m2050constructorimpl(j | j2);
    }

    /* JADX INFO: renamed from: xor-VKZWuLQ, reason: not valid java name */
    private static final long m2101xorVKZWuLQ(long j, long j2) {
        return m2050constructorimpl(j ^ j2);
    }

    /* JADX INFO: renamed from: inv-s-VKNKU, reason: not valid java name */
    private static final long m2064invsVKNKU(long j) {
        return m2050constructorimpl(~j);
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m2097toUBytew2LRezQ(long j) {
        return UByte.m1890constructorimpl((byte) j);
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m2100toUShortMh2AYeg(long j) {
        return UShort.m2157constructorimpl((short) j);
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m2098toUIntpVg5ArA(long j) {
        return UInt.m1971constructorimpl((int) j);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m2092toFloatimpl(long j) {
        return (float) UnsignedKt.ulongToDouble(j);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m2091toDoubleimpl(long j) {
        return UnsignedKt.ulongToDouble(j);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2096toStringimpl(long j) {
        return UnsignedKt.ulongToString(j, 10);
    }

    public final String toString() {
        return m2096toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ long getData() {
        return this.data;
    }

    public final int hashCode() {
        return m2062hashCodeimpl(this.data);
    }

    public final boolean equals(Object obj) {
        return m2056equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2062hashCodeimpl(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2056equalsimpl(long j, Object obj) {
        return (obj instanceof ULong) && j == ((ULong) obj).getData();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ULong m2044boximpl(long j) {
        return new ULong(j);
    }
}
