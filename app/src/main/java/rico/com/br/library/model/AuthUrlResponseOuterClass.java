package rico.com.br.library.model;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import rico.com.br.library.model.ProviderConnectionEntityOuterClass;

/* JADX INFO: loaded from: classes5.dex */
public final class AuthUrlResponseOuterClass {

    public interface AuthUrlResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private AuthUrlResponseOuterClass() {
    }

    public static final class AuthUrlResponse extends GeneratedMessageLite<AuthUrlResponse, Builder> implements AuthUrlResponseOrBuilder {
        private static final AuthUrlResponse DEFAULT_INSTANCE;
        private static volatile Parser<AuthUrlResponse> PARSER = null;
        public static final int PROVIDERCONNECTION_FIELD_NUMBER = 2;
        public static final int VERSION_FIELD_NUMBER = 1;
        private Internal.ProtobufList<ProviderConnectionEntityOuterClass.ProviderConnectionEntity> providerConnection_ = emptyProtobufList();
        private long version_;

        private AuthUrlResponse() {
        }

        public final int getProviderConnectionCount() {
            return this.providerConnection_.size();
        }

        public final ProviderConnectionEntityOuterClass.ProviderConnectionEntity getProviderConnection(int i) {
            return this.providerConnection_.get(i);
        }

        public final ProviderConnectionEntityOuterClass.ProviderConnectionEntityOrBuilder getProviderConnectionOrBuilder(int i) {
            return this.providerConnection_.get(i);
        }

        private void ensureProviderConnectionIsMutable() {
            Internal.ProtobufList<ProviderConnectionEntityOuterClass.ProviderConnectionEntity> protobufList = this.providerConnection_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.providerConnection_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProviderConnection(int i, ProviderConnectionEntityOuterClass.ProviderConnectionEntity providerConnectionEntity) {
            ensureProviderConnectionIsMutable();
            this.providerConnection_.set(i, providerConnectionEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addProviderConnection(ProviderConnectionEntityOuterClass.ProviderConnectionEntity providerConnectionEntity) {
            ensureProviderConnectionIsMutable();
            this.providerConnection_.add(providerConnectionEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addProviderConnection(int i, ProviderConnectionEntityOuterClass.ProviderConnectionEntity providerConnectionEntity) {
            ensureProviderConnectionIsMutable();
            this.providerConnection_.add(i, providerConnectionEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllProviderConnection(Iterable<? extends ProviderConnectionEntityOuterClass.ProviderConnectionEntity> iterable) {
            ensureProviderConnectionIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.providerConnection_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProviderConnection() {
            this.providerConnection_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeProviderConnection(int i) {
            ensureProviderConnectionIsMutable();
            this.providerConnection_.remove(i);
        }

        public static AuthUrlResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static AuthUrlResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AuthUrlResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AuthUrlResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AuthUrlResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AuthUrlResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AuthUrlResponse parseFrom(InputStream inputStream) throws IOException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AuthUrlResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AuthUrlResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AuthUrlResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AuthUrlResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AuthUrlResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AuthUrlResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AuthUrlResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AuthUrlResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(AuthUrlResponse authUrlResponse) {
            return DEFAULT_INSTANCE.createBuilder(authUrlResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<AuthUrlResponse, Builder> implements AuthUrlResponseOrBuilder {
            private Builder() {
                super(AuthUrlResponse.DEFAULT_INSTANCE);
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
                    return new AuthUrlResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0002\u0002\u001b", new Object[]{"version_", "providerConnection_", ProviderConnectionEntityOuterClass.ProviderConnectionEntity.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AuthUrlResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AuthUrlResponse.class) {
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
            AuthUrlResponse authUrlResponse = new AuthUrlResponse();
            DEFAULT_INSTANCE = authUrlResponse;
            GeneratedMessageLite.registerDefaultInstance(AuthUrlResponse.class, authUrlResponse);
        }

        public static Parser<AuthUrlResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final long getVersion() {
            return this.version_;
        }

        public final List<? extends ProviderConnectionEntityOuterClass.ProviderConnectionEntityOrBuilder> getProviderConnectionOrBuilderList() {
            return this.providerConnection_;
        }

        public final List<ProviderConnectionEntityOuterClass.ProviderConnectionEntity> getProviderConnectionList() {
            return this.providerConnection_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(long j) {
            this.version_ = j;
        }

        public static AuthUrlResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = 0L;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.AuthUrlResponseOuterClass$1, reason: invalid class name */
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
