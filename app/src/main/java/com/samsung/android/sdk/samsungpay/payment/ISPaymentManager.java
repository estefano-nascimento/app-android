package com.samsung.android.sdk.samsungpay.payment;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.payment.ISPaymentCallback;
import com.samsung.android.sdk.samsungpay.payment.PaymentInfo;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface ISPaymentManager extends IInterface {

    public static class Default implements ISPaymentManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
        public void initiateSession(String str, String str2, PaymentInfo paymentInfo, ISPaymentCallback iSPaymentCallback, IBinder iBinder) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
        public int invalidAddress(int i) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
        public boolean isSamsungPaySetupCompleted() throws RemoteException {
            return false;
        }

        @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
        public List<CardInfo> requestCardType() throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
        public void terminateSession() throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
        public int updateAmount(PaymentInfo.Amount amount) throws RemoteException {
            return 0;
        }
    }

    void initiateSession(String str, String str2, PaymentInfo paymentInfo, ISPaymentCallback iSPaymentCallback, IBinder iBinder) throws RemoteException;

    int invalidAddress(int i) throws RemoteException;

    boolean isSamsungPaySetupCompleted() throws RemoteException;

    List<CardInfo> requestCardType() throws RemoteException;

    void terminateSession() throws RemoteException;

    int updateAmount(PaymentInfo.Amount amount) throws RemoteException;

    public static abstract class Stub extends Binder implements ISPaymentManager {
        private static final String DESCRIPTOR = "com.samsung.android.sdk.samsungpay.payment.ISPaymentManager";
        static final int TRANSACTION_initiateSession = 1;
        static final int TRANSACTION_invalidAddress = 4;
        static final int TRANSACTION_isSamsungPaySetupCompleted = 6;
        static final int TRANSACTION_requestCardType = 5;
        static final int TRANSACTION_terminateSession = 2;
        static final int TRANSACTION_updateAmount = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISPaymentManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISPaymentManager)) {
                return (ISPaymentManager) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    initiateSession(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? PaymentInfo.CREATOR.createFromParcel(parcel) : null, ISPaymentCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    terminateSession();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iUpdateAmount = updateAmount(parcel.readInt() != 0 ? PaymentInfo.Amount.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(iUpdateAmount);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iInvalidAddress = invalidAddress(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iInvalidAddress);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    List<CardInfo> listRequestCardType = requestCardType();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listRequestCardType);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsSamsungPaySetupCompleted = isSamsungPaySetupCompleted();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSamsungPaySetupCompleted ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        static class Proxy implements ISPaymentManager {
            public static ISPaymentManager sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
            public void initiateSession(String str, String str2, PaymentInfo paymentInfo, ISPaymentCallback iSPaymentCallback, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (paymentInfo != null) {
                        parcelObtain.writeInt(1);
                        paymentInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSPaymentCallback != null ? iSPaymentCallback.asBinder() : null);
                    parcelObtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().initiateSession(str, str2, paymentInfo, iSPaymentCallback, iBinder);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
            public void terminateSession() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().terminateSession();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
            public int updateAmount(PaymentInfo.Amount amount) throws RemoteException {
                int iUpdateAmount;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (amount != null) {
                        parcelObtain.writeInt(1);
                        amount.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        iUpdateAmount = Stub.getDefaultImpl().updateAmount(amount);
                    } else {
                        parcelObtain2.readException();
                        iUpdateAmount = parcelObtain2.readInt();
                    }
                    return iUpdateAmount;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
            public int invalidAddress(int i) throws RemoteException {
                int iInvalidAddress;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        iInvalidAddress = Stub.getDefaultImpl().invalidAddress(i);
                    } else {
                        parcelObtain2.readException();
                        iInvalidAddress = parcelObtain2.readInt();
                    }
                    return iInvalidAddress;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
            public List<CardInfo> requestCardType() throws RemoteException {
                List<CardInfo> listCreateTypedArrayList;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        listCreateTypedArrayList = Stub.getDefaultImpl().requestCardType();
                    } else {
                        parcelObtain2.readException();
                        listCreateTypedArrayList = parcelObtain2.createTypedArrayList(CardInfo.CREATOR);
                    }
                    return listCreateTypedArrayList;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.payment.ISPaymentManager
            public boolean isSamsungPaySetupCompleted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isSamsungPaySetupCompleted();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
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

        public static boolean setDefaultImpl(ISPaymentManager iSPaymentManager) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSPaymentManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSPaymentManager;
            return true;
        }

        public static ISPaymentManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
