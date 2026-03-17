package br.com.xpinc.financeui.bankcontacts.contacts.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "", "<init>", "()V", "UsingDeeplink", "UsingPixHandler", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation$UsingDeeplink;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation$UsingPixHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LobbyNavigation {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation$UsingDeeplink;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "", "deeplink", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation$UsingDeeplink;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UsingDeeplink extends LobbyNavigation {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String deeplink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UsingDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.deeplink = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.deeplink;
            StringBuilder sb = new StringBuilder("UsingDeeplink(deeplink=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 12 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                this.deeplink.hashCode();
                throw null;
            }
            int iHashCode = this.deeplink.hashCode();
            int i3 = FlutterError + 99;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final String getDeeplink() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.deeplink;
            int i5 = i3 + 43;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            if (this == other) {
                int i5 = i3 + 35;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (other instanceof UsingDeeplink) {
                if (Intrinsics.areEqual(this.deeplink, ((UsingDeeplink) other).deeplink)) {
                    return true;
                }
                int i6 = FlutterError + 65;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = i3 + 69;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i3 + 71;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }

        public final UsingDeeplink copy(String deeplink) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(deeplink, "");
            UsingDeeplink usingDeeplink = new UsingDeeplink(deeplink);
            int i2 = FlutterError + 55;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return usingDeeplink;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.deeplink;
            int i5 = i3 + 71;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ UsingDeeplink copy$default(UsingDeeplink usingDeeplink, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                int i5 = i4 + 31;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                str = usingDeeplink.deeplink;
                int i7 = i4 + 41;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 4 / 3;
                }
            }
            return usingDeeplink.copy(str);
        }
    }

    private LobbyNavigation() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation$UsingPixHandler;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;", "navType", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;)V", "component1", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;", "copy", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation$UsingPixHandler;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;", "getNavType"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UsingPixHandler extends LobbyNavigation {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final PixNavType navType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UsingPixHandler(PixNavType pixNavType) {
            super(null);
            Intrinsics.checkNotNullParameter(pixNavType, "");
            this.navType = pixNavType;
        }

        public final String toString() {
            int i = 2 % 2;
            PixNavType pixNavType = this.navType;
            StringBuilder sb = new StringBuilder("UsingPixHandler(navType=");
            sb.append(pixNavType);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.navType.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.navType.hashCode();
            int i3 = FlutterError + 51;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final PixNavType getNavType() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.navType;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (other instanceof UsingPixHandler) {
                if (this.navType == ((UsingPixHandler) other).navType) {
                    return true;
                }
                int i2 = ColorUtilsCompanion + 19;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            int i3 = FlutterError;
            int i4 = i3 + 35;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 113;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final UsingPixHandler copy(PixNavType navType) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(navType, "");
            UsingPixHandler usingPixHandler = new UsingPixHandler(navType);
            int i2 = ColorUtilsCompanion + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return usingPixHandler;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final PixNavType component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            PixNavType pixNavType = this.navType;
            int i4 = i3 + 93;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pixNavType;
        }

        public static /* synthetic */ UsingPixHandler copy$default(UsingPixHandler usingPixHandler, PixNavType pixNavType, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 21;
            FlutterError = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
                pixNavType = usingPixHandler.navType;
                int i6 = i3 + 111;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            return usingPixHandler.copy(pixNavType);
        }
    }

    public /* synthetic */ LobbyNavigation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
