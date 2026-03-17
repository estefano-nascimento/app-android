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
import rico.com.br.library.model.AuthUrlResponseOuterClass;
import rico.com.br.library.model.CancelOrderResponseOuterClass;
import rico.com.br.library.model.ChangeOrderResponseOuterClass;
import rico.com.br.library.model.FactorStressResponseOuterClass;
import rico.com.br.library.model.GenioSimulateResponseOuterClass;
import rico.com.br.library.model.HandShakeResponseOuterClass;
import rico.com.br.library.model.ListClientsResponseOuterClass;
import rico.com.br.library.model.ListCustodyMainResponseOuterClass;
import rico.com.br.library.model.ListLimitResponseOuterClass;
import rico.com.br.library.model.ListOrdersResponseOuterClass;
import rico.com.br.library.model.OfferBookResponseOuterClass;
import rico.com.br.library.model.OrderResponseOuterClass;
import rico.com.br.library.model.PushConfirmationResponseOuterClass;
import rico.com.br.library.model.QuoteResponseOuterClass;
import rico.com.br.library.model.SearchStockResponseOuterClass;
import rico.com.br.library.model.SecurityListResponseOuterClass;
import rico.com.br.library.model.SubscriberResponseOuterClass;
import rico.com.br.library.model.TradesResponseOuterClass;
import rico.com.br.library.model.WatchDogResponseOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class ResponseBaseOuterClass {

    public interface ResponseBaseOrBuilder extends MessageLiteOrBuilder {
    }

    private ResponseBaseOuterClass() {
    }

    public static final class ResponseBase extends GeneratedMessageLite<ResponseBase, Builder> implements ResponseBaseOrBuilder {
        public static final int AUTHURLRESPONSE_FIELD_NUMBER = 1018;
        public static final int CANCELORDERRESPONSE_FIELD_NUMBER = 1001;
        public static final int CHANGEORDERRESPONSE_FIELD_NUMBER = 1006;
        public static final int CODEMSG_FIELD_NUMBER = 3;
        public static final int CODE_FIELD_NUMBER = 2;
        private static final ResponseBase DEFAULT_INSTANCE;
        public static final int FACTORSTRESSRESPONSE_FIELD_NUMBER = 1027;
        public static final int GENIOSIMULATERESPONSE_FIELD_NUMBER = 1067;
        public static final int HANDSHAKERESPONSE_FIELD_NUMBER = 1013;
        public static final int ISLASTPIECE_FIELD_NUMBER = 5;
        public static final int LISTCLIENTSRESPONSE_FIELD_NUMBER = 1024;
        public static final int LISTCUSTODYMAINRESPONSE_FIELD_NUMBER = 1011;
        public static final int LISTLIMITRESPONSE_FIELD_NUMBER = 1014;
        public static final int LISTORDERSRESPONSE_FIELD_NUMBER = 1002;
        public static final int OFFERBOOKRESPONSE_FIELD_NUMBER = 1007;
        public static final int ORDERRESPONSE_FIELD_NUMBER = 1010;
        private static volatile Parser<ResponseBase> PARSER = null;
        public static final int PIECE_FIELD_NUMBER = 4;
        public static final int PUSHCONFIRMATIONRESPONSE_FIELD_NUMBER = 1065;
        public static final int QUOTERESPONSE_FIELD_NUMBER = 1012;
        public static final int REQUESTID_FIELD_NUMBER = 1;
        public static final int SEARCHSTOCKRESPONSE_FIELD_NUMBER = 1025;
        public static final int SECURITYLISTRESPONSE_FIELD_NUMBER = 1015;
        public static final int SUBSCRIBERRESPONSE_FIELD_NUMBER = 1020;
        public static final int TRADESRESPONSE_FIELD_NUMBER = 1017;
        public static final int WATCHDOGRESPONSE_FIELD_NUMBER = 1038;
        private AuthUrlResponseOuterClass.AuthUrlResponse authUrlResponse_;
        private CancelOrderResponseOuterClass.CancelOrderResponse cancelOrderResponse_;
        private ChangeOrderResponseOuterClass.ChangeOrderResponse changeOrderResponse_;
        private String codeMsg_ = "";
        private int code_;
        private FactorStressResponseOuterClass.FactorStressResponse factorStressResponse_;
        private GenioSimulateResponseOuterClass.GenioSimulateResponse genioSimulateResponse_;
        private HandShakeResponseOuterClass.HandShakeResponse handShakeResponse_;
        private boolean isLastPiece_;
        private ListClientsResponseOuterClass.ListClientsResponse listClientsResponse_;
        private ListCustodyMainResponseOuterClass.ListCustodyMainResponse listCustodyMainResponse_;
        private ListLimitResponseOuterClass.ListLimitResponse listLimitResponse_;
        private ListOrdersResponseOuterClass.ListOrdersResponse listOrdersResponse_;
        private OfferBookResponseOuterClass.OfferBookResponse offerBookResponse_;
        private OrderResponseOuterClass.OrderResponse orderResponse_;
        private int piece_;
        private PushConfirmationResponseOuterClass.PushConfirmationResponse pushConfirmationResponse_;
        private QuoteResponseOuterClass.QuoteResponse quoteResponse_;
        private int requestId_;
        private SearchStockResponseOuterClass.SearchStockResponse searchStockResponse_;
        private SecurityListResponseOuterClass.SecurityListResponse securityListResponse_;
        private SubscriberResponseOuterClass.SubscriberResponse subscriberResponse_;
        private TradesResponseOuterClass.TradesResponse tradesResponse_;
        private WatchDogResponseOuterClass.WatchDogResponse watchDogResponse_;

        private ResponseBase() {
        }

        public final ByteString getCodeMsgBytes() {
            return ByteString.copyFromUtf8(this.codeMsg_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCodeMsg(String str) {
            this.codeMsg_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCodeMsg() {
            this.codeMsg_ = getDefaultInstance().getCodeMsg();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCodeMsgBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.codeMsg_ = byteString.toStringUtf8();
        }

        public final AuthUrlResponseOuterClass.AuthUrlResponse getAuthUrlResponse() {
            AuthUrlResponseOuterClass.AuthUrlResponse authUrlResponse = this.authUrlResponse_;
            return authUrlResponse == null ? AuthUrlResponseOuterClass.AuthUrlResponse.getDefaultInstance() : authUrlResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAuthUrlResponse(AuthUrlResponseOuterClass.AuthUrlResponse authUrlResponse) {
            this.authUrlResponse_ = authUrlResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAuthUrlResponse(AuthUrlResponseOuterClass.AuthUrlResponse authUrlResponse) {
            AuthUrlResponseOuterClass.AuthUrlResponse authUrlResponse2 = this.authUrlResponse_;
            if (authUrlResponse2 == null || authUrlResponse2 == AuthUrlResponseOuterClass.AuthUrlResponse.getDefaultInstance()) {
                this.authUrlResponse_ = authUrlResponse;
            } else {
                this.authUrlResponse_ = AuthUrlResponseOuterClass.AuthUrlResponse.newBuilder(this.authUrlResponse_).mergeFrom(authUrlResponse).buildPartial();
            }
        }

        public final HandShakeResponseOuterClass.HandShakeResponse getHandShakeResponse() {
            HandShakeResponseOuterClass.HandShakeResponse handShakeResponse = this.handShakeResponse_;
            return handShakeResponse == null ? HandShakeResponseOuterClass.HandShakeResponse.getDefaultInstance() : handShakeResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandShakeResponse(HandShakeResponseOuterClass.HandShakeResponse handShakeResponse) {
            this.handShakeResponse_ = handShakeResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHandShakeResponse(HandShakeResponseOuterClass.HandShakeResponse handShakeResponse) {
            HandShakeResponseOuterClass.HandShakeResponse handShakeResponse2 = this.handShakeResponse_;
            if (handShakeResponse2 == null || handShakeResponse2 == HandShakeResponseOuterClass.HandShakeResponse.getDefaultInstance()) {
                this.handShakeResponse_ = handShakeResponse;
            } else {
                this.handShakeResponse_ = HandShakeResponseOuterClass.HandShakeResponse.newBuilder(this.handShakeResponse_).mergeFrom(handShakeResponse).buildPartial();
            }
        }

        public final ListClientsResponseOuterClass.ListClientsResponse getListClientsResponse() {
            ListClientsResponseOuterClass.ListClientsResponse listClientsResponse = this.listClientsResponse_;
            return listClientsResponse == null ? ListClientsResponseOuterClass.ListClientsResponse.getDefaultInstance() : listClientsResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListClientsResponse(ListClientsResponseOuterClass.ListClientsResponse listClientsResponse) {
            this.listClientsResponse_ = listClientsResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListClientsResponse(ListClientsResponseOuterClass.ListClientsResponse listClientsResponse) {
            ListClientsResponseOuterClass.ListClientsResponse listClientsResponse2 = this.listClientsResponse_;
            if (listClientsResponse2 == null || listClientsResponse2 == ListClientsResponseOuterClass.ListClientsResponse.getDefaultInstance()) {
                this.listClientsResponse_ = listClientsResponse;
            } else {
                this.listClientsResponse_ = ListClientsResponseOuterClass.ListClientsResponse.newBuilder(this.listClientsResponse_).mergeFrom(listClientsResponse).buildPartial();
            }
        }

        public final QuoteResponseOuterClass.QuoteResponse getQuoteResponse() {
            QuoteResponseOuterClass.QuoteResponse quoteResponse = this.quoteResponse_;
            return quoteResponse == null ? QuoteResponseOuterClass.QuoteResponse.getDefaultInstance() : quoteResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuoteResponse(QuoteResponseOuterClass.QuoteResponse quoteResponse) {
            this.quoteResponse_ = quoteResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeQuoteResponse(QuoteResponseOuterClass.QuoteResponse quoteResponse) {
            QuoteResponseOuterClass.QuoteResponse quoteResponse2 = this.quoteResponse_;
            if (quoteResponse2 == null || quoteResponse2 == QuoteResponseOuterClass.QuoteResponse.getDefaultInstance()) {
                this.quoteResponse_ = quoteResponse;
            } else {
                this.quoteResponse_ = QuoteResponseOuterClass.QuoteResponse.newBuilder(this.quoteResponse_).mergeFrom(quoteResponse).buildPartial();
            }
        }

        public final ListLimitResponseOuterClass.ListLimitResponse getListLimitResponse() {
            ListLimitResponseOuterClass.ListLimitResponse listLimitResponse = this.listLimitResponse_;
            return listLimitResponse == null ? ListLimitResponseOuterClass.ListLimitResponse.getDefaultInstance() : listLimitResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListLimitResponse(ListLimitResponseOuterClass.ListLimitResponse listLimitResponse) {
            this.listLimitResponse_ = listLimitResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListLimitResponse(ListLimitResponseOuterClass.ListLimitResponse listLimitResponse) {
            ListLimitResponseOuterClass.ListLimitResponse listLimitResponse2 = this.listLimitResponse_;
            if (listLimitResponse2 == null || listLimitResponse2 == ListLimitResponseOuterClass.ListLimitResponse.getDefaultInstance()) {
                this.listLimitResponse_ = listLimitResponse;
            } else {
                this.listLimitResponse_ = ListLimitResponseOuterClass.ListLimitResponse.newBuilder(this.listLimitResponse_).mergeFrom(listLimitResponse).buildPartial();
            }
        }

        public final SearchStockResponseOuterClass.SearchStockResponse getSearchStockResponse() {
            SearchStockResponseOuterClass.SearchStockResponse searchStockResponse = this.searchStockResponse_;
            return searchStockResponse == null ? SearchStockResponseOuterClass.SearchStockResponse.getDefaultInstance() : searchStockResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSearchStockResponse(SearchStockResponseOuterClass.SearchStockResponse searchStockResponse) {
            this.searchStockResponse_ = searchStockResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSearchStockResponse(SearchStockResponseOuterClass.SearchStockResponse searchStockResponse) {
            SearchStockResponseOuterClass.SearchStockResponse searchStockResponse2 = this.searchStockResponse_;
            if (searchStockResponse2 == null || searchStockResponse2 == SearchStockResponseOuterClass.SearchStockResponse.getDefaultInstance()) {
                this.searchStockResponse_ = searchStockResponse;
            } else {
                this.searchStockResponse_ = SearchStockResponseOuterClass.SearchStockResponse.newBuilder(this.searchStockResponse_).mergeFrom(searchStockResponse).buildPartial();
            }
        }

        public final SubscriberResponseOuterClass.SubscriberResponse getSubscriberResponse() {
            SubscriberResponseOuterClass.SubscriberResponse subscriberResponse = this.subscriberResponse_;
            return subscriberResponse == null ? SubscriberResponseOuterClass.SubscriberResponse.getDefaultInstance() : subscriberResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubscriberResponse(SubscriberResponseOuterClass.SubscriberResponse subscriberResponse) {
            this.subscriberResponse_ = subscriberResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSubscriberResponse(SubscriberResponseOuterClass.SubscriberResponse subscriberResponse) {
            SubscriberResponseOuterClass.SubscriberResponse subscriberResponse2 = this.subscriberResponse_;
            if (subscriberResponse2 == null || subscriberResponse2 == SubscriberResponseOuterClass.SubscriberResponse.getDefaultInstance()) {
                this.subscriberResponse_ = subscriberResponse;
            } else {
                this.subscriberResponse_ = SubscriberResponseOuterClass.SubscriberResponse.newBuilder(this.subscriberResponse_).mergeFrom(subscriberResponse).buildPartial();
            }
        }

        public final WatchDogResponseOuterClass.WatchDogResponse getWatchDogResponse() {
            WatchDogResponseOuterClass.WatchDogResponse watchDogResponse = this.watchDogResponse_;
            return watchDogResponse == null ? WatchDogResponseOuterClass.WatchDogResponse.getDefaultInstance() : watchDogResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchDogResponse(WatchDogResponseOuterClass.WatchDogResponse watchDogResponse) {
            this.watchDogResponse_ = watchDogResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWatchDogResponse(WatchDogResponseOuterClass.WatchDogResponse watchDogResponse) {
            WatchDogResponseOuterClass.WatchDogResponse watchDogResponse2 = this.watchDogResponse_;
            if (watchDogResponse2 == null || watchDogResponse2 == WatchDogResponseOuterClass.WatchDogResponse.getDefaultInstance()) {
                this.watchDogResponse_ = watchDogResponse;
            } else {
                this.watchDogResponse_ = WatchDogResponseOuterClass.WatchDogResponse.newBuilder(this.watchDogResponse_).mergeFrom(watchDogResponse).buildPartial();
            }
        }

        public final TradesResponseOuterClass.TradesResponse getTradesResponse() {
            TradesResponseOuterClass.TradesResponse tradesResponse = this.tradesResponse_;
            return tradesResponse == null ? TradesResponseOuterClass.TradesResponse.getDefaultInstance() : tradesResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradesResponse(TradesResponseOuterClass.TradesResponse tradesResponse) {
            this.tradesResponse_ = tradesResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTradesResponse(TradesResponseOuterClass.TradesResponse tradesResponse) {
            TradesResponseOuterClass.TradesResponse tradesResponse2 = this.tradesResponse_;
            if (tradesResponse2 == null || tradesResponse2 == TradesResponseOuterClass.TradesResponse.getDefaultInstance()) {
                this.tradesResponse_ = tradesResponse;
            } else {
                this.tradesResponse_ = TradesResponseOuterClass.TradesResponse.newBuilder(this.tradesResponse_).mergeFrom(tradesResponse).buildPartial();
            }
        }

        public final SecurityListResponseOuterClass.SecurityListResponse getSecurityListResponse() {
            SecurityListResponseOuterClass.SecurityListResponse securityListResponse = this.securityListResponse_;
            return securityListResponse == null ? SecurityListResponseOuterClass.SecurityListResponse.getDefaultInstance() : securityListResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityListResponse(SecurityListResponseOuterClass.SecurityListResponse securityListResponse) {
            this.securityListResponse_ = securityListResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSecurityListResponse(SecurityListResponseOuterClass.SecurityListResponse securityListResponse) {
            SecurityListResponseOuterClass.SecurityListResponse securityListResponse2 = this.securityListResponse_;
            if (securityListResponse2 == null || securityListResponse2 == SecurityListResponseOuterClass.SecurityListResponse.getDefaultInstance()) {
                this.securityListResponse_ = securityListResponse;
            } else {
                this.securityListResponse_ = SecurityListResponseOuterClass.SecurityListResponse.newBuilder(this.securityListResponse_).mergeFrom(securityListResponse).buildPartial();
            }
        }

        public final OfferBookResponseOuterClass.OfferBookResponse getOfferBookResponse() {
            OfferBookResponseOuterClass.OfferBookResponse offerBookResponse = this.offerBookResponse_;
            return offerBookResponse == null ? OfferBookResponseOuterClass.OfferBookResponse.getDefaultInstance() : offerBookResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOfferBookResponse(OfferBookResponseOuterClass.OfferBookResponse offerBookResponse) {
            this.offerBookResponse_ = offerBookResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOfferBookResponse(OfferBookResponseOuterClass.OfferBookResponse offerBookResponse) {
            OfferBookResponseOuterClass.OfferBookResponse offerBookResponse2 = this.offerBookResponse_;
            if (offerBookResponse2 == null || offerBookResponse2 == OfferBookResponseOuterClass.OfferBookResponse.getDefaultInstance()) {
                this.offerBookResponse_ = offerBookResponse;
            } else {
                this.offerBookResponse_ = OfferBookResponseOuterClass.OfferBookResponse.newBuilder(this.offerBookResponse_).mergeFrom(offerBookResponse).buildPartial();
            }
        }

        public final OrderResponseOuterClass.OrderResponse getOrderResponse() {
            OrderResponseOuterClass.OrderResponse orderResponse = this.orderResponse_;
            return orderResponse == null ? OrderResponseOuterClass.OrderResponse.getDefaultInstance() : orderResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderResponse(OrderResponseOuterClass.OrderResponse orderResponse) {
            this.orderResponse_ = orderResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOrderResponse(OrderResponseOuterClass.OrderResponse orderResponse) {
            OrderResponseOuterClass.OrderResponse orderResponse2 = this.orderResponse_;
            if (orderResponse2 == null || orderResponse2 == OrderResponseOuterClass.OrderResponse.getDefaultInstance()) {
                this.orderResponse_ = orderResponse;
            } else {
                this.orderResponse_ = OrderResponseOuterClass.OrderResponse.newBuilder(this.orderResponse_).mergeFrom(orderResponse).buildPartial();
            }
        }

        public final ListOrdersResponseOuterClass.ListOrdersResponse getListOrdersResponse() {
            ListOrdersResponseOuterClass.ListOrdersResponse listOrdersResponse = this.listOrdersResponse_;
            return listOrdersResponse == null ? ListOrdersResponseOuterClass.ListOrdersResponse.getDefaultInstance() : listOrdersResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListOrdersResponse(ListOrdersResponseOuterClass.ListOrdersResponse listOrdersResponse) {
            this.listOrdersResponse_ = listOrdersResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListOrdersResponse(ListOrdersResponseOuterClass.ListOrdersResponse listOrdersResponse) {
            ListOrdersResponseOuterClass.ListOrdersResponse listOrdersResponse2 = this.listOrdersResponse_;
            if (listOrdersResponse2 == null || listOrdersResponse2 == ListOrdersResponseOuterClass.ListOrdersResponse.getDefaultInstance()) {
                this.listOrdersResponse_ = listOrdersResponse;
            } else {
                this.listOrdersResponse_ = ListOrdersResponseOuterClass.ListOrdersResponse.newBuilder(this.listOrdersResponse_).mergeFrom(listOrdersResponse).buildPartial();
            }
        }

        public final CancelOrderResponseOuterClass.CancelOrderResponse getCancelOrderResponse() {
            CancelOrderResponseOuterClass.CancelOrderResponse cancelOrderResponse = this.cancelOrderResponse_;
            return cancelOrderResponse == null ? CancelOrderResponseOuterClass.CancelOrderResponse.getDefaultInstance() : cancelOrderResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCancelOrderResponse(CancelOrderResponseOuterClass.CancelOrderResponse cancelOrderResponse) {
            this.cancelOrderResponse_ = cancelOrderResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCancelOrderResponse(CancelOrderResponseOuterClass.CancelOrderResponse cancelOrderResponse) {
            CancelOrderResponseOuterClass.CancelOrderResponse cancelOrderResponse2 = this.cancelOrderResponse_;
            if (cancelOrderResponse2 == null || cancelOrderResponse2 == CancelOrderResponseOuterClass.CancelOrderResponse.getDefaultInstance()) {
                this.cancelOrderResponse_ = cancelOrderResponse;
            } else {
                this.cancelOrderResponse_ = CancelOrderResponseOuterClass.CancelOrderResponse.newBuilder(this.cancelOrderResponse_).mergeFrom(cancelOrderResponse).buildPartial();
            }
        }

        public final ListCustodyMainResponseOuterClass.ListCustodyMainResponse getListCustodyMainResponse() {
            ListCustodyMainResponseOuterClass.ListCustodyMainResponse listCustodyMainResponse = this.listCustodyMainResponse_;
            return listCustodyMainResponse == null ? ListCustodyMainResponseOuterClass.ListCustodyMainResponse.getDefaultInstance() : listCustodyMainResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListCustodyMainResponse(ListCustodyMainResponseOuterClass.ListCustodyMainResponse listCustodyMainResponse) {
            this.listCustodyMainResponse_ = listCustodyMainResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListCustodyMainResponse(ListCustodyMainResponseOuterClass.ListCustodyMainResponse listCustodyMainResponse) {
            ListCustodyMainResponseOuterClass.ListCustodyMainResponse listCustodyMainResponse2 = this.listCustodyMainResponse_;
            if (listCustodyMainResponse2 == null || listCustodyMainResponse2 == ListCustodyMainResponseOuterClass.ListCustodyMainResponse.getDefaultInstance()) {
                this.listCustodyMainResponse_ = listCustodyMainResponse;
            } else {
                this.listCustodyMainResponse_ = ListCustodyMainResponseOuterClass.ListCustodyMainResponse.newBuilder(this.listCustodyMainResponse_).mergeFrom(listCustodyMainResponse).buildPartial();
            }
        }

        public final FactorStressResponseOuterClass.FactorStressResponse getFactorStressResponse() {
            FactorStressResponseOuterClass.FactorStressResponse factorStressResponse = this.factorStressResponse_;
            return factorStressResponse == null ? FactorStressResponseOuterClass.FactorStressResponse.getDefaultInstance() : factorStressResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFactorStressResponse(FactorStressResponseOuterClass.FactorStressResponse factorStressResponse) {
            this.factorStressResponse_ = factorStressResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFactorStressResponse(FactorStressResponseOuterClass.FactorStressResponse factorStressResponse) {
            FactorStressResponseOuterClass.FactorStressResponse factorStressResponse2 = this.factorStressResponse_;
            if (factorStressResponse2 == null || factorStressResponse2 == FactorStressResponseOuterClass.FactorStressResponse.getDefaultInstance()) {
                this.factorStressResponse_ = factorStressResponse;
            } else {
                this.factorStressResponse_ = FactorStressResponseOuterClass.FactorStressResponse.newBuilder(this.factorStressResponse_).mergeFrom(factorStressResponse).buildPartial();
            }
        }

        public final ChangeOrderResponseOuterClass.ChangeOrderResponse getChangeOrderResponse() {
            ChangeOrderResponseOuterClass.ChangeOrderResponse changeOrderResponse = this.changeOrderResponse_;
            return changeOrderResponse == null ? ChangeOrderResponseOuterClass.ChangeOrderResponse.getDefaultInstance() : changeOrderResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChangeOrderResponse(ChangeOrderResponseOuterClass.ChangeOrderResponse changeOrderResponse) {
            this.changeOrderResponse_ = changeOrderResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeChangeOrderResponse(ChangeOrderResponseOuterClass.ChangeOrderResponse changeOrderResponse) {
            ChangeOrderResponseOuterClass.ChangeOrderResponse changeOrderResponse2 = this.changeOrderResponse_;
            if (changeOrderResponse2 == null || changeOrderResponse2 == ChangeOrderResponseOuterClass.ChangeOrderResponse.getDefaultInstance()) {
                this.changeOrderResponse_ = changeOrderResponse;
            } else {
                this.changeOrderResponse_ = ChangeOrderResponseOuterClass.ChangeOrderResponse.newBuilder(this.changeOrderResponse_).mergeFrom(changeOrderResponse).buildPartial();
            }
        }

        public final PushConfirmationResponseOuterClass.PushConfirmationResponse getPushConfirmationResponse() {
            PushConfirmationResponseOuterClass.PushConfirmationResponse pushConfirmationResponse = this.pushConfirmationResponse_;
            return pushConfirmationResponse == null ? PushConfirmationResponseOuterClass.PushConfirmationResponse.getDefaultInstance() : pushConfirmationResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPushConfirmationResponse(PushConfirmationResponseOuterClass.PushConfirmationResponse pushConfirmationResponse) {
            this.pushConfirmationResponse_ = pushConfirmationResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePushConfirmationResponse(PushConfirmationResponseOuterClass.PushConfirmationResponse pushConfirmationResponse) {
            PushConfirmationResponseOuterClass.PushConfirmationResponse pushConfirmationResponse2 = this.pushConfirmationResponse_;
            if (pushConfirmationResponse2 == null || pushConfirmationResponse2 == PushConfirmationResponseOuterClass.PushConfirmationResponse.getDefaultInstance()) {
                this.pushConfirmationResponse_ = pushConfirmationResponse;
            } else {
                this.pushConfirmationResponse_ = PushConfirmationResponseOuterClass.PushConfirmationResponse.newBuilder(this.pushConfirmationResponse_).mergeFrom(pushConfirmationResponse).buildPartial();
            }
        }

        public final GenioSimulateResponseOuterClass.GenioSimulateResponse getGenioSimulateResponse() {
            GenioSimulateResponseOuterClass.GenioSimulateResponse genioSimulateResponse = this.genioSimulateResponse_;
            return genioSimulateResponse == null ? GenioSimulateResponseOuterClass.GenioSimulateResponse.getDefaultInstance() : genioSimulateResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGenioSimulateResponse(GenioSimulateResponseOuterClass.GenioSimulateResponse genioSimulateResponse) {
            this.genioSimulateResponse_ = genioSimulateResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeGenioSimulateResponse(GenioSimulateResponseOuterClass.GenioSimulateResponse genioSimulateResponse) {
            GenioSimulateResponseOuterClass.GenioSimulateResponse genioSimulateResponse2 = this.genioSimulateResponse_;
            if (genioSimulateResponse2 == null || genioSimulateResponse2 == GenioSimulateResponseOuterClass.GenioSimulateResponse.getDefaultInstance()) {
                this.genioSimulateResponse_ = genioSimulateResponse;
            } else {
                this.genioSimulateResponse_ = GenioSimulateResponseOuterClass.GenioSimulateResponse.newBuilder(this.genioSimulateResponse_).mergeFrom(genioSimulateResponse).buildPartial();
            }
        }

        public static ResponseBase parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ResponseBase parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ResponseBase parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ResponseBase parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ResponseBase parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ResponseBase parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ResponseBase parseFrom(InputStream inputStream) throws IOException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseBase parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseBase parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ResponseBase) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseBase parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseBase) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseBase parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ResponseBase parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ResponseBase responseBase) {
            return DEFAULT_INSTANCE.createBuilder(responseBase);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ResponseBase, Builder> implements ResponseBaseOrBuilder {
            private Builder() {
                super(ResponseBase.DEFAULT_INSTANCE);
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
                    return new ResponseBase();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0018\u0000\u0000\u0001Ы\u0018\u0000\u0000\u0000\u0001\u0006\u0002\u0006\u0003Ȉ\u0004\u0004\u0005\u0007ϩ\tϪ\tϮ\tϯ\tϲ\tϳ\tϴ\tϵ\t϶\tϷ\tϹ\tϺ\tϼ\tЀ\tЁ\tЃ\tЎ\tЩ\tЫ\t", new Object[]{"requestId_", "code_", "codeMsg_", "piece_", "isLastPiece_", "cancelOrderResponse_", "listOrdersResponse_", "changeOrderResponse_", "offerBookResponse_", "orderResponse_", "listCustodyMainResponse_", "quoteResponse_", "handShakeResponse_", "listLimitResponse_", "securityListResponse_", "tradesResponse_", "authUrlResponse_", "subscriberResponse_", "listClientsResponse_", "searchStockResponse_", "factorStressResponse_", "watchDogResponse_", "pushConfirmationResponse_", "genioSimulateResponse_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ResponseBase> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ResponseBase.class) {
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
            ResponseBase responseBase = new ResponseBase();
            DEFAULT_INSTANCE = responseBase;
            GeneratedMessageLite.registerDefaultInstance(ResponseBase.class, responseBase);
        }

        public static Parser<ResponseBase> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasWatchDogResponse() {
            return this.watchDogResponse_ != null;
        }

        public final boolean hasTradesResponse() {
            return this.tradesResponse_ != null;
        }

        public final boolean hasSubscriberResponse() {
            return this.subscriberResponse_ != null;
        }

        public final boolean hasSecurityListResponse() {
            return this.securityListResponse_ != null;
        }

        public final boolean hasSearchStockResponse() {
            return this.searchStockResponse_ != null;
        }

        public final boolean hasQuoteResponse() {
            return this.quoteResponse_ != null;
        }

        public final boolean hasPushConfirmationResponse() {
            return this.pushConfirmationResponse_ != null;
        }

        public final boolean hasOrderResponse() {
            return this.orderResponse_ != null;
        }

        public final boolean hasOfferBookResponse() {
            return this.offerBookResponse_ != null;
        }

        public final boolean hasListOrdersResponse() {
            return this.listOrdersResponse_ != null;
        }

        public final boolean hasListLimitResponse() {
            return this.listLimitResponse_ != null;
        }

        public final boolean hasListCustodyMainResponse() {
            return this.listCustodyMainResponse_ != null;
        }

        public final boolean hasListClientsResponse() {
            return this.listClientsResponse_ != null;
        }

        public final boolean hasHandShakeResponse() {
            return this.handShakeResponse_ != null;
        }

        public final boolean hasGenioSimulateResponse() {
            return this.genioSimulateResponse_ != null;
        }

        public final boolean hasFactorStressResponse() {
            return this.factorStressResponse_ != null;
        }

        public final boolean hasChangeOrderResponse() {
            return this.changeOrderResponse_ != null;
        }

        public final boolean hasCancelOrderResponse() {
            return this.cancelOrderResponse_ != null;
        }

        public final boolean hasAuthUrlResponse() {
            return this.authUrlResponse_ != null;
        }

        public final int getRequestId() {
            return this.requestId_;
        }

        public final int getPiece() {
            return this.piece_;
        }

        public final boolean getIsLastPiece() {
            return this.isLastPiece_;
        }

        public final String getCodeMsg() {
            return this.codeMsg_;
        }

        public final int getCode() {
            return this.code_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestId(int i) {
            this.requestId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPiece(int i) {
            this.piece_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsLastPiece(boolean z) {
            this.isLastPiece_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        public static ResponseBase getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchDogResponse() {
            this.watchDogResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradesResponse() {
            this.tradesResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSubscriberResponse() {
            this.subscriberResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecurityListResponse() {
            this.securityListResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSearchStockResponse() {
            this.searchStockResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestId() {
            this.requestId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuoteResponse() {
            this.quoteResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPushConfirmationResponse() {
            this.pushConfirmationResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPiece() {
            this.piece_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrderResponse() {
            this.orderResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOfferBookResponse() {
            this.offerBookResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListOrdersResponse() {
            this.listOrdersResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListLimitResponse() {
            this.listLimitResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListCustodyMainResponse() {
            this.listCustodyMainResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListClientsResponse() {
            this.listClientsResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsLastPiece() {
            this.isLastPiece_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHandShakeResponse() {
            this.handShakeResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGenioSimulateResponse() {
            this.genioSimulateResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFactorStressResponse() {
            this.factorStressResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChangeOrderResponse() {
            this.changeOrderResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCancelOrderResponse() {
            this.cancelOrderResponse_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAuthUrlResponse() {
            this.authUrlResponse_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.ResponseBaseOuterClass$1, reason: invalid class name */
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
