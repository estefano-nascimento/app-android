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
import rico.com.br.library.model.TradeEntityOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class TradesPublicationOuterClass {

    public interface TradesPublicationOrBuilder extends MessageLiteOrBuilder {
    }

    private TradesPublicationOuterClass() {
    }

    public static final class TradesPublication extends GeneratedMessageLite<TradesPublication, Builder> implements TradesPublicationOrBuilder {
        private static final TradesPublication DEFAULT_INSTANCE;
        private static volatile Parser<TradesPublication> PARSER = null;
        public static final int STOCK_FIELD_NUMBER = 1;
        public static final int TRADE_FIELD_NUMBER = 2;
        private String stock_ = "";
        private TradeEntityOuterClass.TradeEntity trade_;

        private TradesPublication() {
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

        public final TradeEntityOuterClass.TradeEntity getTrade() {
            TradeEntityOuterClass.TradeEntity tradeEntity = this.trade_;
            return tradeEntity == null ? TradeEntityOuterClass.TradeEntity.getDefaultInstance() : tradeEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTrade(TradeEntityOuterClass.TradeEntity tradeEntity) {
            this.trade_ = tradeEntity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTrade(TradeEntityOuterClass.TradeEntity tradeEntity) {
            TradeEntityOuterClass.TradeEntity tradeEntity2 = this.trade_;
            if (tradeEntity2 == null || tradeEntity2 == TradeEntityOuterClass.TradeEntity.getDefaultInstance()) {
                this.trade_ = tradeEntity;
            } else {
                this.trade_ = TradeEntityOuterClass.TradeEntity.newBuilder(this.trade_).mergeFrom(tradeEntity).buildPartial();
            }
        }

        public static TradesPublication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static TradesPublication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static TradesPublication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TradesPublication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static TradesPublication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TradesPublication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static TradesPublication parseFrom(InputStream inputStream) throws IOException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradesPublication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradesPublication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TradesPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradesPublication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesPublication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradesPublication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static TradesPublication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesPublication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(TradesPublication tradesPublication) {
            return DEFAULT_INSTANCE.createBuilder(tradesPublication);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<TradesPublication, Builder> implements TradesPublicationOrBuilder {
            private Builder() {
                super(TradesPublication.DEFAULT_INSTANCE);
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
                    return new TradesPublication();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"stock_", "trade_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TradesPublication> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (TradesPublication.class) {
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
            TradesPublication tradesPublication = new TradesPublication();
            DEFAULT_INSTANCE = tradesPublication;
            GeneratedMessageLite.registerDefaultInstance(TradesPublication.class, tradesPublication);
        }

        public static Parser<TradesPublication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasTrade() {
            return this.trade_ != null;
        }

        public final String getStock() {
            return this.stock_;
        }

        public static TradesPublication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTrade() {
            this.trade_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.TradesPublicationOuterClass$1, reason: invalid class name */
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
