package br.com.xpinc.financeui.bankcontacts.contacts.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.dynatrace.android.agent.AdkSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0005\u0006\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "Landroid/os/Parcelable;", "<init>", "()V", "Companion", "Pix", "Transference", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType$Pix;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType$Transference;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BankTransferContactsLobbyType implements Parcelable {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion;

    private BankTransferContactsLobbyType() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType$Pix;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Pix extends BankTransferContactsLobbyType {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        public static final Pix INSTANCE = new Pix();
        public static final Parcelable.Creator<Pix> CREATOR = new Creator();

        private Pix() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Pix> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Pix[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pix[] pixArrColorUtilsCompanion = ColorUtilsCompanion(i);
                if (i4 == 0) {
                    int i5 = 11 / 0;
                }
                int i6 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return pixArrColorUtilsCompanion;
            }

            private static Pix[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion;
                int i4 = i3 + 3;
                ColorUtilsCompanion = i4 % 128;
                Pix[] pixArr = new Pix[i];
                if (i4 % 2 != 0) {
                    int i5 = 55 / 0;
                }
                int i6 = i3 + 57;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return pixArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Pix createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Pix pixIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                int i4 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return pixIsEnabledMessageCompanion;
            }

            private static Pix IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                if (i3 != 0) {
                    Pix pix = Pix.INSTANCE;
                    throw null;
                }
                Pix pix2 = Pix.INSTANCE;
                int i4 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 75 / 0;
                }
                return pix2;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtils + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 107;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 103;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtilsCompanion + 85;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType$Transference;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Transference extends BankTransferContactsLobbyType {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final Transference INSTANCE = new Transference();
        public static final Parcelable.Creator<Transference> CREATOR = new Creator();

        private Transference() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Transference> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Transference[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Transference[] transferenceArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i5 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return transferenceArrColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static Transference[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                int i5 = i3 % 2;
                Transference[] transferenceArr = new Transference[i];
                int i6 = i4 + 9;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return transferenceArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Transference createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 97;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Transference transferenceColorUtilsCompanion = ColorUtilsCompanion(parcel);
                if (i3 != 0) {
                    int i4 = 45 / 0;
                }
                int i5 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return transferenceColorUtilsCompanion;
                }
                throw null;
            }

            private static Transference ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Transference transference = Transference.INSTANCE;
                if (i3 == 0) {
                    int i4 = 36 / 0;
                }
                return transference;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 11;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        static {
            int i = FlutterError + 105;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static BankTransferContactsLobbyType ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                if (!Intrinsics.areEqual(p0, AdkSettings.PLATFORM_TYPE_MOBILE)) {
                    Intrinsics.areEqual(p0, "1");
                    return Transference.INSTANCE;
                }
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return Pix.INSTANCE;
                }
                int i4 = 57 / 0;
                return Pix.INSTANCE;
            }
            Intrinsics.areEqual(p0, AdkSettings.PLATFORM_TYPE_MOBILE);
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ BankTransferContactsLobbyType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    static {
        int i = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
