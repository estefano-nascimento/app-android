package br.com.xpinc.finance.digitalaccount.flutter;

import android.os.Bundle;
import androidx.view.NavArgs;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/flutter/FinanceFlutterHomeFragmentArgs;", "Landroidx/navigation/NavArgs;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "FlutterError", "()Z", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceFlutterHomeFragmentArgs implements NavArgs {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    public FinanceFlutterHomeFragmentArgs(boolean z) {
        this.IsEnabledMessageCompanion = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceFlutterHomeFragmentArgs(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            z = !(i2 % 2 == 0);
            int i3 = 2 % 2;
        }
        this(z);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/flutter/FinanceFlutterHomeFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Lbr/com/xpinc/finance/digitalaccount/flutter/FinanceFlutterHomeFragmentArgs;", "IsEnabledMessage", "(Landroid/os/Bundle;)Lbr/com/xpinc/finance/digitalaccount/flutter/FinanceFlutterHomeFragmentArgs;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @JvmStatic
        public static FinanceFlutterHomeFragmentArgs IsEnabledMessage(Bundle p0) {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtils + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setClassLoader(FinanceFlutterHomeFragmentArgs.class.getClassLoader());
            Object obj = null;
            if (p0.containsKey("hasToToggleToInternationalAccount")) {
                int i4 = ColorUtils + 83;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    p0.getBoolean("hasToToggleToInternationalAccount");
                    obj.hashCode();
                    throw null;
                }
                z = p0.getBoolean("hasToToggleToInternationalAccount");
            } else {
                int i5 = ColorUtils + 31;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                z = false;
            }
            FinanceFlutterHomeFragmentArgs financeFlutterHomeFragmentArgs = new FinanceFlutterHomeFragmentArgs(z);
            int i7 = IsEnabledMessageCompanion + 73;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                return financeFlutterHomeFragmentArgs;
            }
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("FinanceFlutterHomeFragmentArgs(IsEnabledMessageCompanion=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return UByte$$ExternalSyntheticBackport0.m(z);
        }
        UByte$$ExternalSyntheticBackport0.m(z);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this != p0) {
            return (p0 instanceof FinanceFlutterHomeFragmentArgs) && this.IsEnabledMessageCompanion == ((FinanceFlutterHomeFragmentArgs) p0).IsEnabledMessageCompanion;
        }
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        return i5 % 2 == 0;
    }

    @JvmStatic
    public static final FinanceFlutterHomeFragmentArgs fromBundle(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FinanceFlutterHomeFragmentArgs financeFlutterHomeFragmentArgsIsEnabledMessage = Companion.IsEnabledMessage(bundle);
        int i4 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return financeFlutterHomeFragmentArgsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FinanceFlutterHomeFragmentArgs() {
        this(false, 1, null);
    }

    static {
        int i = FlutterError + 85;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
