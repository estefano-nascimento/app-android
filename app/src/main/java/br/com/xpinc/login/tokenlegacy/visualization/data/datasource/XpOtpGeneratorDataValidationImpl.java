package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import android.content.SharedPreferences;
import br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel;
import br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogger;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.ExpiredPersistedData;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.PersistedOtpData;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.ValidPersistedData;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpGeneratorDataValidationImpl;", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpGeneratorDataValidation;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "", "p1", "", "p2", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;J)V", "FlutterError", "Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpOtpGeneratorDataValidationImpl implements XpOtpGeneratorDataValidation {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessage;

    public XpOtpGeneratorDataValidationImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.IsEnabledMessage = sharedPreferences;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpGeneratorDataValidationImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpGeneratorDataValidation
    public final void IsEnabledMessage(String p0, String p1, long p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SharedPreferences.Editor editorEdit = this.IsEnabledMessage.edit();
        String str = String.format("generated_time_%s", Arrays.copyOf(new Object[]{p0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        editorEdit.putLong(str, p2);
        editorEdit.putString(p0, p1);
        editorEdit.apply();
        int i4 = ColorUtils + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final PersistedOtpData IsEnabledMessage(XpOtpGeneratorDataValidationImpl xpOtpGeneratorDataValidationImpl, String str, Date date) {
        long jCurrentTimeMillis;
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpOtpGeneratorDataValidationImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        String string = xpOtpGeneratorDataValidationImpl.IsEnabledMessage.getString(str, "");
        if (string == null) {
            string = "";
        }
        String str2 = String.format("generated_time_%s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        long j = xpOtpGeneratorDataValidationImpl.IsEnabledMessage.getLong(str2, 0L);
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(j);
        XpTokenLogger xpTokenLogger = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug = XpTokenLogLevel.Debug.INSTANCE;
        Date time = calendar.getTime();
        StringBuilder sb = new StringBuilder("cached date ");
        sb.append(time);
        XpTokenLogger.IsEnabledMessage(debug, sb.toString());
        if (date != null) {
            jCurrentTimeMillis = date.getTime();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            int i4 = ColorUtils + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar2.setTimeInMillis(jCurrentTimeMillis);
        XpTokenLogger xpTokenLogger2 = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug2 = XpTokenLogLevel.Debug.INSTANCE;
        Date time2 = calendar2.getTime();
        StringBuilder sb2 = new StringBuilder("current date ");
        sb2.append(time2);
        XpTokenLogger.IsEnabledMessage(debug2, sb2.toString());
        long seconds = TimeUnit.MILLISECONDS.toSeconds(calendar2.getTimeInMillis() - calendar.getTimeInMillis());
        XpTokenLogger xpTokenLogger3 = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug3 = XpTokenLogLevel.Debug.INSTANCE;
        StringBuilder sb3 = new StringBuilder("cached diff ");
        sb3.append(seconds);
        XpTokenLogger.IsEnabledMessage(debug3, sb3.toString());
        if (seconds >= 30 || seconds < 0 || string.length() == 0) {
            XpTokenLogger xpTokenLogger4 = XpTokenLogger.IsEnabledMessageCompanion;
            XpTokenLogger.IsEnabledMessage(XpTokenLogLevel.Debug.INSTANCE, "cache expired");
            return ExpiredPersistedData.INSTANCE;
        }
        ValidPersistedData validPersistedData = new ValidPersistedData(string, 30 - seconds);
        XpTokenLogger xpTokenLogger5 = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug4 = XpTokenLogLevel.Debug.INSTANCE;
        StringBuilder sb4 = new StringBuilder("New otp = ");
        sb4.append(validPersistedData);
        XpTokenLogger.IsEnabledMessage(debug4, sb4.toString());
        return validPersistedData;
    }

    static {
        int i = ColorUtilsCompanion + 63;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 9 / 0;
        }
    }

    public static /* synthetic */ PersistedOtpData FlutterError(XpOtpGeneratorDataValidationImpl xpOtpGeneratorDataValidationImpl, String str, Date date) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(xpOtpGeneratorDataValidationImpl, str, date);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PersistedOtpData persistedOtpDataIsEnabledMessage = IsEnabledMessage(xpOtpGeneratorDataValidationImpl, str, date);
        int i3 = ColorUtils + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return persistedOtpDataIsEnabledMessage;
    }
}
