package com.samsung.android.sdk.samsungpay.v2.card;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.ErrorType;
import com.samsung.android.sdk.samsungpay.v2.ISStatusListener;
import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import com.samsung.android.sdk.samsungpay.v2.PartnerInfo;
import com.samsung.android.sdk.samsungpay.v2.PartnerRequest;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.StatusListener;
import com.samsung.android.sdk.samsungpay.v2.StubBase;
import com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.ISCardManager;
import com.samsung.android.sdk.samsungpay.v2.card.ISGetCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.ISInitiateSessionCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class CardManager extends SpaySdk implements AppToAppConstants {
    public static final int ERROR_INVALID_PARAMETER = -504;
    private static final int OPT_ADD_CARD = 2;
    private static final int OPT_ADD_COBADGE_CARD = 7;
    private static final int OPT_GET_ALL_CARDS = 1;
    private static final int OPT_REQUEST_PAY = 4;
    private static final int OPT_UPDATE_ADDITIONAL_SERVICE = 5;
    private static final int OPT_UPDATE_CARD = 6;
    private static final int OPT_VERIFY_CARD_IDV = 3;
    public static final String PUSH_PROVISION_ERROR = "push_provision_error_table";
    private static final String TAG = "SPAYSDK:CardManager";
    private StubBase<ISCardManager> mCardManagerStub;
    protected Handler mHandlerForInternalListener;
    private final Handler mHandlerForSessionCallback;

    public CardManager(Context context, PartnerInfo partnerInfo) {
        super(context, partnerInfo);
        this.mHandlerForInternalListener = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager.1
            AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (message.obj instanceof GetCardListener) {
                        ((GetCardListener) message.obj).onSuccess(message.getData().getParcelableArrayList("KEY_FOR_MESSAGE"));
                        return;
                    }
                    if (message.obj instanceof StatusListener) {
                        ((StatusListener) message.obj).onSuccess(message.arg1, message.getData());
                        return;
                    } else if (message.obj instanceof AddCardListener) {
                        ((AddCardListener) message.obj).onSuccess(message.arg1, (Card) message.getData().getParcelable("KEY_FOR_MESSAGE"));
                        return;
                    } else {
                        if (message.obj instanceof CardListener) {
                            ((CardListener) message.obj).onSuccess(message.arg1, message.getData());
                            return;
                        }
                        return;
                    }
                }
                if (i == 1) {
                    if (message.obj instanceof GetCardListener) {
                        ((GetCardListener) message.obj).onFail(message.arg1, message.getData());
                        return;
                    }
                    if (message.obj instanceof StatusListener) {
                        ((StatusListener) message.obj).onFail(message.arg1, message.getData());
                        return;
                    } else if (message.obj instanceof AddCardListener) {
                        ((AddCardListener) message.obj).onFail(message.arg1, message.getData());
                        return;
                    } else {
                        if (message.obj instanceof CardListener) {
                            ((CardListener) message.obj).onFail(message.arg1, message.getData());
                            return;
                        }
                        return;
                    }
                }
                if (i == 2 && (message.obj instanceof AddCardListener)) {
                    ((AddCardListener) message.obj).onProgress(message.arg1, message.arg2, message.getData());
                }
            }
        };
        this.mHandlerForSessionCallback = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager.2
            AnonymousClass2(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                UpdateServiceSessionCallback updateServiceSessionCallback = (UpdateServiceSessionCallback) message.obj;
                CardListener cardListener = (CardListener) updateServiceSessionCallback.cardListenerRef.get();
                int i = message.what;
                if (i == 0) {
                    if (cardListener != null) {
                        cardListener.onSuccess(message.arg1, message.getData());
                    }
                } else if (i != 1) {
                    if (i == 3) {
                        CardManager.this.showUpdateServiceSheet(updateServiceSessionCallback, message.arg1);
                    }
                } else if (cardListener != null) {
                    cardListener.onFail(message.arg1, message.getData());
                }
            }
        };
        this.mCardManagerStub = new StubBase.Creator().createStub(context, InternalConst.SERVICE_ACTION_CARD, new StubBase.StubCaster() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda1
            @Override // com.samsung.android.sdk.samsungpay.v2.StubBase.StubCaster
            public final IInterface castStub(IBinder iBinder) {
                return ISCardManager.Stub.asInterface(iBinder);
            }
        });
    }

    public final void addCard(final AddCardInfo addCardInfo, final AddCardListener addCardListener) {
        assertNotNull(addCardListener, addCardInfo, addCardInfo.getTokenizationProvider(), addCardInfo.getCardDetail(), addCardInfo.getCardDetail().getString(AddCardInfo.EXTRA_PROVISION_PAYLOAD));
        final AddCardInfoListenerInternal addCardInfoListenerInternal = new AddCardInfoListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 2, addCardListener).setName("addCard").checkApiLevelFor(addCardInfo).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda2
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1270xda70a626(addCardInfo, addCardInfoListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda3
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                addCardListener.onFail(i, bundle);
            }
        }).create();
        addCardInfoListenerInternal.set(partnerRequestCreate);
        this.mCardManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_1_2);
    }

    /* JADX INFO: renamed from: lambda$addCard$0$com-samsung-android-sdk-samsungpay-v2-card-CardManager */
    final /* synthetic */ void m1270xda70a626(AddCardInfo addCardInfo, AddCardInfoListenerInternal addCardInfoListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISCardManager) iInterface).addCard(getPartnerInfo(), addCardInfo, addCardInfoListenerInternal.getAddCardListener());
    }

    public final void addCobadgeCard(final AddCardInfo addCardInfo, final AddCardInfo addCardInfo2, final AddCardListener addCardListener) {
        assertNotNull(addCardListener, addCardInfo, addCardInfo.getTokenizationProvider(), addCardInfo.getCardDetail(), addCardInfo.getCardDetail().getString(AddCardInfo.EXTRA_PROVISION_PAYLOAD));
        assertNotNull(addCardInfo2, addCardInfo2.getTokenizationProvider(), addCardInfo2.getCardDetail(), addCardInfo2.getCardDetail().getString(AddCardInfo.EXTRA_PROVISION_PAYLOAD));
        final AddCardInfoListenerInternal addCardInfoListenerInternal = new AddCardInfoListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 7, addCardListener).setName("addCobadgeCard").checkApiLevelFor(addCardInfo, addCardInfo2).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda7
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1271x7d19ecb5(addCardInfo, addCardInfo2, addCardInfoListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda8
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                addCardListener.onFail(i, bundle);
            }
        }).create();
        addCardInfoListenerInternal.set(partnerRequestCreate);
        this.mCardManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_22);
    }

    /* JADX INFO: renamed from: lambda$addCobadgeCard$2$com-samsung-android-sdk-samsungpay-v2-card-CardManager */
    final /* synthetic */ void m1271x7d19ecb5(AddCardInfo addCardInfo, AddCardInfo addCardInfo2, AddCardInfoListenerInternal addCardInfoListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISCardManager) iInterface).addCobadgeCard(getPartnerInfo(), addCardInfo, addCardInfo2, addCardInfoListenerInternal.getAddCardListener());
    }

    public final void getAllCards(final Bundle bundle, final GetCardListener getCardListener) {
        assertNotNull(getCardListener);
        if (bundle == null) {
            bundle = new Bundle();
        }
        final GetCardListenerInternal getCardListenerInternal = new GetCardListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 1, getCardListener).setName("getAllCards").onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda11
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1272x8953f09b(bundle, getCardListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda12
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle2) {
                getCardListener.onFail(i, bundle2);
            }
        }).create();
        getCardListenerInternal.set(partnerRequestCreate);
        this.mCardManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_15);
    }

    /* JADX INFO: renamed from: lambda$getAllCards$4$com-samsung-android-sdk-samsungpay-v2-card-CardManager */
    final /* synthetic */ void m1272x8953f09b(Bundle bundle, GetCardListenerInternal getCardListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISCardManager) iInterface).getAllCards(getPartnerInfo(), bundle, getCardListenerInternal.getCardListener());
    }

    public final void verifyCardIdv(final IdvVerifyInfo idvVerifyInfo, StatusListener statusListener) {
        assertNotNull(statusListener);
        assertNotNull(idvVerifyInfo);
        final StatusListenerInternal statusListenerInternal = new StatusListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 3, statusListener).setName("verifyCardIdv").checkApiLevelFor(idvVerifyInfo.getCardInfoData()).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda9
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1275x9c975d3f(idvVerifyInfo, statusListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new CardManager$$ExternalSyntheticLambda10(statusListener)).create();
        statusListenerInternal.set(partnerRequestCreate);
        this.mCardManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_1_1);
    }

    /* JADX INFO: renamed from: lambda$verifyCardIdv$6$com-samsung-android-sdk-samsungpay-v2-card-CardManager */
    final /* synthetic */ void m1275x9c975d3f(IdvVerifyInfo idvVerifyInfo, StatusListenerInternal statusListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISCardManager) iInterface).verifyCardIdv(getPartnerInfo(), idvVerifyInfo, statusListenerInternal.getStatusListener());
    }

    public final void updateAdditionalService(final Card card, final CardListener cardListener) {
        assertNotNull(cardListener);
        assertNotNull(card);
        StatusListenerInternal statusListenerInternal = new StatusListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 5, cardListener).setName("updateAdditionalService").checkDuplication(true).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda5
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1273x948de2a(card, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda6
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                cardListener.onFail(i, bundle);
            }
        }).create();
        statusListenerInternal.set(partnerRequestCreate);
        this.mCardManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_1_8);
    }

    /* JADX INFO: renamed from: lambda$updateAdditionalService$8$com-samsung-android-sdk-samsungpay-v2-card-CardManager */
    final /* synthetic */ void m1273x948de2a(Card card, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        if (getPartnerInfo().getData() == null) {
            getPartnerInfo().setData(new Bundle());
        }
        ((ISCardManager) iInterface).initiateSessionWithCardInfo(getPartnerInfo(), new UpdateServiceSessionCallback(partnerRequest).getInitiateSessionCallback(), card);
    }

    @Deprecated
    public final void updateCard(final Card card, final CardListener cardListener) {
        assertNotNull(cardListener);
        assertNotNull(card);
        final StatusListenerInternal statusListenerInternal = new StatusListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 6, cardListener).setName("updateCard").checkDuplication(true).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda0
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1274x4e3b1579(card, statusListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda4
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                cardListener.onFail(i, bundle);
            }
        }).create();
        statusListenerInternal.set(partnerRequestCreate);
        this.mCardManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_2);
    }

    /* JADX INFO: renamed from: lambda$updateCard$10$com-samsung-android-sdk-samsungpay-v2-card-CardManager */
    final /* synthetic */ void m1274x4e3b1579(Card card, StatusListenerInternal statusListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISCardManager) iInterface).updateCard(getPartnerInfo(), card, statusListenerInternal.getStatusListener());
    }

    class GetCardListenerInternal extends InternalListenerBase {
        private static final String TAG = "GetCardListenerInternal";
        private SpayCardListener mSpayGetCardListener;

        private GetCardListenerInternal() {
            super();
            this.mSpayGetCardListener = new SpayCardListener();
        }

        /* synthetic */ GetCardListenerInternal(CardManager cardManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        class SpayCardListener extends ISGetCardListener.Stub {
            private SpayCardListener() {
            }

            /* synthetic */ SpayCardListener(GetCardListenerInternal getCardListenerInternal, AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISGetCardListener
            public void onSuccess(PartnerInfo partnerInfo, List<Card> list) throws RemoteException {
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("KEY_FOR_MESSAGE", (ArrayList) list);
                CardManager.this.sendMsgForGetCardListener(GetCardListenerInternal.this.pReqRef, 0, 0, bundle);
                CardManager.this.mCardManagerStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISGetCardListener
            public void onFail(PartnerInfo partnerInfo, int i, Bundle bundle) throws RemoteException {
                if (GetCardListenerInternal.this.isValidRequest("GetCardListenerInternal onFail")) {
                    CardManager.this.sendMsgForGetCardListener(GetCardListenerInternal.this.pReqRef, 1, i, bundle);
                    CardManager.this.mCardManagerStub.nextRequest();
                }
            }
        }

        protected ISGetCardListener getCardListener() {
            return this.mSpayGetCardListener;
        }
    }

    class StatusListenerInternal extends InternalListenerBase {
        private static final String TAG = "StatusListenerInternal";
        private SpayStatusListener spayStatusListener;

        private StatusListenerInternal() {
            super();
            this.spayStatusListener = new SpayStatusListener();
        }

        /* synthetic */ StatusListenerInternal(CardManager cardManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        class SpayStatusListener extends ISStatusListener.Stub {
            private SpayStatusListener() {
            }

            /* synthetic */ SpayStatusListener(StatusListenerInternal statusListenerInternal, AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.ISStatusListener
            public void onSuccess(PartnerInfo partnerInfo, int i, Bundle bundle) throws RemoteException {
                CardManager.this.sendMsgForStatusListener(StatusListenerInternal.this.pReqRef, 0, i, bundle);
                CardManager.this.mCardManagerStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.ISStatusListener
            public void onFail(PartnerInfo partnerInfo, int i, Bundle bundle) throws RemoteException {
                if (StatusListenerInternal.this.isValidRequest("StatusListenerInternal onFail")) {
                    CardManager.this.sendMsgForStatusListener(StatusListenerInternal.this.pReqRef, 1, i, bundle);
                    CardManager.this.mCardManagerStub.nextRequest();
                }
            }
        }

        public ISStatusListener getStatusListener() {
            return this.spayStatusListener;
        }
    }

    class AddCardInfoListenerInternal extends InternalListenerBase {
        private static final String TAG = "AddCardInfoInternal";
        private SpayAddCardListener spayAddCardListener;

        private AddCardInfoListenerInternal() {
            super();
            this.spayAddCardListener = new SpayAddCardListener();
        }

        /* synthetic */ AddCardInfoListenerInternal(CardManager cardManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        class SpayAddCardListener extends ISAddCardListener.Stub {
            private SpayAddCardListener() {
            }

            /* synthetic */ SpayAddCardListener(AddCardInfoListenerInternal addCardInfoListenerInternal, AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener
            public void onSuccess(int i, Card card) throws RemoteException {
                Bundle bundle = new Bundle();
                bundle.putParcelable("KEY_FOR_MESSAGE", card);
                CardManager.this.sendMsgForAddCardListener(AddCardInfoListenerInternal.this.pReqRef, 0, i, 0, bundle);
                CardManager.this.mCardManagerStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener
            public void onFail(int i, Bundle bundle) throws RemoteException {
                if (AddCardInfoListenerInternal.this.isValidRequest("AddCardInfoInternal onFail")) {
                    CardManager.this.sendMsgForAddCardListener(AddCardInfoListenerInternal.this.pReqRef, 1, i, 0, bundle);
                    CardManager.this.mCardManagerStub.nextRequest();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener
            public void onProgress(int i, int i2, Bundle bundle) {
                if (AddCardInfoListenerInternal.this.isValidRequest("AddCardInfoInternal onProgress")) {
                    CardManager.this.sendMsgForAddCardListener(AddCardInfoListenerInternal.this.pReqRef, 2, i, i2, bundle);
                }
            }
        }

        public ISAddCardListener getAddCardListener() {
            return this.spayAddCardListener;
        }
    }

    static abstract class InternalListenerBase {
        protected WeakReference<PartnerRequest> pReqRef;

        private InternalListenerBase() {
            this.pReqRef = null;
        }

        /* synthetic */ InternalListenerBase(AnonymousClass1 anonymousClass1) {
            this();
        }

        public void set(PartnerRequest partnerRequest) {
            this.pReqRef = new WeakReference<>(partnerRequest);
        }

        public boolean isValidRequest(String str) {
            WeakReference<PartnerRequest> weakReference = this.pReqRef;
            return (weakReference == null || weakReference.get() == null || this.pReqRef.get().isCancelled) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.sdk.samsungpay.v2.card.CardManager$1 */
    class AnonymousClass1 extends Handler {
        AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                if (message.obj instanceof GetCardListener) {
                    ((GetCardListener) message.obj).onSuccess(message.getData().getParcelableArrayList("KEY_FOR_MESSAGE"));
                    return;
                }
                if (message.obj instanceof StatusListener) {
                    ((StatusListener) message.obj).onSuccess(message.arg1, message.getData());
                    return;
                } else if (message.obj instanceof AddCardListener) {
                    ((AddCardListener) message.obj).onSuccess(message.arg1, (Card) message.getData().getParcelable("KEY_FOR_MESSAGE"));
                    return;
                } else {
                    if (message.obj instanceof CardListener) {
                        ((CardListener) message.obj).onSuccess(message.arg1, message.getData());
                        return;
                    }
                    return;
                }
            }
            if (i == 1) {
                if (message.obj instanceof GetCardListener) {
                    ((GetCardListener) message.obj).onFail(message.arg1, message.getData());
                    return;
                }
                if (message.obj instanceof StatusListener) {
                    ((StatusListener) message.obj).onFail(message.arg1, message.getData());
                    return;
                } else if (message.obj instanceof AddCardListener) {
                    ((AddCardListener) message.obj).onFail(message.arg1, message.getData());
                    return;
                } else {
                    if (message.obj instanceof CardListener) {
                        ((CardListener) message.obj).onFail(message.arg1, message.getData());
                        return;
                    }
                    return;
                }
            }
            if (i == 2 && (message.obj instanceof AddCardListener)) {
                ((AddCardListener) message.obj).onProgress(message.arg1, message.arg2, message.getData());
            }
        }
    }

    protected final void sendMsgForGetCardListener(WeakReference<PartnerRequest> weakReference, int i, int i2, Bundle bundle) {
        PartnerRequest partnerRequest;
        if (weakReference == null || (partnerRequest = weakReference.get()) == null) {
            return;
        }
        Message messageObtain = Message.obtain(this.mHandlerForInternalListener);
        messageObtain.obj = partnerRequest.callbackObj;
        messageObtain.what = i;
        messageObtain.setData(bundle);
        if (i == 1) {
            messageObtain.arg1 = i2;
        }
        this.mHandlerForInternalListener.sendMessage(messageObtain);
    }

    protected final void sendMsgForStatusListener(WeakReference<PartnerRequest> weakReference, int i, int i2, Bundle bundle) {
        PartnerRequest partnerRequest;
        if (weakReference == null || (partnerRequest = weakReference.get()) == null) {
            return;
        }
        Message messageObtain = Message.obtain(this.mHandlerForInternalListener);
        messageObtain.obj = partnerRequest.callbackObj;
        messageObtain.what = i;
        messageObtain.arg1 = i2;
        messageObtain.setData(bundle);
        this.mHandlerForInternalListener.sendMessage(messageObtain);
    }

    protected final void sendMsgForAddCardListener(WeakReference<PartnerRequest> weakReference, int i, int i2, int i3, Bundle bundle) {
        PartnerRequest partnerRequest;
        if (weakReference == null || (partnerRequest = weakReference.get()) == null) {
            return;
        }
        Message messageObtain = Message.obtain(this.mHandlerForInternalListener);
        messageObtain.obj = partnerRequest.callbackObj;
        messageObtain.what = i;
        messageObtain.arg1 = i2;
        messageObtain.setData(bundle);
        if (i == 2) {
            messageObtain.arg2 = i3;
        }
        this.mHandlerForInternalListener.sendMessage(messageObtain);
    }

    class UpdateServiceSessionCallback extends InternalListenerBase {
        private static final String TAG = "UpdateServiceCallback";
        private WeakReference<CardListener> cardListenerRef;
        private ComponentName compName;
        private InitiateSessionCallback initiateCallback;

        public UpdateServiceSessionCallback(PartnerRequest partnerRequest) {
            super();
            this.compName = null;
            this.initiateCallback = new InitiateSessionCallback();
            set(partnerRequest);
            this.cardListenerRef = new WeakReference<>((CardListener) partnerRequest.callbackObj);
        }

        class InitiateSessionCallback extends ISInitiateSessionCallback.Stub {
            private InitiateSessionCallback() {
            }

            /* synthetic */ InitiateSessionCallback(UpdateServiceSessionCallback updateServiceSessionCallback, AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISInitiateSessionCallback
            public void onSessionCompleted(Bundle bundle) {
                String string = bundle.getString("packageName");
                String string2 = bundle.getString(InternalConst.EXTRA_CLASS_NAME);
                UpdateServiceSessionCallback.this.compName = new ComponentName(string, string2);
                int i = bundle.getInt(InternalConst.EXTRA_CALLER_UID);
                Message message = new Message();
                message.what = 3;
                message.obj = UpdateServiceSessionCallback.this;
                message.arg1 = i;
                CardManager.this.mHandlerForSessionCallback.sendMessage(message);
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISInitiateSessionCallback
            public void onSessionFailed(int i, Bundle bundle) {
                if (UpdateServiceSessionCallback.this.isValidRequest("UpdateServiceCallback onSessionFailed")) {
                    Message message = new Message();
                    message.what = 1;
                    Bundle bundle2 = new Bundle(bundle);
                    message.obj = UpdateServiceSessionCallback.this;
                    message.arg1 = i;
                    message.setData(bundle2);
                    CardManager.this.mHandlerForSessionCallback.sendMessage(message);
                }
                CardManager.this.mCardManagerStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISInitiateSessionCallback
            public void onAuthenticationApproved(int i, Bundle bundle) {
                Message message = new Message();
                message.what = 0;
                Bundle bundle2 = new Bundle(bundle);
                message.obj = UpdateServiceSessionCallback.this;
                message.arg1 = i;
                message.setData(bundle2);
                CardManager.this.mHandlerForSessionCallback.sendMessage(message);
                CardManager.this.mCardManagerStub.nextRequest();
            }
        }

        public InitiateSessionCallback getInitiateSessionCallback() {
            return this.initiateCallback;
        }
    }

    public void showUpdateServiceSheet(UpdateServiceSessionCallback updateServiceSessionCallback, int i) {
        Context context = this.contextRef.get();
        if (context != null) {
            try {
                Intent intent = new Intent();
                if (context instanceof Activity) {
                    intent.setFlags(536870912);
                } else {
                    intent.setFlags(268435456);
                }
                intent.setComponent(updateServiceSessionCallback.compName);
                intent.putExtra(InternalConst.EXTRA_CALLER_UID, i);
                intent.putExtra("sdkVersion", 2);
                context.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                CardListener cardListener = (CardListener) updateServiceSessionCallback.cardListenerRef.get();
                if (cardListener != null) {
                    cardListener.onFail(-1, new Bundle());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.sdk.samsungpay.v2.card.CardManager$2 */
    class AnonymousClass2 extends Handler {
        AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            UpdateServiceSessionCallback updateServiceSessionCallback = (UpdateServiceSessionCallback) message.obj;
            CardListener cardListener = (CardListener) updateServiceSessionCallback.cardListenerRef.get();
            int i = message.what;
            if (i == 0) {
                if (cardListener != null) {
                    cardListener.onSuccess(message.arg1, message.getData());
                }
            } else if (i != 1) {
                if (i == 3) {
                    CardManager.this.showUpdateServiceSheet(updateServiceSessionCallback, message.arg1);
                }
            } else if (cardListener != null) {
                cardListener.onFail(message.arg1, message.getData());
            }
        }
    }

    protected final void setServicePackage(String str) {
        this.mCardManagerStub.setServicePackage(str);
    }
}
