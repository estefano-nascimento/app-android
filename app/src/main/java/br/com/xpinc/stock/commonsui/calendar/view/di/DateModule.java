package br.com.xpinc.stock.commonsui.calendar.view.di;

import dagger.Module;
import dagger.Provides;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/di/DateModule;", "", "<init>", "()V", "Ljava/util/Locale;", "p0", "Ljava/text/SimpleDateFormat;", "ColorUtilsCompanion", "(Ljava/util/Locale;)Ljava/text/SimpleDateFormat;", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion", "ToggleMessage", "ColorUtils", "WakelockPlusApi", "Messages_gKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class DateModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Provides
    public final SimpleDateFormat ColorUtilsCompanion(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd 'de' MMM yyyy", p0);
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    @Provides
    public final SimpleDateFormat FlutterError(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd 'de' MMM yyyy HH:mm:ss", p0);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return simpleDateFormat;
    }

    @Provides
    public final SimpleDateFormat IsEnabledMessage(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd 'de' MMM yyyy", p0);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    @Provides
    public final SimpleDateFormat IsEnabledMessageCompanion(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM yyyy", p0);
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    @Provides
    public final SimpleDateFormat ToggleMessage(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy", p0);
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return simpleDateFormat;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    public final SimpleDateFormat ColorUtils(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", p0);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleDateFormat;
    }

    @Provides
    public final SimpleDateFormat WakelockPlusApi(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", p0);
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleDateFormat;
    }

    @Provides
    public final SimpleDateFormat Messages_gKt(Locale p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", p0);
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleDateFormat;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/di/DateModule$Companion;", "", "<init>", "()V", "Ljava/util/Date;", "ColorUtils", "()Ljava/util/Date;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final Date ColorUtils() {
            int i = 2 % 2;
            Date date = new Date();
            int i2 = FlutterError + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return date;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final Date FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Date dateColorUtils = INSTANCE.ColorUtils();
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dateColorUtils;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 67;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
