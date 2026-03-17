package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.collection.ArrayMap;
import androidx.versionedparcelable.VersionedParcel;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
class VersionedParcelStream extends VersionedParcel {
    private static final Charset Messages_gKt = Charset.forName(C.UTF16_NAME);
    private final DataInputStream ArtificialStackFrames;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private int ToggleMessage;
    private FieldBuffer ToggleMessageCompanion;
    private DataOutputStream WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private DataInputStream WakelockPlusApiCompanion;
    private final DataOutputStream WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean FlutterError() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected final CharSequence Messages_gKt() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final <T extends Parcelable> T WakelockPlusApi() {
        return null;
    }

    private VersionedParcelStream(InputStream inputStream, OutputStream outputStream, ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.IsEnabledMessageCompanion = 0;
        this.ToggleMessage = -1;
        this.IsEnabledMessage = -1;
        DataInputStream dataInputStream = inputStream != null ? new DataInputStream(new FilterInputStream(inputStream) { // from class: androidx.versionedparcelable.VersionedParcelStream.1
            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (VersionedParcelStream.this.IsEnabledMessage != -1 && VersionedParcelStream.this.IsEnabledMessageCompanion >= VersionedParcelStream.this.IsEnabledMessage) {
                    throw new IOException();
                }
                int i = super.read();
                VersionedParcelStream.this.IsEnabledMessageCompanion++;
                return i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (VersionedParcelStream.this.IsEnabledMessage != -1 && VersionedParcelStream.this.IsEnabledMessageCompanion >= VersionedParcelStream.this.IsEnabledMessage) {
                    throw new IOException();
                }
                int i3 = super.read(bArr, i, i2);
                if (i3 > 0) {
                    VersionedParcelStream.this.IsEnabledMessageCompanion += i3;
                }
                return i3;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                if (VersionedParcelStream.this.IsEnabledMessage != -1 && VersionedParcelStream.this.IsEnabledMessageCompanion >= VersionedParcelStream.this.IsEnabledMessage) {
                    throw new IOException();
                }
                long jSkip = super.skip(j);
                if (jSkip > 0) {
                    VersionedParcelStream.this.IsEnabledMessageCompanion += (int) jSkip;
                }
                return jSkip;
            }
        }) : null;
        this.ArtificialStackFrames = dataInputStream;
        DataOutputStream dataOutputStream = outputStream != null ? new DataOutputStream(outputStream) : null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = dataOutputStream;
        this.WakelockPlusApiCompanion = dataInputStream;
        this.WakelockPlusApi = dataOutputStream;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void ColorUtils(boolean z, boolean z2) {
        if (!z) {
            throw new RuntimeException("Serialization of this object is not allowed");
        }
        this.WakelockPlusApiCodec = z2;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void ColorUtils() {
        FieldBuffer fieldBuffer = this.ToggleMessageCompanion;
        if (fieldBuffer != null) {
            try {
                if (fieldBuffer.FlutterError.size() != 0) {
                    FieldBuffer fieldBuffer2 = this.ToggleMessageCompanion;
                    fieldBuffer2.ColorUtilsCompanion.flush();
                    int size = fieldBuffer2.FlutterError.size();
                    fieldBuffer2.IsEnabledMessageCompanion.writeInt((fieldBuffer2.ColorUtils << 16) | (size >= 65535 ? 65535 : size));
                    if (size >= 65535) {
                        fieldBuffer2.IsEnabledMessageCompanion.writeInt(size);
                    }
                    fieldBuffer2.FlutterError.writeTo(fieldBuffer2.IsEnabledMessageCompanion);
                }
                this.ToggleMessageCompanion = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected final VersionedParcel ColorUtilsCompanion() {
        return new VersionedParcelStream(this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean FlutterError(int i) {
        while (true) {
            try {
                int i2 = this.ToggleMessage;
                if (i2 == i) {
                    return true;
                }
                if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                if (this.IsEnabledMessageCompanion < this.IsEnabledMessage) {
                    this.ArtificialStackFrames.skip(r2 - r1);
                }
                this.IsEnabledMessage = -1;
                int i3 = this.ArtificialStackFrames.readInt();
                this.IsEnabledMessageCompanion = 0;
                int i4 = i3 & 65535;
                if (i4 == 65535) {
                    i4 = this.ArtificialStackFrames.readInt();
                }
                this.ToggleMessage = (i3 >> 16) & 65535;
                this.IsEnabledMessage = i4;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessage(int i) {
        ColorUtils();
        FieldBuffer fieldBuffer = new FieldBuffer(i, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.ToggleMessageCompanion = fieldBuffer;
        this.WakelockPlusApi = fieldBuffer.ColorUtilsCompanion;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessage(byte[] bArr) {
        try {
            if (bArr != null) {
                this.WakelockPlusApi.writeInt(bArr.length);
                this.WakelockPlusApi.write(bArr);
            } else {
                this.WakelockPlusApi.writeInt(-1);
            }
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected final void IsEnabledMessageCompanion(CharSequence charSequence) {
        if (!this.WakelockPlusApiCodec) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void ColorUtils(int i) {
        try {
            this.WakelockPlusApi.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void ColorUtils(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(Messages_gKt);
                this.WakelockPlusApi.writeInt(bytes.length);
                this.WakelockPlusApi.write(bytes);
                return;
            }
            this.WakelockPlusApi.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessageCompanion(boolean z) {
        try {
            this.WakelockPlusApi.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessage(Parcelable parcelable) {
        if (!this.WakelockPlusApiCodec) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final int ToggleMessageCompanion() {
        try {
            return this.WakelockPlusApiCompanion.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final String ToggleMessage() {
        try {
            int i = this.WakelockPlusApiCompanion.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.WakelockPlusApiCompanion.readFully(bArr);
            return new String(bArr, Messages_gKt);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final byte[] IsEnabledMessageCompanion() {
        try {
            int i = this.WakelockPlusApiCompanion.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.WakelockPlusApiCompanion.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean IsEnabledMessage() {
        try {
            return this.WakelockPlusApiCompanion.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    static class FieldBuffer {
        final int ColorUtils;
        final DataOutputStream ColorUtilsCompanion;
        final ByteArrayOutputStream FlutterError;
        final DataOutputStream IsEnabledMessageCompanion;

        FieldBuffer(int i, DataOutputStream dataOutputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.FlutterError = byteArrayOutputStream;
            this.ColorUtilsCompanion = new DataOutputStream(byteArrayOutputStream);
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = dataOutputStream;
        }
    }
}
