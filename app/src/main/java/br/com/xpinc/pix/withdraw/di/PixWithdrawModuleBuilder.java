package br.com.xpinc.pix.withdraw.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolverKey;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H!¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/withdraw/di/PixWithdrawModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;", "ColorUtils", "()Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchActivity;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixWithdrawModuleBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @ContributesAndroidInjector
    @ActivityScope
    public abstract PixWithdrawPlacesActivity ColorUtils();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract PixWithdrawSearchActivity IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/withdraw/di/PixWithdrawModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> ColorUtils() {
            PixWithdrawPlacesActivity.Companion companion_;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                companion_ = PixWithdrawPlacesActivity.INSTANCE;
                int i3 = 61 / 0;
            } else {
                companion_ = PixWithdrawPlacesActivity.INSTANCE;
            }
            int i4 = FlutterError + 61;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return companion_;
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            PixWithdrawSearchActivity.Companion companion_ = PixWithdrawSearchActivity.INSTANCE;
            if (i3 != 0) {
                return companion_;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage();
        }
        companion.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> IsEnabledMessage() {
        IntentResolver<?> intentResolverColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            intentResolverColorUtils = INSTANCE.ColorUtils();
            int i3 = 17 / 0;
        } else {
            intentResolverColorUtils = INSTANCE.ColorUtils();
        }
        int i4 = ColorUtils + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtils;
    }

    static {
        int i = FlutterError + 75;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
