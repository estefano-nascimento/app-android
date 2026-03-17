package br.com.xpinc.preferencecenter.information.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationRepository;
import br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationRepositoryImpl;
import br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationService;
import br.com.xpinc.preferencecenter.information.domain.PreferenceCenterInformationInteractor;
import br.com.xpinc.preferencecenter.information.domain.PreferenceCenterInformationInteractorImpl;
import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity;
import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/di/PreferenceCenterInformationModule;", "", "<init>", "()V", "Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractorImpl;", "Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractor;", "(Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractorImpl;)Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractor;", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepository;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepositoryImpl;)Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PreferenceCenterInformationModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract PreferenceCenterInformationRepository FlutterError(PreferenceCenterInformationRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(PreferenceCenterInformationViewModel p0);

    @Binds
    public abstract PreferenceCenterInformationInteractor IsEnabledMessage(PreferenceCenterInformationInteractorImpl p0);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/di/PreferenceCenterInformationModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationService;", "Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationActivity;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PreferenceCenterInformationService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PreferenceCenterInformationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PreferenceCenterInformationService preferenceCenterInformationService = (PreferenceCenterInformationService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return preferenceCenterInformationService;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String IsEnabledMessageCompanion(br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity r4) {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule.Companion.ColorUtilsCompanion
                int r1 = r1 + 69
                int r2 = r1 % 128
                br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
                android.content.Intent r4 = r4.getIntent()
                if (r4 == 0) goto L36
                int r1 = br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule.Companion.ColorUtilsCompanion
                int r1 = r1 + 1
                int r2 = r1 % 128
                br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                android.net.Uri r4 = r4.getData()
                if (r1 != 0) goto L2d
                r1 = 91
                int r1 = r1 / 0
                if (r4 == 0) goto L36
                goto L2f
            L2d:
                if (r4 == 0) goto L36
            L2f:
                java.lang.String r1 = "id"
                java.lang.String r4 = r4.getQueryParameter(r1)
                goto L37
            L36:
                r4 = 0
            L37:
                int r1 = br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule.Companion.IsEnabledMessage
                int r1 = r1 + 65
                int r2 = r1 % 128
                br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule.Companion.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule.Companion.IsEnabledMessageCompanion(br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity):java.lang.String");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PreferenceCenterInformationService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtilsCompanion(retrofit);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PreferenceCenterInformationService preferenceCenterInformationServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i3 = FlutterError + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return preferenceCenterInformationServiceColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtils(PreferenceCenterInformationActivity preferenceCenterInformationActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(preferenceCenterInformationActivity);
        int i4 = ColorUtilsCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
