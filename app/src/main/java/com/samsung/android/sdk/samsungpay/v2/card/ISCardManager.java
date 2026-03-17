package com.samsung.android.sdk.samsungpay.v2.card;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.v2.ISStatusListener;
import com.samsung.android.sdk.samsungpay.v2.PartnerInfo;
import com.samsung.android.sdk.samsungpay.v2.card.ISAddCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.ISGetCardListener;
import com.samsung.android.sdk.samsungpay.v2.card.ISInitiateSessionCallback;

/* JADX INFO: loaded from: classes10.dex */
public interface ISCardManager extends IInterface {

    public static class Default implements ISCardManager {
        @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
        public void addCard(PartnerInfo partnerInfo, AddCardInfo addCardInfo, ISAddCardListener iSAddCardListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
        public void addCobadgeCard(PartnerInfo partnerInfo, AddCardInfo addCardInfo, AddCardInfo addCardInfo2, ISAddCardListener iSAddCardListener) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
        public void getAllCards(PartnerInfo partnerInfo, Bundle bundle, ISGetCardListener iSGetCardListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
        public void initiateSessionWithCardInfo(PartnerInfo partnerInfo, ISInitiateSessionCallback iSInitiateSessionCallback, Card card) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
        public void terminateSession() throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
        public void updateCard(PartnerInfo partnerInfo, Card card, ISStatusListener iSStatusListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
        public void verifyCardIdv(PartnerInfo partnerInfo, IdvVerifyInfo idvVerifyInfo, ISStatusListener iSStatusListener) throws RemoteException {
        }
    }

    void addCard(PartnerInfo partnerInfo, AddCardInfo addCardInfo, ISAddCardListener iSAddCardListener) throws RemoteException;

    void addCobadgeCard(PartnerInfo partnerInfo, AddCardInfo addCardInfo, AddCardInfo addCardInfo2, ISAddCardListener iSAddCardListener) throws RemoteException;

    void getAllCards(PartnerInfo partnerInfo, Bundle bundle, ISGetCardListener iSGetCardListener) throws RemoteException;

    void initiateSessionWithCardInfo(PartnerInfo partnerInfo, ISInitiateSessionCallback iSInitiateSessionCallback, Card card) throws RemoteException;

    void terminateSession() throws RemoteException;

    void updateCard(PartnerInfo partnerInfo, Card card, ISStatusListener iSStatusListener) throws RemoteException;

    void verifyCardIdv(PartnerInfo partnerInfo, IdvVerifyInfo idvVerifyInfo, ISStatusListener iSStatusListener) throws RemoteException;

    public static abstract class Stub extends Binder implements ISCardManager {
        private static final String DESCRIPTOR = "com.samsung.android.sdk.samsungpay.v2.card.ISCardManager";
        static final int TRANSACTION_addCard = 3;
        static final int TRANSACTION_addCobadgeCard = 7;
        static final int TRANSACTION_getAllCards = 1;
        static final int TRANSACTION_initiateSessionWithCardInfo = 4;
        static final int TRANSACTION_terminateSession = 5;
        static final int TRANSACTION_updateCard = 6;
        static final int TRANSACTION_verifyCardIdv = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISCardManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISCardManager)) {
                return (ISCardManager) iInterfaceQueryLocalInterface;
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
                    getAllCards(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, ISGetCardListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    verifyCardIdv(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? IdvVerifyInfo.CREATOR.createFromParcel(parcel) : null, ISStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    addCard(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? AddCardInfo.CREATOR.createFromParcel(parcel) : null, ISAddCardListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    initiateSessionWithCardInfo(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, ISInitiateSessionCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? Card.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    terminateSession();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    updateCard(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? Card.CREATOR.createFromParcel(parcel) : null, ISStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    addCobadgeCard(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? AddCardInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? AddCardInfo.CREATOR.createFromParcel(parcel) : null, ISAddCardListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        static class Proxy implements ISCardManager {
            public static ISCardManager sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
            public void getAllCards(PartnerInfo partnerInfo, Bundle bundle, ISGetCardListener iSGetCardListener) throws RemoteException {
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
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSGetCardListener != null ? iSGetCardListener.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getAllCards(partnerInfo, bundle, iSGetCardListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
            public void verifyCardIdv(PartnerInfo partnerInfo, IdvVerifyInfo idvVerifyInfo, ISStatusListener iSStatusListener) throws RemoteException {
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
                    if (idvVerifyInfo != null) {
                        parcelObtain.writeInt(1);
                        idvVerifyInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSStatusListener != null ? iSStatusListener.asBinder() : null);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().verifyCardIdv(partnerInfo, idvVerifyInfo, iSStatusListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
            public void addCard(PartnerInfo partnerInfo, AddCardInfo addCardInfo, ISAddCardListener iSAddCardListener) throws RemoteException {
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
                    if (addCardInfo != null) {
                        parcelObtain.writeInt(1);
                        addCardInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSAddCardListener != null ? iSAddCardListener.asBinder() : null);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addCard(partnerInfo, addCardInfo, iSAddCardListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
            public void initiateSessionWithCardInfo(PartnerInfo partnerInfo, ISInitiateSessionCallback iSInitiateSessionCallback, Card card) throws RemoteException {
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
                    parcelObtain.writeStrongBinder(iSInitiateSessionCallback != null ? iSInitiateSessionCallback.asBinder() : null);
                    if (card != null) {
                        parcelObtain.writeInt(1);
                        card.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().initiateSessionWithCardInfo(partnerInfo, iSInitiateSessionCallback, card);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
            public void terminateSession() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().terminateSession();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
            public void updateCard(PartnerInfo partnerInfo, Card card, ISStatusListener iSStatusListener) throws RemoteException {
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
                    if (card != null) {
                        parcelObtain.writeInt(1);
                        card.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSStatusListener != null ? iSStatusListener.asBinder() : null);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().updateCard(partnerInfo, card, iSStatusListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.card.ISCardManager
            public void addCobadgeCard(PartnerInfo partnerInfo, AddCardInfo addCardInfo, AddCardInfo addCardInfo2, ISAddCardListener iSAddCardListener) throws RemoteException {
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
                    if (addCardInfo != null) {
                        parcelObtain.writeInt(1);
                        addCardInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (addCardInfo2 != null) {
                        parcelObtain.writeInt(1);
                        addCardInfo2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSAddCardListener != null ? iSAddCardListener.asBinder() : null);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addCobadgeCard(partnerInfo, addCardInfo, addCardInfo2, iSAddCardListener);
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

        public static boolean setDefaultImpl(ISCardManager iSCardManager) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSCardManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSCardManager;
            return true;
        }

        public static ISCardManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
