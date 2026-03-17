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
import rico.com.br.library.model.SecurityListEntityKeyPairOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class SecurityListResponseOuterClass {

    public interface SecurityListResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private SecurityListResponseOuterClass() {
    }

    public static final class SecurityListResponse extends GeneratedMessageLite<SecurityListResponse, Builder> implements SecurityListResponseOrBuilder {
        private static final SecurityListResponse DEFAULT_INSTANCE;
        private static volatile Parser<SecurityListResponse> PARSER = null;
        public static final int STOCKS_FIELD_NUMBER = 1;
        private Internal.ProtobufList<SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair> stocks_ = emptyProtobufList();

        private SecurityListResponse() {
        }

        public final int getStocksCount() {
            return this.stocks_.size();
        }

        public final SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair getStocks(int i) {
            return this.stocks_.get(i);
        }

        public final SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPairOrBuilder getStocksOrBuilder(int i) {
            return this.stocks_.get(i);
        }

        private void ensureStocksIsMutable() {
            Internal.ProtobufList<SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair> protobufList = this.stocks_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.stocks_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStocks(int i, SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair securityListEntityKeyPair) {
            ensureStocksIsMutable();
            this.stocks_.set(i, securityListEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStocks(SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair securityListEntityKeyPair) {
            ensureStocksIsMutable();
            this.stocks_.add(securityListEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStocks(int i, SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair securityListEntityKeyPair) {
            ensureStocksIsMutable();
            this.stocks_.add(i, securityListEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStocks(Iterable<? extends SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair> iterable) {
            ensureStocksIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.stocks_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStocks() {
            this.stocks_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeStocks(int i) {
            ensureStocksIsMutable();
            this.stocks_.remove(i);
        }

        public static SecurityListResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SecurityListResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SecurityListResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SecurityListResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SecurityListResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SecurityListResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SecurityListResponse parseFrom(InputStream inputStream) throws IOException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SecurityListResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SecurityListResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SecurityListResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SecurityListResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SecurityListResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SecurityListResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SecurityListResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SecurityListResponse securityListResponse) {
            return DEFAULT_INSTANCE.createBuilder(securityListResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SecurityListResponse, Builder> implements SecurityListResponseOrBuilder {
            private Builder() {
                super(SecurityListResponse.DEFAULT_INSTANCE);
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
                    return new SecurityListResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"stocks_", SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SecurityListResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SecurityListResponse.class) {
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
            SecurityListResponse securityListResponse = new SecurityListResponse();
            DEFAULT_INSTANCE = securityListResponse;
            GeneratedMessageLite.registerDefaultInstance(SecurityListResponse.class, securityListResponse);
        }

        public static Parser<SecurityListResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPairOrBuilder> getStocksOrBuilderList() {
            return this.stocks_;
        }

        public final List<SecurityListEntityKeyPairOuterClass.SecurityListEntityKeyPair> getStocksList() {
            return this.stocks_;
        }

        public static SecurityListResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.SecurityListResponseOuterClass$1, reason: invalid class name */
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
