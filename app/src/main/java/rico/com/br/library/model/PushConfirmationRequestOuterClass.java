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

/* JADX INFO: loaded from: classes11.dex */
public final class PushConfirmationRequestOuterClass {

    public interface PushConfirmationRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private PushConfirmationRequestOuterClass() {
    }

    public static final class PushConfirmationRequest extends GeneratedMessageLite<PushConfirmationRequest, Builder> implements PushConfirmationRequestOrBuilder {
        private static final PushConfirmationRequest DEFAULT_INSTANCE;
        public static final int ORDERDATA_FIELD_NUMBER = 2;
        private static volatile Parser<PushConfirmationRequest> PARSER = null;
        public static final int RESPONSE_FIELD_NUMBER = 1;
        private OrderEntityOuterClass.OrderEntity orderData_;
        private boolean response_;

        private PushConfirmationRequest() {
        }

        public final OrderEntityOuterClass.OrderEntity getOrderData() {
            OrderEntityOuterClass.OrderEntity orderEntity = this.orderData_;
            return orderEntity == null ? OrderEntityOuterClass.OrderEntity.getDefaultInstance() : orderEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderData(OrderEntityOuterClass.OrderEntity orderEntity) {
            this.orderData_ = orderEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOrderData(OrderEntityOuterClass.OrderEntity orderEntity) {
            OrderEntityOuterClass.OrderEntity orderEntity2 = this.orderData_;
            if (orderEntity2 == null || orderEntity2 == OrderEntityOuterClass.OrderEntity.getDefaultInstance()) {
                this.orderData_ = orderEntity;
            } else {
                this.orderData_ = OrderEntityOuterClass.OrderEntity.newBuilder(this.orderData_).mergeFrom(orderEntity).buildPartial();
            }
        }

        public static PushConfirmationRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PushConfirmationRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PushConfirmationRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PushConfirmationRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PushConfirmationRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PushConfirmationRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PushConfirmationRequest parseFrom(InputStream inputStream) throws IOException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PushConfirmationRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PushConfirmationRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PushConfirmationRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PushConfirmationRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PushConfirmationRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PushConfirmationRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PushConfirmationRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PushConfirmationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PushConfirmationRequest pushConfirmationRequest) {
            return DEFAULT_INSTANCE.createBuilder(pushConfirmationRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<PushConfirmationRequest, Builder> implements PushConfirmationRequestOrBuilder {
            private Builder() {
                super(PushConfirmationRequest.DEFAULT_INSTANCE);
            }

            public final Builder IsEnabledMessage(boolean z) {
                copyOnWrite();
                ((PushConfirmationRequest) this.instance).setResponse(z);
                return this;
            }

            public final Builder ColorUtilsCompanion(OrderEntityOuterClass.OrderEntity orderEntity) {
                copyOnWrite();
                ((PushConfirmationRequest) this.instance).setOrderData(orderEntity);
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
                    return new PushConfirmationRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\t", new Object[]{"response_", "orderData_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PushConfirmationRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PushConfirmationRequest.class) {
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
            PushConfirmationRequest pushConfirmationRequest = new PushConfirmationRequest();
            DEFAULT_INSTANCE = pushConfirmationRequest;
            GeneratedMessageLite.registerDefaultInstance(PushConfirmationRequest.class, pushConfirmationRequest);
        }

        public static Parser<PushConfirmationRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasOrderData() {
            return this.orderData_ != null;
        }

        public final boolean getResponse() {
            return this.response_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(boolean z) {
            this.response_ = z;
        }

        public static PushConfirmationRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderData() {
            this.orderData_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.PushConfirmationRequestOuterClass$1, reason: invalid class name */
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
