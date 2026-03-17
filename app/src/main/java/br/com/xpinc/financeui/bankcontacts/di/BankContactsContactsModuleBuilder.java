package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsDeeplink;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.pattern.TedNavigationMediatorImpl;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.navigation.finance.ted.TedNavigationMediator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolverKey;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0007\u001a\u00020\rH!¢\u0006\u0004\b\u0007\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH!¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/di/BankContactsContactsModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/pattern/TedNavigationMediatorImpl;", "p0", "Lbr/com/xpinc/mobile/commons/navigation/finance/ted/TedNavigationMediator;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/pattern/TedNavigationMediatorImpl;)Lbr/com/xpinc/mobile/commons/navigation/finance/ted/TedNavigationMediator;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsDeeplink;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "ColorUtils", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsDeeplink;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailActivity;", "IsEnabledMessage", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BankContactsContactsModuleBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @IntoSet
    public abstract XpFinanceDeepLink ColorUtils(BankContactsDeeplink p0);

    @ContributesAndroidInjector
    @ActivityScope
    public abstract BankContactsActivity ColorUtilsCompanion();

    @Binds
    public abstract TedNavigationMediator ColorUtilsCompanion(TedNavigationMediatorImpl p0);

    @ContributesAndroidInjector
    @ActivityScope
    public abstract BankContactDetailActivity IsEnabledMessage();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/di/BankContactsContactsModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            BankContactsActivity.Companion companion = BankContactsActivity.INSTANCE;
            if (i3 == 0) {
                return companion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            BankContactDetailActivity.Companion companion = BankContactDetailActivity.IsEnabledMessage;
            int i4 = IsEnabledMessage + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return companion;
            }
            Object obj = null;
            obj.hashCode();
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
    public static final IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverColorUtils = INSTANCE.ColorUtils();
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverColorUtils;
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessageCompanion;
    }

    static {
        int i = FlutterError + 109;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
