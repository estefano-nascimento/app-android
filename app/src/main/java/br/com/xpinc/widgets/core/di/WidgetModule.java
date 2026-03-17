package br.com.xpinc.widgets.core.di;

import br.com.xpinc.widgets.core.data.WidgetRepository;
import br.com.xpinc.widgets.core.data.WidgetRepositoryImp;
import br.com.xpinc.widgets.core.data.WidgetService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/widgets/core/di/WidgetModule;", "", "<init>", "()V", "Lbr/com/xpinc/widgets/core/data/WidgetRepositoryImp;", "p0", "Lbr/com/xpinc/widgets/core/data/WidgetRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/widgets/core/data/WidgetRepositoryImp;)Lbr/com/xpinc/widgets/core/data/WidgetRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WidgetModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract WidgetRepository IsEnabledMessage(WidgetRepositoryImp p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/widgets/core/di/WidgetModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/widgets/core/data/WidgetService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/widgets/core/data/WidgetService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final WidgetService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(WidgetService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            WidgetService widgetService = (WidgetService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return widgetService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final WidgetService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtilsCompanion(retrofit);
            obj.hashCode();
            throw null;
        }
        WidgetService widgetServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i3 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return widgetServiceColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 93;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
