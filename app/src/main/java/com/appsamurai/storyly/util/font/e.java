package com.appsamurai.storyly.util.font;

import android.content.Context;
import android.graphics.Typeface;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final Context a;
    public final RequestQueue b;
    public final Lazy c;

    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
        RequestQueue requestQueueIsEnabledMessageCompanion = Volley.IsEnabledMessageCompanion(context);
        Intrinsics.checkNotNullExpressionValue(requestQueueIsEnabledMessageCompanion, "");
        this.b = requestQueueIsEnabledMessageCompanion;
        this.c = LazyKt.lazy(new b());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.appsamurai.storyly.util.font.e r9, com.appsamurai.storyly.util.font.g r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.util.font.e.a(com.appsamurai.storyly.util.font.e, com.appsamurai.storyly.util.font.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void a(g gVar, Function1<? super Typeface, Unit> function1) {
        Intrinsics.checkNotNullParameter(gVar, "");
        Intrinsics.checkNotNullParameter(function1, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion()), null, null, new a(gVar, this, function1, null), 3, null);
    }

    public final Typeface a(String str) {
        File file = new File((File) this.c.getValue(), str);
        if (!file.exists()) {
            return null;
        }
        try {
            return Typeface.createFromFile(file);
        } catch (Exception e) {
            com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
            StringBuilder sb = new StringBuilder("cannot create typeface ");
            sb.append((Object) e.getLocalizedMessage());
            sb.append('}');
            aVar.b(sb.toString());
            return null;
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "FontManager.kt", FlutterError = "com.appsamurai.storyly.util.font.FontManager$fetchFont$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {36, 36}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ g b;
        public final /* synthetic */ e c;
        public final /* synthetic */ Function1<Typeface, Unit> d;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return new a(this.b, this.c, this.d, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L49
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L32
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.appsamurai.storyly.util.font.g r6 = r5.b
                android.graphics.Typeface r1 = r6.c
                if (r1 != 0) goto L50
                com.appsamurai.storyly.util.font.e r1 = r5.c
                r5.a = r3
                java.lang.Object r6 = com.appsamurai.storyly.util.font.e.a(r1, r6, r5)
                if (r6 != r0) goto L32
                return r0
            L32:
                r1 = r6
                android.graphics.Typeface r1 = (android.graphics.Typeface) r1
                if (r1 != 0) goto L50
                com.appsamurai.storyly.util.font.e r6 = r5.c
                com.appsamurai.storyly.util.font.g r1 = new com.appsamurai.storyly.util.font.g
                r3 = 7
                r4 = 0
                r1.<init>(r4, r4, r4, r3)
                r5.a = r2
                java.lang.Object r6 = com.appsamurai.storyly.util.font.e.a(r6, r1, r5)
                if (r6 != r0) goto L49
                return r0
            L49:
                r1 = r6
                android.graphics.Typeface r1 = (android.graphics.Typeface) r1
                if (r1 != 0) goto L50
                android.graphics.Typeface r1 = android.graphics.Typeface.DEFAULT
            L50:
                kotlin.jvm.functions.Function1<android.graphics.Typeface, kotlin.Unit> r6 = r5.d
                java.lang.String r0 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                r6.invoke(r1)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.util.font.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, this.c, this.d, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(g gVar, e eVar, Function1<? super Typeface, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = gVar;
            this.c = eVar;
            this.d = function1;
        }
    }

    public static final class b extends Lambda implements Function0<File> {
        @Override // kotlin.jvm.functions.Function0
        public final File invoke() {
            File file = new File(e.this.a.getCacheDir(), "stry-fonts");
            if (!file.exists()) {
                file.mkdir();
            }
            return file;
        }

        public b() {
            super(0);
        }
    }
}
