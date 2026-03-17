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
import rico.com.br.library.model.ListCustodyTypeTradeResponseOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class ListCustodyStockResponseOuterClass {

    public interface ListCustodyStockResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private ListCustodyStockResponseOuterClass() {
    }

    public static final class ListCustodyStockResponse extends GeneratedMessageLite<ListCustodyStockResponse, Builder> implements ListCustodyStockResponseOrBuilder {
        private static final ListCustodyStockResponse DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<ListCustodyStockResponse> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private String key_ = "";
        private Internal.ProtobufList<ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse> value_ = emptyProtobufList();

        private ListCustodyStockResponse() {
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

        public final int getValueCount() {
            return this.value_.size();
        }

        public final ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse getValue(int i) {
            return this.value_.get(i);
        }

        public final ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponseOrBuilder getValueOrBuilder(int i) {
            return this.value_.get(i);
        }

        private void ensureValueIsMutable() {
            Internal.ProtobufList<ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse> protobufList = this.value_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.value_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(int i, ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse listCustodyTypeTradeResponse) {
            ensureValueIsMutable();
            this.value_.set(i, listCustodyTypeTradeResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse listCustodyTypeTradeResponse) {
            ensureValueIsMutable();
            this.value_.add(listCustodyTypeTradeResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(int i, ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse listCustodyTypeTradeResponse) {
            ensureValueIsMutable();
            this.value_.add(i, listCustodyTypeTradeResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllValue(Iterable<? extends ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse> iterable) {
            ensureValueIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.value_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeValue(int i) {
            ensureValueIsMutable();
            this.value_.remove(i);
        }

        public static ListCustodyStockResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListCustodyStockResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListCustodyStockResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListCustodyStockResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListCustodyStockResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListCustodyStockResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListCustodyStockResponse parseFrom(InputStream inputStream) throws IOException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyStockResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyStockResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListCustodyStockResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyStockResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyStockResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyStockResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListCustodyStockResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListCustodyStockResponse listCustodyStockResponse) {
            return DEFAULT_INSTANCE.createBuilder(listCustodyStockResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListCustodyStockResponse, Builder> implements ListCustodyStockResponseOrBuilder {
            private Builder() {
                super(ListCustodyStockResponse.DEFAULT_INSTANCE);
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
                    return new ListCustodyStockResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"key_", "value_", ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListCustodyStockResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListCustodyStockResponse.class) {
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
            ListCustodyStockResponse listCustodyStockResponse = new ListCustodyStockResponse();
            DEFAULT_INSTANCE = listCustodyStockResponse;
            GeneratedMessageLite.registerDefaultInstance(ListCustodyStockResponse.class, listCustodyStockResponse);
        }

        public static Parser<ListCustodyStockResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponseOrBuilder> getValueOrBuilderList() {
            return this.value_;
        }

        public final List<ListCustodyTypeTradeResponseOuterClass.ListCustodyTypeTradeResponse> getValueList() {
            return this.value_;
        }

        public final String getKey() {
            return this.key_;
        }

        public static ListCustodyStockResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListCustodyStockResponseOuterClass$1, reason: invalid class name */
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
