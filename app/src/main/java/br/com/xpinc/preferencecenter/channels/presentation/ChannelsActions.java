package br.com.xpinc.preferencecenter.channels.presentation;

import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "", "<init>", "()V", "ShowModal", "NavigateTo", "ShowSuccessTooltip", "ShowErrorTooltip", "FinishActivity", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$FinishActivity;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$NavigateTo;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$ShowErrorTooltip;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$ShowModal;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$ShowSuccessTooltip;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ChannelsActions {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$ShowModal;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "ColorUtils", "()Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowModal extends ChannelsActions {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final PreferenceCenterModal FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowModal(PreferenceCenterModal preferenceCenterModal) {
            super(null);
            Intrinsics.checkNotNullParameter(preferenceCenterModal, "");
            this.FlutterError = preferenceCenterModal;
        }

        public final String toString() {
            int i = 2 % 2;
            PreferenceCenterModal preferenceCenterModal = this.FlutterError;
            StringBuilder sb = new StringBuilder("ShowModal(FlutterError=");
            sb.append(preferenceCenterModal);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = FlutterError + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final PreferenceCenterModal ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            PreferenceCenterModal preferenceCenterModal = this.FlutterError;
            int i5 = i3 + 73;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return preferenceCenterModal;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 25;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 97;
                FlutterError = i6 % 128;
                return i6 % 2 == 0;
            }
            if (p0 instanceof ShowModal) {
                return Intrinsics.areEqual(this.FlutterError, ((ShowModal) p0).FlutterError);
            }
            int i7 = i4 + 101;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i4 + 13;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
    }

    private ChannelsActions() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$NavigateTo;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateTo extends ChannelsActions {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateTo(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("NavigateTo(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 107;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtils;
            if (i3 != 0) {
                return str.hashCode();
            }
            str.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 111;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof NavigateTo) {
                return Intrinsics.areEqual(this.ColorUtils, ((NavigateTo) p0).ColorUtils);
            }
            int i2 = FlutterError;
            int i3 = i2 + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 3;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$ShowSuccessTooltip;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowSuccessTooltip extends ChannelsActions {
        private static int FlutterError = 0;
        public static final ShowSuccessTooltip INSTANCE = new ShowSuccessTooltip();
        private static int IsEnabledMessage = 1;

        private ShowSuccessTooltip() {
            super(null);
        }

        static {
            int i = FlutterError + 5;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$ShowErrorTooltip;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowErrorTooltip extends ChannelsActions {
        private static int FlutterError = 1;
        public static final ShowErrorTooltip INSTANCE = new ShowErrorTooltip();
        private static int IsEnabledMessage;

        private ShowErrorTooltip() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 55;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 21 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions$FinishActivity;", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FinishActivity extends ChannelsActions {
        public static final FinishActivity INSTANCE = new FinishActivity();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private FinishActivity() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 119;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ChannelsActions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
