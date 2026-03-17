package rico.com.br.library.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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

/* JADX INFO: loaded from: classes11.dex */
public final class GenioSimulateRequestOuterClass {

    public interface GenioSimulateRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private GenioSimulateRequestOuterClass() {
    }

    public static final class GenioSimulateRequest extends GeneratedMessageLite<GenioSimulateRequest, Builder> implements GenioSimulateRequestOrBuilder {
        public static final int ACCOUNTID_FIELD_NUMBER = 1;
        public static final int AMMOUNT_FIELD_NUMBER = 3;
        private static final GenioSimulateRequest DEFAULT_INSTANCE;
        public static final int DELTA_FIELD_NUMBER = 4;
        private static volatile Parser<GenioSimulateRequest> PARSER = null;
        public static final int PRODUCT_FIELD_NUMBER = 2;
        public static final int TERMID_FIELD_NUMBER = 5;
        private int accountId_;
        private double ammount_;
        private double delta_;
        private String product_ = "";
        private String termId_ = "";

        private GenioSimulateRequest() {
        }

        public final ByteString getProductBytes() {
            return ByteString.copyFromUtf8(this.product_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProduct(String str) {
            this.product_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProduct() {
            this.product_ = getDefaultInstance().getProduct();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProductBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.product_ = byteString.toStringUtf8();
        }

        public final ByteString getTermIdBytes() {
            return ByteString.copyFromUtf8(this.termId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTermId(String str) {
            this.termId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTermId() {
            this.termId_ = getDefaultInstance().getTermId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTermIdBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.termId_ = byteString.toStringUtf8();
        }

        public static GenioSimulateRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static GenioSimulateRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GenioSimulateRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GenioSimulateRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GenioSimulateRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GenioSimulateRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GenioSimulateRequest parseFrom(InputStream inputStream) throws IOException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GenioSimulateRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GenioSimulateRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GenioSimulateRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GenioSimulateRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GenioSimulateRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GenioSimulateRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GenioSimulateRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GenioSimulateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(GenioSimulateRequest genioSimulateRequest) {
            return DEFAULT_INSTANCE.createBuilder(genioSimulateRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<GenioSimulateRequest, Builder> implements GenioSimulateRequestOrBuilder {
            private Builder() {
                super(GenioSimulateRequest.DEFAULT_INSTANCE);
            }

            public final Builder ColorUtils(int i) {
                copyOnWrite();
                ((GenioSimulateRequest) this.instance).setAccountId(i);
                return this;
            }

            public final Builder FlutterError(String str) {
                copyOnWrite();
                ((GenioSimulateRequest) this.instance).setProduct(str);
                return this;
            }

            public final Builder IsEnabledMessage(double d) {
                copyOnWrite();
                ((GenioSimulateRequest) this.instance).setAmmount(d);
                return this;
            }

            public final Builder ColorUtilsCompanion(double d) {
                copyOnWrite();
                ((GenioSimulateRequest) this.instance).setDelta(d);
                return this;
            }

            public final Builder IsEnabledMessage(String str) {
                copyOnWrite();
                ((GenioSimulateRequest) this.instance).setTermId(str);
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
                    return new GenioSimulateRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0000\u0004\u0000\u0005Ȉ", new Object[]{"accountId_", "product_", "ammount_", "delta_", "termId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GenioSimulateRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GenioSimulateRequest.class) {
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
            GenioSimulateRequest genioSimulateRequest = new GenioSimulateRequest();
            DEFAULT_INSTANCE = genioSimulateRequest;
            GeneratedMessageLite.registerDefaultInstance(GenioSimulateRequest.class, genioSimulateRequest);
        }

        public static Parser<GenioSimulateRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final String getTermId() {
            return this.termId_;
        }

        public final String getProduct() {
            return this.product_;
        }

        public final double getDelta() {
            return this.delta_;
        }

        public final double getAmmount() {
            return this.ammount_;
        }

        public final int getAccountId() {
            return this.accountId_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDelta(double d) {
            this.delta_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAmmount(double d) {
            this.ammount_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAccountId(int i) {
            this.accountId_ = i;
        }

        public static GenioSimulateRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDelta() {
            this.delta_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAmmount() {
            this.ammount_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAccountId() {
            this.accountId_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.GenioSimulateRequestOuterClass$1, reason: invalid class name */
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
