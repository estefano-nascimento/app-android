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

/* JADX INFO: loaded from: classes5.dex */
public final class CustodyEntityOuterClass {

    /* JADX INFO: loaded from: classes6.dex */
    public interface CustodyEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private CustodyEntityOuterClass() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class CustodyEntity extends GeneratedMessageLite<CustodyEntity, Builder> implements CustodyEntityOrBuilder {
        public static final int AVAILABLEQUANTITY_FIELD_NUMBER = 11;
        public static final int AVERAGE_FIELD_NUMBER = 9;
        public static final int BTCQUANTITY_FIELD_NUMBER = 12;
        public static final int CLIENTCODE_FIELD_NUMBER = 1;
        private static final CustodyEntity DEFAULT_INSTANCE;
        public static final int EXCHANGE_FIELD_NUMBER = 3;
        public static final int GAINLOSSPROJECTED_FIELD_NUMBER = 8;
        public static final int GAINLOSSREPORTED_FIELD_NUMBER = 7;
        public static final int GAINLOSS_FIELD_NUMBER = 6;
        public static final int MODULE_FIELD_NUMBER = 4;
        public static final int OPENINGQUANTITY_FIELD_NUMBER = 10;
        private static volatile Parser<CustodyEntity> PARSER = null;
        public static final int PROJECTEDQUANTITY_FIELD_NUMBER = 14;
        public static final int QUANTITY_FIELD_NUMBER = 5;
        public static final int STOCK_FIELD_NUMBER = 2;
        public static final int TOTALQUANTITY_FIELD_NUMBER = 13;
        private long availableQuantity_;
        private double average_;
        private double bTCQuantity_;
        private int clientCode_;
        private int exchange_;
        private double gainLossProjected_;
        private double gainLossReported_;
        private double gainLoss_;
        private int module_;
        private double openingQuantity_;
        private double projectedQuantity_;
        private double quantity_;
        private String stock_ = "";
        private double totalQuantity_;

        private CustodyEntity() {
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

        public static CustodyEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static CustodyEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CustodyEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CustodyEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CustodyEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CustodyEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CustodyEntity parseFrom(InputStream inputStream) throws IOException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CustodyEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CustodyEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CustodyEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CustodyEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CustodyEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CustodyEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CustodyEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CustodyEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(CustodyEntity custodyEntity) {
            return DEFAULT_INSTANCE.createBuilder(custodyEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<CustodyEntity, Builder> implements CustodyEntityOrBuilder {
            private Builder() {
                super(CustodyEntity.DEFAULT_INSTANCE);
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
                    return new CustodyEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0000\u0000\u0001\u0006\u0002Ȉ\u0003\u0004\u0004\u0004\u0005\u0000\u0006\u0000\u0007\u0000\b\u0000\t\u0000\n\u0000\u000b\u0005\f\u0000\r\u0000\u000e\u0000", new Object[]{"clientCode_", "stock_", "exchange_", "module_", "quantity_", "gainLoss_", "gainLossReported_", "gainLossProjected_", "average_", "openingQuantity_", "availableQuantity_", "bTCQuantity_", "totalQuantity_", "projectedQuantity_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CustodyEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CustodyEntity.class) {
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
            CustodyEntity custodyEntity = new CustodyEntity();
            DEFAULT_INSTANCE = custodyEntity;
            GeneratedMessageLite.registerDefaultInstance(CustodyEntity.class, custodyEntity);
        }

        public static Parser<CustodyEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final double getTotalQuantity() {
            return this.totalQuantity_;
        }

        public final String getStock() {
            return this.stock_;
        }

        public final double getQuantity() {
            return this.quantity_;
        }

        public final double getProjectedQuantity() {
            return this.projectedQuantity_;
        }

        public final double getOpeningQuantity() {
            return this.openingQuantity_;
        }

        public final int getModule() {
            return this.module_;
        }

        public final double getGainLossReported() {
            return this.gainLossReported_;
        }

        public final double getGainLossProjected() {
            return this.gainLossProjected_;
        }

        public final double getGainLoss() {
            return this.gainLoss_;
        }

        public final int getExchange() {
            return this.exchange_;
        }

        public final int getClientCode() {
            return this.clientCode_;
        }

        public final double getBTCQuantity() {
            return this.bTCQuantity_;
        }

        public final double getAverage() {
            return this.average_;
        }

        public final long getAvailableQuantity() {
            return this.availableQuantity_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalQuantity(double d) {
            this.totalQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuantity(double d) {
            this.quantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProjectedQuantity(double d) {
            this.projectedQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOpeningQuantity(double d) {
            this.openingQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModule(int i) {
            this.module_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGainLossReported(double d) {
            this.gainLossReported_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGainLossProjected(double d) {
            this.gainLossProjected_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGainLoss(double d) {
            this.gainLoss_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExchange(int i) {
            this.exchange_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientCode(int i) {
            this.clientCode_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBTCQuantity(double d) {
            this.bTCQuantity_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAverage(double d) {
            this.average_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvailableQuantity(long j) {
            this.availableQuantity_ = j;
        }

        public static CustodyEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTotalQuantity() {
            this.totalQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuantity() {
            this.quantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProjectedQuantity() {
            this.projectedQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOpeningQuantity() {
            this.openingQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModule() {
            this.module_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGainLossReported() {
            this.gainLossReported_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGainLossProjected() {
            this.gainLossProjected_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGainLoss() {
            this.gainLoss_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExchange() {
            this.exchange_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClientCode() {
            this.clientCode_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBTCQuantity() {
            this.bTCQuantity_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAverage() {
            this.average_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAvailableQuantity() {
            this.availableQuantity_ = 0L;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.CustodyEntityOuterClass$1, reason: invalid class name */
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
