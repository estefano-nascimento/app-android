package kotlin.collections;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u001a'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u0013\u001a'\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001f\u0010\u0016\u001a'\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b \u0010\u0018\u001a'\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b!\u0010\u001a"}, d2 = {"Lkotlin/UByteArray;", "array", "", TtmlNode.LEFT, TtmlNode.RIGHT, "partition-4UcCI2c", "([BII)I", "partition", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "", "quickSort-4UcCI2c", "([BII)V", "quickSort", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray", "sortArray-oBK06Vg", "sortArray--nroSd4", "sortArray-Aa5vz7o"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UArraySortingKt {
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m2332partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM1952getw2LRezQ = UByteArray.m1952getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM1952getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m1952getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m1952getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM1952getw2LRezQ2 = UByteArray.m1952getw2LRezQ(bArr, i);
                UByteArray.m1957setVurrAj0(bArr, i, UByteArray.m1952getw2LRezQ(bArr, i2));
                UByteArray.m1957setVurrAj0(bArr, i2, bM1952getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m2336quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        while (true) {
            int iM2332partition4UcCI2c = m2332partition4UcCI2c(bArr, i, i2);
            int i3 = iM2332partition4UcCI2c - 1;
            if (i < i3) {
                m2336quickSort4UcCI2c(bArr, i, i3);
            }
            if (iM2332partition4UcCI2c >= i2) {
                return;
            } else {
                i = iM2332partition4UcCI2c;
            }
        }
    }

    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m2333partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM2215getMh2AYeg = UShortArray.m2215getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                short sM2215getMh2AYeg2 = UShortArray.m2215getMh2AYeg(sArr, i);
                i3 = sM2215getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(sM2215getMh2AYeg2 & UShort.MAX_VALUE, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m2215getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM2215getMh2AYeg3 = UShortArray.m2215getMh2AYeg(sArr, i);
                UShortArray.m2220set01HTLdE(sArr, i, UShortArray.m2215getMh2AYeg(sArr, i2));
                UShortArray.m2220set01HTLdE(sArr, i2, sM2215getMh2AYeg3);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m2337quickSortAa5vz7o(short[] sArr, int i, int i2) {
        while (true) {
            int iM2333partitionAa5vz7o = m2333partitionAa5vz7o(sArr, i, i2);
            int i3 = iM2333partitionAa5vz7o - 1;
            if (i < i3) {
                m2337quickSortAa5vz7o(sArr, i, i3);
            }
            if (iM2333partitionAa5vz7o >= i2) {
                return;
            } else {
                i = iM2333partitionAa5vz7o;
            }
        }
    }

    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m2334partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM2031getpVg5ArA = UIntArray.m2031getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compare(UIntArray.m2031getpVg5ArA(iArr, i) ^ Integer.MIN_VALUE, iM2031getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i++;
            }
            while (Integer.compare(UIntArray.m2031getpVg5ArA(iArr, i2) ^ Integer.MIN_VALUE, iM2031getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM2031getpVg5ArA2 = UIntArray.m2031getpVg5ArA(iArr, i);
                UIntArray.m2036setVXSXFK8(iArr, i, UIntArray.m2031getpVg5ArA(iArr, i2));
                UIntArray.m2036setVXSXFK8(iArr, i2, iM2031getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m2338quickSortoBK06Vg(int[] iArr, int i, int i2) {
        while (true) {
            int iM2334partitionoBK06Vg = m2334partitionoBK06Vg(iArr, i, i2);
            int i3 = iM2334partitionoBK06Vg - 1;
            if (i < i3) {
                m2338quickSortoBK06Vg(iArr, i, i3);
            }
            if (iM2334partitionoBK06Vg >= i2) {
                return;
            } else {
                i = iM2334partitionoBK06Vg;
            }
        }
    }

    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m2331partitionnroSd4(long[] jArr, int i, int i2) {
        long jM2110getsVKNKU = ULongArray.m2110getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compare(ULongArray.m2110getsVKNKU(jArr, i) ^ Long.MIN_VALUE, jM2110getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i++;
            }
            while (Long.compare(ULongArray.m2110getsVKNKU(jArr, i2) ^ Long.MIN_VALUE, jM2110getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM2110getsVKNKU2 = ULongArray.m2110getsVKNKU(jArr, i);
                ULongArray.m2115setk8EXiF4(jArr, i, ULongArray.m2110getsVKNKU(jArr, i2));
                ULongArray.m2115setk8EXiF4(jArr, i2, jM2110getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m2335quickSortnroSd4(long[] jArr, int i, int i2) {
        while (true) {
            int iM2331partitionnroSd4 = m2331partitionnroSd4(jArr, i, i2);
            int i3 = iM2331partitionnroSd4 - 1;
            if (i < i3) {
                m2335quickSortnroSd4(jArr, i, i3);
            }
            if (iM2331partitionnroSd4 >= i2) {
                return;
            } else {
                i = iM2331partitionnroSd4;
            }
        }
    }

    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m2340sortArray4UcCI2c(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "");
        m2336quickSort4UcCI2c(bArr, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m2341sortArrayAa5vz7o(short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(sArr, "");
        m2337quickSortAa5vz7o(sArr, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m2342sortArrayoBK06Vg(int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(iArr, "");
        m2338quickSortoBK06Vg(iArr, i, i2 - 1);
    }

    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m2339sortArraynroSd4(long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(jArr, "");
        m2335quickSortnroSd4(jArr, i, i2 - 1);
    }
}
