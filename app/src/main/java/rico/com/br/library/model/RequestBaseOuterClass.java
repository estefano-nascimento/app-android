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
import rico.com.br.library.model.AuthUrlRequestOuterClass;
import rico.com.br.library.model.CancelOrderRequestOuterClass;
import rico.com.br.library.model.ChangeOrderRequestOuterClass;
import rico.com.br.library.model.FactorStressRequestOuterClass;
import rico.com.br.library.model.GenioSimulateRequestOuterClass;
import rico.com.br.library.model.HandShakeRequestOuterClass;
import rico.com.br.library.model.ListClientsRequestOuterClass;
import rico.com.br.library.model.ListCustodyRequestOuterClass;
import rico.com.br.library.model.ListLimitRequestOuterClass;
import rico.com.br.library.model.ListOrdersRequestOuterClass;
import rico.com.br.library.model.NewOrderRequestOuterClass;
import rico.com.br.library.model.OfferBookRequestOuterClass;
import rico.com.br.library.model.PushConfirmationRequestOuterClass;
import rico.com.br.library.model.QuoteRequestOuterClass;
import rico.com.br.library.model.ResetEverythingRequestOuterClass;
import rico.com.br.library.model.ReversePositionRequestOuterClass;
import rico.com.br.library.model.SearchStockRequestOuterClass;
import rico.com.br.library.model.SecurityListRequestOuterClass;
import rico.com.br.library.model.SubscriberRequestOuterClass;
import rico.com.br.library.model.TradesRequestOuterClass;
import rico.com.br.library.model.WatchDogRequestOuterClass;

/* JADX INFO: loaded from: classes6.dex */
public final class RequestBaseOuterClass {

    public interface RequestBaseOrBuilder extends MessageLiteOrBuilder {
    }

    private RequestBaseOuterClass() {
    }

    public static final class RequestBase extends GeneratedMessageLite<RequestBase, Builder> implements RequestBaseOrBuilder {
        public static final int AUTHURLREQUEST_FIELD_NUMBER = 1022;
        public static final int CANCELORDERSREQUEST_FIELD_NUMBER = 1004;
        public static final int CHANGEORDERREQUEST_FIELD_NUMBER = 1006;
        private static final RequestBase DEFAULT_INSTANCE;
        public static final int FACTORSTRESSREQUEST_FIELD_NUMBER = 1027;
        public static final int GENIOSIMULATEREQUEST_FIELD_NUMBER = 1068;
        public static final int HANDSHAKEREQUEST_FIELD_NUMBER = 1001;
        public static final int LISTCLIENTSREQUEST_FIELD_NUMBER = 1024;
        public static final int LISTCUSTODYREQUEST_FIELD_NUMBER = 1002;
        public static final int LISTLIMITREQUEST_FIELD_NUMBER = 1011;
        public static final int LISTORDERSREQUEST_FIELD_NUMBER = 1007;
        public static final int NEWORDERREQUEST_FIELD_NUMBER = 1012;
        public static final int OFFERBOOKREQUEST_FIELD_NUMBER = 1015;
        private static volatile Parser<RequestBase> PARSER = null;
        public static final int PUSHCONFIRMATIONREQUEST_FIELD_NUMBER = 1066;
        public static final int QUOTEREQUEST_FIELD_NUMBER = 1016;
        public static final int REQUESTID_FIELD_NUMBER = 1;
        public static final int RESETEVERYTHINGREQUEST_FIELD_NUMBER = 1017;
        public static final int REVERSEPOSITIONREQUEST_FIELD_NUMBER = 1018;
        public static final int SEARCHSTOCKREQUEST_FIELD_NUMBER = 1025;
        public static final int SECURITYLISTREQUEST_FIELD_NUMBER = 1008;
        public static final int STREAMABLE_FIELD_NUMBER = 4;
        public static final int SUBSCRIBERREQUEST_FIELD_NUMBER = 1019;
        public static final int TOKEN_FIELD_NUMBER = 2;
        public static final int TRADESREQUEST_FIELD_NUMBER = 1005;
        public static final int WATCHDOGREQUEST_FIELD_NUMBER = 1040;
        private AuthUrlRequestOuterClass.AuthUrlRequest authUrlRequest_;
        private CancelOrderRequestOuterClass.CancelOrderRequest cancelOrdersRequest_;
        private ChangeOrderRequestOuterClass.ChangeOrderRequest changeOrderRequest_;
        private FactorStressRequestOuterClass.FactorStressRequest factorStressRequest_;
        private GenioSimulateRequestOuterClass.GenioSimulateRequest genioSimulateRequest_;
        private HandShakeRequestOuterClass.HandShakeRequest handShakeRequest_;
        private ListClientsRequestOuterClass.ListClientsRequest listClientsRequest_;
        private ListCustodyRequestOuterClass.ListCustodyRequest listCustodyRequest_;
        private ListLimitRequestOuterClass.ListLimitRequest listLimitRequest_;
        private ListOrdersRequestOuterClass.ListOrdersRequest listOrdersRequest_;
        private NewOrderRequestOuterClass.NewOrderRequest newOrderRequest_;
        private OfferBookRequestOuterClass.OfferBookRequest offerBookRequest_;
        private PushConfirmationRequestOuterClass.PushConfirmationRequest pushConfirmationRequest_;
        private QuoteRequestOuterClass.QuoteRequest quoteRequest_;
        private int requestId_;
        private ResetEverythingRequestOuterClass.ResetEverythingRequest resetEverythingRequest_;
        private ReversePositionRequestOuterClass.ReversePositionRequest reversePositionRequest_;
        private SearchStockRequestOuterClass.SearchStockRequest searchStockRequest_;
        private SecurityListRequestOuterClass.SecurityListRequest securityListRequest_;
        private boolean streamable_;
        private SubscriberRequestOuterClass.SubscriberRequest subscriberRequest_;
        private String token_ = "";
        private TradesRequestOuterClass.TradesRequest tradesRequest_;
        private WatchDogRequestOuterClass.WatchDogRequest watchDogRequest_;

        private RequestBase() {
        }

        public final ByteString getTokenBytes() {
            return ByteString.copyFromUtf8(this.token_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setToken(String str) {
            this.token_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearToken() {
            this.token_ = getDefaultInstance().getToken();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTokenBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.token_ = byteString.toStringUtf8();
        }

        public final AuthUrlRequestOuterClass.AuthUrlRequest getAuthUrlRequest() {
            AuthUrlRequestOuterClass.AuthUrlRequest authUrlRequest = this.authUrlRequest_;
            return authUrlRequest == null ? AuthUrlRequestOuterClass.AuthUrlRequest.getDefaultInstance() : authUrlRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAuthUrlRequest(AuthUrlRequestOuterClass.AuthUrlRequest authUrlRequest) {
            this.authUrlRequest_ = authUrlRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAuthUrlRequest(AuthUrlRequestOuterClass.AuthUrlRequest authUrlRequest) {
            AuthUrlRequestOuterClass.AuthUrlRequest authUrlRequest2 = this.authUrlRequest_;
            if (authUrlRequest2 == null || authUrlRequest2 == AuthUrlRequestOuterClass.AuthUrlRequest.getDefaultInstance()) {
                this.authUrlRequest_ = authUrlRequest;
            } else {
                this.authUrlRequest_ = AuthUrlRequestOuterClass.AuthUrlRequest.newBuilder(this.authUrlRequest_).mergeFrom(authUrlRequest).buildPartial();
            }
        }

        public final HandShakeRequestOuterClass.HandShakeRequest getHandShakeRequest() {
            HandShakeRequestOuterClass.HandShakeRequest handShakeRequest = this.handShakeRequest_;
            return handShakeRequest == null ? HandShakeRequestOuterClass.HandShakeRequest.getDefaultInstance() : handShakeRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandShakeRequest(HandShakeRequestOuterClass.HandShakeRequest handShakeRequest) {
            this.handShakeRequest_ = handShakeRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHandShakeRequest(HandShakeRequestOuterClass.HandShakeRequest handShakeRequest) {
            HandShakeRequestOuterClass.HandShakeRequest handShakeRequest2 = this.handShakeRequest_;
            if (handShakeRequest2 == null || handShakeRequest2 == HandShakeRequestOuterClass.HandShakeRequest.getDefaultInstance()) {
                this.handShakeRequest_ = handShakeRequest;
            } else {
                this.handShakeRequest_ = HandShakeRequestOuterClass.HandShakeRequest.newBuilder(this.handShakeRequest_).mergeFrom(handShakeRequest).buildPartial();
            }
        }

        public final ListLimitRequestOuterClass.ListLimitRequest getListLimitRequest() {
            ListLimitRequestOuterClass.ListLimitRequest listLimitRequest = this.listLimitRequest_;
            return listLimitRequest == null ? ListLimitRequestOuterClass.ListLimitRequest.getDefaultInstance() : listLimitRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListLimitRequest(ListLimitRequestOuterClass.ListLimitRequest listLimitRequest) {
            this.listLimitRequest_ = listLimitRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListLimitRequest(ListLimitRequestOuterClass.ListLimitRequest listLimitRequest) {
            ListLimitRequestOuterClass.ListLimitRequest listLimitRequest2 = this.listLimitRequest_;
            if (listLimitRequest2 == null || listLimitRequest2 == ListLimitRequestOuterClass.ListLimitRequest.getDefaultInstance()) {
                this.listLimitRequest_ = listLimitRequest;
            } else {
                this.listLimitRequest_ = ListLimitRequestOuterClass.ListLimitRequest.newBuilder(this.listLimitRequest_).mergeFrom(listLimitRequest).buildPartial();
            }
        }

        public final ListClientsRequestOuterClass.ListClientsRequest getListClientsRequest() {
            ListClientsRequestOuterClass.ListClientsRequest listClientsRequest = this.listClientsRequest_;
            return listClientsRequest == null ? ListClientsRequestOuterClass.ListClientsRequest.getDefaultInstance() : listClientsRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListClientsRequest(ListClientsRequestOuterClass.ListClientsRequest listClientsRequest) {
            this.listClientsRequest_ = listClientsRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListClientsRequest(ListClientsRequestOuterClass.ListClientsRequest listClientsRequest) {
            ListClientsRequestOuterClass.ListClientsRequest listClientsRequest2 = this.listClientsRequest_;
            if (listClientsRequest2 == null || listClientsRequest2 == ListClientsRequestOuterClass.ListClientsRequest.getDefaultInstance()) {
                this.listClientsRequest_ = listClientsRequest;
            } else {
                this.listClientsRequest_ = ListClientsRequestOuterClass.ListClientsRequest.newBuilder(this.listClientsRequest_).mergeFrom(listClientsRequest).buildPartial();
            }
        }

        public final QuoteRequestOuterClass.QuoteRequest getQuoteRequest() {
            QuoteRequestOuterClass.QuoteRequest quoteRequest = this.quoteRequest_;
            return quoteRequest == null ? QuoteRequestOuterClass.QuoteRequest.getDefaultInstance() : quoteRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuoteRequest(QuoteRequestOuterClass.QuoteRequest quoteRequest) {
            this.quoteRequest_ = quoteRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeQuoteRequest(QuoteRequestOuterClass.QuoteRequest quoteRequest) {
            QuoteRequestOuterClass.QuoteRequest quoteRequest2 = this.quoteRequest_;
            if (quoteRequest2 == null || quoteRequest2 == QuoteRequestOuterClass.QuoteRequest.getDefaultInstance()) {
                this.quoteRequest_ = quoteRequest;
            } else {
                this.quoteRequest_ = QuoteRequestOuterClass.QuoteRequest.newBuilder(this.quoteRequest_).mergeFrom(quoteRequest).buildPartial();
            }
        }

        public final ResetEverythingRequestOuterClass.ResetEverythingRequest getResetEverythingRequest() {
            ResetEverythingRequestOuterClass.ResetEverythingRequest resetEverythingRequest = this.resetEverythingRequest_;
            return resetEverythingRequest == null ? ResetEverythingRequestOuterClass.ResetEverythingRequest.getDefaultInstance() : resetEverythingRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResetEverythingRequest(ResetEverythingRequestOuterClass.ResetEverythingRequest resetEverythingRequest) {
            this.resetEverythingRequest_ = resetEverythingRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResetEverythingRequest(ResetEverythingRequestOuterClass.ResetEverythingRequest resetEverythingRequest) {
            ResetEverythingRequestOuterClass.ResetEverythingRequest resetEverythingRequest2 = this.resetEverythingRequest_;
            if (resetEverythingRequest2 == null || resetEverythingRequest2 == ResetEverythingRequestOuterClass.ResetEverythingRequest.getDefaultInstance()) {
                this.resetEverythingRequest_ = resetEverythingRequest;
            } else {
                this.resetEverythingRequest_ = ResetEverythingRequestOuterClass.ResetEverythingRequest.newBuilder(this.resetEverythingRequest_).mergeFrom(resetEverythingRequest).buildPartial();
            }
        }

        public final ReversePositionRequestOuterClass.ReversePositionRequest getReversePositionRequest() {
            ReversePositionRequestOuterClass.ReversePositionRequest reversePositionRequest = this.reversePositionRequest_;
            return reversePositionRequest == null ? ReversePositionRequestOuterClass.ReversePositionRequest.getDefaultInstance() : reversePositionRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReversePositionRequest(ReversePositionRequestOuterClass.ReversePositionRequest reversePositionRequest) {
            this.reversePositionRequest_ = reversePositionRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeReversePositionRequest(ReversePositionRequestOuterClass.ReversePositionRequest reversePositionRequest) {
            ReversePositionRequestOuterClass.ReversePositionRequest reversePositionRequest2 = this.reversePositionRequest_;
            if (reversePositionRequest2 == null || reversePositionRequest2 == ReversePositionRequestOuterClass.ReversePositionRequest.getDefaultInstance()) {
                this.reversePositionRequest_ = reversePositionRequest;
            } else {
                this.reversePositionRequest_ = ReversePositionRequestOuterClass.ReversePositionRequest.newBuilder(this.reversePositionRequest_).mergeFrom(reversePositionRequest).buildPartial();
            }
        }

        public final SearchStockRequestOuterClass.SearchStockRequest getSearchStockRequest() {
            SearchStockRequestOuterClass.SearchStockRequest searchStockRequest = this.searchStockRequest_;
            return searchStockRequest == null ? SearchStockRequestOuterClass.SearchStockRequest.getDefaultInstance() : searchStockRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSearchStockRequest(SearchStockRequestOuterClass.SearchStockRequest searchStockRequest) {
            this.searchStockRequest_ = searchStockRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSearchStockRequest(SearchStockRequestOuterClass.SearchStockRequest searchStockRequest) {
            SearchStockRequestOuterClass.SearchStockRequest searchStockRequest2 = this.searchStockRequest_;
            if (searchStockRequest2 == null || searchStockRequest2 == SearchStockRequestOuterClass.SearchStockRequest.getDefaultInstance()) {
                this.searchStockRequest_ = searchStockRequest;
            } else {
                this.searchStockRequest_ = SearchStockRequestOuterClass.SearchStockRequest.newBuilder(this.searchStockRequest_).mergeFrom(searchStockRequest).buildPartial();
            }
        }

        public final SubscriberRequestOuterClass.SubscriberRequest getSubscriberRequest() {
            SubscriberRequestOuterClass.SubscriberRequest subscriberRequest = this.subscriberRequest_;
            return subscriberRequest == null ? SubscriberRequestOuterClass.SubscriberRequest.getDefaultInstance() : subscriberRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubscriberRequest(SubscriberRequestOuterClass.SubscriberRequest subscriberRequest) {
            this.subscriberRequest_ = subscriberRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSubscriberRequest(SubscriberRequestOuterClass.SubscriberRequest subscriberRequest) {
            SubscriberRequestOuterClass.SubscriberRequest subscriberRequest2 = this.subscriberRequest_;
            if (subscriberRequest2 == null || subscriberRequest2 == SubscriberRequestOuterClass.SubscriberRequest.getDefaultInstance()) {
                this.subscriberRequest_ = subscriberRequest;
            } else {
                this.subscriberRequest_ = SubscriberRequestOuterClass.SubscriberRequest.newBuilder(this.subscriberRequest_).mergeFrom(subscriberRequest).buildPartial();
            }
        }

        public final WatchDogRequestOuterClass.WatchDogRequest getWatchDogRequest() {
            WatchDogRequestOuterClass.WatchDogRequest watchDogRequest = this.watchDogRequest_;
            return watchDogRequest == null ? WatchDogRequestOuterClass.WatchDogRequest.getDefaultInstance() : watchDogRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWatchDogRequest(WatchDogRequestOuterClass.WatchDogRequest watchDogRequest) {
            this.watchDogRequest_ = watchDogRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeWatchDogRequest(WatchDogRequestOuterClass.WatchDogRequest watchDogRequest) {
            WatchDogRequestOuterClass.WatchDogRequest watchDogRequest2 = this.watchDogRequest_;
            if (watchDogRequest2 == null || watchDogRequest2 == WatchDogRequestOuterClass.WatchDogRequest.getDefaultInstance()) {
                this.watchDogRequest_ = watchDogRequest;
            } else {
                this.watchDogRequest_ = WatchDogRequestOuterClass.WatchDogRequest.newBuilder(this.watchDogRequest_).mergeFrom(watchDogRequest).buildPartial();
            }
        }

        public final TradesRequestOuterClass.TradesRequest getTradesRequest() {
            TradesRequestOuterClass.TradesRequest tradesRequest = this.tradesRequest_;
            return tradesRequest == null ? TradesRequestOuterClass.TradesRequest.getDefaultInstance() : tradesRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradesRequest(TradesRequestOuterClass.TradesRequest tradesRequest) {
            this.tradesRequest_ = tradesRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTradesRequest(TradesRequestOuterClass.TradesRequest tradesRequest) {
            TradesRequestOuterClass.TradesRequest tradesRequest2 = this.tradesRequest_;
            if (tradesRequest2 == null || tradesRequest2 == TradesRequestOuterClass.TradesRequest.getDefaultInstance()) {
                this.tradesRequest_ = tradesRequest;
            } else {
                this.tradesRequest_ = TradesRequestOuterClass.TradesRequest.newBuilder(this.tradesRequest_).mergeFrom(tradesRequest).buildPartial();
            }
        }

        public final SecurityListRequestOuterClass.SecurityListRequest getSecurityListRequest() {
            SecurityListRequestOuterClass.SecurityListRequest securityListRequest = this.securityListRequest_;
            return securityListRequest == null ? SecurityListRequestOuterClass.SecurityListRequest.getDefaultInstance() : securityListRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecurityListRequest(SecurityListRequestOuterClass.SecurityListRequest securityListRequest) {
            this.securityListRequest_ = securityListRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSecurityListRequest(SecurityListRequestOuterClass.SecurityListRequest securityListRequest) {
            SecurityListRequestOuterClass.SecurityListRequest securityListRequest2 = this.securityListRequest_;
            if (securityListRequest2 == null || securityListRequest2 == SecurityListRequestOuterClass.SecurityListRequest.getDefaultInstance()) {
                this.securityListRequest_ = securityListRequest;
            } else {
                this.securityListRequest_ = SecurityListRequestOuterClass.SecurityListRequest.newBuilder(this.securityListRequest_).mergeFrom(securityListRequest).buildPartial();
            }
        }

        public final OfferBookRequestOuterClass.OfferBookRequest getOfferBookRequest() {
            OfferBookRequestOuterClass.OfferBookRequest offerBookRequest = this.offerBookRequest_;
            return offerBookRequest == null ? OfferBookRequestOuterClass.OfferBookRequest.getDefaultInstance() : offerBookRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOfferBookRequest(OfferBookRequestOuterClass.OfferBookRequest offerBookRequest) {
            this.offerBookRequest_ = offerBookRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOfferBookRequest(OfferBookRequestOuterClass.OfferBookRequest offerBookRequest) {
            OfferBookRequestOuterClass.OfferBookRequest offerBookRequest2 = this.offerBookRequest_;
            if (offerBookRequest2 == null || offerBookRequest2 == OfferBookRequestOuterClass.OfferBookRequest.getDefaultInstance()) {
                this.offerBookRequest_ = offerBookRequest;
            } else {
                this.offerBookRequest_ = OfferBookRequestOuterClass.OfferBookRequest.newBuilder(this.offerBookRequest_).mergeFrom(offerBookRequest).buildPartial();
            }
        }

        public final NewOrderRequestOuterClass.NewOrderRequest getNewOrderRequest() {
            NewOrderRequestOuterClass.NewOrderRequest newOrderRequest = this.newOrderRequest_;
            return newOrderRequest == null ? NewOrderRequestOuterClass.NewOrderRequest.getDefaultInstance() : newOrderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNewOrderRequest(NewOrderRequestOuterClass.NewOrderRequest newOrderRequest) {
            this.newOrderRequest_ = newOrderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeNewOrderRequest(NewOrderRequestOuterClass.NewOrderRequest newOrderRequest) {
            NewOrderRequestOuterClass.NewOrderRequest newOrderRequest2 = this.newOrderRequest_;
            if (newOrderRequest2 == null || newOrderRequest2 == NewOrderRequestOuterClass.NewOrderRequest.getDefaultInstance()) {
                this.newOrderRequest_ = newOrderRequest;
            } else {
                this.newOrderRequest_ = NewOrderRequestOuterClass.NewOrderRequest.newBuilder(this.newOrderRequest_).mergeFrom(newOrderRequest).buildPartial();
            }
        }

        public final ListOrdersRequestOuterClass.ListOrdersRequest getListOrdersRequest() {
            ListOrdersRequestOuterClass.ListOrdersRequest listOrdersRequest = this.listOrdersRequest_;
            return listOrdersRequest == null ? ListOrdersRequestOuterClass.ListOrdersRequest.getDefaultInstance() : listOrdersRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListOrdersRequest(ListOrdersRequestOuterClass.ListOrdersRequest listOrdersRequest) {
            this.listOrdersRequest_ = listOrdersRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListOrdersRequest(ListOrdersRequestOuterClass.ListOrdersRequest listOrdersRequest) {
            ListOrdersRequestOuterClass.ListOrdersRequest listOrdersRequest2 = this.listOrdersRequest_;
            if (listOrdersRequest2 == null || listOrdersRequest2 == ListOrdersRequestOuterClass.ListOrdersRequest.getDefaultInstance()) {
                this.listOrdersRequest_ = listOrdersRequest;
            } else {
                this.listOrdersRequest_ = ListOrdersRequestOuterClass.ListOrdersRequest.newBuilder(this.listOrdersRequest_).mergeFrom(listOrdersRequest).buildPartial();
            }
        }

        public final CancelOrderRequestOuterClass.CancelOrderRequest getCancelOrdersRequest() {
            CancelOrderRequestOuterClass.CancelOrderRequest cancelOrderRequest = this.cancelOrdersRequest_;
            return cancelOrderRequest == null ? CancelOrderRequestOuterClass.CancelOrderRequest.getDefaultInstance() : cancelOrderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCancelOrdersRequest(CancelOrderRequestOuterClass.CancelOrderRequest cancelOrderRequest) {
            this.cancelOrdersRequest_ = cancelOrderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCancelOrdersRequest(CancelOrderRequestOuterClass.CancelOrderRequest cancelOrderRequest) {
            CancelOrderRequestOuterClass.CancelOrderRequest cancelOrderRequest2 = this.cancelOrdersRequest_;
            if (cancelOrderRequest2 == null || cancelOrderRequest2 == CancelOrderRequestOuterClass.CancelOrderRequest.getDefaultInstance()) {
                this.cancelOrdersRequest_ = cancelOrderRequest;
            } else {
                this.cancelOrdersRequest_ = CancelOrderRequestOuterClass.CancelOrderRequest.newBuilder(this.cancelOrdersRequest_).mergeFrom(cancelOrderRequest).buildPartial();
            }
        }

        public final ChangeOrderRequestOuterClass.ChangeOrderRequest getChangeOrderRequest() {
            ChangeOrderRequestOuterClass.ChangeOrderRequest changeOrderRequest = this.changeOrderRequest_;
            return changeOrderRequest == null ? ChangeOrderRequestOuterClass.ChangeOrderRequest.getDefaultInstance() : changeOrderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChangeOrderRequest(ChangeOrderRequestOuterClass.ChangeOrderRequest changeOrderRequest) {
            this.changeOrderRequest_ = changeOrderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeChangeOrderRequest(ChangeOrderRequestOuterClass.ChangeOrderRequest changeOrderRequest) {
            ChangeOrderRequestOuterClass.ChangeOrderRequest changeOrderRequest2 = this.changeOrderRequest_;
            if (changeOrderRequest2 == null || changeOrderRequest2 == ChangeOrderRequestOuterClass.ChangeOrderRequest.getDefaultInstance()) {
                this.changeOrderRequest_ = changeOrderRequest;
            } else {
                this.changeOrderRequest_ = ChangeOrderRequestOuterClass.ChangeOrderRequest.newBuilder(this.changeOrderRequest_).mergeFrom(changeOrderRequest).buildPartial();
            }
        }

        public final ListCustodyRequestOuterClass.ListCustodyRequest getListCustodyRequest() {
            ListCustodyRequestOuterClass.ListCustodyRequest listCustodyRequest = this.listCustodyRequest_;
            return listCustodyRequest == null ? ListCustodyRequestOuterClass.ListCustodyRequest.getDefaultInstance() : listCustodyRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListCustodyRequest(ListCustodyRequestOuterClass.ListCustodyRequest listCustodyRequest) {
            this.listCustodyRequest_ = listCustodyRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListCustodyRequest(ListCustodyRequestOuterClass.ListCustodyRequest listCustodyRequest) {
            ListCustodyRequestOuterClass.ListCustodyRequest listCustodyRequest2 = this.listCustodyRequest_;
            if (listCustodyRequest2 == null || listCustodyRequest2 == ListCustodyRequestOuterClass.ListCustodyRequest.getDefaultInstance()) {
                this.listCustodyRequest_ = listCustodyRequest;
            } else {
                this.listCustodyRequest_ = ListCustodyRequestOuterClass.ListCustodyRequest.newBuilder(this.listCustodyRequest_).mergeFrom(listCustodyRequest).buildPartial();
            }
        }

        public final FactorStressRequestOuterClass.FactorStressRequest getFactorStressRequest() {
            FactorStressRequestOuterClass.FactorStressRequest factorStressRequest = this.factorStressRequest_;
            return factorStressRequest == null ? FactorStressRequestOuterClass.FactorStressRequest.getDefaultInstance() : factorStressRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFactorStressRequest(FactorStressRequestOuterClass.FactorStressRequest factorStressRequest) {
            this.factorStressRequest_ = factorStressRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFactorStressRequest(FactorStressRequestOuterClass.FactorStressRequest factorStressRequest) {
            FactorStressRequestOuterClass.FactorStressRequest factorStressRequest2 = this.factorStressRequest_;
            if (factorStressRequest2 == null || factorStressRequest2 == FactorStressRequestOuterClass.FactorStressRequest.getDefaultInstance()) {
                this.factorStressRequest_ = factorStressRequest;
            } else {
                this.factorStressRequest_ = FactorStressRequestOuterClass.FactorStressRequest.newBuilder(this.factorStressRequest_).mergeFrom(factorStressRequest).buildPartial();
            }
        }

        public final PushConfirmationRequestOuterClass.PushConfirmationRequest getPushConfirmationRequest() {
            PushConfirmationRequestOuterClass.PushConfirmationRequest pushConfirmationRequest = this.pushConfirmationRequest_;
            return pushConfirmationRequest == null ? PushConfirmationRequestOuterClass.PushConfirmationRequest.getDefaultInstance() : pushConfirmationRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPushConfirmationRequest(PushConfirmationRequestOuterClass.PushConfirmationRequest pushConfirmationRequest) {
            this.pushConfirmationRequest_ = pushConfirmationRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePushConfirmationRequest(PushConfirmationRequestOuterClass.PushConfirmationRequest pushConfirmationRequest) {
            PushConfirmationRequestOuterClass.PushConfirmationRequest pushConfirmationRequest2 = this.pushConfirmationRequest_;
            if (pushConfirmationRequest2 == null || pushConfirmationRequest2 == PushConfirmationRequestOuterClass.PushConfirmationRequest.getDefaultInstance()) {
                this.pushConfirmationRequest_ = pushConfirmationRequest;
            } else {
                this.pushConfirmationRequest_ = PushConfirmationRequestOuterClass.PushConfirmationRequest.newBuilder(this.pushConfirmationRequest_).mergeFrom(pushConfirmationRequest).buildPartial();
            }
        }

        public final GenioSimulateRequestOuterClass.GenioSimulateRequest getGenioSimulateRequest() {
            GenioSimulateRequestOuterClass.GenioSimulateRequest genioSimulateRequest = this.genioSimulateRequest_;
            return genioSimulateRequest == null ? GenioSimulateRequestOuterClass.GenioSimulateRequest.getDefaultInstance() : genioSimulateRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGenioSimulateRequest(GenioSimulateRequestOuterClass.GenioSimulateRequest genioSimulateRequest) {
            this.genioSimulateRequest_ = genioSimulateRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeGenioSimulateRequest(GenioSimulateRequestOuterClass.GenioSimulateRequest genioSimulateRequest) {
            GenioSimulateRequestOuterClass.GenioSimulateRequest genioSimulateRequest2 = this.genioSimulateRequest_;
            if (genioSimulateRequest2 == null || genioSimulateRequest2 == GenioSimulateRequestOuterClass.GenioSimulateRequest.getDefaultInstance()) {
                this.genioSimulateRequest_ = genioSimulateRequest;
            } else {
                this.genioSimulateRequest_ = GenioSimulateRequestOuterClass.GenioSimulateRequest.newBuilder(this.genioSimulateRequest_).mergeFrom(genioSimulateRequest).buildPartial();
            }
        }

        public static RequestBase parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static RequestBase parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RequestBase parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RequestBase parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RequestBase parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RequestBase parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RequestBase parseFrom(InputStream inputStream) throws IOException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestBase parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestBase parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RequestBase) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestBase parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestBase) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestBase parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RequestBase parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestBase) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(RequestBase requestBase) {
            return DEFAULT_INSTANCE.createBuilder(requestBase);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<RequestBase, Builder> implements RequestBaseOrBuilder {
            private Builder() {
                super(RequestBase.DEFAULT_INSTANCE);
            }

            public final Builder ColorUtils(int i) {
                copyOnWrite();
                ((RequestBase) this.instance).setRequestId(i);
                return this;
            }

            public final Builder IsEnabledMessage(String str) {
                copyOnWrite();
                ((RequestBase) this.instance).setToken(str);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(boolean z) {
                copyOnWrite();
                ((RequestBase) this.instance).setStreamable(z);
                return this;
            }

            public final Builder FlutterError(AuthUrlRequestOuterClass.AuthUrlRequest authUrlRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setAuthUrlRequest(authUrlRequest);
                return this;
            }

            public final Builder ColorUtilsCompanion(HandShakeRequestOuterClass.HandShakeRequest handShakeRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setHandShakeRequest(handShakeRequest);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(ListLimitRequestOuterClass.ListLimitRequest listLimitRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setListLimitRequest(listLimitRequest);
                return this;
            }

            public final Builder ColorUtils(QuoteRequestOuterClass.QuoteRequest quoteRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setQuoteRequest(quoteRequest);
                return this;
            }

            public final Builder ColorUtilsCompanion(ResetEverythingRequestOuterClass.ResetEverythingRequest resetEverythingRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setResetEverythingRequest(resetEverythingRequest);
                return this;
            }

            public final Builder IsEnabledMessage(ReversePositionRequestOuterClass.ReversePositionRequest reversePositionRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setReversePositionRequest(reversePositionRequest);
                return this;
            }

            public final Builder ColorUtils(SearchStockRequestOuterClass.SearchStockRequest searchStockRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setSearchStockRequest(searchStockRequest);
                return this;
            }

            public final Builder IsEnabledMessage(SubscriberRequestOuterClass.SubscriberRequest subscriberRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setSubscriberRequest(subscriberRequest);
                return this;
            }

            public final Builder FlutterError(WatchDogRequestOuterClass.WatchDogRequest watchDogRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setWatchDogRequest(watchDogRequest);
                return this;
            }

            public final Builder ColorUtils(TradesRequestOuterClass.TradesRequest tradesRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setTradesRequest(tradesRequest);
                return this;
            }

            public final Builder IsEnabledMessage(SecurityListRequestOuterClass.SecurityListRequest securityListRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setSecurityListRequest(securityListRequest);
                return this;
            }

            public final Builder ColorUtilsCompanion(OfferBookRequestOuterClass.OfferBookRequest offerBookRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setOfferBookRequest(offerBookRequest);
                return this;
            }

            public final Builder FlutterError(NewOrderRequestOuterClass.NewOrderRequest newOrderRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setNewOrderRequest(newOrderRequest);
                return this;
            }

            public final Builder ColorUtils(ListOrdersRequestOuterClass.ListOrdersRequest listOrdersRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setListOrdersRequest(listOrdersRequest);
                return this;
            }

            public final Builder ColorUtilsCompanion(CancelOrderRequestOuterClass.CancelOrderRequest cancelOrderRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setCancelOrdersRequest(cancelOrderRequest);
                return this;
            }

            public final Builder ColorUtils(ChangeOrderRequestOuterClass.ChangeOrderRequest changeOrderRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setChangeOrderRequest(changeOrderRequest);
                return this;
            }

            public final Builder ColorUtils(ListCustodyRequestOuterClass.ListCustodyRequest listCustodyRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setListCustodyRequest(listCustodyRequest);
                return this;
            }

            public final Builder FlutterError(FactorStressRequestOuterClass.FactorStressRequest factorStressRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setFactorStressRequest(factorStressRequest);
                return this;
            }

            public final Builder ColorUtils(PushConfirmationRequestOuterClass.PushConfirmationRequest pushConfirmationRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setPushConfirmationRequest(pushConfirmationRequest);
                return this;
            }

            public final Builder ColorUtils(GenioSimulateRequestOuterClass.GenioSimulateRequest genioSimulateRequest) {
                copyOnWrite();
                ((RequestBase) this.instance).setGenioSimulateRequest(genioSimulateRequest);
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
                    return new RequestBase();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0018\u0000\u0000\u0001Ь\u0018\u0000\u0000\u0000\u0001\u0006\u0002Ȉ\u0004\u0007ϩ\tϪ\tϬ\tϭ\tϮ\tϯ\tϰ\tϳ\tϴ\tϷ\tϸ\tϹ\tϺ\tϻ\tϾ\tЀ\tЁ\tЃ\tА\tЪ\tЬ\t", new Object[]{"requestId_", "token_", "streamable_", "handShakeRequest_", "listCustodyRequest_", "cancelOrdersRequest_", "tradesRequest_", "changeOrderRequest_", "listOrdersRequest_", "securityListRequest_", "listLimitRequest_", "newOrderRequest_", "offerBookRequest_", "quoteRequest_", "resetEverythingRequest_", "reversePositionRequest_", "subscriberRequest_", "authUrlRequest_", "listClientsRequest_", "searchStockRequest_", "factorStressRequest_", "watchDogRequest_", "pushConfirmationRequest_", "genioSimulateRequest_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RequestBase> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (RequestBase.class) {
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
            RequestBase requestBase = new RequestBase();
            DEFAULT_INSTANCE = requestBase;
            GeneratedMessageLite.registerDefaultInstance(RequestBase.class, requestBase);
        }

        public static Parser<RequestBase> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasWatchDogRequest() {
            return this.watchDogRequest_ != null;
        }

        public final boolean hasTradesRequest() {
            return this.tradesRequest_ != null;
        }

        public final boolean hasSubscriberRequest() {
            return this.subscriberRequest_ != null;
        }

        public final boolean hasSecurityListRequest() {
            return this.securityListRequest_ != null;
        }

        public final boolean hasSearchStockRequest() {
            return this.searchStockRequest_ != null;
        }

        public final boolean hasReversePositionRequest() {
            return this.reversePositionRequest_ != null;
        }

        public final boolean hasResetEverythingRequest() {
            return this.resetEverythingRequest_ != null;
        }

        public final boolean hasQuoteRequest() {
            return this.quoteRequest_ != null;
        }

        public final boolean hasPushConfirmationRequest() {
            return this.pushConfirmationRequest_ != null;
        }

        public final boolean hasOfferBookRequest() {
            return this.offerBookRequest_ != null;
        }

        public final boolean hasNewOrderRequest() {
            return this.newOrderRequest_ != null;
        }

        public final boolean hasListOrdersRequest() {
            return this.listOrdersRequest_ != null;
        }

        public final boolean hasListLimitRequest() {
            return this.listLimitRequest_ != null;
        }

        public final boolean hasListCustodyRequest() {
            return this.listCustodyRequest_ != null;
        }

        public final boolean hasListClientsRequest() {
            return this.listClientsRequest_ != null;
        }

        public final boolean hasHandShakeRequest() {
            return this.handShakeRequest_ != null;
        }

        public final boolean hasGenioSimulateRequest() {
            return this.genioSimulateRequest_ != null;
        }

        public final boolean hasFactorStressRequest() {
            return this.factorStressRequest_ != null;
        }

        public final boolean hasChangeOrderRequest() {
            return this.changeOrderRequest_ != null;
        }

        public final boolean hasCancelOrdersRequest() {
            return this.cancelOrdersRequest_ != null;
        }

        public final boolean hasAuthUrlRequest() {
            return this.authUrlRequest_ != null;
        }

        public final String getToken() {
            return this.token_;
        }

        public final boolean getStreamable() {
            return this.streamable_;
        }

        public final int getRequestId() {
            return this.requestId_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStreamable(boolean z) {
            this.streamable_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestId(int i) {
            this.requestId_ = i;
        }

        public static RequestBase getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWatchDogRequest() {
            this.watchDogRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradesRequest() {
            this.tradesRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSubscriberRequest() {
            this.subscriberRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStreamable() {
            this.streamable_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecurityListRequest() {
            this.securityListRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSearchStockRequest() {
            this.searchStockRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReversePositionRequest() {
            this.reversePositionRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResetEverythingRequest() {
            this.resetEverythingRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequestId() {
            this.requestId_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuoteRequest() {
            this.quoteRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPushConfirmationRequest() {
            this.pushConfirmationRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOfferBookRequest() {
            this.offerBookRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNewOrderRequest() {
            this.newOrderRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListOrdersRequest() {
            this.listOrdersRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListLimitRequest() {
            this.listLimitRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListCustodyRequest() {
            this.listCustodyRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListClientsRequest() {
            this.listClientsRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHandShakeRequest() {
            this.handShakeRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGenioSimulateRequest() {
            this.genioSimulateRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFactorStressRequest() {
            this.factorStressRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChangeOrderRequest() {
            this.changeOrderRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCancelOrdersRequest() {
            this.cancelOrdersRequest_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAuthUrlRequest() {
            this.authUrlRequest_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.RequestBaseOuterClass$1, reason: invalid class name */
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
