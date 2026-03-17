package rico.com.br.library.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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
public final class OfferBookEntityOuterClass {

    public interface OfferBookEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private OfferBookEntityOuterClass() {
    }

    public static final class OfferBookEntity extends GeneratedMessageLite<OfferBookEntity, Builder> implements OfferBookEntityOrBuilder {
        public static final int BROKERCODEREAL_FIELD_NUMBER = 1;
        private static final OfferBookEntity DEFAULT_INSTANCE;
        public static final int ORDERIDREAL_FIELD_NUMBER = 8;
        private static volatile Parser<OfferBookEntity> PARSER = null;
        public static final int POSITIONREAL_FIELD_NUMBER = 7;
        public static final int PRICEREAL_FIELD_NUMBER = 4;
        public static final int QUANTITYREAL_FIELD_NUMBER = 3;
        public static final int TYPEREAL_FIELD_NUMBER = 2;
        public static final int UPDATEACTIONREAL_FIELD_NUMBER = 6;
        public static final int UPDATEDREAL_FIELD_NUMBER = 5;
        private Object brokerCode_;
        private Object orderId_;
        private Object position_;
        private Object price_;
        private Object quantity_;
        private Object type_;
        private Object updateAction_;
        private Object updated_;
        private int brokerCodeCase_ = 0;
        private int typeCase_ = 0;
        private int quantityCase_ = 0;
        private int priceCase_ = 0;
        private int updatedCase_ = 0;
        private int updateActionCase_ = 0;
        private int positionCase_ = 0;
        private int orderIdCase_ = 0;

        private OfferBookEntity() {
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum BrokerCodeCase {
            BROKERCODEREAL(1),
            BROKERCODE_NOT_SET(0);

            private final int value;

            BrokerCodeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static BrokerCodeCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static BrokerCodeCase forNumber(int i) {
                if (i == 0) {
                    return BROKERCODE_NOT_SET;
                }
                if (i != 1) {
                    return null;
                }
                return BROKERCODEREAL;
            }
        }

        public final BrokerCodeCase getBrokerCodeCase() {
            return BrokerCodeCase.forNumber(this.brokerCodeCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum TypeCase {
            TYPEREAL(2),
            TYPE_NOT_SET(0);

            private final int value;

            TypeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TypeCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TypeCase forNumber(int i) {
                if (i == 0) {
                    return TYPE_NOT_SET;
                }
                if (i != 2) {
                    return null;
                }
                return TYPEREAL;
            }
        }

        public final TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum QuantityCase {
            QUANTITYREAL(3),
            QUANTITY_NOT_SET(0);

            private final int value;

            QuantityCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static QuantityCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static QuantityCase forNumber(int i) {
                if (i == 0) {
                    return QUANTITY_NOT_SET;
                }
                if (i != 3) {
                    return null;
                }
                return QUANTITYREAL;
            }
        }

        public final QuantityCase getQuantityCase() {
            return QuantityCase.forNumber(this.quantityCase_);
        }

        public enum PriceCase {
            PRICEREAL(4),
            PRICE_NOT_SET(0);

            private final int value;

            PriceCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static PriceCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static PriceCase forNumber(int i) {
                if (i == 0) {
                    return PRICE_NOT_SET;
                }
                if (i != 4) {
                    return null;
                }
                return PRICEREAL;
            }
        }

        public final PriceCase getPriceCase() {
            return PriceCase.forNumber(this.priceCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum UpdatedCase {
            UPDATEDREAL(5),
            UPDATED_NOT_SET(0);

            private final int value;

            UpdatedCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static UpdatedCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static UpdatedCase forNumber(int i) {
                if (i == 0) {
                    return UPDATED_NOT_SET;
                }
                if (i != 5) {
                    return null;
                }
                return UPDATEDREAL;
            }
        }

        public final UpdatedCase getUpdatedCase() {
            return UpdatedCase.forNumber(this.updatedCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum UpdateActionCase {
            UPDATEACTIONREAL(6),
            UPDATEACTION_NOT_SET(0);

            private final int value;

            UpdateActionCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static UpdateActionCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static UpdateActionCase forNumber(int i) {
                if (i == 0) {
                    return UPDATEACTION_NOT_SET;
                }
                if (i != 6) {
                    return null;
                }
                return UPDATEACTIONREAL;
            }
        }

        public final UpdateActionCase getUpdateActionCase() {
            return UpdateActionCase.forNumber(this.updateActionCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum PositionCase {
            POSITIONREAL(7),
            POSITION_NOT_SET(0);

            private final int value;

            PositionCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static PositionCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static PositionCase forNumber(int i) {
                if (i == 0) {
                    return POSITION_NOT_SET;
                }
                if (i != 7) {
                    return null;
                }
                return POSITIONREAL;
            }
        }

        public final PositionCase getPositionCase() {
            return PositionCase.forNumber(this.positionCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum OrderIdCase {
            ORDERIDREAL(8),
            ORDERID_NOT_SET(0);

            private final int value;

            OrderIdCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static OrderIdCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static OrderIdCase forNumber(int i) {
                if (i == 0) {
                    return ORDERID_NOT_SET;
                }
                if (i != 8) {
                    return null;
                }
                return ORDERIDREAL;
            }
        }

        public final OrderIdCase getOrderIdCase() {
            return OrderIdCase.forNumber(this.orderIdCase_);
        }

        public final String getBrokerCodeReal() {
            return this.brokerCodeCase_ == 1 ? (String) this.brokerCode_ : "";
        }

        public final ByteString getBrokerCodeRealBytes() {
            return ByteString.copyFromUtf8(this.brokerCodeCase_ == 1 ? (String) this.brokerCode_ : "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBrokerCodeReal(String str) {
            this.brokerCodeCase_ = 1;
            this.brokerCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBrokerCodeRealBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.brokerCode_ = byteString.toStringUtf8();
            this.brokerCodeCase_ = 1;
        }

        public final int getTypeReal() {
            if (this.typeCase_ == 2) {
                return ((Integer) this.type_).intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeReal(int i) {
            this.typeCase_ = 2;
            this.type_ = Integer.valueOf(i);
        }

        public final double getQuantityReal() {
            return this.quantityCase_ == 3 ? ((Double) this.quantity_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuantityReal(double d) {
            this.quantityCase_ = 3;
            this.quantity_ = Double.valueOf(d);
        }

        public final double getPriceReal() {
            return this.priceCase_ == 4 ? ((Double) this.price_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPriceReal(double d) {
            this.priceCase_ = 4;
            this.price_ = Double.valueOf(d);
        }

        public final boolean getUpdatedReal() {
            if (this.updatedCase_ == 5) {
                return ((Boolean) this.updated_).booleanValue();
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpdatedReal(boolean z) {
            this.updatedCase_ = 5;
            this.updated_ = Boolean.valueOf(z);
        }

        public final int getUpdateActionReal() {
            if (this.updateActionCase_ == 6) {
                return ((Integer) this.updateAction_).intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpdateActionReal(int i) {
            this.updateActionCase_ = 6;
            this.updateAction_ = Integer.valueOf(i);
        }

        public final int getPositionReal() {
            if (this.positionCase_ == 7) {
                return ((Integer) this.position_).intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositionReal(int i) {
            this.positionCase_ = 7;
            this.position_ = Integer.valueOf(i);
        }

        public final String getOrderIdReal() {
            return this.orderIdCase_ == 8 ? (String) this.orderId_ : "";
        }

        public final ByteString getOrderIdRealBytes() {
            return ByteString.copyFromUtf8(this.orderIdCase_ == 8 ? (String) this.orderId_ : "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderIdReal(String str) {
            this.orderIdCase_ = 8;
            this.orderId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderIdRealBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.orderId_ = byteString.toStringUtf8();
            this.orderIdCase_ = 8;
        }

        public static OfferBookEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static OfferBookEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OfferBookEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OfferBookEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OfferBookEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OfferBookEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OfferBookEntity parseFrom(InputStream inputStream) throws IOException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OfferBookEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OfferBookEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OfferBookEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OfferBookEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OfferBookEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(OfferBookEntity offerBookEntity) {
            return DEFAULT_INSTANCE.createBuilder(offerBookEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<OfferBookEntity, Builder> implements OfferBookEntityOrBuilder {
            private Builder() {
                super(OfferBookEntity.DEFAULT_INSTANCE);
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
                    return new OfferBookEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\b\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȼ\u0000\u00029\u0001\u00033\u0002\u00043\u0003\u0005:\u0004\u00069\u0005\u00079\u0006\bȻ\u0007", new Object[]{"brokerCode_", "brokerCodeCase_", "type_", "typeCase_", "quantity_", "quantityCase_", "price_", "priceCase_", "updated_", "updatedCase_", "updateAction_", "updateActionCase_", "position_", "positionCase_", "orderId_", "orderIdCase_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OfferBookEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OfferBookEntity.class) {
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
            OfferBookEntity offerBookEntity = new OfferBookEntity();
            DEFAULT_INSTANCE = offerBookEntity;
            GeneratedMessageLite.registerDefaultInstance(OfferBookEntity.class, offerBookEntity);
        }

        public static Parser<OfferBookEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasUpdatedReal() {
            return this.updatedCase_ == 5;
        }

        public final boolean hasUpdateActionReal() {
            return this.updateActionCase_ == 6;
        }

        public final boolean hasTypeReal() {
            return this.typeCase_ == 2;
        }

        public final boolean hasQuantityReal() {
            return this.quantityCase_ == 3;
        }

        public final boolean hasPriceReal() {
            return this.priceCase_ == 4;
        }

        public final boolean hasPositionReal() {
            return this.positionCase_ == 7;
        }

        public final boolean hasOrderIdReal() {
            return this.orderIdCase_ == 8;
        }

        public final boolean hasBrokerCodeReal() {
            return this.brokerCodeCase_ == 1;
        }

        public static OfferBookEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdatedReal() {
            if (this.updatedCase_ == 5) {
                this.updatedCase_ = 0;
                this.updated_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdated() {
            this.updatedCase_ = 0;
            this.updated_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdateActionReal() {
            if (this.updateActionCase_ == 6) {
                this.updateActionCase_ = 0;
                this.updateAction_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdateAction() {
            this.updateActionCase_ = 0;
            this.updateAction_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTypeReal() {
            if (this.typeCase_ == 2) {
                this.typeCase_ = 0;
                this.type_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.typeCase_ = 0;
            this.type_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuantityReal() {
            if (this.quantityCase_ == 3) {
                this.quantityCase_ = 0;
                this.quantity_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuantity() {
            this.quantityCase_ = 0;
            this.quantity_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPriceReal() {
            if (this.priceCase_ == 4) {
                this.priceCase_ = 0;
                this.price_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPrice() {
            this.priceCase_ = 0;
            this.price_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositionReal() {
            if (this.positionCase_ == 7) {
                this.positionCase_ = 0;
                this.position_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPosition() {
            this.positionCase_ = 0;
            this.position_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderIdReal() {
            if (this.orderIdCase_ == 8) {
                this.orderIdCase_ = 0;
                this.orderId_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderId() {
            this.orderIdCase_ = 0;
            this.orderId_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBrokerCodeReal() {
            if (this.brokerCodeCase_ == 1) {
                this.brokerCodeCase_ = 0;
                this.brokerCode_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBrokerCode() {
            this.brokerCodeCase_ = 0;
            this.brokerCode_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.OfferBookEntityOuterClass$1, reason: invalid class name */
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
