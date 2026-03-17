package com.samsung.android.sdk.samsungpay.v2.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.v2.PartnerInfo;
import com.samsung.android.sdk.samsungpay.v2.service.ISUserInfoCallback;

/* JADX INFO: loaded from: classes10.dex */
public interface ISServiceManager extends IInterface {

    public static class Default implements ISServiceManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.service.ISServiceManager
        public void getUserInfo(PartnerInfo partnerInfo, RequestType[] requestTypeArr, ISUserInfoCallback iSUserInfoCallback) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.service.ISServiceManager
        public void notifyUserSignUpResult(PartnerInfo partnerInfo, String str, boolean z, ISUserInfoCallback iSUserInfoCallback) throws RemoteException {
        }
    }

    void getUserInfo(PartnerInfo partnerInfo, RequestType[] requestTypeArr, ISUserInfoCallback iSUserInfoCallback) throws RemoteException;

    void notifyUserSignUpResult(PartnerInfo partnerInfo, String str, boolean z, ISUserInfoCallback iSUserInfoCallback) throws RemoteException;

    public static abstract class Stub extends Binder implements ISServiceManager {
        private static final String DESCRIPTOR = "com.samsung.android.sdk.samsungpay.v2.service.ISServiceManager";
        static final int TRANSACTION_getUserInfo = 1;
        static final int TRANSACTION_notifyUserSignUpResult = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISServiceManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISServiceManager)) {
                return (ISServiceManager) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                getUserInfo(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, (RequestType[]) parcel.createTypedArray(RequestType.CREATOR), ISUserInfoCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString(DESCRIPTOR);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(DESCRIPTOR);
            notifyUserSignUpResult(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readInt() != 0, ISUserInfoCallback.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        static class Proxy implements ISServiceManager {
            public static ISServiceManager sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.service.ISServiceManager
            public void getUserInfo(PartnerInfo partnerInfo, RequestType[] requestTypeArr, ISUserInfoCallback iSUserInfoCallback) throws RemoteException {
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
                    parcelObtain.writeTypedArray(requestTypeArr, 0);
                    parcelObtain.writeStrongBinder(iSUserInfoCallback != null ? iSUserInfoCallback.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getUserInfo(partnerInfo, requestTypeArr, iSUserInfoCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.service.ISServiceManager
            public void notifyUserSignUpResult(PartnerInfo partnerInfo, String str, boolean z, ISUserInfoCallback iSUserInfoCallback) throws RemoteException {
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
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongBinder(iSUserInfoCallback != null ? iSUserInfoCallback.asBinder() : null);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().notifyUserSignUpResult(partnerInfo, str, z, iSUserInfoCallback);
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

        public static boolean setDefaultImpl(ISServiceManager iSServiceManager) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSServiceManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSServiceManager;
            return true;
        }

        public static ISServiceManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
