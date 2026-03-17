package br.com.xpinc.termspolicy.ui.di;

import br.com.xpinc.termspolicy.core.TermsPolicyCore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.module.Module;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/di/TermsPolicyKoin;", "", "<init>", "()V", "Lorg/koin/core/KoinApplication;", "IsEnabledMessageCompanion", "()Lorg/koin/core/KoinApplication;", "Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;", "ColorUtils", "()Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;", "", "ColorUtilsCompanion", "Lorg/koin/core/KoinApplication;", "FlutterError", "Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyKoin {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static TermsPolicyCore ColorUtilsCompanion = null;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static KoinApplication FlutterError = null;
    private static int FlutterError = 0;
    public static final TermsPolicyKoin INSTANCE = new TermsPolicyKoin();
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    private TermsPolicyKoin() {
    }

    private static final Unit ColorUtils(List list, KoinApplication koinApplication) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(koinApplication, "");
            koinApplication.ColorUtilsCompanion(list);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(koinApplication, "");
        koinApplication.ColorUtilsCompanion(list);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static KoinApplication IsEnabledMessageCompanion() {
        int i = 2 % 2;
        KoinApplication koinApplication = FlutterError;
        if (koinApplication == null) {
            throw new IllegalStateException("LgpdDI Koin instance is null".toString());
        }
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return koinApplication;
    }

    public static TermsPolicyCore ColorUtils() {
        int i = 2 % 2;
        TermsPolicyCore termsPolicyCore = ColorUtilsCompanion;
        if (termsPolicyCore == null) {
            throw new IllegalStateException("TermsPolicyCore instance is null".toString());
        }
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return termsPolicyCore;
    }

    public static void ColorUtilsCompanion() {
        KoinApplication koinApplication = FlutterError;
        if (koinApplication != null) {
            Koin koin = koinApplication.ColorUtilsCompanion;
            synchronized (koin) {
                Iterator<T> it = koin.ColorUtilsCompanion.iterator();
                while (it.hasNext()) {
                    ((Module) it.next()).IsEnabledMessage = false;
                }
                koin.ColorUtilsCompanion.clear();
                ScopeRegistry scopeRegistry = koin.IsEnabledMessage;
                Collection<Scope> collectionValues = scopeRegistry.FlutterError.values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "");
                Iterator<T> it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    ((Scope) it2.next()).IsEnabledMessageCompanion();
                }
                scopeRegistry.FlutterError.clear();
                scopeRegistry.IsEnabledMessage.clear();
                scopeRegistry.ColorUtilsCompanion = null;
                scopeRegistry.IsEnabledMessageCompanion = null;
                koin.IsEnabledMessageCompanion.IsEnabledMessage.clear();
                Unit unit = Unit.INSTANCE;
            }
        }
        FlutterError = null;
        ColorUtilsCompanion = null;
    }

    static {
        int i = ToggleMessage + 15;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(List list, KoinApplication koinApplication) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(list, koinApplication);
        int i4 = FlutterError + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}
