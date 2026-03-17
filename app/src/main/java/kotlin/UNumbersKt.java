package kotlin;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0005H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\bH\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u000bH\u0086\b¢\u0006\u0004\b\f\u0010\r\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\u0005H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0007\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\bH\u0086\b¢\u0006\u0004\b\u0011\u0010\n\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\u000bH\u0086\b¢\u0006\u0004\b\u0012\u0010\r\u001a\u0014\u0010\u0014\u001a\u00020\u0001*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0003\u001a\u0014\u0010\u0014\u001a\u00020\u0001*\u00020\u0005H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0007\u001a\u0014\u0010\u0014\u001a\u00020\u0001*\u00020\bH\u0086\b¢\u0006\u0004\b\u0016\u0010\n\u001a\u0014\u0010\u0014\u001a\u00020\u0001*\u00020\u000bH\u0086\b¢\u0006\u0004\b\u0017\u0010\r\u001a\u001c\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001c\u0010\u001b\u001a\u00020\b*\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001c\u0010\u001b\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b \u0010!\u001a\u001c\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\"\u0010\u001a\u001a\u001c\u0010#\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b$\u0010\u001d\u001a\u001c\u0010#\u001a\u00020\b*\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b%\u0010\u001f\u001a\u001c\u0010#\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b&\u0010!\u001a\u0014\u0010)\u001a\u00020\u0000*\u00020\u0000H\u0086\b¢\u0006\u0004\b'\u0010(\u001a\u0014\u0010)\u001a\u00020\u0005*\u00020\u0005H\u0086\b¢\u0006\u0004\b*\u0010\u0007\u001a\u0014\u0010)\u001a\u00020\b*\u00020\bH\u0086\b¢\u0006\u0004\b+\u0010,\u001a\u0014\u0010)\u001a\u00020\u000b*\u00020\u000bH\u0086\b¢\u0006\u0004\b-\u0010.\u001a\u0014\u00100\u001a\u00020\u0000*\u00020\u0000H\u0086\b¢\u0006\u0004\b/\u0010(\u001a\u0014\u00100\u001a\u00020\u0005*\u00020\u0005H\u0086\b¢\u0006\u0004\b1\u0010\u0007\u001a\u0014\u00100\u001a\u00020\b*\u00020\bH\u0086\b¢\u0006\u0004\b2\u0010,\u001a\u0014\u00100\u001a\u00020\u000b*\u00020\u000bH\u0086\b¢\u0006\u0004\b3\u0010."}, d2 = {"Lkotlin/UByte;", "", "countLeadingZeroBits-7apg3OU", "(B)I", "countLeadingZeroBits", "Lkotlin/UInt;", "countLeadingZeroBits-WZ4Q5Ns", "(I)I", "Lkotlin/ULong;", "countLeadingZeroBits-VKZWuLQ", "(J)I", "Lkotlin/UShort;", "countLeadingZeroBits-xj2QHRw", "(S)I", "countOneBits-7apg3OU", "countOneBits", "countOneBits-WZ4Q5Ns", "countOneBits-VKZWuLQ", "countOneBits-xj2QHRw", "countTrailingZeroBits-7apg3OU", "countTrailingZeroBits", "countTrailingZeroBits-WZ4Q5Ns", "countTrailingZeroBits-VKZWuLQ", "countTrailingZeroBits-xj2QHRw", "bitCount", "rotateLeft-LxnNnR4", "(BI)B", "rotateLeft", "rotateLeft-V7xB4Y4", "(II)I", "rotateLeft-JSWoG40", "(JI)J", "rotateLeft-olVBNx4", "(SI)S", "rotateRight-LxnNnR4", "rotateRight", "rotateRight-V7xB4Y4", "rotateRight-JSWoG40", "rotateRight-olVBNx4", "takeHighestOneBit-7apg3OU", "(B)B", "takeHighestOneBit", "takeHighestOneBit-WZ4Q5Ns", "takeHighestOneBit-VKZWuLQ", "(J)J", "takeHighestOneBit-xj2QHRw", "(S)S", "takeLowestOneBit-7apg3OU", "takeLowestOneBit", "takeLowestOneBit-WZ4Q5Ns", "takeLowestOneBit-VKZWuLQ", "takeLowestOneBit-xj2QHRw"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UNumbersKt {
    /* JADX INFO: renamed from: countOneBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m2128countOneBitsWZ4Q5Ns(int i) {
        return Integer.bitCount(i);
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m2124countLeadingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m2132countTrailingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-WZ4Q5Ns, reason: not valid java name */
    private static final int m2144takeHighestOneBitWZ4Q5Ns(int i) {
        return UInt.m1971constructorimpl(Integer.highestOneBit(i));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-WZ4Q5Ns, reason: not valid java name */
    private static final int m2148takeLowestOneBitWZ4Q5Ns(int i) {
        return UInt.m1971constructorimpl(Integer.lowestOneBit(i));
    }

    /* JADX INFO: renamed from: rotateLeft-V7xB4Y4, reason: not valid java name */
    private static final int m2136rotateLeftV7xB4Y4(int i, int i2) {
        return UInt.m1971constructorimpl(Integer.rotateLeft(i, i2));
    }

    /* JADX INFO: renamed from: rotateRight-V7xB4Y4, reason: not valid java name */
    private static final int m2140rotateRightV7xB4Y4(int i, int i2) {
        return UInt.m1971constructorimpl(Integer.rotateRight(i, i2));
    }

    /* JADX INFO: renamed from: countOneBits-VKZWuLQ, reason: not valid java name */
    private static final int m2127countOneBitsVKZWuLQ(long j) {
        return Long.bitCount(j);
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-VKZWuLQ, reason: not valid java name */
    private static final int m2123countLeadingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-VKZWuLQ, reason: not valid java name */
    private static final int m2131countTrailingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-VKZWuLQ, reason: not valid java name */
    private static final long m2143takeHighestOneBitVKZWuLQ(long j) {
        return ULong.m2050constructorimpl(Long.highestOneBit(j));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-VKZWuLQ, reason: not valid java name */
    private static final long m2147takeLowestOneBitVKZWuLQ(long j) {
        return ULong.m2050constructorimpl(Long.lowestOneBit(j));
    }

    /* JADX INFO: renamed from: rotateLeft-JSWoG40, reason: not valid java name */
    private static final long m2134rotateLeftJSWoG40(long j, int i) {
        return ULong.m2050constructorimpl(Long.rotateLeft(j, i));
    }

    /* JADX INFO: renamed from: rotateRight-JSWoG40, reason: not valid java name */
    private static final long m2138rotateRightJSWoG40(long j, int i) {
        return ULong.m2050constructorimpl(Long.rotateRight(j, i));
    }

    /* JADX INFO: renamed from: countOneBits-7apg3OU, reason: not valid java name */
    private static final int m2126countOneBits7apg3OU(byte b) {
        return Integer.bitCount(UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-7apg3OU, reason: not valid java name */
    private static final int m2122countLeadingZeroBits7apg3OU(byte b) {
        return Integer.numberOfLeadingZeros(b & 255) - 24;
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-7apg3OU, reason: not valid java name */
    private static final int m2130countTrailingZeroBits7apg3OU(byte b) {
        return Integer.numberOfTrailingZeros(b | 256);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-7apg3OU, reason: not valid java name */
    private static final byte m2142takeHighestOneBit7apg3OU(byte b) {
        return UByte.m1890constructorimpl((byte) Integer.highestOneBit(b & 255));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-7apg3OU, reason: not valid java name */
    private static final byte m2146takeLowestOneBit7apg3OU(byte b) {
        return UByte.m1890constructorimpl((byte) Integer.lowestOneBit(b & 255));
    }

    /* JADX INFO: renamed from: rotateLeft-LxnNnR4, reason: not valid java name */
    private static final byte m2135rotateLeftLxnNnR4(byte b, int i) {
        return UByte.m1890constructorimpl(NumbersKt.rotateLeft(b, i));
    }

    /* JADX INFO: renamed from: rotateRight-LxnNnR4, reason: not valid java name */
    private static final byte m2139rotateRightLxnNnR4(byte b, int i) {
        return UByte.m1890constructorimpl(NumbersKt.rotateRight(b, i));
    }

    /* JADX INFO: renamed from: countOneBits-xj2QHRw, reason: not valid java name */
    private static final int m2129countOneBitsxj2QHRw(short s) {
        return Integer.bitCount(UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-xj2QHRw, reason: not valid java name */
    private static final int m2125countLeadingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfLeadingZeros(s & UShort.MAX_VALUE) - 16;
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-xj2QHRw, reason: not valid java name */
    private static final int m2133countTrailingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfTrailingZeros(s | UShort.MIN_VALUE);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-xj2QHRw, reason: not valid java name */
    private static final short m2145takeHighestOneBitxj2QHRw(short s) {
        return UShort.m2157constructorimpl((short) Integer.highestOneBit(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-xj2QHRw, reason: not valid java name */
    private static final short m2149takeLowestOneBitxj2QHRw(short s) {
        return UShort.m2157constructorimpl((short) Integer.lowestOneBit(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: rotateLeft-olVBNx4, reason: not valid java name */
    private static final short m2137rotateLeftolVBNx4(short s, int i) {
        return UShort.m2157constructorimpl(NumbersKt.rotateLeft(s, i));
    }

    /* JADX INFO: renamed from: rotateRight-olVBNx4, reason: not valid java name */
    private static final short m2141rotateRightolVBNx4(short s, int i) {
        return UShort.m2157constructorimpl(NumbersKt.rotateRight(s, i));
    }
}
