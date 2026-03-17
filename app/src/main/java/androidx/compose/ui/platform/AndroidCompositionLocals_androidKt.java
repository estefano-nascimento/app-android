package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.res.ImageVectorCache;
import androidx.view.LifecycleOwner;
import androidx.view.SavedStateRegistryOwner;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001aH\u0001¢\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002\u001a\u001f\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0002\u0010#\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0004\"\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0004¨\u0006$²\u0006\n\u0010\"\u001a\u00020\u0002X\u008a\u008e\u0002"}, d2 = {"LocalConfiguration", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroid/content/res/Configuration;", "getLocalConfiguration", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalContext", "Landroid/content/Context;", "getLocalContext", "LocalImageVectorCache", "Landroidx/compose/ui/res/ImageVectorCache;", "getLocalImageVectorCache", "LocalLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLocalLifecycleOwner", "LocalSavedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "getLocalSavedStateRegistryOwner", "LocalView", "Landroid/view/View;", "getLocalView", "ProvideAndroidCompositionLocals", "", "owner", "Landroidx/compose/ui/platform/AndroidComposeView;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "noLocalProvidedFor", "", "name", "", "obtainImageVectorCache", "context", "configuration", "(Landroid/content/Context;Landroid/content/res/Configuration;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/res/ImageVectorCache;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidCompositionLocals_androidKt {
    private static final ProvidableCompositionLocal<Configuration> IsEnabledMessageCompanion = CompositionLocalKt.ColorUtils(new Function0<Configuration>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalConfiguration$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.ColorUtilsCompanion("LocalConfiguration");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<Context> FlutterError = CompositionLocalKt.IsEnabledMessage(new Function0<Context>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalContext$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.ColorUtilsCompanion("LocalContext");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<ImageVectorCache> ColorUtilsCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<ImageVectorCache>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalImageVectorCache$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final ImageVectorCache invoke() {
            AndroidCompositionLocals_androidKt.ColorUtilsCompanion("LocalImageVectorCache");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<LifecycleOwner> ColorUtils = CompositionLocalKt.IsEnabledMessage(new Function0<LifecycleOwner>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalLifecycleOwner$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final LifecycleOwner invoke() {
            AndroidCompositionLocals_androidKt.ColorUtilsCompanion("LocalLifecycleOwner");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<SavedStateRegistryOwner> IsEnabledMessage = CompositionLocalKt.IsEnabledMessage(new Function0<SavedStateRegistryOwner>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalSavedStateRegistryOwner$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final SavedStateRegistryOwner invoke() {
            AndroidCompositionLocals_androidKt.ColorUtilsCompanion("LocalSavedStateRegistryOwner");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<View> ToggleMessage = CompositionLocalKt.IsEnabledMessage(new Function0<View>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalView$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            AndroidCompositionLocals_androidKt.ColorUtilsCompanion("LocalView");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ColorUtilsCompanion(final AndroidComposeView androidComposeView, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(1396852028);
        final Context context = androidComposeView.getContext();
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new Configuration(context.getResources().getConfiguration()), null, 2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
        composerFlutterError.IsEnabledMessage(-797338989);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(mutableState);
        Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function1) new Function1<Configuration, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1
                public final void IsEnabledMessage(Configuration configuration) {
                    mutableState.IsEnabledMessage(new Configuration(configuration));
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Configuration configuration) {
                    IsEnabledMessage(configuration);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composerFlutterError.Messages_gKt();
        androidComposeView.setConfigurationChangeObserver((Function1) objICustomTabsCallback_Parcel2);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = new AndroidUriHandler(context);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composerFlutterError.Messages_gKt();
        final AndroidUriHandler androidUriHandler = (AndroidUriHandler) objICustomTabsCallback_Parcel3;
        AndroidComposeView.ViewTreeOwners viewTreeOwnersIPostMessageService = androidComposeView.IPostMessageService();
        if (viewTreeOwnersIPostMessageService == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel4 = DisposableSaveableStateRegistry_androidKt.ColorUtils(androidComposeView, viewTreeOwnersIPostMessageService.getFlutterError());
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
        }
        composerFlutterError.Messages_gKt();
        final DisposableSaveableStateRegistry disposableSaveableStateRegistry = (DisposableSaveableStateRegistry) objICustomTabsCallback_Parcel4;
        EffectsKt.IsEnabledMessageCompanion(Unit.INSTANCE, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                final DisposableSaveableStateRegistry disposableSaveableStateRegistry2 = disposableSaveableStateRegistry;
                return new DisposableEffectResult() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        disposableSaveableStateRegistry2.IsEnabledMessageCompanion.invoke();
                    }
                };
            }

            {
                super(1);
            }
        }, composerFlutterError);
        MutableState mutableState2 = mutableState;
        Configuration configuration = (Configuration) mutableState2.IsEnabledMessage();
        composerFlutterError.IsEnabledMessage(-485908294);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel5 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel5 = new ImageVectorCache();
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel5);
        }
        composerFlutterError.Messages_gKt();
        final ImageVectorCache imageVectorCache = (ImageVectorCache) objICustomTabsCallback_Parcel5;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel6 = composerFlutterError.ICustomTabsCallback_Parcel();
        Object obj = objICustomTabsCallback_Parcel6;
        if (objICustomTabsCallback_Parcel6 == Composer.Companion.ColorUtils) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            composerFlutterError.FlutterError(configuration2);
            obj = configuration2;
        }
        composerFlutterError.Messages_gKt();
        final Configuration configuration3 = (Configuration) obj;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel7 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel7 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel7 = new ComponentCallbacks2() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration p0) {
                    int iUpdateFrom = configuration3.updateFrom(p0);
                    Iterator<Map.Entry<ImageVectorCache.Key, WeakReference<ImageVectorCache.ImageVectorEntry>>> it = imageVectorCache.IsEnabledMessageCompanion.entrySet().iterator();
                    while (it.hasNext()) {
                        ImageVectorCache.ImageVectorEntry imageVectorEntry = it.next().getValue().get();
                        if (imageVectorEntry == null || Configuration.needNewResources(iUpdateFrom, imageVectorEntry.getColorUtils())) {
                            it.remove();
                        }
                    }
                    configuration3.setTo(p0);
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                    imageVectorCache.IsEnabledMessageCompanion.clear();
                }

                @Override // android.content.ComponentCallbacks2
                public final void onTrimMemory(int p0) {
                    imageVectorCache.IsEnabledMessageCompanion.clear();
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel7);
        }
        composerFlutterError.Messages_gKt();
        final AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 = (AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) objICustomTabsCallback_Parcel7;
        EffectsKt.IsEnabledMessageCompanion(imageVectorCache, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                context.getApplicationContext().registerComponentCallbacks(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1);
                final Context context2 = context;
                final AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$12 = androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1;
                return new DisposableEffectResult() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        context2.getApplicationContext().unregisterComponentCallbacks(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$12);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, composerFlutterError);
        composerFlutterError.Messages_gKt();
        CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(IsEnabledMessageCompanion, (Configuration) mutableState2.IsEnabledMessage(), true), new ProvidedValue(FlutterError, context, true), new ProvidedValue(ColorUtils, viewTreeOwnersIPostMessageService.getIsEnabledMessageCompanion(), true), new ProvidedValue(IsEnabledMessage, viewTreeOwnersIPostMessageService.getFlutterError(), true), new ProvidedValue(SaveableStateRegistryKt.ColorUtilsCompanion(), disposableSaveableStateRegistry, true), new ProvidedValue(ToggleMessage, androidComposeView, true), new ProvidedValue(ColorUtilsCompanion, imageVectorCache, true)}, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1471621628, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                IsEnabledMessageCompanion(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Composer composer2, int i2) {
                if ((i2 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    CompositionLocalsKt.ColorUtils(androidComposeView, androidUriHandler, function2, composer2, 72);
                } else {
                    composer2.ICustomTabsCallbackStub();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }
        }), composerFlutterError, 56);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    AndroidCompositionLocals_androidKt.ColorUtilsCompanion(androidComposeView, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ Void ColorUtilsCompanion(String str) {
        StringBuilder sb = new StringBuilder("CompositionLocal ");
        sb.append(str);
        sb.append(" not present");
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final ProvidableCompositionLocal<View> ToggleMessage() {
        return ToggleMessage;
    }

    public static final ProvidableCompositionLocal<SavedStateRegistryOwner> ColorUtilsCompanion() {
        return IsEnabledMessage;
    }

    public static final ProvidableCompositionLocal<LifecycleOwner> IsEnabledMessage() {
        return ColorUtils;
    }

    public static final ProvidableCompositionLocal<ImageVectorCache> ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static final ProvidableCompositionLocal<Context> IsEnabledMessageCompanion() {
        return FlutterError;
    }

    public static final ProvidableCompositionLocal<Configuration> FlutterError() {
        return IsEnabledMessageCompanion;
    }
}
