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
import rico.com.br.library.model.OrderEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class ListOrdersResponseOuterClass {

    public interface ListOrdersResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private ListOrdersResponseOuterClass() {
    }

    public static final class ListOrdersResponse extends GeneratedMessageLite<ListOrdersResponse, Builder> implements ListOrdersResponseOrBuilder {
        private static final ListOrdersResponse DEFAULT_INSTANCE;
        public static final int ORDERENTITY_FIELD_NUMBER = 1;
        private static volatile Parser<ListOrdersResponse> PARSER;
        private Internal.ProtobufList<OrderEntityOuterClass.OrderEntity> orderEntity_ = emptyProtobufList();

        private ListOrdersResponse() {
        }

        public final int getOrderEntityCount() {
            return this.orderEntity_.size();
        }

        public final OrderEntityOuterClass.OrderEntity getOrderEntity(int i) {
            return this.orderEntity_.get(i);
        }

        public final OrderEntityOuterClass.OrderEntityOrBuilder getOrderEntityOrBuilder(int i) {
            return this.orderEntity_.get(i);
        }

        private void ensureOrderEntityIsMutable() {
            Internal.ProtobufList<OrderEntityOuterClass.OrderEntity> protobufList = this.orderEntity_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.orderEntity_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderEntity(int i, OrderEntityOuterClass.OrderEntity orderEntity) {
            ensureOrderEntityIsMutable();
            this.orderEntity_.set(i, orderEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOrderEntity(OrderEntityOuterClass.OrderEntity orderEntity) {
            ensureOrderEntityIsMutable();
            this.orderEntity_.add(orderEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOrderEntity(int i, OrderEntityOuterClass.OrderEntity orderEntity) {
            ensureOrderEntityIsMutable();
            this.orderEntity_.add(i, orderEntity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllOrderEntity(Iterable<? extends OrderEntityOuterClass.OrderEntity> iterable) {
            ensureOrderEntityIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.orderEntity_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderEntity() {
            this.orderEntity_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeOrderEntity(int i) {
            ensureOrderEntityIsMutable();
            this.orderEntity_.remove(i);
        }

        public static ListOrdersResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ListOrdersResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ListOrdersResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ListOrdersResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ListOrdersResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListOrdersResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ListOrdersResponse parseFrom(InputStream inputStream) throws IOException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListOrdersResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListOrdersResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListOrdersResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListOrdersResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListOrdersResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ListOrdersResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ListOrdersResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ListOrdersResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ListOrdersResponse listOrdersResponse) {
            return DEFAULT_INSTANCE.createBuilder(listOrdersResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ListOrdersResponse, Builder> implements ListOrdersResponseOrBuilder {
            private Builder() {
                super(ListOrdersResponse.DEFAULT_INSTANCE);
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
                    return new ListOrdersResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"orderEntity_", OrderEntityOuterClass.OrderEntity.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ListOrdersResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ListOrdersResponse.class) {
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
            ListOrdersResponse listOrdersResponse = new ListOrdersResponse();
            DEFAULT_INSTANCE = listOrdersResponse;
            GeneratedMessageLite.registerDefaultInstance(ListOrdersResponse.class, listOrdersResponse);
        }

        public static Parser<ListOrdersResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends OrderEntityOuterClass.OrderEntityOrBuilder> getOrderEntityOrBuilderList() {
            return this.orderEntity_;
        }

        public final List<OrderEntityOuterClass.OrderEntity> getOrderEntityList() {
            return this.orderEntity_;
        }

        public static ListOrdersResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ListOrdersResponseOuterClass$1, reason: invalid class name */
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
