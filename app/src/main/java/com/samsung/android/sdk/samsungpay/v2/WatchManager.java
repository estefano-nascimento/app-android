package com.samsung.android.sdk.samsungpay.v2;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.v2.ISWatchManager;
import com.samsung.android.sdk.samsungpay.v2.PartnerRequest;
import com.samsung.android.sdk.samsungpay.v2.SamsungPayBase;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.StubBase;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardInfo;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.samsung.android.sdk.samsungpay.v2.card.CardListener;
import com.samsung.android.sdk.samsungpay.v2.card.GetCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.ISGetCardListener;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class WatchManager extends SamsungPayBase implements AppToAppConstants {

    @ParamInfo(since = SpaySdk.SdkApiLevel.LEVEL_2_5)
    public static final String DEVICE_SERIAL_NUM = "deviceSerialNum";
    public static final int ERROR_INVALID_PARAMETER = -504;
    public static final int ERROR_SPAY_PIN_LOCK_SETUP_CANCELED = -701;
    public static final int ERROR_SPAY_WATCH_CONNECTION = -705;
    public static final int ERROR_SPAY_WATCH_PAY_PROGRESS = -704;
    public static final int ERROR_SPAY_WATCH_PIN_LOCK_SETUP_CANCELED = -701;
    public static final int SPAY_WATCH_TAKING_LOG_FOR_REPORT = -703;
    public static final int SPAY_WATCH_UPDATE_IS_ONGOING = -702;
    private Card mCard;
    private List<Card> mCards;
    private Handler mHandlerForInternalListener;

    public WatchManager(Context context, PartnerInfo partnerInfo) {
        super(context, partnerInfo, "com.samsung.android.samsungpay.gear");
        this.mHandlerForInternalListener = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.sdk.samsungpay.v2.WatchManager.1
            AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (message.obj instanceof GetCardListener) {
                        ((GetCardListener) message.obj).onSuccess(WatchManager.this.mCards);
                        return;
                    }
                    if (message.obj instanceof StatusListener) {
                        ((StatusListener) message.obj).onSuccess(message.arg1, message.getData());
                        return;
                    }
                    if (message.obj instanceof AddCardListener) {
                        ((AddCardListener) message.obj).onSuccess(message.arg1, WatchManager.this.mCard);
                        return;
                    } else if (message.obj instanceof CardListener) {
                        ((CardListener) message.obj).onSuccess(message.arg1, message.getData());
                        return;
                    } else {
                        String str = SamsungPayBase.TAG;
                        return;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            String str2 = SamsungPayBase.TAG;
                            return;
                        }
                        return;
                    } else if (message.obj instanceof AddCardListener) {
                        ((AddCardListener) message.obj).onProgress(message.arg1, message.arg2, message.getData());
                        return;
                    } else {
                        String str3 = SamsungPayBase.TAG;
                        return;
                    }
                }
                if (message.obj instanceof GetCardListener) {
                    ((GetCardListener) message.obj).onFail(message.arg1, message.getData());
                    return;
                }
                if (message.obj instanceof StatusListener) {
                    ((StatusListener) message.obj).onFail(message.arg1, message.getData());
                    return;
                }
                if (message.obj instanceof AddCardListener) {
                    ((AddCardListener) message.obj).onFail(message.arg1, message.getData());
                } else if (message.obj instanceof CardListener) {
                    ((CardListener) message.obj).onFail(message.arg1, message.getData());
                } else {
                    String str4 = SamsungPayBase.TAG;
                }
            }
        };
        TAG = "SPAYSDK:WatchManager";
    }

    @Override // com.samsung.android.sdk.samsungpay.v2.SamsungPayBase
    protected final StubBase<IInterface> createStub(Context context) {
        StubBase<IInterface> stubBaseCreateStub = new StubBase.Creator().createStub(context, "com.samsung.android.samsungpay.gear.sdk.v2.service.WatchService", new StubBase.StubCaster() { // from class: com.samsung.android.sdk.samsungpay.v2.WatchManager$$ExternalSyntheticLambda0
            @Override // com.samsung.android.sdk.samsungpay.v2.StubBase.StubCaster
            public final IInterface castStub(IBinder iBinder) {
                return ISWatchManager.Stub.asInterface(iBinder);
            }
        });
        stubBaseCreateStub.setServicePackage("com.samsung.android.samsungpay.gear");
        return stubBaseCreateStub;
    }

    public final void getSamsungPayStatus(StatusListener statusListener) {
        super.getSamsungPayStatus(statusListener, SpaySdk.SdkApiLevel.LEVEL_2_5);
    }

    public final void goToUpdatePage() {
        super.goToUpdatePage(SpaySdk.SdkApiLevel.LEVEL_2_5);
    }

    public final void activateSamsungPay() {
        super.activateSamsungPay(SpaySdk.SdkApiLevel.LEVEL_2_5);
    }

    public final void getWalletInfo(List<String> list, StatusListener statusListener) {
        super.getWalletInfo(list, statusListener, SpaySdk.SdkApiLevel.LEVEL_2_5);
    }

    public final void addCard(final AddCardInfo addCardInfo, final AddCardListener addCardListener) {
        assertNotNull(addCardListener);
        assertNotNull(addCardInfo);
        assertNotNull(addCardInfo.getTokenizationProvider());
        assertNotNull(addCardInfo.getCardDetail());
        assertNotNull(addCardInfo.getCardDetail().getString(AddCardInfo.EXTRA_PROVISION_PAYLOAD));
        final AddCardInfoListenerInternal addCardInfoListenerInternal = new AddCardInfoListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 11, addCardListener).setName("WatchManager addCard").checkApiLevelFor(addCardInfo).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.WatchManager$$ExternalSyntheticLambda1
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1268x1f066204(addCardInfo, addCardInfoListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.WatchManager$$ExternalSyntheticLambda2
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                addCardListener.onFail(i, bundle);
            }
        }).create();
        addCardInfoListenerInternal.set(partnerRequestCreate);
        this.mSamsungPayBaseStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_17);
    }

    /* JADX INFO: renamed from: lambda$addCard$0$com-samsung-android-sdk-samsungpay-v2-WatchManager */
    final /* synthetic */ void m1268x1f066204(AddCardInfo addCardInfo, AddCardInfoListenerInternal addCardInfoListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISWatchManager) iInterface).addCard(getPartnerInfo(), addCardInfo, addCardInfoListenerInternal.getAddCardListener());
    }

    public final void getAllCards(final Bundle bundle, final GetCardListener getCardListener) {
        assertNotNull(getCardListener);
        if (bundle == null) {
            bundle = new Bundle();
        }
        final GetCardListenerInternal getCardListenerInternal = new GetCardListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 10, getCardListener).setName("WatchManager getAllCards").onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.WatchManager$$ExternalSyntheticLambda3
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1269x6001fa3b(bundle, getCardListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.WatchManager$$ExternalSyntheticLambda4
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle2) {
                getCardListener.onFail(i, bundle2);
            }
        }).create();
        getCardListenerInternal.set(partnerRequestCreate);
        this.mSamsungPayBaseStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_13);
    }

    /* JADX INFO: renamed from: lambda$getAllCards$2$com-samsung-android-sdk-samsungpay-v2-WatchManager */
    final /* synthetic */ void m1269x6001fa3b(Bundle bundle, GetCardListenerInternal getCardListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISWatchManager) iInterface).getAllCards(getPartnerInfo(), bundle, getCardListenerInternal.getCardListener());
    }

    class GetCardListenerInternal {
        private final String TAG;
        private SpayCardListener mSpayGetCardListener;
        private WeakReference<PartnerRequest> pReqRef;

        private GetCardListenerInternal() {
            this.mSpayGetCardListener = new SpayCardListener();
            this.pReqRef = null;
            this.TAG = GetCardListenerInternal.class.getSimpleName();
        }

        /* synthetic */ GetCardListenerInternal(WatchManager watchManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        public void set(PartnerRequest partnerRequest) {
            this.pReqRef = new WeakReference<>(partnerRequest);
        }

        /* JADX INFO: loaded from: classes10.dex */
        class SpayCardListener extends ISGetCardListener.Stub {
            private SpayCardListener() {
            }

            /* synthetic */ SpayCardListener(GetCardListenerInternal getCardListenerInternal, AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISGetCardListener
            public void onSuccess(PartnerInfo partnerInfo, List<Card> list) throws RemoteException {
                String unused = GetCardListenerInternal.this.TAG;
                WatchManager.this.mCards = list;
                WatchManager.this.sendMsgForGetCardListener(GetCardListenerInternal.this.pReqRef, 0, 0, null);
                WatchManager.this.mSamsungPayBaseStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISGetCardListener
            public void onFail(PartnerInfo partnerInfo, int i, Bundle bundle) throws RemoteException {
                String unused = GetCardListenerInternal.this.TAG;
                WatchManager.this.sendMsgForGetCardListener(GetCardListenerInternal.this.pReqRef, 1, i, bundle);
                WatchManager.this.mSamsungPayBaseStub.nextRequest();
            }
        }

        public ISGetCardListener getCardListener() {
            return this.mSpayGetCardListener;
        }
    }

    class AddCardInfoListenerInternal {
        private final String TAG;
        private WeakReference<PartnerRequest> pReqRef;
        private SpayAddCardListener spayAddCardListener;

        private AddCardInfoListenerInternal() {
            this.TAG = AddCardInfoListenerInternal.class.getSimpleName();
            this.pReqRef = null;
            this.spayAddCardListener = new SpayAddCardListener();
        }

        /* synthetic */ AddCardInfoListenerInternal(WatchManager watchManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        public void set(PartnerRequest partnerRequest) {
            this.pReqRef = new WeakReference<>(partnerRequest);
        }

        /* JADX INFO: loaded from: classes10.dex */
        class SpayAddCardListener extends ISAddCardListener.Stub {
            private SpayAddCardListener() {
            }

            /* synthetic */ SpayAddCardListener(AddCardInfoListenerInternal addCardInfoListenerInternal, AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener
            public void onSuccess(int i, Card card) throws RemoteException {
                String unused = AddCardInfoListenerInternal.this.TAG;
                WatchManager.this.mCard = card;
                WatchManager.this.sendMsgForAddCardListener(AddCardInfoListenerInternal.this.pReqRef, 0, i, 0, null);
                WatchManager.this.mSamsungPayBaseStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener
            public void onFail(int i, Bundle bundle) throws RemoteException {
                String unused = AddCardInfoListenerInternal.this.TAG;
                WatchManager.this.sendMsgForAddCardListener(AddCardInfoListenerInternal.this.pReqRef, 1, i, 0, bundle);
                WatchManager.this.mSamsungPayBaseStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener
            public void onProgress(int i, int i2, Bundle bundle) {
                String unused = AddCardInfoListenerInternal.this.TAG;
                WatchManager.this.sendMsgForAddCardListener(AddCardInfoListenerInternal.this.pReqRef, 2, i, i2, bundle);
            }
        }

        public ISAddCardListener getAddCardListener() {
            return this.spayAddCardListener;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.sdk.samsungpay.v2.WatchManager$1 */
    class AnonymousClass1 extends Handler {
        AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                if (message.obj instanceof GetCardListener) {
                    ((GetCardListener) message.obj).onSuccess(WatchManager.this.mCards);
                    return;
                }
                if (message.obj instanceof StatusListener) {
                    ((StatusListener) message.obj).onSuccess(message.arg1, message.getData());
                    return;
                }
                if (message.obj instanceof AddCardListener) {
                    ((AddCardListener) message.obj).onSuccess(message.arg1, WatchManager.this.mCard);
                    return;
                } else if (message.obj instanceof CardListener) {
                    ((CardListener) message.obj).onSuccess(message.arg1, message.getData());
                    return;
                } else {
                    String str = SamsungPayBase.TAG;
                    return;
                }
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        String str2 = SamsungPayBase.TAG;
                        return;
                    }
                    return;
                } else if (message.obj instanceof AddCardListener) {
                    ((AddCardListener) message.obj).onProgress(message.arg1, message.arg2, message.getData());
                    return;
                } else {
                    String str3 = SamsungPayBase.TAG;
                    return;
                }
            }
            if (message.obj instanceof GetCardListener) {
                ((GetCardListener) message.obj).onFail(message.arg1, message.getData());
                return;
            }
            if (message.obj instanceof StatusListener) {
                ((StatusListener) message.obj).onFail(message.arg1, message.getData());
                return;
            }
            if (message.obj instanceof AddCardListener) {
                ((AddCardListener) message.obj).onFail(message.arg1, message.getData());
            } else if (message.obj instanceof CardListener) {
                ((CardListener) message.obj).onFail(message.arg1, message.getData());
            } else {
                String str4 = SamsungPayBase.TAG;
            }
        }
    }

    public void sendMsgForGetCardListener(WeakReference<PartnerRequest> weakReference, int i, int i2, Bundle bundle) {
        PartnerRequest partnerRequest;
        if (weakReference == null || (partnerRequest = weakReference.get()) == null) {
            return;
        }
        Message messageObtain = Message.obtain(this.mHandlerForInternalListener);
        messageObtain.obj = partnerRequest.callbackObj;
        messageObtain.what = i;
        if (i == 1) {
            messageObtain.arg1 = i2;
            messageObtain.setData(bundle);
        }
        this.mHandlerForInternalListener.sendMessage(messageObtain);
    }

    public void sendMsgForAddCardListener(WeakReference<PartnerRequest> weakReference, int i, int i2, int i3, Bundle bundle) {
        PartnerRequest partnerRequest;
        if (weakReference == null || (partnerRequest = weakReference.get()) == null) {
            return;
        }
        Message messageObtain = Message.obtain(this.mHandlerForInternalListener);
        messageObtain.obj = partnerRequest.callbackObj;
        messageObtain.what = i;
        messageObtain.arg1 = i2;
        if (i == 1) {
            messageObtain.setData(bundle);
        } else if (i == 2) {
            messageObtain.arg2 = i3;
            messageObtain.setData(bundle);
        }
        this.mHandlerForInternalListener.sendMessage(messageObtain);
    }

    @Override // com.samsung.android.sdk.samsungpay.v2.SamsungPayBase
    protected final void doGetWalletInfo(IInterface iInterface, PartnerRequest partnerRequest) throws RemoteException {
        SamsungPayBase.StatusListenerInternal statusListenerInternal = (SamsungPayBase.StatusListenerInternal) partnerRequest.obj2;
        ((ISWatchManager) iInterface).getWalletInfo(getPartnerInfo(), (List) partnerRequest.obj1, statusListenerInternal.getStatusListener());
        this.mSamsungPayBaseStub.nextRequest();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.samsung.android.sdk.samsungpay.v2.SamsungPayBase
    /* JADX INFO: renamed from: doGetSamsungPayStatus */
    public final void m1265x6794b1c0(IInterface iInterface, PartnerRequest partnerRequest) throws RemoteException {
        Status samsungPayStatus = ((ISWatchManager) iInterface).getSamsungPayStatus(getPartnerInfo());
        if (samsungPayStatus != null) {
            int status = samsungPayStatus.getStatus();
            if (status == 0 || status == 1 || status == 2) {
                ((StatusListener) partnerRequest.callbackObj).onSuccess(status, samsungPayStatus.getData());
            } else {
                ((StatusListener) partnerRequest.callbackObj).onFail(status, samsungPayStatus.getData());
            }
        }
        this.mSamsungPayBaseStub.nextRequest();
    }

    @Override // com.samsung.android.sdk.samsungpay.v2.SamsungPayBase
    protected final void doGoToUpdatePage() {
        Context context = this.contextRef.get();
        if (context != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse("gearsamsungpay://launch?action=settings&menu=about_samsung_pay"));
            intent.addFlags(268468224);
            context.startActivity(intent);
        }
        this.mSamsungPayBaseStub.nextRequest();
    }
}
