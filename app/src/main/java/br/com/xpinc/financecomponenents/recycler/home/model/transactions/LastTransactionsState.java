package br.com.xpinc.financecomponenents.recycler.home.model.transactions;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "", "<init>", "()V", "Idle", "Success", "Error", "Empty", "Loading", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Empty;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Error;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Idle;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Loading;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LastTransactionsState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Idle;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Idle extends LastTransactionsState {
        private static int ColorUtils = 0;
        public static final Idle INSTANCE = new Idle();
        private static int IsEnabledMessageCompanion = 1;

        private Idle() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 45;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private LastTransactionsState() {
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Success;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionStatementItem;", "data", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends LastTransactionsState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final List<TransactionSectionStatementItem> data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<TransactionSectionStatementItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.data = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<TransactionSectionStatementItem> list = this.data;
            StringBuilder sb = new StringBuilder("Success(data=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.data.hashCode();
                throw null;
            }
            int iHashCode = this.data.hashCode();
            int i3 = ColorUtils + 73;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 58 / 0;
            }
            return iHashCode;
        }

        public final List<TransactionSectionStatementItem> getData() {
            List<TransactionSectionStatementItem> list;
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                list = this.data;
                int i4 = 28 / 0;
            } else {
                list = this.data;
            }
            int i5 = i3 + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 39;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            if (other instanceof Success) {
                return Intrinsics.areEqual(this.data, ((Success) other).data);
            }
            int i3 = ColorUtils + 55;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            boolean z = i3 % 2 != 0;
            int i5 = i4 + 15;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Success copy(List<TransactionSectionStatementItem> data) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(data, "");
            Success success = new Success(data);
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 85 / 0;
            }
            return success;
        }

        public final List<TransactionSectionStatementItem> component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 53;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            List<TransactionSectionStatementItem> list = this.data;
            int i5 = i2 + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 15;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    List<TransactionSectionStatementItem> list2 = success.data;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                list = success.data;
            }
            return success.copy(list);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Error;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "", "iconRes", "titleRes", "subtitleRes", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Error;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getIconRes", "getTitleRes", "getSubtitleRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends LastTransactionsState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final int iconRes;
        private final int subtitleRes;
        private final int titleRes;

        public Error(int i, int i2, int i3) {
            super(null);
            this.iconRes = i;
            this.titleRes = i2;
            this.subtitleRes = i3;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.iconRes;
            int i3 = this.titleRes;
            int i4 = this.subtitleRes;
            StringBuilder sb = new StringBuilder("Error(iconRes=");
            sb.append(i2);
            sb.append(", titleRes=");
            sb.append(i3);
            sb.append(", subtitleRes=");
            sb.append(i4);
            sb.append(")");
            String string = sb.toString();
            int i5 = ColorUtils + 49;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 81 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 55;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = (((this.iconRes * 31) + this.titleRes) * 31) + this.subtitleRes;
            int i6 = i2 + 27;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getTitleRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 87;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.titleRes;
            int i6 = i2 + 117;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getSubtitleRes() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                i = this.subtitleRes;
                int i5 = 66 / 0;
            } else {
                i = this.subtitleRes;
            }
            int i6 = i3 + 13;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 25 / 0;
            }
            return i;
        }

        public final int getIconRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 119;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this.iconRes;
            int i5 = i2 + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            if (this.iconRes != error.iconRes || this.titleRes != error.titleRes) {
                return false;
            }
            if (this.subtitleRes == error.subtitleRes) {
                return true;
            }
            int i4 = i3 + 17;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Error copy(int iconRes, int titleRes, int subtitleRes) {
            int i = 2 % 2;
            Error error = new Error(iconRes, titleRes, subtitleRes);
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return error;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.subtitleRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 111;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.titleRes;
            int i6 = i2 + 67;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = this.iconRes;
            int i6 = i3 + 1;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public static /* synthetic */ Error copy$default(Error error, int i, int i2, int i3, int i4, Object obj) {
            int i5 = 2 % 2;
            if ((i4 & 1) != 0) {
                int i6 = IsEnabledMessage + 109;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    i = error.iconRes;
                    int i7 = 28 / 0;
                } else {
                    i = error.iconRes;
                }
            }
            if ((i4 & 2) != 0) {
                i2 = error.titleRes;
            }
            if ((i4 & 4) != 0) {
                i3 = error.subtitleRes;
            }
            Error errorCopy = error.copy(i, i2, i3);
            int i8 = IsEnabledMessage + 23;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 67 / 0;
            }
            return errorCopy;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Empty;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "", "iconRes", "iconTint", "descriptionRes", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Empty;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getIconRes", "getIconTint", "getDescriptionRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Empty extends LastTransactionsState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final int descriptionRes;
        private final int iconRes;
        private final int iconTint;

        public Empty(int i, int i2, int i3) {
            super(null);
            this.iconRes = i;
            this.iconTint = i2;
            this.descriptionRes = i3;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.iconRes;
            int i3 = this.iconTint;
            int i4 = this.descriptionRes;
            StringBuilder sb = new StringBuilder("Empty(iconRes=");
            sb.append(i2);
            sb.append(", iconTint=");
            sb.append(i3);
            sb.append(", descriptionRes=");
            sb.append(i4);
            sb.append(")");
            String string = sb.toString();
            int i5 = IsEnabledMessage + 47;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 77 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = (((this.iconRes * 31) + this.iconTint) * 31) + this.descriptionRes;
            int i6 = i3 + 79;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getIconTint() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 59;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 == 0) {
                i = this.iconTint;
                int i5 = 42 / 0;
            } else {
                i = this.iconTint;
            }
            int i6 = i4 + 81;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return i;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getIconRes() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.iconRes;
            }
            throw null;
        }

        public final int getDescriptionRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 81;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.descriptionRes;
            int i5 = i2 + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 93;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Empty)) {
                return false;
            }
            Empty empty = (Empty) other;
            if (this.iconRes != empty.iconRes) {
                int i6 = i4 + 93;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.iconTint != empty.iconTint) {
                return false;
            }
            if (this.descriptionRes == empty.descriptionRes) {
                return true;
            }
            int i8 = i2 + 59;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final Empty copy(int iconRes, int iconTint, int descriptionRes) {
            int i = 2 % 2;
            Empty empty = new Empty(iconRes, iconTint, descriptionRes);
            int i2 = ColorUtils + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return empty;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.descriptionRes;
            if (i3 != 0) {
                int i5 = 77 / 0;
            }
            return i4;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 57;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.iconTint;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 97;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                i = this.iconRes;
                int i5 = 11 / 0;
            } else {
                i = this.iconRes;
            }
            int i6 = i3 + 125;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 96 / 0;
            }
            return i;
        }

        public static /* synthetic */ Empty copy$default(Empty empty, int i, int i2, int i3, int i4, Object obj) {
            int i5 = 2 % 2;
            int i6 = ColorUtils;
            int i7 = i6 + 115;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            if ((i4 & 1) != 0) {
                i = empty.iconRes;
            }
            if ((i4 & 2) != 0) {
                int i9 = i6 + 113;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = empty.iconTint;
                    throw null;
                }
                i2 = empty.iconTint;
            }
            if ((i4 & 4) != 0) {
                i3 = empty.descriptionRes;
            }
            return empty.copy(i, i2, i3);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Loading;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends LastTransactionsState {
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 26 / 0;
            }
        }
    }

    public /* synthetic */ LastTransactionsState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
