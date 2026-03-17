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
import rico.com.br.library.model.OrderEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class OrderPublicationOuterClass {

    public interface OrderPublicationOrBuilder extends MessageLiteOrBuilder {
    }

    private OrderPublicationOuterClass() {
    }

    public static final class OrderPublication extends GeneratedMessageLite<OrderPublication, Builder> implements OrderPublicationOrBuilder {
        private static final OrderPublication DEFAULT_INSTANCE;
        public static final int ORDER_FIELD_NUMBER = 1;
        private static volatile Parser<OrderPublication> PARSER;
        private OrderEntityOuterClass.OrderEntity order_;

        private OrderPublication() {
        }

        public final OrderEntityOuterClass.OrderEntity getOrder() {
            OrderEntityOuterClass.OrderEntity orderEntity = this.order_;
            return orderEntity == null ? OrderEntityOuterClass.OrderEntity.getDefaultInstance() : orderEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrder(OrderEntityOuterClass.OrderEntity orderEntity) {
            this.order_ = orderEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOrder(OrderEntityOuterClass.OrderEntity orderEntity) {
            OrderEntityOuterClass.OrderEntity orderEntity2 = this.order_;
            if (orderEntity2 == null || orderEntity2 == OrderEntityOuterClass.OrderEntity.getDefaultInstance()) {
                this.order_ = orderEntity;
            } else {
                this.order_ = OrderEntityOuterClass.OrderEntity.newBuilder(this.order_).mergeFrom(orderEntity).buildPartial();
            }
        }

        public static OrderPublication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static OrderPublication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OrderPublication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OrderPublication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OrderPublication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OrderPublication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OrderPublication parseFrom(InputStream inputStream) throws IOException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OrderPublication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OrderPublication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OrderPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OrderPublication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OrderPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OrderPublication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OrderPublication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OrderPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(OrderPublication orderPublication) {
            return DEFAULT_INSTANCE.createBuilder(orderPublication);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<OrderPublication, Builder> implements OrderPublicationOrBuilder {
            private Builder() {
                super(OrderPublication.DEFAULT_INSTANCE);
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
                    return new OrderPublication();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"order_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OrderPublication> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OrderPublication.class) {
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
            OrderPublication orderPublication = new OrderPublication();
            DEFAULT_INSTANCE = orderPublication;
            GeneratedMessageLite.registerDefaultInstance(OrderPublication.class, orderPublication);
        }

        public static Parser<OrderPublication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasOrder() {
            return this.order_ != null;
        }

        public static OrderPublication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrder() {
            this.order_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.OrderPublicationOuterClass$1, reason: invalid class name */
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
