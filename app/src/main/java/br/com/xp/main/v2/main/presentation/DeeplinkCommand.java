package br.com.xp.main.v2.main.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/DeeplinkCommand;", "", "<init>", "()V", "ResolveDeeplink", "Lbr/com/xp/main/v2/main/presentation/DeeplinkCommand$ResolveDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DeeplinkCommand {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/DeeplinkCommand$ResolveDeeplink;", "Lbr/com/xp/main/v2/main/presentation/DeeplinkCommand;", "deeplinkUri", "", "<init>", "(Ljava/lang/String;)V", "getDeeplinkUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "main_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ResolveDeeplink extends DeeplinkCommand {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResolveDeeplink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("ResolveDeeplink(deeplinkUri=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 15;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = IsEnabledMessage + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.FlutterError;
            if (i3 == 0) {
                int i4 = 22 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 125;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 != 0;
            }
            if (other instanceof ResolveDeeplink) {
                if (!(!Intrinsics.areEqual(this.FlutterError, ((ResolveDeeplink) other).FlutterError))) {
                    return true;
                }
                int i3 = IsEnabledMessage + 91;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                int i6 = i4 + 9;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = IsEnabledMessage + 43;
            int i9 = i8 % 128;
            ColorUtils = i9;
            int i10 = i8 % 2;
            int i11 = i9 + 109;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ResolveDeeplink IsEnabledMessageCompanion(String str) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            ResolveDeeplink resolveDeeplink = new ResolveDeeplink(str);
            int i2 = ColorUtils + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return resolveDeeplink;
        }

        public static /* synthetic */ ResolveDeeplink copy$default(ResolveDeeplink resolveDeeplink, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 65;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    String str2 = resolveDeeplink.FlutterError;
                    throw null;
                }
                str = resolveDeeplink.FlutterError;
            }
            ResolveDeeplink resolveDeeplinkIsEnabledMessageCompanion = IsEnabledMessageCompanion(str);
            int i4 = ColorUtils + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return resolveDeeplinkIsEnabledMessageCompanion;
        }
    }

    private DeeplinkCommand() {
    }

    public /* synthetic */ DeeplinkCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
