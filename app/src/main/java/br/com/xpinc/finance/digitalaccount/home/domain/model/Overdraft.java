package br.com.xpinc.finance.digitalaccount.home.domain.model;

import br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "", "", "availableLimit", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "elegibilityStatus", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAvailableLimit", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "getElegibilityStatus", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Overdraft {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String availableLimit;
    private final ElegibilityStatus elegibilityStatus;

    public Overdraft(String str, ElegibilityStatus elegibilityStatus) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(elegibilityStatus, "");
        this.availableLimit = str;
        this.elegibilityStatus = elegibilityStatus;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "p0", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Overdraft ColorUtilsCompanion(OverdraftResponse p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String availableLimit = p0.getAvailableLimit();
            ElegibilityStatus.Companion companion = ElegibilityStatus.INSTANCE;
            Overdraft overdraft = new Overdraft(availableLimit, ElegibilityStatus.Companion.IsEnabledMessageCompanion(p0.getElegibilityStatus()));
            int i2 = FlutterError + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return overdraft;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.availableLimit;
        ElegibilityStatus elegibilityStatus = this.elegibilityStatus;
        StringBuilder sb = new StringBuilder("Overdraft(availableLimit=");
        sb.append(str);
        sb.append(", elegibilityStatus=");
        sb.append(elegibilityStatus);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.availableLimit.hashCode() * 31) + this.elegibilityStatus.hashCode();
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final ElegibilityStatus getElegibilityStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ElegibilityStatus elegibilityStatus = this.elegibilityStatus;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return elegibilityStatus;
    }

    public final String getAvailableLimit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.availableLimit;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Overdraft)) {
            int i2 = ColorUtilsCompanion + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Overdraft overdraft = (Overdraft) other;
        if (Intrinsics.areEqual(this.availableLimit, overdraft.availableLimit)) {
            return this.elegibilityStatus == overdraft.elegibilityStatus;
        }
        int i4 = ColorUtils + 13;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 109;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Overdraft copy(String availableLimit, ElegibilityStatus elegibilityStatus) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(availableLimit, "");
        Intrinsics.checkNotNullParameter(elegibilityStatus, "");
        Overdraft overdraft = new Overdraft(availableLimit, elegibilityStatus);
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return overdraft;
    }

    public final ElegibilityStatus component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ElegibilityStatus elegibilityStatus = this.elegibilityStatus;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return elegibilityStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.availableLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Overdraft copy$default(Overdraft overdraft, String str, ElegibilityStatus elegibilityStatus, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = overdraft.availableLimit;
        }
        if ((i & 2) != 0) {
            elegibilityStatus = overdraft.elegibilityStatus;
            int i5 = i3 + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return overdraft.copy(str, elegibilityStatus);
    }

    static {
        int i = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
