package org.bouncycastle.math.ec;

import android.R;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.AdkSettings;
import com.google.common.base.Ascii;
import com.google.common.primitives.Shorts;
import io.flutter.embedding.android.KeyboardMap;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
class LongArray implements Cloneable {
    private static final short[] INTERLEAVE2_TABLE = {0, 1, 4, 5, 16, 17, 20, 21, 64, 65, 68, 69, 80, 81, 84, 85, 256, 257, 260, 261, 272, 273, 276, 277, 320, 321, 324, 325, 336, 337, 340, 341, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL, 1025, 1028, 1029, 1040, 1041, 1044, 1045, 1088, 1089, 1092, 1093, 1104, 1105, 1108, 1109, 1280, 1281, 1284, 1285, 1296, 1297, 1300, 1301, 1344, 1345, 1348, 1349, 1360, 1361, 1364, 1365, 4096, 4097, 4100, 4101, 4112, 4113, 4116, 4117, 4160, 4161, 4164, 4165, 4176, 4177, 4180, 4181, 4352, 4353, 4356, 4357, 4368, 4369, 4372, 4373, 4416, 4417, 4420, 4421, 4432, 4433, 4436, 4437, 5120, 5121, 5124, 5125, 5136, 5137, 5140, 5141, 5184, 5185, 5188, 5189, 5200, 5201, 5204, 5205, 5376, 5377, 5380, 5381, 5392, 5393, 5396, 5397, 5440, 5441, 5444, 5445, 5456, 5457, 5460, 5461, Shorts.MAX_POWER_OF_TWO, 16385, 16388, 16389, 16400, 16401, 16404, 16405, 16448, 16449, 16452, 16453, 16464, 16465, 16468, 16469, 16640, 16641, 16644, 16645, 16656, 16657, 16660, 16661, 16704, 16705, 16708, 16709, 16720, 16721, 16724, 16725, 17408, 17409, 17412, 17413, 17424, 17425, 17428, 17429, 17472, 17473, 17476, 17477, 17488, 17489, 17492, 17493, 17664, 17665, 17668, 17669, 17680, 17681, 17684, 17685, 17728, 17729, 17732, 17733, 17744, 17745, 17748, 17749, 20480, 20481, 20484, 20485, 20496, 20497, 20500, 20501, 20544, 20545, 20548, 20549, 20560, 20561, 20564, 20565, 20736, 20737, 20740, 20741, 20752, 20753, 20756, 20757, 20800, 20801, 20804, 20805, 20816, 20817, 20820, 20821, 21504, 21505, 21508, 21509, 21520, 21521, 21524, 21525, 21568, 21569, 21572, 21573, 21584, 21585, 21588, 21589, 21760, 21761, 21764, 21765, 21776, 21777, 21780, 21781, 21824, 21825, 21828, 21829, 21840, 21841, 21844, 21845};
    private static final int[] INTERLEAVE3_TABLE = {0, 1, 8, 9, 64, 65, 72, 73, 512, 513, 520, 521, 576, 577, 584, 585, 4096, 4097, 4104, 4105, 4160, 4161, 4168, 4169, 4608, 4609, 4616, 4617, 4672, 4673, 4680, 4681, 32768, 32769, 32776, 32777, 32832, 32833, 32840, 32841, 33280, 33281, 33288, 33289, 33344, 33345, 33352, 33353, 36864, 36865, 36872, 36873, 36928, 36929, 36936, 36937, 37376, 37377, 37384, 37385, 37440, 37441, 37448, 37449, 262144, 262145, 262152, 262153, 262208, 262209, 262216, 262217, 262656, 262657, 262664, 262665, 262720, 262721, 262728, 262729, 266240, 266241, 266248, 266249, 266304, 266305, 266312, 266313, 266752, 266753, 266760, 266761, 266816, 266817, 266824, 266825, 294912, 294913, 294920, 294921, 294976, 294977, 294984, 294985, 295424, 295425, 295432, 295433, 295488, 295489, 295496, 295497, 299008, 299009, 299016, 299017, 299072, 299073, 299080, 299081, 299520, 299521, 299528, 299529, 299584, 299585, 299592, 299593};
    private static final int[] INTERLEAVE4_TABLE = {0, 1, 16, 17, 256, TsExtractor.TS_STREAM_TYPE_AIT, 272, 273, 4096, 4097, 4112, 4113, 4352, 4353, 4368, 4369, C.DEFAULT_BUFFER_SEGMENT_SIZE, 65537, 65552, 65553, 65792, 65793, 65808, 65809, 69632, 69633, 69648, 69649, 69888, 69889, 69904, 69905, 1048576, 1048577, 1048592, 1048593, 1048832, 1048833, 1048848, 1048849, 1052672, 1052673, 1052688, 1052689, 1052928, 1052929, 1052944, 1052945, 1114112, 1114113, 1114128, 1114129, 1114368, 1114369, 1114384, 1114385, 1118208, 1118209, 1118224, 1118225, 1118464, 1118465, 1118480, 1118481, 16777216, 16777217, 16777232, 16777233, 16777472, 16777473, 16777488, 16777489, 16781312, 16781313, 16781328, 16781329, 16781568, 16781569, 16781584, 16781585, R.attr.theme, R.attr.label, R.attr.exported, R.attr.process, R.attr.transcriptMode, R.attr.cacheColorHint, R.attr.childIndicatorRight, R.attr.childDivider, 16846848, 16846849, 16846864, 16846865, 16847104, 16847105, 16847120, 16847121, R.raw.loaderror, R.raw.nodomain, 17825808, 17825809, 17826048, 17826049, 17826064, 17826065, 17829888, 17829889, 17829904, 17829905, 17830144, 17830145, 17830160, 17830161, R.bool.config_sendPackageName, R.bool.config_showDefaultAssistant, R.bool.allow_test_udfps, R.bool.auto_data_switch_ping_test_before_switch, R.bool.config_cecRoutingControl_userConfigurable, R.bool.config_cecSetMenuLanguageDisabled_allowed, R.bool.config_cecSystemAudioModeMutingDisabled_allowed, R.bool.config_cecSystemAudioModeMutingDisabled_default, 17895424, 17895425, 17895440, 17895441, 17895680, 17895681, 17895696, 17895697, 268435456, 268435457, 268435472, 268435473, 268435712, 268435713, 268435728, 268435729, 268439552, 268439553, 268439568, 268439569, 268439808, 268439809, 268439824, 268439825, 268500992, 268500993, 268501008, 268501009, 268501248, 268501249, 268501264, 268501265, 268505088, 268505089, 268505104, 268505105, 268505344, 268505345, 268505360, 268505361, 269484032, 269484033, 269484048, 269484049, 269484288, 269484289, 269484304, 269484305, 269488128, 269488129, 269488144, 269488145, 269488384, 269488385, 269488400, 269488401, 269549568, 269549569, 269549584, 269549585, 269549824, 269549825, 269549840, 269549841, 269553664, 269553665, 269553680, 269553681, 269553920, 269553921, 269553936, 269553937, 285212672, 285212673, 285212688, 285212689, 285212928, 285212929, 285212944, 285212945, 285216768, 285216769, 285216784, 285216785, 285217024, 285217025, 285217040, 285217041, 285278208, 285278209, 285278224, 285278225, 285278464, 285278465, 285278480, 285278481, 285282304, 285282305, 285282320, 285282321, 285282560, 285282561, 285282576, 285282577, 286261248, 286261249, 286261264, 286261265, 286261504, 286261505, 286261520, 286261521, 286265344, 286265345, 286265360, 286265361, 286265600, 286265601, 286265616, 286265617, 286326784, 286326785, 286326800, 286326801, 286327040, 286327041, 286327056, 286327057, 286330880, 286330881, 286330896, 286330897, 286331136, 286331137, 286331152, 286331153};
    private static final int[] INTERLEAVE5_TABLE = {0, 1, 32, 33, 1024, 1025, 1056, 1057, 32768, 32769, 32800, 32801, 33792, 33793, 33824, 33825, 1048576, 1048577, 1048608, 1048609, 1049600, 1049601, 1049632, 1049633, 1081344, 1081345, 1081376, 1081377, 1082368, 1082369, 1082400, 1082401, 33554432, 33554433, 33554464, 33554465, 33555456, 33555457, 33555488, 33555489, 33587200, 33587201, 33587232, 33587233, 33588224, 33588225, 33588256, 33588257, 34603008, 34603009, 34603040, 34603041, 34604032, 34604033, 34604064, 34604065, 34635776, 34635777, 34635808, 34635809, 34636800, 34636801, 34636832, 34636833, 1073741824, 1073741825, 1073741856, 1073741857, 1073742848, 1073742849, 1073742880, 1073742881, 1073774592, 1073774593, 1073774624, 1073774625, 1073775616, 1073775617, 1073775648, 1073775649, 1074790400, 1074790401, 1074790432, 1074790433, 1074791424, 1074791425, 1074791456, 1074791457, 1074823168, 1074823169, 1074823200, 1074823201, 1074824192, 1074824193, 1074824224, 1074824225, 1107296256, 1107296257, 1107296288, 1107296289, 1107297280, 1107297281, 1107297312, 1107297313, 1107329024, 1107329025, 1107329056, 1107329057, 1107330048, 1107330049, 1107330080, 1107330081, 1108344832, 1108344833, 1108344864, 1108344865, 1108345856, 1108345857, 1108345888, 1108345889, 1108377600, 1108377601, 1108377632, 1108377633, 1108378624, 1108378625, 1108378656, 1108378657};
    private static final long[] INTERLEAVE7_TABLE;
    private static final String ZEROES = "0000000000000000000000000000000000000000000000000000000000000000";
    static final byte[] bitLengths;
    private long[] m_ints;

    public String toString() {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return AdkSettings.PLATFORM_TYPE_MOBILE;
        }
        int i = usedLength - 1;
        StringBuffer stringBuffer = new StringBuffer(Long.toBinaryString(this.m_ints[i]));
        while (true) {
            i--;
            if (i < 0) {
                return stringBuffer.toString();
            }
            String binaryString = Long.toBinaryString(this.m_ints[i]);
            int length = binaryString.length();
            if (length < 64) {
                stringBuffer.append(ZEROES.substring(length));
            }
            stringBuffer.append(binaryString);
        }
    }

    public BigInteger toBigInteger() {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return ECConstants.ZERO;
        }
        int i = usedLength - 1;
        long j = this.m_ints[i];
        byte[] bArr = new byte[8];
        int i2 = 0;
        boolean z = false;
        for (int i3 = 7; i3 >= 0; i3--) {
            byte b = (byte) (j >>> (i3 * 8));
            if (z || b != 0) {
                bArr[i2] = b;
                i2++;
                z = true;
            }
        }
        byte[] bArr2 = new byte[(i * 8) + i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr2[i4] = bArr[i4];
        }
        for (int i5 = usedLength - 2; i5 >= 0; i5--) {
            long j2 = this.m_ints[i5];
            int i6 = 7;
            while (i6 >= 0) {
                bArr2[i2] = (byte) (j2 >>> (i6 * 8));
                i6--;
                i2++;
            }
        }
        return new BigInteger(1, bArr2);
    }

    public boolean testBitZero() {
        long[] jArr = this.m_ints;
        return jArr.length > 0 && (jArr[0] & 1) != 0;
    }

    public LongArray square(int i, int[] iArr) {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return this;
        }
        int i2 = usedLength << 1;
        long[] jArr = new long[i2];
        for (int i3 = 0; i3 < i2; i3 += 2) {
            long j = this.m_ints[i3 >>> 1];
            jArr[i3] = interleave2_32to64((int) j);
            jArr[i3 + 1] = interleave2_32to64((int) (j >>> 32));
        }
        return new LongArray(jArr, 0, i2);
    }

    public void reduce(int i, int[] iArr) {
        long[] jArr = this.m_ints;
        int iReduceInPlace = reduceInPlace(jArr, 0, jArr.length, i, iArr);
        if (iReduceInPlace < jArr.length) {
            long[] jArr2 = new long[iReduceInPlace];
            this.m_ints = jArr2;
            System.arraycopy(jArr, 0, jArr2, 0, iReduceInPlace);
        }
    }

    public LongArray multiply(LongArray longArray, int i, int[] iArr) {
        int i2;
        int i3;
        LongArray longArray2;
        LongArray longArray3;
        long[] jArr;
        int i4;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = longArray.degree();
        if (iDegree2 == 0) {
            return longArray;
        }
        if (iDegree > iDegree2) {
            i3 = iDegree;
            i2 = iDegree2;
            longArray3 = this;
            longArray2 = longArray;
        } else {
            i2 = iDegree;
            i3 = iDegree2;
            longArray2 = this;
            longArray3 = longArray;
        }
        int i5 = (i2 + 63) >>> 6;
        int i6 = (i3 + 63) >>> 6;
        int i7 = ((i2 + i3) + 62) >>> 6;
        if (i5 == 1) {
            long j = longArray2.m_ints[0];
            if (j == 1) {
                return longArray3;
            }
            long[] jArr2 = new long[i7];
            multiplyWord(j, longArray3.m_ints, i6, jArr2, 0);
            return new LongArray(jArr2, 0, i7);
        }
        int i8 = (i3 + 70) >>> 6;
        int[] iArr2 = new int[16];
        int i9 = i8 << 4;
        long[] jArr3 = new long[i9];
        iArr2[1] = i8;
        System.arraycopy(longArray3.m_ints, 0, jArr3, i8, i6);
        int i10 = 2;
        int i11 = i8;
        for (int i12 = 16; i10 < i12; i12 = 16) {
            i11 += i8;
            iArr2[i10] = i11;
            if ((i10 & 1) == 0) {
                jArr = jArr3;
                i4 = i9;
                shiftUp(jArr3, i11 >>> 1, jArr3, i11, i8, 1);
            } else {
                jArr = jArr3;
                i4 = i9;
                add(jArr, i8, jArr, i11 - i8, jArr3, i11, i8);
            }
            i10++;
            i9 = i4;
            jArr3 = jArr;
        }
        long[] jArr4 = jArr3;
        int i13 = i9;
        long[] jArr5 = new long[i13];
        shiftUp(jArr4, 0, jArr5, 0, i13, 4);
        long[] jArr6 = longArray2.m_ints;
        int i14 = i7 << 3;
        long[] jArr7 = new long[i14];
        for (int i15 = 0; i15 < i5; i15++) {
            int i16 = i15;
            long j2 = jArr6[i15];
            while (true) {
                addBoth(jArr7, i16, jArr4, iArr2[((int) j2) & 15], jArr5, iArr2[((int) (j2 >>> 4)) & 15], i8);
                j2 >>>= 8;
                if (j2 == 0) {
                    break;
                }
                i16 += i7;
            }
        }
        while (true) {
            i14 -= i7;
            if (i14 == 0) {
                return new LongArray(jArr7, 0, i7);
            }
            addShiftedUp(jArr7, i14 - i7, jArr7, i14, i7, 8);
        }
    }

    public LongArray modSquareN(int i, int i2, int[] iArr) {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return this;
        }
        int i3 = ((i2 + 63) >>> 6) << 1;
        long[] jArr = new long[i3];
        System.arraycopy(this.m_ints, 0, jArr, 0, usedLength);
        while (true) {
            i--;
            if (i < 0) {
                return new LongArray(jArr, 0, usedLength);
            }
            squareInPlace(jArr, usedLength, i2, iArr);
            usedLength = reduceInPlace(jArr, 0, i3, i2, iArr);
        }
    }

    public LongArray modSquare(int i, int[] iArr) {
        int usedLength = getUsedLength();
        if (usedLength == 0) {
            return this;
        }
        int i2 = usedLength << 1;
        long[] jArr = new long[i2];
        for (int i3 = 0; i3 < i2; i3 += 2) {
            long j = this.m_ints[i3 >>> 1];
            jArr[i3] = interleave2_32to64((int) j);
            jArr[i3 + 1] = interleave2_32to64((int) (j >>> 32));
        }
        return new LongArray(jArr, 0, reduceInPlace(jArr, 0, i2, i, iArr));
    }

    public LongArray modReduce(int i, int[] iArr) {
        long[] jArrClone = Arrays.clone(this.m_ints);
        return new LongArray(jArrClone, 0, reduceInPlace(jArrClone, 0, jArrClone.length, i, iArr));
    }

    public LongArray modMultiplyLD(LongArray longArray, int i, int[] iArr) {
        int i2;
        int i3;
        LongArray longArray2;
        LongArray longArray3;
        long[] jArr;
        int i4;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = longArray.degree();
        if (iDegree2 == 0) {
            return longArray;
        }
        if (iDegree > iDegree2) {
            i3 = iDegree;
            i2 = iDegree2;
            longArray3 = this;
            longArray2 = longArray;
        } else {
            i2 = iDegree;
            i3 = iDegree2;
            longArray2 = this;
            longArray3 = longArray;
        }
        int i5 = (i2 + 63) >>> 6;
        int i6 = (i3 + 63) >>> 6;
        int i7 = ((i2 + i3) + 62) >>> 6;
        if (i5 == 1) {
            long j = longArray2.m_ints[0];
            if (j == 1) {
                return longArray3;
            }
            long[] jArr2 = new long[i7];
            multiplyWord(j, longArray3.m_ints, i6, jArr2, 0);
            return reduceResult(jArr2, 0, i7, i, iArr);
        }
        int i8 = (i3 + 70) >>> 6;
        int[] iArr2 = new int[16];
        int i9 = i8 << 4;
        long[] jArr3 = new long[i9];
        iArr2[1] = i8;
        System.arraycopy(longArray3.m_ints, 0, jArr3, i8, i6);
        int i10 = 2;
        int i11 = i8;
        while (i10 < 16) {
            i11 += i8;
            iArr2[i10] = i11;
            if ((i10 & 1) == 0) {
                jArr = jArr3;
                i4 = i9;
                shiftUp(jArr3, i11 >>> 1, jArr3, i11, i8, 1);
            } else {
                jArr = jArr3;
                i4 = i9;
                add(jArr, i8, jArr3, i11 - i8, jArr, i11, i8);
            }
            i10++;
            i9 = i4;
            jArr3 = jArr;
        }
        long[] jArr4 = jArr3;
        int i12 = i9;
        long[] jArr5 = new long[i12];
        shiftUp(jArr4, 0, jArr5, 0, i12, 4);
        long[] jArr6 = longArray2.m_ints;
        long[] jArr7 = new long[i7];
        int i13 = 56;
        while (true) {
            int i14 = 8;
            if (i13 < 0) {
                break;
            }
            int i15 = 1;
            while (i15 < i5) {
                int i16 = (int) (jArr6[i15] >>> i13);
                addBoth(jArr7, i15 - 1, jArr4, iArr2[i16 & 15], jArr5, iArr2[(i16 >>> 4) & 15], i8);
                i15 += 2;
                i14 = i14;
            }
            shiftUp(jArr7, 0, i7, i14);
            i13 -= 8;
        }
        for (int i17 = 56; i17 >= 0; i17 -= 8) {
            for (int i18 = 0; i18 < i5; i18 += 2) {
                int i19 = (int) (jArr6[i18] >>> i17);
                addBoth(jArr7, i18, jArr4, iArr2[i19 & 15], jArr5, iArr2[(i19 >>> 4) & 15], i8);
            }
            if (i17 > 0) {
                shiftUp(jArr7, 0, i7, 8);
            }
        }
        return reduceResult(jArr7, 0, i7, i, iArr);
    }

    public LongArray modMultiplyAlt(LongArray longArray, int i, int[] iArr) {
        int i2;
        int i3;
        LongArray longArray2;
        LongArray longArray3;
        int i4;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = longArray.degree();
        if (iDegree2 == 0) {
            return longArray;
        }
        if (iDegree > iDegree2) {
            i3 = iDegree;
            i2 = iDegree2;
            longArray3 = this;
            longArray2 = longArray;
        } else {
            i2 = iDegree;
            i3 = iDegree2;
            longArray2 = this;
            longArray3 = longArray;
        }
        int i5 = (i2 + 63) >>> 6;
        int i6 = (i3 + 63) >>> 6;
        int i7 = ((i2 + i3) + 62) >>> 6;
        if (i5 == 1) {
            long j = longArray2.m_ints[0];
            if (j == 1) {
                return longArray3;
            }
            long[] jArr = new long[i7];
            multiplyWord(j, longArray3.m_ints, i6, jArr, 0);
            return reduceResult(jArr, 0, i7, i, iArr);
        }
        int i8 = (i3 + 78) >>> 6;
        int i9 = i8 * 8;
        int[] iArr2 = new int[16];
        iArr2[0] = i5;
        int i10 = i5 + i9;
        iArr2[1] = i10;
        int i11 = 2;
        while (true) {
            i10 += i7;
            if (i11 >= 16) {
                break;
            }
            iArr2[i11] = i10;
            i11++;
        }
        long[] jArr2 = new long[i10 + 1];
        int i12 = 0;
        int i13 = i9;
        interleave(longArray2.m_ints, 0, jArr2, 0, i5, 4);
        System.arraycopy(longArray3.m_ints, 0, jArr2, i5, i6);
        int i14 = i5;
        int i15 = 1;
        while (i15 < 8) {
            int i16 = i14 + i8;
            shiftUp(jArr2, i5, jArr2, i16, i8, i15);
            i15++;
            i14 = i16;
        }
        int i17 = 15;
        int i18 = 0;
        while (true) {
            int i19 = i12;
            while (true) {
                int i20 = i5;
                long j2 = jArr2[i19] >>> i18;
                int i21 = i12;
                while (true) {
                    int i22 = ((int) j2) & i17;
                    if (i22 != 0) {
                        add(jArr2, iArr2[i22] + i19, jArr2, i20, i8);
                    }
                    i21++;
                    if (i21 == 8) {
                        break;
                    }
                    i20 += i8;
                    j2 >>>= 4;
                }
                i19++;
                if (i19 >= i5) {
                    break;
                }
                i12 = 0;
            }
            i18 += 32;
            if (i18 < 64) {
                i4 = i13;
            } else {
                if (i18 >= 64) {
                    break;
                }
                i18 = 60;
                i4 = i13;
                i17 = 0;
            }
            shiftUp(jArr2, i5, i4, 8);
            i13 = i4;
            i12 = 0;
        }
        int i23 = 16;
        while (true) {
            int i24 = i23 - 1;
            if (i24 <= 1) {
                return reduceResult(jArr2, iArr2[1], i7, i, iArr);
            }
            if ((((long) i24) & 1) == 0) {
                addShiftedUp(jArr2, iArr2[i24 >>> 1], jArr2, iArr2[i24], i7, 16);
            } else {
                distribute(jArr2, iArr2[i24], iArr2[i23 - 2], iArr2[1], i7);
            }
            i23 = i24;
        }
    }

    public LongArray modMultiply(LongArray longArray, int i, int[] iArr) {
        int i2;
        int i3;
        LongArray longArray2;
        LongArray longArray3;
        int i4;
        int i5;
        long[] jArr;
        int i6;
        int iDegree = degree();
        if (iDegree == 0) {
            return this;
        }
        int iDegree2 = longArray.degree();
        if (iDegree2 == 0) {
            return longArray;
        }
        if (iDegree > iDegree2) {
            i3 = iDegree;
            i2 = iDegree2;
            longArray3 = this;
            longArray2 = longArray;
        } else {
            i2 = iDegree;
            i3 = iDegree2;
            longArray2 = this;
            longArray3 = longArray;
        }
        int i7 = (i2 + 63) >>> 6;
        int i8 = (i3 + 63) >>> 6;
        int i9 = ((i2 + i3) + 62) >>> 6;
        if (i7 == 1) {
            long j = longArray2.m_ints[0];
            if (j == 1) {
                return longArray3;
            }
            long[] jArr2 = new long[i9];
            multiplyWord(j, longArray3.m_ints, i8, jArr2, 0);
            return reduceResult(jArr2, 0, i9, i, iArr);
        }
        int i10 = (i3 + 70) >>> 6;
        int[] iArr2 = new int[16];
        int i11 = i10 << 4;
        long[] jArr3 = new long[i11];
        iArr2[1] = i10;
        System.arraycopy(longArray3.m_ints, 0, jArr3, i10, i8);
        int i12 = 2;
        int i13 = i10;
        for (int i14 = 16; i12 < i14; i14 = 16) {
            i13 += i10;
            iArr2[i12] = i13;
            if ((i12 & 1) == 0) {
                jArr = jArr3;
                i6 = i11;
                shiftUp(jArr3, i13 >>> 1, jArr3, i13, i10, 1);
            } else {
                jArr = jArr3;
                i6 = i11;
                add(jArr, i10, jArr3, i13 - i10, jArr, i13, i10);
            }
            i12++;
            i11 = i6;
            jArr3 = jArr;
        }
        long[] jArr4 = jArr3;
        int i15 = i11;
        long[] jArr5 = new long[i15];
        shiftUp(jArr4, 0, jArr5, 0, i15, 4);
        long[] jArr6 = longArray2.m_ints;
        int i16 = i9 << 3;
        long[] jArr7 = new long[i16];
        int i17 = 0;
        while (i17 < i7) {
            long j2 = jArr6[i17];
            int i18 = i17;
            while (true) {
                i4 = i16;
                i5 = i17;
                addBoth(jArr7, i18, jArr4, iArr2[((int) j2) & 15], jArr5, iArr2[((int) (j2 >>> 4)) & 15], i10);
                j2 >>>= 8;
                if (j2 == 0) {
                    break;
                }
                i18 += i9;
                i17 = i5;
                i16 = i4;
            }
            i17 = i5 + 1;
            i16 = i4;
        }
        while (true) {
            i16 -= i9;
            if (i16 == 0) {
                return reduceResult(jArr7, 0, i9, i, iArr);
            }
            addShiftedUp(jArr7, i16 - i9, jArr7, i16, i9, 8);
        }
    }

    public LongArray modInverse(int i, int[] iArr) {
        int iDegree = degree();
        if (iDegree == 0) {
            throw new IllegalStateException();
        }
        int i2 = 1;
        if (iDegree == 1) {
            return this;
        }
        LongArray longArray = (LongArray) clone();
        int i3 = (i + 63) >>> 6;
        LongArray longArray2 = new LongArray(i3);
        reduceBit(longArray2.m_ints, 0, i, i, iArr);
        LongArray longArray3 = new LongArray(i3);
        longArray3.m_ints[0] = 1;
        LongArray longArray4 = new LongArray(i3);
        int[] iArr2 = {iDegree, i + 1};
        LongArray[] longArrayArr = {longArray, longArray2};
        int[] iArr3 = {1, 0};
        LongArray[] longArrayArr2 = {longArray3, longArray4};
        int i4 = iArr2[1];
        int iDegreeFrom = iArr3[1];
        int i5 = i4 - iArr2[0];
        while (true) {
            if (i5 < 0) {
                i5 = -i5;
                iArr2[i2] = i4;
                iArr3[i2] = iDegreeFrom;
                int i6 = 1 - i2;
                int i7 = iArr2[i6];
                iDegreeFrom = iArr3[i6];
                i2 = i6;
                i4 = i7;
            }
            int i8 = 1 - i2;
            longArrayArr[i2].addShiftedByBitsSafe(longArrayArr[i8], iArr2[i8], i5);
            int iDegreeFrom2 = longArrayArr[i2].degreeFrom(i4);
            if (iDegreeFrom2 == 0) {
                return longArrayArr2[i8];
            }
            int i9 = iArr3[i8];
            longArrayArr2[i2].addShiftedByBitsSafe(longArrayArr2[i8], i9, i5);
            int i10 = i9 + i5;
            if (i10 > iDegreeFrom) {
                iDegreeFrom = i10;
            } else if (i10 == iDegreeFrom) {
                iDegreeFrom = longArrayArr2[i2].degreeFrom(iDegreeFrom);
            }
            i5 += iDegreeFrom2 - i4;
            i4 = iDegreeFrom2;
        }
    }

    public boolean isZero() {
        for (long j : this.m_ints) {
            if (j != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isOne() {
        long[] jArr = this.m_ints;
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < jArr.length; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int usedLength = getUsedLength();
        int i = 1;
        for (int i2 = 0; i2 < usedLength; i2++) {
            long j = this.m_ints[i2];
            i = (((i * 31) ^ ((int) j)) * 31) ^ ((int) (j >>> 32));
        }
        return i;
    }

    public int getUsedLengthFrom(int i) {
        long[] jArr = this.m_ints;
        int iMin = Math.min(i, jArr.length);
        if (iMin <= 0) {
            return 0;
        }
        if (jArr[0] != 0) {
            while (true) {
                int i2 = iMin - 1;
                if (jArr[i2] != 0) {
                    return iMin;
                }
                iMin = i2;
            }
        } else {
            while (true) {
                int i3 = iMin - 1;
                if (jArr[i3] != 0) {
                    return iMin;
                }
                if (i3 <= 0) {
                    return 0;
                }
                iMin = i3;
            }
        }
    }

    public int getUsedLength() {
        return getUsedLengthFrom(this.m_ints.length);
    }

    public int getLength() {
        return this.m_ints.length;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LongArray)) {
            return false;
        }
        LongArray longArray = (LongArray) obj;
        int usedLength = getUsedLength();
        if (longArray.getUsedLength() != usedLength) {
            return false;
        }
        for (int i = 0; i < usedLength; i++) {
            if (this.m_ints[i] != longArray.m_ints[i]) {
                return false;
            }
        }
        return true;
    }

    public int degree() {
        int length = this.m_ints.length;
        while (length != 0) {
            length--;
            long j = this.m_ints[length];
            if (j != 0) {
                return (length << 6) + bitLength(j);
            }
        }
        return 0;
    }

    void copyTo(long[] jArr, int i) {
        long[] jArr2 = this.m_ints;
        System.arraycopy(jArr2, 0, jArr, i, jArr2.length);
    }

    public Object clone() {
        return new LongArray(Arrays.clone(this.m_ints));
    }

    public void addShiftedByWords(LongArray longArray, int i) {
        int usedLength = longArray.getUsedLength();
        if (usedLength == 0) {
            return;
        }
        int i2 = usedLength + i;
        if (i2 > this.m_ints.length) {
            this.m_ints = resizedInts(i2);
        }
        add(this.m_ints, i, longArray.m_ints, 0, usedLength);
    }

    public LongArray addOne() {
        if (this.m_ints.length == 0) {
            return new LongArray(new long[]{1});
        }
        long[] jArrResizedInts = resizedInts(Math.max(1, getUsedLength()));
        jArrResizedInts[0] = 1 ^ jArrResizedInts[0];
        return new LongArray(jArrResizedInts);
    }

    private static boolean testBit(long[] jArr, int i, int i2) {
        return ((1 << (i2 & 63)) & jArr[i + (i2 >>> 6)]) != 0;
    }

    private static void squareInPlace(long[] jArr, int i, int i2, int[] iArr) {
        int i3 = i << 1;
        while (true) {
            i--;
            if (i < 0) {
                return;
            }
            long j = jArr[i];
            jArr[i3 - 1] = interleave2_32to64((int) (j >>> 32));
            i3 -= 2;
            jArr[i3] = interleave2_32to64((int) j);
        }
    }

    private static long shiftUp(long[] jArr, int i, long[] jArr2, int i2, int i3, int i4) {
        long j = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            long j2 = jArr[i + i5];
            jArr2[i2 + i5] = j | (j2 << i4);
            j = j2 >>> (64 - i4);
        }
        return j;
    }

    private static long shiftUp(long[] jArr, int i, int i2, int i3) {
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i + i4;
            long j2 = jArr[i5];
            jArr[i5] = j | (j2 << i3);
            j = j2 >>> (64 - i3);
        }
        return j;
    }

    private long[] resizedInts(int i) {
        long[] jArr = new long[i];
        long[] jArr2 = this.m_ints;
        System.arraycopy(jArr2, 0, jArr, 0, Math.min(jArr2.length, i));
        return jArr;
    }

    private static void reduceWordWise(long[] jArr, int i, int i2, int i3, int i4, int[] iArr) {
        int i5 = i3 >>> 6;
        int i6 = i2;
        while (true) {
            int i7 = i6 - 1;
            if (i7 <= i5) {
                break;
            }
            int i8 = i + i7;
            long j = jArr[i8];
            if (j != 0) {
                jArr[i8] = 0;
                reduceWord(jArr, i, i7 << 6, j, i4, iArr);
            }
            i6 = i7;
        }
        int i9 = i3 & 63;
        int i10 = i + i5;
        long j2 = jArr[i10];
        long j3 = j2 >>> i9;
        if (j3 != 0) {
            jArr[i10] = (j3 << i9) ^ j2;
            reduceWord(jArr, i, i3, j3, i4, iArr);
        }
    }

    private static void reduceWord(long[] jArr, int i, int i2, long j, int i3, int[] iArr) {
        int i4 = i2 - i3;
        int length = iArr.length;
        while (true) {
            length--;
            if (length < 0) {
                flipWord(jArr, i, i4, j);
                return;
            }
            flipWord(jArr, i, iArr[length] + i4, j);
        }
    }

    private static void reduceVectorWise(long[] jArr, int i, int i2, int i3, int i4, int[] iArr) {
        int i5 = (i3 << 6) - i4;
        int length = iArr.length;
        while (true) {
            length--;
            if (length < 0) {
                flipVector(jArr, i, jArr, i + i3, i2 - i3, i5);
                return;
            }
            flipVector(jArr, i, jArr, i + i3, i2 - i3, i5 + iArr[length]);
        }
    }

    private static LongArray reduceResult(long[] jArr, int i, int i2, int i3, int[] iArr) {
        return new LongArray(jArr, i, reduceInPlace(jArr, i, i2, i3, iArr));
    }

    private static int reduceInPlace(long[] jArr, int i, int i2, int i3, int[] iArr) {
        int i4 = (i3 + 63) >>> 6;
        if (i2 < i4) {
            return i2;
        }
        int i5 = i2 << 6;
        int iMin = Math.min(i5, (i3 << 1) - 1);
        int i6 = i5 - iMin;
        int i7 = i2;
        while (i6 >= 64) {
            i7--;
            i6 -= 64;
        }
        int length = iArr.length;
        int i8 = iArr[length - 1];
        int i9 = length > 1 ? iArr[length - 2] : 0;
        int iMax = Math.max(i3, i8 + 64);
        int iMin2 = (i6 + Math.min(iMin - iMax, i3 - i9)) >> 6;
        if (iMin2 > 1) {
            int i10 = i7 - iMin2;
            reduceVectorWise(jArr, i, i7, i10, i3, iArr);
            while (i7 > i10) {
                i7--;
                jArr[i + i7] = 0;
            }
            iMin = i10 << 6;
        }
        if (iMin > iMax) {
            reduceWordWise(jArr, i, i7, iMax, i3, iArr);
        } else {
            iMax = iMin;
        }
        if (iMax > i3) {
            reduceBitWise(jArr, i, iMax, i3, iArr);
        }
        return i4;
    }

    private static void reduceBitWise(long[] jArr, int i, int i2, int i3, int[] iArr) {
        while (true) {
            i2--;
            if (i2 < i3) {
                return;
            }
            if (testBit(jArr, i, i2)) {
                reduceBit(jArr, i, i2, i3, iArr);
            }
        }
    }

    private static void reduceBit(long[] jArr, int i, int i2, int i3, int[] iArr) {
        flipBit(jArr, i, i2);
        int i4 = i2 - i3;
        int length = iArr.length;
        while (true) {
            length--;
            if (length < 0) {
                flipBit(jArr, i, i4);
                return;
            }
            flipBit(jArr, i, iArr[length] + i4);
        }
    }

    private static void multiplyWord(long j, long[] jArr, int i, long[] jArr2, int i2) {
        if ((j & 1) != 0) {
            add(jArr2, i2, jArr, 0, i);
        }
        long j2 = j;
        int i3 = 1;
        while (true) {
            long j3 = j2 >>> 1;
            if (j3 == 0) {
                return;
            }
            if ((j3 & 1) != 0) {
                long jAddShiftedUp = addShiftedUp(jArr2, i2, jArr, 0, i, i3);
                if (jAddShiftedUp != 0) {
                    int i4 = i2 + i;
                    jArr2[i4] = jAddShiftedUp ^ jArr2[i4];
                }
            }
            i3++;
            j2 = j3;
        }
    }

    private static void interleave7(long[] jArr, int i, long[] jArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            jArr2[i2 + i4] = interleave7(jArr[i + i4]);
        }
    }

    private static long interleave7(long j) {
        long[] jArr = INTERLEAVE7_TABLE;
        long j2 = jArr[((int) j) & 511];
        long j3 = jArr[((int) (j >>> 9)) & 511];
        long j4 = jArr[((int) (j >>> 18)) & 511];
        long j5 = jArr[((int) (j >>> 27)) & 511];
        long j6 = jArr[((int) (j >>> 36)) & 511];
        long j7 = jArr[((int) (j >>> 45)) & 511];
        return (j & Long.MIN_VALUE) | j2 | (j3 << 1) | (j4 << 2) | (j5 << 3) | (j6 << 4) | (j7 << 5) | (jArr[((int) (j >>> 54)) & 511] << 6);
    }

    private static void interleave5(long[] jArr, int i, long[] jArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            jArr2[i2 + i4] = interleave5(jArr[i + i4]);
        }
    }

    private static long interleave5(long j) {
        return (interleave3_13to65(((int) (j >>> 52)) & 8191) << 4) | interleave3_13to65(((int) j) & 8191) | (interleave3_13to65(((int) (j >>> 13)) & 8191) << 1) | (interleave3_13to65(((int) (j >>> 26)) & 8191) << 2) | (interleave3_13to65(((int) (j >>> 39)) & 8191) << 3);
    }

    private static long interleave4_16to64(int i) {
        int[] iArr = INTERLEAVE4_TABLE;
        return (((long) iArr[i & 255]) & KeyboardMap.kValueMask) | ((((long) iArr[i >>> 8]) & KeyboardMap.kValueMask) << 32);
    }

    private static long interleave3_21to63(int i) {
        int[] iArr = INTERLEAVE3_TABLE;
        int i2 = iArr[i & 127];
        int i3 = iArr[(i >>> 7) & 127];
        return (((long) i2) & KeyboardMap.kValueMask) | ((((long) iArr[i >>> 14]) & KeyboardMap.kValueMask) << 42) | ((((long) i3) & KeyboardMap.kValueMask) << 21);
    }

    private static long interleave3_13to65(int i) {
        int[] iArr = INTERLEAVE5_TABLE;
        return (((long) iArr[i & 127]) & KeyboardMap.kValueMask) | ((((long) iArr[i >>> 7]) & KeyboardMap.kValueMask) << 35);
    }

    private static void interleave3(long[] jArr, int i, long[] jArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            jArr2[i2 + i4] = interleave3(jArr[i + i4]);
        }
    }

    private static long interleave3(long j) {
        long jInterleave3_21to63 = interleave3_21to63(((int) j) & 2097151);
        long jInterleave3_21to632 = interleave3_21to63(((int) (j >>> 21)) & 2097151);
        return (j & Long.MIN_VALUE) | jInterleave3_21to63 | (jInterleave3_21to632 << 1) | (interleave3_21to63(((int) (j >>> 42)) & 2097151) << 2);
    }

    private static void interleave2_n(long[] jArr, int i, long[] jArr2, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < i3; i5++) {
            jArr2[i2 + i5] = interleave2_n(jArr[i + i5], i4);
        }
    }

    private static long interleave2_n(long j, int i) {
        while (i > 1) {
            i -= 2;
            j = (interleave4_16to64(((int) (j >>> 48)) & 65535) << 3) | (interleave4_16to64(((int) (j >>> 16)) & 65535) << 1) | interleave4_16to64(((int) j) & 65535) | (interleave4_16to64(((int) (j >>> 32)) & 65535) << 2);
        }
        if (i <= 0) {
            return j;
        }
        return (interleave2_32to64((int) (j >>> 32)) << 1) | interleave2_32to64((int) j);
    }

    private static long interleave2_32to64(int i) {
        short[] sArr = INTERLEAVE2_TABLE;
        return (((long) ((sArr[(i >>> 8) & 255] << 16) | sArr[i & 255])) & KeyboardMap.kValueMask) | ((((long) ((sArr[i >>> 24] << 16) | sArr[(i >>> 16) & 255])) & KeyboardMap.kValueMask) << 32);
    }

    private static void interleave(long[] jArr, int i, long[] jArr2, int i2, int i3, int i4) {
        if (i4 == 3) {
            interleave3(jArr, i, jArr2, i2, i3);
            return;
        }
        if (i4 == 5) {
            interleave5(jArr, i, jArr2, i2, i3);
        } else if (i4 != 7) {
            interleave2_n(jArr, i, jArr2, i2, i3, bitLengths[i4] - 1);
        } else {
            interleave7(jArr, i, jArr2, i2, i3);
        }
    }

    private static void flipWord(long[] jArr, int i, int i2, long j) {
        int i3 = i + (i2 >>> 6);
        int i4 = i2 & 63;
        if (i4 == 0) {
            jArr[i3] = jArr[i3] ^ j;
            return;
        }
        jArr[i3] = jArr[i3] ^ (j << i4);
        long j2 = j >>> (64 - i4);
        if (j2 != 0) {
            int i5 = i3 + 1;
            jArr[i5] = j2 ^ jArr[i5];
        }
    }

    private static void flipVector(long[] jArr, int i, long[] jArr2, int i2, int i3, int i4) {
        int i5 = i + (i4 >>> 6);
        int i6 = i4 & 63;
        if (i6 == 0) {
            add(jArr, i5, jArr2, i2, i3);
        } else {
            jArr[i5] = addShiftedDown(jArr, i5 + 1, jArr2, i2, i3, 64 - i6) ^ jArr[i5];
        }
    }

    private static void flipBit(long[] jArr, int i, int i2) {
        int i3 = i + (i2 >>> 6);
        jArr[i3] = jArr[i3] ^ (1 << (i2 & 63));
    }

    private static void distribute(long[] jArr, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            long j = jArr[i + i5];
            int i6 = i2 + i5;
            jArr[i6] = jArr[i6] ^ j;
            int i7 = i3 + i5;
            jArr[i7] = j ^ jArr[i7];
        }
    }

    private int degreeFrom(int i) {
        int i2 = (i + 62) >>> 6;
        while (i2 != 0) {
            i2--;
            long j = this.m_ints[i2];
            if (j != 0) {
                return (i2 << 6) + bitLength(j);
            }
        }
        return 0;
    }

    private static int bitLength(long j) {
        int i;
        int i2 = 32;
        int i3 = (int) (j >>> 32);
        if (i3 == 0) {
            i3 = (int) j;
            i2 = 0;
        }
        int i4 = i3 >>> 16;
        if (i4 == 0) {
            int i5 = i3 >>> 8;
            i = i5 == 0 ? bitLengths[i3] : bitLengths[i5] + 8;
        } else {
            int i6 = i3 >>> 24;
            i = i6 == 0 ? bitLengths[i4] + 16 : bitLengths[i6] + Ascii.CAN;
        }
        return i2 + i;
    }

    private static long addShiftedUp(long[] jArr, int i, long[] jArr2, int i2, int i3, int i4) {
        long j = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            long j2 = jArr2[i2 + i5];
            int i6 = i + i5;
            jArr[i6] = (j | (j2 << i4)) ^ jArr[i6];
            j = j2 >>> (64 - i4);
        }
        return j;
    }

    private static long addShiftedDown(long[] jArr, int i, long[] jArr2, int i2, int i3, int i4) {
        long j = 0;
        while (true) {
            i3--;
            if (i3 < 0) {
                return j;
            }
            long j2 = jArr2[i2 + i3];
            int i5 = i + i3;
            jArr[i5] = (j | (j2 >>> i4)) ^ jArr[i5];
            j = j2 << (64 - i4);
        }
    }

    private void addShiftedByBitsSafe(LongArray longArray, int i, int i2) {
        int i3 = (i + 63) >>> 6;
        int i4 = i2 >>> 6;
        int i5 = i2 & 63;
        if (i5 == 0) {
            add(this.m_ints, i4, longArray.m_ints, 0, i3);
            return;
        }
        long jAddShiftedUp = addShiftedUp(this.m_ints, i4, longArray.m_ints, 0, i3, i5);
        if (jAddShiftedUp != 0) {
            long[] jArr = this.m_ints;
            int i6 = i3 + i4;
            jArr[i6] = jAddShiftedUp ^ jArr[i6];
        }
    }

    private static void addBoth(long[] jArr, int i, long[] jArr2, int i2, long[] jArr3, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i + i5;
            jArr[i6] = jArr[i6] ^ (jArr2[i2 + i5] ^ jArr3[i3 + i5]);
        }
    }

    private static void add(long[] jArr, int i, long[] jArr2, int i2, long[] jArr3, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            jArr3[i3 + i5] = jArr[i + i5] ^ jArr2[i2 + i5];
        }
    }

    private static void add(long[] jArr, int i, long[] jArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i + i4;
            jArr[i5] = jArr[i5] ^ jArr2[i2 + i4];
        }
    }

    public LongArray(long[] jArr, int i, int i2) {
        if (i == 0 && i2 == jArr.length) {
            this.m_ints = jArr;
            return;
        }
        long[] jArr2 = new long[i2];
        this.m_ints = jArr2;
        System.arraycopy(jArr, i, jArr2, 0, i2);
    }

    public LongArray(long[] jArr) {
        this.m_ints = jArr;
    }

    public LongArray(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0) {
            throw new IllegalArgumentException("invalid F2m field value");
        }
        int i = 1;
        if (bigInteger.signum() == 0) {
            this.m_ints = new long[]{0};
            return;
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (byteArray[0] == 0) {
            length--;
        } else {
            i = 0;
        }
        int i2 = (length + 7) / 8;
        this.m_ints = new long[i2];
        int i3 = i2 - 1;
        int i4 = (length % 8) + i;
        if (i < i4) {
            long j = 0;
            while (i < i4) {
                j = (j << 8) | ((long) (byteArray[i] & 255));
                i++;
            }
            this.m_ints[i3] = j;
            i3 = i2 - 2;
        }
        while (i3 >= 0) {
            long j2 = 0;
            int i5 = 0;
            while (i5 < 8) {
                j2 = (j2 << 8) | ((long) (byteArray[i] & 255));
                i5++;
                i++;
            }
            this.m_ints[i3] = j2;
            i3--;
        }
    }

    public LongArray(int i) {
        this.m_ints = new long[i];
    }

    static {
        long[] jArr = new long[512];
        long[] jArr2 = new long[512];
        ByteBuffer.wrap("\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0080\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0081\u0000\u0000\u0000\u0000\u0000\u0000@\u0000\u0000\u0000\u0000\u0000\u0000\u0000@\u0001\u0000\u0000\u0000\u0000\u0000\u0000@\u0080\u0000\u0000\u0000\u0000\u0000\u0000@\u0081\u0000\u0000\u0000\u0000\u0000 \u0000\u0000\u0000\u0000\u0000\u0000\u0000 \u0000\u0001\u0000\u0000\u0000\u0000\u0000 \u0000\u0080\u0000\u0000\u0000\u0000\u0000 \u0000\u0081\u0000\u0000\u0000\u0000\u0000 @\u0000\u0000\u0000\u0000\u0000\u0000 @\u0001\u0000\u0000\u0000\u0000\u0000 @\u0080\u0000\u0000\u0000\u0000\u0000 @\u0081\u0000\u0000\u0000\u0000\u0010\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0010\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0010\u0000\u0000\u0080\u0000\u0000\u0000\u0000\u0010\u0000\u0000\u0081\u0000\u0000\u0000\u0000\u0010\u0000@\u0000\u0000\u0000\u0000\u0000\u0010\u0000@\u0001\u0000\u0000\u0000\u0000\u0010\u0000@\u0080\u0000\u0000\u0000\u0000\u0010\u0000@\u0081\u0000\u0000\u0000\u0000\u0010 \u0000\u0000\u0000\u0000\u0000\u0000\u0010 \u0000\u0001\u0000\u0000\u0000\u0000\u0010 \u0000\u0080\u0000\u0000\u0000\u0000\u0010 \u0000\u0081\u0000\u0000\u0000\u0000\u0010 @\u0000\u0000\u0000\u0000\u0000\u0010 @\u0001\u0000\u0000\u0000\u0000\u0010 @\u0080\u0000\u0000\u0000\u0000\u0010 @\u0081\u0000\u0000\u0000\b\u0000\u0000\u0000\u0000\u0000\u0000\u0000\b\u0000\u0000\u0000\u0001\u0000\u0000\u0000\b\u0000\u0000\u0000\u0080\u0000\u0000\u0000\b\u0000\u0000\u0000\u0081\u0000\u0000\u0000\b\u0000\u0000@\u0000\u0000\u0000\u0000\b\u0000\u0000@\u0001\u0000\u0000\u0000\b\u0000\u0000@\u0080\u0000\u0000\u0000\b\u0000\u0000@\u0081\u0000\u0000\u0000\b\u0000 \u0000\u0000\u0000\u0000\u0000\b\u0000 \u0000\u0001\u0000\u0000\u0000\b\u0000 \u0000\u0080\u0000\u0000\u0000\b\u0000 \u0000\u0081\u0000\u0000\u0000\b\u0000 @\u0000\u0000\u0000\u0000\b\u0000 @\u0001\u0000\u0000\u0000\b\u0000 @\u0080\u0000\u0000\u0000\b\u0000 @\u0081\u0000\u0000\u0000\b\u0010\u0000\u0000\u0000\u0000\u0000\u0000\b\u0010\u0000\u0000\u0001\u0000\u0000\u0000\b\u0010\u0000\u0000\u0080\u0000\u0000\u0000\b\u0010\u0000\u0000\u0081\u0000\u0000\u0000\b\u0010\u0000@\u0000\u0000\u0000\u0000\b\u0010\u0000@\u0001\u0000\u0000\u0000\b\u0010\u0000@\u0080\u0000\u0000\u0000\b\u0010\u0000@\u0081\u0000\u0000\u0000\b\u0010 \u0000\u0000\u0000\u0000\u0000\b\u0010 \u0000\u0001\u0000\u0000\u0000\b\u0010 \u0000\u0080\u0000\u0000\u0000\b\u0010 \u0000\u0081\u0000\u0000\u0000\b\u0010 @\u0000\u0000\u0000\u0000\b\u0010 @\u0001\u0000\u0000\u0000\b\u0010 @\u0080\u0000\u0000\u0000\b\u0010 @\u0081\u0000\u0000\u0004\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0004\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0004\u0000\u0000\u0000\u0000\u0080\u0000\u0000\u0004\u0000\u0000\u0000\u0000\u0081\u0000\u0000\u0004\u0000\u0000\u0000@\u0000\u0000\u0000\u0004\u0000\u0000\u0000@\u0001\u0000\u0000\u0004\u0000\u0000\u0000@\u0080\u0000\u0000\u0004\u0000\u0000\u0000@\u0081\u0000\u0000\u0004\u0000\u0000 \u0000\u0000\u0000\u0000\u0004\u0000\u0000 \u0000\u0001\u0000\u0000\u0004\u0000\u0000 \u0000\u0080\u0000\u0000\u0004\u0000\u0000 \u0000\u0081\u0000\u0000\u0004\u0000\u0000 @\u0000\u0000\u0000\u0004\u0000\u0000 @\u0001\u0000\u0000\u0004\u0000\u0000 @\u0080\u0000\u0000\u0004\u0000\u0000 @\u0081\u0000\u0000\u0004\u0000\u0010\u0000\u0000\u0000\u0000\u0000\u0004\u0000\u0010\u0000\u0000\u0001\u0000\u0000\u0004\u0000\u0010\u0000\u0000\u0080\u0000\u0000\u0004\u0000\u0010\u0000\u0000\u0081\u0000\u0000\u0004\u0000\u0010\u0000@\u0000\u0000\u0000\u0004\u0000\u0010\u0000@\u0001\u0000\u0000\u0004\u0000\u0010\u0000@\u0080\u0000\u0000\u0004\u0000\u0010\u0000@\u0081\u0000\u0000\u0004\u0000\u0010 \u0000\u0000\u0000\u0000\u0004\u0000\u0010 \u0000\u0001\u0000\u0000\u0004\u0000\u0010 \u0000\u0080\u0000\u0000\u0004\u0000\u0010 \u0000\u0081\u0000\u0000\u0004\u0000\u0010 @\u0000\u0000\u0000\u0004\u0000\u0010 @\u0001\u0000\u0000\u0004\u0000\u0010 @\u0080\u0000\u0000\u0004\u0000\u0010 @\u0081\u0000\u0000\u0004\b\u0000\u0000\u0000\u0000\u0000\u0000\u0004\b\u0000\u0000\u0000\u0001\u0000\u0000\u0004\b\u0000\u0000\u0000\u0080\u0000\u0000\u0004\b\u0000\u0000\u0000\u0081\u0000\u0000\u0004\b\u0000\u0000@\u0000\u0000\u0000\u0004\b\u0000\u0000@\u0001\u0000\u0000\u0004\b\u0000\u0000@\u0080\u0000\u0000\u0004\b\u0000\u0000@\u0081\u0000\u0000\u0004\b\u0000 \u0000\u0000\u0000\u0000\u0004\b\u0000 \u0000\u0001\u0000\u0000\u0004\b\u0000 \u0000\u0080\u0000\u0000\u0004\b\u0000 \u0000\u0081\u0000\u0000\u0004\b\u0000 @\u0000\u0000\u0000\u0004\b\u0000 @\u0001\u0000\u0000\u0004\b\u0000 @\u0080\u0000\u0000\u0004\b\u0000 @\u0081\u0000\u0000\u0004\b\u0010\u0000\u0000\u0000\u0000\u0000\u0004\b\u0010\u0000\u0000\u0001\u0000\u0000\u0004\b\u0010\u0000\u0000\u0080\u0000\u0000\u0004\b\u0010\u0000\u0000\u0081\u0000\u0000\u0004\b\u0010\u0000@\u0000\u0000\u0000\u0004\b\u0010\u0000@\u0001\u0000\u0000\u0004\b\u0010\u0000@\u0080\u0000\u0000\u0004\b\u0010\u0000@\u0081\u0000\u0000\u0004\b\u0010 \u0000\u0000\u0000\u0000\u0004\b\u0010 \u0000\u0001\u0000\u0000\u0004\b\u0010 \u0000\u0080\u0000\u0000\u0004\b\u0010 \u0000\u0081\u0000\u0000\u0004\b\u0010 @\u0000\u0000\u0000\u0004\b\u0010 @\u0001\u0000\u0000\u0004\b\u0010 @\u0080\u0000\u0000\u0004\b\u0010 @\u0081\u0000\u0002\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0002\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0000\u0000\u0000\u0000\u0080\u0000\u0002\u0000\u0000\u0000\u0000\u0000\u0081\u0000\u0002\u0000\u0000\u0000\u0000@\u0000\u0000\u0002\u0000\u0000\u0000\u0000@\u0001\u0000\u0002\u0000\u0000\u0000\u0000@\u0080\u0000\u0002\u0000\u0000\u0000\u0000@\u0081\u0000\u0002\u0000\u0000\u0000 \u0000\u0000\u0000\u0002\u0000\u0000\u0000 \u0000\u0001\u0000\u0002\u0000\u0000\u0000 \u0000\u0080\u0000\u0002\u0000\u0000\u0000 \u0000\u0081\u0000\u0002\u0000\u0000\u0000 @\u0000\u0000\u0002\u0000\u0000\u0000 @\u0001\u0000\u0002\u0000\u0000\u0000 @\u0080\u0000\u0002\u0000\u0000\u0000 @\u0081\u0000\u0002\u0000\u0000\u0010\u0000\u0000\u0000\u0000\u0002\u0000\u0000\u0010\u0000\u0000\u0001\u0000\u0002\u0000\u0000\u0010\u0000\u0000\u0080\u0000\u0002\u0000\u0000\u0010\u0000\u0000\u0081\u0000\u0002\u0000\u0000\u0010\u0000@\u0000\u0000\u0002\u0000\u0000\u0010\u0000@\u0001\u0000\u0002\u0000\u0000\u0010\u0000@\u0080\u0000\u0002\u0000\u0000\u0010\u0000@\u0081\u0000\u0002\u0000\u0000\u0010 \u0000\u0000\u0000\u0002\u0000\u0000\u0010 \u0000\u0001\u0000\u0002\u0000\u0000\u0010 \u0000\u0080\u0000\u0002\u0000\u0000\u0010 \u0000\u0081\u0000\u0002\u0000\u0000\u0010 @\u0000\u0000\u0002\u0000\u0000\u0010 @\u0001\u0000\u0002\u0000\u0000\u0010 @\u0080\u0000\u0002\u0000\u0000\u0010 @\u0081\u0000\u0002\u0000\b\u0000\u0000\u0000\u0000\u0000\u0002\u0000\b\u0000\u0000\u0000\u0001\u0000\u0002\u0000\b\u0000\u0000\u0000\u0080\u0000\u0002\u0000\b\u0000\u0000\u0000\u0081\u0000\u0002\u0000\b\u0000\u0000@\u0000\u0000\u0002\u0000\b\u0000\u0000@\u0001\u0000\u0002\u0000\b\u0000\u0000@\u0080\u0000\u0002\u0000\b\u0000\u0000@\u0081\u0000\u0002\u0000\b\u0000 \u0000\u0000\u0000\u0002\u0000\b\u0000 \u0000\u0001\u0000\u0002\u0000\b\u0000 \u0000\u0080\u0000\u0002\u0000\b\u0000 \u0000\u0081\u0000\u0002\u0000\b\u0000 @\u0000\u0000\u0002\u0000\b\u0000 @\u0001\u0000\u0002\u0000\b\u0000 @\u0080\u0000\u0002\u0000\b\u0000 @\u0081\u0000\u0002\u0000\b\u0010\u0000\u0000\u0000\u0000\u0002\u0000\b\u0010\u0000\u0000\u0001\u0000\u0002\u0000\b\u0010\u0000\u0000\u0080\u0000\u0002\u0000\b\u0010\u0000\u0000\u0081\u0000\u0002\u0000\b\u0010\u0000@\u0000\u0000\u0002\u0000\b\u0010\u0000@\u0001\u0000\u0002\u0000\b\u0010\u0000@\u0080\u0000\u0002\u0000\b\u0010\u0000@\u0081\u0000\u0002\u0000\b\u0010 \u0000\u0000\u0000\u0002\u0000\b\u0010 \u0000\u0001\u0000\u0002\u0000\b\u0010 \u0000\u0080\u0000\u0002\u0000\b\u0010 \u0000\u0081\u0000\u0002\u0000\b\u0010 @\u0000\u0000\u0002\u0000\b\u0010 @\u0001\u0000\u0002\u0000\b\u0010 @\u0080\u0000\u0002\u0000\b\u0010 @\u0081\u0000\u0002\u0004\u0000\u0000\u0000\u0000\u0000\u0000\u0002\u0004\u0000\u0000\u0000\u0000\u0001\u0000\u0002\u0004\u0000\u0000\u0000\u0000\u0080\u0000\u0002\u0004\u0000\u0000\u0000\u0000\u0081\u0000\u0002\u0004\u0000\u0000\u0000@\u0000\u0000\u0002\u0004\u0000\u0000\u0000@\u0001\u0000\u0002\u0004\u0000\u0000\u0000@\u0080\u0000\u0002\u0004\u0000\u0000\u0000@\u0081\u0000\u0002\u0004\u0000\u0000 \u0000\u0000\u0000\u0002\u0004\u0000\u0000 \u0000\u0001\u0000\u0002\u0004\u0000\u0000 \u0000\u0080\u0000\u0002\u0004\u0000\u0000 \u0000\u0081\u0000\u0002\u0004\u0000\u0000 @\u0000\u0000\u0002\u0004\u0000\u0000 @\u0001\u0000\u0002\u0004\u0000\u0000 @\u0080\u0000\u0002\u0004\u0000\u0000 @\u0081\u0000\u0002\u0004\u0000\u0010\u0000\u0000\u0000\u0000\u0002\u0004\u0000\u0010\u0000\u0000\u0001\u0000\u0002\u0004\u0000\u0010\u0000\u0000\u0080\u0000\u0002\u0004\u0000\u0010\u0000\u0000\u0081\u0000\u0002\u0004\u0000\u0010\u0000@\u0000\u0000\u0002\u0004\u0000\u0010\u0000@\u0001\u0000\u0002\u0004\u0000\u0010\u0000@\u0080\u0000\u0002\u0004\u0000\u0010\u0000@\u0081\u0000\u0002\u0004\u0000\u0010 \u0000\u0000\u0000\u0002\u0004\u0000\u0010 \u0000\u0001\u0000\u0002\u0004\u0000\u0010 \u0000\u0080\u0000\u0002\u0004\u0000\u0010 \u0000\u0081\u0000\u0002\u0004\u0000\u0010 @\u0000\u0000\u0002\u0004\u0000\u0010 @\u0001\u0000\u0002\u0004\u0000\u0010 @\u0080\u0000\u0002\u0004\u0000\u0010 @\u0081\u0000\u0002\u0004\b\u0000\u0000\u0000\u0000\u0000\u0002\u0004\b\u0000\u0000\u0000\u0001\u0000\u0002\u0004\b\u0000\u0000\u0000\u0080\u0000\u0002\u0004\b\u0000\u0000\u0000\u0081\u0000\u0002\u0004\b\u0000\u0000@\u0000\u0000\u0002\u0004\b\u0000\u0000@\u0001\u0000\u0002\u0004\b\u0000\u0000@\u0080\u0000\u0002\u0004\b\u0000\u0000@\u0081\u0000\u0002\u0004\b\u0000 \u0000\u0000\u0000\u0002\u0004\b\u0000 \u0000\u0001\u0000\u0002\u0004\b\u0000 \u0000\u0080\u0000\u0002\u0004\b\u0000 \u0000\u0081\u0000\u0002\u0004\b\u0000 @\u0000\u0000\u0002\u0004\b\u0000 @\u0001\u0000\u0002\u0004\b\u0000 @\u0080\u0000\u0002\u0004\b\u0000 @\u0081\u0000\u0002\u0004\b\u0010\u0000\u0000\u0000\u0000\u0002\u0004\b\u0010\u0000\u0000\u0001\u0000\u0002\u0004\b\u0010\u0000\u0000\u0080\u0000\u0002\u0004\b\u0010\u0000\u0000\u0081\u0000\u0002\u0004\b\u0010\u0000@\u0000\u0000\u0002\u0004\b\u0010\u0000@\u0001\u0000\u0002\u0004\b\u0010\u0000@\u0080\u0000\u0002\u0004\b\u0010\u0000@\u0081\u0000\u0002\u0004\b\u0010 \u0000\u0000\u0000\u0002\u0004\b\u0010 \u0000\u0001\u0000\u0002\u0004\b\u0010 \u0000\u0080\u0000\u0002\u0004\b\u0010 \u0000\u0081\u0000\u0002\u0004\b\u0010 @\u0000\u0000\u0002\u0004\b\u0010 @\u0001\u0000\u0002\u0004\b\u0010 @\u0080\u0000\u0002\u0004\b\u0010 @\u0081\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0080\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0081\u0001\u0000\u0000\u0000\u0000\u0000@\u0000\u0001\u0000\u0000\u0000\u0000\u0000@\u0001\u0001\u0000\u0000\u0000\u0000\u0000@\u0080\u0001\u0000\u0000\u0000\u0000\u0000@\u0081\u0001\u0000\u0000\u0000\u0000 \u0000\u0000\u0001\u0000\u0000\u0000\u0000 \u0000\u0001\u0001\u0000\u0000\u0000\u0000 \u0000\u0080\u0001\u0000\u0000\u0000\u0000 \u0000\u0081\u0001\u0000\u0000\u0000\u0000 @\u0000\u0001\u0000\u0000\u0000\u0000 @\u0001\u0001\u0000\u0000\u0000\u0000 @\u0080\u0001\u0000\u0000\u0000\u0000 @\u0081\u0001\u0000\u0000\u0000\u0010\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0010\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0010\u0000\u0000\u0080\u0001\u0000\u0000\u0000\u0010\u0000\u0000\u0081\u0001\u0000\u0000\u0000\u0010\u0000@\u0000\u0001\u0000\u0000\u0000\u0010\u0000@\u0001\u0001\u0000\u0000\u0000\u0010\u0000@\u0080\u0001\u0000\u0000\u0000\u0010\u0000@\u0081\u0001\u0000\u0000\u0000\u0010 \u0000\u0000\u0001\u0000\u0000\u0000\u0010 \u0000\u0001\u0001\u0000\u0000\u0000\u0010 \u0000\u0080\u0001\u0000\u0000\u0000\u0010 \u0000\u0081\u0001\u0000\u0000\u0000\u0010 @\u0000\u0001\u0000\u0000\u0000\u0010 @\u0001\u0001\u0000\u0000\u0000\u0010 @\u0080\u0001\u0000\u0000\u0000\u0010 @\u0081\u0001\u0000\u0000\b\u0000\u0000\u0000\u0000\u0001\u0000\u0000\b\u0000\u0000\u0000\u0001\u0001\u0000\u0000\b\u0000\u0000\u0000\u0080\u0001\u0000\u0000\b\u0000\u0000\u0000\u0081\u0001\u0000\u0000\b\u0000\u0000@\u0000\u0001\u0000\u0000\b\u0000\u0000@\u0001\u0001\u0000\u0000\b\u0000\u0000@\u0080\u0001\u0000\u0000\b\u0000\u0000@\u0081\u0001\u0000\u0000\b\u0000 \u0000\u0000\u0001\u0000\u0000\b\u0000 \u0000\u0001\u0001\u0000\u0000\b\u0000 \u0000\u0080\u0001\u0000\u0000\b\u0000 \u0000\u0081\u0001\u0000\u0000\b\u0000 @\u0000\u0001\u0000\u0000\b\u0000 @\u0001\u0001\u0000\u0000\b\u0000 @\u0080\u0001\u0000\u0000\b\u0000 @\u0081\u0001\u0000\u0000\b\u0010\u0000\u0000\u0000\u0001\u0000\u0000\b\u0010\u0000\u0000\u0001\u0001\u0000\u0000\b\u0010\u0000\u0000\u0080\u0001\u0000\u0000\b\u0010\u0000\u0000\u0081\u0001\u0000\u0000\b\u0010\u0000@\u0000\u0001\u0000\u0000\b\u0010\u0000@\u0001\u0001\u0000\u0000\b\u0010\u0000@\u0080\u0001\u0000\u0000\b\u0010\u0000@\u0081\u0001\u0000\u0000\b\u0010 \u0000\u0000\u0001\u0000\u0000\b\u0010 \u0000\u0001\u0001\u0000\u0000\b\u0010 \u0000\u0080\u0001\u0000\u0000\b\u0010 \u0000\u0081\u0001\u0000\u0000\b\u0010 @\u0000\u0001\u0000\u0000\b\u0010 @\u0001\u0001\u0000\u0000\b\u0010 @\u0080\u0001\u0000\u0000\b\u0010 @\u0081\u0001\u0000\u0004\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0004\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0004\u0000\u0000\u0000\u0000\u0080\u0001\u0000\u0004\u0000\u0000\u0000\u0000\u0081\u0001\u0000\u0004\u0000\u0000\u0000@\u0000\u0001\u0000\u0004\u0000\u0000\u0000@\u0001\u0001\u0000\u0004\u0000\u0000\u0000@\u0080\u0001\u0000\u0004\u0000\u0000\u0000@\u0081\u0001\u0000\u0004\u0000\u0000 \u0000\u0000\u0001\u0000\u0004\u0000\u0000 \u0000\u0001\u0001\u0000\u0004\u0000\u0000 \u0000\u0080\u0001\u0000\u0004\u0000\u0000 \u0000\u0081\u0001\u0000\u0004\u0000\u0000 @\u0000\u0001\u0000\u0004\u0000\u0000 @\u0001\u0001\u0000\u0004\u0000\u0000 @\u0080\u0001\u0000\u0004\u0000\u0000 @\u0081\u0001\u0000\u0004\u0000\u0010\u0000\u0000\u0000\u0001\u0000\u0004\u0000\u0010\u0000\u0000\u0001\u0001\u0000\u0004\u0000\u0010\u0000\u0000\u0080\u0001\u0000\u0004\u0000\u0010\u0000\u0000\u0081\u0001\u0000\u0004\u0000\u0010\u0000@\u0000\u0001\u0000\u0004\u0000\u0010\u0000@\u0001\u0001\u0000\u0004\u0000\u0010\u0000@\u0080\u0001\u0000\u0004\u0000\u0010\u0000@\u0081\u0001\u0000\u0004\u0000\u0010 \u0000\u0000\u0001\u0000\u0004\u0000\u0010 \u0000\u0001\u0001\u0000\u0004\u0000\u0010 \u0000\u0080\u0001\u0000\u0004\u0000\u0010 \u0000\u0081\u0001\u0000\u0004\u0000\u0010 @\u0000\u0001\u0000\u0004\u0000\u0010 @\u0001\u0001\u0000\u0004\u0000\u0010 @\u0080\u0001\u0000\u0004\u0000\u0010 @\u0081\u0001\u0000\u0004\b\u0000\u0000\u0000\u0000\u0001\u0000\u0004\b\u0000\u0000\u0000\u0001\u0001\u0000\u0004\b\u0000\u0000\u0000\u0080\u0001\u0000\u0004\b\u0000\u0000\u0000\u0081\u0001\u0000\u0004\b\u0000\u0000@\u0000\u0001\u0000\u0004\b\u0000\u0000@\u0001\u0001\u0000\u0004\b\u0000\u0000@\u0080\u0001\u0000\u0004\b\u0000\u0000@\u0081\u0001\u0000\u0004\b\u0000 \u0000\u0000\u0001\u0000\u0004\b\u0000 \u0000\u0001\u0001\u0000\u0004\b\u0000 \u0000\u0080\u0001\u0000\u0004\b\u0000 \u0000\u0081\u0001\u0000\u0004\b\u0000 @\u0000\u0001\u0000\u0004\b\u0000 @\u0001\u0001\u0000\u0004\b\u0000 @\u0080\u0001\u0000\u0004\b\u0000 @\u0081\u0001\u0000\u0004\b\u0010\u0000\u0000\u0000\u0001\u0000\u0004\b\u0010\u0000\u0000\u0001\u0001\u0000\u0004\b\u0010\u0000\u0000\u0080\u0001\u0000\u0004\b\u0010\u0000\u0000\u0081\u0001\u0000\u0004\b\u0010\u0000@\u0000\u0001\u0000\u0004\b\u0010\u0000@\u0001\u0001\u0000\u0004\b\u0010\u0000@\u0080\u0001\u0000\u0004\b\u0010\u0000@\u0081\u0001\u0000\u0004\b\u0010 \u0000\u0000\u0001\u0000\u0004\b\u0010 \u0000\u0001\u0001\u0000\u0004\b\u0010 \u0000\u0080\u0001\u0000\u0004\b\u0010 \u0000\u0081\u0001\u0000\u0004\b\u0010 @\u0000\u0001\u0000\u0004\b\u0010 @\u0001\u0001\u0000\u0004\b\u0010 @\u0080\u0001\u0000\u0004\b\u0010 @\u0081\u0001\u0002\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0002\u0000\u0000\u0000\u0000\u0000\u0080\u0001\u0002\u0000\u0000\u0000\u0000\u0000\u0081\u0001\u0002\u0000\u0000\u0000\u0000@\u0000\u0001\u0002\u0000\u0000\u0000\u0000@\u0001\u0001\u0002\u0000\u0000\u0000\u0000@\u0080\u0001\u0002\u0000\u0000\u0000\u0000@\u0081\u0001\u0002\u0000\u0000\u0000 \u0000\u0000\u0001\u0002\u0000\u0000\u0000 \u0000\u0001\u0001\u0002\u0000\u0000\u0000 \u0000\u0080\u0001\u0002\u0000\u0000\u0000 \u0000\u0081\u0001\u0002\u0000\u0000\u0000 @\u0000\u0001\u0002\u0000\u0000\u0000 @\u0001\u0001\u0002\u0000\u0000\u0000 @\u0080\u0001\u0002\u0000\u0000\u0000 @\u0081\u0001\u0002\u0000\u0000\u0010\u0000\u0000\u0000\u0001\u0002\u0000\u0000\u0010\u0000\u0000\u0001\u0001\u0002\u0000\u0000\u0010\u0000\u0000\u0080\u0001\u0002\u0000\u0000\u0010\u0000\u0000\u0081\u0001\u0002\u0000\u0000\u0010\u0000@\u0000\u0001\u0002\u0000\u0000\u0010\u0000@\u0001\u0001\u0002\u0000\u0000\u0010\u0000@\u0080\u0001\u0002\u0000\u0000\u0010\u0000@\u0081\u0001\u0002\u0000\u0000\u0010 \u0000\u0000\u0001\u0002\u0000\u0000\u0010 \u0000\u0001\u0001\u0002\u0000\u0000\u0010 \u0000\u0080\u0001\u0002\u0000\u0000\u0010 \u0000\u0081\u0001\u0002\u0000\u0000\u0010 @\u0000\u0001\u0002\u0000\u0000\u0010 @\u0001\u0001\u0002\u0000\u0000\u0010 @\u0080\u0001\u0002\u0000\u0000\u0010 @\u0081\u0001\u0002\u0000\b\u0000\u0000\u0000\u0000\u0001\u0002\u0000\b\u0000\u0000\u0000\u0001\u0001\u0002\u0000\b\u0000\u0000\u0000\u0080\u0001\u0002\u0000\b\u0000\u0000\u0000\u0081\u0001\u0002\u0000\b\u0000\u0000@\u0000\u0001\u0002\u0000\b\u0000\u0000@\u0001\u0001\u0002\u0000\b\u0000\u0000@\u0080\u0001\u0002\u0000\b\u0000\u0000@\u0081\u0001\u0002\u0000\b\u0000 \u0000\u0000\u0001\u0002\u0000\b\u0000 \u0000\u0001\u0001\u0002\u0000\b\u0000 \u0000\u0080\u0001\u0002\u0000\b\u0000 \u0000\u0081\u0001\u0002\u0000\b\u0000 @\u0000\u0001\u0002\u0000\b\u0000 @\u0001\u0001\u0002\u0000\b\u0000 @\u0080\u0001\u0002\u0000\b\u0000 @\u0081\u0001\u0002\u0000\b\u0010\u0000\u0000\u0000\u0001\u0002\u0000\b\u0010\u0000\u0000\u0001\u0001\u0002\u0000\b\u0010\u0000\u0000\u0080\u0001\u0002\u0000\b\u0010\u0000\u0000\u0081\u0001\u0002\u0000\b\u0010\u0000@\u0000\u0001\u0002\u0000\b\u0010\u0000@\u0001\u0001\u0002\u0000\b\u0010\u0000@\u0080\u0001\u0002\u0000\b\u0010\u0000@\u0081\u0001\u0002\u0000\b\u0010 \u0000\u0000\u0001\u0002\u0000\b\u0010 \u0000\u0001\u0001\u0002\u0000\b\u0010 \u0000\u0080\u0001\u0002\u0000\b\u0010 \u0000\u0081\u0001\u0002\u0000\b\u0010 @\u0000\u0001\u0002\u0000\b\u0010 @\u0001\u0001\u0002\u0000\b\u0010 @\u0080\u0001\u0002\u0000\b\u0010 @\u0081\u0001\u0002\u0004\u0000\u0000\u0000\u0000\u0000\u0001\u0002\u0004\u0000\u0000\u0000\u0000\u0001\u0001\u0002\u0004\u0000\u0000\u0000\u0000\u0080\u0001\u0002\u0004\u0000\u0000\u0000\u0000\u0081\u0001\u0002\u0004\u0000\u0000\u0000@\u0000\u0001\u0002\u0004\u0000\u0000\u0000@\u0001\u0001\u0002\u0004\u0000\u0000\u0000@\u0080\u0001\u0002\u0004\u0000\u0000\u0000@\u0081\u0001\u0002\u0004\u0000\u0000 \u0000\u0000\u0001\u0002\u0004\u0000\u0000 \u0000\u0001\u0001\u0002\u0004\u0000\u0000 \u0000\u0080\u0001\u0002\u0004\u0000\u0000 \u0000\u0081\u0001\u0002\u0004\u0000\u0000 @\u0000\u0001\u0002\u0004\u0000\u0000 @\u0001\u0001\u0002\u0004\u0000\u0000 @\u0080\u0001\u0002\u0004\u0000\u0000 @\u0081\u0001\u0002\u0004\u0000\u0010\u0000\u0000\u0000\u0001\u0002\u0004\u0000\u0010\u0000\u0000\u0001\u0001\u0002\u0004\u0000\u0010\u0000\u0000\u0080\u0001\u0002\u0004\u0000\u0010\u0000\u0000\u0081\u0001\u0002\u0004\u0000\u0010\u0000@\u0000\u0001\u0002\u0004\u0000\u0010\u0000@\u0001\u0001\u0002\u0004\u0000\u0010\u0000@\u0080\u0001\u0002\u0004\u0000\u0010\u0000@\u0081\u0001\u0002\u0004\u0000\u0010 \u0000\u0000\u0001\u0002\u0004\u0000\u0010 \u0000\u0001\u0001\u0002\u0004\u0000\u0010 \u0000\u0080\u0001\u0002\u0004\u0000\u0010 \u0000\u0081\u0001\u0002\u0004\u0000\u0010 @\u0000\u0001\u0002\u0004\u0000\u0010 @\u0001\u0001\u0002\u0004\u0000\u0010 @\u0080\u0001\u0002\u0004\u0000\u0010 @\u0081\u0001\u0002\u0004\b\u0000\u0000\u0000\u0000\u0001\u0002\u0004\b\u0000\u0000\u0000\u0001\u0001\u0002\u0004\b\u0000\u0000\u0000\u0080\u0001\u0002\u0004\b\u0000\u0000\u0000\u0081\u0001\u0002\u0004\b\u0000\u0000@\u0000\u0001\u0002\u0004\b\u0000\u0000@\u0001\u0001\u0002\u0004\b\u0000\u0000@\u0080\u0001\u0002\u0004\b\u0000\u0000@\u0081\u0001\u0002\u0004\b\u0000 \u0000\u0000\u0001\u0002\u0004\b\u0000 \u0000\u0001\u0001\u0002\u0004\b\u0000 \u0000\u0080\u0001\u0002\u0004\b\u0000 \u0000\u0081\u0001\u0002\u0004\b\u0000 @\u0000\u0001\u0002\u0004\b\u0000 @\u0001\u0001\u0002\u0004\b\u0000 @\u0080\u0001\u0002\u0004\b\u0000 @\u0081\u0001\u0002\u0004\b\u0010\u0000\u0000\u0000\u0001\u0002\u0004\b\u0010\u0000\u0000\u0001\u0001\u0002\u0004\b\u0010\u0000\u0000\u0080\u0001\u0002\u0004\b\u0010\u0000\u0000\u0081\u0001\u0002\u0004\b\u0010\u0000@\u0000\u0001\u0002\u0004\b\u0010\u0000@\u0001\u0001\u0002\u0004\b\u0010\u0000@\u0080\u0001\u0002\u0004\b\u0010\u0000@\u0081\u0001\u0002\u0004\b\u0010 \u0000\u0000\u0001\u0002\u0004\b\u0010 \u0000\u0001\u0001\u0002\u0004\b\u0010 \u0000\u0080\u0001\u0002\u0004\b\u0010 \u0000\u0081\u0001\u0002\u0004\b\u0010 @\u0000\u0001\u0002\u0004\b\u0010 @\u0001\u0001\u0002\u0004\b\u0010 @\u0080\u0001\u0002\u0004\b\u0010 @\u0081".getBytes("ISO-8859-1")).asLongBuffer().get(jArr2, 0, 512);
        System.arraycopy(jArr2, 0, jArr, 0, 512);
        INTERLEAVE7_TABLE = jArr;
        bitLengths = new byte[]{0, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};
    }
}
