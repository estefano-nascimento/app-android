package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public interface IWorkManagerImplCallback extends IInterface {

    public static class Default implements IWorkManagerImplCallback {
        @Override // androidx.work.multiprocess.IWorkManagerImplCallback
        public final void ColorUtilsCompanion(byte[] bArr) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImplCallback
        public final void IsEnabledMessageCompanion(String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void ColorUtilsCompanion(byte[] bArr) throws RemoteException;

    void IsEnabledMessageCompanion(String str) throws RemoteException;

    public static abstract class Stub extends Binder implements IWorkManagerImplCallback {
        public Stub() {
            attachInterface(this, "androidx.work.multiprocess.IWorkManagerImplCallback");
        }

        public static IWorkManagerImplCallback IsEnabledMessage(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.work.multiprocess.IWorkManagerImplCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IWorkManagerImplCallback)) {
                return (IWorkManagerImplCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImplCallback");
                ColorUtilsCompanion(parcel.createByteArray());
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImplCallback");
                IsEnabledMessageCompanion(parcel.readString());
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("androidx.work.multiprocess.IWorkManagerImplCallback");
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        static class Proxy implements IWorkManagerImplCallback {
            public static IWorkManagerImplCallback ColorUtils;
            private IBinder FlutterError;

            Proxy(IBinder iBinder) {
                this.FlutterError = iBinder;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImplCallback
            public final void ColorUtilsCompanion(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.work.multiprocess.IWorkManagerImplCallback");
                    parcelObtain.writeByteArray(bArr);
                    if (this.FlutterError.transact(1, parcelObtain, null, 1) || Stub.ColorUtils() == null) {
                        return;
                    }
                    Stub.ColorUtils().ColorUtilsCompanion(bArr);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.IWorkManagerImplCallback
            public final void IsEnabledMessageCompanion(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.work.multiprocess.IWorkManagerImplCallback");
                    parcelObtain.writeString(str);
                    if (this.FlutterError.transact(2, parcelObtain, null, 1) || Stub.ColorUtils() == null) {
                        return;
                    }
                    Stub.ColorUtils().IsEnabledMessageCompanion(str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.FlutterError;
            }
        }

        public static IWorkManagerImplCallback ColorUtils() {
            return Proxy.ColorUtils;
        }
    }
}
