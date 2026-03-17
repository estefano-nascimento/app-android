package br.com.xpinc.finance.loading.presentation;

import android.os.Bundle;
import androidx.view.NavArgs;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragmentArgs;", "Landroidx/navigation/NavArgs;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoadingHomeFragmentArgs implements NavArgs {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private final boolean IsEnabledMessage;

    public LoadingHomeFragmentArgs(boolean z) {
        this.IsEnabledMessage = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LoadingHomeFragmentArgs(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 19;
            FlutterError = i3 % 128;
            boolean z2 = i3 % 2 != 0;
            int i4 = i2 + 113;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            z = z2;
        }
        this(z);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragmentArgs;", "FlutterError", "(Landroid/os/Bundle;)Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragmentArgs;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @JvmStatic
        public static LoadingHomeFragmentArgs FlutterError(Bundle p0) {
            boolean z;
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setClassLoader(LoadingHomeFragmentArgs.class.getClassLoader());
            if (!p0.containsKey("hasToToggleToInternationalAccount")) {
                z = false;
            } else {
                int i4 = ColorUtils + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    p0.getBoolean("hasToToggleToInternationalAccount");
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                z = p0.getBoolean("hasToToggleToInternationalAccount");
            }
            return new LoadingHomeFragmentArgs(z);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("LoadingHomeFragmentArgs(IsEnabledMessage=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int i3 = FlutterError + 61;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 70 / 0;
        }
        return iM;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == p0) {
            int i5 = i2 + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(p0 instanceof LoadingHomeFragmentArgs)) {
            int i7 = i2 + 107;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.IsEnabledMessage != ((LoadingHomeFragmentArgs) p0).IsEnabledMessage) {
            int i9 = i2 + 121;
            ColorUtilsCompanion = i9 % 128;
            return i9 % 2 == 0;
        }
        int i10 = i4 + 107;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return true;
    }

    @JvmStatic
    public static final LoadingHomeFragmentArgs fromBundle(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return Companion.FlutterError(bundle);
        }
        Companion.FlutterError(bundle);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public LoadingHomeFragmentArgs() {
        this(false, 1, null);
    }

    static {
        int i = IsEnabledMessageCompanion + 43;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
