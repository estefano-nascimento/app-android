package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.InvalidProtocolBufferException;
import androidx.content.preferences.protobuf.MapEntryLite;
import androidx.content.preferences.protobuf.WireFormat;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class BinaryReader implements Reader {
    /* synthetic */ BinaryReader(byte b) {
        this();
    }

    public static BinaryReader FlutterError(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new SafeHeapReader(byteBuffer, true);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    private BinaryReader() {
    }

    static final class SafeHeapReader extends BinaryReader {
        private final boolean ColorUtils;
        private final byte[] ColorUtilsCompanion;
        private int FlutterError;
        private final int IsEnabledMessage;
        private int IsEnabledMessageCompanion;
        private int ToggleMessage;
        private int ToggleMessageCompanion;

        public SafeHeapReader(ByteBuffer byteBuffer, boolean z) {
            super((byte) 0);
            this.ColorUtils = true;
            this.ColorUtilsCompanion = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.ToggleMessageCompanion = iArrayOffset;
            this.IsEnabledMessage = iArrayOffset;
            this.FlutterError = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final double ColorUtils() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                    return Double.longBitsToDouble(ICustomTabsCallback_Parcel());
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final float WakelockPlusApiCompanion() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                    return Float.intBitsToFloat(ICustomTabsCallbackStubProxy());
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final long ICustomTabsCallbackDefault() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return ICustomTabsServiceStub();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return ICustomTabsServiceStub();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int ToggleMessage() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return ICustomTabsService();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final long Messages_gKt() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                    return ICustomTabsCallback_Parcel();
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int ToggleMessageCompanion() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                    return ICustomTabsCallbackStubProxy();
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final boolean IsEnabledMessageCompanion() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return ICustomTabsService() != 0;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final String _CREATION() throws IOException {
            return FlutterError(false);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final String _BOUNDARY() throws IOException {
            return FlutterError(true);
        }

        private String FlutterError(boolean z) throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 2) {
                int iICustomTabsService = ICustomTabsService();
                if (iICustomTabsService == 0) {
                    return "";
                }
                if (iICustomTabsService >= 0) {
                    int i = this.FlutterError;
                    int i2 = this.ToggleMessageCompanion;
                    if (iICustomTabsService <= i - i2) {
                        if (z && !Utf8.IsEnabledMessageCompanion(this.ColorUtilsCompanion, i2, i2 + iICustomTabsService)) {
                            throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                        }
                        String str = new String(this.ColorUtilsCompanion, this.ToggleMessageCompanion, iICustomTabsService, Internal.IsEnabledMessage);
                        this.ToggleMessageCompanion += iICustomTabsService;
                        return str;
                    }
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final <T> T IsEnabledMessageCompanion(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 2) {
                return (T) IsEnabledMessage(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(cls), extensionRegistryLite);
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final <T> T ColorUtils(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 2) {
                return (T) IsEnabledMessage(schema, extensionRegistryLite);
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        private <T> T IsEnabledMessage(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int iICustomTabsService = ICustomTabsService();
            if (iICustomTabsService >= 0) {
                int i = this.FlutterError;
                int i2 = this.ToggleMessageCompanion;
                if (iICustomTabsService <= i - i2) {
                    int i3 = i2 + iICustomTabsService;
                    this.FlutterError = i3;
                    try {
                        T tFlutterError = schema.FlutterError();
                        schema.ColorUtilsCompanion(tFlutterError, this, extensionRegistryLite);
                        schema.IsEnabledMessageCompanion(tFlutterError);
                        if (this.ToggleMessageCompanion == i3) {
                            return tFlutterError;
                        }
                        throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
                    } finally {
                        this.FlutterError = i;
                    }
                }
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final <T> T ColorUtilsCompanion(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 3) {
                return (T) IsEnabledMessageCompanion(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(cls), extensionRegistryLite);
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final <T> T FlutterError(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 3) {
                return (T) IsEnabledMessageCompanion(schema, extensionRegistryLite);
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        private <T> T IsEnabledMessageCompanion(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = WireFormat.ColorUtils(WireFormat.IsEnabledMessage(this.ToggleMessage), 4);
            try {
                T tFlutterError = schema.FlutterError();
                schema.ColorUtilsCompanion(tFlutterError, this, extensionRegistryLite);
                schema.IsEnabledMessageCompanion(tFlutterError);
                if (this.ToggleMessage == this.IsEnabledMessageCompanion) {
                    return tFlutterError;
                }
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            } finally {
                this.IsEnabledMessageCompanion = i;
            }
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final ByteString ColorUtilsCompanion() throws IOException {
            ByteString byteStringFlutterError;
            if (WireFormat.FlutterError(this.ToggleMessage) == 2) {
                int iICustomTabsService = ICustomTabsService();
                if (iICustomTabsService == 0) {
                    return ByteString.ColorUtils;
                }
                if (iICustomTabsService >= 0) {
                    int i = this.FlutterError;
                    int i2 = this.ToggleMessageCompanion;
                    if (iICustomTabsService <= i - i2) {
                        if (this.ColorUtils) {
                            byteStringFlutterError = ByteString.IsEnabledMessage(this.ColorUtilsCompanion, i2, iICustomTabsService);
                        } else {
                            byteStringFlutterError = ByteString.FlutterError(this.ColorUtilsCompanion, i2, iICustomTabsService);
                        }
                        this.ToggleMessageCompanion += iICustomTabsService;
                        return byteStringFlutterError;
                    }
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int CoroutineDebuggingKt() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return ICustomTabsService();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int WakelockPlusApi() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return ICustomTabsService();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                    return ICustomTabsCallbackStubProxy();
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final long WakelockPlusApiCompanioncodec2() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                    return ICustomTabsCallback_Parcel();
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int ArtificialStackFrames() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return CodedInputStream.ColorUtils(ICustomTabsService());
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final long WakelockPlusApiCodec() throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                return CodedInputStream.ColorUtils(ICustomTabsServiceStub());
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void IsEnabledMessageCompanion(List<Double> list) throws IOException {
            if (list instanceof DoubleArrayList) {
                DoubleArrayList doubleArrayList = (DoubleArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError != 1) {
                    if (iFlutterError == 2) {
                        int iICustomTabsService = ICustomTabsService();
                        IsEnabledMessage(iICustomTabsService);
                        int i = this.ToggleMessageCompanion;
                        while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                            doubleArrayList.IsEnabledMessageCompanion(Double.longBitsToDouble(ICustomTabsCallback_Parcel()));
                        }
                        return;
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                    if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                        doubleArrayList.IsEnabledMessageCompanion(Double.longBitsToDouble(ICustomTabsCallback_Parcel()));
                        int i2 = this.ToggleMessageCompanion;
                        if (i2 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i2;
                            return;
                        }
                    } else {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 != 1) {
                if (iFlutterError2 == 2) {
                    int iICustomTabsService2 = ICustomTabsService();
                    IsEnabledMessage(iICustomTabsService2);
                    int i3 = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                        list.add(Double.valueOf(Double.longBitsToDouble(ICustomTabsCallback_Parcel())));
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                    list.add(Double.valueOf(Double.longBitsToDouble(ICustomTabsCallback_Parcel())));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                } else {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void WakelockPlusApiCompanion(List<Float> list) throws IOException {
            if (list instanceof FloatArrayList) {
                FloatArrayList floatArrayList = (FloatArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError == 2) {
                    int iICustomTabsService = ICustomTabsService();
                    FlutterError(iICustomTabsService);
                    int i = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                        floatArrayList.ColorUtilsCompanion(Float.intBitsToFloat(ICustomTabsCallbackStubProxy()));
                    }
                    return;
                }
                if (iFlutterError != 5) {
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                    if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                        floatArrayList.ColorUtilsCompanion(Float.intBitsToFloat(ICustomTabsCallbackStubProxy()));
                        int i2 = this.ToggleMessageCompanion;
                        if (i2 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i2;
                            return;
                        }
                    } else {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 == 2) {
                int iICustomTabsService2 = ICustomTabsService();
                FlutterError(iICustomTabsService2);
                int i3 = this.ToggleMessageCompanion;
                while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                    list.add(Float.valueOf(Float.intBitsToFloat(ICustomTabsCallbackStubProxy())));
                }
                return;
            }
            if (iFlutterError2 != 5) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                    list.add(Float.valueOf(Float.intBitsToFloat(ICustomTabsCallbackStubProxy())));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                } else {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void _BOUNDARY(List<Long> list) throws IOException {
            int i;
            int i2;
            if (list instanceof LongArrayList) {
                LongArrayList longArrayList = (LongArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError == 0) {
                    while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        longArrayList.IsEnabledMessageCompanion(ICustomTabsServiceStub());
                        int i3 = this.ToggleMessageCompanion;
                        if (i3 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i3;
                            return;
                        }
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                if (iFlutterError == 2) {
                    int iICustomTabsService = this.ToggleMessageCompanion + ICustomTabsService();
                    while (true) {
                        i2 = this.ToggleMessageCompanion;
                        if (i2 >= iICustomTabsService) {
                            break;
                        } else {
                            longArrayList.IsEnabledMessageCompanion(ICustomTabsServiceStub());
                        }
                    }
                    if (i2 != iICustomTabsService) {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 == 0) {
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    list.add(Long.valueOf(ICustomTabsServiceStub()));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            if (iFlutterError2 == 2) {
                int iICustomTabsService2 = this.ToggleMessageCompanion + ICustomTabsService();
                while (true) {
                    i = this.ToggleMessageCompanion;
                    if (i >= iICustomTabsService2) {
                        break;
                    } else {
                        list.add(Long.valueOf(ICustomTabsServiceStub()));
                    }
                }
                if (i != iICustomTabsService2) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void Messages_gKt(List<Long> list) throws IOException {
            int i;
            int i2;
            if (list instanceof LongArrayList) {
                LongArrayList longArrayList = (LongArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError == 0) {
                    while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        longArrayList.IsEnabledMessageCompanion(ICustomTabsServiceStub());
                        int i3 = this.ToggleMessageCompanion;
                        if (i3 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i3;
                            return;
                        }
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                if (iFlutterError == 2) {
                    int iICustomTabsService = this.ToggleMessageCompanion + ICustomTabsService();
                    while (true) {
                        i2 = this.ToggleMessageCompanion;
                        if (i2 >= iICustomTabsService) {
                            break;
                        } else {
                            longArrayList.IsEnabledMessageCompanion(ICustomTabsServiceStub());
                        }
                    }
                    if (i2 != iICustomTabsService) {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 == 0) {
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    list.add(Long.valueOf(ICustomTabsServiceStub()));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            if (iFlutterError2 == 2) {
                int iICustomTabsService2 = this.ToggleMessageCompanion + ICustomTabsService();
                while (true) {
                    i = this.ToggleMessageCompanion;
                    if (i >= iICustomTabsService2) {
                        break;
                    } else {
                        list.add(Long.valueOf(ICustomTabsServiceStub()));
                    }
                }
                if (i != iICustomTabsService2) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void WakelockPlusApi(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (list instanceof IntArrayList) {
                IntArrayList intArrayList = (IntArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError == 0) {
                    while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        intArrayList.IsEnabledMessageCompanion(ICustomTabsService());
                        int i3 = this.ToggleMessageCompanion;
                        if (i3 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i3;
                            return;
                        }
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                if (iFlutterError == 2) {
                    int iICustomTabsService = this.ToggleMessageCompanion + ICustomTabsService();
                    while (true) {
                        i2 = this.ToggleMessageCompanion;
                        if (i2 >= iICustomTabsService) {
                            break;
                        } else {
                            intArrayList.IsEnabledMessageCompanion(ICustomTabsService());
                        }
                    }
                    if (i2 != iICustomTabsService) {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 == 0) {
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    list.add(Integer.valueOf(ICustomTabsService()));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            if (iFlutterError2 == 2) {
                int iICustomTabsService2 = this.ToggleMessageCompanion + ICustomTabsService();
                while (true) {
                    i = this.ToggleMessageCompanion;
                    if (i >= iICustomTabsService2) {
                        break;
                    } else {
                        list.add(Integer.valueOf(ICustomTabsService()));
                    }
                }
                if (i != iICustomTabsService2) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void ToggleMessage(List<Long> list) throws IOException {
            if (list instanceof LongArrayList) {
                LongArrayList longArrayList = (LongArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError != 1) {
                    if (iFlutterError == 2) {
                        int iICustomTabsService = ICustomTabsService();
                        IsEnabledMessage(iICustomTabsService);
                        int i = this.ToggleMessageCompanion;
                        while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                            longArrayList.IsEnabledMessageCompanion(ICustomTabsCallback_Parcel());
                        }
                        return;
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                    if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                        longArrayList.IsEnabledMessageCompanion(ICustomTabsCallback_Parcel());
                        int i2 = this.ToggleMessageCompanion;
                        if (i2 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i2;
                            return;
                        }
                    } else {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 != 1) {
                if (iFlutterError2 == 2) {
                    int iICustomTabsService2 = ICustomTabsService();
                    IsEnabledMessage(iICustomTabsService2);
                    int i3 = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                        list.add(Long.valueOf(ICustomTabsCallback_Parcel()));
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                    list.add(Long.valueOf(ICustomTabsCallback_Parcel()));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                } else {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void FlutterError(List<Integer> list) throws IOException {
            if (list instanceof IntArrayList) {
                IntArrayList intArrayList = (IntArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError == 2) {
                    int iICustomTabsService = ICustomTabsService();
                    FlutterError(iICustomTabsService);
                    int i = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                        intArrayList.IsEnabledMessageCompanion(ICustomTabsCallbackStubProxy());
                    }
                    return;
                }
                if (iFlutterError != 5) {
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                    if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                        intArrayList.IsEnabledMessageCompanion(ICustomTabsCallbackStubProxy());
                        int i2 = this.ToggleMessageCompanion;
                        if (i2 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i2;
                            return;
                        }
                    } else {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 == 2) {
                int iICustomTabsService2 = ICustomTabsService();
                FlutterError(iICustomTabsService2);
                int i3 = this.ToggleMessageCompanion;
                while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                    list.add(Integer.valueOf(ICustomTabsCallbackStubProxy()));
                }
                return;
            }
            if (iFlutterError2 != 5) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                    list.add(Integer.valueOf(ICustomTabsCallbackStubProxy()));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                } else {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void ColorUtilsCompanion(List<Boolean> list) throws IOException {
            int i;
            int i2;
            if (list instanceof BooleanArrayList) {
                BooleanArrayList booleanArrayList = (BooleanArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError == 0) {
                    while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        booleanArrayList.IsEnabledMessageCompanion(ICustomTabsService() != 0);
                        int i3 = this.ToggleMessageCompanion;
                        if (i3 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i3;
                            return;
                        }
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                if (iFlutterError == 2) {
                    int iICustomTabsService = this.ToggleMessageCompanion + ICustomTabsService();
                    while (true) {
                        i2 = this.ToggleMessageCompanion;
                        if (i2 >= iICustomTabsService) {
                            break;
                        } else {
                            booleanArrayList.IsEnabledMessageCompanion(ICustomTabsService() != 0);
                        }
                    }
                    if (i2 != iICustomTabsService) {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 == 0) {
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    list.add(Boolean.valueOf(ICustomTabsService() != 0));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            if (iFlutterError2 == 2) {
                int iICustomTabsService2 = this.ToggleMessageCompanion + ICustomTabsService();
                while (true) {
                    i = this.ToggleMessageCompanion;
                    if (i >= iICustomTabsService2) {
                        break;
                    } else {
                        list.add(Boolean.valueOf(ICustomTabsService() != 0));
                    }
                }
                if (i != iICustomTabsService2) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                return;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void WakelockPlusApiCodec(List<String> list) throws IOException {
            ColorUtilsCompanion(list, false);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void WakelockPlusApiCompanionExternalSyntheticLambda1(List<String> list) throws IOException {
            ColorUtilsCompanion(list, true);
        }

        private void ColorUtilsCompanion(List<String> list, boolean z) throws IOException {
            int i;
            int i2;
            if (WireFormat.FlutterError(this.ToggleMessage) != 2) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            if ((list instanceof LazyStringList) && !z) {
                LazyStringList lazyStringList = (LazyStringList) list;
                do {
                    lazyStringList.FlutterError(ColorUtilsCompanion());
                    i2 = this.ToggleMessageCompanion;
                    if (i2 == this.FlutterError) {
                        return;
                    }
                } while (ICustomTabsService() == this.ToggleMessage);
                this.ToggleMessageCompanion = i2;
                return;
            }
            do {
                list.add(FlutterError(z));
                i = this.ToggleMessageCompanion;
                if (i == this.FlutterError) {
                    return;
                }
            } while (ICustomTabsService() == this.ToggleMessage);
            this.ToggleMessageCompanion = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.content.preferences.protobuf.Reader
        public final <T> void IsEnabledMessageCompanion(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i;
            if (WireFormat.FlutterError(this.ToggleMessage) != 2) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            int i2 = this.ToggleMessage;
            do {
                list.add(IsEnabledMessage(schema, extensionRegistryLite));
                i = this.ToggleMessageCompanion;
                if (i == this.FlutterError) {
                    return;
                }
            } while (ICustomTabsService() == i2);
            this.ToggleMessageCompanion = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.content.preferences.protobuf.Reader
        public final <T> void IsEnabledMessage(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i;
            if (WireFormat.FlutterError(this.ToggleMessage) != 3) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            int i2 = this.ToggleMessage;
            do {
                list.add(IsEnabledMessageCompanion(schema, extensionRegistryLite));
                i = this.ToggleMessageCompanion;
                if (i == this.FlutterError) {
                    return;
                }
            } while (ICustomTabsService() == i2);
            this.ToggleMessageCompanion = i;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void IsEnabledMessage(List<ByteString> list) throws IOException {
            int i;
            if (WireFormat.FlutterError(this.ToggleMessage) != 2) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                list.add(ColorUtilsCompanion());
                i = this.ToggleMessageCompanion;
                if (i == this.FlutterError) {
                    return;
                }
            } while (ICustomTabsService() == this.ToggleMessage);
            this.ToggleMessageCompanion = i;
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void CoroutineDebuggingKt(List<Integer> list) throws IOException {
            if (list instanceof IntArrayList) {
                IntArrayList intArrayList = (IntArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError != 0) {
                    if (iFlutterError == 2) {
                        int iICustomTabsService = ICustomTabsService();
                        int i = this.ToggleMessageCompanion;
                        while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                            intArrayList.IsEnabledMessageCompanion(ICustomTabsService());
                        }
                        return;
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    intArrayList.IsEnabledMessageCompanion(ICustomTabsService());
                    int i2 = this.ToggleMessageCompanion;
                    if (i2 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i2;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 != 0) {
                if (iFlutterError2 == 2) {
                    int iICustomTabsService2 = ICustomTabsService();
                    int i3 = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                        list.add(Integer.valueOf(ICustomTabsService()));
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                list.add(Integer.valueOf(ICustomTabsService()));
                int i4 = this.ToggleMessageCompanion;
                if (i4 == this.FlutterError) {
                    return;
                }
                if (ICustomTabsService() != this.ToggleMessage) {
                    this.ToggleMessageCompanion = i4;
                    return;
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void ColorUtils(List<Integer> list) throws IOException {
            if (list instanceof IntArrayList) {
                IntArrayList intArrayList = (IntArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError != 0) {
                    if (iFlutterError == 2) {
                        int iICustomTabsService = ICustomTabsService();
                        int i = this.ToggleMessageCompanion;
                        while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                            intArrayList.IsEnabledMessageCompanion(ICustomTabsService());
                        }
                        return;
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    intArrayList.IsEnabledMessageCompanion(ICustomTabsService());
                    int i2 = this.ToggleMessageCompanion;
                    if (i2 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i2;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 != 0) {
                if (iFlutterError2 == 2) {
                    int iICustomTabsService2 = ICustomTabsService();
                    int i3 = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                        list.add(Integer.valueOf(ICustomTabsService()));
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                list.add(Integer.valueOf(ICustomTabsService()));
                int i4 = this.ToggleMessageCompanion;
                if (i4 == this.FlutterError) {
                    return;
                }
                if (ICustomTabsService() != this.ToggleMessage) {
                    this.ToggleMessageCompanion = i4;
                    return;
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void ToggleMessageCompanion(List<Integer> list) throws IOException {
            if (list instanceof IntArrayList) {
                IntArrayList intArrayList = (IntArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError == 2) {
                    int iICustomTabsService = ICustomTabsService();
                    FlutterError(iICustomTabsService);
                    int i = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                        intArrayList.IsEnabledMessageCompanion(ICustomTabsCallbackStubProxy());
                    }
                    return;
                }
                if (iFlutterError != 5) {
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                    if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                        intArrayList.IsEnabledMessageCompanion(ICustomTabsCallbackStubProxy());
                        int i2 = this.ToggleMessageCompanion;
                        if (i2 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i2;
                            return;
                        }
                    } else {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 == 2) {
                int iICustomTabsService2 = ICustomTabsService();
                FlutterError(iICustomTabsService2);
                int i3 = this.ToggleMessageCompanion;
                while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                    list.add(Integer.valueOf(ICustomTabsCallbackStubProxy()));
                }
                return;
            }
            if (iFlutterError2 != 5) {
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 5) {
                if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                    list.add(Integer.valueOf(ICustomTabsCallbackStubProxy()));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                } else {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void WakelockPlusApiCompanionExternalSyntheticLambda0(List<Long> list) throws IOException {
            if (list instanceof LongArrayList) {
                LongArrayList longArrayList = (LongArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError != 1) {
                    if (iFlutterError == 2) {
                        int iICustomTabsService = ICustomTabsService();
                        IsEnabledMessage(iICustomTabsService);
                        int i = this.ToggleMessageCompanion;
                        while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                            longArrayList.IsEnabledMessageCompanion(ICustomTabsCallback_Parcel());
                        }
                        return;
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                    if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                        longArrayList.IsEnabledMessageCompanion(ICustomTabsCallback_Parcel());
                        int i2 = this.ToggleMessageCompanion;
                        if (i2 == this.FlutterError) {
                            return;
                        }
                        if (ICustomTabsService() != this.ToggleMessage) {
                            this.ToggleMessageCompanion = i2;
                            return;
                        }
                    } else {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 != 1) {
                if (iFlutterError2 == 2) {
                    int iICustomTabsService2 = ICustomTabsService();
                    IsEnabledMessage(iICustomTabsService2);
                    int i3 = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                        list.add(Long.valueOf(ICustomTabsCallback_Parcel()));
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 1) {
                if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                    list.add(Long.valueOf(ICustomTabsCallback_Parcel()));
                    int i4 = this.ToggleMessageCompanion;
                    if (i4 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    }
                } else {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void ArtificialStackFrames(List<Integer> list) throws IOException {
            if (list instanceof IntArrayList) {
                IntArrayList intArrayList = (IntArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError != 0) {
                    if (iFlutterError == 2) {
                        int iICustomTabsService = ICustomTabsService();
                        int i = this.ToggleMessageCompanion;
                        while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                            intArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(ICustomTabsService()));
                        }
                        return;
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    intArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(ICustomTabsService()));
                    int i2 = this.ToggleMessageCompanion;
                    if (i2 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i2;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 != 0) {
                if (iFlutterError2 == 2) {
                    int iICustomTabsService2 = ICustomTabsService();
                    int i3 = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                        list.add(Integer.valueOf(CodedInputStream.ColorUtils(ICustomTabsService())));
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                list.add(Integer.valueOf(CodedInputStream.ColorUtils(ICustomTabsService())));
                int i4 = this.ToggleMessageCompanion;
                if (i4 == this.FlutterError) {
                    return;
                }
                if (ICustomTabsService() != this.ToggleMessage) {
                    this.ToggleMessageCompanion = i4;
                    return;
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final void WakelockPlusApiCompanioncodec2(List<Long> list) throws IOException {
            if (list instanceof LongArrayList) {
                LongArrayList longArrayList = (LongArrayList) list;
                int iFlutterError = WireFormat.FlutterError(this.ToggleMessage);
                if (iFlutterError != 0) {
                    if (iFlutterError == 2) {
                        int iICustomTabsService = ICustomTabsService();
                        int i = this.ToggleMessageCompanion;
                        while (this.ToggleMessageCompanion < i + iICustomTabsService) {
                            longArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(ICustomTabsServiceStub()));
                        }
                        return;
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                }
                while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                    longArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(ICustomTabsServiceStub()));
                    int i2 = this.ToggleMessageCompanion;
                    if (i2 == this.FlutterError) {
                        return;
                    }
                    if (ICustomTabsService() != this.ToggleMessage) {
                        this.ToggleMessageCompanion = i2;
                        return;
                    }
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            int iFlutterError2 = WireFormat.FlutterError(this.ToggleMessage);
            if (iFlutterError2 != 0) {
                if (iFlutterError2 == 2) {
                    int iICustomTabsService2 = ICustomTabsService();
                    int i3 = this.ToggleMessageCompanion;
                    while (this.ToggleMessageCompanion < i3 + iICustomTabsService2) {
                        list.add(Long.valueOf(CodedInputStream.ColorUtils(ICustomTabsServiceStub())));
                    }
                    return;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            while (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                list.add(Long.valueOf(CodedInputStream.ColorUtils(ICustomTabsServiceStub())));
                int i4 = this.ToggleMessageCompanion;
                if (i4 == this.FlutterError) {
                    return;
                }
                if (ICustomTabsService() != this.ToggleMessage) {
                    this.ToggleMessageCompanion = i4;
                    return;
                }
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.content.preferences.protobuf.Reader
        public final <K, V> void ColorUtils(Map<K, V> map, MapEntryLite.Metadata<K, V> metadata, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            if (WireFormat.FlutterError(this.ToggleMessage) == 2) {
                int iICustomTabsService = ICustomTabsService();
                if (iICustomTabsService >= 0) {
                    int i = this.FlutterError;
                    int i2 = this.ToggleMessageCompanion;
                    if (iICustomTabsService <= i - i2) {
                        this.FlutterError = i2 + iICustomTabsService;
                        try {
                            Object objIsEnabledMessage = metadata.ColorUtils;
                            Object objIsEnabledMessage2 = metadata.IsEnabledMessageCompanion;
                            while (true) {
                                int iFlutterError = FlutterError();
                                if (iFlutterError == Integer.MAX_VALUE) {
                                    map.put(objIsEnabledMessage, objIsEnabledMessage2);
                                    return;
                                }
                                if (iFlutterError == 1) {
                                    objIsEnabledMessage = IsEnabledMessage(metadata.FlutterError, (Class<?>) null, (ExtensionRegistryLite) null);
                                } else if (iFlutterError == 2) {
                                    objIsEnabledMessage2 = IsEnabledMessage(metadata.IsEnabledMessage, metadata.IsEnabledMessageCompanion.getClass(), extensionRegistryLite);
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
                            }
                        } finally {
                            this.FlutterError = i;
                        }
                    }
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        private Object IsEnabledMessage(WireFormat.FieldType fieldType, Class<?> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            switch (AnonymousClass1.ColorUtils[fieldType.ordinal()]) {
                case 1:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Boolean.valueOf(ICustomTabsService() != 0);
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 2:
                    return ColorUtilsCompanion();
                case 3:
                    if (WireFormat.FlutterError(this.ToggleMessage) != 1) {
                        throw InvalidProtocolBufferException.FlutterError();
                    }
                    if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                        return Double.valueOf(Double.longBitsToDouble(ICustomTabsCallback_Parcel()));
                    }
                    throw InvalidProtocolBufferException.Messages_gKt();
                case 4:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Integer.valueOf(ICustomTabsService());
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 5:
                    if (WireFormat.FlutterError(this.ToggleMessage) != 5) {
                        throw InvalidProtocolBufferException.FlutterError();
                    }
                    if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                        return Integer.valueOf(ICustomTabsCallbackStubProxy());
                    }
                    throw InvalidProtocolBufferException.Messages_gKt();
                case 6:
                    if (WireFormat.FlutterError(this.ToggleMessage) != 1) {
                        throw InvalidProtocolBufferException.FlutterError();
                    }
                    if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                        return Long.valueOf(ICustomTabsCallback_Parcel());
                    }
                    throw InvalidProtocolBufferException.Messages_gKt();
                case 7:
                    if (WireFormat.FlutterError(this.ToggleMessage) != 5) {
                        throw InvalidProtocolBufferException.FlutterError();
                    }
                    if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                        return Float.valueOf(Float.intBitsToFloat(ICustomTabsCallbackStubProxy()));
                    }
                    throw InvalidProtocolBufferException.Messages_gKt();
                case 8:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Integer.valueOf(ICustomTabsService());
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 9:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Long.valueOf(ICustomTabsServiceStub());
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 10:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 2) {
                        return IsEnabledMessage(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(cls), extensionRegistryLite);
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 11:
                    if (WireFormat.FlutterError(this.ToggleMessage) != 5) {
                        throw InvalidProtocolBufferException.FlutterError();
                    }
                    if (4 <= this.FlutterError - this.ToggleMessageCompanion) {
                        return Integer.valueOf(ICustomTabsCallbackStubProxy());
                    }
                    throw InvalidProtocolBufferException.Messages_gKt();
                case 12:
                    if (WireFormat.FlutterError(this.ToggleMessage) != 1) {
                        throw InvalidProtocolBufferException.FlutterError();
                    }
                    if (8 <= this.FlutterError - this.ToggleMessageCompanion) {
                        return Long.valueOf(ICustomTabsCallback_Parcel());
                    }
                    throw InvalidProtocolBufferException.Messages_gKt();
                case 13:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Integer.valueOf(CodedInputStream.ColorUtils(ICustomTabsService()));
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 14:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Long.valueOf(CodedInputStream.ColorUtils(ICustomTabsServiceStub()));
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 15:
                    return FlutterError(true);
                case 16:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Integer.valueOf(ICustomTabsService());
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                case 17:
                    if (WireFormat.FlutterError(this.ToggleMessage) == 0) {
                        return Long.valueOf(ICustomTabsServiceStub());
                    }
                    throw InvalidProtocolBufferException.FlutterError();
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private int ICustomTabsService() throws IOException {
            int i;
            int i2 = this.ToggleMessageCompanion;
            int i3 = this.FlutterError;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            byte[] bArr = this.ColorUtilsCompanion;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.ToggleMessageCompanion = i4;
                return b;
            }
            if (i3 - i4 < 9) {
                return (int) ICustomTabsCallbackStub();
            }
            int i5 = i2 + 2;
            int i6 = (bArr[i4] << 7) ^ b;
            if (i6 < 0) {
                i = i6 ^ (-128);
            } else {
                int i7 = i2 + 3;
                int i8 = (bArr[i5] << Ascii.SO) ^ i6;
                if (i8 >= 0) {
                    i = i8 ^ 16256;
                } else {
                    int i9 = i2 + 4;
                    int i10 = i8 ^ (bArr[i7] << Ascii.NAK);
                    if (i10 < 0) {
                        i = (-2080896) ^ i10;
                    } else {
                        i7 = i2 + 5;
                        byte b2 = bArr[i9];
                        int i11 = (i10 ^ (b2 << Ascii.FS)) ^ 266354560;
                        if (b2 < 0) {
                            i9 = i2 + 6;
                            if (bArr[i7] < 0) {
                                i7 = i2 + 7;
                                if (bArr[i9] < 0) {
                                    i9 = i2 + 8;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 9;
                                        if (bArr[i9] < 0) {
                                            if (bArr[i7] < 0) {
                                                throw InvalidProtocolBufferException.IsEnabledMessage();
                                            }
                                            i5 = i2 + 10;
                                            i = i11;
                                        }
                                    }
                                }
                            }
                            i = i11;
                        }
                        i = i11;
                    }
                    i5 = i9;
                }
                i5 = i7;
            }
            this.ToggleMessageCompanion = i5;
            return i;
        }

        private long ICustomTabsServiceStub() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.ToggleMessageCompanion;
            int i2 = this.FlutterError;
            if (i2 == i) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            byte[] bArr = this.ColorUtilsCompanion;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.ToggleMessageCompanion = i3;
                return b;
            }
            if (i2 - i3 < 9) {
                return ICustomTabsCallbackStub();
            }
            int i4 = i + 2;
            int i5 = (bArr[i3] << 7) ^ b;
            if (i5 < 0) {
                j = i5 ^ (-128);
            } else {
                int i6 = i + 3;
                int i7 = (bArr[i4] << Ascii.SO) ^ i5;
                if (i7 >= 0) {
                    j = i7 ^ 16256;
                    i4 = i6;
                } else {
                    int i8 = i + 4;
                    int i9 = i7 ^ (bArr[i6] << Ascii.NAK);
                    if (i9 < 0) {
                        long j4 = (-2080896) ^ i9;
                        i4 = i8;
                        j = j4;
                    } else {
                        long j5 = i9;
                        i4 = i + 5;
                        long j6 = j5 ^ (((long) bArr[i8]) << 28);
                        if (j6 >= 0) {
                            j3 = 266354560;
                        } else {
                            int i10 = i + 6;
                            long j7 = j6 ^ (((long) bArr[i4]) << 35);
                            if (j7 < 0) {
                                j2 = -34093383808L;
                            } else {
                                i4 = i + 7;
                                j6 = j7 ^ (((long) bArr[i10]) << 42);
                                if (j6 >= 0) {
                                    j3 = 4363953127296L;
                                } else {
                                    i10 = i + 8;
                                    j7 = j6 ^ (((long) bArr[i4]) << 49);
                                    if (j7 < 0) {
                                        j2 = -558586000294016L;
                                    } else {
                                        i4 = i + 9;
                                        long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                        if (j8 < 0) {
                                            if (bArr[i4] < 0) {
                                                throw InvalidProtocolBufferException.IsEnabledMessage();
                                            }
                                            i4 = i + 10;
                                        }
                                        j = j8;
                                    }
                                }
                            }
                            j = j7 ^ j2;
                            i4 = i10;
                        }
                        j = j6 ^ j3;
                    }
                }
            }
            this.ToggleMessageCompanion = i4;
            return j;
        }

        private long ICustomTabsCallbackStub() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bICustomTabsServiceDefault = ICustomTabsServiceDefault();
                j |= ((long) (bICustomTabsServiceDefault & 127)) << i;
                if ((bICustomTabsServiceDefault & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.IsEnabledMessage();
        }

        private byte ICustomTabsServiceDefault() throws IOException {
            int i = this.ToggleMessageCompanion;
            if (i == this.FlutterError) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            byte[] bArr = this.ColorUtilsCompanion;
            this.ToggleMessageCompanion = i + 1;
            return bArr[i];
        }

        private int ICustomTabsCallbackStubProxy() {
            int i = this.ToggleMessageCompanion;
            byte[] bArr = this.ColorUtilsCompanion;
            this.ToggleMessageCompanion = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long ICustomTabsCallback_Parcel() {
            int i = this.ToggleMessageCompanion;
            byte[] bArr = this.ColorUtilsCompanion;
            this.ToggleMessageCompanion = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        private void ICustomTabsService_Parcel() throws IOException {
            int i = this.FlutterError;
            int i2 = this.ToggleMessageCompanion;
            if (i - i2 >= 10) {
                byte[] bArr = this.ColorUtilsCompanion;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.ToggleMessageCompanion = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            for (int i5 = 0; i5 < 10; i5++) {
                if (ICustomTabsServiceDefault() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.IsEnabledMessage();
        }

        private void IsEnabledMessageCompanion(int i) throws IOException {
            if (i >= 0) {
                int i2 = this.FlutterError;
                int i3 = this.ToggleMessageCompanion;
                if (i <= i2 - i3) {
                    this.ToggleMessageCompanion = i3 + i;
                    return;
                }
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        private void IEngagementSignalsCallback() throws IOException {
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = WireFormat.ColorUtils(WireFormat.IsEnabledMessage(this.ToggleMessage), 4);
            while (FlutterError() != Integer.MAX_VALUE && ICustomTabsCallback()) {
            }
            if (this.ToggleMessage != this.IsEnabledMessageCompanion) {
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
            this.IsEnabledMessageCompanion = i;
        }

        private void IsEnabledMessage(int i) throws IOException {
            if (i < 0 || i > this.FlutterError - this.ToggleMessageCompanion) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            if ((i & 7) != 0) {
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
        }

        private void FlutterError(int i) throws IOException {
            if (i < 0 || i > this.FlutterError - this.ToggleMessageCompanion) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            if ((i & 3) != 0) {
                throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
            }
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int FlutterError() throws IOException {
            if (this.ToggleMessageCompanion == this.FlutterError) {
                return Integer.MAX_VALUE;
            }
            int iICustomTabsService = ICustomTabsService();
            this.ToggleMessage = iICustomTabsService;
            if (iICustomTabsService == this.IsEnabledMessageCompanion) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.IsEnabledMessage(iICustomTabsService);
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final boolean ICustomTabsCallback() throws IOException {
            int i;
            if (this.ToggleMessageCompanion == this.FlutterError || (i = this.ToggleMessage) == this.IsEnabledMessageCompanion) {
                return false;
            }
            int iFlutterError = WireFormat.FlutterError(i);
            if (iFlutterError == 0) {
                ICustomTabsService_Parcel();
                return true;
            }
            if (iFlutterError == 1) {
                IsEnabledMessageCompanion(8);
                return true;
            }
            if (iFlutterError == 2) {
                IsEnabledMessageCompanion(ICustomTabsService());
                return true;
            }
            if (iFlutterError == 3) {
                IEngagementSignalsCallback();
                return true;
            }
            if (iFlutterError == 5) {
                IsEnabledMessageCompanion(4);
                return true;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }

        @Override // androidx.content.preferences.protobuf.Reader
        public final int IsEnabledMessage() {
            return this.ToggleMessage;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.BinaryReader$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            ColorUtils = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtils[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtils[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtils[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtils[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtils[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtils[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtils[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                ColorUtils[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                ColorUtils[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                ColorUtils[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }
}
