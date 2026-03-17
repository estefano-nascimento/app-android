package org.bouncycastle.crypto.engines;

import io.flutter.embedding.android.KeyboardMap;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.MaxBytesExceededException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.SkippingStreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes11.dex */
public class Salsa20Engine implements SkippingStreamCipher {
    public static final int DEFAULT_ROUNDS = 20;
    private static final int STATE_SIZE = 16;
    private static final int[] TAU_SIGMA = Pack.littleEndianToInt(Strings.toByteArray("expand 16-byte kexpand 32-byte k"), 0, 8);
    protected static final byte[] sigma = Strings.toByteArray("expand 32-byte k");
    protected static final byte[] tau = Strings.toByteArray("expand 16-byte k");
    private int cW0;
    private int cW1;
    private int cW2;
    protected int[] engineState;
    private int index;
    private boolean initialised;
    private byte[] keyStream;
    protected int rounds;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f273x;

    protected int getNonceSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long skip(long j) {
        long j2;
        if (j >= 0) {
            if (j >= 64) {
                long j3 = j / 64;
                advanceCounter(j3);
                j2 = j - (j3 * 64);
            } else {
                j2 = j;
            }
            int i = this.index;
            int i2 = (((int) j2) + i) & 63;
            this.index = i2;
            if (i2 < i) {
                advanceCounter();
            }
        } else {
            long j4 = -j;
            if (j4 >= 64) {
                long j5 = j4 / 64;
                retreatCounter(j5);
                j4 -= j5 * 64;
            }
            for (long j6 = 0; j6 < j4; j6++) {
                if (this.index == 0) {
                    retreatCounter();
                }
                this.index = (this.index - 1) & 63;
            }
        }
        generateKeyStream(this.keyStream);
        return j;
    }

    protected void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                StringBuilder sb = new StringBuilder();
                sb.append(getAlgorithmName());
                sb.append(" requires 128 bit or 256 bit key");
                throw new IllegalArgumentException(sb.toString());
            }
            int length = (bArr.length - 16) / 4;
            int[] iArr = this.engineState;
            int[] iArr2 = TAU_SIGMA;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            Pack.littleEndianToInt(bArr, 0, iArr, 1, 4);
            Pack.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 11, 4);
        }
        Pack.littleEndianToInt(bArr2, 0, this.engineState, 6, 2);
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long seekTo(long j) {
        reset();
        return skip(j);
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
        if (limitExceeded()) {
            throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
        }
        byte[] bArr = this.keyStream;
        int i = this.index;
        byte b2 = (byte) (b ^ bArr[i]);
        int i2 = (i + 1) & 63;
        this.index = i2;
        if (i2 == 0) {
            advanceCounter();
            generateKeyStream(this.keyStream);
        }
        return b2;
    }

    protected void retreatCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i != 0) {
            int[] iArr = this.engineState;
            int i3 = iArr[9];
            if ((((long) i3) & KeyboardMap.kValueMask) < (((long) i) & KeyboardMap.kValueMask)) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
            iArr[9] = i3 - i;
        }
        int[] iArr2 = this.engineState;
        int i4 = iArr2[8];
        if ((((long) i4) & KeyboardMap.kValueMask) >= (KeyboardMap.kValueMask & ((long) i2))) {
            iArr2[8] = i4 - i2;
            return;
        }
        int i5 = iArr2[9];
        if (i5 == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr2[9] = i5 - 1;
        iArr2[8] = i4 - i2;
    }

    protected void retreatCounter() {
        int[] iArr = this.engineState;
        int i = iArr[8];
        if (i == 0 && iArr[9] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i2 = i - 1;
        iArr[8] = i2;
        if (i2 == -1) {
            iArr[9] = iArr[9] - 1;
        }
    }

    protected void resetCounter() {
        int[] iArr = this.engineState;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        this.index = 0;
        resetLimitCounter();
        resetCounter();
        generateKeyStream(this.keyStream);
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (!this.initialised) {
            StringBuilder sb = new StringBuilder();
            sb.append(getAlgorithmName());
            sb.append(" not initialised");
            throw new IllegalStateException(sb.toString());
        }
        if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i3 + i2 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (limitExceeded(i2)) {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        }
        for (int i4 = 0; i4 < i2; i4++) {
            byte[] bArr3 = this.keyStream;
            int i5 = this.index;
            bArr2[i4 + i3] = (byte) (bArr3[i5] ^ bArr[i4 + i]);
            int i6 = (i5 + 1) & 63;
            this.index = i6;
            if (i6 == 0) {
                advanceCounter();
                generateKeyStream(this.keyStream);
            }
        }
        return i2;
    }

    protected void packTauOrSigma(int i, int[] iArr, int i2) {
        int i3 = (i - 16) / 4;
        int[] iArr2 = TAU_SIGMA;
        iArr[i2] = iArr2[i3];
        iArr[i2 + 1] = iArr2[i3 + 1];
        iArr[i2 + 2] = iArr2[i3 + 2];
        iArr[i2 + 3] = iArr2[i3 + 3];
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof ParametersWithIV)) {
            StringBuilder sb = new StringBuilder();
            sb.append(getAlgorithmName());
            sb.append(" Init parameters must include an IV");
            throw new IllegalArgumentException(sb.toString());
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        byte[] iv = parametersWithIV.getIV();
        if (iv == null || iv.length != getNonceSize()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getAlgorithmName());
            sb2.append(" requires exactly ");
            sb2.append(getNonceSize());
            sb2.append(" bytes of IV");
            throw new IllegalArgumentException(sb2.toString());
        }
        CipherParameters parameters = parametersWithIV.getParameters();
        if (parameters == null) {
            if (!this.initialised) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(getAlgorithmName());
                sb3.append(" KeyParameter can not be null for first initialisation");
                throw new IllegalStateException(sb3.toString());
            }
            setKey(null, iv);
        } else {
            if (!(parameters instanceof KeyParameter)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(getAlgorithmName());
                sb4.append(" Init parameters must contain a KeyParameter (or null for re-init)");
                throw new IllegalArgumentException(sb4.toString());
            }
            setKey(((KeyParameter) parameters).getKey(), iv);
        }
        reset();
        this.initialised = true;
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long getPosition() {
        return (getCounter() * 64) + ((long) this.index);
    }

    protected long getCounter() {
        int[] iArr = this.engineState;
        return (((long) iArr[9]) << 32) | (((long) iArr[8]) & KeyboardMap.kValueMask);
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        if (this.rounds == 20) {
            return "Salsa20";
        }
        StringBuilder sb = new StringBuilder("Salsa20/");
        sb.append(this.rounds);
        return sb.toString();
    }

    protected void generateKeyStream(byte[] bArr) {
        salsaCore(this.rounds, this.engineState, this.f273x);
        Pack.intToLittleEndian(this.f273x, bArr, 0);
    }

    protected void advanceCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i > 0) {
            int[] iArr = this.engineState;
            iArr[9] = iArr[9] + i;
        }
        int[] iArr2 = this.engineState;
        int i3 = iArr2[8];
        int i4 = i2 + i3;
        iArr2[8] = i4;
        if (i3 == 0 || i4 >= i3) {
            return;
        }
        iArr2[9] = iArr2[9] + 1;
    }

    protected void advanceCounter() {
        int[] iArr = this.engineState;
        int i = iArr[8] + 1;
        iArr[8] = i;
        if (i == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    public static void salsaCore(int i, int[] iArr, int[] iArr2) {
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        boolean z = false;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = 7;
        int i10 = iArr[7];
        int i11 = iArr[8];
        int i12 = 9;
        int i13 = iArr[9];
        int i14 = iArr[10];
        int i15 = iArr[11];
        int i16 = iArr[12];
        int i17 = 13;
        int i18 = iArr[13];
        int i19 = iArr[14];
        int iRotateLeft = iArr[15];
        int iRotateLeft2 = i19;
        int iRotateLeft3 = i18;
        int iRotateLeft4 = i16;
        int iRotateLeft5 = i15;
        int iRotateLeft6 = i14;
        int iRotateLeft7 = i13;
        int i20 = i11;
        int iRotateLeft8 = i10;
        int i21 = i8;
        int i22 = i7;
        int i23 = i6;
        int i24 = i5;
        int iRotateLeft9 = i4;
        int iRotateLeft10 = i3;
        int i25 = i2;
        int i26 = i;
        while (i26 > 0) {
            int iRotateLeft11 = Integers.rotateLeft(i25 + iRotateLeft4, i9) ^ i23;
            int iRotateLeft12 = i20 ^ Integers.rotateLeft(iRotateLeft11 + i25, i12);
            int iRotateLeft13 = iRotateLeft4 ^ Integers.rotateLeft(iRotateLeft12 + iRotateLeft11, i17);
            int iRotateLeft14 = Integers.rotateLeft(iRotateLeft13 + iRotateLeft12, 18) ^ i25;
            int iRotateLeft15 = iRotateLeft7 ^ Integers.rotateLeft(i22 + iRotateLeft10, i9);
            int iRotateLeft16 = iRotateLeft3 ^ Integers.rotateLeft(iRotateLeft15 + i22, i12);
            int iRotateLeft17 = iRotateLeft10 ^ Integers.rotateLeft(iRotateLeft16 + iRotateLeft15, i17);
            int iRotateLeft18 = Integers.rotateLeft(iRotateLeft17 + iRotateLeft16, 18) ^ i22;
            int iRotateLeft19 = iRotateLeft2 ^ Integers.rotateLeft(iRotateLeft6 + i21, 7);
            int iRotateLeft20 = iRotateLeft9 ^ Integers.rotateLeft(iRotateLeft19 + iRotateLeft6, 9);
            int iRotateLeft21 = i21 ^ Integers.rotateLeft(iRotateLeft20 + iRotateLeft19, 13);
            int iRotateLeft22 = iRotateLeft6 ^ Integers.rotateLeft(iRotateLeft21 + iRotateLeft20, 18);
            int iRotateLeft23 = i24 ^ Integers.rotateLeft(iRotateLeft + iRotateLeft5, 7);
            int iRotateLeft24 = iRotateLeft8 ^ Integers.rotateLeft(iRotateLeft23 + iRotateLeft, 9);
            int i27 = i26;
            int iRotateLeft25 = iRotateLeft5 ^ Integers.rotateLeft(iRotateLeft24 + iRotateLeft23, 13);
            int iRotateLeft26 = iRotateLeft ^ Integers.rotateLeft(iRotateLeft25 + iRotateLeft24, 18);
            iRotateLeft10 = iRotateLeft17 ^ Integers.rotateLeft(iRotateLeft14 + iRotateLeft23, 7);
            iRotateLeft9 = iRotateLeft20 ^ Integers.rotateLeft(iRotateLeft10 + iRotateLeft14, 9);
            int iRotateLeft27 = iRotateLeft23 ^ Integers.rotateLeft(iRotateLeft9 + iRotateLeft10, 13);
            int iRotateLeft28 = Integers.rotateLeft(iRotateLeft27 + iRotateLeft9, 18);
            int iRotateLeft29 = iRotateLeft21 ^ Integers.rotateLeft(iRotateLeft18 + iRotateLeft11, 7);
            iRotateLeft8 = iRotateLeft24 ^ Integers.rotateLeft(iRotateLeft29 + iRotateLeft18, 9);
            int iRotateLeft30 = Integers.rotateLeft(iRotateLeft8 + iRotateLeft29, 13) ^ iRotateLeft11;
            int iRotateLeft31 = Integers.rotateLeft(iRotateLeft30 + iRotateLeft8, 18) ^ iRotateLeft18;
            iRotateLeft5 = iRotateLeft25 ^ Integers.rotateLeft(iRotateLeft22 + iRotateLeft15, 7);
            int iRotateLeft32 = Integers.rotateLeft(iRotateLeft5 + iRotateLeft22, 9) ^ iRotateLeft12;
            iRotateLeft7 = iRotateLeft15 ^ Integers.rotateLeft(iRotateLeft32 + iRotateLeft5, 13);
            iRotateLeft6 = iRotateLeft22 ^ Integers.rotateLeft(iRotateLeft7 + iRotateLeft32, 18);
            iRotateLeft4 = iRotateLeft13 ^ Integers.rotateLeft(iRotateLeft26 + iRotateLeft19, 7);
            iRotateLeft3 = iRotateLeft16 ^ Integers.rotateLeft(iRotateLeft4 + iRotateLeft26, 9);
            iRotateLeft2 = iRotateLeft19 ^ Integers.rotateLeft(iRotateLeft3 + iRotateLeft4, 13);
            iRotateLeft = iRotateLeft26 ^ Integers.rotateLeft(iRotateLeft2 + iRotateLeft3, 18);
            i25 = iRotateLeft14 ^ iRotateLeft28;
            i20 = iRotateLeft32;
            i23 = iRotateLeft30;
            i22 = iRotateLeft31;
            i24 = iRotateLeft27;
            z = false;
            i17 = 13;
            i12 = 9;
            i9 = 7;
            i21 = iRotateLeft29;
            i26 = i27 - 2;
        }
        boolean z2 = z;
        iArr2[z2 ? 1 : 0] = i25 + iArr[z2 ? 1 : 0];
        iArr2[1] = iRotateLeft10 + iArr[1];
        iArr2[2] = iRotateLeft9 + iArr[2];
        iArr2[3] = i24 + iArr[3];
        iArr2[4] = i23 + iArr[4];
        iArr2[5] = i22 + iArr[5];
        iArr2[6] = i21 + iArr[6];
        iArr2[7] = iRotateLeft8 + iArr[7];
        iArr2[8] = i20 + iArr[8];
        iArr2[9] = iRotateLeft7 + iArr[9];
        iArr2[10] = iRotateLeft6 + iArr[10];
        iArr2[11] = iRotateLeft5 + iArr[11];
        iArr2[12] = iRotateLeft4 + iArr[12];
        iArr2[13] = iRotateLeft3 + iArr[13];
        iArr2[14] = iRotateLeft2 + iArr[14];
        iArr2[15] = iRotateLeft + iArr[15];
    }

    private void resetLimitCounter() {
        this.cW0 = 0;
        this.cW1 = 0;
        this.cW2 = 0;
    }

    private boolean limitExceeded(int i) {
        int i2 = this.cW0 + i;
        this.cW0 = i2;
        if (i2 >= i || i2 < 0) {
            return false;
        }
        int i3 = this.cW1 + 1;
        this.cW1 = i3;
        if (i3 != 0) {
            return false;
        }
        int i4 = this.cW2 + 1;
        this.cW2 = i4;
        return (i4 & 32) != 0;
    }

    private boolean limitExceeded() {
        int i = this.cW0 + 1;
        this.cW0 = i;
        if (i == 0) {
            int i2 = this.cW1 + 1;
            this.cW1 = i2;
            if (i2 == 0) {
                int i3 = this.cW2 + 1;
                this.cW2 = i3;
                return (i3 & 32) != 0;
            }
        }
        return false;
    }

    public Salsa20Engine(int i) {
        this.index = 0;
        this.engineState = new int[16];
        this.f273x = new int[16];
        this.keyStream = new byte[64];
        this.initialised = false;
        if (i <= 0 || (i & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.rounds = i;
    }

    public Salsa20Engine() {
        this(20);
    }
}
