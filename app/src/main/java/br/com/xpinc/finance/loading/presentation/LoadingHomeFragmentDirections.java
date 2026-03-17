package br.com.xpinc.finance.loading.presentation;

import android.os.Bundle;
import androidx.view.NavDirections;
import br.com.xpinc.finance.digitalaccount.R;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragmentDirections;", "", "<init>", "()V", "Companion", "ActionFragmentLoadingHomeToFragmentFlutterHome"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingHomeFragmentDirections {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\t8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragmentDirections$ActionFragmentLoadingHomeToFragmentFlutterHome;", "Landroidx/navigation/NavDirections;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage", "ColorUtilsCompanion", "I", "ColorUtils", "FlutterError", "Landroid/os/Bundle;", "()Landroid/os/Bundle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class ActionFragmentLoadingHomeToFragmentFlutterHome implements NavDirections {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final boolean IsEnabledMessage;

        private ActionFragmentLoadingHomeToFragmentFlutterHome(boolean z) {
            this.IsEnabledMessage = z;
            this.FlutterError = R.id.IsEnabledMessageCompanion;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ActionFragmentLoadingHomeToFragmentFlutterHome(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtils + 45;
                IsEnabledMessage = i2 % 128;
                z = i2 % 2 == 0;
                int i3 = 2 % 2;
            }
            this(z);
        }

        @Override // androidx.view.NavDirections
        /* JADX INFO: renamed from: FlutterError */
        public final Bundle getColorUtils() {
            int i = 2 % 2;
            Bundle bundle = new Bundle();
            bundle.putBoolean("hasToToggleToInternationalAccount", this.IsEnabledMessage);
            int i2 = IsEnabledMessage + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return bundle;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("ActionFragmentLoadingHomeToFragmentFlutterHome(IsEnabledMessage=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            int i4 = IsEnabledMessage + 29;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return iM;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.view.NavDirections
        /* JADX INFO: renamed from: ColorUtils */
        public final int getIsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 9;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.FlutterError;
            int i6 = i2 + 1;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 33 / 0;
            }
            return i5;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 65;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                int i5 = i2 + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 75 / 0;
                }
                return true;
            }
            if (!(p0 instanceof ActionFragmentLoadingHomeToFragmentFlutterHome)) {
                int i7 = i4 + 101;
                ColorUtils = i7 % 128;
                return i7 % 2 != 0;
            }
            if (this.IsEnabledMessage == ((ActionFragmentLoadingHomeToFragmentFlutterHome) p0).IsEnabledMessage) {
                return true;
            }
            int i8 = i2 + 97;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public ActionFragmentLoadingHomeToFragmentFlutterHome() {
            this(false, 1, null);
        }
    }

    private LoadingHomeFragmentDirections() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragmentDirections$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 121;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 96 / 0;
        }
    }
}
