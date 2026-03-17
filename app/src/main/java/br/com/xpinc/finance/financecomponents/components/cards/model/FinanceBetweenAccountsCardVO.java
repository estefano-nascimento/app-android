package br.com.xpinc.finance.financecomponents.components.cards.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO;", "", "<init>", "()V", "Loading", "Normal", "Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO$Loading;", "Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO$Normal;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FinanceBetweenAccountsCardVO {
    private FinanceBetweenAccountsCardVO() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO$Loading;", "Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO;", "", "headingRes", "badgeText", "badgeColorRes", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO$Loading;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getHeadingRes", "getBadgeText", "getBadgeColorRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends FinanceBetweenAccountsCardVO {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final int badgeColorRes;
        private final int badgeText;
        private final int headingRes;

        public Loading(int i, int i2, int i3) {
            super(null);
            this.headingRes = i;
            this.badgeText = i2;
            this.badgeColorRes = i3;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.headingRes;
            int i3 = this.badgeText;
            int i4 = this.badgeColorRes;
            StringBuilder sb = new StringBuilder("Loading(headingRes=");
            sb.append(i2);
            sb.append(", badgeText=");
            sb.append(i3);
            sb.append(", badgeColorRes=");
            sb.append(i4);
            sb.append(")");
            String string = sb.toString();
            int i5 = IsEnabledMessage + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 59;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2 != 0 ? (((this.headingRes % 61) * this.badgeText) % 106) >> this.badgeColorRes : (((this.headingRes * 31) + this.badgeText) * 31) + this.badgeColorRes;
            int i5 = i2 + 121;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final int getHeadingRes() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 93;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 == 0) {
                i = this.headingRes;
                int i5 = 85 / 0;
            } else {
                i = this.headingRes;
            }
            int i6 = i4 + 119;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return i;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getBadgeText() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.badgeText;
            int i6 = i2 + 59;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getBadgeColorRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.badgeColorRes;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                int i2 = ColorUtils + 33;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Loading loading = (Loading) other;
            if (this.headingRes == loading.headingRes) {
                if (this.badgeText == loading.badgeText) {
                    return this.badgeColorRes == loading.badgeColorRes;
                }
                int i4 = IsEnabledMessage + 89;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = ColorUtils + 99;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Loading copy(int headingRes, int badgeText, int badgeColorRes) {
            int i = 2 % 2;
            Loading loading = new Loading(headingRes, badgeText, badgeColorRes);
            int i2 = ColorUtils + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return loading;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.badgeColorRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.badgeText;
            if (i3 != 0) {
                int i5 = 35 / 0;
            }
            return i4;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = this.headingRes;
            int i5 = i3 + 19;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, int i, int i2, int i3, int i4, Object obj) {
            int i5 = 2 % 2;
            if ((i4 & 1) != 0) {
                i = loading.headingRes;
                int i6 = IsEnabledMessage + 61;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i4 & 2) != 0) {
                int i8 = ColorUtils + 35;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = loading.badgeText;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                i2 = loading.badgeText;
            }
            if ((i4 & 4) != 0) {
                i3 = loading.badgeColorRes;
            }
            return loading.copy(i, i2, i3);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ`\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b(\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b*\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO$Normal;", "Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO;", "", "headingRes", "iconColorRes", "iconRes", "badgeText", "", "account", "balance", "linkText", "badgeColorRes", "<init>", "(IIIILjava/lang/String;Ljava/lang/String;II)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "copy", "(IIIILjava/lang/String;Ljava/lang/String;II)Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO$Normal;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getHeadingRes", "getIconColorRes", "getIconRes", "getBadgeText", "Ljava/lang/String;", "getAccount", "getBalance", "getLinkText", "getBadgeColorRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Normal extends FinanceBetweenAccountsCardVO {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final String account;
        private final int badgeColorRes;
        private final int badgeText;
        private final String balance;
        private final int headingRes;
        private final int iconColorRes;
        private final int iconRes;
        private final int linkText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Normal(int i, int i2, int i3, int i4, String str, String str2, int i5, int i6) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.headingRes = i;
            this.iconColorRes = i2;
            this.iconRes = i3;
            this.badgeText = i4;
            this.account = str;
            this.balance = str2;
            this.linkText = i5;
            this.badgeColorRes = i6;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.headingRes;
            int i3 = this.iconColorRes;
            int i4 = this.iconRes;
            int i5 = this.badgeText;
            String str = this.account;
            String str2 = this.balance;
            int i6 = this.linkText;
            int i7 = this.badgeColorRes;
            StringBuilder sb = new StringBuilder("Normal(headingRes=");
            sb.append(i2);
            sb.append(", iconColorRes=");
            sb.append(i3);
            sb.append(", iconRes=");
            sb.append(i4);
            sb.append(", badgeText=");
            sb.append(i5);
            sb.append(", account=");
            sb.append(str);
            sb.append(", balance=");
            sb.append(str2);
            sb.append(", linkText=");
            sb.append(i6);
            sb.append(", badgeColorRes=");
            sb.append(i7);
            sb.append(")");
            String string = sb.toString();
            int i8 = IsEnabledMessage + 13;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((((((((this.headingRes * 31) + this.iconColorRes) * 31) + this.iconRes) * 31) + this.badgeText) * 31) + this.account.hashCode()) * 31) + this.balance.hashCode()) * 31) + this.linkText) * 31) + this.badgeColorRes;
            int i4 = IsEnabledMessage + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final int getLinkText() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 1;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.linkText;
            int i6 = i2 + 73;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 17 / 0;
            }
            return i5;
        }

        public final int getIconRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.iconRes;
            int i6 = i2 + 31;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getIconColorRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 39;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.iconColorRes;
            int i6 = i2 + 39;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getHeadingRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.headingRes;
            int i6 = i3 + 5;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 43 / 0;
            }
            return i5;
        }

        public final String getBalance() {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.balance;
            int i4 = i3 + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final int getBadgeText() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.badgeText;
            }
            throw null;
        }

        public final int getBadgeColorRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            int i3 = i2 % 128;
            FlutterError = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = this.badgeColorRes;
            int i5 = i3 + 117;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }

        public final String getAccount() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                str = this.account;
                int i4 = 57 / 0;
            } else {
                str = this.account;
            }
            int i5 = i3 + 21;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Normal)) {
                int i2 = IsEnabledMessage + 73;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Normal normal = (Normal) other;
            if (this.headingRes != normal.headingRes) {
                int i4 = FlutterError + 97;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.iconColorRes != normal.iconColorRes) {
                int i6 = IsEnabledMessage + 9;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.iconRes != normal.iconRes) {
                int i8 = IsEnabledMessage + 99;
                FlutterError = i8 % 128;
                return i8 % 2 == 0;
            }
            if (this.badgeText != normal.badgeText) {
                int i9 = FlutterError + 81;
                int i10 = i9 % 128;
                IsEnabledMessage = i10;
                int i11 = i9 % 2;
                int i12 = i10 + 69;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.account, normal.account)) {
                int i14 = IsEnabledMessage + 31;
                FlutterError = i14 % 128;
                int i15 = i14 % 2;
                return false;
            }
            if ((!Intrinsics.areEqual(this.balance, normal.balance)) || this.linkText != normal.linkText) {
                return false;
            }
            if (this.badgeColorRes != normal.badgeColorRes) {
                int i16 = FlutterError + 115;
                IsEnabledMessage = i16 % 128;
                int i17 = i16 % 2;
                return false;
            }
            int i18 = IsEnabledMessage + 95;
            FlutterError = i18 % 128;
            int i19 = i18 % 2;
            return true;
        }

        public final Normal copy(int headingRes, int iconColorRes, int iconRes, int badgeText, String account, String balance, int linkText, int badgeColorRes) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(account, "");
            Intrinsics.checkNotNullParameter(balance, "");
            Normal normal = new Normal(headingRes, iconColorRes, iconRes, badgeText, account, balance, linkText, badgeColorRes);
            int i2 = IsEnabledMessage + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return normal;
        }

        public final int component8() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.badgeColorRes;
            if (i3 == 0) {
                int i5 = 91 / 0;
            }
            return i4;
        }

        public final int component7() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 101;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = this.linkText;
            int i5 = i3 + 41;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }

        public final String component6() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 67;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.balance;
            int i4 = i2 + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component5() {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.account;
            }
            throw null;
        }

        public final int component4() {
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 27;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 == 0) {
                i = this.badgeText;
                int i5 = 87 / 0;
            } else {
                i = this.badgeText;
            }
            int i6 = i4 + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = this.iconRes;
            int i6 = i3 + 113;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 65;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.iconColorRes;
            int i5 = i2 + 71;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.headingRes;
            if (i3 == 0) {
                int i5 = 15 / 0;
            }
            return i4;
        }

        public static /* synthetic */ Normal copy$default(Normal normal, int i, int i2, int i3, int i4, String str, String str2, int i5, int i6, int i7, Object obj) {
            int i8;
            int i9;
            int i10;
            int i11;
            String str3;
            int i12;
            int i13;
            int i14 = 2 % 2;
            int i15 = IsEnabledMessage + 115;
            int i16 = i15 % 128;
            FlutterError = i16;
            int i17 = i15 % 2;
            Object obj2 = null;
            if ((i7 & 1) != 0) {
                int i18 = i16 + 81;
                IsEnabledMessage = i18 % 128;
                if (i18 % 2 != 0) {
                    int i19 = normal.headingRes;
                    obj2.hashCode();
                    throw null;
                }
                i8 = normal.headingRes;
            } else {
                i8 = i;
            }
            if ((i7 & 2) != 0) {
                int i20 = IsEnabledMessage + 101;
                FlutterError = i20 % 128;
                if (i20 % 2 == 0) {
                    int i21 = normal.iconColorRes;
                    obj2.hashCode();
                    throw null;
                }
                i9 = normal.iconColorRes;
            } else {
                i9 = i2;
            }
            if ((i7 & 4) != 0) {
                int i22 = IsEnabledMessage + 113;
                FlutterError = i22 % 128;
                if (i22 % 2 == 0) {
                    int i23 = normal.iconRes;
                    throw null;
                }
                i10 = normal.iconRes;
            } else {
                i10 = i3;
            }
            if ((i7 & 8) != 0) {
                int i24 = FlutterError + 23;
                IsEnabledMessage = i24 % 128;
                int i25 = i24 % 2;
                i11 = normal.badgeText;
            } else {
                i11 = i4;
            }
            String str4 = (i7 & 16) != 0 ? normal.account : str;
            if ((i7 & 32) != 0) {
                int i26 = IsEnabledMessage + 43;
                FlutterError = i26 % 128;
                int i27 = i26 % 2;
                str3 = normal.balance;
            } else {
                str3 = str2;
            }
            if ((i7 & 64) != 0) {
                i12 = normal.linkText;
                int i28 = FlutterError + 87;
                IsEnabledMessage = i28 % 128;
                int i29 = i28 % 2;
            } else {
                i12 = i5;
            }
            if ((i7 & 128) != 0) {
                int i30 = IsEnabledMessage + 31;
                int i31 = i30 % 128;
                FlutterError = i31;
                int i32 = i30 % 2;
                i13 = normal.badgeColorRes;
                int i33 = i31 + 121;
                IsEnabledMessage = i33 % 128;
                int i34 = i33 % 2;
            } else {
                i13 = i6;
            }
            return normal.copy(i8, i9, i10, i11, str4, str3, i12, i13);
        }
    }

    public /* synthetic */ FinanceBetweenAccountsCardVO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
