package br.com.xp.carteira.splash.domain;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.carteira.domain.WaitingRoomParams;
import br.com.xp.carteira.domain.WaitingRoomResponse;
import br.com.xp.carteira.splash.domain.model.LoginResponse;
import br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/carteira/splash/domain/SplashContract;", "", "IView", "IPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SplashContract {

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u000bH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u001c\u0010\rJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH&¢\u0006\u0004\b\"\u0010\u001aJ\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0002H&¢\u0006\u0004\b$\u0010\u0007"}, d2 = {"Lbr/com/xp/carteira/splash/domain/SplashContract$IInteractor;", "", "Lio/reactivex/Flowable;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "verifySavedCustomersInSharedPrefs", "()Lio/reactivex/Flowable;", "", "getUserIp", "ip", "", "saveUserIP", "(Ljava/lang/String;)V", "isUserAuthorized", "isPrivateUser", "()Z", "Lio/reactivex/Completable;", "validateConfigStale", "()Lio/reactivex/Completable;", "Landroid/net/Uri;", "dynamicLinkData", "getDeepLinkFromDynamicLink", "(Landroid/net/Uri;)Ljava/lang/String;", "isFirstOpen", "setFirstOpen", "()V", "event", "setLastEvent", "getLastEvent", "()Ljava/lang/String;", "Lbr/com/xp/carteira/splash/domain/model/LoginResponse;", "getLastLoggedUser", "()Lbr/com/xp/carteira/splash/domain/model/LoginResponse;", "clearOldLoginData", "Lbr/com/xp/carteira/domain/WaitingRoomParams;", "isWaitingRoomEnabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        void clearOldLoginData();

        String getDeepLinkFromDynamicLink(Uri dynamicLinkData);

        String getLastEvent();

        LoginResponse getLastLoggedUser();

        Flowable<String> getUserIp();

        boolean isFirstOpen();

        boolean isPrivateUser();

        Flowable<Boolean> isUserAuthorized();

        Flowable<WaitingRoomParams> isWaitingRoomEnabled();

        void saveUserIP(String ip);

        void setFirstOpen();

        void setLastEvent(String event);

        Completable validateConfigStale();

        Flowable<Pair<Boolean, Customer>> verifySavedCustomersInSharedPrefs();
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0004"}, d2 = {"Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "", "verifySavedAccountsToLogin", "()V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/os/Bundle;", "extras", "verifyIntentData", "(Landroid/os/Bundle;)V", "validateRemoteConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;", "raspDetectionReport", "startRaspCheck", "(Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;)V", "listenEventbusChannelFlutter", "clearOldLoginData", "trackAppInitialization"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        void clearOldLoginData();

        void listenEventbusChannelFlutter();

        void onActivityResult(int requestCode, int resultCode, Intent data);

        void startRaspCheck(RaspDetectionReport raspDetectionReport);

        void trackAppInitialization();

        Object validateRemoteConfig(Continuation<? super Unit> continuation);

        void verifyIntentData(Bundle extras);

        void verifySavedAccountsToLogin();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0002H&¢\u0006\u0004\b\b\u0010\u0005J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u00022\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/carteira/splash/domain/SplashContract$IRepository;", "", "Lio/reactivex/Flowable;", "", "getUserIp", "()Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "isUserAuthorized", "id", "privateKeyId", "Lbr/com/xp/carteira/domain/WaitingRoomResponse;", "isWaitingRoomEnabled", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Flowable<String> getUserIp();

        Flowable<Response<ResponseBody>> isUserAuthorized();

        Flowable<Response<WaitingRoomResponse>> isWaitingRoomEnabled(String id, String privateKeyId);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\bJ!\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/carteira/splash/domain/SplashContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "Landroid/net/Uri;", "destinationUri", "", "goToPushContent", "(Landroid/net/Uri;)V", "finishVerification", "()V", "logoutUser", "sendScreenName", "startVerifications", "goToHome", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "customer", "", "shouldFinishForResult", "goToLogin", "(Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void finishVerification();

        void goToHome();

        void goToLogin(Customer customer, boolean shouldFinishForResult);

        void goToPushContent(Uri destinationUri);

        void logoutUser();

        void sendScreenName();

        void startVerifications();
    }
}
