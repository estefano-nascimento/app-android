package br.com.xpinc.preferencecenter.channels.di;

import android.content.Intent;
import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepository;
import br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepositoryImpl;
import br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsService;
import br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor;
import br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractorImpl;
import br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapper;
import br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsMapperImpl;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/di/PreferenceCenterChannelsModule;", "", "<init>", "()V", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepositoryImpl;", "p0", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepository;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepositoryImpl;)Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepository;", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractorImpl;", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractorImpl;)Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractor;", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapperImpl;", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapper;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapperImpl;)Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapper;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PreferenceCenterChannelsModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract PreferenceCenterChannelsRepository FlutterError(PreferenceCenterChannelsRepositoryImpl p0);

    @Binds
    public abstract PreferenceCenterChannelsInteractor IsEnabledMessage(PreferenceCenterChannelsInteractorImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(PreferenceCenterChannelsViewModel p0);

    @Binds
    public abstract PreferenceCenterChannelsMapper IsEnabledMessageCompanion(PreferenceCenterChannelsMapperImpl p0);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/di/PreferenceCenterChannelsModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsService;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsActivity;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PreferenceCenterChannelsService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PreferenceCenterChannelsService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PreferenceCenterChannelsService preferenceCenterChannelsService = (PreferenceCenterChannelsService) objIsEnabledMessage;
            int i4 = FlutterError + 1;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return preferenceCenterChannelsService;
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(PreferenceCenterChannelsActivity p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            ColorUtils = i2 % 128;
            String queryParameter = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.getIntent();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                int i3 = FlutterError + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Uri data = intent.getData();
                if (data != null) {
                    int i5 = ColorUtils + 3;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    queryParameter = data.getQueryParameter("id");
                    int i7 = FlutterError + 21;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i8 = 4 % 3;
                    }
                }
            }
            return queryParameter;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PreferenceCenterChannelsService IsEnabledMessageCompanion(Retrofit retrofit) {
        PreferenceCenterChannelsService preferenceCenterChannelsServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            preferenceCenterChannelsServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
            int i3 = 81 / 0;
        } else {
            preferenceCenterChannelsServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        }
        int i4 = ColorUtils + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterChannelsServiceIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtilsCompanion(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity) {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(preferenceCenterChannelsActivity);
            int i3 = 94 / 0;
        } else {
            strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(preferenceCenterChannelsActivity);
        }
        int i4 = ColorUtils + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    static {
        int i = FlutterError + 61;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
