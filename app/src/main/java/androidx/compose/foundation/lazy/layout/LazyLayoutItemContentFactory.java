package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0002\b\f2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\u0015R\u00020\u00000\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "p0", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "p1", "<init>", "(Landroidx/compose/runtime/saveable/SaveableStateHolder;Lkotlin/jvm/functions/Function0;)V", "", "p2", "", "Landroidx/compose/runtime/Composable;", "ColorUtilsCompanion", "(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;", "ColorUtils", "(Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent;", "IsEnabledMessage", "Ljava/util/Map;", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "CachedItemContent"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutItemContentFactory {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SaveableStateHolder IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<Object, CachedItemContent> ColorUtils = new LinkedHashMap();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<LazyLayoutItemProvider> ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public LazyLayoutItemContentFactory(SaveableStateHolder saveableStateHolder, Function0<? extends LazyLayoutItemProvider> function0) {
        this.IsEnabledMessage = saveableStateHolder;
        this.ColorUtilsCompanion = function0;
    }

    public final Object ColorUtils(Object p0) {
        if (p0 == null) {
            return null;
        }
        CachedItemContent cachedItemContent = this.ColorUtils.get(p0);
        if (cachedItemContent != null) {
            return cachedItemContent.getColorUtilsCompanion();
        }
        LazyLayoutItemProvider lazyLayoutItemProviderInvoke = this.ColorUtilsCompanion.invoke();
        int iIsEnabledMessageCompanion = lazyLayoutItemProviderInvoke.IsEnabledMessageCompanion(p0);
        if (iIsEnabledMessageCompanion != -1) {
            return lazyLayoutItemProviderInvoke.IsEnabledMessageCompanion(iIsEnabledMessageCompanion);
        }
        return null;
    }

    public final Function2<Composer, Integer, Unit> ColorUtilsCompanion(int p0, Object p1, Object p2) {
        final CachedItemContent cachedItemContent = this.ColorUtils.get(p1);
        if (cachedItemContent != null && cachedItemContent.FlutterError == p0 && Intrinsics.areEqual(cachedItemContent.getColorUtilsCompanion(), p2)) {
            Function2 function2 = cachedItemContent.ColorUtils;
            if (function2 != null) {
                return function2;
            }
            final LazyLayoutItemContentFactory lazyLayoutItemContentFactory = LazyLayoutItemContentFactory.this;
            ComposableLambda composableLambdaFlutterError = ComposableLambdaKt.FlutterError(1403994769, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessageCompanion(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Composer composer, int i) {
                    if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
                        composer.ICustomTabsCallbackStub();
                        return;
                    }
                    LazyLayoutItemProvider lazyLayoutItemProviderInvoke = this.FlutterError.IsEnabledMessageCompanion().invoke();
                    int iIsEnabledMessageCompanion = cachedItemContent.FlutterError;
                    if ((iIsEnabledMessageCompanion >= lazyLayoutItemProviderInvoke.IsEnabledMessage() || !Intrinsics.areEqual(lazyLayoutItemProviderInvoke.ColorUtilsCompanion(iIsEnabledMessageCompanion), cachedItemContent.getIsEnabledMessageCompanion())) && (iIsEnabledMessageCompanion = lazyLayoutItemProviderInvoke.IsEnabledMessageCompanion(cachedItemContent.getIsEnabledMessageCompanion())) != -1) {
                        cachedItemContent.FlutterError = iIsEnabledMessageCompanion;
                    }
                    boolean z = iIsEnabledMessageCompanion != -1;
                    LazyLayoutItemContentFactory lazyLayoutItemContentFactory2 = this.FlutterError;
                    LazyLayoutItemContentFactory.CachedItemContent cachedItemContent2 = cachedItemContent;
                    composer.ColorUtils(Boolean.valueOf(z));
                    boolean zFlutterError = composer.FlutterError(z);
                    if (z) {
                        LazyLayoutItemContentFactoryKt.ColorUtils(lazyLayoutItemProviderInvoke, StableValue.ColorUtilsCompanion(lazyLayoutItemContentFactory2.IsEnabledMessage), iIsEnabledMessageCompanion, StableValue.ColorUtilsCompanion(cachedItemContent2.getIsEnabledMessageCompanion()), composer, 0);
                    } else {
                        composer.ColorUtils(zFlutterError);
                    }
                    composer.ArtificialStackFrames();
                    Object isEnabledMessageCompanion = cachedItemContent.getIsEnabledMessageCompanion();
                    final LazyLayoutItemContentFactory.CachedItemContent cachedItemContent3 = cachedItemContent;
                    EffectsKt.IsEnabledMessageCompanion(isEnabledMessageCompanion, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final LazyLayoutItemContentFactory.CachedItemContent cachedItemContent4 = cachedItemContent3;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$2$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public final void dispose() {
                                    cachedItemContent4.ColorUtils = null;
                                }
                            };
                        }

                        {
                            super(1);
                        }
                    }, composer);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
            cachedItemContent.ColorUtils = composableLambdaFlutterError;
            return composableLambdaFlutterError;
        }
        final CachedItemContent cachedItemContent2 = new CachedItemContent(p0, p1, p2);
        this.ColorUtils.put(p1, cachedItemContent2);
        Function2 function22 = cachedItemContent2.ColorUtils;
        if (function22 != null) {
            return function22;
        }
        final LazyLayoutItemContentFactory lazyLayoutItemContentFactory2 = LazyLayoutItemContentFactory.this;
        ComposableLambda composableLambdaFlutterError2 = ComposableLambdaKt.FlutterError(1403994769, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                IsEnabledMessageCompanion(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Composer composer, int i) {
                if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
                    composer.ICustomTabsCallbackStub();
                    return;
                }
                LazyLayoutItemProvider lazyLayoutItemProviderInvoke = this.FlutterError.IsEnabledMessageCompanion().invoke();
                int iIsEnabledMessageCompanion = cachedItemContent2.FlutterError;
                if ((iIsEnabledMessageCompanion >= lazyLayoutItemProviderInvoke.IsEnabledMessage() || !Intrinsics.areEqual(lazyLayoutItemProviderInvoke.ColorUtilsCompanion(iIsEnabledMessageCompanion), cachedItemContent2.getIsEnabledMessageCompanion())) && (iIsEnabledMessageCompanion = lazyLayoutItemProviderInvoke.IsEnabledMessageCompanion(cachedItemContent2.getIsEnabledMessageCompanion())) != -1) {
                    cachedItemContent2.FlutterError = iIsEnabledMessageCompanion;
                }
                boolean z = iIsEnabledMessageCompanion != -1;
                LazyLayoutItemContentFactory lazyLayoutItemContentFactory22 = this.FlutterError;
                LazyLayoutItemContentFactory.CachedItemContent cachedItemContent22 = cachedItemContent2;
                composer.ColorUtils(Boolean.valueOf(z));
                boolean zFlutterError = composer.FlutterError(z);
                if (z) {
                    LazyLayoutItemContentFactoryKt.ColorUtils(lazyLayoutItemProviderInvoke, StableValue.ColorUtilsCompanion(lazyLayoutItemContentFactory22.IsEnabledMessage), iIsEnabledMessageCompanion, StableValue.ColorUtilsCompanion(cachedItemContent22.getIsEnabledMessageCompanion()), composer, 0);
                } else {
                    composer.ColorUtils(zFlutterError);
                }
                composer.ArtificialStackFrames();
                Object isEnabledMessageCompanion = cachedItemContent2.getIsEnabledMessageCompanion();
                final LazyLayoutItemContentFactory.CachedItemContent cachedItemContent3 = cachedItemContent2;
                EffectsKt.IsEnabledMessageCompanion(isEnabledMessageCompanion, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1.2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final LazyLayoutItemContentFactory.CachedItemContent cachedItemContent4 = cachedItemContent3;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$2$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                cachedItemContent4.ColorUtils = null;
                            }
                        };
                    }

                    {
                        super(1);
                    }
                }, composer);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }
        });
        cachedItemContent2.ColorUtils = composableLambdaFlutterError2;
        return composableLambdaFlutterError2;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\r\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent;", "", "", "p0", "p1", "p2", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;ILjava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function2;", "ColorUtils", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ColorUtilsCompanion", "FlutterError", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class CachedItemContent {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Object IsEnabledMessageCompanion;
        int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        Function2<? super Composer, ? super Integer, Unit> ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Object ColorUtilsCompanion;

        public CachedItemContent(int i, Object obj, Object obj2) {
            this.IsEnabledMessageCompanion = obj;
            this.ColorUtilsCompanion = obj2;
            this.FlutterError = i;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final Object getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final Object getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public final Function0<LazyLayoutItemProvider> IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
