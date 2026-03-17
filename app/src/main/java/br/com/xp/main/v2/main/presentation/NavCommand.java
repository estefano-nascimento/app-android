package br.com.xp.main.v2.main.presentation;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/NavCommand;", "", "<init>", "()V", "OpenBottomNavCommand", "OpenHandleNavCommand", "OpenSplash", "OpenDataViewCommand", "Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenBottomNavCommand;", "Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenDataViewCommand;", "Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenHandleNavCommand;", "Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenSplash;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NavCommand {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenBottomNavCommand;", "Lbr/com/xp/main/v2/main/presentation/NavCommand;", "androidNavId", "", "arguments", "Landroid/os/Bundle;", "<init>", "(ILandroid/os/Bundle;)V", "getAndroidNavId", "()I", "getArguments", "()Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "main_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenBottomNavCommand extends NavCommand {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final Bundle IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ OpenBottomNavCommand(int i, Bundle bundle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i2 & 2) != 0) {
                int i3 = ColorUtils + 15;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 36 / 0;
                }
                int i5 = 2 % 2;
                bundle = null;
            }
            this(i, bundle);
        }

        public OpenBottomNavCommand(int i, Bundle bundle) {
            super(null);
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = bundle;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.IsEnabledMessageCompanion;
            Bundle bundle = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OpenBottomNavCommand(androidNavId=");
            sb.append(i2);
            sb.append(", arguments=");
            sb.append(bundle);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.IsEnabledMessageCompanion;
            Bundle bundle = this.IsEnabledMessage;
            if (bundle == null) {
                i = 0;
            } else {
                int iHashCode = bundle.hashCode();
                int i6 = ColorUtils + 71;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                i = iHashCode;
            }
            return (i5 * 31) + i;
        }

        public final Bundle IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Bundle bundle = this.IsEnabledMessage;
            int i5 = i3 + 89;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return bundle;
            }
            throw null;
        }

        public final int ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 57;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.IsEnabledMessageCompanion;
            int i6 = i2 + 43;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenBottomNavCommand)) {
                int i2 = ColorUtils + 107;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            OpenBottomNavCommand openBottomNavCommand = (OpenBottomNavCommand) other;
            if (this.IsEnabledMessageCompanion != openBottomNavCommand.IsEnabledMessageCompanion) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, openBottomNavCommand.IsEnabledMessage)) {
                return true;
            }
            int i4 = FlutterError + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        private static OpenBottomNavCommand IsEnabledMessageCompanion(int i, Bundle bundle) {
            int i2 = 2 % 2;
            OpenBottomNavCommand openBottomNavCommand = new OpenBottomNavCommand(i, bundle);
            int i3 = ColorUtils + 57;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 14 / 0;
            }
            return openBottomNavCommand;
        }

        public static /* synthetic */ OpenBottomNavCommand copy$default(OpenBottomNavCommand openBottomNavCommand, int i, Bundle bundle, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = ColorUtils;
            int i5 = i4 + 91;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
                i = openBottomNavCommand.IsEnabledMessageCompanion;
            }
            if ((i2 & 2) != 0) {
                bundle = openBottomNavCommand.IsEnabledMessage;
                int i6 = i4 + 71;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            OpenBottomNavCommand openBottomNavCommandIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, bundle);
            int i8 = ColorUtils + 11;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return openBottomNavCommandIsEnabledMessageCompanion;
        }
    }

    private NavCommand() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenHandleNavCommand;", "Lbr/com/xp/main/v2/main/presentation/NavCommand;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenHandleNavCommand extends NavCommand {
        private static int ColorUtilsCompanion = 0;
        public static final OpenHandleNavCommand INSTANCE = new OpenHandleNavCommand();
        private static int IsEnabledMessageCompanion = 1;

        private OpenHandleNavCommand() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenSplash;", "Lbr/com/xp/main/v2/main/presentation/NavCommand;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OpenSplash extends NavCommand {
        private static int ColorUtilsCompanion = 0;
        public static final OpenSplash INSTANCE = new OpenSplash();
        private static int IsEnabledMessage = 1;

        private OpenSplash() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 87;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenDataViewCommand;", "Lbr/com/xp/main/v2/main/presentation/NavCommand;", "optionId", "", "<init>", "(Ljava/lang/String;)V", "getOptionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "main_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenDataViewCommand extends NavCommand {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final String ColorUtilsCompanion;

        public OpenDataViewCommand(String str) {
            super(null);
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("OpenDataViewCommand(optionId=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 15;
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
            int i2 = ColorUtils + 11;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            if (str != null) {
                return str.hashCode();
            }
            int i5 = i3 + 125;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 81;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return 0;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils + 55;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenDataViewCommand)) {
                int i5 = i3 + 35;
                ColorUtils = i5 % 128;
                return i5 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((OpenDataViewCommand) other).ColorUtilsCompanion)) {
                return true;
            }
            int i6 = ColorUtils + 11;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static OpenDataViewCommand IsEnabledMessageCompanion(String str) {
            int i = 2 % 2;
            OpenDataViewCommand openDataViewCommand = new OpenDataViewCommand(str);
            int i2 = IsEnabledMessage + 81;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return openDataViewCommand;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ OpenDataViewCommand copy$default(OpenDataViewCommand openDataViewCommand, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils;
                int i4 = i3 + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                String str2 = openDataViewCommand.ColorUtilsCompanion;
                int i6 = i3 + 111;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                str = str2;
            }
            OpenDataViewCommand openDataViewCommandIsEnabledMessageCompanion = IsEnabledMessageCompanion(str);
            int i8 = ColorUtils + 35;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return openDataViewCommandIsEnabledMessageCompanion;
        }
    }

    public /* synthetic */ NavCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
