package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.InvalidProtocolBufferException;
import androidx.content.preferences.protobuf.MapEntryLite;
import androidx.content.preferences.protobuf.WireFormat;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class CodedInputStreamReader implements Reader {
    private int ColorUtils;
    private final CodedInputStream ColorUtilsCompanion;
    private int IsEnabledMessage = 0;
    private int IsEnabledMessageCompanion;

    public static CodedInputStreamReader IsEnabledMessage(CodedInputStream codedInputStream) {
        if (codedInputStream.IsEnabledMessage != null) {
            return codedInputStream.IsEnabledMessage;
        }
        return new CodedInputStreamReader(codedInputStream);
    }

    private CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal.FlutterError(codedInputStream, "input");
        this.ColorUtilsCompanion = codedInputStream2;
        codedInputStream2.IsEnabledMessage = this;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int FlutterError() throws IOException {
        int i = this.IsEnabledMessage;
        if (i != 0) {
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = 0;
        } else {
            this.IsEnabledMessageCompanion = this.ColorUtilsCompanion._BOUNDARY();
        }
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 == 0 || i2 == this.ColorUtils) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.IsEnabledMessage(i2);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final boolean ICustomTabsCallback() throws IOException {
        int i;
        if (this.ColorUtilsCompanion.FlutterError() || (i = this.IsEnabledMessageCompanion) == this.ColorUtils) {
            return false;
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion(i);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final double ColorUtils() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 1) {
            return this.ColorUtilsCompanion.IsEnabledMessage();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final float WakelockPlusApiCompanion() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 5) {
            return this.ColorUtilsCompanion.ToggleMessage();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final long ICustomTabsCallbackDefault() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion.ICustomTabsCallbackStub();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int ToggleMessage() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion.ToggleMessageCompanion();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final long Messages_gKt() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 1) {
            return this.ColorUtilsCompanion.WakelockPlusApi();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int ToggleMessageCompanion() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 5) {
            return this.ColorUtilsCompanion.WakelockPlusApiCompanion();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final boolean IsEnabledMessageCompanion() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion.ColorUtils();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final String _CREATION() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
            return this.ColorUtilsCompanion.ICustomTabsCallback();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final String _BOUNDARY() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
            return this.ColorUtilsCompanion.ICustomTabsCallbackDefault();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final <T> T IsEnabledMessageCompanion(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
            return (T) ColorUtilsCompanion(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(cls), extensionRegistryLite);
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final <T> T ColorUtils(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
            return (T) ColorUtilsCompanion(schema, extensionRegistryLite);
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final <T> T ColorUtilsCompanion(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 3) {
            return (T) IsEnabledMessage(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(cls), extensionRegistryLite);
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final <T> T FlutterError(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 3) {
            return (T) IsEnabledMessage(schema, extensionRegistryLite);
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    private <T> T ColorUtilsCompanion(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int iCoroutineDebuggingKt = this.ColorUtilsCompanion.CoroutineDebuggingKt();
        if (this.ColorUtilsCompanion.ColorUtilsCompanion >= this.ColorUtilsCompanion.IsEnabledMessageCompanion) {
            throw InvalidProtocolBufferException.ToggleMessage();
        }
        int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(iCoroutineDebuggingKt);
        T tFlutterError = schema.FlutterError();
        this.ColorUtilsCompanion.ColorUtilsCompanion++;
        schema.ColorUtilsCompanion(tFlutterError, this, extensionRegistryLite);
        schema.IsEnabledMessageCompanion(tFlutterError);
        this.ColorUtilsCompanion.IsEnabledMessage(0);
        CodedInputStream codedInputStream = this.ColorUtilsCompanion;
        codedInputStream.ColorUtilsCompanion--;
        this.ColorUtilsCompanion.FlutterError(iIsEnabledMessageCompanion);
        return tFlutterError;
    }

    private <T> T IsEnabledMessage(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int i = this.ColorUtils;
        this.ColorUtils = WireFormat.ColorUtils(WireFormat.IsEnabledMessage(this.IsEnabledMessageCompanion), 4);
        try {
            T tFlutterError = schema.FlutterError();
            schema.ColorUtilsCompanion(tFlutterError, this, extensionRegistryLite);
            schema.IsEnabledMessageCompanion(tFlutterError);
            if (this.IsEnabledMessageCompanion == this.ColorUtils) {
                return tFlutterError;
            }
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        } finally {
            this.ColorUtils = i;
        }
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final ByteString ColorUtilsCompanion() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int CoroutineDebuggingKt() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion.CoroutineDebuggingKt();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int WakelockPlusApi() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion.Messages_gKt();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 5) {
            return this.ColorUtilsCompanion.WakelockPlusApiCodec();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final long WakelockPlusApiCompanioncodec2() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 1) {
            return this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int ArtificialStackFrames() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final long WakelockPlusApiCodec() throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
            return this.ColorUtilsCompanion._CREATION();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void IsEnabledMessageCompanion(List<Double> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof DoubleArrayList) {
            DoubleArrayList doubleArrayList = (DoubleArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 1) {
                do {
                    doubleArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iCoroutineDebuggingKt = this.ColorUtilsCompanion.CoroutineDebuggingKt();
                if ((iCoroutineDebuggingKt & 7) == 0) {
                    int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    do {
                        doubleArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage());
                    } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion + iCoroutineDebuggingKt);
                    return;
                }
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 1) {
            do {
                list.add(Double.valueOf(this.ColorUtilsCompanion.IsEnabledMessage()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iCoroutineDebuggingKt2 = this.ColorUtilsCompanion.CoroutineDebuggingKt();
            if ((iCoroutineDebuggingKt2 & 7) == 0) {
                int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                do {
                    list.add(Double.valueOf(this.ColorUtilsCompanion.IsEnabledMessage()));
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2 + iCoroutineDebuggingKt2);
                return;
            }
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void WakelockPlusApiCompanion(List<Float> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof FloatArrayList) {
            FloatArrayList floatArrayList = (FloatArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 2) {
                int iCoroutineDebuggingKt = this.ColorUtilsCompanion.CoroutineDebuggingKt();
                if ((iCoroutineDebuggingKt & 3) == 0) {
                    int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    do {
                        floatArrayList.ColorUtilsCompanion(this.ColorUtilsCompanion.ToggleMessage());
                    } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion + iCoroutineDebuggingKt);
                    return;
                }
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
            if (iFlutterError != 5) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                floatArrayList.ColorUtilsCompanion(this.ColorUtilsCompanion.ToggleMessage());
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY2;
            return;
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 2) {
            int iCoroutineDebuggingKt2 = this.ColorUtilsCompanion.CoroutineDebuggingKt();
            if ((iCoroutineDebuggingKt2 & 3) == 0) {
                int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                do {
                    list.add(Float.valueOf(this.ColorUtilsCompanion.ToggleMessage()));
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2 + iCoroutineDebuggingKt2);
                return;
            }
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        if (iFlutterError2 != 5) {
            throw InvalidProtocolBufferException.FlutterError();
        }
        do {
            list.add(Float.valueOf(this.ColorUtilsCompanion.ToggleMessage()));
            if (this.ColorUtilsCompanion.FlutterError()) {
                return;
            } else {
                i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            }
        } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
        this.IsEnabledMessage = i_BOUNDARY;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void _BOUNDARY(List<Long> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ICustomTabsCallbackStub());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ICustomTabsCallbackStub());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion.ICustomTabsCallbackStub()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion.ICustomTabsCallbackStub()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void Messages_gKt(List<Long> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void WakelockPlusApi(List<Integer> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ToggleMessageCompanion());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ToggleMessageCompanion());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.ToggleMessageCompanion()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.ToggleMessageCompanion()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void ToggleMessage(List<Long> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 1) {
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApi());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iCoroutineDebuggingKt = this.ColorUtilsCompanion.CoroutineDebuggingKt();
                if ((iCoroutineDebuggingKt & 7) == 0) {
                    int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    do {
                        longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApi());
                    } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion + iCoroutineDebuggingKt);
                    return;
                }
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 1) {
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApi()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iCoroutineDebuggingKt2 = this.ColorUtilsCompanion.CoroutineDebuggingKt();
            if ((iCoroutineDebuggingKt2 & 7) == 0) {
                int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                do {
                    list.add(Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApi()));
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2 + iCoroutineDebuggingKt2);
                return;
            }
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void FlutterError(List<Integer> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 2) {
                int iCoroutineDebuggingKt = this.ColorUtilsCompanion.CoroutineDebuggingKt();
                if ((iCoroutineDebuggingKt & 3) == 0) {
                    int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    do {
                        intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanion());
                    } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion + iCoroutineDebuggingKt);
                    return;
                }
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
            if (iFlutterError != 5) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanion());
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY2;
            return;
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 2) {
            int iCoroutineDebuggingKt2 = this.ColorUtilsCompanion.CoroutineDebuggingKt();
            if ((iCoroutineDebuggingKt2 & 3) == 0) {
                int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                do {
                    list.add(Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanion()));
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2 + iCoroutineDebuggingKt2);
                return;
            }
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        if (iFlutterError2 != 5) {
            throw InvalidProtocolBufferException.FlutterError();
        }
        do {
            list.add(Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanion()));
            if (this.ColorUtilsCompanion.FlutterError()) {
                return;
            } else {
                i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            }
        } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
        this.IsEnabledMessage = i_BOUNDARY;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void ColorUtilsCompanion(List<Boolean> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof BooleanArrayList) {
            BooleanArrayList booleanArrayList = (BooleanArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    booleanArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ColorUtils());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    booleanArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ColorUtils());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Boolean.valueOf(this.ColorUtilsCompanion.ColorUtils()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Boolean.valueOf(this.ColorUtilsCompanion.ColorUtils()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void WakelockPlusApiCodec(List<String> list) throws IOException {
        IsEnabledMessageCompanion(list, false);
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1(List<String> list) throws IOException {
        IsEnabledMessageCompanion(list, true);
    }

    private void IsEnabledMessageCompanion(List<String> list, boolean z) throws IOException {
        String strICustomTabsCallback;
        int i_BOUNDARY;
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) != 2) {
            throw InvalidProtocolBufferException.FlutterError();
        }
        if ((list instanceof LazyStringList) && !z) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
                lazyStringList.FlutterError(this.ColorUtilsCompanion.ColorUtilsCompanion());
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                }
                int i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                if (i_BOUNDARY2 != this.IsEnabledMessageCompanion) {
                    this.IsEnabledMessage = i_BOUNDARY2;
                    return;
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        do {
            if (z) {
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) != 2) {
                    throw InvalidProtocolBufferException.FlutterError();
                }
                strICustomTabsCallback = this.ColorUtilsCompanion.ICustomTabsCallbackDefault();
            } else {
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) != 2) {
                    throw InvalidProtocolBufferException.FlutterError();
                }
                strICustomTabsCallback = this.ColorUtilsCompanion.ICustomTabsCallback();
            }
            list.add(strICustomTabsCallback);
            if (this.ColorUtilsCompanion.FlutterError()) {
                return;
            } else {
                i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            }
        } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
        this.IsEnabledMessage = i_BOUNDARY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.content.preferences.protobuf.Reader
    public final <T> void IsEnabledMessageCompanion(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int i_BOUNDARY;
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) != 2) {
            throw InvalidProtocolBufferException.FlutterError();
        }
        int i = this.IsEnabledMessageCompanion;
        do {
            list.add(ColorUtilsCompanion(schema, extensionRegistryLite));
            if (this.ColorUtilsCompanion.FlutterError() || this.IsEnabledMessage != 0) {
                return;
            } else {
                i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            }
        } while (i_BOUNDARY == i);
        this.IsEnabledMessage = i_BOUNDARY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.content.preferences.protobuf.Reader
    public final <T> void IsEnabledMessage(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int i_BOUNDARY;
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) != 3) {
            throw InvalidProtocolBufferException.FlutterError();
        }
        int i = this.IsEnabledMessageCompanion;
        do {
            list.add(IsEnabledMessage(schema, extensionRegistryLite));
            if (this.ColorUtilsCompanion.FlutterError() || this.IsEnabledMessage != 0) {
                return;
            } else {
                i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            }
        } while (i_BOUNDARY == i);
        this.IsEnabledMessage = i_BOUNDARY;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void IsEnabledMessage(List<ByteString> list) throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) != 2) {
            throw InvalidProtocolBufferException.FlutterError();
        }
        while (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
            list.add(this.ColorUtilsCompanion.ColorUtilsCompanion());
            if (this.ColorUtilsCompanion.FlutterError()) {
                return;
            }
            int i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            if (i_BOUNDARY != this.IsEnabledMessageCompanion) {
                this.IsEnabledMessage = i_BOUNDARY;
                return;
            }
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void CoroutineDebuggingKt(List<Integer> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.CoroutineDebuggingKt());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.CoroutineDebuggingKt());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.CoroutineDebuggingKt()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.CoroutineDebuggingKt()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void ColorUtils(List<Integer> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.Messages_gKt());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.Messages_gKt());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.Messages_gKt()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.Messages_gKt()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void ToggleMessageCompanion(List<Integer> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 2) {
                int iCoroutineDebuggingKt = this.ColorUtilsCompanion.CoroutineDebuggingKt();
                if ((iCoroutineDebuggingKt & 3) == 0) {
                    int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    do {
                        intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCodec());
                    } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion + iCoroutineDebuggingKt);
                    return;
                }
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
            if (iFlutterError != 5) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCodec());
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY2;
            return;
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 2) {
            int iCoroutineDebuggingKt2 = this.ColorUtilsCompanion.CoroutineDebuggingKt();
            if ((iCoroutineDebuggingKt2 & 3) == 0) {
                int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                do {
                    list.add(Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCodec()));
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2 + iCoroutineDebuggingKt2);
                return;
            }
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        if (iFlutterError2 != 5) {
            throw InvalidProtocolBufferException.FlutterError();
        }
        do {
            list.add(Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCodec()));
            if (this.ColorUtilsCompanion.FlutterError()) {
                return;
            } else {
                i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            }
        } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
        this.IsEnabledMessage = i_BOUNDARY;
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0(List<Long> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 1) {
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iCoroutineDebuggingKt = this.ColorUtilsCompanion.CoroutineDebuggingKt();
                if ((iCoroutineDebuggingKt & 7) == 0) {
                    int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    do {
                        longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0());
                    } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion + iCoroutineDebuggingKt);
                    return;
                }
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 1) {
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iCoroutineDebuggingKt2 = this.ColorUtilsCompanion.CoroutineDebuggingKt();
            if ((iCoroutineDebuggingKt2 & 7) == 0) {
                int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                do {
                    list.add(Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0()));
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2 + iCoroutineDebuggingKt2);
                return;
            }
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void ArtificialStackFrames(List<Integer> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    intArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final void WakelockPlusApiCompanioncodec2(List<Long> list) throws IOException {
        int i_BOUNDARY;
        int i_BOUNDARY2;
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            int iFlutterError = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
            if (iFlutterError == 0) {
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion._CREATION());
                    if (this.ColorUtilsCompanion.FlutterError()) {
                        return;
                    } else {
                        i_BOUNDARY2 = this.ColorUtilsCompanion._BOUNDARY();
                    }
                } while (i_BOUNDARY2 == this.IsEnabledMessageCompanion);
                this.IsEnabledMessage = i_BOUNDARY2;
                return;
            }
            if (iFlutterError == 2) {
                int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
                do {
                    longArrayList.IsEnabledMessageCompanion(this.ColorUtilsCompanion._CREATION());
                } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion);
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        int iFlutterError2 = WireFormat.FlutterError(this.IsEnabledMessageCompanion);
        if (iFlutterError2 == 0) {
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion._CREATION()));
                if (this.ColorUtilsCompanion.FlutterError()) {
                    return;
                } else {
                    i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
                }
            } while (i_BOUNDARY == this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = i_BOUNDARY;
            return;
        }
        if (iFlutterError2 == 2) {
            int iIsEnabledMessageCompanion2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion() + this.ColorUtilsCompanion.CoroutineDebuggingKt();
            do {
                list.add(Long.valueOf(this.ColorUtilsCompanion._CREATION()));
            } while (this.ColorUtilsCompanion.IsEnabledMessageCompanion() < iIsEnabledMessageCompanion2);
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion() != iIsEnabledMessageCompanion2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.content.preferences.protobuf.Reader
    public final <K, V> void ColorUtils(Map<K, V> map, MapEntryLite.Metadata<K, V> metadata, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
            int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.ColorUtilsCompanion.CoroutineDebuggingKt());
            Object objIsEnabledMessageCompanion = metadata.ColorUtils;
            Object objIsEnabledMessageCompanion2 = metadata.IsEnabledMessageCompanion;
            while (true) {
                try {
                    int iFlutterError = FlutterError();
                    if (iFlutterError == Integer.MAX_VALUE || this.ColorUtilsCompanion.FlutterError()) {
                        break;
                    }
                    if (iFlutterError == 1) {
                        objIsEnabledMessageCompanion = IsEnabledMessageCompanion(metadata.FlutterError, (Class<?>) null, (ExtensionRegistryLite) null);
                    } else if (iFlutterError == 2) {
                        objIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(metadata.IsEnabledMessage, metadata.IsEnabledMessageCompanion.getClass(), extensionRegistryLite);
                    } else {
                        try {
                            if (!ICustomTabsCallback()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!ICustomTabsCallback()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    }
                } finally {
                    this.ColorUtilsCompanion.FlutterError(iIsEnabledMessageCompanion);
                }
            }
            map.put(objIsEnabledMessageCompanion, objIsEnabledMessageCompanion2);
            return;
        }
        throw InvalidProtocolBufferException.FlutterError();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.CodedInputStreamReader$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private Object IsEnabledMessageCompanion(WireFormat.FieldType fieldType, Class<?> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        switch (AnonymousClass1.ColorUtilsCompanion[fieldType.ordinal()]) {
            case 1:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Boolean.valueOf(this.ColorUtilsCompanion.ColorUtils());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 2:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
                    return this.ColorUtilsCompanion.ColorUtilsCompanion();
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 3:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 1) {
                    return Double.valueOf(this.ColorUtilsCompanion.IsEnabledMessage());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 4:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Integer.valueOf(this.ColorUtilsCompanion.Messages_gKt());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 5:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 5) {
                    return Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanion());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 6:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 1) {
                    return Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApi());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 7:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 5) {
                    return Float.valueOf(this.ColorUtilsCompanion.ToggleMessage());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 8:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Integer.valueOf(this.ColorUtilsCompanion.ToggleMessageCompanion());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 9:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 10:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
                    return ColorUtilsCompanion(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(cls), extensionRegistryLite);
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 11:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 5) {
                    return Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCodec());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 12:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 1) {
                    return Long.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 13:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 14:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Long.valueOf(this.ColorUtilsCompanion._CREATION());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 15:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 2) {
                    return this.ColorUtilsCompanion.ICustomTabsCallbackDefault();
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 16:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Integer.valueOf(this.ColorUtilsCompanion.CoroutineDebuggingKt());
                }
                throw InvalidProtocolBufferException.FlutterError();
            case 17:
                if (WireFormat.FlutterError(this.IsEnabledMessageCompanion) == 0) {
                    return Long.valueOf(this.ColorUtilsCompanion.ICustomTabsCallbackStub());
                }
                throw InvalidProtocolBufferException.FlutterError();
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    @Override // androidx.content.preferences.protobuf.Reader
    public final int IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
