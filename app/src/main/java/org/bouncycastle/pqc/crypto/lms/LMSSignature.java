package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.io.Streams;

/* JADX INFO: loaded from: classes11.dex */
class LMSSignature implements Encodable {
    private final LMOtsSignature otsSignature;
    private final LMSigParameters parameter;
    private final int q;
    private final byte[][] y;

    public int hashCode() {
        int i = this.q;
        LMOtsSignature lMOtsSignature = this.otsSignature;
        int iHashCode = lMOtsSignature != null ? lMOtsSignature.hashCode() : 0;
        LMSigParameters lMSigParameters = this.parameter;
        return (((((i * 31) + iHashCode) * 31) + (lMSigParameters != null ? lMSigParameters.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.y);
    }

    public byte[][] getY() {
        return this.y;
    }

    public int getQ() {
        return this.q;
    }

    public LMSigParameters getParameter() {
        return this.parameter;
    }

    public LMOtsSignature getOtsSignature() {
        return this.otsSignature;
    }

    @Override // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
        return Composer.compose().u32str(this.q).bytes(this.otsSignature.getEncoded()).u32str(this.parameter.getType()).bytes(this.y).build();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LMSSignature lMSSignature = (LMSSignature) obj;
        if (this.q != lMSSignature.q) {
            return false;
        }
        LMOtsSignature lMOtsSignature = this.otsSignature;
        if (lMOtsSignature == null ? lMSSignature.otsSignature != null : !lMOtsSignature.equals(lMSSignature.otsSignature)) {
            return false;
        }
        LMSigParameters lMSigParameters = this.parameter;
        if (lMSigParameters == null ? lMSSignature.parameter == null : lMSigParameters.equals(lMSSignature.parameter)) {
            return Arrays.deepEquals(this.y, lMSSignature.y);
        }
        return false;
    }

    public static LMSSignature getInstance(Object obj) throws Throwable {
        DataInputStream dataInputStream;
        while (!(obj instanceof LMSSignature)) {
            if (obj instanceof DataInputStream) {
                DataInputStream dataInputStream2 = (DataInputStream) obj;
                int i = dataInputStream2.readInt();
                LMOtsSignature lMOtsSignature = LMOtsSignature.getInstance(obj);
                LMSigParameters parametersForType = LMSigParameters.getParametersForType(dataInputStream2.readInt());
                int h = parametersForType.getH();
                byte[][] bArr = new byte[h][];
                for (int i2 = 0; i2 < h; i2++) {
                    byte[] bArr2 = new byte[parametersForType.getM()];
                    bArr[i2] = bArr2;
                    dataInputStream2.readFully(bArr2);
                }
                return new LMSSignature(i, lMOtsSignature, parametersForType, bArr);
            }
            if (obj instanceof byte[]) {
                try {
                    dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = null;
                }
                try {
                    LMSSignature lMSSignature = getInstance(dataInputStream);
                    dataInputStream.close();
                    return lMSSignature;
                } catch (Throwable th2) {
                    th = th2;
                    if (dataInputStream != null) {
                        dataInputStream.close();
                    }
                    throw th;
                }
            }
            if (!(obj instanceof InputStream)) {
                StringBuilder sb = new StringBuilder("cannot parse ");
                sb.append(obj);
                throw new IllegalArgumentException(sb.toString());
            }
            obj = Streams.readAll((InputStream) obj);
        }
        return (LMSSignature) obj;
    }

    public LMSSignature(int i, LMOtsSignature lMOtsSignature, LMSigParameters lMSigParameters, byte[][] bArr) {
        this.q = i;
        this.otsSignature = lMOtsSignature;
        this.parameter = lMSigParameters;
        this.y = bArr;
    }
}
