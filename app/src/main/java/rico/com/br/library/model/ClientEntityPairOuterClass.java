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
import rico.com.br.library.model.ClientEntityOuterClass;

/* JADX INFO: loaded from: classes11.dex */
public final class ClientEntityPairOuterClass {

    public interface ClientEntityPairOrBuilder extends MessageLiteOrBuilder {
    }

    private ClientEntityPairOuterClass() {
    }

    public static final class ClientEntityPair extends GeneratedMessageLite<ClientEntityPair, Builder> implements ClientEntityPairOrBuilder {
        private static final ClientEntityPair DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<ClientEntityPair> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int key_;
        private ClientEntityOuterClass.ClientEntity value_;

        private ClientEntityPair() {
        }

        public final ClientEntityOuterClass.ClientEntity getValue() {
            ClientEntityOuterClass.ClientEntity clientEntity = this.value_;
            return clientEntity == null ? ClientEntityOuterClass.ClientEntity.getDefaultInstance() : clientEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(ClientEntityOuterClass.ClientEntity clientEntity) {
            this.value_ = clientEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeValue(ClientEntityOuterClass.ClientEntity clientEntity) {
            ClientEntityOuterClass.ClientEntity clientEntity2 = this.value_;
            if (clientEntity2 == null || clientEntity2 == ClientEntityOuterClass.ClientEntity.getDefaultInstance()) {
                this.value_ = clientEntity;
            } else {
                this.value_ = ClientEntityOuterClass.ClientEntity.newBuilder(this.value_).mergeFrom(clientEntity).buildPartial();
            }
        }

        public static ClientEntityPair parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ClientEntityPair parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ClientEntityPair parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ClientEntityPair parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ClientEntityPair parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ClientEntityPair parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ClientEntityPair parseFrom(InputStream inputStream) throws IOException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClientEntityPair parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ClientEntityPair parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ClientEntityPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClientEntityPair parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ClientEntityPair) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ClientEntityPair parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ClientEntityPair parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ClientEntityPair) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ClientEntityPair clientEntityPair) {
            return DEFAULT_INSTANCE.createBuilder(clientEntityPair);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ClientEntityPair, Builder> implements ClientEntityPairOrBuilder {
            private Builder() {
                super(ClientEntityPair.DEFAULT_INSTANCE);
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
                    return new ClientEntityPair();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\t", new Object[]{"key_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ClientEntityPair> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ClientEntityPair.class) {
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
            ClientEntityPair clientEntityPair = new ClientEntityPair();
            DEFAULT_INSTANCE = clientEntityPair;
            GeneratedMessageLite.registerDefaultInstance(ClientEntityPair.class, clientEntityPair);
        }

        public static Parser<ClientEntityPair> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasValue() {
            return this.value_ != null;
        }

        public final int getKey() {
            return this.key_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKey(int i) {
            this.key_ = i;
        }

        public static ClientEntityPair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKey() {
            this.key_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ClientEntityPairOuterClass$1, reason: invalid class name */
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
