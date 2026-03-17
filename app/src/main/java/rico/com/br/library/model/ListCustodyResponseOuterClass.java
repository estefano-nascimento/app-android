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
import java.util.Collections;
import java.util.List;
import rico.com.br.library.model.ListCustodyStockResponseOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class ListCustodyResponseOuterClass {

    public interface ListCustodyResponseOrBuilder extends MessageLiteOrBuilder {
        List<ListCustodyStockResponseOuterClass.ListCustodyStockResponse> getValueList();
    }

    private ListCustodyResponseOuterClass() {
    }

    public static final class ListCustodyResponse extends GeneratedMessageLite<ListCustodyResponse, Builder> implements ListCustodyResponseOrBuilder {
        private static final ListCustodyResponse DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<ListCustodyResponse> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int key_;
        private Internal.ProtobufList<ListCustodyStockResponseOuterClass.ListCustodyStockResponse> value_ = emptyProtobufList();

        private ListCustodyResponse() {
        }

        public final int getValueCount() {
            return this.value_.size();
        }

        public final ListCustodyStockResponseOuterClass.ListCustodyStockResponse getValue(int i) {
            return this.value_.get(i);
        }

        public final ListCustodyStockResponseOuterClass.ListCustodyStockResponseOrBuilder getValueOrBuilder(int i) {
            return this.value_.get(i);
        }

        private void ensureValueIsMutable() {
            Internal.ProtobufList<ListCustodyStockResponseOuterClass.ListCustodyStockResponse> protobufList = this.value_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.value_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(int i, ListCustodyStockResponseOuterClass.ListCustodyStockResponse listCustodyStockResponse) {
            ensureValueIsMutable();
            this.value_.set(i, listCustodyStockResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(ListCustodyStockResponseOuterClass.ListCustodyStockResponse listCustodyStockResponse) {
            ensureValueIsMutable();
            this.value_.add(listCustodyStockResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addValue(int i, ListCustodyStockResponseOuterClass.ListCustodyStockResponse listCustodyStockResponse) {
            ensureValueIsMutable();
            this.value_.add(i, listCustodyStockResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllValue(Iterable<? extends ListCustodyStockResponseOuterClass.ListCustodyStockResponse> iterable) {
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

        public static ListCustodyResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListCustodyResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListCustodyResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListCustodyResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListCustodyResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListCustodyResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListCustodyResponse parseFrom(InputStream inputStream) throws IOException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListCustodyResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListCustodyResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListCustodyResponse listCustodyResponse) {
            return DEFAULT_INSTANCE.createBuilder(listCustodyResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListCustodyResponse, Builder> implements ListCustodyResponseOrBuilder {
            private Builder() {
                super(ListCustodyResponse.DEFAULT_INSTANCE);
            }

            @Override // rico.com.br.library.model.ListCustodyResponseOuterClass.ListCustodyResponseOrBuilder
            public final List<ListCustodyStockResponseOuterClass.ListCustodyStockResponse> getValueList() {
                return Collections.unmodifiableList(((ListCustodyResponse) this.instance).getValueList());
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
                    return new ListCustodyResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002\u001b", new Object[]{"key_", "value_", ListCustodyStockResponseOuterClass.ListCustodyStockResponse.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListCustodyResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListCustodyResponse.class) {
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
            ListCustodyResponse listCustodyResponse = new ListCustodyResponse();
            DEFAULT_INSTANCE = listCustodyResponse;
            GeneratedMessageLite.registerDefaultInstance(ListCustodyResponse.class, listCustodyResponse);
        }

        public static Parser<ListCustodyResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends ListCustodyStockResponseOuterClass.ListCustodyStockResponseOrBuilder> getValueOrBuilderList() {
            return this.value_;
        }

        @Override // rico.com.br.library.model.ListCustodyResponseOuterClass.ListCustodyResponseOrBuilder
        public final List<ListCustodyStockResponseOuterClass.ListCustodyStockResponse> getValueList() {
            return this.value_;
        }

        public final int getKey() {
            return this.key_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKey(int i) {
            this.key_ = i;
        }

        public static ListCustodyResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKey() {
            this.key_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListCustodyResponseOuterClass$1, reason: invalid class name */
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
