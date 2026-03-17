package rico.com.br.library.model;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class HandShakeRequestOuterClass {

    public interface HandShakeRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private HandShakeRequestOuterClass() {
    }

    public static final class HandShakeRequest extends GeneratedMessageLite<HandShakeRequest, Builder> implements HandShakeRequestOrBuilder {
        private static final HandShakeRequest DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int INSTALLATIONID_FIELD_NUMBER = 4;
        public static final int IP_FIELD_NUMBER = 6;
        public static final int MACADDRESS_FIELD_NUMBER = 5;
        public static final int OPERATIONSYSTEMVERSION_FIELD_NUMBER = 7;
        private static volatile Parser<HandShakeRequest> PARSER = null;
        public static final int PLATFORMVERSION_FIELD_NUMBER = 3;
        public static final int PLATFORM_FIELD_NUMBER = 2;
        private int id_;
        private int platform_;
        private String platformVersion_ = "";
        private String installationID_ = "";
        private String macAddress_ = "";
        private String ip_ = "";
        private String operationSystemVersion_ = "";

        private HandShakeRequest() {
        }

        public final ByteString getPlatformVersionBytes() {
            return ByteString.copyFromUtf8(this.platformVersion_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlatformVersion(String str) {
            this.platformVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlatformVersion() {
            this.platformVersion_ = getDefaultInstance().getPlatformVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlatformVersionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.platformVersion_ = byteString.toStringUtf8();
        }

        public final ByteString getInstallationIDBytes() {
            return ByteString.copyFromUtf8(this.installationID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInstallationID(String str) {
            this.installationID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInstallationID() {
            this.installationID_ = getDefaultInstance().getInstallationID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInstallationIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.installationID_ = byteString.toStringUtf8();
        }

        public final ByteString getMacAddressBytes() {
            return ByteString.copyFromUtf8(this.macAddress_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMacAddress(String str) {
            this.macAddress_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMacAddress() {
            this.macAddress_ = getDefaultInstance().getMacAddress();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMacAddressBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.macAddress_ = byteString.toStringUtf8();
        }

        public final ByteString getIpBytes() {
            return ByteString.copyFromUtf8(this.ip_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIp(String str) {
            this.ip_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIp() {
            this.ip_ = getDefaultInstance().getIp();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIpBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.ip_ = byteString.toStringUtf8();
        }

        public final ByteString getOperationSystemVersionBytes() {
            return ByteString.copyFromUtf8(this.operationSystemVersion_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperationSystemVersion(String str) {
            this.operationSystemVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperationSystemVersion() {
            this.operationSystemVersion_ = getDefaultInstance().getOperationSystemVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOperationSystemVersionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.operationSystemVersion_ = byteString.toStringUtf8();
        }

        public static HandShakeRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static HandShakeRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HandShakeRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HandShakeRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HandShakeRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HandShakeRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HandShakeRequest parseFrom(InputStream inputStream) throws IOException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HandShakeRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HandShakeRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HandShakeRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HandShakeRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HandShakeRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HandShakeRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HandShakeRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HandShakeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(HandShakeRequest handShakeRequest) {
            return DEFAULT_INSTANCE.createBuilder(handShakeRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<HandShakeRequest, Builder> implements HandShakeRequestOrBuilder {
            private Builder() {
                super(HandShakeRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessageCompanion(int i) {
                copyOnWrite();
                ((HandShakeRequest) this.instance).setId(i);
                return this;
            }

            public final Builder IsEnabledMessage(int i) {
                copyOnWrite();
                ((HandShakeRequest) this.instance).setPlatform(i);
                return this;
            }

            public final Builder ColorUtilsCompanion(String str) {
                copyOnWrite();
                ((HandShakeRequest) this.instance).setPlatformVersion(str);
                return this;
            }

            public final Builder IsEnabledMessage(String str) {
                copyOnWrite();
                ((HandShakeRequest) this.instance).setInstallationID(str);
                return this;
            }

            public final Builder ColorUtils(String str) {
                copyOnWrite();
                ((HandShakeRequest) this.instance).setMacAddress(str);
                return this;
            }

            public final Builder FlutterError(String str) {
                copyOnWrite();
                ((HandShakeRequest) this.instance).setIp(str);
                return this;
            }

            /* synthetic */ Builder(byte b) {
                this();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            byte b = 0;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new HandShakeRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"id_", "platform_", "platformVersion_", "installationID_", "macAddress_", "ip_", "operationSystemVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HandShakeRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (HandShakeRequest.class) {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            HandShakeRequest handShakeRequest = new HandShakeRequest();
            DEFAULT_INSTANCE = handShakeRequest;
            GeneratedMessageLite.registerDefaultInstance(HandShakeRequest.class, handShakeRequest);
        }

        public static Parser<HandShakeRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final String getPlatformVersion() {
            return this.platformVersion_;
        }

        public final int getPlatform() {
            return this.platform_;
        }

        public final String getOperationSystemVersion() {
            return this.operationSystemVersion_;
        }

        public final String getMacAddress() {
            return this.macAddress_;
        }

        public final String getIp() {
            return this.ip_;
        }

        public final String getInstallationID() {
            return this.installationID_;
        }

        public final int getId() {
            return this.id_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlatform(int i) {
            this.platform_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(int i) {
            this.id_ = i;
        }

        public static HandShakeRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlatform() {
            this.platform_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.HandShakeRequestOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
