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

/* JADX INFO: loaded from: classes11.dex */
public final class ChangeOrderRequestOuterClass {

    public interface ChangeOrderRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private ChangeOrderRequestOuterClass() {
    }

    public static final class ChangeOrderRequest extends GeneratedMessageLite<ChangeOrderRequest, Builder> implements ChangeOrderRequestOrBuilder {
        public static final int ADVISORFORCLIENT_FIELD_NUMBER = 22;
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        public static final int CLORDERID_FIELD_NUMBER = 8;
        public static final int COMMENT_FIELD_NUMBER = 9;
        public static final int COMPONENTID_FIELD_NUMBER = 21;
        public static final int CONFIRMATIONTIMEOUT_FIELD_NUMBER = 20;
        private static final ChangeOrderRequest DEFAULT_INSTANCE;
        public static final int ENTRYLIMITPRICE_FIELD_NUMBER = 6;
        public static final int ENTRYTRIGGERPRICE_FIELD_NUMBER = 11;
        public static final int ICEBERGQUANTITY_FIELD_NUMBER = 7;
        public static final int OBJECTIVELIMITPRICE_FIELD_NUMBER = 14;
        public static final int OBJECTIVETRIGGERPRICE_FIELD_NUMBER = 15;
        public static final int ORDERTICKET_FIELD_NUMBER = 18;
        private static volatile Parser<ChangeOrderRequest> PARSER = null;
        public static final int QUANTITY_FIELD_NUMBER = 5;
        public static final int REDUCTIONLIMITPRICE_FIELD_NUMBER = 12;
        public static final int REDUCTIONQUANTITY_FIELD_NUMBER = 19;
        public static final int REDUCTIONTRIGGERPRICE_FIELD_NUMBER = 13;
        public static final int SENDERMODULE_FIELD_NUMBER = 10;
        public static final int SIDE_FIELD_NUMBER = 3;
        public static final int STOCK_FIELD_NUMBER = 4;
        public static final int STOPLIMITPRICE_FIELD_NUMBER = 16;
        public static final int STOPTRIGGERPRICE_FIELD_NUMBER = 17;
        public static final int VERIFYINGDIGIT_FIELD_NUMBER = 2;
        private boolean advisorForClient_;
        private long clientCode_;
        private long confirmationTimeout_;
        private double entryLimitPrice_;
        private double entryTriggerPrice_;
        private double icebergQuantity_;
        private double objectiveLimitPrice_;
        private double objectiveTriggerPrice_;
        private int orderTicket_;
        private double quantity_;
        private double reductionLimitPrice_;
        private double reductionQuantity_;
        private double reductionTriggerPrice_;
        private int side_;
        private double stopLimitPrice_;
        private double stopTriggerPrice_;
        private long verifyingDigit_;
        private String stock_ = "";
        private String clOrderID_ = "";
        private String comment_ = "";
        private String senderModule_ = "";
        private String componentId_ = "";

        private ChangeOrderRequest() {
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

        public final ByteString getClOrderIDBytes() {
            return ByteString.copyFromUtf8(this.clOrderID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClOrderID(String str) {
            this.clOrderID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClOrderID() {
            this.clOrderID_ = getDefaultInstance().getClOrderID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClOrderIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.clOrderID_ = byteString.toStringUtf8();
        }

        public final ByteString getCommentBytes() {
            return ByteString.copyFromUtf8(this.comment_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComment(String str) {
            this.comment_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearComment() {
            this.comment_ = getDefaultInstance().getComment();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCommentBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.comment_ = byteString.toStringUtf8();
        }

        public final ByteString getSenderModuleBytes() {
            return ByteString.copyFromUtf8(this.senderModule_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSenderModule(String str) {
            this.senderModule_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSenderModule() {
            this.senderModule_ = getDefaultInstance().getSenderModule();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSenderModuleBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.senderModule_ = byteString.toStringUtf8();
        }

        public final ByteString getComponentIdBytes() {
            return ByteString.copyFromUtf8(this.componentId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComponentId(String str) {
            this.componentId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearComponentId() {
            this.componentId_ = getDefaultInstance().getComponentId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setComponentIdBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.componentId_ = byteString.toStringUtf8();
        }

        public static ChangeOrderRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ChangeOrderRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ChangeOrderRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ChangeOrderRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ChangeOrderRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ChangeOrderRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ChangeOrderRequest parseFrom(InputStream inputStream) throws IOException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ChangeOrderRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ChangeOrderRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ChangeOrderRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ChangeOrderRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ChangeOrderRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ChangeOrderRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ChangeOrderRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ChangeOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ChangeOrderRequest changeOrderRequest) {
            return DEFAULT_INSTANCE.createBuilder(changeOrderRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ChangeOrderRequest, Builder> implements ChangeOrderRequestOrBuilder {
            private Builder() {
                super(ChangeOrderRequest.DEFAULT_INSTANCE);
            }

            public final Builder ColorUtils(long j) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setClientCode(j);
                return this;
            }

            public final Builder IsEnabledMessage(int i) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setSide(i);
                return this;
            }

            public final Builder IsEnabledMessage(String str) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setStock(str);
                return this;
            }

            public final Builder ColorUtilsCompanion(double d) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setQuantity(d);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(double d) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setEntryLimitPrice(d);
                return this;
            }

            public final Builder ColorUtils(double d) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setIcebergQuantity(d);
                return this;
            }

            public final Builder ColorUtils(String str) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setClOrderID(str);
                return this;
            }

            public final Builder ColorUtilsCompanion(int i) {
                copyOnWrite();
                ((ChangeOrderRequest) this.instance).setOrderTicket(i);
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
                    return new ChangeOrderRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0016\u0000\u0000\u0001\u0016\u0016\u0000\u0000\u0000\u0001\u0002\u0002\u0002\u0003\u0006\u0004Ȉ\u0005\u0000\u0006\u0000\u0007\u0000\bȈ\tȈ\nȈ\u000b\u0000\f\u0000\r\u0000\u000e\u0000\u000f\u0000\u0010\u0000\u0011\u0000\u0012\u0006\u0013\u0000\u0014\u0002\u0015Ȉ\u0016\u0007", new Object[]{"clientCode_", "verifyingDigit_", "side_", "stock_", "quantity_", "entryLimitPrice_", "icebergQuantity_", "clOrderID_", "comment_", "senderModule_", "entryTriggerPrice_", "reductionLimitPrice_", "reductionTriggerPrice_", "objectiveLimitPrice_", "objectiveTriggerPrice_", "stopLimitPrice_", "stopTriggerPrice_", "orderTicket_", "reductionQuantity_", "confirmationTimeout_", "componentId_", "advisorForClient_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ChangeOrderRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ChangeOrderRequest.class) {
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
            ChangeOrderRequest changeOrderRequest = new ChangeOrderRequest();
            DEFAULT_INSTANCE = changeOrderRequest;
            GeneratedMessageLite.registerDefaultInstance(ChangeOrderRequest.class, changeOrderRequest);
        }

        public static Parser<ChangeOrderRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final long getVerifyingDigit() {
            return this.verifyingDigit_;
        }

        public final double getStopTriggerPrice() {
            return this.stopTriggerPrice_;
        }

        public final double getStopLimitPrice() {
            return this.stopLimitPrice_;
        }

        public final String getStock() {
            return this.stock_;
        }

        public final int getSide() {
            return this.side_;
        }

        public final String getSenderModule() {
            return this.senderModule_;
        }

        public final double getReductionTriggerPrice() {
            return this.reductionTriggerPrice_;
        }

        public final double getReductionQuantity() {
            return this.reductionQuantity_;
        }

        public final double getReductionLimitPrice() {
            return this.reductionLimitPrice_;
        }

        public final double getQuantity() {
            return this.quantity_;
        }

        public final int getOrderTicket() {
            return this.orderTicket_;
        }

        public final double getObjectiveTriggerPrice() {
            return this.objectiveTriggerPrice_;
        }

        public final double getObjectiveLimitPrice() {
            return this.objectiveLimitPrice_;
        }

        public final double getIcebergQuantity() {
            return this.icebergQuantity_;
        }

        public final double getEntryTriggerPrice() {
            return this.entryTriggerPrice_;
        }

        public final double getEntryLimitPrice() {
            return this.entryLimitPrice_;
        }

        public final long getConfirmationTimeout() {
            return this.confirmationTimeout_;
        }

        public final String getComponentId() {
            return this.componentId_;
        }

        public final String getComment() {
            return this.comment_;
        }

        public final long getClientCode() {
            return this.clientCode_;
        }

        public final String getClOrderID() {
            return this.clOrderID_;
        }

        public final boolean getAdvisorForClient() {
            return this.advisorForClient_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVerifyingDigit(long j) {
            this.verifyingDigit_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStopTriggerPrice(double d) {
            this.stopTriggerPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStopLimitPrice(double d) {
            this.stopLimitPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSide(int i) {
            this.side_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReductionTriggerPrice(double d) {
            this.reductionTriggerPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReductionQuantity(double d) {
            this.reductionQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReductionLimitPrice(double d) {
            this.reductionLimitPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuantity(double d) {
            this.quantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderTicket(int i) {
            this.orderTicket_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setObjectiveTriggerPrice(double d) {
            this.objectiveTriggerPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setObjectiveLimitPrice(double d) {
            this.objectiveLimitPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIcebergQuantity(double d) {
            this.icebergQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryTriggerPrice(double d) {
            this.entryTriggerPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryLimitPrice(double d) {
            this.entryLimitPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConfirmationTimeout(long j) {
            this.confirmationTimeout_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(long j) {
            this.clientCode_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdvisorForClient(boolean z) {
            this.advisorForClient_ = z;
        }

        public static ChangeOrderRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVerifyingDigit() {
            this.verifyingDigit_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStopTriggerPrice() {
            this.stopTriggerPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStopLimitPrice() {
            this.stopLimitPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSide() {
            this.side_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReductionTriggerPrice() {
            this.reductionTriggerPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReductionQuantity() {
            this.reductionQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReductionLimitPrice() {
            this.reductionLimitPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuantity() {
            this.quantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderTicket() {
            this.orderTicket_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearObjectiveTriggerPrice() {
            this.objectiveTriggerPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearObjectiveLimitPrice() {
            this.objectiveLimitPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIcebergQuantity() {
            this.icebergQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntryTriggerPrice() {
            this.entryTriggerPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntryLimitPrice() {
            this.entryLimitPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConfirmationTimeout() {
            this.confirmationTimeout_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdvisorForClient() {
            this.advisorForClient_ = false;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ChangeOrderRequestOuterClass$1, reason: invalid class name */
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
