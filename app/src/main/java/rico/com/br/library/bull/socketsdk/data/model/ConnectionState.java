package rico.com.br.library.bull.socketsdk.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "Landroid/os/Parcelable;", "<init>", "()V", "CONNECTED", "CONNECTING", "DISCONNECTED", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState$CONNECTED;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState$CONNECTING;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState$DISCONNECTED;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ConnectionState implements Parcelable {
    private ConnectionState() {
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState$CONNECTED;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "", "serverName", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState$CONNECTED;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getServerName"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CONNECTED extends ConnectionState {
        public static final Parcelable.Creator<CONNECTED> CREATOR = new Creator();
        private final String serverName;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CONNECTED(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.serverName = str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.serverName);
        }

        public final String toString() {
            String str = this.serverName;
            StringBuilder sb = new StringBuilder("CONNECTED(serverName=");
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            return this.serverName.hashCode();
        }

        public final String getServerName() {
            return this.serverName;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CONNECTED> {
            @Override // android.os.Parcelable.Creator
            public final CONNECTED[] newArray(int i) {
                return new CONNECTED[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CONNECTED createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "");
                return new CONNECTED(parcel.readString());
            }
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CONNECTED) && Intrinsics.areEqual(this.serverName, ((CONNECTED) other).serverName);
        }

        public final CONNECTED copy(String serverName) {
            Intrinsics.checkNotNullParameter(serverName, "");
            return new CONNECTED(serverName);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getServerName() {
            return this.serverName;
        }

        public static /* synthetic */ CONNECTED copy$default(CONNECTED connected, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = connected.serverName;
            }
            return connected.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState$CONNECTING;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CONNECTING extends ConnectionState {
        public static final CONNECTING INSTANCE = new CONNECTING();
        public static final Parcelable.Creator<CONNECTING> CREATOR = new Creator();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        private CONNECTING() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CONNECTING> {
            @Override // android.os.Parcelable.Creator
            public final CONNECTING[] newArray(int i) {
                return new CONNECTING[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CONNECTING createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                return CONNECTING.INSTANCE;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState$DISCONNECTED;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DISCONNECTED extends ConnectionState {
        public static final DISCONNECTED INSTANCE = new DISCONNECTED();
        public static final Parcelable.Creator<DISCONNECTED> CREATOR = new Creator();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        private DISCONNECTED() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DISCONNECTED> {
            @Override // android.os.Parcelable.Creator
            public final DISCONNECTED[] newArray(int i) {
                return new DISCONNECTED[i];
            }

            @Override // android.os.Parcelable.Creator
            public final DISCONNECTED createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                return DISCONNECTED.INSTANCE;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
        }
    }

    public /* synthetic */ ConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
