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
public final class NewOrderRequestOuterClass {

    public interface NewOrderRequestOrBuilder extends MessageLiteOrBuilder {
    }

    private NewOrderRequestOuterClass() {
    }

    public static final class NewOrderRequest extends GeneratedMessageLite<NewOrderRequest, Builder> implements NewOrderRequestOrBuilder {
        public static final int ADVISORFORCLIENT_FIELD_NUMBER = 29;
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        public static final int COMPONENTID_FIELD_NUMBER = 27;
        public static final int CONFIRMATIONTIMEOUT_FIELD_NUMBER = 26;
        public static final int CUSTOMBYPASSINTENTION_FIELD_NUMBER = 34;
        private static final NewOrderRequest DEFAULT_INSTANCE;
        public static final int ENTRYLIMITPRICE_FIELD_NUMBER = 6;
        public static final int ENTRYTRIGGERPRICE_FIELD_NUMBER = 14;
        public static final int EXECUTIONTYPE_FIELD_NUMBER = 24;
        public static final int MODULE_FIELD_NUMBER = 13;
        public static final int OBJECTIVELIMITPRICE_FIELD_NUMBER = 17;
        public static final int OBJECTIVETRIGGERPRICE_FIELD_NUMBER = 18;
        public static final int ORDERTICKET_FIELD_NUMBER = 22;
        private static volatile Parser<NewOrderRequest> PARSER = null;
        public static final int QUANTITY_FIELD_NUMBER = 5;
        public static final int REDUCTIONLIMITPRICE_FIELD_NUMBER = 15;
        public static final int REDUCTIONQUANTITY_FIELD_NUMBER = 25;
        public static final int REDUCTIONTRIGGERPRICE_FIELD_NUMBER = 16;
        public static final int SIDE_FIELD_NUMBER = 3;
        public static final int SIGNATURE_FIELD_NUMBER = 31;
        public static final int SKIPCHECKAUTHORIZERSUITABILITY_FIELD_NUMBER = 32;
        public static final int STOCK_FIELD_NUMBER = 4;
        public static final int STOPLIMITPRICE_FIELD_NUMBER = 19;
        public static final int STOPTRIGGERPRICE_FIELD_NUMBER = 20;
        public static final int SUITABILITY_FIELD_NUMBER = 28;
        public static final int TIMEINFORCE_FIELD_NUMBER = 7;
        public static final int TYPESTOP_FIELD_NUMBER = 21;
        public static final int VALIDITYDATEUNIX_FIELD_NUMBER = 30;
        public static final int VALIDITYDATE_FIELD_NUMBER = 8;
        public static final int VERIFYINGDIGIT_FIELD_NUMBER = 2;
        private boolean advisorForClient_;
        private int clientCode_;
        private long confirmationTimeout_;
        private boolean customByPassIntention_;
        private double entryLimitPrice_;
        private double entryTriggerPrice_;
        private int executionType_;
        private int module_;
        private double objectiveLimitPrice_;
        private double objectiveTriggerPrice_;
        private int orderTicket_;
        private double quantity_;
        private double reductionLimitPrice_;
        private double reductionQuantity_;
        private double reductionTriggerPrice_;
        private int side_;
        private boolean skipCheckAuthorizerSuitability_;
        private double stopLimitPrice_;
        private double stopTriggerPrice_;
        private int suitability_;
        private int timeInForce_;
        private int typeStop_;
        private long validityDateUnix_;
        private long validityDate_;
        private int verifyingDigit_;
        private String stock_ = "";
        private String componentId_ = "";
        private String signature_ = "";

        private NewOrderRequest() {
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

        public final ByteString getSignatureBytes() {
            return ByteString.copyFromUtf8(this.signature_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSignature(String str) {
            this.signature_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSignature() {
            this.signature_ = getDefaultInstance().getSignature();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSignatureBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.signature_ = byteString.toStringUtf8();
        }

        public static NewOrderRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static NewOrderRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static NewOrderRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static NewOrderRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static NewOrderRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NewOrderRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static NewOrderRequest parseFrom(InputStream inputStream) throws IOException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NewOrderRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NewOrderRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NewOrderRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NewOrderRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NewOrderRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NewOrderRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static NewOrderRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NewOrderRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(NewOrderRequest newOrderRequest) {
            return DEFAULT_INSTANCE.createBuilder(newOrderRequest);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<NewOrderRequest, Builder> implements NewOrderRequestOrBuilder {
            private Builder() {
                super(NewOrderRequest.DEFAULT_INSTANCE);
            }

            public final Builder FlutterError(int i) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setClientCode(i);
                return this;
            }

            public final Builder ColorUtils(int i) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setSide(i);
                return this;
            }

            public final Builder IsEnabledMessage(String str) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setStock(str);
                return this;
            }

            public final Builder ColorUtilsCompanion(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setQuantity(d);
                return this;
            }

            public final Builder FlutterError(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setEntryLimitPrice(d);
                return this;
            }

            public final Builder ToggleMessageCompanion(int i) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setTimeInForce(i);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(int i) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setModule(i);
                return this;
            }

            public final Builder ColorUtils(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setEntryTriggerPrice(d);
                return this;
            }

            public final Builder WakelockPlusApiCompanion(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setReductionLimitPrice(d);
                return this;
            }

            public final Builder ToggleMessageCompanion(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setReductionTriggerPrice(d);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setObjectiveLimitPrice(d);
                return this;
            }

            public final Builder IsEnabledMessage(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setObjectiveTriggerPrice(d);
                return this;
            }

            public final Builder Messages_gKt(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setStopLimitPrice(d);
                return this;
            }

            public final Builder WakelockPlusApi(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setStopTriggerPrice(d);
                return this;
            }

            public final Builder Messages_gKt(int i) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setTypeStop(i);
                return this;
            }

            public final Builder IsEnabledMessage(int i) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setOrderTicket(i);
                return this;
            }

            public final Builder ColorUtilsCompanion(int i) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setExecutionType(i);
                return this;
            }

            public final Builder ToggleMessage(double d) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setReductionQuantity(d);
                return this;
            }

            public final Builder ColorUtils(String str) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setComponentId(str);
                return this;
            }

            public final Builder ColorUtilsCompanion(long j) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setValidityDateUnix(j);
                return this;
            }

            public final Builder ColorUtilsCompanion(boolean z) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setSkipCheckAuthorizerSuitability(z);
                return this;
            }

            public final Builder IsEnabledMessage(boolean z) {
                copyOnWrite();
                ((NewOrderRequest) this.instance).setCustomByPassIntention(z);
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
                    return new NewOrderRequest();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001c\u0000\u0000\u0001\"\u001c\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0006\u0004Ȉ\u0005\u0000\u0006\u0000\u0007\u0006\b\u0005\r\u0006\u000e\u0000\u000f\u0000\u0010\u0000\u0011\u0000\u0012\u0000\u0013\u0000\u0014\u0000\u0015\u0006\u0016\u0006\u0018\u0006\u0019\u0000\u001a\u0005\u001bȈ\u001c\u0006\u001d\u0007\u001e\u0005\u001fȈ \u0007\"\u0007", new Object[]{"clientCode_", "verifyingDigit_", "side_", "stock_", "quantity_", "entryLimitPrice_", "timeInForce_", "validityDate_", "module_", "entryTriggerPrice_", "reductionLimitPrice_", "reductionTriggerPrice_", "objectiveLimitPrice_", "objectiveTriggerPrice_", "stopLimitPrice_", "stopTriggerPrice_", "typeStop_", "orderTicket_", "executionType_", "reductionQuantity_", "confirmationTimeout_", "componentId_", "suitability_", "advisorForClient_", "validityDateUnix_", "signature_", "skipCheckAuthorizerSuitability_", "customByPassIntention_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NewOrderRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (NewOrderRequest.class) {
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
            NewOrderRequest newOrderRequest = new NewOrderRequest();
            DEFAULT_INSTANCE = newOrderRequest;
            GeneratedMessageLite.registerDefaultInstance(NewOrderRequest.class, newOrderRequest);
        }

        public static Parser<NewOrderRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final int getVerifyingDigit() {
            return this.verifyingDigit_;
        }

        public final long getValidityDateUnix() {
            return this.validityDateUnix_;
        }

        public final long getValidityDate() {
            return this.validityDate_;
        }

        public final int getTypeStop() {
            return this.typeStop_;
        }

        public final int getTimeInForce() {
            return this.timeInForce_;
        }

        public final int getSuitability() {
            return this.suitability_;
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

        public final boolean getSkipCheckAuthorizerSuitability() {
            return this.skipCheckAuthorizerSuitability_;
        }

        public final String getSignature() {
            return this.signature_;
        }

        public final int getSide() {
            return this.side_;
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

        public final int getModule() {
            return this.module_;
        }

        public final int getExecutionType() {
            return this.executionType_;
        }

        public final double getEntryTriggerPrice() {
            return this.entryTriggerPrice_;
        }

        public final double getEntryLimitPrice() {
            return this.entryLimitPrice_;
        }

        public final boolean getCustomByPassIntention() {
            return this.customByPassIntention_;
        }

        public final long getConfirmationTimeout() {
            return this.confirmationTimeout_;
        }

        public final String getComponentId() {
            return this.componentId_;
        }

        public final int getClientCode() {
            return this.clientCode_;
        }

        public final boolean getAdvisorForClient() {
            return this.advisorForClient_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVerifyingDigit(int i) {
            this.verifyingDigit_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValidityDateUnix(long j) {
            this.validityDateUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValidityDate(long j) {
            this.validityDate_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeStop(int i) {
            this.typeStop_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimeInForce(int i) {
            this.timeInForce_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSuitability(int i) {
            this.suitability_ = i;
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
        public void setSkipCheckAuthorizerSuitability(boolean z) {
            this.skipCheckAuthorizerSuitability_ = z;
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
        public void setModule(int i) {
            this.module_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExecutionType(int i) {
            this.executionType_ = i;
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
        public void setCustomByPassIntention(boolean z) {
            this.customByPassIntention_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConfirmationTimeout(long j) {
            this.confirmationTimeout_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(int i) {
            this.clientCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdvisorForClient(boolean z) {
            this.advisorForClient_ = z;
        }

        public static NewOrderRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVerifyingDigit() {
            this.verifyingDigit_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValidityDateUnix() {
            this.validityDateUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValidityDate() {
            this.validityDate_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTypeStop() {
            this.typeStop_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimeInForce() {
            this.timeInForce_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSuitability() {
            this.suitability_ = 0;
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
        public void clearSkipCheckAuthorizerSuitability() {
            this.skipCheckAuthorizerSuitability_ = false;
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
        public void clearModule() {
            this.module_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExecutionType() {
            this.executionType_ = 0;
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
        public void clearCustomByPassIntention() {
            this.customByPassIntention_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConfirmationTimeout() {
            this.confirmationTimeout_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdvisorForClient() {
            this.advisorForClient_ = false;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.NewOrderRequestOuterClass$1, reason: invalid class name */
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
