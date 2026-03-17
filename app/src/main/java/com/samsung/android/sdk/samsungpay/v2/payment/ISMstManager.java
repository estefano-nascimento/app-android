package com.samsung.android.sdk.samsungpay.v2.payment;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.v2.PartnerInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.ISEncryptionKeyListener;
import com.samsung.android.sdk.samsungpay.v2.payment.ISMstPaymentListener;
import com.samsung.android.sdk.samsungpay.v2.payment.ISTransactionResultListener;

/* JADX INFO: loaded from: classes10.dex */
public interface ISMstManager extends IInterface {

    public static class Default implements ISMstManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
        public void getTokenEncryptionKey(PartnerInfo partnerInfo, ISEncryptionKeyListener iSEncryptionKeyListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
        public void sendTransactionResultInfo(PartnerInfo partnerInfo, TransactionResultInfo transactionResultInfo, ISTransactionResultListener iSTransactionResultListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
        public void startMST(PartnerInfo partnerInfo, MstPaymentInfo mstPaymentInfo, ISMstPaymentListener iSMstPaymentListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
        public void stopMST(PartnerInfo partnerInfo, ISMstPaymentListener iSMstPaymentListener) throws RemoteException {
        }
    }

    void getTokenEncryptionKey(PartnerInfo partnerInfo, ISEncryptionKeyListener iSEncryptionKeyListener) throws RemoteException;

    void sendTransactionResultInfo(PartnerInfo partnerInfo, TransactionResultInfo transactionResultInfo, ISTransactionResultListener iSTransactionResultListener) throws RemoteException;

    void startMST(PartnerInfo partnerInfo, MstPaymentInfo mstPaymentInfo, ISMstPaymentListener iSMstPaymentListener) throws RemoteException;

    void stopMST(PartnerInfo partnerInfo, ISMstPaymentListener iSMstPaymentListener) throws RemoteException;

    public static abstract class Stub extends Binder implements ISMstManager {
        private static final String DESCRIPTOR = "com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager";
        static final int TRANSACTION_getTokenEncryptionKey = 1;
        static final int TRANSACTION_sendTransactionResultInfo = 4;
        static final int TRANSACTION_startMST = 2;
        static final int TRANSACTION_stopMST = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISMstManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISMstManager)) {
                return (ISMstManager) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                getTokenEncryptionKey(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, ISEncryptionKeyListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                startMST(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MstPaymentInfo.CREATOR.createFromParcel(parcel) : null, ISMstPaymentListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                stopMST(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, ISMstPaymentListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 4) {
                if (i == 1598968902) {
                    parcel2.writeString(DESCRIPTOR);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(DESCRIPTOR);
            sendTransactionResultInfo(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? TransactionResultInfo.CREATOR.createFromParcel(parcel) : null, ISTransactionResultListener.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        static class Proxy implements ISMstManager {
            public static ISMstManager sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
            public void getTokenEncryptionKey(PartnerInfo partnerInfo, ISEncryptionKeyListener iSEncryptionKeyListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (partnerInfo != null) {
                        parcelObtain.writeInt(1);
                        partnerInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSEncryptionKeyListener != null ? iSEncryptionKeyListener.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getTokenEncryptionKey(partnerInfo, iSEncryptionKeyListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
            public void startMST(PartnerInfo partnerInfo, MstPaymentInfo mstPaymentInfo, ISMstPaymentListener iSMstPaymentListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (partnerInfo != null) {
                        parcelObtain.writeInt(1);
                        partnerInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (mstPaymentInfo != null) {
                        parcelObtain.writeInt(1);
                        mstPaymentInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSMstPaymentListener != null ? iSMstPaymentListener.asBinder() : null);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().startMST(partnerInfo, mstPaymentInfo, iSMstPaymentListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
            public void stopMST(PartnerInfo partnerInfo, ISMstPaymentListener iSMstPaymentListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (partnerInfo != null) {
                        parcelObtain.writeInt(1);
                        partnerInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSMstPaymentListener != null ? iSMstPaymentListener.asBinder() : null);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().stopMST(partnerInfo, iSMstPaymentListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISMstManager
            public void sendTransactionResultInfo(PartnerInfo partnerInfo, TransactionResultInfo transactionResultInfo, ISTransactionResultListener iSTransactionResultListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (partnerInfo != null) {
                        parcelObtain.writeInt(1);
                        partnerInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (transactionResultInfo != null) {
                        parcelObtain.writeInt(1);
                        transactionResultInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSTransactionResultListener != null ? iSTransactionResultListener.asBinder() : null);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendTransactionResultInfo(partnerInfo, transactionResultInfo, iSTransactionResultListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }
        }

        public static boolean setDefaultImpl(ISMstManager iSMstManager) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSMstManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSMstManager;
            return true;
        }

        public static ISMstManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
