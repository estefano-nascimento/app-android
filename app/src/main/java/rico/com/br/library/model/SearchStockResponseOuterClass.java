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
import rico.com.br.library.model.StockSummaryOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class SearchStockResponseOuterClass {

    public interface SearchStockResponseOrBuilder extends MessageLiteOrBuilder {
    }

    private SearchStockResponseOuterClass() {
    }

    public static final class SearchStockResponse extends GeneratedMessageLite<SearchStockResponse, Builder> implements SearchStockResponseOrBuilder {
        public static final int CURRENTPAGE_FIELD_NUMBER = 2;
        private static final SearchStockResponse DEFAULT_INSTANCE;
        public static final int NUMBEROFPAGES_FIELD_NUMBER = 3;
        private static volatile Parser<SearchStockResponse> PARSER = null;
        public static final int STOCKS_FIELD_NUMBER = 1;
        private int currentPage_;
        private int numberOfPages_;
        private Internal.ProtobufList<StockSummaryOuterClass.StockSummary> stocks_ = emptyProtobufList();

        private SearchStockResponse() {
        }

        public final int getStocksCount() {
            return this.stocks_.size();
        }

        public final StockSummaryOuterClass.StockSummary getStocks(int i) {
            return this.stocks_.get(i);
        }

        public final StockSummaryOuterClass.StockSummaryOrBuilder getStocksOrBuilder(int i) {
            return this.stocks_.get(i);
        }

        private void ensureStocksIsMutable() {
            Internal.ProtobufList<StockSummaryOuterClass.StockSummary> protobufList = this.stocks_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.stocks_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStocks(int i, StockSummaryOuterClass.StockSummary stockSummary) {
            ensureStocksIsMutable();
            this.stocks_.set(i, stockSummary);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStocks(StockSummaryOuterClass.StockSummary stockSummary) {
            ensureStocksIsMutable();
            this.stocks_.add(stockSummary);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addStocks(int i, StockSummaryOuterClass.StockSummary stockSummary) {
            ensureStocksIsMutable();
            this.stocks_.add(i, stockSummary);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllStocks(Iterable<? extends StockSummaryOuterClass.StockSummary> iterable) {
            ensureStocksIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.stocks_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStocks() {
            this.stocks_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeStocks(int i) {
            ensureStocksIsMutable();
            this.stocks_.remove(i);
        }

        public static SearchStockResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SearchStockResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SearchStockResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SearchStockResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SearchStockResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SearchStockResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SearchStockResponse parseFrom(InputStream inputStream) throws IOException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SearchStockResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SearchStockResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SearchStockResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SearchStockResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SearchStockResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SearchStockResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SearchStockResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SearchStockResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SearchStockResponse searchStockResponse) {
            return DEFAULT_INSTANCE.createBuilder(searchStockResponse);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SearchStockResponse, Builder> implements SearchStockResponseOrBuilder {
            private Builder() {
                super(SearchStockResponse.DEFAULT_INSTANCE);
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
                    return new SearchStockResponse();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002\u0004\u0003\u0004", new Object[]{"stocks_", StockSummaryOuterClass.StockSummary.class, "currentPage_", "numberOfPages_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SearchStockResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SearchStockResponse.class) {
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
            SearchStockResponse searchStockResponse = new SearchStockResponse();
            DEFAULT_INSTANCE = searchStockResponse;
            GeneratedMessageLite.registerDefaultInstance(SearchStockResponse.class, searchStockResponse);
        }

        public static Parser<SearchStockResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final List<? extends StockSummaryOuterClass.StockSummaryOrBuilder> getStocksOrBuilderList() {
            return this.stocks_;
        }

        public final List<StockSummaryOuterClass.StockSummary> getStocksList() {
            return this.stocks_;
        }

        public final int getNumberOfPages() {
            return this.numberOfPages_;
        }

        public final int getCurrentPage() {
            return this.currentPage_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumberOfPages(int i) {
            this.numberOfPages_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCurrentPage(int i) {
            this.currentPage_ = i;
        }

        public static SearchStockResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumberOfPages() {
            this.numberOfPages_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCurrentPage() {
            this.currentPage_ = 0;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.SearchStockResponseOuterClass$1, reason: invalid class name */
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
