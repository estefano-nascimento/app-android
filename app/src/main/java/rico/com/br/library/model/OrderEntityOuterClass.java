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
public final class OrderEntityOuterClass {

    public interface OrderEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private OrderEntityOuterClass() {
    }

    public static final class OrderEntity extends GeneratedMessageLite<OrderEntity, Builder> implements OrderEntityOrBuilder {
        public static final int ADJUSTPRICE_FIELD_NUMBER = 53;
        public static final int ADVISOR_FIELD_NUMBER = 33;
        public static final int AVAILABLEQUANTITY_FIELD_NUMBER = 9;
        public static final int AVERAGEPRICE_FIELD_NUMBER = 20;
        public static final int BRAND_FIELD_NUMBER = 2;
        public static final int CALLBACKMESSAGE_FIELD_NUMBER = 23;
        public static final int CANCANCEL_FIELD_NUMBER = 50;
        public static final int CANCELQUANTITY_FIELD_NUMBER = 10;
        public static final int CANMODIFY_FIELD_NUMBER = 51;
        public static final int CLIENTCODE_FIELD_NUMBER = 4;
        public static final int CLIENTNAME_FIELD_NUMBER = 5;
        public static final int CLIENTVERIFYCODE_FIELD_NUMBER = 46;
        public static final int CLORDERID_FIELD_NUMBER = 17;
        public static final int COMMENT_FIELD_NUMBER = 19;
        public static final int COMPONENTID_FIELD_NUMBER = 43;
        public static final int CONFIRMATIONID_FIELD_NUMBER = 52;
        private static final OrderEntity DEFAULT_INSTANCE;
        public static final int ENTRYLIMITPRICE_FIELD_NUMBER = 12;
        public static final int ENTRYTRIGGERPRICE_FIELD_NUMBER = 26;
        public static final int EXECUTIONS_FIELD_NUMBER = 16;
        public static final int EXECUTIONTIMEUNIX_FIELD_NUMBER = 49;
        public static final int EXECUTIONTIME_FIELD_NUMBER = 44;
        public static final int EXECUTIONTYPE_FIELD_NUMBER = 36;
        public static final int FILLEDQUANTITY_FIELD_NUMBER = 11;
        public static final int MAXFLOOR_FIELD_NUMBER = 21;
        public static final int MODULE_FIELD_NUMBER = 24;
        public static final int OBJECTIVELIMITPRICE_FIELD_NUMBER = 29;
        public static final int OBJECTIVETRIGGERPRICE_FIELD_NUMBER = 30;
        public static final int OPPORTUNITYID_FIELD_NUMBER = 35;
        public static final int ORDERID_FIELD_NUMBER = 18;
        public static final int ORDERTICKET_FIELD_NUMBER = 37;
        public static final int ORIGCLORDERID_FIELD_NUMBER = 25;
        private static volatile Parser<OrderEntity> PARSER = null;
        public static final int PLATFORM_FIELD_NUMBER = 42;
        public static final int QUANTITY_FIELD_NUMBER = 8;
        public static final int REDUCTIONLIMITPRICE_FIELD_NUMBER = 27;
        public static final int REDUCTIONQUANTITY_FIELD_NUMBER = 39;
        public static final int REDUCTIONTRIGGERPRICE_FIELD_NUMBER = 28;
        public static final int RESPONSIBLE_FIELD_NUMBER = 38;
        public static final int SENDERMODULE_FIELD_NUMBER = 40;
        public static final int SENDTIMEUNIX_FIELD_NUMBER = 47;
        public static final int SENDTIME_FIELD_NUMBER = 3;
        public static final int SIDE_FIELD_NUMBER = 7;
        public static final int STATUSEXEC_FIELD_NUMBER = 45;
        public static final int STATUS_FIELD_NUMBER = 15;
        public static final int STOCK_FIELD_NUMBER = 6;
        public static final int STOPLIMITPRICE_FIELD_NUMBER = 31;
        public static final int STOPTRIGGERPRICE_FIELD_NUMBER = 32;
        public static final int TIMEINFORCE_FIELD_NUMBER = 13;
        public static final int TOOL_FIELD_NUMBER = 41;
        public static final int TYPESTOP_FIELD_NUMBER = 34;
        public static final int UNIQUEID_FIELD_NUMBER = 22;
        public static final int UPDATEDFIELDS_FIELD_NUMBER = 1;
        public static final int VALIDITYDATEUNIX_FIELD_NUMBER = 48;
        public static final int VALIDITYDATE_FIELD_NUMBER = 14;
        private double adjustPrice_;
        private double availableQuantity_;
        private double averagePrice_;
        private int brand_;
        private boolean canCancel_;
        private boolean canModify_;
        private double cancelQuantity_;
        private int clientCode_;
        private int clientVerifyCode_;
        private double entryLimitPrice_;
        private double entryTriggerPrice_;
        private long executionTimeUnix_;
        private long executionTime_;
        private int executionType_;
        private long executions_;
        private double filledQuantity_;
        private double maxFloor_;
        private int module_;
        private double objectiveLimitPrice_;
        private double objectiveTriggerPrice_;
        private int opportunityId_;
        private int orderTicket_;
        private double quantity_;
        private double reductionLimitPrice_;
        private double reductionQuantity_;
        private double reductionTriggerPrice_;
        private long sendTimeUnix_;
        private long sendTime_;
        private int side_;
        private int statusExec_;
        private int status_;
        private double stopLimitPrice_;
        private double stopTriggerPrice_;
        private int timeInForce_;
        private int typeStop_;
        private int updatedFields_;
        private long validityDateUnix_;
        private long validityDate_;
        private String clientName_ = "";
        private String stock_ = "";
        private String clOrderID_ = "";
        private String orderId_ = "";
        private String comment_ = "";
        private String uniqueID_ = "";
        private String callBackMessage_ = "";
        private String origClOrderID_ = "";
        private String advisor_ = "";
        private String responsible_ = "";
        private String senderModule_ = "";
        private String tool_ = "";
        private String platform_ = "";
        private String componentId_ = "";
        private String confirmationID_ = "";

        private OrderEntity() {
        }

        public final ByteString getClientNameBytes() {
            return ByteString.copyFromUtf8(this.clientName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientName(String str) {
            this.clientName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientName() {
            this.clientName_ = getDefaultInstance().getClientName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientNameBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.clientName_ = byteString.toStringUtf8();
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

        public final ByteString getOrderIdBytes() {
            return ByteString.copyFromUtf8(this.orderId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderId(String str) {
            this.orderId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderId() {
            this.orderId_ = getDefaultInstance().getOrderId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderIdBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.orderId_ = byteString.toStringUtf8();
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

        public final ByteString getUniqueIDBytes() {
            return ByteString.copyFromUtf8(this.uniqueID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUniqueID(String str) {
            this.uniqueID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUniqueID() {
            this.uniqueID_ = getDefaultInstance().getUniqueID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUniqueIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.uniqueID_ = byteString.toStringUtf8();
        }

        public final ByteString getCallBackMessageBytes() {
            return ByteString.copyFromUtf8(this.callBackMessage_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallBackMessage(String str) {
            this.callBackMessage_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCallBackMessage() {
            this.callBackMessage_ = getDefaultInstance().getCallBackMessage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCallBackMessageBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.callBackMessage_ = byteString.toStringUtf8();
        }

        public final ByteString getOrigClOrderIDBytes() {
            return ByteString.copyFromUtf8(this.origClOrderID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrigClOrderID(String str) {
            this.origClOrderID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrigClOrderID() {
            this.origClOrderID_ = getDefaultInstance().getOrigClOrderID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrigClOrderIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.origClOrderID_ = byteString.toStringUtf8();
        }

        public final ByteString getAdvisorBytes() {
            return ByteString.copyFromUtf8(this.advisor_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdvisor(String str) {
            this.advisor_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdvisor() {
            this.advisor_ = getDefaultInstance().getAdvisor();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdvisorBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.advisor_ = byteString.toStringUtf8();
        }

        public final ByteString getResponsibleBytes() {
            return ByteString.copyFromUtf8(this.responsible_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponsible(String str) {
            this.responsible_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponsible() {
            this.responsible_ = getDefaultInstance().getResponsible();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponsibleBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.responsible_ = byteString.toStringUtf8();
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

        public final ByteString getToolBytes() {
            return ByteString.copyFromUtf8(this.tool_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTool(String str) {
            this.tool_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTool() {
            this.tool_ = getDefaultInstance().getTool();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setToolBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.tool_ = byteString.toStringUtf8();
        }

        public final ByteString getPlatformBytes() {
            return ByteString.copyFromUtf8(this.platform_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlatform(String str) {
            this.platform_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlatform() {
            this.platform_ = getDefaultInstance().getPlatform();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlatformBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.platform_ = byteString.toStringUtf8();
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

        public final ByteString getConfirmationIDBytes() {
            return ByteString.copyFromUtf8(this.confirmationID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConfirmationID(String str) {
            this.confirmationID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConfirmationID() {
            this.confirmationID_ = getDefaultInstance().getConfirmationID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConfirmationIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.confirmationID_ = byteString.toStringUtf8();
        }

        public static OrderEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static OrderEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OrderEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OrderEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OrderEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OrderEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OrderEntity parseFrom(InputStream inputStream) throws IOException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OrderEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OrderEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OrderEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OrderEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OrderEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OrderEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OrderEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OrderEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(OrderEntity orderEntity) {
            return DEFAULT_INSTANCE.createBuilder(orderEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<OrderEntity, Builder> implements OrderEntityOrBuilder {
            private Builder() {
                super(OrderEntity.DEFAULT_INSTANCE);
            }

            public final Builder WakelockPlusApiCompanionExternalSyntheticLambda1(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setUpdatedFields(i);
                return this;
            }

            public final Builder IsEnabledMessage(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setBrand(i);
                return this;
            }

            public final Builder IsEnabledMessage(long j) {
                copyOnWrite();
                ((OrderEntity) this.instance).setSendTime(j);
                return this;
            }

            public final Builder ColorUtilsCompanion(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setClientCode(i);
                return this;
            }

            public final Builder FlutterError(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setClientName(str);
                return this;
            }

            public final Builder WakelockPlusApiCodec(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setStock(str);
                return this;
            }

            public final Builder WakelockPlusApi(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setSide(i);
                return this;
            }

            public final Builder WakelockPlusApiCompanionExternalSyntheticLambda0(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setQuantity(d);
                return this;
            }

            public final Builder FlutterError(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setAvailableQuantity(d);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setCancelQuantity(d);
                return this;
            }

            public final Builder Messages_gKt(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setFilledQuantity(d);
                return this;
            }

            public final Builder ColorUtilsCompanion(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setEntryLimitPrice(d);
                return this;
            }

            public final Builder WakelockPlusApiCodec(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setTimeInForce(i);
                return this;
            }

            public final Builder ToggleMessage(long j) {
                copyOnWrite();
                ((OrderEntity) this.instance).setValidityDate(j);
                return this;
            }

            public final Builder WakelockPlusApiCompanion(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setStatus(i);
                return this;
            }

            public final Builder FlutterError(long j) {
                copyOnWrite();
                ((OrderEntity) this.instance).setExecutions(j);
                return this;
            }

            public final Builder ColorUtilsCompanion(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setClOrderID(str);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setComment(str);
                return this;
            }

            public final Builder IsEnabledMessage(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setAveragePrice(d);
                return this;
            }

            public final Builder WakelockPlusApi(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setMaxFloor(d);
                return this;
            }

            public final Builder WakelockPlusApiCompanioncodec2(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setUniqueID(str);
                return this;
            }

            public final Builder IsEnabledMessage(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setCallBackMessage(str);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setModule(i);
                return this;
            }

            public final Builder ToggleMessage(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setOrigClOrderID(str);
                return this;
            }

            public final Builder WakelockPlusApiCompanion(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setEntryTriggerPrice(d);
                return this;
            }

            public final Builder ArtificialStackFrames(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setReductionLimitPrice(d);
                return this;
            }

            public final Builder WakelockPlusApiCompanioncodec2(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setReductionTriggerPrice(d);
                return this;
            }

            public final Builder ToggleMessage(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setObjectiveLimitPrice(d);
                return this;
            }

            public final Builder ToggleMessageCompanion(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setObjectiveTriggerPrice(d);
                return this;
            }

            public final Builder WakelockPlusApiCodec(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setStopLimitPrice(d);
                return this;
            }

            public final Builder ICustomTabsCallbackDefault(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setStopTriggerPrice(d);
                return this;
            }

            public final Builder ColorUtils(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setAdvisor(str);
                return this;
            }

            public final Builder ArtificialStackFrames(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setTypeStop(i);
                return this;
            }

            public final Builder ToggleMessageCompanion(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setOpportunityId(i);
                return this;
            }

            public final Builder FlutterError(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setExecutionType(i);
                return this;
            }

            public final Builder ToggleMessage(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setOrderTicket(i);
                return this;
            }

            public final Builder WakelockPlusApiCompanion(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setResponsible(str);
                return this;
            }

            public final Builder WakelockPlusApiCompanionExternalSyntheticLambda1(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setReductionQuantity(d);
                return this;
            }

            public final Builder WakelockPlusApiCompanionExternalSyntheticLambda0(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setSenderModule(str);
                return this;
            }

            public final Builder ArtificialStackFrames(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setTool(str);
                return this;
            }

            public final Builder ToggleMessageCompanion(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setPlatform(str);
                return this;
            }

            public final Builder Messages_gKt(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setComponentId(str);
                return this;
            }

            public final Builder ColorUtils(long j) {
                copyOnWrite();
                ((OrderEntity) this.instance).setExecutionTime(j);
                return this;
            }

            public final Builder Messages_gKt(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setStatusExec(i);
                return this;
            }

            public final Builder ColorUtils(int i) {
                copyOnWrite();
                ((OrderEntity) this.instance).setClientVerifyCode(i);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(long j) {
                copyOnWrite();
                ((OrderEntity) this.instance).setSendTimeUnix(j);
                return this;
            }

            public final Builder WakelockPlusApiCompanion(long j) {
                copyOnWrite();
                ((OrderEntity) this.instance).setValidityDateUnix(j);
                return this;
            }

            public final Builder ColorUtilsCompanion(long j) {
                copyOnWrite();
                ((OrderEntity) this.instance).setExecutionTimeUnix(j);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(boolean z) {
                copyOnWrite();
                ((OrderEntity) this.instance).setCanCancel(z);
                return this;
            }

            public final Builder ColorUtils(boolean z) {
                copyOnWrite();
                ((OrderEntity) this.instance).setCanModify(z);
                return this;
            }

            public final Builder WakelockPlusApi(String str) {
                copyOnWrite();
                ((OrderEntity) this.instance).setConfirmationID(str);
                return this;
            }

            public final Builder ColorUtils(double d) {
                copyOnWrite();
                ((OrderEntity) this.instance).setAdjustPrice(d);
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
                    return new OrderEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u00005\u0000\u0000\u000155\u0000\u0000\u0000\u0001\u0006\u0002\u0004\u0003\u0005\u0004\u0006\u0005Ȉ\u0006Ȉ\u0007\u0006\b\u0000\t\u0000\n\u0000\u000b\u0000\f\u0000\r\u0006\u000e\u0005\u000f\u0006\u0010\u0005\u0011Ȉ\u0012Ȉ\u0013Ȉ\u0014\u0000\u0015\u0000\u0016Ȉ\u0017Ȉ\u0018\u0006\u0019Ȉ\u001a\u0000\u001b\u0000\u001c\u0000\u001d\u0000\u001e\u0000\u001f\u0000 \u0000!Ȉ\"\u0004#\u0004$\u0004%\u0004&Ȉ'\u0000(Ȉ)Ȉ*Ȉ+Ȉ,\u0002-\u0006.\u0004/\u00050\u00051\u00052\u00073\u00074Ȉ5\u0000", new Object[]{"updatedFields_", "brand_", "sendTime_", "clientCode_", "clientName_", "stock_", "side_", "quantity_", "availableQuantity_", "cancelQuantity_", "filledQuantity_", "entryLimitPrice_", "timeInForce_", "validityDate_", "status_", "executions_", "clOrderID_", "orderId_", "comment_", "averagePrice_", "maxFloor_", "uniqueID_", "callBackMessage_", "module_", "origClOrderID_", "entryTriggerPrice_", "reductionLimitPrice_", "reductionTriggerPrice_", "objectiveLimitPrice_", "objectiveTriggerPrice_", "stopLimitPrice_", "stopTriggerPrice_", "advisor_", "typeStop_", "opportunityId_", "executionType_", "orderTicket_", "responsible_", "reductionQuantity_", "senderModule_", "tool_", "platform_", "componentId_", "executionTime_", "statusExec_", "clientVerifyCode_", "sendTimeUnix_", "validityDateUnix_", "executionTimeUnix_", "canCancel_", "canModify_", "confirmationID_", "adjustPrice_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OrderEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OrderEntity.class) {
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
            OrderEntity orderEntity = new OrderEntity();
            DEFAULT_INSTANCE = orderEntity;
            GeneratedMessageLite.registerDefaultInstance(OrderEntity.class, orderEntity);
        }

        public static Parser<OrderEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final long getValidityDateUnix() {
            return this.validityDateUnix_;
        }

        public final long getValidityDate() {
            return this.validityDate_;
        }

        public final int getUpdatedFields() {
            return this.updatedFields_;
        }

        public final String getUniqueID() {
            return this.uniqueID_;
        }

        public final int getTypeStop() {
            return this.typeStop_;
        }

        public final String getTool() {
            return this.tool_;
        }

        public final int getTimeInForce() {
            return this.timeInForce_;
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

        public final int getStatusExec() {
            return this.statusExec_;
        }

        public final int getStatus() {
            return this.status_;
        }

        public final int getSide() {
            return this.side_;
        }

        public final String getSenderModule() {
            return this.senderModule_;
        }

        public final long getSendTimeUnix() {
            return this.sendTimeUnix_;
        }

        public final long getSendTime() {
            return this.sendTime_;
        }

        public final String getResponsible() {
            return this.responsible_;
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

        public final String getPlatform() {
            return this.platform_;
        }

        public final String getOrigClOrderID() {
            return this.origClOrderID_;
        }

        public final int getOrderTicket() {
            return this.orderTicket_;
        }

        public final String getOrderId() {
            return this.orderId_;
        }

        public final int getOpportunityId() {
            return this.opportunityId_;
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

        public final double getMaxFloor() {
            return this.maxFloor_;
        }

        public final double getFilledQuantity() {
            return this.filledQuantity_;
        }

        public final long getExecutions() {
            return this.executions_;
        }

        public final int getExecutionType() {
            return this.executionType_;
        }

        public final long getExecutionTimeUnix() {
            return this.executionTimeUnix_;
        }

        public final long getExecutionTime() {
            return this.executionTime_;
        }

        public final double getEntryTriggerPrice() {
            return this.entryTriggerPrice_;
        }

        public final double getEntryLimitPrice() {
            return this.entryLimitPrice_;
        }

        public final String getConfirmationID() {
            return this.confirmationID_;
        }

        public final String getComponentId() {
            return this.componentId_;
        }

        public final String getComment() {
            return this.comment_;
        }

        public final int getClientVerifyCode() {
            return this.clientVerifyCode_;
        }

        public final String getClientName() {
            return this.clientName_;
        }

        public final int getClientCode() {
            return this.clientCode_;
        }

        public final String getClOrderID() {
            return this.clOrderID_;
        }

        public final double getCancelQuantity() {
            return this.cancelQuantity_;
        }

        public final boolean getCanModify() {
            return this.canModify_;
        }

        public final boolean getCanCancel() {
            return this.canCancel_;
        }

        public final String getCallBackMessage() {
            return this.callBackMessage_;
        }

        public final int getBrand() {
            return this.brand_;
        }

        public final double getAveragePrice() {
            return this.averagePrice_;
        }

        public final double getAvailableQuantity() {
            return this.availableQuantity_;
        }

        public final String getAdvisor() {
            return this.advisor_;
        }

        public final double getAdjustPrice() {
            return this.adjustPrice_;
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
        public void setUpdatedFields(int i) {
            this.updatedFields_ = i;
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
        public void setStopTriggerPrice(double d) {
            this.stopTriggerPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStopLimitPrice(double d) {
            this.stopLimitPrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusExec(int i) {
            this.statusExec_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(int i) {
            this.status_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSide(int i) {
            this.side_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSendTimeUnix(long j) {
            this.sendTimeUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSendTime(long j) {
            this.sendTime_ = j;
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
        public void setOpportunityId(int i) {
            this.opportunityId_ = i;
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
        public void setMaxFloor(double d) {
            this.maxFloor_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFilledQuantity(double d) {
            this.filledQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExecutions(long j) {
            this.executions_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExecutionType(int i) {
            this.executionType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExecutionTimeUnix(long j) {
            this.executionTimeUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExecutionTime(long j) {
            this.executionTime_ = j;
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
        public void setClientVerifyCode(int i) {
            this.clientVerifyCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(int i) {
            this.clientCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCancelQuantity(double d) {
            this.cancelQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCanModify(boolean z) {
            this.canModify_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCanCancel(boolean z) {
            this.canCancel_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBrand(int i) {
            this.brand_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAveragePrice(double d) {
            this.averagePrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvailableQuantity(double d) {
            this.availableQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdjustPrice(double d) {
            this.adjustPrice_ = d;
        }

        public static OrderEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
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
        public void clearUpdatedFields() {
            this.updatedFields_ = 0;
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
        public void clearStopTriggerPrice() {
            this.stopTriggerPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStopLimitPrice() {
            this.stopLimitPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatusExec() {
            this.statusExec_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSide() {
            this.side_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSendTimeUnix() {
            this.sendTimeUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSendTime() {
            this.sendTime_ = 0L;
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
        public void clearOpportunityId() {
            this.opportunityId_ = 0;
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
        public void clearMaxFloor() {
            this.maxFloor_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFilledQuantity() {
            this.filledQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExecutions() {
            this.executions_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExecutionType() {
            this.executionType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExecutionTimeUnix() {
            this.executionTimeUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExecutionTime() {
            this.executionTime_ = 0L;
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
        public void clearClientVerifyCode() {
            this.clientVerifyCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCancelQuantity() {
            this.cancelQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCanModify() {
            this.canModify_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCanCancel() {
            this.canCancel_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBrand() {
            this.brand_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAveragePrice() {
            this.averagePrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAvailableQuantity() {
            this.availableQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdjustPrice() {
            this.adjustPrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.OrderEntityOuterClass$1, reason: invalid class name */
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
