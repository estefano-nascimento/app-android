package kotlin;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087@\u0018\u0000 |2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001|B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\n¢\u0006\u0004\b\u000e\u0010\bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0005J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\u0017\u0010\fJ\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0019\u0010\bJ\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b\u001c\u0010\u0014J\u001a\u0010!\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\b¢\u0006\u0004\b\"\u0010\fJ\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b$\u0010\bJ\u0018\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b%\u0010\u001bJ\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b&\u0010\u0014J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0005J\u0013\u0010*\u001a\u00020\u0000H\u0086\nø\u0001\u0000¢\u0006\u0004\b)\u0010\u0005J\u0013\u0010,\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b+\u0010\u0005J\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b-\u0010\fJ\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b/\u0010\bJ\u0018\u0010.\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b0\u0010\u001bJ\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b1\u0010\u0014J\u0018\u00104\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0086\b¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b5\u0010\bJ\u0018\u00104\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\b¢\u0006\u0004\b6\u0010\u001bJ\u0018\u00104\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b7\u00108J\u0018\u0010:\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b9\u0010\bJ\u0018\u0010<\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\b;\u0010\fJ\u0018\u0010<\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b=\u0010\bJ\u0018\u0010<\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b>\u0010\u001bJ\u0018\u0010<\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\b?\u0010\u0014J\u0018\u0010C\u001a\u00020@2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bA\u0010BJ\u0018\u0010E\u001a\u00020@2\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bD\u0010BJ\u0018\u0010G\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\bF\u0010\fJ\u0018\u0010G\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bH\u0010\bJ\u0018\u0010G\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\bI\u0010\u001bJ\u0018\u0010G\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\bJ\u0010\u0014J\u001b\u0010M\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u0002H\u0086\fø\u0001\u0000¢\u0006\u0004\bL\u0010\bJ\u001b\u0010O\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u0002H\u0086\fø\u0001\u0000¢\u0006\u0004\bN\u0010\bJ\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nH\u0086\n¢\u0006\u0004\bP\u0010\fJ\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\bR\u0010\bJ\u0018\u0010Q\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\bS\u0010\u001bJ\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012H\u0086\n¢\u0006\u0004\bT\u0010\u0014J\u0010\u0010X\u001a\u00020UH\u0086\b¢\u0006\u0004\bV\u0010WJ\u0010\u0010\\\u001a\u00020YH\u0086\b¢\u0006\u0004\bZ\u0010[J\u0010\u0010`\u001a\u00020]H\u0086\b¢\u0006\u0004\b^\u0010_J\u0010\u0010b\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\ba\u0010\u0005J\u0010\u0010f\u001a\u00020cH\u0086\b¢\u0006\u0004\bd\u0010eJ\u0010\u0010j\u001a\u00020gH\u0086\b¢\u0006\u0004\bh\u0010iJ\u000f\u0010n\u001a\u00020kH\u0016¢\u0006\u0004\bl\u0010mJ\u0013\u0010p\u001a\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bo\u0010WJ\u0013\u0010r\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\bq\u0010\u0005J\u0013\u0010t\u001a\u00020\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\bs\u0010eJ\u0013\u0010v\u001a\u00020\u0012H\u0086\bø\u0001\u0000¢\u0006\u0004\bu\u0010iJ\u0018\u0010x\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\bw\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010y\u0012\u0004\bz\u0010{\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/UInt;", "", "", "data", "constructor-impl", "(I)I", "other", "and-WZ4Q5Ns", "(II)I", "and", "Lkotlin/UByte;", "compareTo-7apg3OU", "(IB)I", "compareTo", "compareTo-WZ4Q5Ns", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(IJ)I", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(IS)I", "dec-pVg5ArA", "dec", "div-7apg3OU", TtmlNode.TAG_DIV, "div-WZ4Q5Ns", "div-VKZWuLQ", "(IJ)J", "div-xj2QHRw", "", "", "equals-impl", "(ILjava/lang/Object;)Z", "equals", "floorDiv-7apg3OU", "floorDiv", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "floorDiv-xj2QHRw", "hashCode-impl", "hashCode", "inc-pVg5ArA", "inc", "inv-pVg5ArA", "inv", "minus-7apg3OU", "minus", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "minus-xj2QHRw", "mod-7apg3OU", "(IB)B", "mod", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "mod-xj2QHRw", "(IS)S", "or-WZ4Q5Ns", "or", "plus-7apg3OU", "plus", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "plus-xj2QHRw", "Lkotlin/ranges/UIntRange;", "rangeTo-WZ4Q5Ns", "(II)Lkotlin/ranges/UIntRange;", "rangeTo", "rangeUntil-WZ4Q5Ns", "rangeUntil", "rem-7apg3OU", "rem", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "rem-xj2QHRw", "bitCount", "shl-pVg5ArA", "shl", "shr-pVg5ArA", "shr", "times-7apg3OU", "times", "times-WZ4Q5Ns", "times-VKZWuLQ", "times-xj2QHRw", "", "toByte-impl", "(I)B", "toByte", "", "toDouble-impl", "(I)D", "toDouble", "", "toFloat-impl", "(I)F", "toFloat", "toInt-impl", "toInt", "", "toLong-impl", "(I)J", "toLong", "", "toShort-impl", "(I)S", "toShort", "", "toString-impl", "(I)Ljava/lang/String;", "toString", "toUByte-w2LRezQ", "toUByte", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "toUShort-Mh2AYeg", "toUShort", "xor-WZ4Q5Ns", "xor", "I", "getData$annotations", "()V", "Companion"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
public final class UInt implements Comparable<UInt> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MAX_VALUE = -1;
    public static final int MIN_VALUE = 0;
    public static final int SIZE_BITS = 32;
    public static final int SIZE_BYTES = 4;
    private final int data;

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1971constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1978equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1983hashCodeimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m2011toByteimpl(int i) {
        return (byte) i;
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m2014toIntimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m2015toLongimpl(int i) {
        return ((long) i) & KeyboardMap.kValueMask;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m2016toShortimpl(int i) {
        return (short) i;
    }

    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m2019toUIntpVg5ArA(int i) {
        return i;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(UInt uInt) {
        return UnsignedKt.uintCompare(getData(), uInt.getData());
    }

    private /* synthetic */ UInt(int i) {
        this.data = i;
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087Tø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\n\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/UInt$Companion;", "", "<init>", "()V", "Lkotlin/UInt;", "MAX_VALUE", "I", "MIN_VALUE", "", "SIZE_BITS", "SIZE_BYTES"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m1966compareTo7apg3OU(int i, byte b) {
        return Integer.compare(i ^ Integer.MIN_VALUE, m1971constructorimpl(b & 255) ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m1970compareToxj2QHRw(int i, short s) {
        return Integer.compare(i ^ Integer.MIN_VALUE, m1971constructorimpl(s & UShort.MAX_VALUE) ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private int m1968compareToWZ4Q5Ns(int i) {
        return UnsignedKt.uintCompare(getData(), i);
    }

    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static int m1969compareToWZ4Q5Ns(int i, int i2) {
        return UnsignedKt.uintCompare(i, i2);
    }

    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m1967compareToVKZWuLQ(int i, long j) {
        return Long.compare(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask) ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m1995plus7apg3OU(int i, byte b) {
        return m1971constructorimpl(i + m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m1998plusxj2QHRw(int i, short s) {
        return m1971constructorimpl(i + m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m1997plusWZ4Q5Ns(int i, int i2) {
        return m1971constructorimpl(i + i2);
    }

    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m1996plusVKZWuLQ(int i, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask) + j);
    }

    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m1986minus7apg3OU(int i, byte b) {
        return m1971constructorimpl(i - m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m1989minusxj2QHRw(int i, short s) {
        return m1971constructorimpl(i - m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m1988minusWZ4Q5Ns(int i, int i2) {
        return m1971constructorimpl(i - i2);
    }

    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m1987minusVKZWuLQ(int i, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask) - j);
    }

    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m2007times7apg3OU(int i, byte b) {
        return m1971constructorimpl(i * m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m2010timesxj2QHRw(int i, short s) {
        return m1971constructorimpl(i * m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m2009timesWZ4Q5Ns(int i, int i2) {
        return m1971constructorimpl(i * i2);
    }

    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m2008timesVKZWuLQ(int i, long j) {
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask) * j);
    }

    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m1973div7apg3OU(int i, byte b) {
        return UByte$$ExternalSyntheticBackport0.m$1(i, m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m1976divxj2QHRw(int i, short s) {
        return UByte$$ExternalSyntheticBackport0.m$1(i, m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m1975divWZ4Q5Ns(int i, int i2) {
        return UnsignedKt.m2227uintDivideJ1ME1BU(i, i2);
    }

    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m1974divVKZWuLQ(int i, long j) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask), j);
    }

    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m2001rem7apg3OU(int i, byte b) {
        return UByte$$ExternalSyntheticBackport0.m(i, m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m2004remxj2QHRw(int i, short s) {
        return UByte$$ExternalSyntheticBackport0.m(i, m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m2003remWZ4Q5Ns(int i, int i2) {
        return UnsignedKt.m2228uintRemainderJ1ME1BU(i, i2);
    }

    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m2002remVKZWuLQ(int i, long j) {
        return UByte$$ExternalSyntheticBackport0.m1941m(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask), j);
    }

    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m1979floorDiv7apg3OU(int i, byte b) {
        return UByte$$ExternalSyntheticBackport0.m$1(i, m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m1982floorDivxj2QHRw(int i, short s) {
        return UByte$$ExternalSyntheticBackport0.m$1(i, m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m1981floorDivWZ4Q5Ns(int i, int i2) {
        return UByte$$ExternalSyntheticBackport0.m$1(i, i2);
    }

    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m1980floorDivVKZWuLQ(int i, long j) {
        return UByte$$ExternalSyntheticBackport0.m$1(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask), j);
    }

    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m1990mod7apg3OU(int i, byte b) {
        return UByte.m1890constructorimpl((byte) UByte$$ExternalSyntheticBackport0.m(i, m1971constructorimpl(b & 255)));
    }

    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m1993modxj2QHRw(int i, short s) {
        return UShort.m2157constructorimpl((short) UByte$$ExternalSyntheticBackport0.m(i, m1971constructorimpl(s & UShort.MAX_VALUE)));
    }

    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m1992modWZ4Q5Ns(int i, int i2) {
        return UByte$$ExternalSyntheticBackport0.m(i, i2);
    }

    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m1991modVKZWuLQ(int i, long j) {
        return UByte$$ExternalSyntheticBackport0.m1941m(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask), j);
    }

    /* JADX INFO: renamed from: inc-pVg5ArA, reason: not valid java name */
    private static final int m1984incpVg5ArA(int i) {
        return m1971constructorimpl(i + 1);
    }

    /* JADX INFO: renamed from: dec-pVg5ArA, reason: not valid java name */
    private static final int m1972decpVg5ArA(int i) {
        return m1971constructorimpl(i - 1);
    }

    /* JADX INFO: renamed from: rangeTo-WZ4Q5Ns, reason: not valid java name */
    private static final UIntRange m1999rangeToWZ4Q5Ns(int i, int i2) {
        return new UIntRange(i, i2, null);
    }

    /* JADX INFO: renamed from: rangeUntil-WZ4Q5Ns, reason: not valid java name */
    private static final UIntRange m2000rangeUntilWZ4Q5Ns(int i, int i2) {
        return URangesKt.m3145untilJ1ME1BU(i, i2);
    }

    /* JADX INFO: renamed from: shl-pVg5ArA, reason: not valid java name */
    private static final int m2005shlpVg5ArA(int i, int i2) {
        return m1971constructorimpl(i << i2);
    }

    /* JADX INFO: renamed from: shr-pVg5ArA, reason: not valid java name */
    private static final int m2006shrpVg5ArA(int i, int i2) {
        return m1971constructorimpl(i >>> i2);
    }

    /* JADX INFO: renamed from: and-WZ4Q5Ns, reason: not valid java name */
    private static final int m1964andWZ4Q5Ns(int i, int i2) {
        return m1971constructorimpl(i & i2);
    }

    /* JADX INFO: renamed from: or-WZ4Q5Ns, reason: not valid java name */
    private static final int m1994orWZ4Q5Ns(int i, int i2) {
        return m1971constructorimpl(i | i2);
    }

    /* JADX INFO: renamed from: xor-WZ4Q5Ns, reason: not valid java name */
    private static final int m2022xorWZ4Q5Ns(int i, int i2) {
        return m1971constructorimpl(i ^ i2);
    }

    /* JADX INFO: renamed from: inv-pVg5ArA, reason: not valid java name */
    private static final int m1985invpVg5ArA(int i) {
        return m1971constructorimpl(~i);
    }

    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m2018toUBytew2LRezQ(int i) {
        return UByte.m1890constructorimpl((byte) i);
    }

    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m2021toUShortMh2AYeg(int i) {
        return UShort.m2157constructorimpl((short) i);
    }

    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m2020toULongsVKNKU(int i) {
        return ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m2013toFloatimpl(int i) {
        return (float) UnsignedKt.uintToDouble(i);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m2012toDoubleimpl(int i) {
        return UnsignedKt.uintToDouble(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2017toStringimpl(int i) {
        return String.valueOf(((long) i) & KeyboardMap.kValueMask);
    }

    public final String toString() {
        return m2017toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ int getData() {
        return this.data;
    }

    public final int hashCode() {
        return m1983hashCodeimpl(this.data);
    }

    public final boolean equals(Object obj) {
        return m1977equalsimpl(this.data, obj);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1977equalsimpl(int i, Object obj) {
        return (obj instanceof UInt) && i == ((UInt) obj).getData();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UInt m1965boximpl(int i) {
        return new UInt(i);
    }
}
