package br.com.xpinc.pix.pix_receipts.di;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolverKey;
import br.com.xpinc.pix.pix_receipts.expanded.deeplink.PixReceiptExpandedDeeplink;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H!¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\b\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/di/PixReceiptModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;", "ColorUtils", "()Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;", "Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptActivity;", "FlutterError", "()Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptActivity;", "Lbr/com/xpinc/pix/pix_receipts/expanded/deeplink/PixReceiptExpandedDeeplink;", "p0", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "(Lbr/com/xpinc/pix/pix_receipts/expanded/deeplink/PixReceiptExpandedDeeplink;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixReceiptModuleBuilder {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @ContributesAndroidInjector
    @ActivityScope
    public abstract PixReceiptExpandedActivity ColorUtils();

    @Binds
    @IntoSet
    public abstract XpFinanceDeepLink FlutterError(PixReceiptExpandedDeeplink p0);

    @ContributesAndroidInjector
    @ActivityScope
    public abstract PixPendingReceiptActivity FlutterError();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/di/PixReceiptModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PixReceiptExpandedActivity.Companion companion = PixReceiptExpandedActivity.INSTANCE;
            int i4 = ColorUtils + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return companion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessageCompanion();
            throw null;
        }
        IntentResolver<?> intentResolverIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i3 = ColorUtils + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return intentResolverIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 43;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
