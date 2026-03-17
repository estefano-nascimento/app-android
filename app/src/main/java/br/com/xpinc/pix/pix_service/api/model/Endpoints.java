package br.com.xpinc.pix.pix_service.api.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/model/Endpoints;", "", "<init>", "()V", "ApimDict", "ApiGeeDict", "ApimTransactional", "ApiGeeTransactional", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApiGeeDict;", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApiGeeTransactional;", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApimDict;", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApimTransactional;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Endpoints {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApimDict;", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints;", "<init>", "()V", "", "KEY_OPTIONS_ENDPOINT", "Ljava/lang/String;", "REGISTER_KEY_ENDPOINT", "DELETE_KEY_ENDPOINT", "GET_MY_KEYS_ENDPOINT", "GET_PIX_HOME", "REQUEST_TWO_FACTOR_AUTH_ENDPOINT", "REQUEST_TWO_FACTOR_AUTH_V2_ENDPOINT", "CHECK_TWO_FACTOR_CODE_ENDPOINT", "REQUEST_CLAIM_PIX_KEY_ENDPOINT", "REQUEST_CLAIM_CONFIRMATION", "REQUEST_CLAIM_CANCEL", "REQUEST_COMPLETE_CLAIM", "GET_V3_PIX_LIMITS_ENDPOINT", "GET_V4_PIX_LIMITS_ENDPOINT", "REQUEST_PIX_CHANGE_LIMITS_ENDPOINT", "GET_PIX_USER_LIMIT_OPERATION_WINDOWS", "POST_PIX_CHANGE_LIMIT_OPERATION_WINDOW", "POST_PIX_TRANSFER_KEY_SAME_ACCOUNT"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ApimDict extends Endpoints {
        public static final String CHECK_TWO_FACTOR_CODE_ENDPOINT = "bff-mobile-pix-dict/v1/customer/check-two-factor-code";
        private static int ColorUtilsCompanion = 1;
        public static final String DELETE_KEY_ENDPOINT = "bff-mobile-pix-dict/v1/customer/delete-key";
        private static int FlutterError = 0;
        public static final String GET_MY_KEYS_ENDPOINT = "bff-mobile-pix-dict/v1/customer/keys";
        public static final String GET_PIX_HOME = "bff-mobile-pix-dict/v1/customer/home";
        public static final String GET_PIX_USER_LIMIT_OPERATION_WINDOWS = "bff-mobile-pix-dict/v1/Customer/limit-times";
        public static final String GET_V3_PIX_LIMITS_ENDPOINT = "bff-mobile-pix-dict/v3/customer/limits";
        public static final String GET_V4_PIX_LIMITS_ENDPOINT = "bff-mobile-pix-dict/v4/customer/limits";
        public static final ApimDict INSTANCE = new ApimDict();
        public static final String KEY_OPTIONS_ENDPOINT = "bff-mobile-pix-dict/v1/customer/keys-suggestions";
        public static final String POST_PIX_CHANGE_LIMIT_OPERATION_WINDOW = "bff-mobile-pix-dict/v1/Customer/limit-times";
        public static final String POST_PIX_TRANSFER_KEY_SAME_ACCOUNT = "bff-mobile-pix-dict/v1/customer/change-key";
        public static final String REGISTER_KEY_ENDPOINT = "bff-mobile-pix-dict/v1/customer/create-key";
        public static final String REQUEST_CLAIM_CANCEL = "bff-mobile-pix-dict/v1/customer/cancel-key-claim";
        public static final String REQUEST_CLAIM_CONFIRMATION = "bff-mobile-pix-dict/v1/customer/confirm-key-claim";
        public static final String REQUEST_CLAIM_PIX_KEY_ENDPOINT = "bff-mobile-pix-dict/v1/customer/claim-key";
        public static final String REQUEST_COMPLETE_CLAIM = "bff-mobile-pix-dict/v1/customer/complete-key-claim";
        public static final String REQUEST_PIX_CHANGE_LIMITS_ENDPOINT = "bff-mobile-pix-dict/v1/customer/limits";
        public static final String REQUEST_TWO_FACTOR_AUTH_ENDPOINT = "bff-mobile-pix-dict/v1/customer/request-two-factor-auth";
        public static final String REQUEST_TWO_FACTOR_AUTH_V2_ENDPOINT = "bff-mobile-pix-dict/v2/customer/request-two-factor-auth";

        private ApimDict() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 17;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private Endpoints() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApiGeeDict;", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints;", "<init>", "()V", "", "KEY_OPTIONS_ENDPOINT", "Ljava/lang/String;", "REGISTER_KEY_ENDPOINT", "DELETE_KEY_ENDPOINT", "GET_MY_KEYS_ENDPOINT", "GET_PIX_HOME", "REQUEST_TWO_FACTOR_AUTH_ENDPOINT", "REQUEST_TWO_FACTOR_AUTH_V2_ENDPOINT", "CHECK_TWO_FACTOR_CODE_ENDPOINT", "REQUEST_CLAIM_PIX_KEY_ENDPOINT", "REQUEST_CLAIM_CONFIRMATION", "REQUEST_CLAIM_CANCEL", "REQUEST_COMPLETE_CLAIM", "GET_V3_PIX_LIMITS_ENDPOINT", "GET_V4_PIX_LIMITS_ENDPOINT", "REQUEST_PIX_CHANGE_LIMITS_ENDPOINT", "GET_PIX_USER_LIMIT_OPERATION_WINDOWS", "POST_PIX_CHANGE_LIMIT_OPERATION_WINDOW", "POST_PIX_TRANSFER_KEY_SAME_ACCOUNT"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ApiGeeDict extends Endpoints {
        public static final String CHECK_TWO_FACTOR_CODE_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/check-two-factor-code";
        private static int ColorUtilsCompanion = 0;
        public static final String DELETE_KEY_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/delete-key";
        public static final String GET_MY_KEYS_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/keys";
        public static final String GET_PIX_HOME = "xpinc-pix-dict-mobile-bff/v1/customer/home";
        public static final String GET_PIX_USER_LIMIT_OPERATION_WINDOWS = "xpinc-pix-dict-mobile-bff/v1/Customer/limit-times";
        public static final String GET_V3_PIX_LIMITS_ENDPOINT = "xpinc-pix-dict-mobile-bff/v3/customer/limits";
        public static final String GET_V4_PIX_LIMITS_ENDPOINT = "xpinc-pix-dict-mobile-bff/v4/customer/limits";
        public static final ApiGeeDict INSTANCE = new ApiGeeDict();
        private static int IsEnabledMessageCompanion = 1;
        public static final String KEY_OPTIONS_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/keys-suggestions";
        public static final String POST_PIX_CHANGE_LIMIT_OPERATION_WINDOW = "xpinc-pix-dict-mobile-bff/v1/Customer/limit-times";
        public static final String POST_PIX_TRANSFER_KEY_SAME_ACCOUNT = "xpinc-pix-dict-mobile-bff/v1/customer/change-key";
        public static final String REGISTER_KEY_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/create-key";
        public static final String REQUEST_CLAIM_CANCEL = "xpinc-pix-dict-mobile-bff/v1/customer/cancel-key-claim";
        public static final String REQUEST_CLAIM_CONFIRMATION = "xpinc-pix-dict-mobile-bff/v1/customer/confirm-key-claim";
        public static final String REQUEST_CLAIM_PIX_KEY_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/claim-key";
        public static final String REQUEST_COMPLETE_CLAIM = "xpinc-pix-dict-mobile-bff/v1/customer/complete-key-claim";
        public static final String REQUEST_PIX_CHANGE_LIMITS_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/limits";
        public static final String REQUEST_TWO_FACTOR_AUTH_ENDPOINT = "xpinc-pix-dict-mobile-bff/v1/customer/request-two-factor-auth";
        public static final String REQUEST_TWO_FACTOR_AUTH_V2_ENDPOINT = "xpinc-pix-dict-mobile-bff/v2/customer/request-two-factor-auth";

        private ApiGeeDict() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0006R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApimTransactional;", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints;", "<init>", "()V", "", "GET_KEY_USER_INFO_ENDPOINT", "Ljava/lang/String;", "REQUEST_PIX_TRANSACTION_VALIDATION_ENDPOINT", "REQUEST_PIX_TRANSACTION_VALIDATION_V3_ENDPOINT", "REQUEST_PIX_TRANSACTION_VALIDATION_V4_ENDPOINT", "REQUEST_PIX_TRANSACTION_VALIDATION_V5_ENDPOINT", "REQUEST_PIX_SECOND_TRANSACTION_VALIDATION_ENDPOINT", "GET_USER_BALANCE_ENDPOINT", "REQUEST_PIX_PAYMENT_ORDER_ENDPOINT", "GET_PIX_BANKS_ENDPOINT", "GET_PIX_RECEIPT_ENDPOINT", "GET_ACCOUNT_USER_INFO_ENDPOINT", "REQUEST_CREATE_BY_BANK_ACCOUNT_ENDPOINT", "REQUEST_DECODE_QR_CODE_ENDPOINT", "REQUEST_GENERATE_QR_CODE_ENDPOINT", "GET_PIX_STATEMENT_ENDPOINT", "GET_PIX_TRANSACTION_DETAIL_ENDPOINT", "REQUEST_CREATE_PIX_DEVOLUTION_ENDPOINT", "CANCEL_PIX_TRANSACTION_ENDPOINT", "CANCEL_PIX_TRANSACTION_V2_ENDPOINT", "GET_PIX_TRANSACTION_ERROR", "GET_PIX_WITHDRAW_PLACES", "GET_PIX_WITHDRAW_STATES", "GET_PIX_WITHDRAW_CITIES"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ApimTransactional extends Endpoints {
        public static final String CANCEL_PIX_TRANSACTION_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/cancel/{correlationId}";
        public static final String CANCEL_PIX_TRANSACTION_V2_ENDPOINT = "bff-mobile-pix-transactional/v2/pix-transaction/cancel/{correlationId}";
        private static int ColorUtils = 0;
        public static final String GET_ACCOUNT_USER_INFO_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/customer-info/branch/{branch}/account/{account}";
        public static final String GET_KEY_USER_INFO_ENDPOINT = "bff-mobile-pix-transactional/v2/pix-transaction/key-info/{key}";
        public static final String GET_PIX_BANKS_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/participants";
        public static final String GET_PIX_RECEIPT_ENDPOINT = "bff-mobile-pix-transactional/v2/pix-transaction/receipt/{correlationId}";
        public static final String GET_PIX_STATEMENT_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/statement";
        public static final String GET_PIX_TRANSACTION_DETAIL_ENDPOINT = "bff-mobile-pix-transactional/v2/pix-transaction/detail/{correlationId}";
        public static final String GET_PIX_TRANSACTION_ERROR = "bff-mobile-pix-transactional/v1/pix-transaction/status/{correlationId}/error";
        public static final String GET_PIX_WITHDRAW_CITIES = "bff-mobile-pix-transactional/v1/places/states/{state}/cities";
        public static final String GET_PIX_WITHDRAW_PLACES = "bff-mobile-pix-transactional/v1/addresses/search";
        public static final String GET_PIX_WITHDRAW_STATES = "bff-mobile-pix-transactional/v1/places/states";
        public static final String GET_USER_BALANCE_ENDPOINT = "bff-mobile-pix-transactional/v1/customer/balance";
        public static final ApimTransactional INSTANCE = new ApimTransactional();
        private static int IsEnabledMessageCompanion = 1;
        public static final String REQUEST_CREATE_BY_BANK_ACCOUNT_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/create-by-bank-account";
        public static final String REQUEST_CREATE_PIX_DEVOLUTION_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/create-devolution";
        public static final String REQUEST_DECODE_QR_CODE_ENDPOINT = "bff-mobile-pix-transactional/v2/pix-transaction/decode-qrcode";
        public static final String REQUEST_GENERATE_QR_CODE_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/generate-static-qr-code";
        public static final String REQUEST_PIX_PAYMENT_ORDER_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/request-payment-order";
        public static final String REQUEST_PIX_SECOND_TRANSACTION_VALIDATION_ENDPOINT = "bff-mobile-pix-transactional/v1/pix-transaction/request-second-validation";
        public static final String REQUEST_PIX_TRANSACTION_VALIDATION_ENDPOINT = "bff-mobile-pix-transactional/v2/pix-transaction/request-validation";
        public static final String REQUEST_PIX_TRANSACTION_VALIDATION_V3_ENDPOINT = "bff-mobile-pix-transactional/v3/pix-transaction/request-validation";
        public static final String REQUEST_PIX_TRANSACTION_VALIDATION_V4_ENDPOINT = "bff-mobile-pix-transactional/v4/pix-transaction/request-validation";
        public static final String REQUEST_PIX_TRANSACTION_VALIDATION_V5_ENDPOINT = "bff-mobile-pix-transactional/v5/pix-transaction/request-validation";

        private ApimTransactional() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 31;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/model/Endpoints$ApiGeeTransactional;", "Lbr/com/xpinc/pix/pix_service/api/model/Endpoints;", "<init>", "()V", "", "GET_KEY_USER_INFO_ENDPOINT", "Ljava/lang/String;", "REQUEST_PIX_PAYMENT_ORDER_ENDPOINT", "REQUEST_PIX_TRANSACTION_VALIDATION", "REQUEST_PIX_TRANSACTION_VALIDATION_V2", "GET_PIX_STATUS_ENDPOINT", "REQUEST_CREATE_BY_BANK_ACCOUNT", "REQUEST_DECODE_QR_CODE_ENDPOINT", "REQUEST_CREATE_PIX_DEVOLUTION_ENDPOINT", "REQUEST_DEVOLUTION_ENDPOINT"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ApiGeeTransactional extends Endpoints {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        public static final String GET_KEY_USER_INFO_ENDPOINT = "digital-account/pix-transactional/api/v1/keys/{key}/info";
        public static final String GET_PIX_STATUS_ENDPOINT = "digital-account/pix-transactional/api/v1/transactions/{correlationId}";
        public static final ApiGeeTransactional INSTANCE = new ApiGeeTransactional();
        public static final String REQUEST_CREATE_BY_BANK_ACCOUNT = "digital-account/pix-transactional/api/v3/pix-transaction/bank-account";
        public static final String REQUEST_CREATE_PIX_DEVOLUTION_ENDPOINT = "digital-account/pix-transactional/api/v1/devolution/{parentCorrelationId}/details";
        public static final String REQUEST_DECODE_QR_CODE_ENDPOINT = "digital-account/pix-transactional/api/v1/barcodes/{qrcode}/decode";
        public static final String REQUEST_DEVOLUTION_ENDPOINT = "digital-account/pix-transactional/api/v1/transactions/devolution";
        public static final String REQUEST_PIX_PAYMENT_ORDER_ENDPOINT = "digital-account/pix-transactional/api/v1/transactions";
        public static final String REQUEST_PIX_TRANSACTION_VALIDATION = "digital-account/pix-transactional/api/v1/transactions/validation";
        public static final String REQUEST_PIX_TRANSACTION_VALIDATION_V2 = "digital-account/pix-transactional/api/v2/transactions/validation";

        private ApiGeeTransactional() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 93;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ Endpoints(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
