package kotlin.comparisons;

import com.appsamurai.storyly.util.ui.blur.c;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u001d\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a(\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\n\u001a\u00020\t\"\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a(\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\r2\n\u0010\n\u001a\u00020\u0012\"\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00152\n\u0010\n\u001a\u00020\u001a\"\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a(\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001dH\u0086\b¢\u0006\u0004\b \u0010!\u001a!\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u001d2\n\u0010\n\u001a\u00020\"\"\u00020\u001d¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b%\u0010\u0004\u001a(\u0010&\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b'\u0010\b\u001a!\u0010&\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\n\u001a\u00020\t\"\u00020\u0000¢\u0006\u0004\b(\u0010\f\u001a\u001d\u0010&\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r¢\u0006\u0004\b)\u0010\u000f\u001a(\u0010&\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0086\b¢\u0006\u0004\b*\u0010\u0011\u001a!\u0010&\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\r2\n\u0010\n\u001a\u00020\u0012\"\u00020\r¢\u0006\u0004\b+\u0010\u0014\u001a\u001d\u0010&\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0015¢\u0006\u0004\b,\u0010\u0017\u001a(\u0010&\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H\u0086\b¢\u0006\u0004\b-\u0010\u0019\u001a!\u0010&\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00152\n\u0010\n\u001a\u00020\u001a\"\u00020\u0015¢\u0006\u0004\b.\u0010\u001c\u001a\u001d\u0010&\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d¢\u0006\u0004\b/\u0010\u001f\u001a(\u0010&\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001dH\u0086\b¢\u0006\u0004\b0\u0010!\u001a!\u0010&\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u001d2\n\u0010\n\u001a\u00020\"\"\u00020\u001d¢\u0006\u0004\b1\u0010$"}, d2 = {"Lkotlin/UByte;", "a", "b", "maxOf-Kr8caGY", "(BB)B", "maxOf", c.c, "maxOf-b33U2AM", "(BBB)B", "Lkotlin/UByteArray;", "other", "maxOf-Wr6uiD8", "(B[B)B", "Lkotlin/UInt;", "maxOf-J1ME1BU", "(II)I", "maxOf-WZ9TVnA", "(III)I", "Lkotlin/UIntArray;", "maxOf-Md2H83M", "(I[I)I", "Lkotlin/ULong;", "maxOf-eb3DHEI", "(JJ)J", "maxOf-sambcqE", "(JJJ)J", "Lkotlin/ULongArray;", "maxOf-R03FKyM", "(J[J)J", "Lkotlin/UShort;", "maxOf-5PvTz6A", "(SS)S", "maxOf-VKSA0NQ", "(SSS)S", "Lkotlin/UShortArray;", "maxOf-t1qELG4", "(S[S)S", "minOf-Kr8caGY", "minOf", "minOf-b33U2AM", "minOf-Wr6uiD8", "minOf-J1ME1BU", "minOf-WZ9TVnA", "minOf-Md2H83M", "minOf-eb3DHEI", "minOf-sambcqE", "minOf-R03FKyM", "minOf-5PvTz6A", "minOf-VKSA0NQ", "minOf-t1qELG4"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/comparisons/UComparisonsKt")
public class UComparisonsKt___UComparisonsKt {
    /* JADX INFO: renamed from: maxOf-J1ME1BU, reason: not valid java name */
    public static final int m3059maxOfJ1ME1BU(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) < 0 ? i2 : i;
    }

    /* JADX INFO: renamed from: maxOf-eb3DHEI, reason: not valid java name */
    public static final long m3067maxOfeb3DHEI(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0 ? j2 : j;
    }

    /* JADX INFO: renamed from: maxOf-Kr8caGY, reason: not valid java name */
    public static final byte m3060maxOfKr8caGY(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255) < 0 ? b2 : b;
    }

    /* JADX INFO: renamed from: maxOf-5PvTz6A, reason: not valid java name */
    public static final short m3058maxOf5PvTz6A(short s, short s2) {
        return Intrinsics.compare(s & UShort.MAX_VALUE, 65535 & s2) < 0 ? s2 : s;
    }

    /* JADX INFO: renamed from: maxOf-WZ9TVnA, reason: not valid java name */
    private static final int m3064maxOfWZ9TVnA(int i, int i2, int i3) {
        return UComparisonsKt.m3059maxOfJ1ME1BU(i, UComparisonsKt.m3059maxOfJ1ME1BU(i2, i3));
    }

    /* JADX INFO: renamed from: maxOf-sambcqE, reason: not valid java name */
    private static final long m3068maxOfsambcqE(long j, long j2, long j3) {
        return UComparisonsKt.m3067maxOfeb3DHEI(j, UComparisonsKt.m3067maxOfeb3DHEI(j2, j3));
    }

    /* JADX INFO: renamed from: maxOf-b33U2AM, reason: not valid java name */
    private static final byte m3066maxOfb33U2AM(byte b, byte b2, byte b3) {
        return UComparisonsKt.m3060maxOfKr8caGY(b, UComparisonsKt.m3060maxOfKr8caGY(b2, b3));
    }

    /* JADX INFO: renamed from: maxOf-VKSA0NQ, reason: not valid java name */
    private static final short m3063maxOfVKSA0NQ(short s, short s2, short s3) {
        return UComparisonsKt.m3058maxOf5PvTz6A(s, UComparisonsKt.m3058maxOf5PvTz6A(s2, s3));
    }

    /* JADX INFO: renamed from: maxOf-Md2H83M, reason: not valid java name */
    public static final int m3061maxOfMd2H83M(int i, int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "");
        int iM2032getSizeimpl = UIntArray.m2032getSizeimpl(iArr);
        for (int i2 = 0; i2 < iM2032getSizeimpl; i2++) {
            i = UComparisonsKt.m3059maxOfJ1ME1BU(i, UIntArray.m2031getpVg5ArA(iArr, i2));
        }
        return i;
    }

    /* JADX INFO: renamed from: maxOf-R03FKyM, reason: not valid java name */
    public static final long m3062maxOfR03FKyM(long j, long... jArr) {
        Intrinsics.checkNotNullParameter(jArr, "");
        int iM2111getSizeimpl = ULongArray.m2111getSizeimpl(jArr);
        for (int i = 0; i < iM2111getSizeimpl; i++) {
            j = UComparisonsKt.m3067maxOfeb3DHEI(j, ULongArray.m2110getsVKNKU(jArr, i));
        }
        return j;
    }

    /* JADX INFO: renamed from: maxOf-Wr6uiD8, reason: not valid java name */
    public static final byte m3065maxOfWr6uiD8(byte b, byte... bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        int iM1953getSizeimpl = UByteArray.m1953getSizeimpl(bArr);
        for (int i = 0; i < iM1953getSizeimpl; i++) {
            b = UComparisonsKt.m3060maxOfKr8caGY(b, UByteArray.m1952getw2LRezQ(bArr, i));
        }
        return b;
    }

    /* JADX INFO: renamed from: maxOf-t1qELG4, reason: not valid java name */
    public static final short m3069maxOft1qELG4(short s, short... sArr) {
        Intrinsics.checkNotNullParameter(sArr, "");
        int iM2216getSizeimpl = UShortArray.m2216getSizeimpl(sArr);
        for (int i = 0; i < iM2216getSizeimpl; i++) {
            s = UComparisonsKt.m3058maxOf5PvTz6A(s, UShortArray.m2215getMh2AYeg(sArr, i));
        }
        return s;
    }

    /* JADX INFO: renamed from: minOf-J1ME1BU, reason: not valid java name */
    public static final int m3071minOfJ1ME1BU(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) > 0 ? i2 : i;
    }

    /* JADX INFO: renamed from: minOf-eb3DHEI, reason: not valid java name */
    public static final long m3079minOfeb3DHEI(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) > 0 ? j2 : j;
    }

    /* JADX INFO: renamed from: minOf-Kr8caGY, reason: not valid java name */
    public static final byte m3072minOfKr8caGY(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255) > 0 ? b2 : b;
    }

    /* JADX INFO: renamed from: minOf-5PvTz6A, reason: not valid java name */
    public static final short m3070minOf5PvTz6A(short s, short s2) {
        return Intrinsics.compare(s & UShort.MAX_VALUE, 65535 & s2) > 0 ? s2 : s;
    }

    /* JADX INFO: renamed from: minOf-WZ9TVnA, reason: not valid java name */
    private static final int m3076minOfWZ9TVnA(int i, int i2, int i3) {
        return UComparisonsKt.m3071minOfJ1ME1BU(i, UComparisonsKt.m3071minOfJ1ME1BU(i2, i3));
    }

    /* JADX INFO: renamed from: minOf-sambcqE, reason: not valid java name */
    private static final long m3080minOfsambcqE(long j, long j2, long j3) {
        return UComparisonsKt.m3079minOfeb3DHEI(j, UComparisonsKt.m3079minOfeb3DHEI(j2, j3));
    }

    /* JADX INFO: renamed from: minOf-b33U2AM, reason: not valid java name */
    private static final byte m3078minOfb33U2AM(byte b, byte b2, byte b3) {
        return UComparisonsKt.m3072minOfKr8caGY(b, UComparisonsKt.m3072minOfKr8caGY(b2, b3));
    }

    /* JADX INFO: renamed from: minOf-VKSA0NQ, reason: not valid java name */
    private static final short m3075minOfVKSA0NQ(short s, short s2, short s3) {
        return UComparisonsKt.m3070minOf5PvTz6A(s, UComparisonsKt.m3070minOf5PvTz6A(s2, s3));
    }

    /* JADX INFO: renamed from: minOf-Md2H83M, reason: not valid java name */
    public static final int m3073minOfMd2H83M(int i, int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "");
        int iM2032getSizeimpl = UIntArray.m2032getSizeimpl(iArr);
        for (int i2 = 0; i2 < iM2032getSizeimpl; i2++) {
            i = UComparisonsKt.m3071minOfJ1ME1BU(i, UIntArray.m2031getpVg5ArA(iArr, i2));
        }
        return i;
    }

    /* JADX INFO: renamed from: minOf-R03FKyM, reason: not valid java name */
    public static final long m3074minOfR03FKyM(long j, long... jArr) {
        Intrinsics.checkNotNullParameter(jArr, "");
        int iM2111getSizeimpl = ULongArray.m2111getSizeimpl(jArr);
        for (int i = 0; i < iM2111getSizeimpl; i++) {
            j = UComparisonsKt.m3079minOfeb3DHEI(j, ULongArray.m2110getsVKNKU(jArr, i));
        }
        return j;
    }

    /* JADX INFO: renamed from: minOf-Wr6uiD8, reason: not valid java name */
    public static final byte m3077minOfWr6uiD8(byte b, byte... bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        int iM1953getSizeimpl = UByteArray.m1953getSizeimpl(bArr);
        for (int i = 0; i < iM1953getSizeimpl; i++) {
            b = UComparisonsKt.m3072minOfKr8caGY(b, UByteArray.m1952getw2LRezQ(bArr, i));
        }
        return b;
    }

    /* JADX INFO: renamed from: minOf-t1qELG4, reason: not valid java name */
    public static final short m3081minOft1qELG4(short s, short... sArr) {
        Intrinsics.checkNotNullParameter(sArr, "");
        int iM2216getSizeimpl = UShortArray.m2216getSizeimpl(sArr);
        for (int i = 0; i < iM2216getSizeimpl; i++) {
            s = UComparisonsKt.m3070minOf5PvTz6A(s, UShortArray.m2215getMh2AYeg(sArr, i));
        }
        return s;
    }
}
