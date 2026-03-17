package br.com.xpinc.plugin.digital_wallet;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.plugin.digital_wallet.model.CardNetwork;
import br.com.xpinc.plugin.digital_wallet.model.WalletEnum;
import br.com.xpinc.plugin.digital_wallet.model.WalletPushPayload;
import br.com.xpinc.plugin.digital_wallet.model.WalletSdkInfo;
import br.com.xpinc.plugin.digital_wallet.model.WalletSdkState;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.TapAndPayClient;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;
import com.google.android.gms.tapandpay.issuer.TokenInfo;
import com.google.android.gms.tapandpay.issuer.TokenStatus;
import com.google.android.gms.tapandpay.issuer.UserAddress;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.WalletConstants;
import com.google.gson.Gson;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0012\u001a\u00020\u000bJ\u001a\u0010\u0013\u001a\u00020\u000b2\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u000b2\b\b\u0001\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0019\u001a\u00020\u000b2\b\b\u0001\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u000bJ\u0010\u0010\u001b\u001a\u00020\u000b2\b\b\u0001\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J&\u0010$\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010!0!0%2\u0006\u0010'\u001a\u00020(2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J$\u0010+\u001a\b\u0012\u0004\u0012\u00020,0%2\u0006\u0010-\u001a\u00020,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020(0/H\u0002J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020,0%H\u0002J\u001a\u00101\u001a\u00020\u000b2\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017J\u0006\u00102\u001a\u00020\u000bJ\u0010\u00103\u001a\u00020\u000b2\b\b\u0001\u0010\u0014\u001a\u00020\u0015J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b05J\u0012\u00106\u001a\u00020\u000b2\n\b\u0002\u00107\u001a\u0004\u0018\u00010(J&\u00108\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u0001H9H90%\"\u0004\b\u0000\u00109*\b\u0012\u0004\u0012\u0002H90:H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/GooglePayWalletHandler;", "", "context", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "(Landroid/content/Context;Landroid/app/Activity;)V", "dataChangeListener", "Lcom/google/android/gms/tapandpay/TapAndPay$DataChangedListener;", "dataChangePublisher", "Lio/reactivex/subjects/BehaviorSubject;", "", "disposable", "Lio/reactivex/disposables/Disposable;", "gson", "Lcom/google/gson/Gson;", "tapAndPayClient", "Lcom/google/android/gms/tapandpay/TapAndPayClient;", "activateApp", "addCard", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "checkActiveToken", "deleteToken", "dispose", "finishPreviousAddCard", "getRequest", "Lcom/google/android/gms/tapandpay/issuer/PushTokenizeRequest;", "pushPayload", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletPushPayload;", "getServiceProvider", "", "cardNetwork", "Lbr/com/xpinc/plugin/digital_wallet/model/CardNetwork;", "getTokenStatus", "Lio/reactivex/Single;", "kotlin.jvm.PlatformType", "tokenReferenceId", "", "getUserAddress", "Lcom/google/android/gms/tapandpay/issuer/UserAddress;", "getWalletCardAvailabilityStatus", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "walletSdkInfo", "storedTokenList", "", "getWalletInfo", "getWalletSdkInfo", "removeCardChangeListener", "setCardAsDefault", "setCardChangeListener", "Lio/reactivex/Observable;", "setManualProvisionResponse", "resultState", "toSingle", "T", "Lcom/google/android/gms/tasks/Task;", "Companion", "digital_wallet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GooglePayWalletHandler {
    private static int ArtificialStackFrames = 1;
    private static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCodec;
    private final Context ColorUtils;
    private final BehaviorSubject<Unit> ColorUtilsCompanion;
    private final Activity FlutterError;
    private final TapAndPay.DataChangedListener IsEnabledMessage;
    private final Gson Messages_gKt;
    private Disposable ToggleMessage;
    private final TapAndPayClient WakelockPlusApiCompanion;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a6, code lost:
    
        if (r6.intValue() == 5) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00a8, code lost:
    
        r6 = br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.ToggleMessageCompanion + 47;
        br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.WakelockPlusApi = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b1, code lost:
    
        if ((r6 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00b3, code lost:
    
        r7 = 5 / 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b5, code lost:
    
        return "approved";
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b9, code lost:
    
        return "failure";
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x009c, code lost:
    
        if (r6.intValue() == 2) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object IsEnabledMessage(int r6, int r7, int r8, int r9, java.lang.Object[] r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.IsEnabledMessage(int, int, int, int, java.lang.Object[], int, int):java.lang.Object");
    }

    public GooglePayWalletHandler(Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(activity, "");
        this.ColorUtils = context;
        this.FlutterError = activity;
        TapAndPayClient client = TapAndPay.getClient(context);
        Intrinsics.checkNotNullExpressionValue(client, "");
        this.WakelockPlusApiCompanion = client;
        BehaviorSubject<Unit> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this.ColorUtilsCompanion = behaviorSubjectFlutterError;
        this.IsEnabledMessage = new TapAndPay.DataChangedListener() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda12
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tapandpay.TapAndPay.DataChangedListener
            public final void onDataChanged() {
                int i = 2 % 2;
                int i2 = FlutterError + 21;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    GooglePayWalletHandler.IsEnabledMessage(this.ColorUtilsCompanion);
                    int i3 = 37 / 0;
                } else {
                    GooglePayWalletHandler.IsEnabledMessage(this.ColorUtilsCompanion);
                }
                int i4 = FlutterError + 7;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        this.Messages_gKt = new Gson();
    }

    private static final void ColorUtils(GooglePayWalletHandler googlePayWalletHandler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
        googlePayWalletHandler.ColorUtilsCompanion.onNext(Unit.INSTANCE);
        int i4 = WakelockPlusApi + 31;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(GooglePayWalletHandler googlePayWalletHandler, PushTokenizeRequest pushTokenizeRequest) {
        TapAndPayClient tapAndPayClient;
        Activity activity;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 9;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
            Intrinsics.checkNotNullParameter(pushTokenizeRequest, "");
            tapAndPayClient = googlePayWalletHandler.WakelockPlusApiCompanion;
            activity = googlePayWalletHandler.FlutterError;
            i = 31224;
        } else {
            Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
            Intrinsics.checkNotNullParameter(pushTokenizeRequest, "");
            tapAndPayClient = googlePayWalletHandler.WakelockPlusApiCompanion;
            activity = googlePayWalletHandler.FlutterError;
            i = 1323;
        }
        tapAndPayClient.pushTokenize(activity, pushTokenizeRequest, i);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final boolean ColorUtils(MethodChannel.Result result, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(result, "");
        Intrinsics.checkNotNullParameter(th, "");
        result.success(Boolean.FALSE);
        int i4 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final GooglePayWalletHandler googlePayWalletHandler = (GooglePayWalletHandler) objArr[0];
        MethodCall methodCall = (MethodCall) objArr[1];
        final MethodChannel.Result result = (MethodChannel.Result) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(methodCall, "");
        Intrinsics.checkNotNullParameter(result, "");
        WalletPushPayload walletPushPayload = (WalletPushPayload) googlePayWalletHandler.Messages_gKt.fromJson((String) methodCall.argument("walletPushPayloadJson"), WalletPushPayload.class);
        Intrinsics.checkNotNullExpressionValue(walletPushPayload, "");
        final PushTokenizeRequest pushTokenizeRequestFlutterError = FlutterError(walletPushPayload);
        googlePayWalletHandler.ToggleMessage = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = GooglePayWalletHandler.IsEnabledMessageCompanion(this.IsEnabledMessage, pushTokenizeRequestFlutterError);
                int i5 = FlutterError + 25;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }).doOnComplete(new Action() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = new Object[0];
                int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
                if (i4 == 0) {
                    int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
                    GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1385061114, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), objArr2, iColorUtilsCompanion2, 1385061125);
                    int i5 = 26 / 0;
                } else {
                    int iColorUtilsCompanion3 = LocalStorageInjector.ColorUtilsCompanion();
                    GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1385061114, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), objArr2, iColorUtilsCompanion3, 1385061125);
                }
                int i6 = FlutterError + 3;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 20 / 0;
                }
            }
        }).onErrorComplete(new Predicate() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                boolean zIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    zIsEnabledMessageCompanion = GooglePayWalletHandler.IsEnabledMessageCompanion(result, (Throwable) obj);
                    int i4 = 68 / 0;
                } else {
                    zIsEnabledMessageCompanion = GooglePayWalletHandler.IsEnabledMessageCompanion(result, (Throwable) obj);
                }
                int i5 = ColorUtilsCompanion + 83;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return zIsEnabledMessageCompanion;
            }
        }).subscribe();
        int i2 = WakelockPlusApi + 37;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045 A[PHI: r1
      0x0045: PHI (r1v7 com.google.android.gms.tapandpay.issuer.UserAddress) = 
      (r1v4 com.google.android.gms.tapandpay.issuer.UserAddress)
      (r1v5 com.google.android.gms.tapandpay.issuer.UserAddress)
      (r1v8 com.google.android.gms.tapandpay.issuer.UserAddress)
     binds: [B:8:0x0033, B:11:0x0040, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035 A[PHI: r1 r3
      0x0035: PHI (r1v5 com.google.android.gms.tapandpay.issuer.UserAddress) = (r1v4 com.google.android.gms.tapandpay.issuer.UserAddress), (r1v8 com.google.android.gms.tapandpay.issuer.UserAddress) binds: [B:8:0x0033, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r3v3 int) = (r3v2 int), (r3v11 int) binds: [B:8:0x0033, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.tapandpay.issuer.PushTokenizeRequest FlutterError(br.com.xpinc.plugin.digital_wallet.model.WalletPushPayload r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.ToggleMessageCompanion
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 4
            if (r1 == 0) goto L22
            com.google.android.gms.tapandpay.issuer.UserAddress r1 = IsEnabledMessageCompanion(r5)
            br.com.xpinc.plugin.digital_wallet.model.CardNetwork r3 = r5.getCardNetwork()
            int[] r4 = br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
            if (r3 == 0) goto L45
            goto L35
        L22:
            com.google.android.gms.tapandpay.issuer.UserAddress r1 = IsEnabledMessageCompanion(r5)
            br.com.xpinc.plugin.digital_wallet.model.CardNetwork r3 = r5.getCardNetwork()
            int[] r4 = br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 1
            if (r3 == r4) goto L45
        L35:
            if (r3 == r0) goto L43
            int r3 = br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.ToggleMessageCompanion
            int r3 = r3 + 103
            int r4 = r3 % 128
            br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.WakelockPlusApi = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L45
            goto L46
        L43:
            r0 = 3
            goto L46
        L45:
            r0 = r2
        L46:
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder r2 = new com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder
            r2.<init>()
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder r2 = r2.setNetwork(r0)
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder r0 = r2.setTokenServiceProvider(r0)
            java.lang.String r2 = r5.getHolderName()
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder r0 = r0.setDisplayName(r2)
            java.lang.String r2 = r5.getPayload()
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8
            byte[] r2 = r2.getBytes(r3)
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder r0 = r0.setOpaquePaymentCard(r2)
            java.lang.String r5 = r5.getLast4()
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder r5 = r0.setLastDigits(r5)
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest$Builder r5 = r5.setUserAddress(r1)
            com.google.android.gms.tapandpay.issuer.PushTokenizeRequest r5 = r5.build()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler.FlutterError(br.com.xpinc.plugin.digital_wallet.model.WalletPushPayload):com.google.android.gms.tapandpay.issuer.PushTokenizeRequest");
    }

    private static UserAddress IsEnabledMessageCompanion(WalletPushPayload walletPushPayload) {
        int i = 2 % 2;
        UserAddress.Builder builderNewBuilder = UserAddress.newBuilder();
        String street = walletPushPayload.getAddress().getStreet();
        String number = walletPushPayload.getAddress().getNumber();
        String complement = walletPushPayload.getAddress().getComplement();
        StringBuilder sb = new StringBuilder();
        sb.append(street);
        sb.append(", ");
        sb.append(number);
        sb.append(", ");
        sb.append(complement);
        UserAddress.Builder countryCode = builderNewBuilder.setAddress1(sb.toString()).setCountryCode("BR");
        String city = walletPushPayload.getAddress().getCity();
        if (city == null) {
            int i2 = WakelockPlusApi;
            int i3 = i2 + 99;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 101;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            city = "";
        }
        UserAddress.Builder locality = countryCode.setLocality(city);
        String federatedState = walletPushPayload.getAddress().getFederatedState();
        if (federatedState == null) {
            federatedState = "";
        }
        UserAddress.Builder name = locality.setAdministrativeArea(federatedState).setName(walletPushPayload.getName());
        String phoneNumber = walletPushPayload.getPhoneNumber();
        if (phoneNumber == null) {
            int i7 = WakelockPlusApi + 69;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            phoneNumber = "";
        }
        UserAddress.Builder phoneNumber2 = name.setPhoneNumber(phoneNumber);
        String zipCode = walletPushPayload.getAddress().getZipCode();
        if (zipCode == null) {
            zipCode = "";
        }
        UserAddress userAddressBuild = phoneNumber2.setPostalCode(zipCode).build();
        Intrinsics.checkNotNullExpressionValue(userAddressBuild, "");
        return userAddressBuild;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        GooglePayWalletHandler googlePayWalletHandler = (GooglePayWalletHandler) objArr[0];
        List<String> list = (List) objArr[1];
        WalletSdkInfo walletSdkInfo = (WalletSdkInfo) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(walletSdkInfo, "");
            return googlePayWalletHandler.IsEnabledMessage(walletSdkInfo, list);
        }
        Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        int i3 = 1 / 0;
        return googlePayWalletHandler.IsEnabledMessage(walletSdkInfo, list);
    }

    private static final void IsEnabledMessageCompanion(MethodChannel.Result result, GooglePayWalletHandler googlePayWalletHandler, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(result, "");
        Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
        result.success(googlePayWalletHandler.Messages_gKt.toJson(walletSdkInfo));
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Single<WalletSdkInfo> ToggleMessageCompanion() {
        int i = 2 % 2;
        Task<String> activeWalletId = this.WakelockPlusApiCompanion.getActiveWalletId();
        Intrinsics.checkNotNullExpressionValue(activeWalletId, "");
        Single singleColorUtilsCompanion = ColorUtilsCompanion(activeWalletId);
        Task<String> stableHardwareId = this.WakelockPlusApiCompanion.getStableHardwareId();
        Intrinsics.checkNotNullExpressionValue(stableHardwareId, "");
        Single<WalletSdkInfo> singleOnErrorReturn = Single.zip(singleColorUtilsCompanion, ColorUtilsCompanion(stableHardwareId), new BiFunction() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                IsEnabledMessageCompanion = i3 % 128;
                String str = (String) obj;
                String str2 = (String) obj2;
                if (i3 % 2 != 0) {
                    GooglePayWalletHandler.ColorUtils(str, str2);
                    throw null;
                }
                WalletSdkInfo walletSdkInfoColorUtils = GooglePayWalletHandler.ColorUtils(str, str2);
                int i4 = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 26 / 0;
                }
                return walletSdkInfoColorUtils;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WalletSdkInfo walletSdkInfoFlutterError = GooglePayWalletHandler.FlutterError((Throwable) obj);
                int i5 = ColorUtils + 93;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return walletSdkInfoFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleOnErrorReturn;
        }
        throw null;
    }

    private static final WalletSdkInfo ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        WalletSdkInfo walletSdkInfo = new WalletSdkInfo(str, str2, null, null, null, WalletEnum.GOOGLE_PAY.getValue(), WalletSdkState.READY, false, null, WalletConstants.ERROR_CODE_UNSUPPORTED_API_VERSION, null);
        int i2 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return walletSdkInfo;
        }
        throw null;
    }

    private static final WalletSdkInfo ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        ApiException apiException = th instanceof ApiException ? (ApiException) th : null;
        Integer numValueOf = apiException != null ? Integer.valueOf(apiException.getStatusCode()) : null;
        if (numValueOf != null) {
            int i4 = WakelockPlusApi + 103;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0 ? numValueOf.intValue() == 15002 : numValueOf.intValue() == 6696) {
                WalletSdkInfo walletSdkInfo = new WalletSdkInfo(null, null, null, null, null, WalletEnum.GOOGLE_PAY.getValue(), WalletSdkState.REQUIRE_ACTIVATE, false, null, 415, null);
                int i5 = WakelockPlusApi + 75;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return walletSdkInfo;
            }
        }
        return new WalletSdkInfo(null, null, null, null, null, WalletEnum.GOOGLE_PAY.getValue(), WalletSdkState.NOT_SUPPORTED, false, null, 415, null);
    }

    private final Single<WalletSdkInfo> IsEnabledMessage(final WalletSdkInfo walletSdkInfo, final List<String> list) {
        int i = 2 % 2;
        Task<List<TokenInfo>> taskListTokens = this.WakelockPlusApiCompanion.listTokens();
        Intrinsics.checkNotNullExpressionValue(taskListTokens, "");
        Single<WalletSdkInfo> singleOnErrorReturn = ColorUtilsCompanion(taskListTokens).map(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WalletSdkInfo walletSdkInfoColorUtilsCompanion = GooglePayWalletHandler.ColorUtilsCompanion(walletSdkInfo, list, (List) obj);
                int i5 = FlutterError + 117;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return walletSdkInfoColorUtilsCompanion;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                WalletSdkInfo walletSdkInfoIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    walletSdkInfoIsEnabledMessage = GooglePayWalletHandler.IsEnabledMessage(walletSdkInfo, (Throwable) obj);
                    int i4 = 44 / 0;
                } else {
                    walletSdkInfoIsEnabledMessage = GooglePayWalletHandler.IsEnabledMessage(walletSdkInfo, (Throwable) obj);
                }
                int i5 = IsEnabledMessage + 31;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return walletSdkInfoIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = WakelockPlusApi + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    private static final WalletSdkInfo ColorUtils(WalletSdkInfo walletSdkInfo, List list, List list2) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        List<TokenInfo> list3 = list2;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            z = false;
        } else {
            for (TokenInfo tokenInfo : list3) {
                List list4 = list;
                if (!(list4 instanceof Collection) || (!list4.isEmpty())) {
                    Iterator it = list4.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual((String) it.next(), tokenInfo.getIssuerTokenId())) {
                            int i2 = WakelockPlusApi + 65;
                            int i3 = i2 % 128;
                            ToggleMessageCompanion = i3;
                            int i4 = i2 % 2;
                            int i5 = i3 + 99;
                            WakelockPlusApi = i5 % 128;
                            if (i5 % 2 != 0) {
                                int i6 = 5 / 2;
                            }
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        WalletSdkInfo walletSdkInfoCopy$default = WalletSdkInfo.copy$default(walletSdkInfo, null, null, null, null, null, null, null, z, null, 383, null);
        int i7 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 36 / 0;
        }
        return walletSdkInfoCopy$default;
    }

    private static final WalletSdkInfo ColorUtils(WalletSdkInfo walletSdkInfo, Throwable th) {
        WalletSdkInfo walletSdkInfoCopy$default;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        Intrinsics.checkNotNullParameter(th, "");
        if (walletSdkInfo.getState() == WalletSdkState.REQUIRE_ACTIVATE) {
            int i2 = WakelockPlusApi + 55;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            walletSdkInfoCopy$default = WalletSdkInfo.copy$default(walletSdkInfo, null, null, null, null, null, null, WalletSdkState.REQUIRE_ACTIVATE, false, null, 447, null);
            int i4 = ToggleMessageCompanion + 73;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else {
            walletSdkInfoCopy$default = WalletSdkInfo.copy$default(walletSdkInfo, null, null, null, null, null, null, WalletSdkState.NOT_SUPPORTED, false, null, 447, null);
        }
        int i6 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return walletSdkInfoCopy$default;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.createWallet(this.FlutterError, 1123);
        int i4 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
    }

    public final Observable<Unit> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.registerDataChangedListener(this.IsEnabledMessage);
            return this.ColorUtilsCompanion;
        }
        this.WakelockPlusApiCompanion.registerDataChangedListener(this.IsEnabledMessage);
        BehaviorSubject<Unit> behaviorSubject = this.ColorUtilsCompanion;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        GooglePayWalletHandler googlePayWalletHandler = (GooglePayWalletHandler) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        googlePayWalletHandler.ColorUtilsCompanion.onComplete();
        googlePayWalletHandler.WakelockPlusApiCompanion.removeDataChangedListener(googlePayWalletHandler.IsEnabledMessage);
        int i4 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void IsEnabledMessageCompanion(MethodCall methodCall) {
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 107;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(methodCall, "");
        String str = (String) methodCall.argument("tokenReferenceId");
        String str2 = (String) methodCall.argument("cardNetwork");
        if (str2 == null) {
            int i5 = ToggleMessageCompanion + 101;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            str2 = "";
        }
        int i7 = WhenMappings.$EnumSwitchMapping$0[CardNetwork.valueOf(str2).ordinal()];
        if (i7 == 1 || i7 != 2) {
            i = 4;
        } else {
            int i8 = ToggleMessageCompanion + 23;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            i = 3;
        }
        int i10 = i;
        this.WakelockPlusApiCompanion.tokenize(this.FlutterError, str == null ? "" : str, i10, "Cartão XpInvestimentos", i10, 1323);
    }

    public final void ColorUtils(MethodCall methodCall) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i2 % 128;
        String str = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(methodCall, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(methodCall, "");
        String str2 = (String) methodCall.argument("tokenReferenceId");
        String str3 = (String) methodCall.argument("cardNetwork");
        if (str3 == null) {
            str3 = "";
        }
        CardNetwork cardNetworkValueOf = CardNetwork.valueOf(str3);
        TapAndPayClient tapAndPayClient = this.WakelockPlusApiCompanion;
        Activity activity = this.FlutterError;
        if (str2 == null) {
            int i3 = WakelockPlusApi + 87;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } else {
            str = str2;
        }
        tapAndPayClient.requestSelectToken(activity, str, IsEnabledMessage(cardNetworkValueOf), 1345);
        int i4 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage(MethodCall methodCall) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(methodCall, "");
        String str = (String) methodCall.argument("tokenReferenceId");
        String str2 = (String) methodCall.argument("cardNetwork");
        if (str2 == null) {
            int i4 = ToggleMessageCompanion;
            int i5 = i4 + 97;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 121;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            str2 = "";
        }
        this.WakelockPlusApiCompanion.requestDeleteToken(this.FlutterError, str != null ? str : "", IsEnabledMessage(CardNetwork.valueOf(str2)), 1350);
    }

    public final void ColorUtilsCompanion(MethodCall methodCall) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(methodCall, "");
        String str = (String) methodCall.argument("tokenReferenceId");
        String str2 = (String) methodCall.argument("cardNetwork");
        this.ToggleMessage = str != null ? ColorUtils(str, CardNetwork.valueOf(str2 != null ? str2 : "")).delay(1L, TimeUnit.SECONDS).map(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                String strFlutterError = GooglePayWalletHandler.FlutterError((Integer) obj);
                if (i6 != 0) {
                    int i7 = 94 / 0;
                }
                int i8 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 59 / 0;
                }
                return strFlutterError;
            }
        }).retry(60L).subscribe(new Consumer() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 125;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    GooglePayWalletHandler.ColorUtilsCompanion(this.IsEnabledMessage, (String) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                GooglePayWalletHandler.ColorUtilsCompanion(this.IsEnabledMessage, (String) obj);
                int i6 = ColorUtils + 67;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 57 / 0;
                }
            }
        }, new Consumer() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda18
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion};
                    GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -272260127, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), objArr, LocalStorageInjector.ColorUtilsCompanion(), 272260133);
                    return;
                }
                Object[] objArr2 = {this.IsEnabledMessageCompanion};
                GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -272260127, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), objArr2, LocalStorageInjector.ColorUtilsCompanion(), 272260133);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }) : null;
        int i4 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(GooglePayWalletHandler googlePayWalletHandler, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
        googlePayWalletHandler.ColorUtils(str);
        int i4 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(GooglePayWalletHandler googlePayWalletHandler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
            IsEnabledMessageCompanion(googlePayWalletHandler);
        } else {
            Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
            IsEnabledMessageCompanion(googlePayWalletHandler);
            int i3 = 74 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(GooglePayWalletHandler googlePayWalletHandler) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        googlePayWalletHandler.ColorUtils((String) null);
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
    }

    private void ColorUtils(String str) {
        String str2;
        int i = 2 % 2;
        Intent intent = new Intent();
        Object obj = null;
        if (str == null) {
            int i2 = WakelockPlusApi + 61;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str2 = "declined";
        } else {
            int i3 = WakelockPlusApi + 55;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = str;
        }
        intent.putExtra("STEP_UP_RESPONSE", str2);
        if (str == null) {
            str = "declined";
        }
        intent.putExtra("BANKING_APP_ACTIVATION_RESPONSE", str);
        this.FlutterError.setResult(-1, intent);
        this.FlutterError.finish();
        int i5 = WakelockPlusApi + 49;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        TokenStatus tokenStatus = (TokenStatus) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        if (!singleEmitter.isDisposed()) {
            int i4 = WakelockPlusApi + 45;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            singleEmitter.onSuccess(tokenStatus);
        }
        int i6 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        GooglePayWalletHandler googlePayWalletHandler = (GooglePayWalletHandler) objArr[0];
        CardNetwork cardNetwork = (CardNetwork) objArr[1];
        String str = (String) objArr[2];
        final SingleEmitter singleEmitter = (SingleEmitter) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(googlePayWalletHandler, "");
        Intrinsics.checkNotNullParameter(cardNetwork, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        googlePayWalletHandler.WakelockPlusApiCompanion.getTokenStatus(IsEnabledMessage(cardNetwork), str).addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda14
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                GooglePayWalletHandler.ColorUtils(singleEmitter, (TokenStatus) obj);
                int i5 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 18 / 0;
                }
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                GooglePayWalletHandler.FlutterError(singleEmitter, exc);
                if (i4 != 0) {
                    int i5 = 95 / 0;
                }
            }
        });
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        Exception exc = (Exception) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            singleEmitter.isDisposed();
            throw null;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        if (!singleEmitter.isDisposed()) {
            int i3 = WakelockPlusApi + 85;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            singleEmitter.onError(exc);
            if (i4 == 0) {
                obj.hashCode();
                throw null;
            }
        }
        int i5 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return null;
    }

    private final Single<Integer> ColorUtils(final String str, final CardNetwork cardNetwork) {
        int i = 2 % 2;
        Single<Integer> singleOnErrorReturn = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                GooglePayWalletHandler.IsEnabledMessage(this.FlutterError, cardNetwork, str, singleEmitter);
                int i5 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).map(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
                int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
                Integer num = (Integer) GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 580421190, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{(TokenStatus) obj}, iColorUtilsCompanion2, -580421186);
                int i5 = FlutterError + 105;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return num;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer numIsEnabledMessageCompanion = GooglePayWalletHandler.IsEnabledMessageCompanion((Throwable) obj);
                int i5 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return numIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    private static final Integer FlutterError(TokenStatus tokenStatus) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tokenStatus, "");
        Integer numValueOf = Integer.valueOf(tokenStatus.getTokenState());
        int i4 = WakelockPlusApi + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return numValueOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Integer IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            return -1;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Integer.valueOf(-1);
        throw null;
    }

    private static int IsEnabledMessage(CardNetwork cardNetwork) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i = WhenMappings.$EnumSwitchMapping$0[cardNetwork.ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[cardNetwork.ordinal()]) == 1) {
            i2 = 4;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = WakelockPlusApi + 81;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i2 = 3;
        }
        int i7 = WakelockPlusApi + 107;
        ToggleMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    private static <T> Single<T> ColorUtilsCompanion(final Task<T> task) {
        int i = 2 % 2;
        Single<T> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                GooglePayWalletHandler.ColorUtilsCompanion(task, singleEmitter);
                if (i4 == 0) {
                    int i5 = 50 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = ToggleMessageCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return singleCreate;
    }

    private static final void IsEnabledMessage(SingleEmitter singleEmitter, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(obj);
        } else {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Task task = (Task) objArr[0];
        final SingleEmitter singleEmitter = (SingleEmitter) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(task, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        task.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                GooglePayWalletHandler.ColorUtilsCompanion(singleEmitter, obj);
                if (i4 == 0) {
                    int i5 = 17 / 0;
                }
            }
        });
        task.addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.plugin.digital_wallet.GooglePayWalletHandler$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                GooglePayWalletHandler.IsEnabledMessageCompanion(singleEmitter, exc);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 17 / 0;
        }
        return null;
    }

    private static final void ColorUtilsCompanion(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            singleEmitter.isDisposed();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        if (!singleEmitter.isDisposed()) {
            int i3 = WakelockPlusApi + 17;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            singleEmitter.onError(exc);
        }
        int i5 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Disposable disposable = this.ToggleMessage;
        if (disposable != null) {
            disposable.dispose();
        }
        this.ToggleMessage = null;
        int i3 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/GooglePayWalletHandler$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        GooglePayWalletHandler googlePayWalletHandler = (GooglePayWalletHandler) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(googlePayWalletHandler);
        int i4 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TokenStatus tokenStatus = (TokenStatus) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(tokenStatus);
            throw null;
        }
        Integer numFlutterError = FlutterError(tokenStatus);
        int i3 = WakelockPlusApi + 13;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return numFlutterError;
    }

    public final void ColorUtilsCompanion() {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1647879859, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this}, iColorUtilsCompanion2, 1647879866);
    }

    public final void IsEnabledMessageCompanion(MethodCall methodCall, MethodChannel.Result result) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1302934773, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this, methodCall, result}, iColorUtilsCompanion2, -1302934772);
    }

    public final void IsEnabledMessage(MethodCall methodCall, MethodChannel.Result result) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 192763964, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this, methodCall, result}, iColorUtilsCompanion2, -192763961);
    }

    private static final void IsEnabledMessageCompanion(Task task, SingleEmitter singleEmitter) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 965638224, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{task, singleEmitter}, iColorUtilsCompanion2, -965638224);
    }

    private static final SingleSource IsEnabledMessage(GooglePayWalletHandler googlePayWalletHandler, List list, WalletSdkInfo walletSdkInfo) {
        Object[] objArr = {googlePayWalletHandler, list, walletSdkInfo};
        return (SingleSource) IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -2006706562, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), objArr, LocalStorageInjector.ColorUtilsCompanion(), 2006706567);
    }

    private static final void ColorUtils(SingleEmitter singleEmitter, Exception exc) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1353946193, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{singleEmitter, exc}, iColorUtilsCompanion2, -1353946191);
    }

    private static final void ColorUtilsCompanion(SingleEmitter singleEmitter, TokenStatus tokenStatus) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1781459069, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{singleEmitter, tokenStatus}, iColorUtilsCompanion2, -1781459061);
    }

    private static final void ColorUtils(GooglePayWalletHandler googlePayWalletHandler, CardNetwork cardNetwork, String str, SingleEmitter singleEmitter) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1418111100, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{googlePayWalletHandler, cardNetwork, str, singleEmitter}, iColorUtilsCompanion2, 1418111109);
    }

    private static final String IsEnabledMessageCompanion(Integer num) {
        Object[] objArr = {num};
        return (String) IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1115474378, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), objArr, LocalStorageInjector.ColorUtilsCompanion(), 1115474388);
    }

    static {
        int i = WakelockPlusApiCodec + 25;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtils(SingleEmitter singleEmitter, TokenStatus tokenStatus) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
            IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1781459069, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{singleEmitter, tokenStatus}, iColorUtilsCompanion2, -1781459061);
            throw null;
        }
        int iColorUtilsCompanion3 = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1781459069, iColorUtilsCompanion3, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{singleEmitter, tokenStatus}, iColorUtilsCompanion4, -1781459061);
        int i3 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(GooglePayWalletHandler googlePayWalletHandler, List list, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[3];
        if (i2 % 2 != 0) {
            objArr[0] = googlePayWalletHandler;
            objArr[1] = list;
            objArr[2] = walletSdkInfo;
            int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        objArr[0] = googlePayWalletHandler;
        objArr[1] = list;
        objArr[2] = walletSdkInfo;
        int iColorUtilsCompanion3 = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = LocalStorageInjector.ColorUtilsCompanion();
        SingleSource singleSource = (SingleSource) IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -2006706562, iColorUtilsCompanion3, LocalStorageInjector.ColorUtilsCompanion(), objArr, iColorUtilsCompanion4, 2006706567);
        int i3 = WakelockPlusApi + 41;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    public static /* synthetic */ WalletSdkInfo FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        WalletSdkInfo walletSdkInfoColorUtilsCompanion = ColorUtilsCompanion(th);
        int i4 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return walletSdkInfoColorUtilsCompanion;
    }

    public static /* synthetic */ Integer ColorUtilsCompanion(TokenStatus tokenStatus) {
        Object[] objArr = {tokenStatus};
        return (Integer) IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 580421190, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), objArr, LocalStorageInjector.ColorUtilsCompanion(), -580421186);
    }

    public static /* synthetic */ void FlutterError(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
            IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1353946193, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{singleEmitter, exc}, iColorUtilsCompanion2, -1353946191);
            return;
        }
        int iColorUtilsCompanion3 = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1353946193, iColorUtilsCompanion3, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{singleEmitter, exc}, iColorUtilsCompanion4, -1353946191);
        int i3 = 15 / 0;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(MethodChannel.Result result, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(result, th);
        int i4 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    public static /* synthetic */ WalletSdkInfo ColorUtils(String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(str, str2);
        }
        ColorUtilsCompanion(str, str2);
        throw null;
    }

    public static /* synthetic */ Integer IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage(th);
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return numIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(GooglePayWalletHandler googlePayWalletHandler, PushTokenizeRequest pushTokenizeRequest) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(googlePayWalletHandler, pushTokenizeRequest);
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessage(GooglePayWalletHandler googlePayWalletHandler) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(googlePayWalletHandler);
        int i4 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion() {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1385061114, iColorUtilsCompanion, iColorUtilsCompanion3, new Object[0], iColorUtilsCompanion2, 1385061125);
    }

    public static /* synthetic */ void ColorUtilsCompanion(Task task, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 965638224, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{task, singleEmitter}, iColorUtilsCompanion2, -965638224);
        int i4 = ToggleMessageCompanion + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(GooglePayWalletHandler googlePayWalletHandler) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -272260127, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{googlePayWalletHandler}, iColorUtilsCompanion2, 272260133);
    }

    public static /* synthetic */ WalletSdkInfo IsEnabledMessage(WalletSdkInfo walletSdkInfo, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(walletSdkInfo, th);
        }
        ColorUtils(walletSdkInfo, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ WalletSdkInfo ColorUtilsCompanion(WalletSdkInfo walletSdkInfo, List list, List list2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        WalletSdkInfo walletSdkInfoColorUtils = ColorUtils(walletSdkInfo, list, list2);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        return walletSdkInfoColorUtils;
    }

    public static /* synthetic */ void ColorUtilsCompanion(GooglePayWalletHandler googlePayWalletHandler, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(googlePayWalletHandler, str);
        int i4 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(GooglePayWalletHandler googlePayWalletHandler, CardNetwork cardNetwork, String str, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
        IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1418111100, iColorUtilsCompanion, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{googlePayWalletHandler, cardNetwork, str, singleEmitter}, iColorUtilsCompanion2, 1418111109);
        int i4 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SingleEmitter singleEmitter, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(singleEmitter, obj);
        int i4 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ String FlutterError(Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
            throw null;
        }
        int iColorUtilsCompanion3 = LocalStorageInjector.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = LocalStorageInjector.ColorUtilsCompanion();
        String str = (String) IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1115474378, iColorUtilsCompanion3, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{num}, iColorUtilsCompanion4, 1115474388);
        int i3 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[CardNetwork.values().length];
            iArr[CardNetwork.VISA.ordinal()] = 1;
            iArr[CardNetwork.MASTERCARD.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int i = ColorUtils + 101;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 67 / 0;
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(singleEmitter, exc);
        int i4 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(MethodChannel.Result result, GooglePayWalletHandler googlePayWalletHandler, WalletSdkInfo walletSdkInfo) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(result, googlePayWalletHandler, walletSdkInfo);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
