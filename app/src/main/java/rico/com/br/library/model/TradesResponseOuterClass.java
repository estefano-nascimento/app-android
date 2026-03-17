package rico.com.br.library.model;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import rico.com.br.library.model.SymbolsExchangeKeyPairOuterClass;
import rico.com.br.library.model.TradeEntityKeyPairOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class TradesResponseOuterClass {

    public interface TradesResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private TradesResponseOuterClass() {
    }

    public static final class TradesResponse extends GeneratedMessageLite<TradesResponse, Builder> implements TradesResponseOrBuilder {
        private static final TradesResponse DEFAULT_INSTANCE;
        public static final int LASTFRAGMENT_FIELD_NUMBER = 2;
        private static volatile Parser<TradesResponse> PARSER = null;
        public static final int SYMBOLSEXCHANGE_FIELD_NUMBER = 3;
        public static final int TRADES_FIELD_NUMBER = 1;
        private boolean lastFragment_;
        private Internal.ProtobufList<TradeEntityKeyPairOuterClass.TradeEntityKeyPair> trades_ = emptyProtobufList();
        private Internal.ProtobufList<SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair> symbolsExchange_ = emptyProtobufList();

        private TradesResponse() {
        }

        public final int getTradesCount() {
            return this.trades_.size();
        }

        public final TradeEntityKeyPairOuterClass.TradeEntityKeyPair getTrades(int i) {
            return this.trades_.get(i);
        }

        public final TradeEntityKeyPairOuterClass.TradeEntityKeyPairOrBuilder getTradesOrBuilder(int i) {
            return this.trades_.get(i);
        }

        private void ensureTradesIsMutable() {
            Internal.ProtobufList<TradeEntityKeyPairOuterClass.TradeEntityKeyPair> protobufList = this.trades_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.trades_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTrades(int i, TradeEntityKeyPairOuterClass.TradeEntityKeyPair tradeEntityKeyPair) {
            ensureTradesIsMutable();
            this.trades_.set(i, tradeEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addTrades(TradeEntityKeyPairOuterClass.TradeEntityKeyPair tradeEntityKeyPair) {
            ensureTradesIsMutable();
            this.trades_.add(tradeEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addTrades(int i, TradeEntityKeyPairOuterClass.TradeEntityKeyPair tradeEntityKeyPair) {
            ensureTradesIsMutable();
            this.trades_.add(i, tradeEntityKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllTrades(Iterable<? extends TradeEntityKeyPairOuterClass.TradeEntityKeyPair> iterable) {
            ensureTradesIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.trades_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTrades() {
            this.trades_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeTrades(int i) {
            ensureTradesIsMutable();
            this.trades_.remove(i);
        }

        public final int getSymbolsExchangeCount() {
            return this.symbolsExchange_.size();
        }

        public final SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair getSymbolsExchange(int i) {
            return this.symbolsExchange_.get(i);
        }

        public final SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPairOrBuilder getSymbolsExchangeOrBuilder(int i) {
            return this.symbolsExchange_.get(i);
        }

        private void ensureSymbolsExchangeIsMutable() {
            Internal.ProtobufList<SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair> protobufList = this.symbolsExchange_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.symbolsExchange_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSymbolsExchange(int i, SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair symbolsExchangeKeyPair) {
            ensureSymbolsExchangeIsMutable();
            this.symbolsExchange_.set(i, symbolsExchangeKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addSymbolsExchange(SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair symbolsExchangeKeyPair) {
            ensureSymbolsExchangeIsMutable();
            this.symbolsExchange_.add(symbolsExchangeKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addSymbolsExchange(int i, SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair symbolsExchangeKeyPair) {
            ensureSymbolsExchangeIsMutable();
            this.symbolsExchange_.add(i, symbolsExchangeKeyPair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSymbolsExchange(Iterable<? extends SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair> iterable) {
            ensureSymbolsExchangeIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.symbolsExchange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSymbolsExchange() {
            this.symbolsExchange_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeSymbolsExchange(int i) {
            ensureSymbolsExchangeIsMutable();
            this.symbolsExchange_.remove(i);
        }

        public static TradesResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static TradesResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static TradesResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TradesResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static TradesResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TradesResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static TradesResponse parseFrom(InputStream inputStream) throws IOException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradesResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradesResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TradesResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TradesResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TradesResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static TradesResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TradesResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(TradesResponse tradesResponse) {
            return DEFAULT_INSTANCE.createBuilder(tradesResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<TradesResponse, Builder> implements TradesResponseOrBuilder {
            private Builder() {
                super(TradesResponse.DEFAULT_INSTANCE);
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
                    return new TradesResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u0007\u0003\u001b", new Object[]{"trades_", TradeEntityKeyPairOuterClass.TradeEntityKeyPair.class, "lastFragment_", "symbolsExchange_", SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TradesResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (TradesResponse.class) {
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
            TradesResponse tradesResponse = new TradesResponse();
            DEFAULT_INSTANCE = tradesResponse;
            GeneratedMessageLite.registerDefaultInstance(TradesResponse.class, tradesResponse);
        }

        public static Parser<TradesResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends TradeEntityKeyPairOuterClass.TradeEntityKeyPairOrBuilder> getTradesOrBuilderList() {
            return this.trades_;
        }

        public final List<TradeEntityKeyPairOuterClass.TradeEntityKeyPair> getTradesList() {
            return this.trades_;
        }

        public final List<? extends SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPairOrBuilder> getSymbolsExchangeOrBuilderList() {
            return this.symbolsExchange_;
        }

        public final List<SymbolsExchangeKeyPairOuterClass.SymbolsExchangeKeyPair> getSymbolsExchangeList() {
            return this.symbolsExchange_;
        }

        public final boolean getLastFragment() {
            return this.lastFragment_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLastFragment(boolean z) {
            this.lastFragment_ = z;
        }

        public static TradesResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLastFragment() {
            this.lastFragment_ = false;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.TradesResponseOuterClass$1, reason: invalid class name */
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
