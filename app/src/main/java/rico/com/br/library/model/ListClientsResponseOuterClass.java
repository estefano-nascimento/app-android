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
import rico.com.br.library.model.ClientEntityPairOuterClass;

/* JADX INFO: loaded from: classes11.dex */
public final class ListClientsResponseOuterClass {

    public interface ListClientsResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private ListClientsResponseOuterClass() {
    }

    public static final class ListClientsResponse extends GeneratedMessageLite<ListClientsResponse, Builder> implements ListClientsResponseOrBuilder {
        public static final int CLIENTS_FIELD_NUMBER = 1;
        private static final ListClientsResponse DEFAULT_INSTANCE;
        private static volatile Parser<ListClientsResponse> PARSER;
        private Internal.ProtobufList<ClientEntityPairOuterClass.ClientEntityPair> clients_ = emptyProtobufList();

        private ListClientsResponse() {
        }

        public final int getClientsCount() {
            return this.clients_.size();
        }

        public final ClientEntityPairOuterClass.ClientEntityPair getClients(int i) {
            return this.clients_.get(i);
        }

        public final ClientEntityPairOuterClass.ClientEntityPairOrBuilder getClientsOrBuilder(int i) {
            return this.clients_.get(i);
        }

        private void ensureClientsIsMutable() {
            Internal.ProtobufList<ClientEntityPairOuterClass.ClientEntityPair> protobufList = this.clients_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.clients_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClients(int i, ClientEntityPairOuterClass.ClientEntityPair clientEntityPair) {
            ensureClientsIsMutable();
            this.clients_.set(i, clientEntityPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addClients(ClientEntityPairOuterClass.ClientEntityPair clientEntityPair) {
            ensureClientsIsMutable();
            this.clients_.add(clientEntityPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addClients(int i, ClientEntityPairOuterClass.ClientEntityPair clientEntityPair) {
            ensureClientsIsMutable();
            this.clients_.add(i, clientEntityPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllClients(Iterable<? extends ClientEntityPairOuterClass.ClientEntityPair> iterable) {
            ensureClientsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.clients_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClients() {
            this.clients_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeClients(int i) {
            ensureClientsIsMutable();
            this.clients_.remove(i);
        }

        public static ListClientsResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListClientsResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListClientsResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListClientsResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListClientsResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListClientsResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListClientsResponse parseFrom(InputStream inputStream) throws IOException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListClientsResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListClientsResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListClientsResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListClientsResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListClientsResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListClientsResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListClientsResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListClientsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListClientsResponse listClientsResponse) {
            return DEFAULT_INSTANCE.createBuilder(listClientsResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListClientsResponse, Builder> implements ListClientsResponseOrBuilder {
            private Builder() {
                super(ListClientsResponse.DEFAULT_INSTANCE);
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
                    return new ListClientsResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"clients_", ClientEntityPairOuterClass.ClientEntityPair.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListClientsResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListClientsResponse.class) {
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
            ListClientsResponse listClientsResponse = new ListClientsResponse();
            DEFAULT_INSTANCE = listClientsResponse;
            GeneratedMessageLite.registerDefaultInstance(ListClientsResponse.class, listClientsResponse);
        }

        public static Parser<ListClientsResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends ClientEntityPairOuterClass.ClientEntityPairOrBuilder> getClientsOrBuilderList() {
            return this.clients_;
        }

        public final List<ClientEntityPairOuterClass.ClientEntityPair> getClientsList() {
            return this.clients_;
        }

        public static ListClientsResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListClientsResponseOuterClass$1, reason: invalid class name */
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
