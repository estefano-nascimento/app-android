package br.com.xpinc.trading.orderdetail.presentation.view;

import android.os.Bundle;
import androidx.view.NavDirections;
import br.com.xpinc.trading.orderdetail.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingDetailFragmentDirections;", "", "<init>", "()V", "Companion", "ActionEdit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingDetailFragmentDirections {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\n8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00158WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0016"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingDetailFragmentDirections$ActionEdit;", "Landroidx/navigation/NavDirections;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError", "I", "IsEnabledMessageCompanion", "Landroid/os/Bundle;", "()Landroid/os/Bundle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class ActionEdit implements NavDirections {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        public ActionEdit(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessageCompanion = R.id.ColorUtilsCompanion;
        }

        @Override // androidx.view.NavDirections
        /* JADX INFO: renamed from: FlutterError */
        public final Bundle getColorUtils() {
            int i = 2 % 2;
            Bundle bundle = new Bundle();
            bundle.putString("myString", this.ColorUtilsCompanion);
            int i2 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return bundle;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("ActionEdit(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.view.NavDirections
        /* JADX INFO: renamed from: ColorUtils */
        public final int getIsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessageCompanion;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof ActionEdit)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((ActionEdit) p0).ColorUtilsCompanion)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    private StockTradingDetailFragmentDirections() {
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingDetailFragmentDirections$Companion;", "", "<init>", "()V", "", "p0", "Landroidx/navigation/NavDirections;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Landroidx/navigation/NavDirections;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static NavDirections IsEnabledMessageCompanion(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ActionEdit actionEdit = new ActionEdit(p0);
            int i2 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 66 / 0;
            }
            return actionEdit;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
