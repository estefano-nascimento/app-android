package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import br.com.xpinc.financecomponenents.patterns.IShortcutAction;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V", "OnShortcut", "OnDisclaimer", "OnEyeToggleClicked", "OnInvestmentAccountWidgetClicked", "OnDigitalAccountBalanceWidgetClicked", "OnPullToRefresh", "RefreshBalance", "HasFocus", "BuildUI", "OnSettingsClicked", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$BuildUI;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$HasFocus;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDigitalAccountBalanceWidgetClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnEyeToggleClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnInvestmentAccountWidgetClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnPullToRefresh;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnSettingsClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$RefreshBalance;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DigitalAccountHomeAction implements IHomeAction {
    private DigitalAccountHomeAction() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\u0082\u0001\u0004\u0013\u0014\u0015\u0016"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "Lbr/com/xpinc/financecomponenents/patterns/IShortcutAction;", "", "p0", "", "p1", "<init>", "(ILjava/lang/String;)V", "ColorUtilsCompanion", "I", "FlutterError", "IsEnabledMessageCompanion", "Ljava/lang/String;", "()Ljava/lang/String;", "IsEnabledMessage", "PaymentClicked", "TransferenceClicked", "PixClicked", "DepositClicked", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$DepositClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$PaymentClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$PixClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$TransferenceClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class OnShortcut implements IShortcutAction {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        private OnShortcut(int i, String str) {
            this.FlutterError = i;
            this.IsEnabledMessage = str;
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$PaymentClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class PaymentClicked extends OnShortcut {
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final NavDirection FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PaymentClicked(NavDirection navDirection) {
                super(1, "", null);
                Intrinsics.checkNotNullParameter(navDirection, "");
                this.FlutterError = navDirection;
            }

            public final String toString() {
                int i = 2 % 2;
                NavDirection navDirection = this.FlutterError;
                StringBuilder sb = new StringBuilder("PaymentClicked(FlutterError=");
                sb.append(navDirection);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 83;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 111;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                NavDirection navDirection = this.FlutterError;
                if (i3 != 0) {
                    return navDirection.hashCode();
                }
                navDirection.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final NavDirection ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                NavDirection navDirection = this.FlutterError;
                int i5 = i2 + 67;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return navDirection;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessage + 83;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof PaymentClicked)) {
                    return false;
                }
                if (!(!Intrinsics.areEqual(this.FlutterError, ((PaymentClicked) p0).FlutterError))) {
                    return true;
                }
                int i4 = IsEnabledMessage + 23;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$TransferenceClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class TransferenceClicked extends OnShortcut {
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final String FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TransferenceClicked(String str) {
                super(2, str, null);
                Intrinsics.checkNotNullParameter(str, "");
                this.FlutterError = str;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.FlutterError;
                StringBuilder sb = new StringBuilder("TransferenceClicked(FlutterError=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 53;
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
                int i2 = FlutterError + 91;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                String str = this.FlutterError;
                if (i3 == 0) {
                    return str.hashCode();
                }
                str.hashCode();
                throw null;
            }

            @Override // br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeAction.OnShortcut
            public final String IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String str = this.FlutterError;
                int i5 = i2 + 59;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 51;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof TransferenceClicked)) {
                    int i5 = i3 + 1;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return false;
                }
                if (Intrinsics.areEqual(this.FlutterError, ((TransferenceClicked) p0).FlutterError)) {
                    return true;
                }
                int i7 = FlutterError + 103;
                IsEnabledMessage = i7 % 128;
                return i7 % 2 != 0;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$PixClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class PixClicked extends OnShortcut {
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;
            private final String ColorUtils;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PixClicked(String str) {
                super(3, str, null);
                Intrinsics.checkNotNullParameter(str, "");
                this.ColorUtils = str;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.ColorUtils;
                StringBuilder sb = new StringBuilder("PixClicked(ColorUtils=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 89;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 53;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.ColorUtils.hashCode();
                int i4 = FlutterError + 13;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            @Override // br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeAction.OnShortcut
            public final String IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                int i3 = i2 % 128;
                FlutterError = i3;
                if (i2 % 2 != 0) {
                    throw null;
                }
                String str = this.ColorUtils;
                int i4 = i3 + 37;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 62 / 0;
                }
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessageCompanion + 83;
                    FlutterError = i2 % 128;
                    if (i2 % 2 == 0) {
                        return true;
                    }
                    throw null;
                }
                if (p0 instanceof PixClicked) {
                    return Intrinsics.areEqual(this.ColorUtils, ((PixClicked) p0).ColorUtils);
                }
                int i3 = IsEnabledMessageCompanion + 21;
                FlutterError = i3 % 128;
                return i3 % 2 != 0;
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut$DepositClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class DepositClicked extends OnShortcut {
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final NavDirection ColorUtils;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DepositClicked(NavDirection navDirection) {
                super(4, "", null);
                Intrinsics.checkNotNullParameter(navDirection, "");
                this.ColorUtils = navDirection;
            }

            public final String toString() {
                int i = 2 % 2;
                NavDirection navDirection = this.ColorUtils;
                StringBuilder sb = new StringBuilder("DepositClicked(ColorUtils=");
                sb.append(navDirection);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 103;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 11;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    this.ColorUtils.hashCode();
                    throw null;
                }
                int iHashCode = this.ColorUtils.hashCode();
                int i3 = FlutterError + 21;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return iHashCode;
                }
                throw null;
            }

            public final NavDirection ColorUtils() {
                NavDirection navDirection;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 105;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    navDirection = this.ColorUtils;
                    int i4 = 81 / 0;
                } else {
                    navDirection = this.ColorUtils;
                }
                int i5 = i2 + 67;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return navDirection;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (this == p0) {
                    int i5 = i2 + 93;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (!(p0 instanceof DepositClicked)) {
                    int i7 = i2 + 5;
                    IsEnabledMessageCompanion = i7 % 128;
                    return i7 % 2 == 0;
                }
                if (!Intrinsics.areEqual(this.ColorUtils, ((DepositClicked) p0).ColorUtils)) {
                    return false;
                }
                int i8 = FlutterError + 97;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return true;
            }
        }

        public String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 81;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.IsEnabledMessage;
            int i4 = i2 + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 87 / 0;
            }
            return str;
        }

        public /* synthetic */ OnShortcut(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V", "KnowMoreClicked", "CloseClicked", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer$CloseClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer$KnowMoreClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class OnDisclaimer extends DigitalAccountHomeAction {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer$KnowMoreClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class KnowMoreClicked extends OnDisclaimer {
            private static int FlutterError = 1;
            public static final KnowMoreClicked INSTANCE = new KnowMoreClicked();
            private static int IsEnabledMessageCompanion;

            private KnowMoreClicked() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 7;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }

        private OnDisclaimer() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer$CloseClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class CloseClicked extends OnDisclaimer {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            public static final CloseClicked INSTANCE = new CloseClicked();

            private CloseClicked() {
                super(null);
            }

            static {
                int i = FlutterError + 7;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 56 / 0;
                }
            }
        }

        public /* synthetic */ OnDisclaimer(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnEyeToggleClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "IsEnabledMessageCompanion", "()Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnEyeToggleClicked extends DigitalAccountHomeAction {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final boolean FlutterError;

        public OnEyeToggleClicked(boolean z) {
            super(null);
            this.FlutterError = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.FlutterError;
            StringBuilder sb = new StringBuilder("OnEyeToggleClicked(FlutterError=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.FlutterError;
            int i5 = i2 + 45;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
            int i4 = IsEnabledMessage + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 21;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof OnEyeToggleClicked)) {
                int i4 = FlutterError + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.FlutterError == ((OnEyeToggleClicked) p0).FlutterError) {
                return true;
            }
            int i6 = FlutterError + 39;
            IsEnabledMessage = i6 % 128;
            return !(i6 % 2 != 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnInvestmentAccountWidgetClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnInvestmentAccountWidgetClicked extends DigitalAccountHomeAction {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final OnInvestmentAccountWidgetClicked INSTANCE = new OnInvestmentAccountWidgetClicked();

        private OnInvestmentAccountWidgetClicked() {
            super(null);
        }

        static {
            int i = FlutterError + 91;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 7 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDigitalAccountBalanceWidgetClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnDigitalAccountBalanceWidgetClicked extends DigitalAccountHomeAction {
        private static int ColorUtilsCompanion = 0;
        public static final OnDigitalAccountBalanceWidgetClicked INSTANCE = new OnDigitalAccountBalanceWidgetClicked();
        private static int IsEnabledMessageCompanion = 1;

        private OnDigitalAccountBalanceWidgetClicked() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 38 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnPullToRefresh;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnPullToRefresh extends DigitalAccountHomeAction {
        private static int FlutterError = 1;
        public static final OnPullToRefresh INSTANCE = new OnPullToRefresh();
        private static int IsEnabledMessage;

        private OnPullToRefresh() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 73;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$RefreshBalance;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RefreshBalance extends DigitalAccountHomeAction {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final RefreshBalance INSTANCE = new RefreshBalance();

        private RefreshBalance() {
            super(null);
        }

        static {
            int i = ColorUtils + 113;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$HasFocus;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HasFocus extends DigitalAccountHomeAction {
        private static int ColorUtils = 1;
        public static final HasFocus INSTANCE = new HasFocus();
        private static int IsEnabledMessage;

        private HasFocus() {
            super(null);
        }

        static {
            int i = ColorUtils + 75;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$BuildUI;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BuildUI extends DigitalAccountHomeAction {
        private static int ColorUtils = 1;
        public static final BuildUI INSTANCE = new BuildUI();
        private static int IsEnabledMessage;

        private BuildUI() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 67;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnSettingsClicked;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnSettingsClicked extends DigitalAccountHomeAction {
        private static int ColorUtils = 0;
        public static final OnSettingsClicked INSTANCE = new OnSettingsClicked();
        private static int IsEnabledMessageCompanion = 1;

        private OnSettingsClicked() {
            super(null);
        }

        static {
            int i = ColorUtils + 45;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ DigitalAccountHomeAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
