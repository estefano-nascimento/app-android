package br.com.xp.carteira.splash.domain;

import android.content.SharedPreferences;
import android.net.Uri;
import br.com.xp.carteira.domain.WaitingRoomParams;
import br.com.xp.carteira.domain.WaitingRoomResponse;
import br.com.xp.carteira.splash.domain.SplashContract;
import br.com.xp.carteira.splash.domain.model.LoginResponse;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\u0018\u0000 /2\u00020\u0001:\u0001/BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020 0\u001f0\u0015H\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0015H\u0016J\u0014\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u0016H\u0016J\b\u0010&\u001a\u00020\u0018H\u0016J\u0012\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u001aH\u0016J\n\u0010)\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0018H\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060²\u0006^\u00101\u001aV\u0012$\u0012\"\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020  4*\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020 \u0018\u00010303 4**\u0012$\u0012\"\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020  4*\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020 \u0018\u00010303\u0018\u00010202X\u008a\u0084\u0002"}, d2 = {"Lbr/com/xp/carteira/splash/domain/SplashIteractor;", "Lbr/com/xp/carteira/splash/domain/SplashContract$IInteractor;", "repository", "Lbr/com/xp/carteira/splash/domain/SplashContract$IRepository;", "customerCache", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "remoteConfig", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "sharedPreferences", "Landroid/content/SharedPreferences;", "secureStorage", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "selectedFlavor", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "environments", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "<init>", "(Lbr/com/xp/carteira/splash/domain/SplashContract$IRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/preference/SecureStorage;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/mobile/commons/environment/Environments;)V", "isUserAuthorized", "Lio/reactivex/Flowable;", "", "saveUserIP", "", "ip", "", "isPrivateUser", "validateConfigStale", "Lio/reactivex/Completable;", "verifySavedCustomersInSharedPrefs", "Lkotlin/Pair;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "getUserIp", "getDeepLinkFromDynamicLink", "dynamicLinkData", "Landroid/net/Uri;", "isFirstOpen", "setFirstOpen", "setLastEvent", "event", "getLastEvent", "getLastLoggedUser", "Lbr/com/xp/carteira/splash/domain/model/LoginResponse;", "clearOldLoginData", "isWaitingRoomEnabled", "Lbr/com/xp/carteira/domain/WaitingRoomParams;", "Companion", "app_ricoRelease", "customerMapAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "kotlin.jvm.PlatformType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashIteractor implements SplashContract.IInteractor {
    private static final String AUTH_BEARER_KEY = "AUTH_BEARER";
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEEP_LINK_QUERY_KEY = "deeplink";
    private static int FlutterError = 0;
    private static final String HOMOL = "homol";
    private static final String ID_USED_FOR_LOGIN = "ID_USED_FOR_LOGIN";
    private static final String IS_FIRST_OPEN = "is_first_open";
    private static final String IS_MIGRATED = "login_is_migrated";
    private static final String IS_WAITING_ROOM_ENABLED = "is_waiting_room_enabled";
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final String KEY_CONST_CONFIG_STALE = "CONFIG_STATE";
    private static final String LAST_CREDENTIALS = "last_credentials";
    private static final String LAST_EVENT = "LAST_EVENT";
    public static final String PREF_LAST_USER_IS_PRIVATE = "is_last_user_private";
    public static final String PREF_USER_IP = "user_ip";
    private static final String USERS_MODEL = "users_cache_model";
    private final CustomerCache customerCache;
    private final Environments environments;
    private final FirebaseRemoteConfig remoteConfig;
    private final IReporter reporter;
    private final SplashContract.IRepository repository;
    private final SecureStorage secureStorage;
    private final SelectedFlavor selectedFlavor;
    private final SharedPreferences sharedPreferences;

    @Inject
    public SplashIteractor(SplashContract.IRepository iRepository, CustomerCache customerCache, FirebaseRemoteConfig firebaseRemoteConfig, SharedPreferences sharedPreferences, SecureStorage secureStorage, IReporter iReporter, SelectedFlavor selectedFlavor, Environments environments) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(secureStorage, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(environments, "");
        this.repository = iRepository;
        this.customerCache = customerCache;
        this.remoteConfig = firebaseRemoteConfig;
        this.sharedPreferences = sharedPreferences;
        this.secureStorage = secureStorage;
        this.reporter = iReporter;
        this.selectedFlavor = selectedFlavor;
        this.environments = environments;
    }

    private static final Boolean isUserAuthorized$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final Flowable<Boolean> isUserAuthorized() {
        int i = 2 % 2;
        Flowable<Response<ResponseBody>> flowableIsUserAuthorized = this.repository.isUserAuthorized();
        final Function1 function1 = new Function1() { // from class: br.com.xp.carteira.splash.domain.SplashIteractor$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean bool$r8$lambda$kqfi8VXKvj0DG2bDRRqYmbKDNNI = SplashIteractor.$r8$lambda$kqfi8VXKvj0DG2bDRRqYmbKDNNI((Response) obj);
                if (i4 == 0) {
                    int i5 = 88 / 0;
                }
                return bool$r8$lambda$kqfi8VXKvj0DG2bDRRqYmbKDNNI;
            }
        };
        Flowable map = flowableIsUserAuthorized.map(new Function() { // from class: br.com.xp.carteira.splash.domain.SplashIteractor$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolM89$r8$lambda$JvqIweYNdwMqzVXI7qKBoR5HAI = SplashIteractor.m89$r8$lambda$JvqIweYNdwMqzVXI7qKBoR5HAI(function1, obj);
                int i5 = IsEnabledMessage + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return boolM89$r8$lambda$JvqIweYNdwMqzVXI7qKBoR5HAI;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean isUserAuthorized$lambda$0(Response response) {
        Boolean boolValueOf;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
            int i3 = 96 / 0;
        } else {
            Intrinsics.checkNotNullParameter(response, "");
            boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
        }
        int i4 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final boolean isPrivateUser() {
        SharedPreferences sharedPreferences;
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            sharedPreferences = this.sharedPreferences;
            z = true;
        } else {
            sharedPreferences = this.sharedPreferences;
            z = false;
        }
        return sharedPreferences.getBoolean(PREF_LAST_USER_IS_PRIVATE, z);
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final Completable validateConfigStale() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.sharedPreferences.getBoolean(KEY_CONST_CONFIG_STALE, false)) {
            Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xp.carteira.splash.domain.SplashIteractor$$ExternalSyntheticLambda3
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Action
                public final void run() {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 123;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        SplashIteractor.m90$r8$lambda$wMgZqXQaLS4G67SsyOR3StKJ30(this.f$0);
                        int i6 = 77 / 0;
                    } else {
                        SplashIteractor.m90$r8$lambda$wMgZqXQaLS4G67SsyOR3StKJ30(this.f$0);
                    }
                    int i7 = IsEnabledMessage + 53;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 70 / 0;
                    }
                }
            });
            Intrinsics.checkNotNull(completableFromAction);
            return completableFromAction;
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNull(completableComplete);
        int i4 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableComplete;
    }

    private static final JsonAdapter<Map<String, Customer>> verifySavedCustomersInSharedPrefs$lambda$6(Lazy<? extends JsonAdapter<Map<String, Customer>>> lazy) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter<Map<String, Customer>> value = lazy.getValue();
        int i4 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return value;
        }
        throw null;
    }

    private static final JsonAdapter verifySavedCustomersInSharedPrefs$lambda$5() {
        ParameterizedType parameterizedTypeNewParameterizedType;
        Moshi moshiFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, String.class, Customer.class);
            moshiFlutterError = MoshiUtilsKt.FlutterError();
        } else {
            Type[] typeArr = new Type[4];
            typeArr[1] = String.class;
            typeArr[0] = Customer.class;
            parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, typeArr);
            moshiFlutterError = MoshiUtilsKt.FlutterError();
        }
        return moshiFlutterError.adapter(parameterizedTypeNewParameterizedType);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051 A[PHI: r1
      0x0051: PHI (r1v14 java.util.Map<java.lang.String, br.com.xpinc.mobile.commons.session.customer.data.model.Customer>) = 
      (r1v13 java.util.Map<java.lang.String, br.com.xpinc.mobile.commons.session.customer.data.model.Customer>)
      (r1v17 java.util.Map<java.lang.String, br.com.xpinc.mobile.commons.session.customer.data.model.Customer>)
     binds: [B:14:0x004f, B:11:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Flowable<kotlin.Pair<java.lang.Boolean, br.com.xpinc.mobile.commons.session.customer.data.model.Customer>> verifySavedCustomersInSharedPrefs() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.domain.SplashIteractor.verifySavedCustomersInSharedPrefs():io.reactivex.Flowable");
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final Flowable<String> getUserIp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Flowable<String> userIp = this.repository.getUserIp();
        int i4 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return userIp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final String getDeepLinkFromDynamicLink(Uri dynamicLinkData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String queryParameter = null;
        if (dynamicLinkData != null) {
            int i5 = i2 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                dynamicLinkData.getQueryParameter(DEEP_LINK_QUERY_KEY);
                queryParameter.hashCode();
                throw null;
            }
            queryParameter = dynamicLinkData.getQueryParameter(DEEP_LINK_QUERY_KEY);
        }
        int i6 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return queryParameter;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final boolean isFirstOpen() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.sharedPreferences.getBoolean(IS_FIRST_OPEN, true);
        int i4 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final String getLastEvent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String string = this.sharedPreferences.getString(LAST_EVENT, "");
        int i4 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final LoginResponse getLastLoggedUser() {
        JSONObject jSONObject;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = this.secureStorage.IsEnabledMessageCompanion(LAST_CREDENTIALS);
        if (strIsEnabledMessageCompanion != null) {
            jSONObject = new JSONObject(strIsEnabledMessageCompanion);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            int i4 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            jSONObject = jSONObject2;
        }
        String strOptString = jSONObject.optString("accessToken", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "");
        String strOptString2 = jSONObject.optString("idToken", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "");
        String strOptString3 = jSONObject.optString("refreshToken", "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "");
        return new LoginResponse(strOptString, strOptString2, strOptString3, "", jSONObject.optString("uniqueId", ""));
    }

    private static final WaitingRoomParams isWaitingRoomEnabled$lambda$14(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        WaitingRoomParams waitingRoomParams = (WaitingRoomParams) function1.invoke(obj);
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return waitingRoomParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Flowable<br.com.xp.carteira.domain.WaitingRoomParams> isWaitingRoomEnabled() throws org.json.JSONException, javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.domain.SplashIteractor.isWaitingRoomEnabled():io.reactivex.Flowable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final WaitingRoomParams isWaitingRoomEnabled$lambda$13(String str, String str2, SplashIteractor splashIteractor, Response response) {
        Integer numValueOf;
        Long lValueOf;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(splashIteractor, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!response.rawResponse.isSuccessful()) {
            splashIteractor.reporter.FlutterError("Waiting room", "Error to retrieve waiting room data");
            return new WaitingRoomParams(false, null, null, null, null, null, 62, null);
        }
        WaitingRoomResponse waitingRoomResponse = (WaitingRoomResponse) response.body;
        boolean z = waitingRoomResponse != null && waitingRoomResponse.getEnabled();
        Integer numValueOf2 = waitingRoomResponse != null ? Integer.valueOf(waitingRoomResponse.getTime()) : null;
        if (waitingRoomResponse != null) {
            int i4 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 46 / 0;
                numValueOf = Integer.valueOf(waitingRoomResponse.getPosition());
            } else {
                numValueOf = Integer.valueOf(waitingRoomResponse.getPosition());
            }
        } else {
            int i6 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            numValueOf = null;
        }
        if (waitingRoomResponse != null) {
            int i8 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            lValueOf = Long.valueOf(waitingRoomResponse.getTimestamp());
        } else {
            lValueOf = null;
        }
        return new WaitingRoomParams(z, str, str2, numValueOf2, numValueOf, lValueOf);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006"}, d2 = {"Lbr/com/xp/carteira/splash/domain/SplashIteractor$Companion;", "", "<init>", "()V", "", "DEEP_LINK_QUERY_KEY", "Ljava/lang/String;", "IS_FIRST_OPEN", SplashIteractor.ID_USED_FOR_LOGIN, SplashIteractor.LAST_EVENT, "LAST_CREDENTIALS", "AUTH_BEARER_KEY", "IS_WAITING_ROOM_ENABLED", "KEY_CONST_CONFIG_STALE", "PREF_LAST_USER_IS_PRIVATE", "PREF_USER_IP", "USERS_MODEL", "IS_MIGRATED", "HOMOL"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final void saveUserIP(String ip) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(ip, "");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(PREF_USER_IP, ip);
        editorEdit.apply();
        int i4 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final void setFirstOpen() {
        SharedPreferences.Editor editorEdit;
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            editorEdit = this.sharedPreferences.edit();
            z = true;
        } else {
            editorEdit = this.sharedPreferences.edit();
            z = false;
        }
        editorEdit.putBoolean(IS_FIRST_OPEN, z);
        editorEdit.apply();
        int i3 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final void setLastEvent(String event) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.putString(LAST_EVENT, event);
            editorEdit.apply();
            int i3 = 92 / 0;
        } else {
            SharedPreferences.Editor editorEdit2 = this.sharedPreferences.edit();
            editorEdit2.putString(LAST_EVENT, event);
            editorEdit2.apply();
        }
        int i4 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
    }

    @Override // br.com.xp.carteira.splash.domain.SplashContract.IInteractor
    public final void clearOldLoginData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.secureStorage.IsEnabledMessage(LAST_CREDENTIALS);
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.putString(AUTH_BEARER_KEY, null);
            editorEdit.apply();
            throw null;
        }
        this.secureStorage.IsEnabledMessage(LAST_CREDENTIALS);
        SharedPreferences.Editor editorEdit2 = this.sharedPreferences.edit();
        editorEdit2.putString(AUTH_BEARER_KEY, null);
        editorEdit2.apply();
        int i3 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void validateConfigStale$lambda$4(SplashIteractor splashIteractor) {
        SharedPreferences.Editor editorEdit;
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(splashIteractor, "");
            editorEdit = splashIteractor.sharedPreferences.edit();
            z = true;
        } else {
            Intrinsics.checkNotNullParameter(splashIteractor, "");
            editorEdit = splashIteractor.sharedPreferences.edit();
            z = false;
        }
        editorEdit.putBoolean(KEY_CONST_CONFIG_STALE, z);
        editorEdit.apply();
        int i3 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    static {
        int i = ColorUtils + 19;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$wMgZqXQaLS4G67SsyOR3St-KJ30, reason: not valid java name */
    public static /* synthetic */ void m90$r8$lambda$wMgZqXQaLS4G67SsyOR3StKJ30(SplashIteractor splashIteractor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        validateConfigStale$lambda$4(splashIteractor);
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        int i5 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ WaitingRoomParams $r8$lambda$rpHHtxCfUhQeCilgE2X4hzysxxc(String str, String str2, SplashIteractor splashIteractor, Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WaitingRoomParams waitingRoomParamsIsWaitingRoomEnabled$lambda$13 = isWaitingRoomEnabled$lambda$13(str, str2, splashIteractor, response);
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return waitingRoomParamsIsWaitingRoomEnabled$lambda$13;
    }

    public static /* synthetic */ Boolean $r8$lambda$kqfi8VXKvj0DG2bDRRqYmbKDNNI(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsUserAuthorized$lambda$0 = isUserAuthorized$lambda$0(response);
        int i4 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolIsUserAuthorized$lambda$0;
    }

    public static /* synthetic */ WaitingRoomParams $r8$lambda$coshyPGRoqRowq3wrJQcw55FilY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WaitingRoomParams waitingRoomParamsIsWaitingRoomEnabled$lambda$14 = isWaitingRoomEnabled$lambda$14(function1, obj);
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return waitingRoomParamsIsWaitingRoomEnabled$lambda$14;
    }

    public static /* synthetic */ JsonAdapter $r8$lambda$P109N1FPlDVbWlXR5CkLJhxGRx0() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter jsonAdapterVerifySavedCustomersInSharedPrefs$lambda$5 = verifySavedCustomersInSharedPrefs$lambda$5();
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return jsonAdapterVerifySavedCustomersInSharedPrefs$lambda$5;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$JvqIweYNdwMqz-VXI7qKBoR5HAI, reason: not valid java name */
    public static /* synthetic */ Boolean m89$r8$lambda$JvqIweYNdwMqzVXI7qKBoR5HAI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return isUserAuthorized$lambda$1(function1, obj);
        }
        isUserAuthorized$lambda$1(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
