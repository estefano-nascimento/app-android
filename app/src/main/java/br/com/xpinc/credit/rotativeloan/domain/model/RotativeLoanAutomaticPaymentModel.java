package br.com.xpinc.credit.rotativeloan.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0003&'(B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "", "", "navigationTitle", "title", "subtitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "toggle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "component5", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "getSubtitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "getToggle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "getInfo", "Toggle", "Info", "Item"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanAutomaticPaymentModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Info info;
    private final String navigationTitle;
    private final String subtitle;
    private final String title;
    private final Toggle toggle;

    public RotativeLoanAutomaticPaymentModel(String str, String str2, String str3, Toggle toggle, Info info) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(toggle, "");
        Intrinsics.checkNotNullParameter(info, "");
        this.navigationTitle = str;
        this.title = str2;
        this.subtitle = str3;
        this.toggle = toggle;
        this.info = info;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "", "", "title", "subtitle", "", "isEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Toggle {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final boolean isEnabled;
        private final String subtitle;
        private final String title;

        public Toggle(String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.subtitle = str2;
            this.isEnabled = z;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            boolean z = this.isEnabled;
            StringBuilder sb = new StringBuilder("Toggle(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(", isEnabled=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 57;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            boolean z = this.isEnabled;
            int i5 = i3 + 75;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 32 / 0;
            }
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            IsEnabledMessage = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (((this.title.hashCode() << 63) << this.subtitle.hashCode()) * 14) >> UByte$$ExternalSyntheticBackport0.m(this.isEnabled) : (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
            int i3 = FlutterError + 71;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 6 / 0;
            }
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.subtitle;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 35;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Toggle)) {
                return false;
            }
            Toggle toggle = (Toggle) other;
            if (!Intrinsics.areEqual(this.title, toggle.title)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.subtitle, toggle.subtitle)) {
                int i4 = FlutterError + 45;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.isEnabled == toggle.isEnabled) {
                return true;
            }
            int i6 = FlutterError + 35;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Toggle copy(String title, String subtitle, boolean isEnabled) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            Toggle toggle = new Toggle(title, subtitle, isEnabled);
            int i2 = FlutterError + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return toggle;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.isEnabled;
            if (i3 != 0) {
                int i4 = 50 / 0;
            }
            return z;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.subtitle;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 41;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 9;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Toggle copy$default(Toggle toggle, String str, String str2, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = toggle.title;
            }
            if ((i & 2) != 0) {
                str2 = toggle.subtitle;
            }
            if ((i & 4) != 0) {
                int i3 = IsEnabledMessage + 117;
                int i4 = i3 % 128;
                FlutterError = i4;
                int i5 = i3 % 2;
                z = toggle.isEnabled;
                int i6 = i4 + 15;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            Toggle toggleCopy = toggle.copy(str, str2, z);
            int i8 = IsEnabledMessage + 23;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return toggleCopy;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Info {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final List<Item> items;
        private final String title;

        public Info(String str, List<Item> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<Item> list = this.items;
            StringBuilder sb = new StringBuilder("Info(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 81;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                this.title.hashCode();
                iHashCode = 0 - this.items.hashCode();
            } else {
                iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            }
            int i3 = IsEnabledMessage + 41;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 11 / 0;
            }
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 59;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 115;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final List<Item> getItems() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            List<Item> list = this.items;
            int i5 = i3 + 79;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 91;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            if (!Intrinsics.areEqual(this.title, info.title)) {
                int i3 = ColorUtils + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.items, info.items)) {
                return true;
            }
            int i5 = ColorUtils + 81;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final Info copy(String title, List<Item> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            Info info = new Info(title, items);
            int i2 = ColorUtils + 49;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 72 / 0;
            }
            return info;
        }

        public final List<Item> component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 39;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            List<Item> list = this.items;
            int i4 = i2 + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Info copy$default(Info info, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 67;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i4 + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    str = info.title;
                    int i6 = 4 / 0;
                } else {
                    str = info.title;
                }
            }
            if ((i & 2) != 0) {
                int i7 = i4 + 63;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    List<Item> list2 = info.items;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                list = info.items;
            }
            return info.copy(str, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;", "", "", "icon", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Item {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final String description;
        private final String icon;

        public Item(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.icon = str;
            this.description = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.icon;
            String str2 = this.description;
            StringBuilder sb = new StringBuilder("Item(icon=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 77;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.icon.hashCode() * 31) + this.description.hashCode();
            int i4 = IsEnabledMessageCompanion + 121;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.icon;
            int i4 = i3 + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 85;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 5;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Item)) {
                int i4 = FlutterError + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            Item item = (Item) other;
            if (!Intrinsics.areEqual(this.icon, item.icon) || !Intrinsics.areEqual(this.description, item.description)) {
                return false;
            }
            int i6 = FlutterError + 29;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final Item copy(String icon, String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(description, "");
            Item item = new Item(icon, description);
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return item;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.description;
            int i4 = i3 + 43;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 45;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.icon;
            int i4 = i2 + 77;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = item.icon;
            }
            if ((i & 2) != 0) {
                int i3 = FlutterError + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                str2 = item.description;
            }
            Item itemCopy = item.copy(str, str2);
            int i5 = FlutterError + 35;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return itemCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.title;
        String str3 = this.subtitle;
        Toggle toggle = this.toggle;
        Info info = this.info;
        StringBuilder sb = new StringBuilder("RotativeLoanAutomaticPaymentModel(navigationTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", toggle=");
        sb.append(toggle);
        sb.append(", info=");
        sb.append(info);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.navigationTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.toggle.hashCode()) * 31) + this.info.hashCode();
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final Toggle getToggle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Toggle toggle = this.toggle;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return toggle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.subtitle;
            int i4 = 20 / 0;
        } else {
            str = this.subtitle;
        }
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.navigationTitle;
        }
        throw null;
    }

    public final Info getInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.info;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanAutomaticPaymentModel)) {
            return false;
        }
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = (RotativeLoanAutomaticPaymentModel) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanAutomaticPaymentModel.navigationTitle)) {
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, rotativeLoanAutomaticPaymentModel.title) || !Intrinsics.areEqual(this.subtitle, rotativeLoanAutomaticPaymentModel.subtitle) || !Intrinsics.areEqual(this.toggle, rotativeLoanAutomaticPaymentModel.toggle) || !Intrinsics.areEqual(this.info, rotativeLoanAutomaticPaymentModel.info)) {
            return false;
        }
        int i6 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final RotativeLoanAutomaticPaymentModel copy(String navigationTitle, String title, String subtitle, Toggle toggle, Info info) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(toggle, "");
        Intrinsics.checkNotNullParameter(info, "");
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = new RotativeLoanAutomaticPaymentModel(navigationTitle, title, subtitle, toggle, info);
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
        return rotativeLoanAutomaticPaymentModel;
    }

    public final Info component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Info info = this.info;
        int i4 = i2 + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return info;
        }
        obj.hashCode();
        throw null;
    }

    public final Toggle component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Toggle toggle = this.toggle;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return toggle;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.subtitle;
        int i4 = i2 + 41;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ RotativeLoanAutomaticPaymentModel copy$default(RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel, String str, String str2, String str3, Toggle toggle, Info info, int i, Object obj) {
        String str4;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = rotativeLoanAutomaticPaymentModel.navigationTitle;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                str4 = rotativeLoanAutomaticPaymentModel.title;
                int i6 = 1 / 0;
            } else {
                str4 = rotativeLoanAutomaticPaymentModel.title;
            }
            str2 = str4;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = rotativeLoanAutomaticPaymentModel.subtitle;
            int i7 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            toggle = rotativeLoanAutomaticPaymentModel.toggle;
        }
        Toggle toggle2 = toggle;
        if ((i & 16) != 0) {
            int i9 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            info = rotativeLoanAutomaticPaymentModel.info;
        }
        return rotativeLoanAutomaticPaymentModel.copy(str5, str6, str7, toggle2, info);
    }
}
