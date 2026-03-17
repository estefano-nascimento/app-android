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
import rico.com.br.library.model.StockEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class SecurityListEntityKeyPairOuterClass {

    public interface SecurityListEntityKeyPairOrBuilder extends MessageLiteOrBuilder {
    }

    private SecurityListEntityKeyPairOuterClass() {
    }

    public static final class SecurityListEntityKeyPair extends GeneratedMessageLite<SecurityListEntityKeyPair, Builder> implements SecurityListEntityKeyPairOrBuilder {
        private static final SecurityListEntityKeyPair DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<SecurityListEntityKeyPair> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private String key_ = "";
        private StockEntityOuterClass.StockEntity value_;

        private SecurityListEntityKeyPair() {
        }

        public final ByteString getKeyBytes() {
            return ByteString.copyFromUtf8(this.key_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKey(String str) {
            this.key_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKey() {
            this.key_ = getDefaultInstance().getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKeyBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.key_ = byteString.toStringUtf8();
        }

        public final StockEntityOuterClass.StockEntity getValue() {
            StockEntityOuterClass.StockEntity stockEntity = this.value_;
            return stockEntity == null ? StockEntityOuterClass.StockEntity.getDefaultInstance() : stockEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(StockEntityOuterClass.StockEntity stockEntity) {
            this.value_ = stockEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeValue(StockEntityOuterClass.StockEntity stockEntity) {
            StockEntityOuterClass.StockEntity stockEntity2 = this.value_;
            if (stockEntity2 == null || stockEntity2 == StockEntityOuterClass.StockEntity.getDefaultInstance()) {
                this.value_ = stockEntity;
            } else {
                this.value_ = StockEntityOuterClass.StockEntity.newBuilder(this.value_).mergeFrom(stockEntity).buildPartial();
            }
        }

        public static SecurityListEntityKeyPair parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SecurityListEntityKeyPair parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SecurityListEntityKeyPair parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SecurityListEntityKeyPair parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SecurityListEntityKeyPair parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SecurityListEntityKeyPair parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SecurityListEntityKeyPair parseFrom(InputStream inputStream) throws IOException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SecurityListEntityKeyPair parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SecurityListEntityKeyPair parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SecurityListEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SecurityListEntityKeyPair parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListEntityKeyPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SecurityListEntityKeyPair parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SecurityListEntityKeyPair parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListEntityKeyPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SecurityListEntityKeyPair securityListEntityKeyPair) {
            return DEFAULT_INSTANCE.createBuilder(securityListEntityKeyPair);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SecurityListEntityKeyPair, Builder> implements SecurityListEntityKeyPairOrBuilder {
            private Builder() {
                super(SecurityListEntityKeyPair.DEFAULT_INSTANCE);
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
                    return new SecurityListEntityKeyPair();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"key_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SecurityListEntityKeyPair> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SecurityListEntityKeyPair.class) {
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
            SecurityListEntityKeyPair securityListEntityKeyPair = new SecurityListEntityKeyPair();
            DEFAULT_INSTANCE = securityListEntityKeyPair;
            GeneratedMessageLite.registerDefaultInstance(SecurityListEntityKeyPair.class, securityListEntityKeyPair);
        }

        public static Parser<SecurityListEntityKeyPair> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasValue() {
            return this.value_ != null;
        }

        public final String getKey() {
            return this.key_;
        }

        public static SecurityListEntityKeyPair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.SecurityListEntityKeyPairOuterClass$1, reason: invalid class name */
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
