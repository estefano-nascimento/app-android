package br.com.xpinc.mobile.commons.deeplink.di;

import android.content.Intent;
import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCase;
import br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCaseImpl;
import br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity;
import br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkViewModel;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/di/BaseDeeplinkModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCaseImpl;", "Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCase;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCaseImpl;)Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCase;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BaseDeeplinkModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(BaseDeeplinkViewModel p0);

    @Binds
    @ActivityScope
    public abstract BaseDeeplinkUseCase IsEnabledMessage(BaseDeeplinkUseCaseImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006*\u00020\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/di/BaseDeeplinkModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkActivity;", "p0", "Landroid/net/Uri;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkActivity;)Landroid/net/Uri;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @BaseDeeplinkQualifier
        public final Uri FlutterError(BaseDeeplinkActivity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                int i4 = IsEnabledMessage + 51;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
            }
            Uri uri = Uri.EMPTY;
            int i6 = ColorUtils + 21;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return uri;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @BaseDeeplinkQualifier
    public static final Uri FlutterError(BaseDeeplinkActivity baseDeeplinkActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.FlutterError(baseDeeplinkActivity);
        }
        companion.FlutterError(baseDeeplinkActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 23;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
