package com.samsung.android.sdk.samsungpay.enrollment;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes10.dex */
public interface ISEnrollmentCallback extends IInterface {

    public static class Default implements ISEnrollmentCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
        public void onCardEnrolled() throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
        public void onInitiateCompleted(String str) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
        public void onInitiateFailed(int i, String str) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
        public void onReadyEnrollment(String str) throws RemoteException {
        }
    }

    void onCardEnrolled() throws RemoteException;

    void onInitiateCompleted(String str) throws RemoteException;

    void onInitiateFailed(int i, String str) throws RemoteException;

    void onReadyEnrollment(String str) throws RemoteException;

    public static abstract class Stub extends Binder implements ISEnrollmentCallback {
        private static final String DESCRIPTOR = "com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback";
        static final int TRANSACTION_onCardEnrolled = 4;
        static final int TRANSACTION_onInitiateCompleted = 1;
        static final int TRANSACTION_onInitiateFailed = 2;
        static final int TRANSACTION_onReadyEnrollment = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISEnrollmentCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISEnrollmentCallback)) {
                return (ISEnrollmentCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onInitiateCompleted(parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                onInitiateFailed(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                onReadyEnrollment(parcel.readString());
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
            onCardEnrolled();
            parcel2.writeNoException();
            return true;
        }

        static class Proxy implements ISEnrollmentCallback {
            public static ISEnrollmentCallback sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
            public void onInitiateCompleted(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onInitiateCompleted(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
            public void onInitiateFailed(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onInitiateFailed(i, str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
            public void onReadyEnrollment(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onReadyEnrollment(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.enrollment.ISEnrollmentCallback
            public void onCardEnrolled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onCardEnrolled();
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

        public static boolean setDefaultImpl(ISEnrollmentCallback iSEnrollmentCallback) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSEnrollmentCallback == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSEnrollmentCallback;
            return true;
        }

        public static ISEnrollmentCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
