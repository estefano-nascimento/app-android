package br.com.xpinc.stock.exchange.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "Landroid/os/Parcelable;", "<init>", "()V", "CONNECTED", "CONNECTING", "DISCONNECTED", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState$CONNECTED;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState$CONNECTING;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState$DISCONNECTED;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockConnectionState implements Parcelable {
    private StockConnectionState() {
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState$CONNECTED;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "", "serverName", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState$CONNECTED;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getServerName"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CONNECTED extends StockConnectionState {
        public static final Parcelable.Creator<CONNECTED> CREATOR = new Creator();
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final String serverName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CONNECTED(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.serverName = str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 != 0) {
                dest.writeString(this.serverName);
                obj.hashCode();
                throw null;
            }
            dest.writeString(this.serverName);
            int i4 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.serverName;
            StringBuilder sb = new StringBuilder("CONNECTED(serverName=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 88 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                this.serverName.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.serverName.hashCode();
            int i3 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 97 / 0;
            }
            return iHashCode;
        }

        public final String getServerName() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                str = this.serverName;
                int i4 = 89 / 0;
            } else {
                str = this.serverName;
            }
            int i5 = i3 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 39 / 0;
            }
            return str;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CONNECTED> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ CONNECTED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CONNECTED[] connectedArrNewArray = newArray(i);
                if (i4 == 0) {
                    int i5 = 6 / 0;
                }
                return connectedArrNewArray;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CONNECTED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                int i4 = i3 % 128;
                ColorUtils = i4;
                CONNECTED[] connectedArr = new CONNECTED[i];
                if (i3 % 2 != 0) {
                    throw null;
                }
                int i5 = i4 + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 15 / 0;
                }
                return connectedArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ CONNECTED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 47;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                CONNECTED connectedCreateFromParcel = createFromParcel(parcel);
                if (i3 != 0) {
                    int i4 = 28 / 0;
                }
                return connectedCreateFromParcel;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CONNECTED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                CONNECTED connected = new CONNECTED(parcel.readString());
                int i2 = ColorUtils + 35;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 38 / 0;
                }
                return connected;
            }
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof CONNECTED)) {
                int i4 = i3 + 11;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.serverName, ((CONNECTED) other).serverName)) {
                return true;
            }
            int i6 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        public final CONNECTED copy(String serverName) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(serverName, "");
            CONNECTED connected = new CONNECTED(serverName);
            int i2 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return connected;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 113;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.serverName;
            int i4 = i2 + 115;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ CONNECTED copy$default(CONNECTED connected, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    str = connected.serverName;
                    int i4 = 79 / 0;
                } else {
                    str = connected.serverName;
                }
            }
            CONNECTED connectedCopy = connected.copy(str);
            int i5 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return connectedCopy;
        }

        static {
            int i = ColorUtilsCompanion + 103;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 46 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState$CONNECTING;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CONNECTING extends StockConnectionState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final CONNECTING INSTANCE = new CONNECTING();
        public static final Parcelable.Creator<CONNECTING> CREATOR = new Creator();

        private CONNECTING() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CONNECTING> {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ CONNECTING[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CONNECTING[] connectingArrNewArray = newArray(i);
                int i5 = ColorUtilsCompanion + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return connectingArrNewArray;
                }
                throw null;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CONNECTING[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 111;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                CONNECTING[] connectingArr = new CONNECTING[i];
                int i6 = i3 + 47;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return connectingArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ CONNECTING createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 81;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    createFromParcel(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                CONNECTING connectingCreateFromParcel = createFromParcel(parcel);
                int i3 = ColorUtilsCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return connectingCreateFromParcel;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CONNECTING createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                CONNECTING connecting = CONNECTING.INSTANCE;
                int i4 = FlutterError + 125;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return connecting;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(i3 == 0 ? 0 : 1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 77;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 73;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtilsCompanion + 7;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState$DISCONNECTED;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DISCONNECTED extends StockConnectionState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        public static final DISCONNECTED INSTANCE = new DISCONNECTED();
        public static final Parcelable.Creator<DISCONNECTED> CREATOR = new Creator();

        private DISCONNECTED() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DISCONNECTED> {
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ DISCONNECTED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DISCONNECTED[] disconnectedArrNewArray = newArray(i);
                if (i4 == 0) {
                    int i5 = 48 / 0;
                }
                return disconnectedArrNewArray;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DISCONNECTED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                int i4 = i3 % 128;
                ColorUtils = i4;
                DISCONNECTED[] disconnectedArr = new DISCONNECTED[i];
                if (i3 % 2 == 0) {
                    int i5 = 42 / 0;
                }
                int i6 = i4 + 63;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 95 / 0;
                }
                return disconnectedArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ DISCONNECTED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 47;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DISCONNECTED disconnectedCreateFromParcel = createFromParcel(parcel);
                int i4 = ColorUtils + 33;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 40 / 0;
                }
                return disconnectedCreateFromParcel;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DISCONNECTED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 97;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                DISCONNECTED disconnected = DISCONNECTED.INSTANCE;
                int i4 = FlutterError + 37;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 91 / 0;
                }
                return disconnected;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 != 0) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
            }
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 39 / 0;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        static {
            int i = IsEnabledMessage + 25;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ StockConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
