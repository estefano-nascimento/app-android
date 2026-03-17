package br.com.xpinc.credit.rotativeloan.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;", "", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "openContracts", "closedContracts", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getOpenContracts", "getClosedContracts", "Contract", "Button", "Item"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanContractsHomeModel {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<Contract> closedContracts;
    private final List<Contract> openContracts;

    public RotativeLoanContractsHomeModel(List<Contract> list, List<Contract> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.openContracts = list;
        this.closedContracts = list2;
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JJ\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b$\u0010\u0011R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "", "", "title", "subtitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;", "primaryButton", "secondaryButton", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Item;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;", "getPrimaryButton", "getSecondaryButton", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Contract {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final List<Item> items;
        private final Button primaryButton;
        private final Button secondaryButton;
        private final String subtitle;
        private final String title;

        public Contract(String str, String str2, Button button, Button button2, List<Item> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(button, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.subtitle = str2;
            this.primaryButton = button;
            this.secondaryButton = button2;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            Button button = this.primaryButton;
            Button button2 = this.secondaryButton;
            List<Item> list = this.items;
            StringBuilder sb = new StringBuilder("Contract(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(", primaryButton=");
            sb.append(button);
            sb.append(", secondaryButton=");
            sb.append(button2);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.title.hashCode();
            int iHashCode3 = this.subtitle.hashCode();
            int iHashCode4 = this.primaryButton.hashCode();
            Button button = this.secondaryButton;
            if (button == null) {
                int i4 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                iHashCode = 0;
            } else {
                iHashCode = button.hashCode();
            }
            int iHashCode5 = (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + this.items.hashCode();
            int i6 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return iHashCode5;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 95;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 59 / 0;
            }
            return str;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.subtitle;
            int i5 = i2 + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final Button getSecondaryButton() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Button button = this.secondaryButton;
            int i5 = i3 + 83;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return button;
        }

        public final Button getPrimaryButton() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Button button = this.primaryButton;
            int i5 = i3 + 71;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return button;
            }
            throw null;
        }

        public final List<Item> getItems() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 59;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<Item> list = this.items;
            int i5 = i2 + 31;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof Contract) {
                Contract contract = (Contract) other;
                return Intrinsics.areEqual(this.title, contract.title) && Intrinsics.areEqual(this.subtitle, contract.subtitle) && Intrinsics.areEqual(this.primaryButton, contract.primaryButton) && Intrinsics.areEqual(this.secondaryButton, contract.secondaryButton) && Intrinsics.areEqual(this.items, contract.items);
            }
            int i4 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Contract copy(String title, String subtitle, Button primaryButton, Button secondaryButton, List<Item> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            Intrinsics.checkNotNullParameter(primaryButton, "");
            Intrinsics.checkNotNullParameter(items, "");
            Contract contract = new Contract(title, subtitle, primaryButton, secondaryButton, items);
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return contract;
        }

        public final List<Item> component5() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            List<Item> list = this.items;
            int i5 = i3 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 94 / 0;
            }
            return list;
        }

        public final Button component4() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Button button = this.secondaryButton;
            int i5 = i3 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return button;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Button component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Button button = this.primaryButton;
            int i5 = i2 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return button;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.subtitle;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.title;
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Contract copy$default(Contract contract, String str, String str2, Button button, Button button2, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 99;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                str = contract.title;
            }
            String str3 = str;
            if ((i & 2) != 0) {
                int i6 = i4 + 65;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    String str4 = contract.subtitle;
                    throw null;
                }
                str2 = contract.subtitle;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                int i7 = i4 + 61;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                button = contract.primaryButton;
                if (i8 != 0) {
                    int i9 = 64 / 0;
                }
            }
            Button button3 = button;
            if ((i & 8) != 0) {
                int i10 = i4 + 115;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                button2 = contract.secondaryButton;
                if (i11 != 0) {
                    int i12 = 80 / 0;
                }
            }
            Button button4 = button2;
            if ((i & 16) != 0) {
                list = contract.items;
            }
            return contract.copy(str3, str5, button3, button4, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;", "", "", "title", "action", "analyticsItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Button;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Button {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String action;
        private final String analyticsItemId;
        private final String title;

        public Button(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.title = str;
            this.action = str2;
            this.analyticsItemId = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.action;
            String str3 = this.analyticsItemId;
            StringBuilder sb = new StringBuilder("Button(title=");
            sb.append(str);
            sb.append(", action=");
            sb.append(str2);
            sb.append(", analyticsItemId=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.title.hashCode();
            return i3 != 0 ? (((iHashCode % 45) << this.action.hashCode()) / 43) >> this.analyticsItemId.hashCode() : (((iHashCode * 31) + this.action.hashCode()) * 31) + this.analyticsItemId.hashCode();
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 61;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.analyticsItemId;
            int i5 = i3 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 47;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.action;
            int i5 = i2 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            if (!Intrinsics.areEqual(this.title, button.title)) {
                int i4 = IsEnabledMessageCompanion + 27;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.action, button.action)) {
                return false;
            }
            if (Intrinsics.areEqual(this.analyticsItemId, button.analyticsItemId)) {
                return true;
            }
            int i6 = ColorUtils + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Button copy(String title, String action, String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            Button button = new Button(title, action, analyticsItemId);
            int i2 = ColorUtils + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return button;
            }
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.analyticsItemId;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 5;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.action;
            int i4 = i2 + 65;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 81;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Button copy$default(Button button, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 15;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                str = button.title;
            }
            if ((i & 2) != 0) {
                str2 = button.action;
            }
            if ((i & 4) != 0) {
                str3 = button.analyticsItemId;
                int i6 = i4 + 59;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return button.copy(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Item;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Item;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Item {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final String label;
        private final String value;

        public Item(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("Item(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.value.hashCode();
            int i4 = ColorUtils + 53;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.value;
            int i4 = i3 + 9;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 96 / 0;
            }
            return str;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 91;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 117;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                int i2 = IsEnabledMessage + 5;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Item item = (Item) other;
            if (!Intrinsics.areEqual(this.label, item.label)) {
                int i4 = IsEnabledMessage + 115;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.value, item.value)) {
                return true;
            }
            int i6 = IsEnabledMessage + 91;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Item copy(String label, String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            Item item = new Item(label, value);
            int i2 = ColorUtils + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return item;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 41;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 41;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    String str3 = item.label;
                    throw null;
                }
                str = item.label;
            }
            if ((i & 2) != 0) {
                str2 = item.value;
            }
            return item.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<Contract> list = this.openContracts;
        List<Contract> list2 = this.closedContracts;
        StringBuilder sb = new StringBuilder("RotativeLoanContractsHomeModel(openContracts=");
        sb.append(list);
        sb.append(", closedContracts=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.openContracts.hashCode() * 31) + this.closedContracts.hashCode();
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<Contract> getOpenContracts() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.openContracts;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Contract> getClosedContracts() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<Contract> list = this.closedContracts;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 91;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (other instanceof RotativeLoanContractsHomeModel) {
            RotativeLoanContractsHomeModel rotativeLoanContractsHomeModel = (RotativeLoanContractsHomeModel) other;
            return Intrinsics.areEqual(this.openContracts, rotativeLoanContractsHomeModel.openContracts) && Intrinsics.areEqual(this.closedContracts, rotativeLoanContractsHomeModel.closedContracts);
        }
        int i8 = i2 + 27;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final RotativeLoanContractsHomeModel copy(List<Contract> openContracts, List<Contract> closedContracts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(openContracts, "");
        Intrinsics.checkNotNullParameter(closedContracts, "");
        RotativeLoanContractsHomeModel rotativeLoanContractsHomeModel = new RotativeLoanContractsHomeModel(openContracts, closedContracts);
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsHomeModel;
    }

    public final List<Contract> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<Contract> list = this.closedContracts;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return list;
    }

    public final List<Contract> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<Contract> list = this.openContracts;
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanContractsHomeModel copy$default(RotativeLoanContractsHomeModel rotativeLoanContractsHomeModel, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = rotativeLoanContractsHomeModel.openContracts;
            int i3 = FlutterError + 123;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 81;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            list2 = rotativeLoanContractsHomeModel.closedContracts;
        }
        return rotativeLoanContractsHomeModel.copy(list, list2);
    }
}
