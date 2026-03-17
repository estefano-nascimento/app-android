package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.upstream.Allocation;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.TrackOutput;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
class SampleDataQueue {
    final ParsableByteArray ColorUtils;
    AllocationNode ColorUtilsCompanion;
    AllocationNode FlutterError;
    final Allocator IsEnabledMessage;
    final int IsEnabledMessageCompanion;
    AllocationNode ToggleMessage;
    long WakelockPlusApiCompanion;

    public SampleDataQueue(Allocator allocator) {
        this.IsEnabledMessage = allocator;
        int iColorUtilsCompanion = allocator.ColorUtilsCompanion();
        this.IsEnabledMessageCompanion = iColorUtilsCompanion;
        this.ColorUtils = new ParsableByteArray(32);
        AllocationNode allocationNode = new AllocationNode(0L, iColorUtilsCompanion);
        this.FlutterError = allocationNode;
        this.ColorUtilsCompanion = allocationNode;
        this.ToggleMessage = allocationNode;
    }

    public final void ColorUtils(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.FlutterError.IsEnabledMessageCompanion) {
            this.IsEnabledMessage.IsEnabledMessage(this.FlutterError.ColorUtilsCompanion);
            AllocationNode allocationNode = this.FlutterError;
            allocationNode.ColorUtilsCompanion = null;
            AllocationNode allocationNode2 = allocationNode.ColorUtils;
            allocationNode.ColorUtils = null;
            this.FlutterError = allocationNode2;
        }
        if (this.ColorUtilsCompanion.FlutterError < this.FlutterError.FlutterError) {
            this.ColorUtilsCompanion = this.FlutterError;
        }
    }

    final void IsEnabledMessageCompanion(AllocationNode allocationNode) {
        if (allocationNode.ColorUtilsCompanion == null) {
            return;
        }
        this.IsEnabledMessage.FlutterError(allocationNode);
        allocationNode.ColorUtilsCompanion = null;
        AllocationNode allocationNode2 = allocationNode.ColorUtils;
        allocationNode.ColorUtils = null;
    }

    final int IsEnabledMessageCompanion(int i) {
        if (this.ToggleMessage.ColorUtilsCompanion == null) {
            AllocationNode allocationNode = this.ToggleMessage;
            Allocation allocationFlutterError = this.IsEnabledMessage.FlutterError();
            AllocationNode allocationNode2 = new AllocationNode(this.ToggleMessage.IsEnabledMessageCompanion, this.IsEnabledMessageCompanion);
            allocationNode.ColorUtilsCompanion = allocationFlutterError;
            allocationNode.ColorUtils = allocationNode2;
        }
        return Math.min(i, (int) (this.ToggleMessage.IsEnabledMessageCompanion - this.WakelockPlusApiCompanion));
    }

    final void IsEnabledMessage(int i) {
        long j = this.WakelockPlusApiCompanion + ((long) i);
        this.WakelockPlusApiCompanion = j;
        if (j == this.ToggleMessage.IsEnabledMessageCompanion) {
            this.ToggleMessage = this.ToggleMessage.ColorUtils;
        }
    }

    static AllocationNode IsEnabledMessageCompanion(AllocationNode allocationNode, DecoderInputBuffer decoderInputBuffer, SampleQueue.SampleExtrasHolder sampleExtrasHolder, ParsableByteArray parsableByteArray) {
        int i_CREATION;
        if (decoderInputBuffer.IsEnabledMessageCompanion()) {
            long j = sampleExtrasHolder.FlutterError;
            parsableByteArray.ColorUtilsCompanion(1);
            AllocationNode allocationNodeIsEnabledMessageCompanion = IsEnabledMessageCompanion(allocationNode, j, parsableByteArray.IsEnabledMessage, 1);
            long j2 = j + 1;
            byte b = parsableByteArray.IsEnabledMessage[0];
            boolean z = (b & 128) != 0;
            int i = b & 127;
            CryptoInfo cryptoInfo = decoderInputBuffer.ColorUtils;
            if (cryptoInfo.ColorUtils == null) {
                cryptoInfo.ColorUtils = new byte[16];
            } else {
                Arrays.fill(cryptoInfo.ColorUtils, (byte) 0);
            }
            allocationNode = IsEnabledMessageCompanion(allocationNodeIsEnabledMessageCompanion, j2, cryptoInfo.ColorUtils, i);
            long j3 = j2 + ((long) i);
            if (z) {
                parsableByteArray.ColorUtilsCompanion(2);
                allocationNode = IsEnabledMessageCompanion(allocationNode, j3, parsableByteArray.IsEnabledMessage, 2);
                j3 += 2;
                i_CREATION = parsableByteArray._CREATION();
            } else {
                i_CREATION = 1;
            }
            int[] iArr = cryptoInfo.ToggleMessageCompanion;
            if (iArr == null || iArr.length < i_CREATION) {
                iArr = new int[i_CREATION];
            }
            int[] iArr2 = cryptoInfo.Messages_gKt;
            if (iArr2 == null || iArr2.length < i_CREATION) {
                iArr2 = new int[i_CREATION];
            }
            if (z) {
                int i2 = i_CREATION * 6;
                parsableByteArray.ColorUtilsCompanion(i2);
                allocationNode = IsEnabledMessageCompanion(allocationNode, j3, parsableByteArray.IsEnabledMessage, i2);
                j3 += (long) i2;
                Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                parsableByteArray.ColorUtils = 0;
                for (int i3 = 0; i3 < i_CREATION; i3++) {
                    iArr[i3] = parsableByteArray._CREATION();
                    iArr2[i3] = parsableByteArray._BOUNDARY();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = sampleExtrasHolder.IsEnabledMessageCompanion - ((int) (j3 - sampleExtrasHolder.FlutterError));
            }
            TrackOutput.CryptoData cryptoData = (TrackOutput.CryptoData) Util.ColorUtilsCompanion(sampleExtrasHolder.ColorUtilsCompanion);
            byte[] bArr = cryptoData.ColorUtilsCompanion;
            byte[] bArr2 = cryptoInfo.ColorUtils;
            int i4 = cryptoData.ColorUtils;
            int i5 = cryptoData.IsEnabledMessageCompanion;
            int i6 = cryptoData.IsEnabledMessage;
            cryptoInfo.WakelockPlusApi = i_CREATION;
            cryptoInfo.ToggleMessageCompanion = iArr;
            cryptoInfo.Messages_gKt = iArr2;
            cryptoInfo.IsEnabledMessage = bArr;
            cryptoInfo.ColorUtils = bArr2;
            cryptoInfo.WakelockPlusApiCompanion = i4;
            cryptoInfo.ColorUtilsCompanion = i5;
            cryptoInfo.FlutterError = i6;
            cryptoInfo.IsEnabledMessageCompanion.numSubSamples = i_CREATION;
            cryptoInfo.IsEnabledMessageCompanion.numBytesOfClearData = iArr;
            cryptoInfo.IsEnabledMessageCompanion.numBytesOfEncryptedData = iArr2;
            cryptoInfo.IsEnabledMessageCompanion.key = bArr;
            cryptoInfo.IsEnabledMessageCompanion.iv = bArr2;
            cryptoInfo.IsEnabledMessageCompanion.mode = i4;
            if (Util.ToggleMessage >= 24) {
                ((CryptoInfo.PatternHolderV24) Assertions.FlutterError(cryptoInfo.ToggleMessage)).IsEnabledMessage(i5, i6);
            }
            int i7 = (int) (j3 - sampleExtrasHolder.FlutterError);
            sampleExtrasHolder.FlutterError += (long) i7;
            sampleExtrasHolder.IsEnabledMessageCompanion -= i7;
        }
        if ((decoderInputBuffer.IsEnabledMessage & 268435456) == 268435456) {
            parsableByteArray.ColorUtilsCompanion(4);
            AllocationNode allocationNodeIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(allocationNode, sampleExtrasHolder.FlutterError, parsableByteArray.IsEnabledMessage, 4);
            int i_BOUNDARY = parsableByteArray._BOUNDARY();
            sampleExtrasHolder.FlutterError += 4;
            sampleExtrasHolder.IsEnabledMessageCompanion -= 4;
            decoderInputBuffer.ColorUtilsCompanion(i_BOUNDARY);
            AllocationNode allocationNodeColorUtilsCompanion = ColorUtilsCompanion(allocationNodeIsEnabledMessageCompanion2, sampleExtrasHolder.FlutterError, decoderInputBuffer.IsEnabledMessageCompanion, i_BOUNDARY);
            sampleExtrasHolder.FlutterError += (long) i_BOUNDARY;
            sampleExtrasHolder.IsEnabledMessageCompanion -= i_BOUNDARY;
            int i8 = sampleExtrasHolder.IsEnabledMessageCompanion;
            ByteBuffer byteBuffer = decoderInputBuffer.FlutterError;
            if (byteBuffer == null || byteBuffer.capacity() < i8) {
                decoderInputBuffer.FlutterError = ByteBuffer.allocate(i8);
            } else {
                decoderInputBuffer.FlutterError.clear();
            }
            return ColorUtilsCompanion(allocationNodeColorUtilsCompanion, sampleExtrasHolder.FlutterError, decoderInputBuffer.FlutterError, sampleExtrasHolder.IsEnabledMessageCompanion);
        }
        decoderInputBuffer.ColorUtilsCompanion(sampleExtrasHolder.IsEnabledMessageCompanion);
        return ColorUtilsCompanion(allocationNode, sampleExtrasHolder.FlutterError, decoderInputBuffer.IsEnabledMessageCompanion, sampleExtrasHolder.IsEnabledMessageCompanion);
    }

    static final class AllocationNode implements Allocator.AllocationNode {
        public AllocationNode ColorUtils;
        public Allocation ColorUtilsCompanion;
        public long FlutterError;
        public long IsEnabledMessageCompanion;

        public AllocationNode(long j, int i) {
            IsEnabledMessage(j, i);
        }

        public final void IsEnabledMessage(long j, int i) {
            Assertions.FlutterError(this.ColorUtilsCompanion == null);
            this.FlutterError = j;
            this.IsEnabledMessageCompanion = j + ((long) i);
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator.AllocationNode
        public final Allocation IsEnabledMessageCompanion() {
            return (Allocation) Assertions.FlutterError(this.ColorUtilsCompanion);
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator.AllocationNode
        public final Allocator.AllocationNode ColorUtils() {
            AllocationNode allocationNode = this.ColorUtils;
            if (allocationNode == null || allocationNode.ColorUtilsCompanion == null) {
                return null;
            }
            return allocationNode;
        }
    }

    private static AllocationNode ColorUtilsCompanion(AllocationNode allocationNode, long j, ByteBuffer byteBuffer, int i) {
        while (j >= allocationNode.IsEnabledMessageCompanion) {
            allocationNode = allocationNode.ColorUtils;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (allocationNode.IsEnabledMessageCompanion - j));
            byteBuffer.put(allocationNode.ColorUtilsCompanion.ColorUtils, ((int) (j - allocationNode.FlutterError)) + allocationNode.ColorUtilsCompanion.IsEnabledMessage, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == allocationNode.IsEnabledMessageCompanion) {
                allocationNode = allocationNode.ColorUtils;
            }
        }
        return allocationNode;
    }

    private static AllocationNode IsEnabledMessageCompanion(AllocationNode allocationNode, long j, byte[] bArr, int i) {
        while (j >= allocationNode.IsEnabledMessageCompanion) {
            allocationNode = allocationNode.ColorUtils;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (allocationNode.IsEnabledMessageCompanion - j));
            System.arraycopy(allocationNode.ColorUtilsCompanion.ColorUtils, ((int) (j - allocationNode.FlutterError)) + allocationNode.ColorUtilsCompanion.IsEnabledMessage, bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == allocationNode.IsEnabledMessageCompanion) {
                allocationNode = allocationNode.ColorUtils;
            }
        }
        return allocationNode;
    }
}
