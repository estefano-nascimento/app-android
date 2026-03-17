package com.samsung.android.sdk.samsungpay.v2.payment;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.view.Window;
import android.view.WindowManager;
import com.samsung.android.sdk.samsungpay.v2.ErrorType;
import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import com.samsung.android.sdk.samsungpay.v2.PartnerInfo;
import com.samsung.android.sdk.samsungpay.v2.PartnerRequest;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.StubBase;
import com.samsung.android.sdk.samsungpay.v2.payment.ISEncryptionKeyListener;
import com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager;
import com.samsung.android.sdk.samsungpay.v2.payment.ISMstPaymentListener;
import com.samsung.android.sdk.samsungpay.v2.payment.ISTransactionResultListener;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public final class MstManager extends SpaySdk {
    public static final int ERROR_SPAY_MST_NOT_PREPARED = -602;
    public static final int ERROR_SPAY_MST_OVERSEAS_NOT_SUPPORTED = -601;
    public static final int ERROR_SPAY_USIM_CHANGED = -603;
    private static final int OPT_GET_TOKEN_ENCRYPTION_KEY = 1;
    private static final int OPT_SEND_TRANSACTION = 4;
    private static final int OPT_START_MST = 2;
    private static final int OPT_STOP_MST = 3;
    private static final String TAG = "SPAYSDK:MstManager";
    private SoftReference<Activity> mActivityReference;
    protected Handler mHandlerForInternalListener;
    private StubBase<ISMstManager> mMstManagerStub;
    private SpayPublicKey publicKey;
    private SpayResponseInfo spayResponseInfo;

    public MstManager(Context context, PartnerInfo partnerInfo) {
        super(context, partnerInfo);
        this.mHandlerForInternalListener = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (message.obj instanceof EncryptionKeyListener) {
                        ((EncryptionKeyListener) message.obj).onSuccess(MstManager.this.publicKey);
                        return;
                    } else if (message.obj instanceof MstPaymentListener) {
                        ((MstPaymentListener) message.obj).onSuccess(MstManager.this.spayResponseInfo);
                        return;
                    } else {
                        if (message.obj instanceof TransactionResultListener) {
                            ((TransactionResultListener) message.obj).onSuccess(message.getData());
                            return;
                        }
                        return;
                    }
                }
                if (i != 1) {
                    return;
                }
                if (message.obj instanceof EncryptionKeyListener) {
                    ((EncryptionKeyListener) message.obj).onFail(message.arg1, message.getData());
                } else if (message.obj instanceof MstPaymentListener) {
                    ((MstPaymentListener) message.obj).onFail(message.arg1, message.getData());
                } else if (message.obj instanceof TransactionResultListener) {
                    ((TransactionResultListener) message.obj).onFail(message.arg1, message.getData());
                }
            }
        };
        this.mMstManagerStub = new StubBase.Creator().createStub(context, InternalConst.SERVICE_ACTION_MST, new StubBase.StubCaster() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda9
            @Override // com.samsung.android.sdk.samsungpay.v2.StubBase.StubCaster
            public final IInterface castStub(IBinder iBinder) {
                return ISMstManager.Stub.asInterface(iBinder);
            }
        });
    }

    public final void getTokenEncryptionKey(final EncryptionKeyListener encryptionKeyListener) {
        assertNotNull(encryptionKeyListener);
        final EncryptionKeyListenerInternal encryptionKeyListenerInternal = new EncryptionKeyListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 1, encryptionKeyListener).setName("getTokenEncryptionKey").onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda4
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1276xb1b95344(encryptionKeyListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda5
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                encryptionKeyListener.onFail(i, bundle);
            }
        }).create();
        encryptionKeyListenerInternal.set(partnerRequestCreate);
        this.mMstManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_1);
    }

    /* JADX INFO: renamed from: lambda$getTokenEncryptionKey$0$com-samsung-android-sdk-samsungpay-v2-payment-MstManager, reason: not valid java name */
    final /* synthetic */ void m1276xb1b95344(EncryptionKeyListenerInternal encryptionKeyListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISMstManager) iInterface).getTokenEncryptionKey(getPartnerInfo(), encryptionKeyListenerInternal.getEncryptionKeyListener());
    }

    public final void startMST(Activity activity, final MstPaymentInfo mstPaymentInfo, final MstPaymentListener mstPaymentListener) {
        assertNotNull(mstPaymentListener);
        assertNotNull(mstPaymentInfo);
        this.mActivityReference = new SoftReference<>(activity);
        final MstPaymentListenerInternal mstPaymentListenerInternal = new MstPaymentListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 2, mstPaymentListener).setName("startMST").onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda0
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1278x58a59c95(mstPaymentInfo, mstPaymentListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda1
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                mstPaymentListener.onFail(i, bundle);
            }
        }).create();
        mstPaymentListenerInternal.set(partnerRequestCreate);
        this.mMstManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_1);
    }

    /* JADX INFO: renamed from: lambda$startMST$2$com-samsung-android-sdk-samsungpay-v2-payment-MstManager, reason: not valid java name */
    final /* synthetic */ void m1278x58a59c95(MstPaymentInfo mstPaymentInfo, MstPaymentListenerInternal mstPaymentListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISMstManager) iInterface).startMST(getPartnerInfo(), mstPaymentInfo, mstPaymentListenerInternal.getMstPaymentListener());
        keepScreenOn(true);
    }

    @Deprecated
    public final void stopMST() {
        stopMST(null);
    }

    public final void stopMST(final MstPaymentListener mstPaymentListener) {
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 3, mstPaymentListener).setName("stopMST").onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda2
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1279x6912facd(mstPaymentListener, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda3
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                MstManager.lambda$stopMST$5(mstPaymentListener, errorType, i, bundle);
            }
        }).create();
        this.mMstManagerStub.cancelledPendingTasks(false);
        this.mMstManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_3);
    }

    /* JADX INFO: renamed from: lambda$stopMST$4$com-samsung-android-sdk-samsungpay-v2-payment-MstManager, reason: not valid java name */
    final /* synthetic */ void m1279x6912facd(MstPaymentListener mstPaymentListener, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISMstManager) iInterface).stopMST(getPartnerInfo(), createStopMstListener(mstPaymentListener));
        keepScreenOn(false);
        this.mMstManagerStub.nextRequest();
    }

    static /* synthetic */ void lambda$stopMST$5(MstPaymentListener mstPaymentListener, ErrorType errorType, int i, Bundle bundle) {
        if (mstPaymentListener != null) {
            mstPaymentListener.onFail(i, bundle);
        }
    }

    public final void sendTransactionResultInfo(final TransactionResultInfo transactionResultInfo, final TransactionResultListener transactionResultListener) {
        assertNotNull(transactionResultListener);
        assertNotNull(transactionResultInfo);
        final MstTransactionListenerInternal mstTransactionListenerInternal = new MstTransactionListenerInternal();
        PartnerRequest partnerRequestCreate = new PartnerRequest.Builder(this, 4, transactionResultListener).setName("sendTransactionResultInfo").onExecute(new PartnerRequest.RequestExecutor() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda7
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.RequestExecutor
            public final void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws PackageManager.NameNotFoundException, RemoteException {
                this.f$0.m1277x79e09d96(transactionResultInfo, mstTransactionListenerInternal, iInterface, partnerRequest);
            }
        }).onError(new PartnerRequest.ErrorCatcher() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda8
            @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
            public final void onError(ErrorType errorType, int i, Bundle bundle) {
                transactionResultListener.onFail(i, bundle);
            }
        }).create();
        mstTransactionListenerInternal.set(partnerRequestCreate);
        this.mMstManagerStub.postRequest(partnerRequestCreate, SpaySdk.SdkApiLevel.LEVEL_2_1);
    }

    /* JADX INFO: renamed from: lambda$sendTransactionResultInfo$6$com-samsung-android-sdk-samsungpay-v2-payment-MstManager, reason: not valid java name */
    final /* synthetic */ void m1277x79e09d96(TransactionResultInfo transactionResultInfo, MstTransactionListenerInternal mstTransactionListenerInternal, IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException {
        ((ISMstManager) iInterface).sendTransactionResultInfo(getPartnerInfo(), transactionResultInfo, mstTransactionListenerInternal.getTransactionResultListener());
    }

    protected final void sendMsgForEncryptionKeyListener(WeakReference<PartnerRequest> weakReference, int i, int i2, Bundle bundle) {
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

    protected final void sendMsgForMstPaymentListener(WeakReference<PartnerRequest> weakReference, int i, int i2, Bundle bundle) {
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

    protected final void sendMsgForMstTransactionListener(WeakReference<PartnerRequest> weakReference, int i, int i2, Bundle bundle) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void keepScreenOn(final boolean z) {
        final Activity activity;
        SoftReference<Activity> softReference = this.mActivityReference;
        if (softReference == null || (activity = softReference.get()) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                MstManager.lambda$keepScreenOn$8(activity, z);
            }
        });
    }

    static /* synthetic */ void lambda$keepScreenOn$8(Activity activity, boolean z) {
        if (activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        Window window = activity.getWindow();
        if (z) {
            window.addFlags(524288);
            window.addFlags(128);
        } else {
            window.clearFlags(524288);
            window.clearFlags(128);
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
            Class.forName("android.view.WindowManager$LayoutParams").getField("coverMode").setInt(attributes, z ? 1 : 0);
            window.setAttributes(attributes);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    class EncryptionKeyListenerInternal {
        private static final String TAG = "EncryptionKeyListener";
        private WeakReference<PartnerRequest> pReqRef;
        private SpayEncryptionKeyListener spayEncryptionKeyListener;

        private EncryptionKeyListenerInternal() {
            this.pReqRef = null;
            this.spayEncryptionKeyListener = new SpayEncryptionKeyListener();
        }

        public void set(PartnerRequest partnerRequest) {
            this.pReqRef = new WeakReference<>(partnerRequest);
        }

        class SpayEncryptionKeyListener extends ISEncryptionKeyListener.Stub {
            private SpayEncryptionKeyListener() {
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISEncryptionKeyListener
            public void onSuccess(SpayPublicKey spayPublicKey) throws RemoteException {
                MstManager.this.mMstManagerStub.nextRequest();
                MstManager.this.publicKey = spayPublicKey;
                MstManager.this.sendMsgForEncryptionKeyListener(EncryptionKeyListenerInternal.this.pReqRef, 0, 0, new Bundle());
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISEncryptionKeyListener
            public void onFail(int i, Bundle bundle) throws RemoteException {
                MstManager.this.sendMsgForEncryptionKeyListener(EncryptionKeyListenerInternal.this.pReqRef, 1, i, bundle);
                MstManager.this.mMstManagerStub.nextRequest();
            }
        }

        public ISEncryptionKeyListener getEncryptionKeyListener() {
            return this.spayEncryptionKeyListener;
        }
    }

    class MstPaymentListenerInternal {
        private static final String TAG = "MstPaymentListener";
        private WeakReference<PartnerRequest> pReqRef;
        private SpayMSTPaymentListenerInternal spayMstPaymentListener;

        private MstPaymentListenerInternal() {
            this.pReqRef = null;
            this.spayMstPaymentListener = new SpayMSTPaymentListenerInternal();
        }

        public void set(PartnerRequest partnerRequest) {
            this.pReqRef = new WeakReference<>(partnerRequest);
        }

        class SpayMSTPaymentListenerInternal extends ISMstPaymentListener.Stub {
            private SpayMSTPaymentListenerInternal() {
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstPaymentListener
            public void onSuccess(SpayResponseInfo spayResponseInfo) throws RemoteException {
                spayResponseInfo.getPayMstStatus();
                MstManager.this.spayResponseInfo = spayResponseInfo;
                int payMstStatus = spayResponseInfo.getPayMstStatus();
                if (payMstStatus == 27 || payMstStatus == 21 || payMstStatus == 0) {
                    MstManager.this.mMstManagerStub.nextRequest();
                    MstManager.this.keepScreenOn(false);
                }
                if (payMstStatus == 23 || payMstStatus == 0) {
                    MstManager.this.sendMsgForMstPaymentListener(MstPaymentListenerInternal.this.pReqRef, 0, 0, new Bundle());
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstPaymentListener
            public void onFail(int i, Bundle bundle) throws RemoteException {
                MstManager.this.keepScreenOn(false);
                MstManager.this.sendMsgForMstPaymentListener(MstPaymentListenerInternal.this.pReqRef, 1, i, bundle);
                MstManager.this.mMstManagerStub.nextRequest();
            }
        }

        public ISMstPaymentListener getMstPaymentListener() {
            return this.spayMstPaymentListener;
        }
    }

    class MstTransactionListenerInternal {
        private static final String TAG = "TransactionResult";
        private WeakReference<PartnerRequest> pReqRef;
        private SpayMstTransactionListenerInternal spayMstTransactionListener;

        private MstTransactionListenerInternal() {
            this.pReqRef = null;
            this.spayMstTransactionListener = new SpayMstTransactionListenerInternal();
        }

        public void set(PartnerRequest partnerRequest) {
            this.pReqRef = new WeakReference<>(partnerRequest);
        }

        class SpayMstTransactionListenerInternal extends ISTransactionResultListener.Stub {
            private SpayMstTransactionListenerInternal() {
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISTransactionResultListener
            public void onSuccess(Bundle bundle) throws RemoteException {
                MstManager.this.sendMsgForMstTransactionListener(MstTransactionListenerInternal.this.pReqRef, 0, 0, bundle);
                MstManager.this.mMstManagerStub.nextRequest();
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISTransactionResultListener
            public void onFail(int i, Bundle bundle) throws RemoteException {
                MstManager.this.sendMsgForMstTransactionListener(MstTransactionListenerInternal.this.pReqRef, 1, i, bundle);
                MstManager.this.mMstManagerStub.nextRequest();
            }
        }

        public ISTransactionResultListener getTransactionResultListener() {
            return this.spayMstTransactionListener;
        }
    }

    private ISMstPaymentListener createStopMstListener(final MstPaymentListener mstPaymentListener) {
        return new ISMstPaymentListener.Stub() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.MstManager.2
            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstPaymentListener
            public void onSuccess(SpayResponseInfo spayResponseInfo) {
                MstPaymentListener mstPaymentListener2 = mstPaymentListener;
                if (mstPaymentListener2 != null) {
                    mstPaymentListener2.onSuccess(null);
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstPaymentListener
            public void onFail(int i, Bundle bundle) {
                MstPaymentListener mstPaymentListener2 = mstPaymentListener;
                if (mstPaymentListener2 != null) {
                    mstPaymentListener2.onFail(i, bundle);
                }
            }
        };
    }
}
