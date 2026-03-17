package br.com.xpinc.antifraud.common.log.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0016R$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R$\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010\f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018"}, d2 = {"Lbr/com/xpinc/antifraud/common/log/model/AntifraudLoggerEvent;", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "<init>", "()V", "Lkotlin/Function1;", "", "", "infoLogCallBack", "setInfoLogCallback", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/antifraud/common/log/model/AntifraudLoggerEvent;", "errorLogCallBack", "setErrorLogCallBack", "flow", "setFlow", "(Ljava/lang/String;)Lbr/com/xpinc/antifraud/common/log/model/AntifraudLoggerEvent;", "message", "Lbr/com/xpinc/antifraud/common/log/model/AntifraudEventTypeEnum;", "type", "logEvent", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/common/log/model/AntifraudEventTypeEnum;)V", "", "throwable", "(Ljava/lang/Throwable;)V", "Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudLoggerEvent implements IAntifraudLoggerEvent {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static Function1<? super String, Unit> errorLogCallBack;
    private static Function1<? super String, Unit> infoLogCallBack;
    public static final AntifraudLoggerEvent INSTANCE = new AntifraudLoggerEvent();
    private static String flow = "";

    private AntifraudLoggerEvent() {
    }

    @Override // br.com.xpinc.antifraud.common.log.model.IAntifraudLoggerEvent
    public final /* bridge */ /* synthetic */ IAntifraudLoggerEvent setFlow(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AntifraudLoggerEvent flow2 = setFlow(str);
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return flow2;
    }

    public final AntifraudLoggerEvent setInfoLogCallback(Function1<? super String, Unit> infoLogCallBack2) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(infoLogCallBack2, "");
            infoLogCallBack = infoLogCallBack2;
            throw null;
        }
        Intrinsics.checkNotNullParameter(infoLogCallBack2, "");
        infoLogCallBack = infoLogCallBack2;
        int i3 = FlutterError + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return this;
        }
        throw null;
    }

    public final AntifraudLoggerEvent setErrorLogCallBack(Function1<? super String, Unit> errorLogCallBack2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(errorLogCallBack2, "");
            errorLogCallBack = errorLogCallBack2;
            int i3 = 37 / 0;
        } else {
            Intrinsics.checkNotNullParameter(errorLogCallBack2, "");
            errorLogCallBack = errorLogCallBack2;
        }
        int i4 = FlutterError + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    @Override // br.com.xpinc.antifraud.common.log.model.IAntifraudLoggerEvent
    public final AntifraudLoggerEvent setFlow(String flow2) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flow2, "");
        flow = flow2;
        int i4 = ColorUtils + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    @Override // br.com.xpinc.antifraud.common.log.model.IAntifraudLoggerEvent
    public final void logEvent(String message, AntifraudEventTypeEnum type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(type, "");
        String strName = type.name();
        String str = flow;
        StringBuilder sb = new StringBuilder("[");
        sb.append(strName);
        sb.append("][");
        sb.append(str);
        sb.append("] ");
        sb.append(message);
        String string = sb.toString();
        Function1<? super String, Unit> function1 = infoLogCallBack;
        if (function1 != null) {
            int i2 = ColorUtils + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(string);
            if (i3 == 0) {
                throw null;
            }
        }
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void logEvent(Throwable throwable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(throwable, "");
        String str = flow;
        throwable.printStackTrace();
        Unit unit = Unit.INSTANCE;
        StringBuilder sb = new StringBuilder("[FATAL_ERROR][");
        sb.append(str);
        sb.append("] ");
        sb.append(unit);
        String string = sb.toString();
        Function1<? super String, Unit> function1 = errorLogCallBack;
        if (function1 != null) {
            int i2 = FlutterError + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(string);
        }
        int i4 = FlutterError + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 1 / 0;
        }
    }
}
