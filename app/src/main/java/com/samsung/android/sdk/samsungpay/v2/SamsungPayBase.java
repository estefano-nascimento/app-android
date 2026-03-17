package com.samsung.android.sdk.samsungpay.v2;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.v2.ISStatusListener;
import com.samsung.android.sdk.samsungpay.v2.PartnerRequest;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SamsungPayBase extends SpaySdk {
    private static final int OPT_ACTIVATE_SPAY = 1;
    static final int OPT_ADD_CARD = 11;
    static final int OPT_GET_ALL_CARDS = 10;
    private static final int OPT_GET_SPAY_STATUS = 0;
    static final int OPT_GET_TRANSIT_STATUS = 21;
    private static final int OPT_GET_WALLET_INFO = 2;
    private static final int OPT_GO_TO_UPDATE_PAGE = 3;
    protected static String TAG = "SPAYSDK:SamsungPayBase";
    private Handler mHandlerForInternalListener;
    protected String mPackageName;
    protected StubBase<IInterface> mSamsungPayBaseStub;

    protected abstract StubBase<IInterface> createStub(Context context);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: doGetSamsungPayStatus, reason: merged with bridge method [inline-methods] */
    public abstract void m1265x6794b1c0(IInterface iInterface, PartnerRequest partnerRequest) throws RemoteException;

    protected abstract void doGetWalletInfo(IInterface iInterface, PartnerRequest partnerRequest) throws RemoteException;

    protected abstract void doGoToUpdatePage() throws PackageManager.NameNotFoundException;

    protected SamsungPayBase(Context context, PartnerInfo partnerInfo, String str) {
        super(context, partnerInfo);
        this.mHandlerForInternalListener = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.sdk.samsungpay.v2.SamsungPayBase.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ((StatusListener) message.obj).onSuccess(message.arg1, message.getData());
                    return;
                }
                if (i == 1) {
                    ((StatusListener) message.obj).onFail(message.arg1, message.getData());
                } else {
                    if (i == 2 || i == 4) {
                        return;
                    }
                    String str2 = SamsungPayBase.TAG;
                }
            }
        };
        getVersionName();
        if (!isValidContextAndServiceId(partnerInfo)) {
            throw new NullPointerException("Context and PartnerInfo.serviceId have to be set.");
        }
        this.mSamsungPayBaseStub = createStub(context);
        this.mPackageName = str;
    }

    protected void getSamsungPayStatus(final StatusListener statusListener, SpaySdk.SdkApiLevel sdkApiLevel) {
        assertNotNull(statusListener);
        this.mSamsungPayBaseStub.postRequest(new PartnerRequest.Builder(this, 0, statusListener).setName("getSamsungPayStatus").onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.SamsungPayBase$$ExternalSyntheticLambda4
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1265x6794b1c0(iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.SamsungPayBase$$ExternalSyntheticLambda5
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                SamsungPayBase.lambda$getSamsungPayStatus$1(statusListener, errorType, i, bundle);
            }
        }).create(), sdkApiLevel);
    }

    static /* synthetic */ void lambda$getSamsungPayStatus$1(StatusListener statusListener, ErrorType errorType, int i, Bundle bundle) {
        if (errorType == ErrorType.SPAY_VALIDITY_FAIL) {
            statusListener.onSuccess(i, bundle);
        } else if (errorType == ErrorType.PARTNER_INFO_INVALID) {
            statusListener.onFail(-99, bundle);
        } else {
            statusListener.onFail(SpaySdk.ERROR_INITIATION_FAIL, bundle);
        }
    }

    protected void goToUpdatePage(SpaySdk.SdkApiLevel sdkApiLevel) {
        this.mSamsungPayBaseStub.postRequest(new PartnerRequest.Builder(this, 3, null).setName("goToUpdatePage").needStub(false).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.SamsungPayBase$$ExternalSyntheticLambda0
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1266x4f6163bf(iInterface, partnerRequest);
            }
        }).create(), sdkApiLevel);
    }

    /* JADX INFO: renamed from: lambda$goToUpdatePage$2$com-samsung-android-sdk-samsungpay-v2-SamsungPayBase, reason: not valid java name */
    /* synthetic */ void m1266x4f6163bf(IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        doGoToUpdatePage();
    }

    protected void activateSamsungPay(SpaySdk.SdkApiLevel sdkApiLevel) {
        this.mSamsungPayBaseStub.postRequest(new PartnerRequest.Builder(this, 1, null).setName("activateSamsungPay").needStub(false).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.SamsungPayBase$$ExternalSyntheticLambda1
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1264x31050b58(iInterface, partnerRequest);
            }
        }).create(), sdkApiLevel);
    }

    /* JADX INFO: renamed from: lambda$activateSamsungPay$3$com-samsung-android-sdk-samsungpay-v2-SamsungPayBase, reason: not valid java name */
    /* synthetic */ void m1264x31050b58(IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        doActivateSamsungPay();
    }

    protected void getWalletInfo(List<String> list, final StatusListener statusListener, SpaySdk.SdkApiLevel sdkApiLevel) {
        assertNotNull(statusListener);
        assertNotNull(list);
        StatusListenerInternal statusListenerInternal = new StatusListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 2, statusListener).setName("getWalletInfo").setObj1(list).setObj2(statusListenerInternal).onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.SamsungPayBase$$ExternalSyntheticLambda2
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws RemoteException {
                this.f$0.doGetWalletInfo(iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.SamsungPayBase$$ExternalSyntheticLambda3
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                statusListener.onFail(i, bundle);
            }
        }).create();
        this.mSamsungPayBaseStub.postRequest(partnerRequestCreate, sdkApiLevel);
        statusListenerInternal.set(partnerRequestCreate);
    }

    protected class StatusListenerInternal {
        private static final String TAG = "StatusListenerInternal";
        private WeakReference<PartnerRequest> pReqRef = null;
        private SpayStatusListener spayStatusListener = new SpayStatusListener();

        protected StatusListenerInternal() {
        }

        public void set(PartnerRequest partnerRequest) {
            this.pReqRef = new WeakReference<>(partnerRequest);
        }

        /* JADX INFO: loaded from: classes10.dex */
        class SpayStatusListener extends ISStatusListener.Stub {
            private SpayStatusListener() {
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.ISStatusListener
            public void onSuccess(PartnerInfo partnerInfo, int i, Bundle bundle) throws RemoteException {
                SamsungPayBase.this.sendMsgForStatusListener(StatusListenerInternal.this.pReqRef, 0, i, bundle);
                SamsungPayBase.this.mSamsungPayBaseStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.ISStatusListener
            public void onFail(PartnerInfo partnerInfo, int i, Bundle bundle) throws RemoteException {
                SamsungPayBase.this.sendMsgForStatusListener(StatusListenerInternal.this.pReqRef, 1, i, bundle);
                SamsungPayBase.this.mSamsungPayBaseStub.nextRequest();
            }
        }

        public ISStatusListener getStatusListener() {
            return this.spayStatusListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMsgForStatusListener(WeakReference<PartnerRequest> weakReference, int i, int i2, Bundle bundle) {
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

    private void doActivateSamsungPay() {
        Intent intent = new Intent();
        Context context = this.contextRef.get();
        if (context != null) {
            intent.setComponent(new ComponentName(this.mPackageName, context.getPackageManager().getLaunchIntentForPackage(this.mPackageName).getComponent().getClassName()));
            intent.setFlags(268435456);
            intent.putExtra("activate_sp_from_sdk", true);
            context.startActivity(intent);
        }
        this.mSamsungPayBaseStub.nextRequest();
    }

    protected void setServicePackage(String str) {
        this.mSamsungPayBaseStub.setServicePackage(str);
    }

    protected void checkValidListener(StatusListener statusListener) {
        if (statusListener == null) {
            throw new NullPointerException("Cb is null.You should set first.");
        }
    }
}
