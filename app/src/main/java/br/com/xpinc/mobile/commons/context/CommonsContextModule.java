package br.com.xpinc.mobile.commons.context;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.google.firebase.dynamiclinks.DynamicLink;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import java.util.Locale;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/context/CommonsContextModule;", "", "<init>", "()V", "Landroid/app/Application;", "p0", "Landroid/content/Context;", "ColorUtils", "(Landroid/app/Application;)Landroid/content/Context;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsContextModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract Context ColorUtils(Application p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/context/CommonsContextModule$Companion;", "", "<init>", "()V", "Landroid/app/Application;", "p0", "Landroid/content/res/Resources;", "ColorUtilsCompanion", "(Landroid/app/Application;)Landroid/content/res/Resources;", "Ljava/util/Locale;", "IsEnabledMessage", "()Ljava/util/Locale;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final Resources ColorUtilsCompanion(Application p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Resources resources = p0.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "");
            int i4 = IsEnabledMessageCompanion + 23;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 30 / 0;
            }
            return resources;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final Locale IsEnabledMessage() {
            int i = 2 % 2;
            Locale locale = new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR");
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return locale;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final Locale ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        Locale localeIsEnabledMessage = INSTANCE.IsEnabledMessage();
        int i3 = ColorUtils + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return localeIsEnabledMessage;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final Resources ColorUtilsCompanion(Application application) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(application);
        }
        companion.ColorUtilsCompanion(application);
        throw null;
    }

    static {
        int i = IsEnabledMessage + 59;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
