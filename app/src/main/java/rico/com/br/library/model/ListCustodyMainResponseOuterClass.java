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
import rico.com.br.library.model.ListCustodyResponseOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class ListCustodyMainResponseOuterClass {

    public interface ListCustodyMainResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private ListCustodyMainResponseOuterClass() {
    }

    public static final class ListCustodyMainResponse extends GeneratedMessageLite<ListCustodyMainResponse, Builder> implements ListCustodyMainResponseOrBuilder {
        private static final ListCustodyMainResponse DEFAULT_INSTANCE;
        public static final int ITEMS_FIELD_NUMBER = 1;
        private static volatile Parser<ListCustodyMainResponse> PARSER;
        private Internal.ProtobufList<ListCustodyResponseOuterClass.ListCustodyResponse> items_ = emptyProtobufList();

        private ListCustodyMainResponse() {
        }

        public final int getItemsCount() {
            return this.items_.size();
        }

        public final ListCustodyResponseOuterClass.ListCustodyResponse getItems(int i) {
            return this.items_.get(i);
        }

        public final ListCustodyResponseOuterClass.ListCustodyResponseOrBuilder getItemsOrBuilder(int i) {
            return this.items_.get(i);
        }

        private void ensureItemsIsMutable() {
            Internal.ProtobufList<ListCustodyResponseOuterClass.ListCustodyResponse> protobufList = this.items_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setItems(int i, ListCustodyResponseOuterClass.ListCustodyResponse listCustodyResponse) {
            ensureItemsIsMutable();
            this.items_.set(i, listCustodyResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addItems(ListCustodyResponseOuterClass.ListCustodyResponse listCustodyResponse) {
            ensureItemsIsMutable();
            this.items_.add(listCustodyResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addItems(int i, ListCustodyResponseOuterClass.ListCustodyResponse listCustodyResponse) {
            ensureItemsIsMutable();
            this.items_.add(i, listCustodyResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllItems(Iterable<? extends ListCustodyResponseOuterClass.ListCustodyResponse> iterable) {
            ensureItemsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.items_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearItems() {
            this.items_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeItems(int i) {
            ensureItemsIsMutable();
            this.items_.remove(i);
        }

        public static ListCustodyMainResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListCustodyMainResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListCustodyMainResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListCustodyMainResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListCustodyMainResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListCustodyMainResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListCustodyMainResponse parseFrom(InputStream inputStream) throws IOException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyMainResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyMainResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListCustodyMainResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCustodyMainResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyMainResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListCustodyMainResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListCustodyMainResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListCustodyMainResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListCustodyMainResponse listCustodyMainResponse) {
            return DEFAULT_INSTANCE.createBuilder(listCustodyMainResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListCustodyMainResponse, Builder> implements ListCustodyMainResponseOrBuilder {
            private Builder() {
                super(ListCustodyMainResponse.DEFAULT_INSTANCE);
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
                    return new ListCustodyMainResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"items_", ListCustodyResponseOuterClass.ListCustodyResponse.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListCustodyMainResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListCustodyMainResponse.class) {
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
            ListCustodyMainResponse listCustodyMainResponse = new ListCustodyMainResponse();
            DEFAULT_INSTANCE = listCustodyMainResponse;
            GeneratedMessageLite.registerDefaultInstance(ListCustodyMainResponse.class, listCustodyMainResponse);
        }

        public static Parser<ListCustodyMainResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends ListCustodyResponseOuterClass.ListCustodyResponseOrBuilder> getItemsOrBuilderList() {
            return this.items_;
        }

        public final List<ListCustodyResponseOuterClass.ListCustodyResponse> getItemsList() {
            return this.items_;
        }

        public static ListCustodyMainResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListCustodyMainResponseOuterClass$1, reason: invalid class name */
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
