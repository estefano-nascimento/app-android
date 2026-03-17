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
public final class StockEntityOuterClass {

    public interface StockEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private StockEntityOuterClass() {
    }

    public static final class StockEntity extends GeneratedMessageLite<StockEntity, Builder> implements StockEntityOrBuilder {
        public static final int ASSET_FIELD_NUMBER = 9;
        public static final int CONTRACTMULTIPLIERVALUE_FIELD_NUMBER = 5;
        public static final int CURRENCYINDEX_FIELD_NUMBER = 22;
        public static final int DECIMALPLACES_FIELD_NUMBER = 21;
        private static final StockEntity DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 2;
        public static final int EXCHANGESTATUS_FIELD_NUMBER = 17;
        public static final int EXCHANGE_FIELD_NUMBER = 4;
        public static final int EXERCISESTYLE_FIELD_NUMBER = 24;
        public static final int IDSOURCE_FIELD_NUMBER = 12;
        public static final int ID_FIELD_NUMBER = 11;
        public static final int LASTUPDATEUNIX_FIELD_NUMBER = 27;
        public static final int MATURITYDATEUNIX_FIELD_NUMBER = 26;
        public static final int MATURITYDATE_FIELD_NUMBER = 14;
        public static final int MINORDERQUANTITYVALUE_FIELD_NUMBER = 3;
        public static final int MINPRICEINCREMENTVALUE_FIELD_NUMBER = 10;
        public static final int MULTIPLIERVALUE_FIELD_NUMBER = 7;
        private static volatile Parser<StockEntity> PARSER = null;
        public static final int PRICEDIVISORVALUE_FIELD_NUMBER = 6;
        public static final int PUTORCALL_FIELD_NUMBER = 23;
        public static final int SECURITYEXCHANGE_FIELD_NUMBER = 20;
        public static final int SECURITYTYPE_FIELD_NUMBER = 8;
        public static final int SHORTSECURITYSUBTYPE_FIELD_NUMBER = 29;
        public static final int SHORTSECURITYTYPE_FIELD_NUMBER = 28;
        public static final int STATUS_FIELD_NUMBER = 16;
        public static final int STOCKSTATUS_FIELD_NUMBER = 18;
        public static final int STOCK_FIELD_NUMBER = 1;
        public static final int STRIKEPRICE_FIELD_NUMBER = 13;
        public static final int UNDERLYINGSYMBOL_FIELD_NUMBER = 25;
        public static final int UPDATEACTION_FIELD_NUMBER = 15;
        private Object contractMultiplier_;
        private double currencyIndex_;
        private int decimalPlaces_;
        private int exchange_;
        private int exerciseStyle_;
        private long lastUpdateUnix_;
        private long maturityDateUnix_;
        private long maturityDate_;
        private Object minOrderQuantity_;
        private Object minPriceIncrement_;
        private Object multiplier_;
        private Object priceDivisor_;
        private int putOrCall_;
        private int shortSecuritySubType_;
        private int status_;
        private double strikePrice_;
        private int updateAction_;
        private int minOrderQuantityCase_ = 0;
        private int contractMultiplierCase_ = 0;
        private int priceDivisorCase_ = 0;
        private int multiplierCase_ = 0;
        private int minPriceIncrementCase_ = 0;
        private String stock_ = "";
        private String description_ = "";
        private String securityType_ = "";
        private String asset_ = "";
        private String iD_ = "";
        private String iDSource_ = "";
        private String exchangeStatus_ = "";
        private String stockStatus_ = "";
        private String securityExchange_ = "";
        private String shortSecurityType_ = "";
        private String underlyingSymbol_ = "";

        private StockEntity() {
        }

        public enum MinOrderQuantityCase {
            MINORDERQUANTITYVALUE(3),
            MINORDERQUANTITY_NOT_SET(0);

            private final int value;

            MinOrderQuantityCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static MinOrderQuantityCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static MinOrderQuantityCase forNumber(int i) {
                if (i == 0) {
                    return MINORDERQUANTITY_NOT_SET;
                }
                if (i != 3) {
                    return null;
                }
                return MINORDERQUANTITYVALUE;
            }
        }

        public final MinOrderQuantityCase getMinOrderQuantityCase() {
            return MinOrderQuantityCase.forNumber(this.minOrderQuantityCase_);
        }

        public enum ContractMultiplierCase {
            CONTRACTMULTIPLIERVALUE(5),
            CONTRACTMULTIPLIER_NOT_SET(0);

            private final int value;

            ContractMultiplierCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static ContractMultiplierCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static ContractMultiplierCase forNumber(int i) {
                if (i == 0) {
                    return CONTRACTMULTIPLIER_NOT_SET;
                }
                if (i != 5) {
                    return null;
                }
                return CONTRACTMULTIPLIERVALUE;
            }
        }

        public final ContractMultiplierCase getContractMultiplierCase() {
            return ContractMultiplierCase.forNumber(this.contractMultiplierCase_);
        }

        public enum PriceDivisorCase {
            PRICEDIVISORVALUE(6),
            PRICEDIVISOR_NOT_SET(0);

            private final int value;

            PriceDivisorCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static PriceDivisorCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static PriceDivisorCase forNumber(int i) {
                if (i == 0) {
                    return PRICEDIVISOR_NOT_SET;
                }
                if (i != 6) {
                    return null;
                }
                return PRICEDIVISORVALUE;
            }
        }

        public final PriceDivisorCase getPriceDivisorCase() {
            return PriceDivisorCase.forNumber(this.priceDivisorCase_);
        }

        public enum MultiplierCase {
            MULTIPLIERVALUE(7),
            MULTIPLIER_NOT_SET(0);

            private final int value;

            MultiplierCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static MultiplierCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static MultiplierCase forNumber(int i) {
                if (i == 0) {
                    return MULTIPLIER_NOT_SET;
                }
                if (i != 7) {
                    return null;
                }
                return MULTIPLIERVALUE;
            }
        }

        public final MultiplierCase getMultiplierCase() {
            return MultiplierCase.forNumber(this.multiplierCase_);
        }

        public enum MinPriceIncrementCase {
            MINPRICEINCREMENTVALUE(10),
            MINPRICEINCREMENT_NOT_SET(0);

            private final int value;

            MinPriceIncrementCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static MinPriceIncrementCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static MinPriceIncrementCase forNumber(int i) {
                if (i == 0) {
                    return MINPRICEINCREMENT_NOT_SET;
                }
                if (i != 10) {
                    return null;
                }
                return MINPRICEINCREMENTVALUE;
            }
        }

        public final MinPriceIncrementCase getMinPriceIncrementCase() {
            return MinPriceIncrementCase.forNumber(this.minPriceIncrementCase_);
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

        public final ByteString getDescriptionBytes() {
            return ByteString.copyFromUtf8(this.description_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescription(String str) {
            this.description_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDescription() {
            this.description_ = getDefaultInstance().getDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescriptionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.description_ = byteString.toStringUtf8();
        }

        public final double getMinOrderQuantityValue() {
            return this.minOrderQuantityCase_ == 3 ? ((Double) this.minOrderQuantity_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinOrderQuantityValue(double d) {
            this.minOrderQuantityCase_ = 3;
            this.minOrderQuantity_ = Double.valueOf(d);
        }

        public final double getContractMultiplierValue() {
            return this.contractMultiplierCase_ == 5 ? ((Double) this.contractMultiplier_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setContractMultiplierValue(double d) {
            this.contractMultiplierCase_ = 5;
            this.contractMultiplier_ = Double.valueOf(d);
        }

        public final double getPriceDivisorValue() {
            return this.priceDivisorCase_ == 6 ? ((Double) this.priceDivisor_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPriceDivisorValue(double d) {
            this.priceDivisorCase_ = 6;
            this.priceDivisor_ = Double.valueOf(d);
        }

        public final double getMultiplierValue() {
            return this.multiplierCase_ == 7 ? ((Double) this.multiplier_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMultiplierValue(double d) {
            this.multiplierCase_ = 7;
            this.multiplier_ = Double.valueOf(d);
        }

        public final ByteString getSecurityTypeBytes() {
            return ByteString.copyFromUtf8(this.securityType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityType(String str) {
            this.securityType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecurityType() {
            this.securityType_ = getDefaultInstance().getSecurityType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityTypeBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.securityType_ = byteString.toStringUtf8();
        }

        public final ByteString getAssetBytes() {
            return ByteString.copyFromUtf8(this.asset_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAsset(String str) {
            this.asset_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAsset() {
            this.asset_ = getDefaultInstance().getAsset();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAssetBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.asset_ = byteString.toStringUtf8();
        }

        public final double getMinPriceIncrementValue() {
            return this.minPriceIncrementCase_ == 10 ? ((Double) this.minPriceIncrement_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinPriceIncrementValue(double d) {
            this.minPriceIncrementCase_ = 10;
            this.minPriceIncrement_ = Double.valueOf(d);
        }

        public final ByteString getIDBytes() {
            return ByteString.copyFromUtf8(this.iD_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setID(String str) {
            this.iD_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearID() {
            this.iD_ = getDefaultInstance().getID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIDBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.iD_ = byteString.toStringUtf8();
        }

        public final ByteString getIDSourceBytes() {
            return ByteString.copyFromUtf8(this.iDSource_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIDSource(String str) {
            this.iDSource_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIDSource() {
            this.iDSource_ = getDefaultInstance().getIDSource();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIDSourceBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.iDSource_ = byteString.toStringUtf8();
        }

        public final ByteString getExchangeStatusBytes() {
            return ByteString.copyFromUtf8(this.exchangeStatus_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExchangeStatus(String str) {
            this.exchangeStatus_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExchangeStatus() {
            this.exchangeStatus_ = getDefaultInstance().getExchangeStatus();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExchangeStatusBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.exchangeStatus_ = byteString.toStringUtf8();
        }

        public final ByteString getStockStatusBytes() {
            return ByteString.copyFromUtf8(this.stockStatus_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStockStatus(String str) {
            this.stockStatus_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStockStatus() {
            this.stockStatus_ = getDefaultInstance().getStockStatus();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStockStatusBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.stockStatus_ = byteString.toStringUtf8();
        }

        public final ByteString getSecurityExchangeBytes() {
            return ByteString.copyFromUtf8(this.securityExchange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityExchange(String str) {
            this.securityExchange_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecurityExchange() {
            this.securityExchange_ = getDefaultInstance().getSecurityExchange();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityExchangeBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.securityExchange_ = byteString.toStringUtf8();
        }

        public final ByteString getShortSecurityTypeBytes() {
            return ByteString.copyFromUtf8(this.shortSecurityType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setShortSecurityType(String str) {
            this.shortSecurityType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearShortSecurityType() {
            this.shortSecurityType_ = getDefaultInstance().getShortSecurityType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setShortSecurityTypeBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.shortSecurityType_ = byteString.toStringUtf8();
        }

        public final ByteString getUnderlyingSymbolBytes() {
            return ByteString.copyFromUtf8(this.underlyingSymbol_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUnderlyingSymbol(String str) {
            this.underlyingSymbol_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUnderlyingSymbol() {
            this.underlyingSymbol_ = getDefaultInstance().getUnderlyingSymbol();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUnderlyingSymbolBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.underlyingSymbol_ = byteString.toStringUtf8();
        }

        public static StockEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static StockEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static StockEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static StockEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static StockEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static StockEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static StockEntity parseFrom(InputStream inputStream) throws IOException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StockEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StockEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (StockEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StockEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StockEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StockEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static StockEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StockEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(StockEntity stockEntity) {
            return DEFAULT_INSTANCE.createBuilder(stockEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<StockEntity, Builder> implements StockEntityOrBuilder {
            private Builder() {
                super(StockEntity.DEFAULT_INSTANCE);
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
                    return new StockEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001c\u0005\u0000\u0001\u001d\u001c\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u00033\u0000\u0004\u0004\u00053\u0001\u00063\u0002\u00073\u0003\bȈ\tȈ\n3\u0004\u000bȈ\fȈ\r\u0000\u000e\u0005\u000f\u0006\u0010\u0004\u0011Ȉ\u0012Ȉ\u0014Ȉ\u0015\u0004\u0016\u0000\u0017\u0004\u0018\u0004\u0019Ȉ\u001a\u0002\u001b\u0005\u001cȈ\u001d\u0004", new Object[]{"minOrderQuantity_", "minOrderQuantityCase_", "contractMultiplier_", "contractMultiplierCase_", "priceDivisor_", "priceDivisorCase_", "multiplier_", "multiplierCase_", "minPriceIncrement_", "minPriceIncrementCase_", "stock_", "description_", "exchange_", "securityType_", "asset_", "iD_", "iDSource_", "strikePrice_", "maturityDate_", "updateAction_", "status_", "exchangeStatus_", "stockStatus_", "securityExchange_", "decimalPlaces_", "currencyIndex_", "putOrCall_", "exerciseStyle_", "underlyingSymbol_", "maturityDateUnix_", "lastUpdateUnix_", "shortSecurityType_", "shortSecuritySubType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StockEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (StockEntity.class) {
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
            StockEntity stockEntity = new StockEntity();
            DEFAULT_INSTANCE = stockEntity;
            GeneratedMessageLite.registerDefaultInstance(StockEntity.class, stockEntity);
        }

        public static Parser<StockEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasPriceDivisorValue() {
            return this.priceDivisorCase_ == 6;
        }

        public final boolean hasMultiplierValue() {
            return this.multiplierCase_ == 7;
        }

        public final boolean hasMinPriceIncrementValue() {
            return this.minPriceIncrementCase_ == 10;
        }

        public final boolean hasMinOrderQuantityValue() {
            return this.minOrderQuantityCase_ == 3;
        }

        public final boolean hasContractMultiplierValue() {
            return this.contractMultiplierCase_ == 5;
        }

        public final int getUpdateAction() {
            return this.updateAction_;
        }

        public final String getUnderlyingSymbol() {
            return this.underlyingSymbol_;
        }

        public final double getStrikePrice() {
            return this.strikePrice_;
        }

        public final String getStockStatus() {
            return this.stockStatus_;
        }

        public final String getStock() {
            return this.stock_;
        }

        public final int getStatus() {
            return this.status_;
        }

        public final String getShortSecurityType() {
            return this.shortSecurityType_;
        }

        public final int getShortSecuritySubType() {
            return this.shortSecuritySubType_;
        }

        public final String getSecurityType() {
            return this.securityType_;
        }

        public final String getSecurityExchange() {
            return this.securityExchange_;
        }

        public final int getPutOrCall() {
            return this.putOrCall_;
        }

        public final long getMaturityDateUnix() {
            return this.maturityDateUnix_;
        }

        public final long getMaturityDate() {
            return this.maturityDate_;
        }

        public final long getLastUpdateUnix() {
            return this.lastUpdateUnix_;
        }

        public final String getIDSource() {
            return this.iDSource_;
        }

        public final String getID() {
            return this.iD_;
        }

        public final int getExerciseStyle() {
            return this.exerciseStyle_;
        }

        public final String getExchangeStatus() {
            return this.exchangeStatus_;
        }

        public final int getExchange() {
            return this.exchange_;
        }

        public final String getDescription() {
            return this.description_;
        }

        public final int getDecimalPlaces() {
            return this.decimalPlaces_;
        }

        public final double getCurrencyIndex() {
            return this.currencyIndex_;
        }

        public final String getAsset() {
            return this.asset_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpdateAction(int i) {
            this.updateAction_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStrikePrice(double d) {
            this.strikePrice_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(int i) {
            this.status_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setShortSecuritySubType(int i) {
            this.shortSecuritySubType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPutOrCall(int i) {
            this.putOrCall_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaturityDateUnix(long j) {
            this.maturityDateUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaturityDate(long j) {
            this.maturityDate_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLastUpdateUnix(long j) {
            this.lastUpdateUnix_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExerciseStyle(int i) {
            this.exerciseStyle_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExchange(int i) {
            this.exchange_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDecimalPlaces(int i) {
            this.decimalPlaces_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrencyIndex(double d) {
            this.currencyIndex_ = d;
        }

        public static StockEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdateAction() {
            this.updateAction_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStrikePrice() {
            this.strikePrice_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearShortSecuritySubType() {
            this.shortSecuritySubType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPutOrCall() {
            this.putOrCall_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPriceDivisorValue() {
            if (this.priceDivisorCase_ == 6) {
                this.priceDivisorCase_ = 0;
                this.priceDivisor_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPriceDivisor() {
            this.priceDivisorCase_ = 0;
            this.priceDivisor_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMultiplierValue() {
            if (this.multiplierCase_ == 7) {
                this.multiplierCase_ = 0;
                this.multiplier_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMultiplier() {
            this.multiplierCase_ = 0;
            this.multiplier_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinPriceIncrementValue() {
            if (this.minPriceIncrementCase_ == 10) {
                this.minPriceIncrementCase_ = 0;
                this.minPriceIncrement_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinPriceIncrement() {
            this.minPriceIncrementCase_ = 0;
            this.minPriceIncrement_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinOrderQuantityValue() {
            if (this.minOrderQuantityCase_ == 3) {
                this.minOrderQuantityCase_ = 0;
                this.minOrderQuantity_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinOrderQuantity() {
            this.minOrderQuantityCase_ = 0;
            this.minOrderQuantity_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaturityDateUnix() {
            this.maturityDateUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaturityDate() {
            this.maturityDate_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLastUpdateUnix() {
            this.lastUpdateUnix_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExerciseStyle() {
            this.exerciseStyle_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExchange() {
            this.exchange_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDecimalPlaces() {
            this.decimalPlaces_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrencyIndex() {
            this.currencyIndex_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearContractMultiplierValue() {
            if (this.contractMultiplierCase_ == 5) {
                this.contractMultiplierCase_ = 0;
                this.contractMultiplier_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearContractMultiplier() {
            this.contractMultiplierCase_ = 0;
            this.contractMultiplier_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.StockEntityOuterClass$1, reason: invalid class name */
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
