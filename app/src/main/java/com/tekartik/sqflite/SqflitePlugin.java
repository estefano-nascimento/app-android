package com.tekartik.sqflite;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tekartik.sqflite.operation.MethodCallOperation;
import com.tekartik.sqflite.operation.Operation;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class SqflitePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    static String ColorUtilsCompanion;
    private static DatabaseWorkerPool ToggleMessage;
    private MethodChannel ArtificialStackFrames;
    private Context WakelockPlusApiCompanionExternalSyntheticLambda0;
    static final Map<String, Integer> FlutterError = new HashMap();
    static final Map<Integer, Database> IsEnabledMessageCompanion = new HashMap();
    private static final Object WakelockPlusApiCompanion = new Object();
    private static final Object Messages_gKt = new Object();
    static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int ColorUtils = 1;
    private static int WakelockPlusApi = 0;

    private static Map IsEnabledMessage(int i, boolean z, boolean z2) {
        HashMap map = new HashMap();
        map.put("id", Integer.valueOf(i));
        Boolean bool = Boolean.TRUE;
        if (z) {
            map.put("recovered", bool);
        }
        if (z2) {
            map.put("recoveredInTransaction", bool);
        }
        return map;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = applicationContext;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.tekartik.sqflite", StandardMethodCodec.INSTANCE, binaryMessenger.makeBackgroundTaskQueue());
        this.ArtificialStackFrames = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.ArtificialStackFrames.setMethodCallHandler(null);
        this.ArtificialStackFrames = null;
    }

    private static Database FlutterError(MethodCall methodCall, MethodChannel.Result result) {
        int iIntValue = ((Integer) methodCall.argument("id")).intValue();
        Database database = IsEnabledMessageCompanion.get(Integer.valueOf(iIntValue));
        if (database != null) {
            return database;
        }
        StringBuilder sb = new StringBuilder("database_closed ");
        sb.append(iIntValue);
        result.error("sqlite_error", sb.toString(), null);
        return null;
    }

    static /* synthetic */ void IsEnabledMessageCompanion(MethodCall methodCall, MethodChannel.Result result, final Database database) {
        final MethodCallOperation methodCallOperation = new MethodCallOperation(methodCall, result);
        database.IsEnabledMessageCompanion(methodCallOperation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                database.IsEnabledMessage(methodCallOperation);
            }
        });
    }

    static /* synthetic */ void ColorUtilsCompanion(MethodCall methodCall, MethodChannel.Result result, final Database database) {
        final MethodCallOperation methodCallOperation = new MethodCallOperation(methodCall, result);
        database.IsEnabledMessageCompanion(methodCallOperation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                database.ColorUtilsCompanion(methodCallOperation);
            }
        });
    }

    static /* synthetic */ void ColorUtils(MethodCall methodCall, MethodChannel.Result result, final Database database) {
        final MethodCallOperation methodCallOperation = new MethodCallOperation(methodCall, result);
        database.IsEnabledMessageCompanion(methodCallOperation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                database.FlutterError(methodCallOperation);
            }
        });
    }

    static /* synthetic */ void FlutterError(MethodCall methodCall, MethodChannel.Result result, final Database database) {
        final MethodCallOperation methodCallOperation = new MethodCallOperation(methodCall, result);
        database.IsEnabledMessageCompanion(methodCallOperation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public final void run() {
                Database database2 = database;
                Operation operation = methodCallOperation;
                Boolean boolColorUtils = operation.ColorUtils();
                boolean z = Boolean.TRUE.equals(boolColorUtils) && operation.ToggleMessageCompanion();
                if (z) {
                    int i = database2.ToggleMessage + 1;
                    database2.ToggleMessage = i;
                    database2.ColorUtils = Integer.valueOf(i);
                }
                if (!database2.IsEnabledMessageCompanion(operation)) {
                    if (z) {
                        database2.ColorUtils = null;
                    }
                } else if (z) {
                    HashMap map = new HashMap();
                    map.put("transactionId", database2.ColorUtils);
                    operation.FlutterError(map);
                } else {
                    if (Boolean.FALSE.equals(boolColorUtils)) {
                        database2.ColorUtils = null;
                    }
                    operation.FlutterError(null);
                }
            }
        });
    }

    static /* synthetic */ void IsEnabledMessageCompanion(MethodCall methodCall, Database database, MethodChannel.Result result) {
        try {
            database.WakelockPlusApiCompanionExternalSyntheticLambda1.setLocale(Utils.FlutterError((String) methodCall.argument("locale")));
            result.success(null);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Error calling setLocale: ");
            sb.append(e.getMessage());
            result.error("sqlite_error", sb.toString(), null);
        }
    }

    static /* synthetic */ void IsEnabledMessage(MethodCall methodCall, MethodChannel.Result result, final Database database) {
        final MethodCallOperation methodCallOperation = new MethodCallOperation(methodCall, result);
        database.IsEnabledMessageCompanion(methodCallOperation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                database.ColorUtils(methodCallOperation);
            }
        });
    }

    static /* synthetic */ void FlutterError(boolean z, String str, MethodChannel.Result result, Boolean bool, Database database, MethodCall methodCall, boolean z2, int i) {
        synchronized (Messages_gKt) {
            if (!z) {
                try {
                    File file = new File(new File(str).getParent());
                    if (!file.exists() && !file.mkdirs() && !file.exists()) {
                        StringBuilder sb = new StringBuilder("open_failed ");
                        sb.append(str);
                        result.error("sqlite_error", sb.toString(), null);
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                if (!Boolean.TRUE.equals(bool)) {
                    if (Database.FlutterError == null) {
                        Boolean boolValueOf = Boolean.valueOf(Database.ColorUtils(database.IsEnabledMessage, "com.tekartik.sqflite.wal_enabled"));
                        Database.FlutterError = boolValueOf;
                        if (boolValueOf.booleanValue() && LogLevel.ColorUtilsCompanion(database.WakelockPlusApiCompanion)) {
                            database.IsEnabledMessage();
                        }
                    }
                    database.WakelockPlusApiCompanionExternalSyntheticLambda1 = SQLiteDatabase.openDatabase(database.ToggleMessageCompanion, null, Database.FlutterError.booleanValue() ? C.ENCODING_PCM_32BIT : 268435456);
                } else {
                    database.WakelockPlusApiCompanionExternalSyntheticLambda1 = SQLiteDatabase.openDatabase(database.ToggleMessageCompanion, null, 1, new DatabaseErrorHandler() { // from class: com.tekartik.sqflite.Database.1
                        @Override // android.database.DatabaseErrorHandler
                        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                        }

                        AnonymousClass1() {
                        }
                    });
                }
                synchronized (WakelockPlusApiCompanion) {
                    if (z2) {
                        FlutterError.put(str, Integer.valueOf(i));
                        IsEnabledMessageCompanion.put(Integer.valueOf(i), database);
                    } else {
                        IsEnabledMessageCompanion.put(Integer.valueOf(i), database);
                    }
                }
                if (LogLevel.IsEnabledMessageCompanion(database.WakelockPlusApiCompanion)) {
                    database.IsEnabledMessage();
                }
                result.success(IsEnabledMessage(i, false, false));
            } catch (Exception e) {
                database.FlutterError(e, new MethodCallOperation(methodCall, result));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(final io.flutter.plugin.common.MethodCall r19, final io.flutter.plugin.common.MethodChannel.Result r20) {
        /*
            Method dump skipped, instruction units count: 1150
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tekartik.sqflite.SqflitePlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    static /* synthetic */ void ColorUtils(Database database) {
        try {
            if (LogLevel.IsEnabledMessageCompanion(database.WakelockPlusApiCompanion)) {
                database.IsEnabledMessage();
            }
            if (!database.IsEnabledMessageCompanion.isEmpty() && LogLevel.IsEnabledMessageCompanion(database.WakelockPlusApiCompanion)) {
                database.IsEnabledMessage();
                database.IsEnabledMessageCompanion.size();
            }
            database.WakelockPlusApiCompanionExternalSyntheticLambda1.close();
        } catch (Exception unused) {
        }
        synchronized (WakelockPlusApiCompanion) {
            if (IsEnabledMessageCompanion.isEmpty() && ToggleMessage != null) {
                if (LogLevel.IsEnabledMessageCompanion(database.WakelockPlusApiCompanion)) {
                    database.IsEnabledMessage();
                }
                ToggleMessage.IsEnabledMessage();
                ToggleMessage = null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ void IsEnabledMessageCompanion(com.tekartik.sqflite.Database r11, io.flutter.plugin.common.MethodCall r12, io.flutter.plugin.common.MethodChannel.Result r13) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tekartik.sqflite.SqflitePlugin.IsEnabledMessageCompanion(com.tekartik.sqflite.Database, io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
