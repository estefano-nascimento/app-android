package com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.appsamurai.storyly.exoplayer2.common.util.ParsableByteArray;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class Sniffer {
    public static final int BRAND_HEIC = 1751476579;
    public static final int BRAND_QUICKTIME = 1903435808;
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, true, false);
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, false, false);
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput, boolean z) throws IOException {
        return sniffInternal(extractorInput, false, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean] */
    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z, boolean z2) throws IOException {
        ?? r4;
        boolean z3;
        ?? r42;
        boolean z4;
        long j;
        int i;
        ?? r43;
        long length = extractorInput.getLength();
        long j2 = -1;
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (length != -1 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = length;
        }
        int i2 = (int) j3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        ?? r8 = 0;
        int i3 = 0;
        boolean z5 = false;
        while (i3 < i2) {
            parsableByteArray.reset(8);
            if (!extractorInput.peekFully(parsableByteArray.getData(), r8, 8, true)) {
                break;
            }
            long unsignedInt = parsableByteArray.readUnsignedInt();
            int i4 = parsableByteArray.readInt();
            if (unsignedInt == 1) {
                extractorInput.peekFully(parsableByteArray.getData(), 8, 8);
                i = 16;
                parsableByteArray.setLimit(16);
                j = parsableByteArray.readLong();
            } else {
                if (unsignedInt == 0) {
                    long length2 = extractorInput.getLength();
                    if (length2 != j2) {
                        unsignedInt = (length2 - extractorInput.getPeekPosition()) + 8;
                    }
                }
                j = unsignedInt;
                i = 8;
            }
            long j4 = i;
            if (j < j4) {
                return r8;
            }
            i3 += i;
            if (i4 != 1836019574) {
                if (i4 != 1836019558 && i4 != 1836475768) {
                    if ((((long) i3) + j) - j4 >= i2) {
                        r4 = 0;
                        z3 = true;
                        break;
                    }
                    int i5 = (int) (j - j4);
                    i3 += i5;
                    if (i4 != 1718909296) {
                        r43 = 0;
                        r43 = 0;
                        if (i5 != 0) {
                            extractorInput.advancePeekPosition(i5);
                        }
                    } else {
                        if (i5 < 8) {
                            return false;
                        }
                        parsableByteArray.reset(i5);
                        extractorInput.peekFully(parsableByteArray.getData(), 0, i5);
                        int i6 = i5 / 4;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                z5 = z5;
                                break;
                            }
                            if (i7 == 1) {
                                parsableByteArray.skipBytes(4);
                            } else if (isCompatibleBrand(parsableByteArray.readInt(), z2)) {
                                z5 = true;
                                break;
                            }
                            i7++;
                        }
                        r43 = 0;
                        if (!z5) {
                            return false;
                        }
                    }
                } else {
                    r42 = r8;
                    z3 = true;
                    z4 = true;
                    break;
                }
            } else {
                i2 += (int) j;
                if (length != -1 && i2 > length) {
                    i2 = (int) length;
                }
                r43 = r8;
            }
            r8 = r43;
            j2 = -1;
            z5 = z5;
        }
        r4 = r8;
        z3 = true;
        z4 = r4 == true ? 1 : 0;
        r42 = r4;
        return (z5 && z == z4) ? z3 : r42;
    }

    private static boolean isCompatibleBrand(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : COMPATIBLE_BRANDS) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private Sniffer() {
    }
}
