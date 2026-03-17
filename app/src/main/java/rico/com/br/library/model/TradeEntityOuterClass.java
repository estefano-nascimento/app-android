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
public final class TradeEntityOuterClass {

    public interface TradeEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private TradeEntityOuterClass() {
    }

    public static final class TradeEntity extends GeneratedMessageLite<TradeEntity, Builder> implements TradeEntityOrBuilder {
        public static final int AGRESSORSIDE_FIELD_NUMBER = 2;
        public static final int BUYER_FIELD_NUMBER = 3;
        private static final TradeEntity DEFAULT_INSTANCE;
        private static volatile Parser<TradeEntity> PARSER = null;
        public static final int PRICE_FIELD_NUMBER = 4;
        public static final int QTY_FIELD_NUMBER = 5;
        public static final int SELLERDAYS_FIELD_NUMBER = 7;
        public static final int SELLER_FIELD_NUMBER = 6;
        public static final int TICKDIRECTION_FIELD_NUMBER = 8;
        public static final int TRADECONDICTION_FIELD_NUMBER = 9;
        public static final int TRADEDATETIMEUNIX_FIELD_NUMBER = 13;
        public static final int TRADEID_FIELD_NUMBER = 10;
        public static final int TRADETIMEUNIX_FIELD_NUMBER = 14;
        public static final int TRADETIME_FIELD_NUMBER = 1;
        public static final int TRADEVOLUME_FIELD_NUMBER = 11;
        public static final int UPDATEACTION_FIELD_NUMBER = 12;
        private int agressorSide_;
        private double price_;
        private double qty_;
        private double tradeDateTimeUnix_;
        private long tradeTimeUnix_;
        private long tradeTime_;
        private double tradeVolume_;
        private int updateAction_;
        private String buyer_ = "";
        private String seller_ = "";
        private String sellerDays_ = "";
        private String tickDirection_ = "";
        private String tradeCondiction_ = "";
        private String tradeID_ = "";

        private TradeEntity() {
        }

        public final ByteString getBuyerBytes() {
            return ByteString.copyFromUtf8(this.buyer_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBuyer(String str) {
            this.buyer_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBuyer() {
            this.buyer_ = getDefaultInstance().getBuyer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBuyerBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.buyer_ = byteString.toStringUtf8();
        }

        public final ByteString getSellerBytes() {
            return ByteString.copyFromUtf8(this.seller_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSeller(String str) {
            this.seller_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSeller() {
            this.seller_ = getDefaultInstance().getSeller();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSellerBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.seller_ = byteString.toStringUtf8();
        }

        public final ByteString getSellerDaysBytes() {
            return ByteString.copyFromUtf8(this.sellerDays_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSellerDays(String str) {
            this.sellerDays_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSellerDays() {
            this.sellerDays_ = getDefaultInstance().getSellerDays();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSellerDaysBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.sellerDays_ = byteString.toStringUtf8();
        }

        public final ByteString getTickDirectionBytes() {
            return ByteString.copyFromUtf8(this.tickDirection_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTickDirection(String str) {
            this.tickDirection_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTickDirection() {
            this.tickDirection_ = getDefaultInstance().getTickDirection();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTickDirectionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.tickDirection_ = byteString.toStringUtf8();
        }

        public final ByteString getTradeCondictionBytes() {
            return ByteString.copyFromUtf8(this.tradeCondiction_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeCondiction(String str) {
            this.tradeCondiction_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeCondiction() {
            this.tradeCondiction_ = getDefaultInstance().getTradeCondiction();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeCondictionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.tradeCondiction_ = byteString.toStringUtf8();
        }

        public final ByteString getTradeIDBytes() {
            return ByteString.copyFromUtf8(this.tradeID_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeID(String str) {
            this.tradeID_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeID() {
            this.tradeID_ = getDefaultInstance().getTradeID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.tradeID_ = byteString.toStringUtf8();
        }

        public static TradeEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static TradeEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static TradeEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TradeEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static TradeEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TradeEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static TradeEntity parseFrom(InputStream inputStream) throws IOException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradeEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradeEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TradeEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradeEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradeEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradeEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static TradeEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradeEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(TradeEntity tradeEntity) {
            return DEFAULT_INSTANCE.createBuilder(tradeEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<TradeEntity, Builder> implements TradeEntityOrBuilder {
            private Builder() {
                super(TradeEntity.DEFAULT_INSTANCE);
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
                    return new TradeEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0000\u0000\u0001\u0010\u0002\u000b\u0003Ȉ\u0004\u0000\u0005\u0000\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000b\u0000\f\r\r\u0000\u000e\u000e", new Object[]{"tradeTime_", "agressorSide_", "buyer_", "price_", "qty_", "seller_", "sellerDays_", "tickDirection_", "tradeCondiction_", "tradeID_", "tradeVolume_", "updateAction_", "tradeDateTimeUnix_", "tradeTimeUnix_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TradeEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (TradeEntity.class) {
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
            TradeEntity tradeEntity = new TradeEntity();
            DEFAULT_INSTANCE = tradeEntity;
            GeneratedMessageLite.registerDefaultInstance(TradeEntity.class, tradeEntity);
        }

        public static Parser<TradeEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final int getUpdateAction() {
            return this.updateAction_;
        }

        public final double getTradeVolume() {
            return this.tradeVolume_;
        }

        public final long getTradeTimeUnix() {
            return this.tradeTimeUnix_;
        }

        public final long getTradeTime() {
            return this.tradeTime_;
        }

        public final String getTradeID() {
            return this.tradeID_;
        }

        public final double getTradeDateTimeUnix() {
            return this.tradeDateTimeUnix_;
        }

        public final String getTradeCondiction() {
            return this.tradeCondiction_;
        }

        public final String getTickDirection() {
            return this.tickDirection_;
        }

        public final String getSellerDays() {
            return this.sellerDays_;
        }

        public final String getSeller() {
            return this.seller_;
        }

        public final double getQty() {
            return this.qty_;
        }

        public final double getPrice() {
            return this.price_;
        }

        public final String getBuyer() {
            return this.buyer_;
        }

        public final int getAgressorSide() {
            return this.agressorSide_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpdateAction(int i) {
            this.updateAction_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeVolume(double d) {
            this.tradeVolume_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeTimeUnix(long j) {
            this.tradeTimeUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeTime(long j) {
            this.tradeTime_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeDateTimeUnix(double d) {
            this.tradeDateTimeUnix_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQty(double d) {
            this.qty_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrice(double d) {
            this.price_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAgressorSide(int i) {
            this.agressorSide_ = i;
        }

        public static TradeEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdateAction() {
            this.updateAction_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeVolume() {
            this.tradeVolume_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeTimeUnix() {
            this.tradeTimeUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeTime() {
            this.tradeTime_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeDateTimeUnix() {
            this.tradeDateTimeUnix_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQty() {
            this.qty_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPrice() {
            this.price_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAgressorSide() {
            this.agressorSide_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.TradeEntityOuterClass$1, reason: invalid class name */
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
