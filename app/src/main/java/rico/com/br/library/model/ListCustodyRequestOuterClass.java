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
public final class ListCustodyRequestOuterClass {

    public interface ListCustodyRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private ListCustodyRequestOuterClass() {
    }

    public static final class ListCustodyRequest extends GeneratedMessageLite<ListCustodyRequest, Builder> implements ListCustodyRequestOrBuilder {
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        private static final ListCustodyRequest DEFAULT_INSTANCE;
        private static volatile Parser<ListCustodyRequest> PARSER = null;
        public static final int STOCK_FIELD_NUMBER = 2;
        private long clientCode_;
        private String stock_ = "";

        private ListCustodyRequest() {
        }

        public final ByteString getStockBytes() {
            return ByteString.copyFromUtf8(this.stock_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStock(String str) {
            this.stock_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStock() {
            this.stock_ = getDefaultInstance().getStock();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStockBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.stock_ = byteString.toStringUtf8();
        }

        public static ListCustodyRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListCustodyRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListCustodyRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListCustodyRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListCustodyRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListCustodyRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListCustodyRequest parseFrom(InputStream inputStream) throws IOException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListCustodyRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListCustodyRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListCustodyRequest listCustodyRequest) {
            return DEFAULT_INSTANCE.createBuilder(listCustodyRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListCustodyRequest, Builder> implements ListCustodyRequestOrBuilder {
            private Builder() {
                super(ListCustodyRequest.DEFAULT_INSTANCE);
            }

            public final Builder ColorUtilsCompanion(long j) {
                copyOnWrite();
                ((ListCustodyRequest) this.instance).setClientCode(j);
                return this;
            }

            public final Builder ColorUtilsCompanion(String str) {
                copyOnWrite();
                ((ListCustodyRequest) this.instance).setStock(str);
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
                    return new ListCustodyRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002Ȉ", new Object[]{"clientCode_", "stock_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListCustodyRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListCustodyRequest.class) {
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
            ListCustodyRequest listCustodyRequest = new ListCustodyRequest();
            DEFAULT_INSTANCE = listCustodyRequest;
            GeneratedMessageLite.registerDefaultInstance(ListCustodyRequest.class, listCustodyRequest);
        }

        public static Parser<ListCustodyRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final String getStock() {
            return this.stock_;
        }

        public final long getClientCode() {
            return this.clientCode_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(long j) {
            this.clientCode_ = j;
        }

        public static ListCustodyRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0L;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListCustodyRequestOuterClass$1, reason: invalid class name */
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
