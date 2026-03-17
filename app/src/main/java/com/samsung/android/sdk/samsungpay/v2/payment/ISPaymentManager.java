package com.samsung.android.sdk.samsungpay.v2.payment;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.samsung.android.sdk.samsungpay.v2.ISStatusListener;
import com.samsung.android.sdk.samsungpay.v2.PartnerInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.ISGetCardBrandListener;
import com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentCallback;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.CustomSheet;
import com.samsung.android.sdk.samsungpay.v2.service.ISUserInfoCallback;
import com.samsung.android.sdk.samsungpay.v2.service.RequestType;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ISPaymentManager extends IInterface {

    /* JADX INFO: loaded from: classes10.dex */
    public static class Default implements ISPaymentManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public void getFastCheckoutStatus(PartnerInfo partnerInfo, ISStatusListener iSStatusListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public void initiateSession(PartnerInfo partnerInfo, PaymentInfo paymentInfo, ISPaymentCallback iSPaymentCallback) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public void initiateSessionWithSheetInfo(PartnerInfo partnerInfo, ISPaymentCallback iSPaymentCallback, CustomSheetPaymentInfo customSheetPaymentInfo, RequestType[] requestTypeArr, ISUserInfoCallback iSUserInfoCallback) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public int invalidAddress(int i) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public boolean isSamsungPaySetupCompleted() throws RemoteException {
            return false;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public List<CardInfo> requestCardType(Bundle bundle, PartnerInfo partnerInfo, ISGetCardBrandListener iSGetCardBrandListener) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public void startSimplePay(PartnerInfo partnerInfo, CardInfo cardInfo, ISStatusListener iSStatusListener) throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public void terminateSession() throws RemoteException {
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public int updateAmount(PaymentInfo.Amount amount) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public int updateSheet(CustomSheet customSheet) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
        public int updateSheetWithCustomMessage(CustomSheet customSheet, int i, String str) throws RemoteException {
            return 0;
        }
    }

    void getFastCheckoutStatus(PartnerInfo partnerInfo, ISStatusListener iSStatusListener) throws RemoteException;

    void initiateSession(PartnerInfo partnerInfo, PaymentInfo paymentInfo, ISPaymentCallback iSPaymentCallback) throws RemoteException;

    void initiateSessionWithSheetInfo(PartnerInfo partnerInfo, ISPaymentCallback iSPaymentCallback, CustomSheetPaymentInfo customSheetPaymentInfo, RequestType[] requestTypeArr, ISUserInfoCallback iSUserInfoCallback) throws RemoteException;

    int invalidAddress(int i) throws RemoteException;

    boolean isSamsungPaySetupCompleted() throws RemoteException;

    List<CardInfo> requestCardType(Bundle bundle, PartnerInfo partnerInfo, ISGetCardBrandListener iSGetCardBrandListener) throws RemoteException;

    void startSimplePay(PartnerInfo partnerInfo, CardInfo cardInfo, ISStatusListener iSStatusListener) throws RemoteException;

    void terminateSession() throws RemoteException;

    int updateAmount(PaymentInfo.Amount amount) throws RemoteException;

    int updateSheet(CustomSheet customSheet) throws RemoteException;

    int updateSheetWithCustomMessage(CustomSheet customSheet, int i, String str) throws RemoteException;

    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class Stub extends Binder implements ISPaymentManager {
        private static final String DESCRIPTOR = "com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager";
        static final int TRANSACTION_getFastCheckoutStatus = 11;
        static final int TRANSACTION_initiateSession = 1;
        static final int TRANSACTION_initiateSessionWithSheetInfo = 8;
        static final int TRANSACTION_invalidAddress = 4;
        static final int TRANSACTION_isSamsungPaySetupCompleted = 6;
        static final int TRANSACTION_requestCardType = 5;
        static final int TRANSACTION_startSimplePay = 7;
        static final int TRANSACTION_terminateSession = 2;
        static final int TRANSACTION_updateAmount = 3;
        static final int TRANSACTION_updateSheet = 9;
        static final int TRANSACTION_updateSheetWithCustomMessage = 10;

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
                    initiateSession(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? PaymentInfo.CREATOR.createFromParcel(parcel) : null, ISPaymentCallback.Stub.asInterface(parcel.readStrongBinder()));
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
                    List<CardInfo> listRequestCardType = requestCardType(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, ISGetCardBrandListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listRequestCardType);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsSamsungPaySetupCompleted = isSamsungPaySetupCompleted();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSamsungPaySetupCompleted ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    startSimplePay(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? CardInfo.CREATOR.createFromParcel(parcel) : null, ISStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    initiateSessionWithSheetInfo(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, ISPaymentCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt() != 0 ? CustomSheetPaymentInfo.CREATOR.createFromParcel(parcel) : null, (RequestType[]) parcel.createTypedArray(RequestType.CREATOR), ISUserInfoCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iUpdateSheet = updateSheet(parcel.readInt() != 0 ? CustomSheet.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(iUpdateSheet);
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iUpdateSheetWithCustomMessage = updateSheetWithCustomMessage(parcel.readInt() != 0 ? CustomSheet.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iUpdateSheetWithCustomMessage);
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    getFastCheckoutStatus(parcel.readInt() != 0 ? PartnerInfo.CREATOR.createFromParcel(parcel) : null, ISStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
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

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
            public void initiateSession(PartnerInfo partnerInfo, PaymentInfo paymentInfo, ISPaymentCallback iSPaymentCallback) throws RemoteException {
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
                    if (paymentInfo != null) {
                        parcelObtain.writeInt(1);
                        paymentInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSPaymentCallback != null ? iSPaymentCallback.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().initiateSession(partnerInfo, paymentInfo, iSPaymentCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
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

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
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

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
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

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
            public List<CardInfo> requestCardType(Bundle bundle, PartnerInfo partnerInfo, ISGetCardBrandListener iSGetCardBrandListener) throws RemoteException {
                List<CardInfo> listCreateTypedArrayList;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (partnerInfo != null) {
                        parcelObtain.writeInt(1);
                        partnerInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSGetCardBrandListener != null ? iSGetCardBrandListener.asBinder() : null);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        listCreateTypedArrayList = Stub.getDefaultImpl().requestCardType(bundle, partnerInfo, iSGetCardBrandListener);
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

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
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

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
            public void startSimplePay(PartnerInfo partnerInfo, CardInfo cardInfo, ISStatusListener iSStatusListener) throws RemoteException {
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
                    if (cardInfo != null) {
                        parcelObtain.writeInt(1);
                        cardInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iSStatusListener != null ? iSStatusListener.asBinder() : null);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().startSimplePay(partnerInfo, cardInfo, iSStatusListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
            public void initiateSessionWithSheetInfo(PartnerInfo partnerInfo, ISPaymentCallback iSPaymentCallback, CustomSheetPaymentInfo customSheetPaymentInfo, RequestType[] requestTypeArr, ISUserInfoCallback iSUserInfoCallback) throws RemoteException {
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
                    parcelObtain.writeStrongBinder(iSPaymentCallback != null ? iSPaymentCallback.asBinder() : null);
                    if (customSheetPaymentInfo != null) {
                        parcelObtain.writeInt(1);
                        customSheetPaymentInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeTypedArray(requestTypeArr, 0);
                    parcelObtain.writeStrongBinder(iSUserInfoCallback != null ? iSUserInfoCallback.asBinder() : null);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().initiateSessionWithSheetInfo(partnerInfo, iSPaymentCallback, customSheetPaymentInfo, requestTypeArr, iSUserInfoCallback);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
            public int updateSheet(CustomSheet customSheet) throws RemoteException {
                int iUpdateSheet;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (customSheet != null) {
                        parcelObtain.writeInt(1);
                        customSheet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        iUpdateSheet = Stub.getDefaultImpl().updateSheet(customSheet);
                    } else {
                        parcelObtain2.readException();
                        iUpdateSheet = parcelObtain2.readInt();
                    }
                    return iUpdateSheet;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
            public int updateSheetWithCustomMessage(CustomSheet customSheet, int i, String str) throws RemoteException {
                int iUpdateSheetWithCustomMessage;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (customSheet != null) {
                        parcelObtain.writeInt(1);
                        customSheet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        iUpdateSheetWithCustomMessage = Stub.getDefaultImpl().updateSheetWithCustomMessage(customSheet, i, str);
                    } else {
                        parcelObtain2.readException();
                        iUpdateSheetWithCustomMessage = parcelObtain2.readInt();
                    }
                    return iUpdateSheetWithCustomMessage;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sdk.samsungpay.v2.payment.ISPaymentManager
            public void getFastCheckoutStatus(PartnerInfo partnerInfo, ISStatusListener iSStatusListener) throws RemoteException {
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
                    parcelObtain.writeStrongBinder(iSStatusListener != null ? iSStatusListener.asBinder() : null);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getFastCheckoutStatus(partnerInfo, iSStatusListener);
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
