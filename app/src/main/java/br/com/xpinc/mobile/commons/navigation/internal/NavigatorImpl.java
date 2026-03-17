package br.com.xpinc.mobile.commons.navigation.internal;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B8\b\u0007\u0012-\u0010\t\u001a)\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0013\u0012\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0002\b\u00070\u0002j\u0002`\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R;\u0010\u0012\u001a)\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0013\u0012\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0002\b\u00070\u0002j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/internal/NavigatorImpl;", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "", "Ljava/lang/Class;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Ljavax/inject/Provider;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/mobile/commons/navigation/internal/IntentResolverMap;", "p0", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)Landroid/content/Intent;", "Ljava/util/Map;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigatorImpl implements Navigator {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<Class<? extends NavDirection>, Provider<IntentResolver<?>>> ColorUtils;

    @Inject
    public NavigatorImpl(Map<Class<? extends NavDirection>, Provider<IntentResolver<?>>> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.ColorUtils = map;
    }

    @Override // br.com.xpinc.mobile.commons.navigation.internal.Navigator
    public final Intent IsEnabledMessageCompanion(Context p0, NavDirection p1) {
        IntentResolver<?> intentResolver;
        Intent intentColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Class<?> superclass = p1.getClass().getSuperclass();
        boolean z = !Intrinsics.areEqual(superclass, Object.class);
        if (!z) {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            superclass = p1.getClass();
        }
        Provider<IntentResolver<?>> provider = this.ColorUtils.get(superclass);
        if (provider != null) {
            intentResolver = provider.get();
        } else {
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            intentResolver = null;
        }
        IntentResolver<?> intentResolver2 = intentResolver instanceof IntentResolver ? intentResolver : null;
        if (intentResolver2 == null || (intentColorUtilsCompanion = intentResolver2.ColorUtilsCompanion(p0, p1)) == null) {
            StringBuilder sb = new StringBuilder("Cannot resolve intent key ");
            sb.append(p1);
            throw new IllegalStateException(sb.toString());
        }
        int i4 = ColorUtils + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return intentColorUtilsCompanion;
    }
}
