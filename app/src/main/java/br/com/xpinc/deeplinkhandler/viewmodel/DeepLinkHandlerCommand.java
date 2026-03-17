package br.com.xpinc.deeplinkhandler.viewmodel;

import android.net.Uri;
import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand;", "", "<init>", "()V", "OpenMainActivity", "OpenSplash", "OpenDeepLinkWithMainActivity", "OpenDeepLink", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenDeepLink;", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenDeepLinkWithMainActivity;", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenMainActivity;", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenSplash;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DeepLinkHandlerCommand {
    private DeepLinkHandlerCommand() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenMainActivity;", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenMainActivity extends DeepLinkHandlerCommand {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenMainActivity(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("OpenMainActivity(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 15;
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
            int i2 = FlutterError + 97;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = FlutterError + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 37;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 107;
            ColorUtils = i5 % 128;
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
                int i2 = ColorUtils + 37;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 40 / 0;
                }
                return true;
            }
            if (p0 instanceof OpenMainActivity) {
                return Intrinsics.areEqual(this.ColorUtils, ((OpenMainActivity) p0).ColorUtils);
            }
            int i4 = ColorUtils + 53;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenSplash;", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenSplash extends DeepLinkHandlerCommand {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenSplash(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OpenSplash(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 43;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = ColorUtils + 71;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String ColorUtils() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                str = this.IsEnabledMessage;
                int i4 = 51 / 0;
            } else {
                str = this.IsEnabledMessage;
            }
            int i5 = i3 + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof OpenSplash) {
                if (!Intrinsics.areEqual(this.IsEnabledMessage, ((OpenSplash) p0).IsEnabledMessage)) {
                    return false;
                }
                int i2 = ColorUtils + 93;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i3 = IsEnabledMessage;
            int i4 = i3 + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 37;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 8 / 0;
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u001a\u0010\u0017\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenDeepLinkWithMainActivity;", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand;", "", "p0", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "p1", "Landroid/net/Uri;", "p2", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;Landroid/net/Uri;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "()Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Landroid/net/Uri;", "()Landroid/net/Uri;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenDeepLinkWithMainActivity extends DeepLinkHandlerCommand {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final XpFinanceDeepLink ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Uri ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenDeepLinkWithMainActivity(String str, XpFinanceDeepLink xpFinanceDeepLink, Uri uri) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(xpFinanceDeepLink, "");
            Intrinsics.checkNotNullParameter(uri, "");
            this.IsEnabledMessage = str;
            this.ColorUtilsCompanion = xpFinanceDeepLink;
            this.ColorUtils = uri;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            XpFinanceDeepLink xpFinanceDeepLink = this.ColorUtilsCompanion;
            Uri uri = this.ColorUtils;
            StringBuilder sb = new StringBuilder("OpenDeepLinkWithMainActivity(IsEnabledMessage=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(xpFinanceDeepLink);
            sb.append(", ColorUtils=");
            sb.append(uri);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            return i3 == 0 ? (((iHashCode % 95) >> this.ColorUtilsCompanion.hashCode()) >>> 104) >>> this.ColorUtils.hashCode() : (((iHashCode * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ColorUtils.hashCode();
        }

        public final XpFinanceDeepLink ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            XpFinanceDeepLink xpFinanceDeepLink = this.ColorUtilsCompanion;
            int i5 = i2 + 69;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return xpFinanceDeepLink;
            }
            throw null;
        }

        public final Uri IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 55;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                return true;
            }
            if (!(!(p0 instanceof OpenDeepLinkWithMainActivity))) {
                OpenDeepLinkWithMainActivity openDeepLinkWithMainActivity = (OpenDeepLinkWithMainActivity) p0;
                return Intrinsics.areEqual(this.IsEnabledMessage, openDeepLinkWithMainActivity.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, openDeepLinkWithMainActivity.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, openDeepLinkWithMainActivity.ColorUtils);
            }
            int i5 = i2 + 67;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 97 / 0;
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand$OpenDeepLink;", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "p0", "Landroid/net/Uri;", "p1", "<init>", "(Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;Landroid/net/Uri;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "ColorUtilsCompanion", "()Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "IsEnabledMessageCompanion", "Landroid/net/Uri;", "IsEnabledMessage", "()Landroid/net/Uri;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenDeepLink extends DeepLinkHandlerCommand {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final XpFinanceDeepLink IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Uri FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenDeepLink(XpFinanceDeepLink xpFinanceDeepLink, Uri uri) {
            super(null);
            Intrinsics.checkNotNullParameter(xpFinanceDeepLink, "");
            Intrinsics.checkNotNullParameter(uri, "");
            this.IsEnabledMessageCompanion = xpFinanceDeepLink;
            this.FlutterError = uri;
        }

        public final String toString() {
            int i = 2 % 2;
            XpFinanceDeepLink xpFinanceDeepLink = this.IsEnabledMessageCompanion;
            Uri uri = this.FlutterError;
            StringBuilder sb = new StringBuilder("OpenDeepLink(IsEnabledMessageCompanion=");
            sb.append(xpFinanceDeepLink);
            sb.append(", FlutterError=");
            sb.append(uri);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            ColorUtils = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (this.IsEnabledMessageCompanion.hashCode() << 21) / this.FlutterError.hashCode() : (this.IsEnabledMessageCompanion.hashCode() * 31) + this.FlutterError.hashCode();
            int i3 = ColorUtils + 53;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final XpFinanceDeepLink ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.IsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Uri IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Uri uri = this.FlutterError;
            int i5 = i3 + 85;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return uri;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof OpenDeepLink)) {
                int i2 = ColorUtils + 99;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            OpenDeepLink openDeepLink = (OpenDeepLink) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, openDeepLink.IsEnabledMessageCompanion)) {
                return Intrinsics.areEqual(this.FlutterError, openDeepLink.FlutterError);
            }
            int i4 = ColorUtils;
            int i5 = i4 + 93;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 13;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ DeepLinkHandlerCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
