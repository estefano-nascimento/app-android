package br.com.xpinc.mobile.commons.flutter.initialization;

import android.content.Context;
import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManagerImpl;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.FlutterEngineGroup;
import io.flutter.embedding.engine.dart.DartExecutor;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\u0010\"\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\f2\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\b\u0012\u00060\u0015j\u0002`\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\u00062\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\b\u0012\u00060\u0015j\u0002`\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\u00020\u00062\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\b\u0012\u00060\u0015j\u0002`\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014H\u0002¢\u0006\u0004\b(\u0010\u001bR\u0016\u0010)\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R,\u0010-\u001a\u001a\u0012\b\u0012\u0006*\u00020\f0\f*\f\u0012\b\u0012\u0006*\u00020\f0\f0,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/initialization/FlutterEngineManager;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "setupEngineGroup", "(Landroid/content/Context;)V", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "channelConfigurationManager", "Lkotlin/Pair;", "", "Lio/flutter/embedding/engine/FlutterEngine;", "newEngine", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;)Lkotlin/Pair;", "engineId", "getCachedEngine", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;Ljava/lang/String;)Lio/flutter/embedding/engine/FlutterEngine;", "id", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "logIt", "destroy", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "clean", "(Lkotlin/jvm/functions/Function1;)V", "Lio/flutter/embedding/engine/FlutterEngineGroup;", "getEngineGroup", "(Landroid/content/Context;)Lio/flutter/embedding/engine/FlutterEngineGroup;", "Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;", "dartEntrypoint", "createAndRunEngine", "(Landroid/content/Context;Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;)Lio/flutter/embedding/engine/FlutterEngine;", "engine", "registerChannels", "(Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;Lio/flutter/embedding/engine/FlutterEngine;)V", "cacheEngine", "(Ljava/lang/String;Lio/flutter/embedding/engine/FlutterEngine;)V", "destroyEngines", "engines", "Lio/flutter/embedding/engine/FlutterEngineGroup;", "", "", "enginesId", "Ljava/util/Set;", "getRandomId", "()Ljava/lang/String;", "randomId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterEngineManager {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private static FlutterEngineGroup engines;
    public static final FlutterEngineManager INSTANCE = new FlutterEngineManager();
    private static final Set<String> enginesId = Collections.synchronizedSet(new HashSet());

    private FlutterEngineManager() {
    }

    static {
        int i = ColorUtils + 123;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private final String getRandomId() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = FlutterError + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return string;
    }

    public final void setupEngineGroup(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        engines = new FlutterEngineGroup(context);
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final Pair<String, FlutterEngine> newEngine(Context context, FlutterChannelConfigurationManager channelConfigurationManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(channelConfigurationManager, "");
        DartExecutor.DartEntrypoint dartEntrypointCreateDefault = DartExecutor.DartEntrypoint.createDefault();
        Intrinsics.checkNotNullExpressionValue(dartEntrypointCreateDefault, "");
        FlutterEngine flutterEngineCreateAndRunEngine = createAndRunEngine(context, dartEntrypointCreateDefault);
        String randomId = getRandomId();
        registerChannels(channelConfigurationManager, flutterEngineCreateAndRunEngine);
        cacheEngine(randomId, flutterEngineCreateAndRunEngine);
        FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(randomId);
        if (flutterEngine != null) {
            int i4 = FlutterError + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            flutterEngineCreateAndRunEngine = flutterEngine;
        }
        return TuplesKt.to(randomId, flutterEngineCreateAndRunEngine);
    }

    public final FlutterEngine getCachedEngine(Context context, FlutterChannelConfigurationManager channelConfigurationManager, String engineId) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(channelConfigurationManager, "");
        Intrinsics.checkNotNullParameter(engineId, "");
        FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(engineId);
        Object obj = null;
        if (flutterEngine != null) {
            int i4 = FlutterError + 23;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return flutterEngine;
            }
            obj.hashCode();
            throw null;
        }
        DartExecutor.DartEntrypoint dartEntrypointCreateDefault = DartExecutor.DartEntrypoint.createDefault();
        Intrinsics.checkNotNullExpressionValue(dartEntrypointCreateDefault, "");
        FlutterEngine flutterEngineCreateAndRunEngine = createAndRunEngine(context, dartEntrypointCreateDefault);
        registerChannels(channelConfigurationManager, flutterEngineCreateAndRunEngine);
        cacheEngine(engineId, flutterEngineCreateAndRunEngine);
        FlutterEngine flutterEngine2 = FlutterEngineCache.getInstance().get(engineId);
        if (flutterEngine2 == null) {
            return flutterEngineCreateAndRunEngine;
        }
        int i5 = FlutterError + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return flutterEngine2;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void destroy$default(FlutterEngineManager flutterEngineManager, String str, Function1 function1, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 21;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 2) != 0) {
            int i6 = i4 + 45;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            function1 = null;
        }
        flutterEngineManager.destroy(str, function1);
    }

    public final void destroy(String id, Function1<? super Exception, Unit> logIt) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(id, "");
                enginesId.contains(id);
                throw null;
            }
            Intrinsics.checkNotNullParameter(id, "");
            Set<String> set = enginesId;
            if (set.contains(id)) {
                set.remove(id);
                int i3 = FlutterError + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            if (FlutterEngineCache.getInstance().contains(id)) {
                FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(id);
                if (flutterEngine != null) {
                    int i5 = IsEnabledMessageCompanion + 63;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    flutterEngine.destroy();
                    int i7 = IsEnabledMessageCompanion + 101;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                }
                FlutterEngineCache.getInstance().remove(id);
            }
        } catch (Exception e) {
            if (logIt != null) {
                logIt.invoke(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void clean$default(FlutterEngineManager flutterEngineManager, Function1 function1, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            function1 = null;
        }
        flutterEngineManager.clean(function1);
        int i4 = FlutterError + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void clean(Function1<? super Exception, Unit> logIt) {
        int i = 2 % 2;
        try {
            destroyEngines(logIt);
        } catch (Exception e) {
            if (logIt != null) {
                StringBuilder sb = new StringBuilder("You shall not pass! Error while cleaning engines ");
                sb.append(e);
                logIt.invoke(new Exception(sb.toString()));
                int i2 = IsEnabledMessageCompanion + 83;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 4 % 5;
                }
            }
            int i4 = FlutterError + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final FlutterEngineGroup getEngineGroup(Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (engines == null) {
            engines = new FlutterEngineGroup(context);
        }
        FlutterEngineGroup flutterEngineGroup = engines;
        if (flutterEngineGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            flutterEngineGroup = null;
        }
        int i3 = IsEnabledMessageCompanion + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return flutterEngineGroup;
        }
        obj.hashCode();
        throw null;
    }

    private final FlutterEngine createAndRunEngine(Context context, DartExecutor.DartEntrypoint dartEntrypoint) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            FlutterEngine flutterEngineCreateAndRunEngine = getEngineGroup(applicationContext).createAndRunEngine(context, dartEntrypoint);
            if (flutterEngineCreateAndRunEngine == null) {
                throw new IllegalStateException("Failed to create and run Flutter engine");
            }
            int i3 = IsEnabledMessageCompanion + 91;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return flutterEngineCreateAndRunEngine;
            }
            obj.hashCode();
            throw null;
        }
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "");
        getEngineGroup(applicationContext2).createAndRunEngine(context, dartEntrypoint);
        throw null;
    }

    private final void registerChannels(FlutterChannelConfigurationManager channelConfigurationManager, FlutterEngine engine) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        channelConfigurationManager.registerMethodChannels(engine);
        channelConfigurationManager.registerEventChannels(engine);
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void cacheEngine(String engineId, FlutterEngine engine) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            enginesId.add(engineId);
            FlutterEngineCache.getInstance().put(engineId, engine);
            throw null;
        }
        enginesId.add(engineId);
        FlutterEngineCache.getInstance().put(engineId, engine);
        int i3 = IsEnabledMessageCompanion + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void destroyEngines$default(FlutterEngineManager flutterEngineManager, Function1 function1, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 69;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 25;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            function1 = null;
        }
        flutterEngineManager.destroyEngines(function1);
    }

    private final void destroyEngines(Function1<? super Exception, Unit> logIt) {
        List<String> list;
        Set<String> set = enginesId;
        Intrinsics.checkNotNullExpressionValue(set, "");
        synchronized (set) {
            Intrinsics.checkNotNullExpressionValue(set, "");
            list = CollectionsKt.toList(set);
        }
        for (String str : list) {
            try {
                if (!Intrinsics.areEqual(str, FlutterEngineConfigurationsManagerImpl.DEFAULT_ENGINE_ID)) {
                    if (Intrinsics.areEqual(str, FlutterEngineConfigurationsManagerImpl.DEFAULT_NAVIGATION_ENGINE_ID)) {
                        enginesId.remove(str);
                        FlutterEngineCache.getInstance().remove(str);
                    } else {
                        FlutterEngineManager flutterEngineManager = INSTANCE;
                        Intrinsics.checkNotNull(str);
                        flutterEngineManager.destroy(str, logIt);
                    }
                }
            } catch (Exception e) {
                if (logIt != null) {
                    StringBuilder sb = new StringBuilder("You shall not pass! Error while cleaning engines ");
                    sb.append(e);
                    logIt.invoke(new Exception(sb.toString()));
                }
            }
        }
        enginesId.clear();
    }
}
