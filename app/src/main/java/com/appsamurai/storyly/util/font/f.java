package com.appsamurai.storyly.util.font;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(ColorUtils = "requestFont", ColorUtilsCompanion = "FontManager.kt", FlutterError = "com.appsamurai.storyly.util.font.FontManager", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {48}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "font", "fileName"})
public final class f extends ContinuationImpl {
    public Object a;
    public Object b;
    public Object c;
    public /* synthetic */ Object d;
    public final /* synthetic */ e e;
    public int f;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return e.a(this.e, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, Continuation<? super f> continuation) {
        super(continuation);
        this.e = eVar;
    }
}
