package br.com.topaz.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends IInterface {
    boolean a();

    public static abstract class a extends Binder implements b {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("br.com.topaz.heartbeat.IHeartbeatService");
                return true;
            }
            parcel.enforceInterface("br.com.topaz.heartbeat.IHeartbeatService");
            boolean zA = a();
            parcel2.writeNoException();
            parcel2.writeInt(zA ? 1 : 0);
            return true;
        }

        /* JADX INFO: renamed from: br.com.topaz.a.b$a$a, reason: collision with other inner class name */
        static class C0095a implements b {
            public static b b;
            private IBinder a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // br.com.topaz.a.b
            public boolean a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("br.com.topaz.heartbeat.IHeartbeatService");
                    if (!this.a.transact(1, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            C0095a(IBinder iBinder) {
                this.a = iBinder;
            }
        }

        public static b b() {
            return C0095a.b;
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("br.com.topaz.heartbeat.IHeartbeatService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new C0095a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, "br.com.topaz.heartbeat.IHeartbeatService");
        }
    }
}
