package br.com.xpinc.finance.logger.model;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics;", "Lbr/com/xpinc/finance/logger/model/IFinanceEvent;", "", "category", "label", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCategory", "getLabel", "getAction", "Companion", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceEventAnalytics implements IFinanceEvent {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final String category;
    private final String label;

    public FinanceEventAnalytics(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.category = str;
        this.label = str2;
        this.action = str3;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000b\u0010\tJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\b\u001a\u00020\u00058\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\n\u001a\u00020\u00058\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\"\u0010\u000b\u001a\u00020\u00058\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics$Builder;", "", "<init>", "()V", "Lkotlin/Function0;", "", "lambda", "", "category", "(Lkotlin/jvm/functions/Function0;)V", "label", "action", "Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics;", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getLabel", "setLabel", "getAction", "setAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public String action;
        public String category;
        public String label;

        public final String getCategory() {
            int i = 2 % 2;
            String str = this.category;
            Object obj = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                return null;
            }
            int i2 = IsEnabledMessage;
            int i3 = i2 + 45;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 125;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.label;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                return null;
            }
            int i4 = i3 + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
        
            if ((r2 % 2) != 0) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
        
            if (r1 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
        
            if (r1 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        
            r2 = r2 + 5;
            br.com.xpinc.finance.logger.model.FinanceEventAnalytics.Builder.IsEnabledMessageCompanion = r2 % 128;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String getAction() {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.logger.model.FinanceEventAnalytics.Builder.IsEnabledMessageCompanion
                int r1 = r1 + 23
                int r2 = r1 % 128
                br.com.xpinc.finance.logger.model.FinanceEventAnalytics.Builder.IsEnabledMessage = r2
                int r1 = r1 % r0
                r3 = 0
                if (r1 != 0) goto L18
                java.lang.String r1 = r5.action
                r4 = 84
                int r4 = r4 / 0
                if (r1 == 0) goto L27
                goto L1c
            L18:
                java.lang.String r1 = r5.action
                if (r1 == 0) goto L27
            L1c:
                int r2 = r2 + 5
                int r4 = r2 % 128
                br.com.xpinc.finance.logger.model.FinanceEventAnalytics.Builder.IsEnabledMessageCompanion = r4
                int r2 = r2 % r0
                if (r2 != 0) goto L26
                return r1
            L26:
                throw r3
            L27:
                java.lang.String r0 = ""
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.logger.model.FinanceEventAnalytics.Builder.getAction():java.lang.String");
        }

        public final void category(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            setCategory(lambda.invoke());
            int i4 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public final void label(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            setLabel(lambda.invoke());
            int i4 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 0;
            }
        }

        public final void action(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            setAction(lambda.invoke());
            int i4 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final FinanceEventAnalytics build() {
            int i = 2 % 2;
            FinanceEventAnalytics financeEventAnalytics = new FinanceEventAnalytics(getCategory(), getLabel(), getAction());
            int i2 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return financeEventAnalytics;
        }

        public final void setLabel(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            int i4 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void setCategory(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.category = str;
            if (i3 != 0) {
                int i4 = 47 / 0;
            }
            int i5 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setAction(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.action = str;
            int i4 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.category;
        String str2 = this.label;
        String str3 = this.action;
        StringBuilder sb = new StringBuilder("FinanceEventAnalytics(category=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.category.hashCode();
        return i3 != 0 ? (((iHashCode >>> 7) >> this.label.hashCode()) * 41) >>> this.action.hashCode() : (((iHashCode * 31) + this.label.hashCode()) * 31) + this.action.hashCode();
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 45 / 0;
        }
        return str;
    }

    public final String getCategory() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.category;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 103;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof FinanceEventAnalytics)) {
            int i7 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        FinanceEventAnalytics financeEventAnalytics = (FinanceEventAnalytics) other;
        if (!Intrinsics.areEqual(this.category, financeEventAnalytics.category)) {
            return false;
        }
        if (Intrinsics.areEqual(this.label, financeEventAnalytics.label)) {
            return !(Intrinsics.areEqual(this.action, financeEventAnalytics.action) ^ true);
        }
        int i9 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final FinanceEventAnalytics copy(String category, String label, String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(category, "");
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(action, "");
        FinanceEventAnalytics financeEventAnalytics = new FinanceEventAnalytics(category, label, action);
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return financeEventAnalytics;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.category;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ FinanceEventAnalytics copy$default(FinanceEventAnalytics financeEventAnalytics, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 41;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = financeEventAnalytics.category;
        }
        if ((i & 2) != 0) {
            str2 = financeEventAnalytics.label;
        }
        if ((i & 4) != 0) {
            str3 = financeEventAnalytics.action;
            int i5 = i4 + 17;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return financeEventAnalytics.copy(str, str2, str3);
    }

    static {
        int i = ColorUtils + 59;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
