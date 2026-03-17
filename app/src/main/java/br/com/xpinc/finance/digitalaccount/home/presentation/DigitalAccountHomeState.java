package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.alerts.SomaAlert;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "", "<init>", "()V", "ViewState", "ShowSections", "ShowToast", "ShowBalance", "Disclaimer", "ClipboardBanner", "ToggleEye", "NavigateBy", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowSections;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowToast;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DigitalAccountHomeState {
    private DigitalAccountHomeState() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "<init>", "()V", "ShowError", "ShowLoading", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState$ShowError;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState$ShowLoading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ViewState extends DigitalAccountHomeState {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState$ShowError;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;", "FlutterError", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ShowError extends ViewState {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final DigitalAccountHomeAction FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowError(DigitalAccountHomeAction digitalAccountHomeAction) {
                super(null);
                Intrinsics.checkNotNullParameter(digitalAccountHomeAction, "");
                this.FlutterError = digitalAccountHomeAction;
            }

            public final String toString() {
                int i = 2 % 2;
                DigitalAccountHomeAction digitalAccountHomeAction = this.FlutterError;
                StringBuilder sb = new StringBuilder("ShowError(FlutterError=");
                sb.append(digitalAccountHomeAction);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtilsCompanion + 57;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 9;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DigitalAccountHomeAction digitalAccountHomeAction = this.FlutterError;
                if (i3 != 0) {
                    return digitalAccountHomeAction.hashCode();
                }
                digitalAccountHomeAction.hashCode();
                throw null;
            }

            public final DigitalAccountHomeAction FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 75;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                DigitalAccountHomeAction digitalAccountHomeAction = this.FlutterError;
                int i5 = i3 + 79;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return digitalAccountHomeAction;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 75;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof ShowError) || !Intrinsics.areEqual(this.FlutterError, ((ShowError) p0).FlutterError)) {
                    return false;
                }
                int i4 = FlutterError + 33;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return true;
                }
                throw null;
            }
        }

        private ViewState() {
            super(null);
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState$ShowLoading;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "ColorUtils", "()Z", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ShowLoading extends ViewState {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final boolean ColorUtilsCompanion;

            public ShowLoading(boolean z) {
                super(null);
                this.ColorUtilsCompanion = z;
            }

            public final String toString() {
                int i = 2 % 2;
                boolean z = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("ShowLoading(ColorUtilsCompanion=");
                sb.append(z);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 115;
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
                int i2 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 10 / 0;
                }
                return iM;
            }

            public final boolean ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 71;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                if (i2 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                boolean z = this.ColorUtilsCompanion;
                int i4 = i3 + 119;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return z;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof ShowLoading)) {
                    int i2 = IsEnabledMessageCompanion + 65;
                    IsEnabledMessage = i2 % 128;
                    return i2 % 2 != 0;
                }
                if (this.ColorUtilsCompanion != ((ShowLoading) p0).ColorUtilsCompanion) {
                    int i3 = IsEnabledMessage + 63;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    return false;
                }
                int i5 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
        }

        public /* synthetic */ ViewState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowSections;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtilsCompanion", "()Ljava/util/List;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowSections extends DigitalAccountHomeState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<IHomeSection> IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ShowSections(List<? extends IHomeSection> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessageCompanion = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<IHomeSection> list = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ShowSections(IsEnabledMessageCompanion=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 103;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            if (i3 == 0) {
                int i4 = 16 / 0;
            }
            return iHashCode;
        }

        public final List<IHomeSection> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 17;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            List<IHomeSection> list = this.IsEnabledMessageCompanion;
            int i4 = i2 + 21;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 117;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof ShowSections) {
                return !(Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((ShowSections) p0).IsEnabledMessageCompanion) ^ true);
            }
            int i4 = ColorUtils + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowToast;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "", "p0", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "p1", "<init>", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "FlutterError", "()Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowToast extends DigitalAccountHomeState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final SomaAlert.Mode.Type ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ShowToast(String str, SomaAlert.Mode.Type type, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = ColorUtilsCompanion + 119;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    type = SomaAlert.Mode.Type.IsEnabledMessageCompanion;
                    int i3 = 28 / 0;
                } else {
                    type = SomaAlert.Mode.Type.IsEnabledMessageCompanion;
                }
                int i4 = FlutterError + 23;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            }
            this(str, type);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ShowToast(String str, SomaAlert.Mode.Type type) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(type, "");
            this.ColorUtils = str;
            this.ColorUtilsCompanion = type;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            SomaAlert.Mode.Type type = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("ShowToast(ColorUtils=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(type);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.ColorUtils.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 53;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final SomaAlert.Mode.Type FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtilsCompanion;
            }
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 69;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            int i5 = i2 + 93;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 109;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 94 / 0;
                }
                return true;
            }
            if (!(p0 instanceof ShowToast)) {
                return false;
            }
            ShowToast showToast = (ShowToast) p0;
            if (Intrinsics.areEqual(this.ColorUtils, showToast.ColorUtils)) {
                return this.ColorUtilsCompanion == showToast.ColorUtilsCompanion;
            }
            int i7 = ColorUtilsCompanion + 79;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "<init>", "()V", "InvestmentAccount", "DigitalAccount", "FutureEntries", "Error", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$DigitalAccount;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$Error;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$FutureEntries;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$InvestmentAccount;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ShowBalance extends DigitalAccountHomeState {
        private ShowBalance() {
            super(null);
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$InvestmentAccount;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class InvestmentAccount extends ShowBalance {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final String IsEnabledMessage;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final String ColorUtils;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final String ColorUtilsCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InvestmentAccount(String str, String str2, String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                this.ColorUtils = str;
                this.IsEnabledMessage = str2;
                this.ColorUtilsCompanion = str3;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.ColorUtils;
                String str2 = this.IsEnabledMessage;
                String str3 = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("InvestmentAccount(ColorUtils=");
                sb.append(str);
                sb.append(", IsEnabledMessage=");
                sb.append(str2);
                sb.append(", ColorUtilsCompanion=");
                sb.append(str3);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 31;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int iHashCode2 = this.ColorUtils.hashCode();
                String str = this.IsEnabledMessage;
                int iHashCode3 = 0;
                if (str == null) {
                    int i2 = IsEnabledMessage + 65;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                }
                String str2 = this.ColorUtilsCompanion;
                if (str2 != null) {
                    int i4 = ColorUtilsCompanion + 39;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    iHashCode3 = str2.hashCode();
                }
                return (((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3;
            }

            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                String str = this.ColorUtilsCompanion;
                if (i3 == 0) {
                    int i4 = 16 / 0;
                }
                return str;
            }

            public final String IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return this.IsEnabledMessage;
                }
                throw null;
            }

            public final String ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                String str = this.ColorUtils;
                if (i3 != 0) {
                    int i4 = 34 / 0;
                }
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof InvestmentAccount)) {
                    int i5 = i2 + 57;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return false;
                }
                InvestmentAccount investmentAccount = (InvestmentAccount) p0;
                if (!Intrinsics.areEqual(this.ColorUtils, investmentAccount.ColorUtils)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.IsEnabledMessage, investmentAccount.IsEnabledMessage)) {
                    return Intrinsics.areEqual(this.ColorUtilsCompanion, investmentAccount.ColorUtilsCompanion);
                }
                int i7 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$DigitalAccount;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class DigitalAccount extends ShowBalance {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;
            private final String ColorUtils;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final String FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DigitalAccount(String str, String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(str2, "");
                this.FlutterError = str;
                this.ColorUtils = str2;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.FlutterError;
                String str2 = this.ColorUtils;
                StringBuilder sb = new StringBuilder("DigitalAccount(FlutterError=");
                sb.append(str);
                sb.append(", ColorUtils=");
                sb.append(str2);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 29;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 77;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.FlutterError.hashCode();
                return i3 != 0 ? (iHashCode >> 58) / this.ColorUtils.hashCode() : (iHashCode * 31) + this.ColorUtils.hashCode();
            }

            public final String ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String str = this.ColorUtils;
                int i5 = i2 + 51;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 88 / 0;
                }
                return str;
            }

            public final String IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = this.FlutterError;
                int i5 = i2 + 41;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 33;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof DigitalAccount)) {
                    int i4 = i2 + 31;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                DigitalAccount digitalAccount = (DigitalAccount) p0;
                if (!Intrinsics.areEqual(this.FlutterError, digitalAccount.FlutterError)) {
                    int i6 = FlutterError + 101;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return false;
                }
                if (Intrinsics.areEqual(this.ColorUtils, digitalAccount.ColorUtils)) {
                    return true;
                }
                int i8 = FlutterError + 57;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return false;
                }
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$FutureEntries;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class FutureEntries extends ShowBalance {
            private static int ColorUtils = 1;
            private static int FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final String FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final String ColorUtils;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FutureEntries(String str, String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(str2, "");
                this.FlutterError = str;
                this.ColorUtils = str2;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.FlutterError;
                String str2 = this.ColorUtils;
                StringBuilder sb = new StringBuilder("FutureEntries(FlutterError=");
                sb.append(str);
                sb.append(", ColorUtils=");
                sb.append(str2);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 109;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 73;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = (this.FlutterError.hashCode() * 31) + this.ColorUtils.hashCode();
                int i4 = FlutterError + 75;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 93 / 0;
                }
                return iHashCode;
            }

            public final String IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 71;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                String str = this.ColorUtils;
                int i5 = i3 + 29;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final String ColorUtils() {
                int i = 2 % 2;
                int i2 = FlutterError + 77;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                String str = this.FlutterError;
                int i5 = i3 + 83;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return str;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = ColorUtils + 61;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof FutureEntries)) {
                    int i4 = FlutterError + 99;
                    ColorUtils = i4 % 128;
                    return i4 % 2 == 0;
                }
                FutureEntries futureEntries = (FutureEntries) p0;
                if (!Intrinsics.areEqual(this.FlutterError, futureEntries.FlutterError)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.ColorUtils, futureEntries.ColorUtils)) {
                    return true;
                }
                int i5 = ColorUtils + 51;
                FlutterError = i5 % 128;
                return i5 % 2 != 0;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance$Error;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Error extends ShowBalance {
            private static int ColorUtils = 1;
            public static final Error INSTANCE = new Error();
            private static int IsEnabledMessage;

            private Error() {
                super(null);
            }

            static {
                int i = ColorUtils + 71;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ ShowBalance(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "<init>", "()V", "Hide", "Show", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer$Hide;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer$Show;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Disclaimer extends DigitalAccountHomeState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer$Hide;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Hide extends Disclaimer {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            public static final Hide INSTANCE = new Hide();

            private Hide() {
                super(null);
            }

            static {
                int i = ColorUtilsCompanion + 113;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        private Disclaimer() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer$Show;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Show extends Disclaimer {
            private static int ColorUtilsCompanion = 0;
            public static final Show INSTANCE = new Show();
            private static int IsEnabledMessage = 1;

            private Show() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 7;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        public /* synthetic */ Disclaimer(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "<init>", "()V", "Hide", "Show", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner$Hide;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner$Show;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ClipboardBanner extends DigitalAccountHomeState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner$Hide;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Hide extends ClipboardBanner {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;
            public static final Hide INSTANCE = new Hide();

            private Hide() {
                super(null);
            }

            static {
                int i = FlutterError + 101;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        private ClipboardBanner() {
            super(null);
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner$Show;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ClipboardBanner;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "ColorUtils", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Show extends ClipboardBanner {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final ShowClipboardBannerVO FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Show(ShowClipboardBannerVO showClipboardBannerVO) {
                super(null);
                Intrinsics.checkNotNullParameter(showClipboardBannerVO, "");
                this.FlutterError = showClipboardBannerVO;
            }

            public final String toString() {
                int i = 2 % 2;
                ShowClipboardBannerVO showClipboardBannerVO = this.FlutterError;
                StringBuilder sb = new StringBuilder("Show(FlutterError=");
                sb.append(showClipboardBannerVO);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 107;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 63;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.FlutterError.hashCode();
                int i4 = FlutterError + 61;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return iHashCode;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final ShowClipboardBannerVO ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                ShowClipboardBannerVO showClipboardBannerVO = this.FlutterError;
                int i5 = i3 + 87;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return showClipboardBannerVO;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = FlutterError + 31;
                IsEnabledMessageCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Show)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.FlutterError, ((Show) p0).FlutterError)) {
                    return true;
                }
                int i3 = FlutterError + 51;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return false;
                }
                throw null;
            }
        }

        public /* synthetic */ ClipboardBanner(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "", "p0", "<init>", "(I)V", "FlutterError", "I", "ColorUtils", "()I", "Opened", "Closed", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye$Closed;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye$Opened;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ToggleEye extends DigitalAccountHomeState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtils;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye$Opened;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Opened extends ToggleEye {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final int ColorUtilsCompanion;

            public Opened(int i) {
                super(i, null);
                this.ColorUtilsCompanion = i;
            }

            public final String toString() {
                int i = 2 % 2;
                int i2 = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("Opened(ColorUtilsCompanion=");
                sb.append(i2);
                sb.append(")");
                String string = sb.toString();
                int i3 = ColorUtils + 91;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 79;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return this.ColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Opened)) {
                    return false;
                }
                if (this.ColorUtilsCompanion == ((Opened) p0).ColorUtilsCompanion) {
                    return true;
                }
                int i5 = i2 + 61;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i2 + 37;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    return false;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private ToggleEye(int i) {
            super(null);
            this.ColorUtils = i;
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye$Closed;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Closed extends ToggleEye {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final int ColorUtils;

            public Closed(int i) {
                super(i, null);
                this.ColorUtils = i;
            }

            public final String toString() {
                int i = 2 % 2;
                int i2 = this.ColorUtils;
                StringBuilder sb = new StringBuilder("Closed(ColorUtils=");
                sb.append(i2);
                sb.append(")");
                String string = sb.toString();
                int i3 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 43 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int i4 = this.ColorUtils;
                if (i3 != 0) {
                    int i5 = 7 / 0;
                }
                return i4;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 21;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (this == p0) {
                    int i5 = i4 + 39;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (!(p0 instanceof Closed) || this.ColorUtils != ((Closed) p0).ColorUtils) {
                    return false;
                }
                int i7 = i2 + 27;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return true;
            }
        }

        public final int ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 99;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.ColorUtils;
            int i6 = i2 + 109;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 31 / 0;
            }
            return i5;
        }

        public /* synthetic */ ToggleEye(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState;", "<init>", "()V", CoreConstants.Wrapper.Name.FLUTTER, "Deeplink", "Navigator", "NavigatorWithMultipleDirections", "Intent", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Deeplink;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Flutter;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Navigator;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$NavigatorWithMultipleDirections;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class NavigateBy extends DigitalAccountHomeState {

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Flutter;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Flutter extends NavigateBy {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final String FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Flutter(String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                this.FlutterError = str;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.FlutterError;
                StringBuilder sb = new StringBuilder("Flutter(FlutterError=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.FlutterError.hashCode();
                int i4 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return iHashCode;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final String ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 67;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                if (i2 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String str = this.FlutterError;
                int i4 = i3 + 77;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessage + 71;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof Flutter) || !Intrinsics.areEqual(this.FlutterError, ((Flutter) p0).FlutterError)) {
                    return false;
                }
                int i4 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
        }

        private NavigateBy() {
            super(null);
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Deeplink;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Deeplink extends NavigateBy {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final String IsEnabledMessageCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Deeplink(String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                this.IsEnabledMessageCompanion = str;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("Deeplink(IsEnabledMessageCompanion=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.IsEnabledMessageCompanion.hashCode();
                int i4 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final String FlutterError() {
                String str;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 83;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    str = this.IsEnabledMessageCompanion;
                    int i4 = 17 / 0;
                } else {
                    str = this.IsEnabledMessageCompanion;
                }
                int i5 = i2 + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessageCompanion + 15;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof Deeplink)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Deeplink) p0).IsEnabledMessageCompanion)) {
                    int i4 = ColorUtilsCompanion + 85;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return true;
                }
                int i6 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 23 / 0;
                }
                return false;
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Navigator;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Navigator extends NavigateBy {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;
            private final NavDirection IsEnabledMessageCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Navigator(NavDirection navDirection) {
                super(null);
                Intrinsics.checkNotNullParameter(navDirection, "");
                this.IsEnabledMessageCompanion = navDirection;
            }

            public final String toString() {
                int i = 2 % 2;
                NavDirection navDirection = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("Navigator(IsEnabledMessageCompanion=");
                sb.append(navDirection);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtilsCompanion + 95;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtils + 25;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                NavDirection navDirection = this.IsEnabledMessageCompanion;
                if (i3 == 0) {
                    return navDirection.hashCode();
                }
                navDirection.hashCode();
                throw null;
            }

            public final NavDirection IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 79;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                NavDirection navDirection = this.IsEnabledMessageCompanion;
                int i4 = i2 + 71;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 23 / 0;
                }
                return navDirection;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = ColorUtils + 51;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof Navigator)) {
                    int i4 = ColorUtilsCompanion + 25;
                    ColorUtils = i4 % 128;
                    return i4 % 2 == 0;
                }
                if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Navigator) p0).IsEnabledMessageCompanion)) {
                    return true;
                }
                int i5 = ColorUtils + 89;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$NavigatorWithMultipleDirections;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/util/List;", "IsEnabledMessage", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class NavigatorWithMultipleDirections extends NavigateBy {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;
            private final List<NavDirection> IsEnabledMessageCompanion;

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ NavigatorWithMultipleDirections(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = ColorUtilsCompanion + 27;
                    FlutterError = i2 % 128;
                    if (i2 % 2 != 0) {
                        CollectionsKt.emptyList();
                        throw null;
                    }
                    list = CollectionsKt.emptyList();
                    int i3 = ColorUtilsCompanion + 103;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 2 % 2;
                    }
                }
                this(list);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            private NavigatorWithMultipleDirections(List<? extends NavDirection> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "");
                this.IsEnabledMessageCompanion = list;
            }

            public final String toString() {
                int i = 2 % 2;
                List<NavDirection> list = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("NavigatorWithMultipleDirections(IsEnabledMessageCompanion=");
                sb.append(list);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtilsCompanion + 95;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 113;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    iHashCode = this.IsEnabledMessageCompanion.hashCode();
                    int i3 = 1 / 0;
                } else {
                    iHashCode = this.IsEnabledMessageCompanion.hashCode();
                }
                int i4 = FlutterError + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final List<NavDirection> IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List<NavDirection> list = this.IsEnabledMessageCompanion;
                int i5 = i2 + 109;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return list;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = FlutterError;
                int i3 = i2 + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (this == p0) {
                    return true;
                }
                if (p0 instanceof NavigatorWithMultipleDirections) {
                    return Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((NavigatorWithMultipleDirections) p0).IsEnabledMessageCompanion);
                }
                int i5 = i2 + 33;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 == 0;
            }

            public NavigatorWithMultipleDirections() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;", "<init>", "()V", "ToCustomerServiceForm", "ToNeedHelp", "ToComingSoon", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent$ToComingSoon;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent$ToCustomerServiceForm;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent$ToNeedHelp;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class Intent extends NavigateBy {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent$ToCustomerServiceForm;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class ToCustomerServiceForm extends Intent {
                private static int FlutterError = 1;
                public static final ToCustomerServiceForm INSTANCE = new ToCustomerServiceForm();
                private static int IsEnabledMessage;

                private ToCustomerServiceForm() {
                    super(null);
                }

                static {
                    int i = IsEnabledMessage + 19;
                    FlutterError = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 89 / 0;
                    }
                }
            }

            private Intent() {
                super(null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent$ToNeedHelp;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class ToNeedHelp extends Intent {
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;
                public static final ToNeedHelp INSTANCE = new ToNeedHelp();

                private ToNeedHelp() {
                    super(null);
                }

                static {
                    int i = ColorUtilsCompanion + 3;
                    FlutterError = i % 128;
                    if (i % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent$ToComingSoon;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy$Intent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "FlutterError", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "ColorUtils", "()Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class ToComingSoon extends Intent {
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
                private final ComingSoon IsEnabledMessageCompanion;

                public final String toString() {
                    int i = 2 % 2;
                    ComingSoon comingSoon = this.IsEnabledMessageCompanion;
                    StringBuilder sb = new StringBuilder("ToComingSoon(IsEnabledMessageCompanion=");
                    sb.append(comingSoon);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = ColorUtilsCompanion + 59;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    return string;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 81;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 != 0) {
                        this.IsEnabledMessageCompanion.hashCode();
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    int iHashCode = this.IsEnabledMessageCompanion.hashCode();
                    int i3 = IsEnabledMessage + 97;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    return iHashCode;
                }

                public final ComingSoon ColorUtils() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage;
                    int i3 = i2 + 55;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    ComingSoon comingSoon = this.IsEnabledMessageCompanion;
                    int i5 = i2 + 65;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return comingSoon;
                }

                /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
                
                    if ((r6 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon) != false) goto L13;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
                
                    r1 = r1 + 37;
                    br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.ColorUtilsCompanion = r1 % 128;
                    r1 = r1 % 2;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
                
                    return false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
                
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, ((br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon) r6).IsEnabledMessageCompanion)) == true) goto L16;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
                
                    return true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
                
                    r6 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.ColorUtilsCompanion + 123;
                    br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.IsEnabledMessage = r6 % 128;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
                
                    if ((r6 % 2) != 0) goto L20;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
                
                    return true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
                
                    return false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
                
                    if (r5 == r6) goto L8;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
                
                    if (r5 == r6) goto L8;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
                
                    return true;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final boolean equals(java.lang.Object r6) {
                    /*
                        r5 = this;
                        r0 = 2
                        int r1 = r0 % r0
                        int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.IsEnabledMessage
                        int r2 = r1 + 5
                        int r3 = r2 % 128
                        br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.ColorUtilsCompanion = r3
                        int r2 = r2 % r0
                        r3 = 0
                        r4 = 1
                        if (r2 == 0) goto L16
                        r2 = 54
                        int r2 = r2 / r3
                        if (r5 != r6) goto L19
                        goto L18
                    L16:
                        if (r5 != r6) goto L19
                    L18:
                        return r4
                    L19:
                        boolean r2 = r6 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon
                        if (r2 != 0) goto L25
                        int r1 = r1 + 37
                        int r6 = r1 % 128
                        br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.ColorUtilsCompanion = r6
                        int r1 = r1 % r0
                        return r3
                    L25:
                        br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState$NavigateBy$Intent$ToComingSoon r6 = (br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon) r6
                        br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon r1 = r5.IsEnabledMessageCompanion
                        br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon r6 = r6.IsEnabledMessageCompanion
                        boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                        r6 = r6 ^ r4
                        if (r6 == r4) goto L33
                        return r4
                    L33:
                        int r6 = br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.ColorUtilsCompanion
                        int r6 = r6 + 123
                        int r1 = r6 % 128
                        br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.IsEnabledMessage = r1
                        int r6 = r6 % r0
                        if (r6 != 0) goto L3f
                        r3 = r4
                    L3f:
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState.NavigateBy.Intent.ToComingSoon.equals(java.lang.Object):boolean");
                }
            }

            public /* synthetic */ Intent(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ NavigateBy(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ DigitalAccountHomeState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
