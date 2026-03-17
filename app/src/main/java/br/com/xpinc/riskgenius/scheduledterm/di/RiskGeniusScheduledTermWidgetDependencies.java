package br.com.xpinc.riskgenius.scheduledterm.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetViewModel;
import br.com.xpinc.riskgenius.simulate.domain.model.TextContent;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/di/RiskGeniusScheduledTermWidgetDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/scheduledterm/presentation/PortfolioRiskScheduledTermWidgetViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RiskGeniusScheduledTermWidgetDependencies {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(PortfolioRiskScheduledTermWidgetViewModel p0);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/di/RiskGeniusScheduledTermWidgetDependencies$Companion;", "", "<init>", "()V", "Lcom/squareup/moshi/Moshi;", "p0", "Lcom/squareup/moshi/JsonAdapter;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "ColorUtilsCompanion", "(Lcom/squareup/moshi/Moshi;)Lcom/squareup/moshi/JsonAdapter;", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "RiskGeniusScheduledTermAdapter")
        public final JsonAdapter<TextContent> ColorUtilsCompanion(Moshi p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            JsonAdapter<TextContent> jsonAdapterAdapter = p0.adapter(TextContent.class);
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
            int i4 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return jsonAdapterAdapter;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
        
            if ((r3 % 2) == 0) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x004b, code lost:
        
            r2 = r2 + 103;
            br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.ColorUtilsCompanion = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x006a, code lost:
        
            return (br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache) ((org.koin.core.scope.Scope) r6.ColorUtils(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(org.koin.core.scope.Scope.class), r1, null)).ColorUtils(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache.class), null, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x006b, code lost:
        
            r4.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
        
            throw new java.lang.IllegalStateException("No root scoped initialized".toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0027, code lost:
        
            if (r6 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
        
            if (r6 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
        
            r2 = br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.IsEnabledMessage;
            r3 = r2 + 17;
            br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.ColorUtilsCompanion = r3 % 128;
            r4 = null;
         */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache ColorUtils(br.com.xpinc.riskgenius.config.XpRiskGeniusSdk r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.ColorUtilsCompanion
                int r1 = r1 + 105
                int r2 = r1 % 128
                br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 == 0) goto L2a
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                org.koin.core.KoinComponent r6 = (org.koin.core.KoinComponent) r6
                org.koin.core.qualifier.StringQualifier r1 = br.com.xpinc.riskgenius.library.di.QualifiersKt.WakelockPlusApi()
                org.koin.core.qualifier.Qualifier r1 = (org.koin.core.qualifier.Qualifier) r1
                org.koin.core.Koin r6 = r6.FlutterError()
                org.koin.core.registry.ScopeRegistry r6 = r6.IsEnabledMessage
                org.koin.core.scope.Scope r6 = r6.IsEnabledMessageCompanion
                r2 = 82
                int r2 = r2 / 0
                if (r6 == 0) goto L6f
                goto L3f
            L2a:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                org.koin.core.KoinComponent r6 = (org.koin.core.KoinComponent) r6
                org.koin.core.qualifier.StringQualifier r1 = br.com.xpinc.riskgenius.library.di.QualifiersKt.WakelockPlusApi()
                org.koin.core.qualifier.Qualifier r1 = (org.koin.core.qualifier.Qualifier) r1
                org.koin.core.Koin r6 = r6.FlutterError()
                org.koin.core.registry.ScopeRegistry r6 = r6.IsEnabledMessage
                org.koin.core.scope.Scope r6 = r6.IsEnabledMessageCompanion
                if (r6 == 0) goto L6f
            L3f:
                int r2 = br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.IsEnabledMessage
                int r3 = r2 + 17
                int r4 = r3 % 128
                br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.ColorUtilsCompanion = r4
                int r3 = r3 % r0
                r4 = 0
                if (r3 == 0) goto L6b
                int r2 = r2 + 103
                int r3 = r2 % 128
                br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.ColorUtilsCompanion = r3
                int r2 = r2 % r0
                java.lang.Class<org.koin.core.scope.Scope> r0 = org.koin.core.scope.Scope.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                java.lang.Object r6 = r6.ColorUtils(r0, r1, r4)
                org.koin.core.scope.Scope r6 = (org.koin.core.scope.Scope) r6
                java.lang.Class<br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache> r0 = br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                java.lang.Object r6 = r6.ColorUtils(r0, r4, r4)
                br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache r6 = (br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache) r6
                return r6
            L6b:
                r4.hashCode()
                throw r4
            L6f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "No root scoped initialized"
                java.lang.String r0 = r0.toString()
                r6.<init>(r0)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies.Companion.ColorUtils(br.com.xpinc.riskgenius.config.XpRiskGeniusSdk):br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache");
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "RiskGeniusScheduledTermRiskCache")
        public final SimulateRiskCache ColorUtilsCompanion(XpRiskGeniusSdk p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StringQualifier stringQualifierWakelockPlusApi = QualifiersKt.WakelockPlusApi();
            Scope scope = p0.FlutterError().IsEnabledMessage.IsEnabledMessageCompanion;
            if (scope == null) {
                throw new IllegalStateException("No root scoped initialized".toString());
            }
            int i4 = IsEnabledMessage;
            int i5 = i4 + 101;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 29;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            SimulateRiskCache simulateRiskCache = (SimulateRiskCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null)).ColorUtils(Reflection.getOrCreateKotlinClass(SimulateRiskCache.class), null, null);
            int i9 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return simulateRiskCache;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "RiskGeniusScheduledTermRiskCache")
    public static final SimulateRiskCache IsEnabledMessageCompanion(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCacheColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(xpRiskGeniusSdk);
        int i4 = IsEnabledMessageCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return simulateRiskCacheColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final AuthorizeRequestCache FlutterError(XpRiskGeniusSdk xpRiskGeniusSdk) {
        AuthorizeRequestCache authorizeRequestCacheColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            authorizeRequestCacheColorUtils = INSTANCE.ColorUtils(xpRiskGeniusSdk);
            int i3 = 17 / 0;
        } else {
            authorizeRequestCacheColorUtils = INSTANCE.ColorUtils(xpRiskGeniusSdk);
        }
        int i4 = FlutterError + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return authorizeRequestCacheColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "RiskGeniusScheduledTermAdapter")
    public static final JsonAdapter<TextContent> ColorUtils(Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtilsCompanion(moshi);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        JsonAdapter<TextContent> jsonAdapterColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(moshi);
        int i3 = FlutterError + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return jsonAdapterColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 3;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
